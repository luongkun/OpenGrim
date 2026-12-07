package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CFQ
public class CFQ {

    private List J; // Ljava/util/List;
    private Map M; // Ljava/util/Map;
    private Queue b; // Ljava/util/Queue;
    private ThreadLocal y; // Ljava/lang/ThreadLocal;
    private long w; // J
    private static int[] j; // [I
    private static long a; // J
    private static long[] c; // [J
    private static ConcurrentMap d; // Ljava/util/concurrent/ConcurrentMap;
    private static Map e; // Ljava/util/Map;
    private static Object[] f; // [Ljava/lang/Object;
    private static String[] g; // [Ljava/lang/String;

    public CFQ() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef37444f90  ((Ljava/lang/Object;Ljava/util/function/Predicate;La/K3;La/Priority;)La/nI;)
    // lift confidence: low
    public nI u(Object arg0, Predicate arg1, K3 arg2, Priority arg3) {
            long v13;
            long v18;
            long v22;
            long v27;
            long v40;
            long v46;
            long v56;
            long v60;
            long v62;
            long v63;
            long v65;
            long v68;
            long v76;
            long v83;
            long v85;
            long v88;
            long v94;
            long v97;
            long v104;
            long v106;
            long v107;
            long v108;

        v13 = CFQ.a ^ 0x314D22479E54;
        if (((int)(NativeSupport.raw(90268, v106))) == 0) {
            v40 = Object.lookup();
            v46 = new Class[1];
            v46[0] = Object.class;
            v108 = MethodType.methodType();
            v56 = new Class[2];
            v56[0] = Predicate.class;
            v60 = env;
            NativeSupport.raw(a1, v56, 1);
            v97 = (int)(((int)(v56 >>> 32)) >>> 32);
            v62 = MethodType.methodType();
            v97 = 6;
            v63 = MethodHandleNatives.linkMethodHandleConstant();
            v65 = new Class[1];
            v65[0] = Yk.class;
            v107 = MethodType.methodType();
            return null;
            v68 = new Class[6];
            v68[0] = MethodHandles.Lookup.class;
            v68[1] = String.class;
            v68[2] = MethodType.class;
            v68[3] = MethodType.class;
            v68[4] = MethodHandle.class;
            v68[5] = MethodType.class;
            v76 = MethodType.methodType();
            return null;
            v40.findStatic();
            v83 = new Class[1];
            v83[0] = Predicate.class;
            v85 = MethodType.methodType();
            v88 = new Object[6];
            v88[0] = v40;
            v88[1] = "test";
            v88[2] = v85;
            v88[3] = v108;
            v88[4] = v63;
            v88[5] = v107;
            v106 = InternalUtil.invokeMethodHandle();
            v106 = InternalUtil.spreadOf();
            v94 = NewGlobalRef(v106);
            v106 = sub_46EF4360ED20(a1, 90268, v94);
        }
        v18 = new Object[1];
        v18[0] = arg1;
        v22 = InternalUtil.invokeSpread();
        v27 = Long.valueOf(v13);
        v13[0] = /*value unresolved*/ null;
        if (arg2 == 0) {
            // goto LABEL_79;
        }
        arg2[0] = /*value unresolved*/ null;
        if (v22 == 0) {
            // goto LABEL_79;
        }
        v22[0] = /*value unresolved*/ null;
        if (arg3 == 0) {
            // goto LABEL_79;
        }
        arg3[0] = /*value unresolved*/ null;
        if (Ne.m == 0) {
            // goto LABEL_79;
        }
        Ne.m[0] = /*value unresolved*/ null;
        if (arg0 == 0) {
            // goto LABEL_79;
        }
        arg0[0] = /*value unresolved*/ null;
        v104 = self.d(arg0);
        return null;
        // label LABEL_79:
    }

    // native EA: 0x46ef37446370  ((Ljava/lang/Object;Ljava/util/function/Predicate;La/K3;La/Priority;)La/nI;)
    // lift confidence: low
    public nI Z(Object arg0, Predicate arg1, K3 arg2, Priority arg3) {
            long v13;
            long v18;
            long v22;
            long v27;
            long v40;
            long v46;
            long v56;
            long v60;
            long v62;
            long v63;
            long v65;
            long v68;
            long v76;
            long v83;
            long v85;
            long v88;
            long v94;
            long v97;
            long v104;
            long v106;
            long v107;
            long v108;

        v13 = CFQ.a ^ 0x314D22479E54;
        if (((int)(NativeSupport.raw(90269, v106))) == 0) {
            v40 = Object.lookup();
            v46 = new Class[1];
            v46[0] = Object.class;
            v108 = MethodType.methodType();
            v56 = new Class[2];
            v56[0] = Predicate.class;
            v60 = env;
            NativeSupport.raw(a1, v56, 1);
            v97 = (int)(((int)(v56 >>> 32)) >>> 32);
            v62 = MethodType.methodType();
            v97 = 6;
            v63 = MethodHandleNatives.linkMethodHandleConstant();
            v65 = new Class[1];
            v65[0] = Yk.class;
            v107 = MethodType.methodType();
            return null;
            v68 = new Class[6];
            v68[0] = MethodHandles.Lookup.class;
            v68[1] = String.class;
            v68[2] = MethodType.class;
            v68[3] = MethodType.class;
            v68[4] = MethodHandle.class;
            v68[5] = MethodType.class;
            v76 = MethodType.methodType();
            return null;
            v40.findStatic();
            v83 = new Class[1];
            v83[0] = Predicate.class;
            v85 = MethodType.methodType();
            v88 = new Object[6];
            v88[0] = v40;
            v88[1] = "test";
            v88[2] = v85;
            v88[3] = v108;
            v88[4] = v63;
            v88[5] = v107;
            v106 = InternalUtil.invokeMethodHandle();
            v106 = InternalUtil.spreadOf();
            v94 = NewGlobalRef(v106);
            v106 = sub_46EF4360ED20(a1, 90269, v94);
        }
        v18 = new Object[1];
        v18[0] = arg1;
        v22 = InternalUtil.invokeSpread();
        v27 = Long.valueOf(v13);
        v13[0] = /*value unresolved*/ null;
        if (arg2 == 0) {
            // goto LABEL_79;
        }
        arg2[0] = /*value unresolved*/ null;
        if (v22 == 0) {
            // goto LABEL_79;
        }
        v22[0] = /*value unresolved*/ null;
        if (arg3 == 0) {
            // goto LABEL_79;
        }
        arg3[0] = /*value unresolved*/ null;
        if (Ne.U == 0) {
            // goto LABEL_79;
        }
        Ne.U[0] = /*value unresolved*/ null;
        if (arg0 == 0) {
            // goto LABEL_79;
        }
        arg0[0] = /*value unresolved*/ null;
        v104 = self.d(arg0);
        return null;
        // label LABEL_79:
    }

    // native EA: 0x46ef37447590  ((La/YW;)V)
    // lift confidence: low
    public void I(YW arg0) {
            long v17;

        v17 = Long.valueOf(CFQ.a ^ 0x7B07DE04FF39);
        // [invalid target] CFQ.a ^ 0x7B07DE04FF39[0] = /*value unresolved*/ null;
        if (arg0 == 0) {
            // goto LABEL_22;
        }
        arg0[0] = /*value unresolved*/ null;
        if (Ne.m == 0) {
            // goto LABEL_22;
        }
        Ne.m[0] = /*value unresolved*/ null;
        self.b(Ne.m);
        return;
        // label LABEL_22:
    }

    // native EA: 0x46ef374479b0  ((La/Yo;)V)
    // lift confidence: low
    public void C(Yo arg0) {
            long v17;

        v17 = Long.valueOf(CFQ.a ^ 0x7B07DE04FF39);
        // [invalid target] CFQ.a ^ 0x7B07DE04FF39[0] = /*value unresolved*/ null;
        if (arg0 == 0) {
            // goto LABEL_22;
        }
        arg0[0] = /*value unresolved*/ null;
        if (Ne.U == 0) {
            // goto LABEL_22;
        }
        Ne.U[0] = /*value unresolved*/ null;
        self.b(Ne.U);
        return;
        // label LABEL_22:
    }

    // native EA: 0x46ef37447dd0  ((La/Y5;)V)
    // lift confidence: low
    public void z(Y5 arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v29;
            long v39;
            long v41;
            long v42;
            long v49;
            long v51;
            long v57;
            long v59;
            long v60;
            long v65;
            long v68;
            long v70;
            long v76;
            long v78;
            long v84;
            long v85;
            long v89;
            long v97;
            int v104;
            long v110;
            long v112;
            long v115;
            long v121;
            long v124;
            long v130;
            long v133;
            long v135;
            long v141;
            long v143;
            long v147;
            long v149;
            long v152;
            long v153;
            long v159;
            long v160;
            long v164;
            long v167;
            long v169;
            long v174;
            long v175;
            long v179;
            long v182;
            long v184;
            long v191;
            long v196;
            long v205;
            long v207;
            long v213;
            byte v216;
            long v218;
            long v219;
            long v221;
            long v228;
            long v230;
            long v234;
            long v239;
            long v241;
            long v244;
            long v246;
            long v252;
            long v255;
            long v257;
            long v264;
            long v269;
            long v278;
            long v280;
            long v289;
            long v293;
            long v294;
            Object[] v295 = new Object[6];
            long v296;
            long v298;
            long v304;
            long v306;

        if (CFQ.class == 0) {
            // goto LABEL_4;
        }
        if (CFQ.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v10 = CFQ.a ^ 0x19B9E34D4CBB;
        if (((int)(NativeSupport.raw(90270, v293))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v110 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v112 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v115 = env;
            NativeSupport.raw(a1, v112, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v112[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v112[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v121 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v296 = v110.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v124 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v130 = GetStaticObjectField(Long.class);
            v124[0] = v130;
            v124[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v133 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v135 = new Object[3];
            v135[0] = v110;
            v135[1] = "F";
            v135[2] = v133;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v293 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v293 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v141 = NewGlobalRef(v293);
            v293 = sub_46EF4360ED20(a1, 90270, v141);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v12 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v17 = Long.valueOf();
        v12[0] = v17;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v18 = Long.valueOf();
        v12[1] = v18;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v22 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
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
        if (CFQ.class == 0) {
            // goto LABEL_4;
        }
        if (self.J == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (List.class == 0) {
            // goto LABEL_4;
        }
        if (List.copyOf == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (self.iterator == 0) {
            // goto LABEL_4;
        }
        if ((List.copyOf(self.J)) == 0) {
            // label LABEL_188:
            // label LABEL_189:
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v29 = List.copyOf(self.J).iterator();
        v294 = List.copyOf(self.J).iterator();
        if (Iterator.class == 0) {
            // goto LABEL_4;
        }
        v306 = CFQ.a ^ 0x8B94E53AFD1;
        while (1) {
            v298 = 0;
            if (self.hasNext == 0) {
                // goto LABEL_4;
            }
            if (v294 == 0) {
                // goto LABEL_188;
            }
            v294 = (int)(v294.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v294) == 0) {
                // goto LABEL_4;
            }
            if (self.next == 0) {
                // goto LABEL_4;
            }
            if (v29 == 0) {
                // goto LABEL_188;
            }
            v294 = v29.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (nI.class == 0) {
                // goto LABEL_4;
            }
            if ((v294 instanceof nI) == 0) {
                // goto LABEL_154;
            }
            if (v294 == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
            }
            if (nI.class == 0) {
                // goto LABEL_4;
            }
            if (self.V == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v22 == 0) {
                if (xC.class == 0) {
                    break;
                }
                if ((v294.V == 0) || ((v294.V instanceof xC) == 0)) {
                    // goto LABEL_119;
                }
            }
            if (xC.class == 0) {
                // goto LABEL_4;
            }
            if ((v294.V instanceof xC) == 0) {
                // label LABEL_154:
                // goto LABEL_189;
            }
            if (((int)(NativeSupport.raw(90278, v293))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_173;
                }
                if (lookup == 0) {
                    // goto LABEL_173;
                }
                v39 = Object.lookup();
                // goto LABEL_173;
                v41 = env;
                if (Class.class == 0) {
                    // goto LABEL_153;
                }
                v42 = NativeSupport.raw(a1, 3, Class.class, 0);
                v41 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_153;
                }
                NativeSupport.raw(a1, v42, 0, MethodHandles.Lookup.class);
                v41 = env;
                if (String.class == 0) {
                    // goto LABEL_153;
                }
                NativeSupport.raw(a1, v42, 1, String.class);
                v41 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_153;
                }
                NativeSupport.raw(a1, v42, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_173;
                }
                v49 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_173;
                }
                // goto LABEL_173;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_173;
                }
                v51 = env;
                if (self.findStatic == 0) {
                    v143 = NativeSupport.raw(a1);
                    // goto LABEL_174;
                }
                NativeSupport.raw(a1, aBxes);
                v304 = v39.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_173;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_173;
                }
                v57 = env;
                if (Boolean.TYPE == 0) {
                    // goto LABEL_220;
                }
                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v41 = env;
                // label LABEL_153:
                v143 = NativeSupport.raw(a1);
                // goto LABEL_174;
                NativeSupport.raw(a1, v59, 0, v60);
                if (Long.class == 0) {
                    // goto LABEL_173;
                }
                v57 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_220;
                }
                v65 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v59[1] = v65;
                v59[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_173;
                }
                v68 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_173;
                }
                v41 = env;
                if (Object.class == 0) {
                    // goto LABEL_153;
                }
                v70 = NativeSupport.raw(a1, 3, Object.class, 0, v59, v49);
                v70[0] = v39;
                v70[1] = "\u00ec";
                v70[2] = v68;
                if (InternalUtil.class == 0) {
                    // goto LABEL_173;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_173;
                }
                v293 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_173;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_173;
                }
                v293 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_173;
                }
                v76 = NewGlobalRef(v293);
                v293 = sub_46EF4360ED20(a1, 90278, v76);
            }
            v41 = env;
            if (Object.class == 0) {
                // goto LABEL_153;
            }
            v78 = NativeSupport.raw(a1, 3, Object.class, 0);
            v78[0] = v294.V;
            if (Long.class == 0) {
                // goto LABEL_173;
            }
            if (Long.class == 0) {
                // goto LABEL_173;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_173;
            }
            v84 = Long.valueOf();
            v78[1] = v84;
            if (NativeSupport.hasException()) {
                // goto LABEL_173;
            }
            v85 = Long.valueOf();
            v78[2] = v85;
            if (NativeSupport.hasException()) {
                // goto LABEL_173;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_173;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_173;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_173;
            }
            v89 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_173;
            }
            if (Boolean.class == 0) {
                // goto LABEL_173;
            }
            if (self.booleanValue == 0) {
                // goto LABEL_173;
            }
            v294 = (int)(v89.booleanValue());
            if (NativeSupport.hasException()) {
                // goto LABEL_173;
            }
            if (((int)v294) == 0) {
                if (v294 == 0) {
                    v57 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_220;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_173;
                    }
                }
                if (nI.class == 0) {
                    // goto LABEL_173;
                }
                if (self.J == 0) {
                    // goto LABEL_173;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_173;
                }
                if (Object.class == 0) {
                    // goto LABEL_173;
                }
                // goto LABEL_173;
                if (Long.class == 0) {
                    // goto LABEL_173;
                }
                if (Long.class == 0) {
                    // goto LABEL_173;
                }
                v41 = env;
                if (Long.valueOf == 0) {
                    // goto LABEL_153;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_173;
                }
                v97 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+4);
                v306[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_173;
                }
                if (v294.J == 0) {
                    // goto LABEL_171;
                }
                v294.J[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_173;
                }
                if (v294 == 0) {
                    // goto LABEL_171;
                }
                v294[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_173;
                }
                if (CFQ.class == 0) {
                    // goto LABEL_173;
                }
                if (self.d == 0) {
                    // goto LABEL_173;
                }
                if (self == 0) {
                    // label LABEL_171:
                    v57 = env;
                    if (NullPointerException.class != 0) {
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_173:
                        v143 = NativeSupport.exceptionOccurred();
                    } else {
                        // label LABEL_220:
                        v143 = NativeSupport.raw(a1);
                    }
                    // label LABEL_174:
                    v167 = env;
                    if ((NativeSupport.raw(a1, v143, RuntimeException.class)) != 0) {
                        if (((int)(NativeSupport.raw(90282, v293))) != 0) {
                            // goto LABEL_177;
                        }
                        v182 = Object.lookup();
                        v184 = new Class[3];
                        v184[0] = MethodHandles.Lookup.class;
                        v184[1] = String.class;
                        v184[2] = MethodType.class;
                        v191 = MethodType.methodType();
                        v182.findStatic();
                        v196 = new Class[3];
                        v196[0] = Object.class;
                        v196[1] = Long.TYPE;
                        v196[2] = Long.TYPE;
                        v205 = MethodType.methodType();
                        v207 = new Object[3];
                        v207[0] = v182;
                        v207[1] = "F";
                        v207[2] = v205;
                        v293 = InternalUtil.invokeMethodHandle();
                        v293 = InternalUtil.spreadOf();
                        v213 = NewGlobalRef(v293);
                        // goto LABEL_219;
                        // goto LABEL_4;
                    }
                    // label LABEL_287:
                    Throw(v143);
                    // goto LABEL_4;
                    // label LABEL_286:
                    NativeSupport.raw(a1);
                    // goto LABEL_287;
                }
                v143.d(0xD1D86C38B234149F);
                if (NativeSupport.hasException()) {
                    // goto LABEL_173;
                }
            }
            if (v22 != 0) {
                // goto LABEL_4;
            }
            // label LABEL_119:
            if (((int)v298) >= 0xFF) {
            } else {
                v104 = v298 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_4;
            }
        }
        v147 = NativeSupport.exceptionOccurred();
        v149 = env;
        if (RuntimeException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_287;
        }
        if ((NativeSupport.raw(a1, v147, RuntimeException.class)) == 0) {
            v216 = v147 instanceof RuntimeException;
            // goto LABEL_256;
        }
        if (((int)(NativeSupport.raw(90272, v293))) != 0) {
            // goto LABEL_158;
        }
        if (Object.class == 0) {
            // goto LABEL_227;
        }
        if (lookup == 0) {
            // goto LABEL_227;
        }
        v218 = Object.lookup();
        // goto LABEL_227;
        v152 = env;
        if (Class.class == 0) {
            // goto LABEL_253;
        }
        v221 = NativeSupport.raw(a1, 3, Class.class, 0);
        v152 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_253;
        }
        NativeSupport.raw(a1, v221, 0, MethodHandles.Lookup.class);
        v152 = env;
        if (String.class == 0) {
            // goto LABEL_253;
        }
        NativeSupport.raw(a1, v221, 1, String.class);
        v152 = env;
        if (MethodType.class == 0) {
            // goto LABEL_253;
        }
        NativeSupport.raw(a1, v221, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_227;
        }
        v228 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_227;
        }
        // goto LABEL_227;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_227;
        }
        v230 = env;
        if (self.findStatic == 0) {
            v219 = NativeSupport.raw(a1);
            // goto LABEL_254;
        }
        v289 = NativeSupport.raw(a1, aBxes);
        v218.findStatic();
        // label LABEL_227:
        v219 = NativeSupport.exceptionOccurred();
        // goto LABEL_254;
        v152 = env;
        if (Class.class == 0) {
            // goto LABEL_253;
        }
        v234 = NativeSupport.raw(a1, 3, Class.class, 0, v289, v228, MethodHandles.Lookup.class, v293);
        v152 = env;
        if (Object.class == 0) {
            // goto LABEL_253;
        }
        NativeSupport.raw(a1, v234, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_227;
        }
        v239 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_291;
        }
        v241 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v234[1] = v241;
        v234[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_227;
        }
        v244 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_227;
        }
        v152 = env;
        if (Object.class == 0) {
            // goto LABEL_253;
        }
        v246 = NativeSupport.raw(a1, 3, Object.class, 0, v234);
        v246[0] = v218;
        v246[1] = "F";
        v246[2] = v244;
        if (InternalUtil.class == 0) {
            // goto LABEL_227;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_227;
        }
        v293 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_227;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_227;
        }
        v293 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_227;
        }
        v252 = NewGlobalRef(v293);
        v293 = sub_46EF4360ED20(a1, 90272, v252);
        // label LABEL_158:
        v152 = env;
        if (Object.class == 0) {
            // label LABEL_253:
            v219 = NativeSupport.raw(a1);
            // goto LABEL_254;
        }
        v153 = NativeSupport.raw(a1, 3, Object.class, 0);
        v153[0] = v147;
        if (Long.class == 0) {
            // goto LABEL_227;
        }
        if (Long.class == 0) {
            // goto LABEL_227;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_227;
        }
        v159 = Long.valueOf();
        v153[1] = v159;
        if (NativeSupport.hasException()) {
            // goto LABEL_227;
        }
        v160 = Long.valueOf();
        v153[2] = v160;
        if (NativeSupport.hasException()) {
            // goto LABEL_227;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_227;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_227;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_227;
        }
        v164 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_227;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_227;
        }
        if (v164 != 0) {
            Throw();
            // goto LABEL_227;
        }
        v239 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_227;
        // label LABEL_291:
        v219 = NativeSupport.raw(a1);
        // label LABEL_254:
        v167 = env;
        if (RuntimeException.class == 0) {
            // goto LABEL_286;
        }
        v216 = NativeSupport.raw(a1, v219, RuntimeException.class);
        // label LABEL_256:
        if (v216 == 0) {
            // goto LABEL_287;
        }
        if (((int)(NativeSupport.raw(90276, v293))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v255 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v257 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v257[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v257[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v257[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v264 = MethodType.methodType();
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
            v255.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v269 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v269[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v269[1] = Long.TYPE;
            v269[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v278 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v280 = new Object[3];
            v280[0] = v255;
            v280[1] = "F";
            v280[2] = v278;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v293 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v293 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v213 = NewGlobalRef(v293);
            // label LABEL_219:
            v293 = sub_46EF4360ED20(a1, 90276, v213);
        }
        // label LABEL_177:
        v169 = new Object[3];
        v169[0] = v219;
        v174 = Long.valueOf();
        v169[1] = v174;
        v175 = Long.valueOf();
        v169[2] = v175;
        v179 = InternalUtil.invokeSpread();
        if (v179 == 0) {
            // goto LABEL_188;
        }
        Throw();
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    public void F(Yn arg0) {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef3744b5d0  ((La/Yr;)V)
    // lift confidence: low
    public void c(Yr arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v29;
            int v34;
            long v43;
            long v48;
            long v49;
            long v50;
            long v51;
            long v61;
            long v64;
            long v69;
            long v73;
            long v79;
            long v82;
            long v84;
            long v90;
            long v93;
            long v96;
            long v98;
            long v103;
            long v104;
            long v108;
            long v110;
            long v112;
            long v119;
            long v124;
            long v133;
            long v135;
            long v141;
            long v148;
            long v157;
            Object[] v158 = new Object[6];
            long v159;
            long v160;
            long v161;
            long v163;

        if (CFQ.class == 0) {
            // goto LABEL_4;
        }
        if (CFQ.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v10 = CFQ.a ^ 0xD4418D74A85;
        if (((int)(NativeSupport.raw(90271, v159))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v160 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v61 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v64 = env;
            NativeSupport.raw(a1, v61, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v61[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v61[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v69 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v160 = v160.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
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
            v84[0] = v160;
            v84[1] = "F";
            v84[2] = v82;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v159 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v159 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v90 = NewGlobalRef(v159);
            v159 = sub_46EF4360ED20(a1, 90271, v90);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        if ((List.copyOf(self.J)) != 0) {
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v29 = List.copyOf(self.J).iterator();
            v157 = List.copyOf(self.J).iterator();
            if (Iterator.class == 0) {
                // goto LABEL_4;
            }
            v161 = CFQ.a ^ 0x8B94E53AFD1;
            v163 = CFQ.a ^ 0x69368D2FC333;
            while (1) {
                if (self.hasNext == 0) {
                    // goto LABEL_4;
                }
                if (v157 == 0) {
                    // goto LABEL_152;
                }
                v157 = (int)(v157.hasNext());
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v157) == 0) {
                    break;
                }
                if (self.next == 0) {
                    // goto LABEL_4;
                }
                if (v29 == 0) {
                    // goto LABEL_152;
                }
                v157 = v29.next();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (nI.class == 0) {
                    // goto LABEL_4;
                }
                if ((v157 instanceof nI) == 0) {
                    // label LABEL_153:
                    // goto LABEL_4;
                }
                if (v22 != 0) {
                    // goto LABEL_4;
                }
                if (K3.class == 0) {
                    // goto LABEL_94;
                }
                if (K3.class == 0) {
                    // goto LABEL_94;
                }
                v43 = env;
                if (K3.F == 0) {
                    // goto LABEL_139;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_94;
                }
                if (Object.class == 0) {
                    // goto LABEL_94;
                }
                // goto LABEL_94;
                if (Long.class == 0) {
                    // goto LABEL_94;
                }
                if (Long.class == 0) {
                    // goto LABEL_94;
                }
                v48 = env;
                if (Long.valueOf == 0) {
                    v93 = NativeSupport.raw(a1);
                    // goto LABEL_95;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_94;
                }
                v49 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+4);
                v161[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_94;
                }
                v50 = NativeSupport.raw(a1, K3.class, K3.F);
                v51 = NativeSupport.raw(a1, K3.class, K3.F);
                if ((NativeSupport.raw(a1, K3.class, K3.F)) == 0) {
                    // goto LABEL_92;
                }
                v51[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_94;
                }
                if (v157 == 0) {
                    // goto LABEL_92;
                }
                v157[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_94;
                }
                if (CFQ.class == 0) {
                    // goto LABEL_94;
                }
                if (self.d == 0) {
                    // goto LABEL_94;
                }
                if (self == 0) {
                    // label LABEL_92:
                    v43 = env;
                    if (NullPointerException.class != 0) {
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_94:
                        v93 = NativeSupport.exceptionOccurred();
                    } else {
                        // label LABEL_139:
                        v93 = NativeSupport.raw(a1);
                    }
                    // label LABEL_95:
                    v96 = env;
                    if (RuntimeException.class != 0) {
                        if ((NativeSupport.raw(a1, v93, RuntimeException.class)) != 0) {
                            if (((int)(NativeSupport.raw(90275, v159))) != 0) {
                                // goto LABEL_98;
                            }
                            v110 = Object.lookup();
                            v112 = new Class[3];
                            v112[0] = MethodHandles.Lookup.class;
                            v112[1] = String.class;
                            v112[2] = MethodType.class;
                            v119 = MethodType.methodType();
                            v110.findStatic();
                            v124 = new Class[3];
                            v124[0] = Object.class;
                            v124[1] = Long.TYPE;
                            v124[2] = Long.TYPE;
                            v133 = MethodType.methodType();
                            v135 = new Object[3];
                            v135[0] = v110;
                            v135[1] = "F";
                            v135[2] = v133;
                            v159 = InternalUtil.invokeMethodHandle();
                            v159 = InternalUtil.spreadOf();
                            v141 = NewGlobalRef(v159);
                            v159 = sub_46EF4360ED20(a1, 90275, v141);
                            // label LABEL_98:
                            v98 = new Object[3];
                            v98[0] = v93;
                            v103 = Long.valueOf();
                            v98[1] = v103;
                            v104 = Long.valueOf();
                            v98[2] = v104;
                            v108 = InternalUtil.invokeSpread();
                            if (v108 == 0) {
                                // goto LABEL_152;
                            }
                            Throw();
                            // goto LABEL_4;
                        }
                    } else {
                        NativeSupport.raw(a1);
                    }
                    Throw(v93);
                    // goto LABEL_4;
                }
                v108.d(0xD7E678C549AE12A1);
                if (NativeSupport.hasException()) {
                    // goto LABEL_94;
                }
                if (0 >= 0xFF) {
                } else {
                    ++v34;
                }
                if (Iterator.class == 0) {
                    // goto LABEL_4;
                }
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (0 != 0) {
                0[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v148 = Long.valueOf(v163);
                v163[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (CFQ.class == 0) {
                    // goto LABEL_4;
                }
                if (self.W == 0) {
                    // goto LABEL_4;
                }
                self.W(v163);
                // goto LABEL_4;
            }
        }
        // label LABEL_152:
        // goto LABEL_153;
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3744d3a0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
     boolean h(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallBooleanMethodA x1, CallNonvirtualVoidMethodA x1, CallStaticIntMethodA x1, CallStaticLongMethodA x1, ExceptionCheck x205, ExceptionClear x22, ExceptionOccurred x55, GetArrayLength x5, GetBooleanField x1, GetObjectArrayElement x3, GetObjectField x7, GetStaticLongField x1, GetStaticObjectField x44, IsInstanceOf x30, IsSameObject x2, NewGlobalRef x19, NewIntArray x1, NewObjectArray
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef37459570  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void v(Object[] arg0) {
            byte v11;
            long v15;
            long v22;
            long v24;
            long v29;
            long v30;
            long v34;
            long v41;
            long v44;
            long v49;
            long v53;
            long v59;
            long v62;
            long v64;
            long v70;
            int v83;
            long v92;
            long v95;
            long v97;
            long v99;
            int v101;
            int v102;
            long v108;
            int v112;
            long v113;
            long v114;
            long v116;
            long v119;
            long v120;
            long v126;
            long v127;
            long v131;
            int v132;
            byte v134;
            long v136;
            long v138;
            long v145;
            long v147;
            long v151;
            long v157;
            long v160;
            long v162;
            long v168;
            long v169;
            long v174;
            long v176;
            long v181;
            long v182;
            long v186;
            long v188;
            long v190;
            long v197;
            long v202;
            long v211;
            long v213;
            long v219;
            long v222;
            long v225;
            long v227;
            long v229;
            long v230;

        if (arg0 == 0) {
            // goto LABEL_75;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_76;
        }
        if (Long.class == 0) {
            // goto LABEL_78;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // label LABEL_31:
            // goto LABEL_76;
        }
        if (Long.class == 0) {
            // goto LABEL_78;
        }
        if (self.longValue == 0) {
            // goto LABEL_78;
        }
        if (arg0[1] == 0) {
            // goto LABEL_75;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_78;
        }
        v15 = arg0[1].longValue();
        if (arg0 == 0) {
            // goto LABEL_75;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_3;
        }
        if (nI.class == 0) {
            // goto LABEL_78;
        }
        if ((arg0[0] instanceof nI) == 0) {
            // label LABEL_74:
            // goto LABEL_31;
        }
        if (CFQ.class == 0) {
            // goto LABEL_78;
        }
        if (CFQ.a == 0) {
            // goto LABEL_78;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_78;
        }
        v22 = CFQ.a ^ v15;
        if (((int)(NativeSupport.raw(90279, v227))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_78;
            }
            if (lookup == 0) {
                // goto LABEL_78;
            }
            v229 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_78;
            }
            // goto LABEL_78;
            if (Class.class == 0) {
                // goto LABEL_78;
            }
            v41 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_78;
            }
            v44 = env;
            NativeSupport.raw(a1, v41, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_78;
            }
            v41[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_78;
            }
            v41[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_78;
            }
            v49 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_78;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_78;
            }
            if (self.findStatic == 0) {
                // goto LABEL_78;
            }
            v229 = v229.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_78;
            }
            // goto LABEL_78;
            if (Class.class == 0) {
                // goto LABEL_78;
            }
            v53 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_78;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_78;
            }
            v59 = GetStaticObjectField(Long.class);
            v53[0] = v59;
            v53[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_78;
            }
            v62 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_78;
            }
            if (Object.class == 0) {
                // goto LABEL_78;
            }
            v64 = new Object[3];
            v64[0] = v229;
            v64[1] = "F";
            v64[2] = v62;
            if (InternalUtil.class == 0) {
                // goto LABEL_78;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_78;
            }
            v227 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_78;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_78;
            }
            v227 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_78;
            }
            v70 = NewGlobalRef(v227);
            v227 = sub_46EF4360ED20(a1, 90279, v70);
        }
        if (Object.class == 0) {
            // goto LABEL_78;
        }
        v24 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_78;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_78;
        }
        v29 = Long.valueOf();
        v24[0] = v29;
        if (NativeSupport.hasException()) {
            // goto LABEL_78;
        }
        v30 = Long.valueOf();
        v24[1] = v30;
        if (NativeSupport.hasException()) {
            // goto LABEL_78;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_78;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_78;
        }
        v34 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_78;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_78;
        }
        v230 = v22 ^ 0x41E11564E607;
        if (v34 == 0) {
            if (arg0[0] != 0) {
                // goto LABEL_60;
            }
            // goto LABEL_78;
        }
        // label LABEL_70:
        if (pC.class == 0) {
            // goto LABEL_78;
        }
        if ((arg0[0] instanceof pC) == 0) {
            // goto LABEL_74;
        }
        if (arg0[0] != 0) {
            // goto LABEL_81;
        }
        while (1) {
            if (v22 >= 0) {
                v112 = -(v22 != 0);
            }
            v225 = v112;
            if (v22 >= 0) {
                // goto LABEL_78;
            }
            v83 = 0 + 1;
            if ((0 + 1) < 0x100) {
        }
            // label LABEL_81:
            if (arg0[0] != 0) {
                // goto LABEL_84;
            }
            v92 = env;
            if (NullPointerException.class == 0) {
                v114 = NativeSupport.raw(a1);
                v116 = env;
                if (RuntimeException.class == 0) {
                    // label LABEL_187:
                    NativeSupport.raw(a1);
                    // label LABEL_207:
                    Throw(v114);
                    // goto LABEL_78;
                }
                if ((NativeSupport.raw(a1, v114, RuntimeException.class)) == 0) {
                    if ((v114 instanceof RuntimeException) != 0) {
                        // goto LABEL_194;
                    }
                    // goto LABEL_207;
                }
                // label LABEL_131:
                if (((int)(NativeSupport.raw(90285, v227))) != 0) {
                    // label LABEL_132:
                    v119 = env;
                    v120 = NativeSupport.raw(a1, 3, Object.class, 0, v24);
                    v120[0] = v114;
                    v126 = Long.valueOf();
                    v120[1] = v126;
                    v127 = Long.valueOf();
                    v120[2] = v127;
                    v131 = InternalUtil.invokeSpread();
                    if (v131 != 0) {
                        Throw();
                        // goto LABEL_190;
                    }
                    // label LABEL_188:
                    v99 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_190;
                    // label LABEL_236:
                    v169 = NativeSupport.raw(a1);
                    // label LABEL_191:
                    v174 = env;
                    v134 = NativeSupport.raw(a1, v169, RuntimeException.class);
                    // goto LABEL_193;
                    NativeSupport.raw(a1);
                    // goto LABEL_207;
                    // label LABEL_190:
                    v169 = NativeSupport.exceptionOccurred();
                    // goto LABEL_191;
                } else {
                    if (Object.class == 0) {
                        // goto LABEL_190;
                    }
                    if (lookup == 0) {
                        // goto LABEL_190;
                    }
                    v136 = Object.lookup();
                    // goto LABEL_190;
                    v119 = env;
                    v138 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v119 = env;
                    NativeSupport.raw(a1, v138, 0, MethodHandles.Lookup.class);
                    v119 = env;
                    NativeSupport.raw(a1, v138, 1, String.class);
                    v119 = env;
                    NativeSupport.raw(a1, v138, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_190;
                    }
                    v145 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_190;
                    }
                    // goto LABEL_190;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_190;
                    }
                    v147 = env;
                    if (self.findStatic == 0) {
                        v169 = NativeSupport.raw(a1);
                        // goto LABEL_191;
                    }
                    v222 = NativeSupport.raw(a1, aBxes);
                    v136.findStatic();
                    // goto LABEL_190;
                    v119 = env;
                    v151 = NativeSupport.raw(a1, 3, Class.class, 0, v222, v145);
                    v119 = env;
                    NativeSupport.raw(a1, v151, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_190;
                    }
                    v99 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_236;
                    }
                    v157 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v151[1] = v157;
                    v151[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_190;
                    }
                    v160 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_190;
                    }
                    v119 = env;
                    v162 = NativeSupport.raw(a1, 3, Object.class, 0, v151);
                    v162[0] = v136;
                    v162[1] = "F";
                    v162[2] = v160;
                    v227 = InternalUtil.invokeMethodHandle();
                    v227 = InternalUtil.spreadOf();
                    v168 = NewGlobalRef(v227);
                    v227 = sub_46EF4360ED20(a1, 90285, v168);
                    // goto LABEL_132;
                    // goto LABEL_190;
                }
                v169 = NativeSupport.raw(a1);
                // goto LABEL_191;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_128;
            }
            // label LABEL_84:
            // label LABEL_128:
            v113 = NativeSupport.exceptionOccurred();
            // goto LABEL_129;
            v97 = env;
            if (nI.U == 0) {
                break;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_128;
            }
            if (v131 != NativeSupport.raw(a1, v95, nI.U)) {
                // goto LABEL_108;
            }
            if (self == 0) {
                v99 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_236;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_190;
                }
            }
            if (CFQ.class == 0) {
                // goto LABEL_190;
            }
            if (self.b == 0) {
                // goto LABEL_190;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_190;
            }
            if (v22 >= 0xD58F29386EA63DCD) {
                v101 = -(v22 != 0xD58F29386EA63DCD);
            }
            if (v22 <= 0xD58F29386EA63DCC) {
                v102 = 0 + 1;
                if (v102 < 0x100) {
        }
                // label LABEL_66:
                if (Queue.class == 0) {
                    // goto LABEL_78;
                }
                if (self.poll == 0) {
                    // goto LABEL_78;
                }
                if (self.b == 0) {
                    // goto LABEL_75;
                }
                v225 = self.b.poll();
                if (NativeSupport.hasException()) {
                    // goto LABEL_78;
                }
                // goto LABEL_70;
            }
            if (Queue.class == 0) {
                // goto LABEL_190;
            }
            if (self.add == 0) {
                // goto LABEL_190;
            }
            if (v225 == 0) {
                // goto LABEL_188;
            }
            v225 = v225.add(arg0[0]);
            if (NativeSupport.hasException()) {
                // goto LABEL_190;
            }
            if (0 == 0) {
                v132 = 0 + 1;
                if (v132 >= 0x100) {
                    // goto LABEL_150;
                }
                // label LABEL_151:
                // label LABEL_60:
                if (arg0[0] == 0) {
                    if (NullPointerException.class == 0) {
                        // goto LABEL_78;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_78;
                    }
                }
                if (nI.class == 0) {
                    // goto LABEL_78;
                }
                if (self.b == 0) {
                    // goto LABEL_78;
                }
                v225 = arg0[0].b;
                if (NativeSupport.hasException()) {
                    // goto LABEL_78;
                }
                // goto LABEL_66;
            }
            // label LABEL_108:
            if (Object.class == 0) {
                // goto LABEL_78;
            }
            // goto LABEL_78;
            if (Long.class == 0) {
                // goto LABEL_78;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_78;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_78;
            }
            v108 = Long.valueOf(v230);
            v230[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_78;
            }
            if (arg0[0] == 0) {
                // goto LABEL_75;
            }
            arg0[0][0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_78;
            }
            if (CFQ.class == 0) {
                // goto LABEL_78;
            }
            if (self.F == 0) {
                // goto LABEL_78;
            }
            if (self == 0) {
                // goto LABEL_75;
            }
            self.F(arg0[0]);
            if (NativeSupport.hasException()) {
                // goto LABEL_78;
            }
            if (0 == 0) {
                v132 = 0 + 1;
                if (v132 >= 0x100) {
                    // label LABEL_150:
                    // goto LABEL_60;
                }
                // goto LABEL_151;
            }
        }
        v113 = NativeSupport.raw(a1);
        // label LABEL_129:
        v116 = env;
        if (RuntimeException.class == 0) {
            // goto LABEL_187;
        }
        if ((NativeSupport.raw(a1, v113, RuntimeException.class)) != 0) {
            // goto LABEL_131;
        }
        v134 = v113 instanceof RuntimeException;
        // label LABEL_193:
        if (v134 == 0) {
            // goto LABEL_207;
        }
        // label LABEL_194:
        if (((int)(NativeSupport.raw(90288, v227))) != 0) {
            // label LABEL_195:
            if (Object.class == 0) {
                // goto LABEL_78;
            }
            v176 = new Object[3];
            v176[0] = v113;
            if (Long.class == 0) {
                // goto LABEL_78;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_78;
            }
            v181 = Long.valueOf();
            v176[1] = v181;
            if (NativeSupport.hasException()) {
                // goto LABEL_78;
            }
            v182 = Long.valueOf();
            v176[2] = v182;
            if (NativeSupport.hasException()) {
                // goto LABEL_78;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_78;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_78;
            }
            v186 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_78;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_78;
            }
            if (v186 != 0) {
                Throw();
                // goto LABEL_78;
            }
            // label LABEL_75:
            // label LABEL_76:
        } else {
            v188 = Object.lookup();
            v190 = new Class[3];
            v190[0] = MethodHandles.Lookup.class;
            v190[1] = String.class;
            v190[2] = MethodType.class;
            v197 = MethodType.methodType();
            v188.findStatic();
            v202 = new Class[3];
            v202[0] = Object.class;
            v202[1] = Long.TYPE;
            v202[2] = Long.TYPE;
            v211 = MethodType.methodType();
            v213 = new Object[3];
            v213[0] = v188;
            v213[1] = "F";
            v213[2] = v211;
            v227 = InternalUtil.invokeMethodHandle();
            v227 = InternalUtil.spreadOf();
            v219 = NewGlobalRef(v227);
            v227 = sub_46EF4360ED20(a1, 90288, v219);
            // goto LABEL_195;
        }
        // label LABEL_78:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3745bfe0  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void N(Object[] arg0) {
            byte v11;
            long v14;
            byte v23;
            long v29;
            long v33;
            long v35;
            long v37;
            long v43;
            long v44;
            long v48;
            long v56;
            long v58;
            long v64;
            long v70;
            long v71;
            long v78;
            long v80;
            long v86;
            long v91;
            long v94;
            long v101;
            long v104;
            long v109;
            long v110;
            long v115;
            long v118;
            long v124;
            long v132;
            long v133;
            long v134;
            long v135;
            long v137;
            long v138;
            long v139;
            long v142;
            long v144;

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
            // goto LABEL_48;
        }
        v14 = arg0[1].longValue();
        if (arg0.length <= 0) {
            // goto LABEL_17;
        }
        if ((arg0[0] instanceof nI) == 0) {
            // label LABEL_20:
            // goto LABEL_49;
        }
        v144 = 2;
        if (arg0.length <= 2) {
            // label LABEL_17:
            // goto LABEL_49;
        }
        v23 = arg0[2] instanceof ToLongFunction;
        if (v23 == 0) {
            // goto LABEL_20;
        }
        v29 = v14 ^ CFQ.a;
        if (arg0[0] == 0) {
            return;
        }
        if (arg0[2] == 0) {
            return;
        }
        v33 = System.currentTimeMillis();
        v35 = arg0[0].b;
        v144 = v29 ^ 0x8FEBBE6AE82;
        if (((int)(NativeSupport.raw(90289, v135))) == 0) {
            v139 = Object.lookup();
            v56 = env;
            v134 = NativeSupport.raw(a1, Boolean.class);
            v58 = new Class[1];
            v58[0] = Object.class;
            v138 = MethodType.methodType();
            v64 = new Class[5];
            v70 = GetStaticObjectField(Long.class);
            v71 = env;
            NativeSupport.raw(a1, v64, 0, v70);
            v64[1] = ToLongFunction.class;
            v64[2] = Long.TYPE;
            v64[3] = nI.class;
            v78 = env;
            NativeSupport.raw(a1, v64, 4);
            v80 = MethodType.methodType();
            v133 = MethodHandleNatives.linkMethodHandleConstant();
            v86 = new Class[1];
            v86[0] = pC.class;
            v137 = MethodType.methodType();
            v91 = new Class[6];
            v94 = env;
            NativeSupport.raw(a1, v91, 0, MethodHandles.Lookup.class);
            v91[1] = String.class;
            v91[2] = MethodType.class;
            v91[3] = MethodType.class;
            v91[4] = MethodHandle.class;
            v91[5] = MethodType.class;
            v101 = MethodType.methodType();
            return;
            v132 = v139.findStatic();
            v104 = new Class[5];
            v104[0] = CFQ.class;
            v109 = env;
            v110 = NativeSupport.raw(a1, Long.class);
            v104[1] = v110;
            v104[2] = ToLongFunction.class;
            v104[3] = Long.TYPE;
            v104[4] = nI.class;
            v115 = MethodType.methodType();
            v118 = new Object[6];
            v118[0] = v139;
            v118[1] = "test";
            v118[2] = v115;
            v118[3] = v138;
            v118[4] = v133;
            v118[5] = v137;
            v135 = InternalUtil.invokeMethodHandle();
            v135 = InternalUtil.spreadOf();
            v124 = NewGlobalRef(v135);
            v135 = sub_46EF4360ED20(a1, 90289, v124);
        }
        v37 = new Object[5];
        v37[0] = self;
        v43 = Long.valueOf();
        v37[1] = v43;
        v37[2] = arg0[2];
        v44 = Long.valueOf();
        v37[3] = v44;
        v37[4] = arg0[0];
        v48 = InternalUtil.invokeSpread();
        if (v35 != 0) {
            v142 = v35.removeIf(v48);
            return;
        }
        // label LABEL_48:
        // label LABEL_49:
    }

    // native EA: 0x46ef3745d590  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void L(Object[] arg0) {
            byte v11;
            long v22;
            long v24;
            long v29;
            long v30;
            long v34;
            int v38;
            long v42;
            long v45;
            long v50;
            long v54;
            long v60;
            long v63;
            long v65;
            long v71;
            long v79;
            int v83;
            long v90;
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
            long v143;
            long v144;
            long v145;
            long v146;
            long v149;

        v145.m256i_i64[0] = arg0;
        v145.m256i_i32[2] = 1;
        if (arg0 == 0) {
            // goto LABEL_61;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_62;
        }
        v145.m256i_i64[0] = arg0[1];
        if (Long.class == 0) {
            // goto LABEL_64;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // label LABEL_31:
            // goto LABEL_62;
        }
        if (Long.class == 0) {
            // goto LABEL_64;
        }
        if (self.longValue == 0) {
            // goto LABEL_64;
        }
        if (v145.m256i_i64[0] == 0) {
            // goto LABEL_61;
        }
        v145.m256i_i64[0] = v145.m256i_i64[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        v145.m256i_i64[0] = arg0;
        v145.m256i_i32[2] = 0;
        if (arg0 == 0) {
            // label LABEL_61:
            // label LABEL_62:
            // goto LABEL_64;
        }
        if ((v145.m256i_i32[2] >= arg0.length) || (v145.m256i_i32[2] < 0)) {
            // goto LABEL_3;
        }
        v145.m256i_i64[0] = arg0[length];
        if (nI.class == 0) {
            // goto LABEL_64;
        }
        if ((v145.m256i_i64[0] instanceof nI) == 0) {
            // goto LABEL_31;
        }
        if (CFQ.class == 0) {
            // goto LABEL_64;
        }
        if (CFQ.a == 0) {
            // goto LABEL_64;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_64;
        }
        v22 = CFQ.a ^ v145.m256i_i64[0];
        v145.m256i_i64[1] = 0x7B19871A1A92;
        v145.m256i_i64[0] = v22;
        if (((int)(NativeSupport.raw(90292, v143))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_64;
            }
            if (lookup == 0) {
                // goto LABEL_64;
            }
            v149 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_64;
            }
            // goto LABEL_64;
            if (Class.class == 0) {
                // goto LABEL_64;
            }
            v42 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_64;
            }
            v45 = env;
            NativeSupport.raw(a1, v42, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_64;
            }
            v42[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_64;
            }
            v42[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_64;
            }
            v50 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_64;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_64;
            }
            if (self.findStatic == 0) {
                // goto LABEL_64;
            }
            v149 = v149.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_64;
            }
            // goto LABEL_64;
            if (Class.class == 0) {
                // goto LABEL_64;
            }
            v54 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_64;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_64;
            }
            v60 = GetStaticObjectField(Long.class);
            v54[0] = v60;
            v54[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_64;
            }
            v63 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_64;
            }
            if (Object.class == 0) {
                // goto LABEL_64;
            }
            v65 = new Object[3];
            v65[0] = v149;
            v65[1] = "F";
            v65[2] = v63;
            if (InternalUtil.class == 0) {
                // goto LABEL_64;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_64;
            }
            v143 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_64;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_64;
            }
            v143 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_64;
            }
            v71 = NewGlobalRef(v143);
            v143 = sub_46EF4360ED20(a1, 90292, v71);
        }
        v24 = new Object[2];
        v29 = Long.valueOf();
        v24[0] = v29;
        v30 = Long.valueOf();
        v24[1] = v30;
        v34 = InternalUtil.invokeSpread();
        v145.m256i_i64[0] = v34;
        if (v34 == 0) {
            if (v145.m256i_i64[0] != 0) {
                // goto LABEL_67;
            }
            // goto LABEL_64;
        }
        while (1) {
            if (v145.m256i_i64[0] == 0) {
                v145.m256i_i64[0] = v22 ^ 0x7B19871A1A92;
                v145.m256i_i64[1] = v145.m256i_i64[0];
                v145.m256i_i32[4] = 2;
                v145.m256i_i64[2] = new Object[v145.m256i_u32[4]];
                if (v145.m256i_i64[2] != 0) {
                    v83 = *(v145.m256i_u64[1]);
                    v145.m256i_i64[1] = v145.m256i_i64[2];
                    v145.m256i_i64[2] = *((v83) + 1);
                    v146 = 1;
                    v145.m256i_i64[3] = v146;
                    if ((*((v83) + 1)) == 0) {
                        // goto LABEL_61;
                    }
                    *((v83) + 1)[0] = /*value unresolved*/ null;
                    *(v145.m256i_u64[1]) = *v145.m256i_i8;
                    v145.m256i_i64[0] = v145.m256i_i64[2];
                    *(v145.m256i_u64[2]) = *(v145.m256i_u64[1]);
                    v145.m256i_i64[1] = v145.m256i_i64[3];
                    v145.m256i_i64[2] = Long.valueOf(v145.m256i_u64[2]);
                    v145.m256i_i32[6] = 0;
                    v145.m256i_i64[2] = v145.m256i_i64[3];
                    v145.m256i_i64[3] = v145.m256i_i64[2];
                    v145.m256i_i64[1][0] = /*value unresolved*/ null;
                    if (self == 0) {
                        // goto LABEL_61;
                    }
                    self.W(v145);
                }
                // goto LABEL_64;
            }
            if (v34 != 0) {
                // goto LABEL_64;
            }
            if (v145.m256i_i64[0] == 0) {
                v79 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_152;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_107;
                }
            }
            if (nI.class == 0) {
                // goto LABEL_107;
            }
            if (self.G == 0) {
                // goto LABEL_107;
            }
            v144 = v145.m256i_i64[0].G;
            if (NativeSupport.hasException()) {
                // goto LABEL_107;
            }
            if (AtomicInteger.class == 0) {
                // goto LABEL_107;
            }
            if (self.decrementAndGet == 0) {
                // goto LABEL_107;
            }
            if (v144 == 0) {
                break;
            }
            v144 = v144.decrementAndGet();
            if (NativeSupport.hasException()) {
                // goto LABEL_107;
            }
            if ((0 + 1) < 0x100) {
                ++v38;
            } else {
                v144 = *((&0) + 1);
            }
            // label LABEL_67:
            if (v145.m256i_i64[0] == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_64;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_64;
                }
            }
            if (nI.class == 0) {
                // goto LABEL_64;
            }
            if (self.b == 0) {
                // goto LABEL_64;
            }
            v144 = v145.m256i_i64[0].b;
            if (NativeSupport.hasException()) {
                // goto LABEL_64;
            }
            if (Queue.class == 0) {
                // goto LABEL_64;
            }
            if (self.poll == 0) {
                // goto LABEL_64;
            }
            if (v144 == 0) {
                // goto LABEL_61;
            }
            v144 = v144.poll();
            if (NativeSupport.hasException()) {
                // goto LABEL_64;
            }
        }
        v79 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_107:
            v90 = NativeSupport.exceptionOccurred();
        } else {
            // label LABEL_152:
            v90 = NativeSupport.raw(a1);
        }
        v93 = env;
        if (RuntimeException.class != 0) {
            if ((NativeSupport.raw(a1, v90, RuntimeException.class)) != 0) {
                v145.m256i_i64[0] = 0x44C267AE5B4C8185;
                v145.m256i_i64[1] = v22;
                if (((int)(NativeSupport.raw(90301, v143))) != 0) {
                    // goto LABEL_111;
                }
                v107 = Object.lookup();
                v109 = new Class[3];
                v109[0] = MethodHandles.Lookup.class;
                v109[1] = String.class;
                v109[2] = MethodType.class;
                v116 = MethodType.methodType();
                v107.findStatic();
                v121 = new Class[3];
                v121[0] = Object.class;
                v121[1] = Long.TYPE;
                v121[2] = Long.TYPE;
                v130 = MethodType.methodType();
                v132 = new Object[3];
                v132[0] = v107;
                v132[1] = "F";
                v132[2] = v130;
                v143 = InternalUtil.invokeMethodHandle();
                v143 = InternalUtil.spreadOf();
                v138 = NewGlobalRef(v143);
                v143 = sub_46EF4360ED20(a1, 90301, v138);
                // label LABEL_111:
                v95 = new Object[3];
                v95[0] = v90;
                v100 = Long.valueOf();
                v95[1] = v100;
                v101 = Long.valueOf();
                v95[2] = v101;
                v105 = InternalUtil.invokeSpread();
                if (v105 == 0) {
                    // goto LABEL_61;
                }
                Throw();
                // goto LABEL_64;
            }
        } else {
            NativeSupport.raw(a1);
        }
        Throw(v90);
        // label LABEL_64:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3745f090  (([Ljava/lang/Object;)V)
    // lift confidence: low
     void d(Object[] arg0) {
            byte v13;
            long v17;
            long v24;
            long v26;
            long v31;
            long v32;
            long v36;
            long v39;
            long v43;
            long v47;
            long v51;
            long v61;
            long v64;
            long v65;
            long v78;
            long v79;
            long v84;
            long v86;
            long v89;
            long v95;
            long v98;
            long v104;
            long v107;
            long v109;
            long v115;
            long v116;
            long v117;
            long v119;
            long v122;
            long v124;
            long v127;
            long v132;
            long v142;
            long v149;
            long v151;
            long v157;
            long v159;
            long v162;
            long v167;
            long v168;
            long v172;
            long v173;
            long v177;
            long v179;
            long v186;
            long v191;
            long v200;
            long v202;
            long v208;
            long v210;
            long v211;
            long v217;
            long v218;
            long v222;
            long v224;
            long v225;
            long v227;
            long v234;
            long v236;
            long v240;
            long v245;
            long v247;
            long v250;
            long v252;
            long v258;
            long v260;
            long v265;
            long v268;
            long v271;
            long v276;
            long v277;
            long v285;
            long v286;
            long v291;
            long v295;
            long v296;
            long v298;
            long v299;
            long v301;
            long v305;
            long v307;
            long v308;
            long v315;
            long v317;
            long v321;
            long v326;
            long v328;
            long v331;
            long v333;
            byte v340;
            long v341;
            long v342;
            long v344;
            long v350;
            long v351;
            long v355;
            long v359;
            long v361;
            long v368;
            long v373;
            long v382;
            long v384;
            long v390;
            long v392;
            long v397;
            long v398;
            long v402;
            long v408;
            long v409;
            long v413;
            Object[] v414 = new Object[5];
            long v415;
            long v416;
            long v417;

        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_5;
        }
        if ((arg0[1] instanceof K3) == 0) {
            // label LABEL_108:
            // label LABEL_5:
            return;
        }
        if (arg0.length <= 2) {
            // goto LABEL_3;
        }
        v13 = arg0[2] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_108;
        }
        if (arg0[2] == 0) {
            // goto LABEL_188;
        }
        v17 = arg0[2].longValue();
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_189;
        }
        if ((arg0[0] instanceof nI) == 0) {
            // goto LABEL_189;
        }
        v24 = CFQ.a ^ v17;
        if (((int)(NativeSupport.raw(90294, v415))) == 0) {
            v84 = Object.lookup();
            return;
            v86 = new Class[3];
            v89 = env;
            NativeSupport.raw(a1, v86, 0, MethodHandles.Lookup.class);
            v86[1] = String.class;
            v86[2] = MethodType.class;
            v95 = MethodType.methodType();
            v416 = v84.findStatic();
            return;
            v98 = new Class[2];
            v104 = GetStaticObjectField(Long.class);
            v98[0] = v104;
            v98[1] = Long.TYPE;
            v107 = MethodType.methodType();
            v109 = new Object[3];
            v109[0] = v84;
            v109[1] = "F";
            v109[2] = v107;
            v415 = InternalUtil.invokeMethodHandle();
            v415 = InternalUtil.spreadOf();
            v115 = NewGlobalRef(v415);
            v415 = sub_46EF4360ED20(a1, 90294, v115);
        }
        v26 = new Object[2];
        v31 = Long.valueOf();
        v26[0] = v31;
        v32 = Long.valueOf();
        v26[1] = v32;
        v36 = InternalUtil.invokeSpread();
        if (v36 != 0) {
            // goto LABEL_36;
        }
        if (arg0[0] == 0) {
            return;
        }
        v117 = NativeSupport.exceptionOccurred();
        v159 = env;
        if (RuntimeException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_193;
        }
        if ((NativeSupport.raw(a1, v117, RuntimeException.class)) != 0) {
            // label LABEL_176:
            if (((int)(NativeSupport.raw(90298, v415))) == 0) {
                v177 = Object.lookup();
                return;
                v179 = new Class[3];
                v179[0] = MethodHandles.Lookup.class;
                v179[1] = String.class;
                v179[2] = MethodType.class;
                v186 = MethodType.methodType();
                return;
                v177.findStatic();
                return;
                v191 = new Class[3];
                v191[0] = Object.class;
                v191[1] = Long.TYPE;
                v191[2] = Long.TYPE;
                v200 = MethodType.methodType();
                v202 = new Object[3];
                v202[0] = v177;
                v202[1] = "F";
                v202[2] = v200;
                v415 = InternalUtil.invokeMethodHandle();
                v415 = InternalUtil.spreadOf();
                v208 = NewGlobalRef(v415);
                v415 = sub_46EF4360ED20(a1, 90298, v208);
            }
            v162 = new Object[3];
            v162[0] = v117;
            v167 = Long.valueOf();
            v162[1] = v167;
            v168 = Long.valueOf();
            v162[2] = v168;
            v172 = InternalUtil.invokeSpread();
            if (v172 != 0) {
                // goto LABEL_187;
            }
            // goto LABEL_188;
        }
        if ((v117 instanceof RuntimeException) == 0) {
            // goto LABEL_193;
        }
        // label LABEL_226:
        if (((int)(NativeSupport.raw(90297, v415))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_243;
            }
            if (lookup == 0) {
                // goto LABEL_243;
            }
            v224 = Object.lookup();
            // goto LABEL_243;
            v210 = env;
            if (Class.class == 0) {
                // goto LABEL_269;
            }
            v227 = NativeSupport.raw(a1, 3, Class.class, 0);
            v210 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_269;
            }
            NativeSupport.raw(a1, v227, 0, MethodHandles.Lookup.class);
            v210 = env;
            if (String.class == 0) {
                // goto LABEL_269;
            }
            NativeSupport.raw(a1, v227, 1, String.class);
            v210 = env;
            if (MethodType.class == 0) {
                // goto LABEL_269;
            }
            NativeSupport.raw(a1, v227, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_243;
            }
            v234 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_243;
            }
            // goto LABEL_243;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_243;
            }
            v236 = env;
            if (self.findStatic == 0) {
                v225 = NativeSupport.raw(a1);
                // goto LABEL_270;
            }
            v408 = NativeSupport.raw(a1, aBxes);
            v224.findStatic();
            // goto LABEL_243;
            v210 = env;
            if (Class.class == 0) {
                // goto LABEL_269;
            }
            v240 = NativeSupport.raw(a1, 3, Class.class, 0, v408, v234);
            v210 = env;
            if (Object.class == 0) {
                // goto LABEL_269;
            }
            NativeSupport.raw(a1, v240, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_243;
            }
            v245 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_282;
            }
            v247 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v240[1] = v247;
            v240[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_243;
            }
            v250 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_243;
            }
            v210 = env;
            if (Object.class == 0) {
                // label LABEL_269:
                v225 = NativeSupport.raw(a1);
                // goto LABEL_270;
            }
            v252 = NativeSupport.raw(a1, 3, Object.class, 0, v240);
            v252[0] = v224;
            v252[1] = "F";
            v252[2] = v250;
            if (InternalUtil.class == 0) {
                // goto LABEL_243;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_243;
            }
            v415 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_243;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_243;
            }
            v415 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_243;
            }
            v258 = NewGlobalRef(v415);
            v415 = sub_46EF4360ED20(a1, 90297, v258);
        }
        v210 = env;
        v211 = NativeSupport.raw(a1, 3, Object.class, 0, v26);
        v211[0] = v117;
        if (Long.class == 0) {
            // goto LABEL_243;
        }
        if (Long.class == 0) {
            // goto LABEL_243;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_243;
        }
        v217 = Long.valueOf();
        v211[1] = v217;
        if (NativeSupport.hasException()) {
            // goto LABEL_243;
        }
        v218 = Long.valueOf();
        v211[2] = v218;
        if (NativeSupport.hasException()) {
            // goto LABEL_243;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_243;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_243;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_243;
        }
        v222 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_243;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_243;
        }
        if (v222 != 0) {
            Throw();
            // label LABEL_243:
            v225 = NativeSupport.exceptionOccurred();
            // label LABEL_270:
            v260 = env;
            if (RuntimeException.class == 0) {
                // goto LABEL_453;
            }
            if ((NativeSupport.raw(a1, v225, RuntimeException.class)) == 0) {
                // goto LABEL_193;
            }
            // goto LABEL_176;
        }
        v245 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_243;
        // label LABEL_282:
        v225 = NativeSupport.raw(a1);
        // goto LABEL_270;
        // goto LABEL_269;
        v413 = NativeSupport.getField(v222, v116);
        if (NativeSupport.hasException()) {
            v117 = NativeSupport.exceptionOccurred();
            v119 = env;
            if (RuntimeException.class == 0) {
                // goto LABEL_381;
            }
            if ((NativeSupport.raw(a1, v117, RuntimeException.class)) != 0) {
                // goto LABEL_176;
            }
            if ((v117 instanceof RuntimeException) == 0) {
                // goto LABEL_382;
            }
            // goto LABEL_226;
        }
        if (((int)v413) != 0) {
            return;
        }
        // label LABEL_36:
        if (((int)(NativeSupport.raw(90300, v415))) == 0) {
            v122 = Object.lookup();
            return;
            v124 = new Class[3];
            v127 = env;
            NativeSupport.raw(a1, v124, 0, MethodHandles.Lookup.class);
            v124[1] = String.class;
            v124[2] = MethodType.class;
            v132 = MethodType.methodType();
            v417 = v122.findStatic();
            v142 = new Class[2];
            v142[0] = Integer.TYPE;
            v142[1] = Long.TYPE;
            v149 = MethodType.methodType();
            v151 = new Object[3];
            v151[0] = v122;
            v151[1] = "d";
            v151[2] = v149;
            v415 = InternalUtil.invokeMethodHandle();
            v415 = InternalUtil.spreadOf();
            v157 = NewGlobalRef(v415);
            v415 = sub_46EF4360ED20(a1, 90300, v157);
        }
        v39 = new Object[2];
        v43 = Integer.valueOf();
        v39[0] = v43;
        v47 = Long.valueOf();
        v39[1] = v47;
        v51 = InternalUtil.invokeSpread();
        arg0[0].Q = LOBYTE(v51.intValue());
        if (self.J == 0) {
            // goto LABEL_451;
        }
        v413 = self.J.remove(arg0[0]);
        if (self == 0) {
        }
        if (self.M == 0) {
        }
        if (self == 0) {
            v61 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_289;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_286;
            }
        }
        if (CFQ.class == 0) {
            // goto LABEL_286;
        }
        if (self.M == 0) {
            // goto LABEL_286;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_293;
        }
        v64 = env;
        if (Kg.class == 0) {
            v265 = NativeSupport.raw(a1);
            // goto LABEL_290;
        }
        v65 = NativeSupport.raw(a1, Kg.class);
        if (v65 == 0) {
            // goto LABEL_286;
        }
        if (arg0[0] == 0) {
            v61 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_289;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_286;
            }
        }
        if (nI.class == 0) {
            // goto LABEL_286;
        }
        if (self.V == 0) {
            // goto LABEL_286;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_293;
        }
        if (arg0[0] != 0) {
            // label LABEL_87:
            if (NativeSupport.hasException()) {
                // goto LABEL_293;
            }
            if (v65 != 0) {
                super.<init>(arg0[0].V, arg0[0].W);
                if (NativeSupport.hasException()) {
                    // goto LABEL_293;
                }
                if (Map.class == 0) {
                    // goto LABEL_293;
                }
                if (self.remove == 0) {
                    // goto LABEL_293;
                }
                if (self.M != 0) {
                    v413 = self.M.remove(v65, arg0[0]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_293;
                    }
                    if (self.M != 0) {
                        // goto LABEL_101;
                    }
                    v61 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_101:
                    if (K3.class == 0) {
                        v117 = NativeSupport.exceptionOccurred();
                        v260 = env;
                        if (RuntimeException.class == 0) {
                            // goto LABEL_453;
                        }
                        if ((NativeSupport.raw(a1, v117, RuntimeException.class)) == 0) {
                            // goto LABEL_193;
                        }
                        // label LABEL_352:
                        if (((int)(NativeSupport.raw(90334, v415))) != 0) {
                            // goto LABEL_391;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_408;
                        }
                        if (lookup == 0) {
                            // goto LABEL_408;
                        }
                        v305 = Object.lookup();
                        // goto LABEL_408;
                        v307 = env;
                        if (Class.class == 0) {
                            // goto LABEL_405;
                        }
                        v308 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v307 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_405;
                        }
                        NativeSupport.raw(a1, v308, 0, MethodHandles.Lookup.class);
                        v307 = env;
                        if (String.class == 0) {
                            // goto LABEL_405;
                        }
                        NativeSupport.raw(a1, v308, 1, String.class);
                        v307 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_405;
                        }
                        NativeSupport.raw(a1, v308, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_408;
                        }
                        v315 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_380;
                        }
                        // goto LABEL_408;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_408;
                        }
                        v317 = env;
                        if (self.findStatic == 0) {
                            v341 = NativeSupport.raw(a1);
                            // goto LABEL_410;
                        }
                        v409 = NativeSupport.raw(a1, aBxes);
                        v305.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_380;
                        }
                        // goto LABEL_408;
                        v307 = env;
                        if (Class.class == 0) {
                            // goto LABEL_405;
                        }
                        v321 = NativeSupport.raw(a1, 3, Class.class, 0, v409, v315);
                        v307 = env;
                        if (Object.class == 0) {
                            // goto LABEL_405;
                        }
                        NativeSupport.raw(a1, v321, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_408;
                        }
                        v326 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_409;
                        }
                        v328 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v321[1] = v328;
                        v321[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // label LABEL_408:
                            v341 = NativeSupport.exceptionOccurred();
                            // goto LABEL_410;
                        }
                        v331 = MethodType.methodType();
                        v307 = env;
                        if (Object.class == 0) {
                            // goto LABEL_405;
                        }
                        v333 = NativeSupport.raw(a1, 3, Object.class, 0, v321);
                        v333[0] = v305;
                        v333[1] = "F";
                        v333[2] = v331;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_380;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_380;
                        }
                        v415 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_380;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_380;
                        }
                        v415 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_380;
                        }
                        v342 = NewGlobalRef(v415);
                        v415 = sub_46EF4360ED20(a1, 90334, v342);
                        // label LABEL_391:
                        v307 = env;
                        v344 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v344[0] = v117;
                        if (Long.class == 0) {
                            // goto LABEL_408;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_408;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_408;
                        }
                        v350 = Long.valueOf();
                        v344[1] = v350;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_408;
                        }
                        v351 = Long.valueOf();
                        v344[2] = v351;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_408;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_408;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_408;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_408;
                        }
                        v355 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_408;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_408;
                        }
                        if (v355 != 0) {
                            Throw();
                            // goto LABEL_408;
                        }
                        v326 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_408;
                        // label LABEL_409:
                        v341 = NativeSupport.raw(a1);
                        // label LABEL_410:
                        v260 = env;
                        if ((NativeSupport.raw(a1, v341, RuntimeException.class)) != 0) {
                            // label LABEL_412:
                            if (((int)(NativeSupport.raw(90337, v415))) == 0) {
                                v359 = Object.lookup();
                                return;
                                v361 = new Class[3];
                                v361[0] = MethodHandles.Lookup.class;
                                v361[1] = String.class;
                                v361[2] = MethodType.class;
                                v368 = MethodType.methodType();
                                return;
                                v359.findStatic();
                                return;
                                v373 = new Class[3];
                                v373[0] = Object.class;
                                v373[1] = Long.TYPE;
                                v373[2] = Long.TYPE;
                                v382 = MethodType.methodType();
                                v384 = new Object[3];
                                v384[0] = v359;
                                v384[1] = "F";
                                v384[2] = v382;
                                v415 = InternalUtil.invokeMethodHandle();
                                v415 = InternalUtil.spreadOf();
                                v390 = NewGlobalRef(v415);
                                v415 = sub_46EF4360ED20(a1, 90337, v390);
                            }
                            v392 = new Object[3];
                            v392[0] = v341;
                            v397 = Long.valueOf();
                            v392[1] = v397;
                            v398 = Long.valueOf();
                            v392[2] = v398;
                            v402 = InternalUtil.invokeSpread();
                            if (v402 == 0) {
                                // goto LABEL_451;
                            }
                            // label LABEL_187:
                            v173 = env;
                            // goto LABEL_194;
                        }
                        // label LABEL_193:
                        v173 = env;
                        // goto LABEL_194;
                        // label LABEL_453:
                        NativeSupport.raw(a1);
                        // goto LABEL_193;
                        // label LABEL_405:
                        v341 = NativeSupport.raw(a1);
                        // goto LABEL_410;
                        // label LABEL_380:
                        v299 = NativeSupport.exceptionOccurred();
                        // goto LABEL_384;
                    }
                    v78 = env;
                    if (K3.T == 0) {
                        v79 = NativeSupport.raw(a1);
                        // goto LABEL_298;
                    }
                    if (v402 != NativeSupport.raw(a1, K3.class, K3.T)) {
                        // label LABEL_316:
                        if (Object.class == 0) {
                            // goto LABEL_380;
                        }
                        // goto LABEL_380;
                        if (Long.class == 0) {
                            // goto LABEL_380;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_380;
                        }
                        v285 = env;
                        if (Long.valueOf == 0) {
                            v299 = NativeSupport.raw(a1);
                            // goto LABEL_384;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_380;
                        }
                        v286 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] v24 ^ 0x1A9644667670[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_380;
                        }
                        if (arg0[0] != 0) {
                            arg0[0][0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_380;
                            }
                            if (CFQ.class == 0) {
                                // goto LABEL_380;
                            }
                            if (self.L == 0) {
                                // goto LABEL_380;
                            }
                            self.L(arg0[0]);
                            return;
                            // goto LABEL_380;
                        }
                        v301 = env;
                        if (NullPointerException.class == 0) {
                            v299 = NativeSupport.raw(a1);
                            // label LABEL_384:
                            v271 = env;
                            v340 = NativeSupport.raw(a1, v299, RuntimeException.class);
                            // goto LABEL_387;
                            // goto LABEL_404;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_380;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_345;
                    }
                    // goto LABEL_345;
                    if (Long.class == 0) {
                        // goto LABEL_345;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_345;
                    }
                    v276 = env;
                    if (Long.valueOf == 0) {
                        v296 = NativeSupport.raw(a1);
                        // goto LABEL_350;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_345;
                    }
                    v277 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] v24 ^ 0x6A140807A216[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_345;
                    }
                    if (arg0[0] != 0) {
                        arg0[0][0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_345;
                        }
                        if (CFQ.class == 0) {
                            // goto LABEL_345;
                        }
                        if (self.v == 0) {
                            // goto LABEL_345;
                        }
                        self.v(arg0[0]);
                        if (v36 == 0) {
                            return;
                        }
                        // goto LABEL_316;
                        // goto LABEL_345;
                    }
                    v298 = env;
                    if (NullPointerException.class == 0) {
                        v296 = NativeSupport.raw(a1);
                        // label LABEL_350:
                        v119 = env;
                        if ((NativeSupport.raw(a1, v296, RuntimeException.class)) == 0) {
                            v340 = v296 instanceof RuntimeException;
                            // label LABEL_387:
                            if (v340 == 0) {
                                // goto LABEL_382;
                            }
                            // goto LABEL_412;
                        }
                        // goto LABEL_352;
                        // label LABEL_381:
                        NativeSupport.raw(a1);
                        // label LABEL_382:
                        Throw(v296);
                        return;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_345:
                    v296 = NativeSupport.exceptionOccurred();
                    // goto LABEL_350;
                    v79 = NativeSupport.exceptionOccurred();
                    // label LABEL_298:
                    v271 = env;
                    if (RuntimeException.class == 0) {
                        // label LABEL_404:
                        NativeSupport.raw(a1);
                        // goto LABEL_382;
                    }
                    if ((NativeSupport.raw(a1, v79, RuntimeException.class)) == 0) {
                        // goto LABEL_382;
                    }
                    // goto LABEL_352;
                    // label LABEL_293:
                    v268 = NativeSupport.exceptionOccurred();
                    // label LABEL_331:
                    while (1) {
                        // label LABEL_335:
                        if (self.M != 0) {
                            // goto LABEL_332;
                        }
                        v295 = env;
                        break;
                        v291 = NativeSupport.raw(a1);
                        // label LABEL_334:
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_332:
                    if (v291 != 0) {
                        v173 = env;
                        // label LABEL_194:
                        NativeSupport.raw(a1);
                        return;
                    }
                    // label LABEL_451:
                    return;
                    v291 = NativeSupport.exceptionOccurred();
                    // goto LABEL_334;
                    // label LABEL_330:
                    v268 = NativeSupport.raw(a1);
                    // goto LABEL_331;
                }
                v61 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_330;
                }
                // label LABEL_292:
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_293;
            }
            v61 = env;
            // goto LABEL_292;
            // goto LABEL_289;
            // goto LABEL_286;
        }
        v61 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_87;
        // label LABEL_286:
        v265 = NativeSupport.exceptionOccurred();
        // label LABEL_290:
        // goto LABEL_335;
        // label LABEL_289:
        v265 = NativeSupport.raw(a1);
        // goto LABEL_290;
    }

    // native EA: 0x46ef37463fa0  (([Ljava/lang/Object;)La/nI;)
    // lift confidence: low
    private nI d(Object[] arg0) {
        Object[] stack = new Object[256];
            byte v15;
            long v19;
            long v31;
            long v35;
            long v37;
            long v44;
            long v47;
            long v49;
            long v51;
            long v52;
            long v59;
            long v61;
            long v65;
            long v70;
            long v72;
            long v76;
            long v78;
            long v84;
            long v89;
            long v94;
            long v100;
            long v108;
            long v109;
            int v112;
            int v113;
            long v128;
            long v129;
            long v135;
            long v136;
            long v140;
            long v145;
            long v146;
            long v149;
            long v152;
            long v156;
            long v160;
            long v164;
            long v166;
            long v169;
            long v171;
            long v177;
            long v180;
            long v185;
            long v186;
            long v190;
            long v192;
            long v194;
            long v201;
            long v206;
            long v212;
            long v215;
            long v217;
            long i;
            long v226;
            long v234;
            long v236;
            long v237;
            long v239;
            long v241;
            long v242;
            long v243;
            long v245;
            long v250;

        if (arg0 == 0) {
            // goto LABEL_281;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_282;
        }
        if ((arg0[2] instanceof Priority) == 0) {
            // goto LABEL_87;
        }
        if (arg0.length <= 3) {
            // goto LABEL_3;
        }
        if ((arg0[3] instanceof Predicate) == 0) {
            // goto LABEL_87;
        }
        if (arg0.length <= 5) {
            // goto LABEL_3;
        }
        v15 = arg0[5] instanceof Long;
        if (v15 == 0) {
            // goto LABEL_88;
        }
        if (arg0[5] == 0) {
            // goto LABEL_281;
        }
        v19 = arg0[5].longValue();
        if (arg0 == 0) {
            // goto LABEL_281;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[1] instanceof Ne) == 0) {
            // label LABEL_87:
            // label LABEL_88:
            // goto LABEL_282;
        }
        if ((((int)4) >= arg0.length) || (((int)4) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[4] instanceof K3) == 0) {
            // goto LABEL_87;
        }
        if (arg0 == 0) {
            // goto LABEL_281;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_3;
        }
        v245 = CFQ.a ^ v19;
        v31 = (CFQ.a ^ v19) ^ 0x27B18531ACE1;
        if (self.M != 0) {
            // label LABEL_36:
            v35 = env;
            if (Kg.class == 0) {
                v89 = NativeSupport.raw(a1);
                // label LABEL_101:
                // goto LABEL_271;
            }
            v37 = NativeSupport.raw(a1, Kg.class);
            // label LABEL_100:
            v89 = NativeSupport.exceptionOccurred();
            // goto LABEL_101;
            if (self.M == 0) {
                // goto LABEL_97;
            }
            super.method(0x27B18531ACE1, 48);
            if (NativeSupport.hasException()) {
                // goto LABEL_273;
            }
            if (self == 0) {
                v94 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_105;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_100;
                }
            }
            if (CFQ.class == 0) {
                // goto LABEL_100;
            }
            if (self.M == 0) {
                // goto LABEL_100;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_273;
            }
            if (Map.class == 0) {
                // goto LABEL_100;
            }
            if (self.get == 0) {
                // goto LABEL_100;
            }
            if (self.M != 0) {
                v239 = self.M.get(v37);
                if (NativeSupport.hasException()) {
                    // goto LABEL_273;
                }
                if (nI.class == 0) {
                    // goto LABEL_100;
                }
                if ((v239 instanceof nI) != 0) {
                    if (v239 == 0) {
                        // goto LABEL_122;
                    }
                    if (nI.class == 0) {
                        // goto LABEL_55;
                    }
                    if (self.J == 0) {
                        // goto LABEL_55;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_55;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_55;
                    }
                    // goto LABEL_55;
                    if (Long.class == 0) {
                        // goto LABEL_55;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_55;
                    }
                    v100 = env;
                    if (Long.valueOf != 0) {
                        if (NativeSupport.hasException()) {
                            // goto LABEL_55;
                        }
                        v31[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_55;
                        }
                        if (v239.J != 0) {
                            v239.J[0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // label LABEL_55:
                                v44 = NativeSupport.exceptionOccurred();
                                // goto LABEL_56;
                            }
                            if (v239 != 0) {
                                v239[0] = /*value unresolved*/ null;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_55;
                                }
                                if (CFQ.class == 0) {
                                    // goto LABEL_55;
                                }
                                if (self.d == 0) {
                                    // goto LABEL_55;
                                }
                                self.d(v239);
                                // label LABEL_122:
                                v108 = env;
                                v109 = NativeSupport.raw(a1, nI.class);
                                if (v109 == 0) {
                                    // goto LABEL_181;
                                }
                                if (arg0[2] != 0) {
                                    // label LABEL_126:
                                    v241.m256i_i64[0] = arg0[4];
                                    if (arg0[4] == 0) {
                                        if (K3.class == 0) {
                                            // goto LABEL_273;
                                        }
                                        v70 = env;
                                        if (K3.T == 0) {
                                            // goto LABEL_278;
                                        }
                                        v241.m256i_i64[0] = NativeSupport.raw(a1, K3.class, K3.T);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_273;
                                        }
                                    }
                                    v241.m256i_i64[1] = self;
                                    v241.m256i_i64[2] = self;
                                    if (self == 0) {
                                        v70 = env;
                                        if (NullPointerException.class == 0) {
                                            // goto LABEL_278;
                                        }
                                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_273;
                                        }
                                    }
                                    if (CFQ.class == 0) {
                                        // goto LABEL_273;
                                    }
                                    if (self.w == 0) {
                                        // goto LABEL_273;
                                    }
                                    v241.m256i_i64[2] = v241.m256i_i64[2].w;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_273;
                                    }
                                    *(v241.m256i_u64[2]) = *(v241.m256i_u64[1]);
                                    v241.m256i_i64[1] = v241.m256i_i64[3];
                                    ++v241.m256i_i64[3];
                                    v112 = *(v241.m256i_u64[2]);
                                    if (v241.m256i_i64[2] == 0) {
                                        v70 = env;
                                        if (NullPointerException.class == 0) {
                                            // goto LABEL_278;
                                        }
                                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_273;
                                        }
                                        v112 = *(v241.m256i_u64[2]);
                                    }
                                    v112.w = *((v112) + 1);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_273;
                                    }
                                    v113 = *v241.m256i_i8;
                                    arg0[2] = arg0[1];
                                    v241.m256i_i32[0] = (v245 ^ 0xA6599E3966) >> 16;
                                    v241.m256i_i64[1] = arg0[3];
                                    *(v241.m256i_u64[2]) = v113;
                                    v242 = ((int)v245) ^ 0x3966;
                                    if (nI.class == 0) {
                                        // goto LABEL_273;
                                    }
                                    if (self. >= init>) {
                                        // goto LABEL_273;
                                    }
                                    if (v109 != 0) {
                                        super.<init>(self, arg0[0], HIWORD(v245), arg0[2], arg0[3], stack[6], stack[7], stack[8], stack[9], stack[10]);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_273;
                                        }
                                        if (self == 0) {
                                            v70 = env;
                                            if (NullPointerException.class == 0) {
                                                // goto LABEL_278;
                                            }
                                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_273;
                                            }
                                        }
                                        if (CFQ.class == 0) {
                                            // goto LABEL_273;
                                        }
                                        if (self.J == 0) {
                                            // goto LABEL_273;
                                        }
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_273;
                                        }
                                        if (List.class == 0) {
                                            // goto LABEL_273;
                                        }
                                        if (self.add == 0) {
                                            // goto LABEL_273;
                                        }
                                        if (self.J != 0) {
                                            v239 = self.J.add(v109);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_273;
                                            }
                                            if (self == 0) {
                                                v70 = env;
                                                if (NullPointerException.class == 0) {
                                                    // goto LABEL_278;
                                                }
                                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_273;
                                                }
                                            }
                                            if (CFQ.class == 0) {
                                                // goto LABEL_273;
                                            }
                                            if (self.M == 0) {
                                                // goto LABEL_273;
                                            }
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_273;
                                            }
                                            if (Map.class == 0) {
                                                // goto LABEL_273;
                                            }
                                            if (self.put == 0) {
                                                // goto LABEL_273;
                                            }
                                            if (self.M != 0) {
                                                v239 = self.M.put(v37, v109);
                                                if (self.M == 0) {
                                                    v70 = env;
                                                    if (NullPointerException.class == 0) {
                                                        // goto LABEL_278;
                                                    }
                                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_273;
                                                    }
                                                }
                                                return null;
                                                // label LABEL_273:
                                                i = NativeSupport.exceptionOccurred();
                                                // goto LABEL_274;
                                            }
                                        }
                                    }
                                    // label LABEL_263:
                                    v70 = env;
                                    if (NullPointerException.class == 0) {
                                        // goto LABEL_278;
                                    }
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    // goto LABEL_273;
                                }
                                if (((int)(NativeSupport.raw(90335, v243))) != 0) {
                                    // label LABEL_162:
                                    v128 = env;
                                    v129 = NativeSupport.raw(a1, 2, Object.class, 0);
                                    v135 = Long.valueOf();
                                    v129[0] = v135;
                                    v136 = Long.valueOf();
                                    v129[1] = v136;
                                    v140 = InternalUtil.invokeSpread();
                                    // goto LABEL_126;
                                    // goto LABEL_181;
                                    // goto LABEL_257;
                                }
                                // label LABEL_181:
                                v146 = NativeSupport.exceptionOccurred();
                                // goto LABEL_211;
                                v128 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_257;
                                }
                                v149 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v128 = env;
                                // label LABEL_257:
                                v146 = NativeSupport.raw(a1);
                                // goto LABEL_211;
                                NativeSupport.raw(a1, v149, 2, v152);
                                if (methodType == 0) {
                                    // goto LABEL_181;
                                }
                                v156 = Object.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_181;
                                }
                                // goto LABEL_181;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_181;
                                }
                                v108 = env;
                                v236 = NativeSupport.raw(a1, aBxes);
                                v250 = v145.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_181;
                                }
                                if (Priority.class == 0) {
                                    // goto LABEL_181;
                                }
                                v128 = env;
                                v160 = NativeSupport.raw(a1, 2, Class.class, 0, v236, v156);
                                if (Long.class == 0) {
                                    // goto LABEL_181;
                                }
                                v164 = env;
                                if (Long.TYPE == 0) {
                                    v146 = NativeSupport.raw(a1);
                                    // label LABEL_211:
                                    v47 = env;
                                    if ((NativeSupport.raw(a1, v146, RuntimeException.class)) != 0) {
                                        if (((int)(NativeSupport.raw(90338, v243))) != 0) {
                                            // goto LABEL_214;
                                        }
                                        if (Object.class == 0) {
                                            // goto LABEL_273;
                                        }
                                        if (lookup == 0) {
                                            // goto LABEL_273;
                                        }
                                        v192 = Object.lookup();
                                        // goto LABEL_273;
                                        v51 = env;
                                        if (Class.class == 0) {
                                            // goto LABEL_256;
                                        }
                                        v194 = NativeSupport.raw(a1, 3, Class.class, 0);
                                        v51 = env;
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_256;
                                        }
                                        NativeSupport.raw(a1, v194, 0, MethodHandles.Lookup.class);
                                        v51 = env;
                                        if (String.class == 0) {
                                            // goto LABEL_256;
                                        }
                                        NativeSupport.raw(a1, v194, 1, String.class);
                                        v51 = env;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_256;
                                        }
                                        NativeSupport.raw(a1, v194, 2, MethodType.class);
                                        if (MethodType.methodType == 0) {
                                            // goto LABEL_273;
                                        }
                                        v201 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_273;
                                        }
                                        // goto LABEL_273;
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_273;
                                        }
                                        v61 = env;
                                        v237 = NativeSupport.raw(a1, aBxes);
                                        v192.findStatic();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_273;
                                        }
                                        if (Exception.class == 0) {
                                            // goto LABEL_273;
                                        }
                                        v51 = env;
                                        v206 = NativeSupport.raw(a1, 3, Class.class, 0, v237, v201);
                                        v51 = env;
                                        NativeSupport.raw(a1, v206, 0, Object.class);
                                        if (Long.class == 0) {
                                            // goto LABEL_273;
                                        }
                                        v70 = env;
                                        if (Long.TYPE == 0) {
                                            // goto LABEL_278;
                                        }
                                        v212 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                        v206[1] = v212;
                                        v206[2] = Long.TYPE;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_273;
                                        }
                                        v215 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_273;
                                        }
                                        v51 = env;
                                        v217 = NativeSupport.raw(a1, 3, Object.class, 0, v206);
                                        v217[0] = v192;
                                        v217[1] = "F";
                                        v217[2] = v215;
                                        if (InternalUtil.class == 0) {
                                            // goto LABEL_273;
                                        }
                                        if (InternalUtil.invokeMethodHandle == 0) {
                                            // goto LABEL_273;
                                        }
                                        v243 = InternalUtil.invokeMethodHandle();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_273;
                                        }
                                        if (InternalUtil.spreadOf == 0) {
                                            // goto LABEL_273;
                                        }
                                        v243 = InternalUtil.spreadOf();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_273;
                                        }
                                        v84 = NewGlobalRef(v243);
                                        // label LABEL_255:
                                        v243 = sub_46EF4360ED20(a1, 90338, v84);
                                        // label LABEL_214:
                                        v51 = env;
                                        v180 = NativeSupport.raw(a1, 3, Object.class, 0);
                                        v180[0] = v146;
                                        if (Long.class == 0) {
                                            // goto LABEL_273;
                                        }
                                        if (Long.valueOf == 0) {
                                            // goto LABEL_273;
                                        }
                                        v185 = Long.valueOf();
                                        v180[1] = v185;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_273;
                                        }
                                        v186 = Long.valueOf();
                                        v180[2] = v186;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_273;
                                        }
                                        if (InternalUtil.class == 0) {
                                            // goto LABEL_273;
                                        }
                                        if (InternalUtil.invokeSpread == 0) {
                                            // goto LABEL_273;
                                        }
                                        v190 = InternalUtil.invokeSpread();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_273;
                                        }
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_273;
                                        }
                                        if (v190 != 0) {
                                            Throw();
                                            // goto LABEL_273;
                                        }
                                        // goto LABEL_263;
                                        // goto LABEL_256;
                                        // goto LABEL_256;
                                        // goto LABEL_266;
                                    }
                                    // goto LABEL_226;
                                    // goto LABEL_225;
                                }
                                v166 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                v160[0] = v166;
                                v160[1] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_181;
                                }
                                v169 = Object.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_181;
                                }
                                v128 = env;
                                v171 = NativeSupport.raw(a1, 3, Object.class, 0, v160);
                                v171[0] = Exception.class;
                                v171[1] = "\u00ca";
                                v171[2] = v169;
                                v243 = InternalUtil.invokeMethodHandle();
                                v243 = InternalUtil.spreadOf();
                                v177 = NewGlobalRef(v243);
                                v243 = sub_46EF4360ED20(a1, 90335, v177);
                                // goto LABEL_162;
                                // goto LABEL_181;
                                // goto LABEL_257;
                                v146 = NativeSupport.raw(a1);
                                // goto LABEL_211;
                                // goto LABEL_55;
                            }
                        }
                        v226 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_55;
                        v44 = NativeSupport.raw(a1);
                    } else {
                        v44 = NativeSupport.raw(a1);
                    }
                    // label LABEL_56:
                    v47 = env;
                    if ((NativeSupport.raw(a1, v44, RuntimeException.class)) != 0) {
                        if (((int)(NativeSupport.raw(90333, v243))) != 0) {
                            // goto LABEL_214;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_273;
                        }
                        if (lookup == 0) {
                            // goto LABEL_273;
                        }
                        v49 = Object.lookup();
                        // goto LABEL_273;
                        v51 = env;
                        if (Class.class == 0) {
                            // goto LABEL_256;
                        }
                        v52 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v51 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_256;
                        }
                        NativeSupport.raw(a1, v52, 0, MethodHandles.Lookup.class);
                        v51 = env;
                        if (String.class == 0) {
                            // goto LABEL_256;
                        }
                        NativeSupport.raw(a1, v52, 1, String.class);
                        v51 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_256;
                        }
                        NativeSupport.raw(a1, v52, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_273;
                        }
                        v59 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_273;
                        }
                        // goto LABEL_273;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_273;
                        }
                        v61 = env;
                        v234 = NativeSupport.raw(a1, aBxes);
                        v49.findStatic();
                        // goto LABEL_273;
                        v51 = env;
                        v65 = NativeSupport.raw(a1, 3, Class.class, 0, v234, v59);
                        v51 = env;
                        NativeSupport.raw(a1, v65, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_273;
                        }
                        v70 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_278;
                        }
                        v72 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v65[1] = v72;
                        v65[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_273;
                        }
                        v76 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_273;
                        }
                        v51 = env;
                        v78 = NativeSupport.raw(a1, 3, Object.class, 0, v65);
                        v78[0] = v49;
                        v78[1] = "F";
                        v78[2] = v76;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_273;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_273;
                        }
                        v243 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_273;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_273;
                        }
                        v243 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_273;
                        }
                        v84 = NewGlobalRef(v243);
                        // goto LABEL_255;
                        // label LABEL_256:
                        // [for] for ( i = (*(NativeSupport.raw(__fastcall **)(__int64 *))(v51 + 120))(a1);                                 ;                                 i = (*(NativeSupport.raw(__fastcall **)(__int64 *))(v70 + 120))(a1) )        
                        // label LABEL_274:
                        // label LABEL_271:
                        if (self.M != 0) {
                            // goto LABEL_272;
                        }
                        v70 = env;
                        break;
                        // label LABEL_278:
                        ;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_273;
                        }
                        // label LABEL_272:
                        if (NativeSupport.hasException()) {
                            // goto LABEL_273;
                        }
                        if (i != 0) {
                            Throw(i);
                            return null;
                        }
                        // goto LABEL_281;
                        // label LABEL_266:
                        i = NativeSupport.raw(a1);
                        // goto LABEL_274;
                    }
                    // label LABEL_226:
                    // goto LABEL_271;
                    // label LABEL_225:
                    NativeSupport.raw(a1);
                    // goto LABEL_226;
                }
            } else {
                // label LABEL_97:
            }
            v94 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_100;
            // label LABEL_105:
            v89 = NativeSupport.raw(a1);
            // goto LABEL_101;
        }
        // goto LABEL_36;
    }

    // native EA: 0x46ef37466f10  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void b(Object[] arg0) {
            byte v10;
            long v25;
            long v27;
            long v32;
            long v33;
            long v37;
            byte v40;
            long v43;
            long v45;
            long v51;
            long v53;
            long v60;
            long v65;
            long v73;
            long v75;
            long v81;
            long v83;
            long v84;
            long v90;
            long v91;
            long v93;
            long v95;
            long v100;
            long v102;
            long v103;
            long v105;
            long v111;
            long v112;
            long v113;
            long v117;
            long v118;
            long v124;
            long v125;
            long v129;
            long v131;
            long v132;
            long v135;
            long v140;
            long v141;
            long v145;
            long v147;
            long v149;
            long v156;
            long v161;
            long v170;
            long v172;
            long v178;
            byte v179;
            long v181;
            long v182;
            long v189;
            long v191;
            long v197;
            long v199;
            long v200;
            long v205;
            long v208;
            long v210;
            long v216;
            long v220;
            long v224;
            long v228;
            long v234;
            long v236;
            long v248;
            long v253;
            long v255;
            long v257;
            long v259;
            long v267;
            long v272;
            long v275;
            long v280;
            long v284;
            long v286;
            long v289;
            long v297;
            long v309;
            long v322;
            long v323;
            long v325;
            long v327;
            long v329;
            long v337;
            long v343;
            long v353;
            long v356;
            long v360;
            long v362;
            long v366;
            long v370;
            long v374;
            long v383;
            long v385;
            long v397;
            long v401;
            long v402;
            long v404;
            long v406;
            long v408;
            long v416;
            long v422;
            long v425;
            long v431;
            long v435;
            long v444;
            long v457;
            long v474;
            long v479;
            long v482;
            long v490;
            long v496;
            long v511;
            long v516;
            long v520;
            long v522;
            long v526;
            long v530;
            long v534;
            long v538;
            long v541;
            long v548;
            long v550;
            long v554;
            long v559;
            long v561;
            long v564;
            long v566;
            long v572;
            long v575;
            long v576;
            long v582;
            long v583;
            long v587;
            long v589;
            long v590;
            long v592;
            long v599;
            long v601;
            long v605;
            long v610;
            long v612;
            long v615;
            long v617;
            long v623;
            long v626;
            long v631;
            long v632;
            long v636;
            long v639;
            long v641;
            long v648;
            long v653;
            long v662;
            long v664;
            long v670;
            long v673;
            long v679;
            long v692;
            long v701;
            long v706;
            long v708;
            long v710;
            long v718;
            long v724;
            long v731;
            long v735;
            long v741;
            long v749;
            long v753;
            long v756;
            long v758;
            long v760;
            long v761;
            long v775;
            long v776;
            long v777;
            long v778;
            int v779;
            int v780;
            long v782;
            long v783;
            long v784;
            long v785;
            long v786;
            long v787;
            long v788;
            long v790;
            long v791;
            long v792;

        v778 = 2;
        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 2) {
            // goto LABEL_5;
        }
        v10 = arg0[2] instanceof Long;
        if (v10 == 0) {
            // label LABEL_5:
            return;
        }
        if (arg0[2] == 0) {
            // goto LABEL_48;
        }
        v777 = arg0[2].longValue();
        v778 = 1;
        if (arg0 == 0) {
            // goto LABEL_578;
        }
        if ((((int)v778) >= arg0.length) || (((int)v778) < 0)) {
            // goto LABEL_49;
        }
        v777 = arg0[v778];
        if ((v777 instanceof Yk) == 0) {
            // label LABEL_50:
            // goto LABEL_579;
        }
        v778 = 0;
        if ((((int)v778) >= arg0.length) || (((int)v778) < 0)) {
            // label LABEL_49:
            // goto LABEL_579;
        }
        v777 = arg0[v778];
        if ((v777 instanceof Ne) == 0) {
            // goto LABEL_50;
        }
        v25 = CFQ.a ^ v777;
        v786 = v25 ^ 0xC502A99193C;
        v783 = v25 ^ 0x2A99193C;
        v778 = ((int)v25) ^ 0x2A99193C;
        if (((int)(NativeSupport.raw(90313, v775))) == 0) {
            v51 = Object.lookup();
            return;
            v53 = new Class[3];
            v53[0] = MethodHandles.Lookup.class;
            v53[1] = String.class;
            v53[2] = MethodType.class;
            v60 = MethodType.methodType();
            v782 = v51.findStatic();
            return;
            v65 = new Class[2];
            v65[0] = Long.TYPE;
            v65[1] = Long.TYPE;
            v73 = MethodType.methodType();
            v75 = new Object[3];
            v75[0] = v51;
            v75[1] = "F";
            v75[2] = v73;
            v775 = InternalUtil.invokeMethodHandle();
            v775 = InternalUtil.spreadOf();
            v81 = NewGlobalRef(v775);
            v775 = sub_46EF4360ED20(a1, 90313, v81);
        }
        v27 = new Object[2];
        v32 = Long.valueOf();
        v27[0] = v32;
        v33 = Long.valueOf();
        v27[1] = v33;
        v37 = InternalUtil.invokeSpread();
        if (v37 == 0) {
            if (((int)(NativeSupport.raw(90314, v775))) != 0) {
                // goto LABEL_78;
            }
            if (Object.class == 0) {
                // goto LABEL_107;
            }
            if (lookup == 0) {
                // goto LABEL_107;
            }
            v102 = Object.lookup();
            // goto LABEL_107;
            v181 = env;
            if (Class.class == 0) {
                // goto LABEL_491;
            }
            v182 = NativeSupport.raw(a1, 3, Class.class, 0);
            v181 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_491;
            }
            NativeSupport.raw(a1, v182, 0, MethodHandles.Lookup.class);
            v181 = env;
            if (String.class == 0) {
                // goto LABEL_491;
            }
            NativeSupport.raw(a1, v182, 1, String.class);
            v181 = env;
            if (MethodType.class == 0) {
                // goto LABEL_491;
            }
            NativeSupport.raw(a1, v182, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_107;
            }
            v189 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_107;
            }
            // goto LABEL_107;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_107;
            }
            v191 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, aBxes);
                v102.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_107;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_107;
                }
                v197 = env;
                v782 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v181 = env;
                // label LABEL_491:
                v103 = NativeSupport.raw(a1);
                // goto LABEL_108;
                NativeSupport.raw(a1, v199, 0, v200);
                if (Long.class == 0) {
                    // goto LABEL_107;
                }
                v197 = env;
                v205 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v199[1] = v205;
                v199[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_107;
                }
                v208 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_107;
                }
                v181 = env;
                v210 = NativeSupport.raw(a1, 3, Object.class, 0, v199, v189);
                v210[0] = v102;
                v210[1] = "\u00ec";
                v210[2] = v208;
                if (InternalUtil.class == 0) {
                    // goto LABEL_107;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_107;
                }
                v775 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_107;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_107;
                }
                v775 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_107;
                }
                v216 = NewGlobalRef(v775);
                v775 = sub_46EF4360ED20(a1, 90314, v216);
                // label LABEL_78:
                v83 = env;
                if (Object.class == 0) {
                    v113 = NativeSupport.raw(a1);
                    // label LABEL_119:
                    v105 = env;
                    if ((NativeSupport.raw(a1, v113, RuntimeException.class)) == 0) {
                        v179 = v113 instanceof RuntimeException;
                        // label LABEL_520:
                        if (v179 == 0) {
                            // goto LABEL_583;
                        }
                        // label LABEL_521:
                        if (((int)(NativeSupport.raw(90316, v775))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_538;
                            }
                            if (lookup == 0) {
                                // goto LABEL_538;
                            }
                            v589 = Object.lookup();
                            // goto LABEL_538;
                            v575 = env;
                            if (Class.class == 0) {
                                // goto LABEL_564;
                            }
                            v592 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v575 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_564;
                            }
                            NativeSupport.raw(a1, v592, 0, MethodHandles.Lookup.class);
                            v575 = env;
                            if (String.class == 0) {
                                // goto LABEL_564;
                            }
                            NativeSupport.raw(a1, v592, 1, String.class);
                            v575 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_564;
                            }
                            NativeSupport.raw(a1, v592, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_538;
                            }
                            v599 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_538;
                            }
                            // goto LABEL_538;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_538;
                            }
                            v601 = env;
                            if (self.findStatic == 0) {
                                v590 = NativeSupport.raw(a1);
                                // goto LABEL_565;
                            }
                            v761 = NativeSupport.raw(a1, aBxes);
                            v589.findStatic();
                            // goto LABEL_538;
                            v575 = env;
                            if (Class.class == 0) {
                                // goto LABEL_564;
                            }
                            v605 = NativeSupport.raw(a1, 3, Class.class, 0, v761, v599);
                            v575 = env;
                            if (Object.class == 0) {
                                // goto LABEL_564;
                            }
                            NativeSupport.raw(a1, v605, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_538;
                            }
                            v610 = env;
                            if (Long.TYPE == 0) {
                                // goto LABEL_684;
                            }
                            v612 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v605[1] = v612;
                            v605[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_538;
                            }
                            v615 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_538;
                            }
                            v575 = env;
                            if (Object.class == 0) {
                                // label LABEL_564:
                                v590 = NativeSupport.raw(a1);
                                // goto LABEL_565;
                            }
                            v617 = NativeSupport.raw(a1, 3, Object.class, 0, v605);
                            v617[0] = v589;
                            v617[1] = "F";
                            v617[2] = v615;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_538;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_538;
                            }
                            v775 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_538;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_538;
                            }
                            v775 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_538;
                            }
                            v623 = NewGlobalRef(v775);
                            v775 = sub_46EF4360ED20(a1, 90316, v623);
                        }
                        v575 = env;
                        v576 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v576[0] = v113;
                        if (Long.class == 0) {
                            // goto LABEL_538;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_538;
                        }
                        v582 = Long.valueOf();
                        v576[1] = v582;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_538;
                        }
                        v583 = Long.valueOf();
                        v576[2] = v583;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_538;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_538;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_538;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_538;
                        }
                        v587 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_538;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_538;
                        }
                        if (v587 == 0) {
                            // goto LABEL_674;
                        }
                        Throw();
                        // label LABEL_538:
                        v590 = NativeSupport.exceptionOccurred();
                        // goto LABEL_565;
                        // goto LABEL_564;
                    }
                    // label LABEL_121:
                    if (((int)(NativeSupport.raw(90315, v775))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_138;
                        }
                        if (lookup == 0) {
                            // goto LABEL_138;
                        }
                        v131 = Object.lookup();
                        // goto LABEL_138;
                        v117 = env;
                        if (Class.class == 0) {
                            // goto LABEL_517;
                        }
                        v541 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v117 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_517;
                        }
                        NativeSupport.raw(a1, v541, 0, MethodHandles.Lookup.class);
                        v117 = env;
                        if (String.class == 0) {
                            // goto LABEL_517;
                        }
                        NativeSupport.raw(a1, v541, 1, String.class);
                        v117 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_517;
                        }
                        NativeSupport.raw(a1, v541, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_138;
                        }
                        v548 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_138;
                        }
                        // goto LABEL_138;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_138;
                        }
                        v550 = env;
                        if (self.findStatic == 0) {
                            v132 = NativeSupport.raw(a1);
                            // goto LABEL_518;
                        }
                        v760 = NativeSupport.raw(a1, aBxes);
                        v131.findStatic();
                        // goto LABEL_138;
                        v117 = env;
                        if (Class.class == 0) {
                            // goto LABEL_517;
                        }
                        v554 = NativeSupport.raw(a1, 3, Class.class, 0, v760, v548);
                        v117 = env;
                        if (Object.class == 0) {
                            // goto LABEL_517;
                        }
                        NativeSupport.raw(a1, v554, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_138;
                        }
                        v559 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_677;
                        }
                        v561 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v554[1] = v561;
                        v554[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_138;
                        }
                        v564 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_138;
                        }
                        v117 = env;
                        if (Object.class == 0) {
                            // label LABEL_517:
                            v132 = NativeSupport.raw(a1);
                            // goto LABEL_518;
                        }
                        v566 = NativeSupport.raw(a1, 3, Object.class, 0, v554);
                        v566[0] = v131;
                        v566[1] = "F";
                        v566[2] = v564;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_138;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_138;
                        }
                        v775 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_138;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_138;
                        }
                        v775 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_138;
                        }
                        v572 = NewGlobalRef(v775);
                        v775 = sub_46EF4360ED20(a1, 90315, v572);
                    }
                    v117 = env;
                    v118 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v118[0] = v113;
                    if (Long.class == 0) {
                        // goto LABEL_138;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_138;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_138;
                    }
                    v124 = Long.valueOf();
                    v118[1] = v124;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_138;
                    }
                    v125 = Long.valueOf();
                    v118[2] = v125;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_138;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_138;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_138;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_138;
                    }
                    v129 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_138;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_138;
                    }
                    if (v129 != 0) {
                        Throw();
                        // label LABEL_138:
                        v132 = NativeSupport.exceptionOccurred();
                        // label LABEL_518:
                        v100 = env;
                        if (RuntimeException.class == 0) {
                            // goto LABEL_582;
                        }
                        v179 = NativeSupport.raw(a1, v132, RuntimeException.class);
                        // goto LABEL_520;
                    }
                    v559 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_138;
                    // label LABEL_677:
                    v132 = NativeSupport.raw(a1);
                    // goto LABEL_518;
                    // goto LABEL_517;
                    // label LABEL_184:
                    NativeSupport.raw(a1);
                    // goto LABEL_583;
                }
                v84 = NativeSupport.raw(a1, 3, Object.class, 0, v27);
                v84[0] = v129;
                if (Long.class == 0) {
                    // goto LABEL_116;
                }
                if (Long.class == 0) {
                    // goto LABEL_116;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_116;
                }
                v90 = Long.valueOf();
                v84[1] = v90;
                if (NativeSupport.hasException()) {
                    // goto LABEL_107;
                }
                v91 = Long.valueOf();
                v84[2] = v91;
                if (NativeSupport.hasException()) {
                    // goto LABEL_107;
                }
                // label LABEL_116:
                v113 = NativeSupport.exceptionOccurred();
                // goto LABEL_119;
                v95 = v93.method();
                v776 = (int)(v95.booleanValue());
                if (((int)v776) != 0) {
                    return;
                }
                // label LABEL_93:
                if (CFQ.class == 0) {
                    // goto LABEL_538;
                }
                if (self.y == 0) {
                    // goto LABEL_538;
                }
                if (ThreadLocal.class == 0) {
                    // goto LABEL_538;
                }
                if (self.get == 0) {
                    // goto LABEL_538;
                }
                if (self.y != 0) {
                    v776 = self.y.get();
                    // goto LABEL_37;
                    // goto LABEL_680;
                }
                // label LABEL_674:
                v610 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_538;
                // goto LABEL_684;
                // label LABEL_680:
                v43 = NativeSupport.exceptionOccurred();
                v45 = env;
                if (RuntimeException.class == 0) {
                    // goto LABEL_154;
                }
                if ((NativeSupport.raw(a1, v43, RuntimeException.class)) == 0) {
                    // goto LABEL_583;
                }
                // label LABEL_567:
                if (((int)(NativeSupport.raw(90317, v775))) == 0) {
                    v639 = Object.lookup();
                    return;
                    v641 = new Class[3];
                    v641[0] = MethodHandles.Lookup.class;
                    v641[1] = String.class;
                    v641[2] = MethodType.class;
                    v648 = MethodType.methodType();
                    return;
                    v639.findStatic();
                    return;
                    v653 = new Class[3];
                    v653[0] = Object.class;
                    v653[1] = Long.TYPE;
                    v653[2] = Long.TYPE;
                    v662 = MethodType.methodType();
                    v664 = new Object[3];
                    v664[0] = v639;
                    v664[1] = "F";
                    v664[2] = v662;
                    v775 = InternalUtil.invokeMethodHandle();
                    v775 = InternalUtil.spreadOf();
                    v670 = NewGlobalRef(v775);
                    v775 = sub_46EF4360ED20(a1, 90317, v670);
                }
                v626 = new Object[3];
                v626[0] = v43;
                v631 = Long.valueOf();
                v626[1] = v631;
                v632 = Long.valueOf();
                v626[2] = v632;
                v636 = InternalUtil.invokeSpread();
                if (v636 != 0) {
                    // goto LABEL_153;
                }
                // goto LABEL_578;
                v610 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_680;
                }
                // goto LABEL_93;
                // label LABEL_684:
                v590 = NativeSupport.raw(a1);
                // label LABEL_565:
                v100 = env;
                if ((NativeSupport.raw(a1, v590, RuntimeException.class)) != 0) {
                    // goto LABEL_567;
                }
                // label LABEL_583:
                Throw(v590);
                return;
                // label LABEL_582:
                NativeSupport.raw(a1);
                // goto LABEL_583;
                // goto LABEL_107;
                // goto LABEL_116;
                // label LABEL_107:
                v103 = NativeSupport.exceptionOccurred();
                // goto LABEL_108;
                // goto LABEL_491;
                v103 = NativeSupport.raw(a1);
            } else {
                v103 = NativeSupport.raw(a1);
            }
            // label LABEL_108:
            v105 = env;
            if ((NativeSupport.raw(a1, v103, RuntimeException.class)) == 0) {
                if ((v103 instanceof RuntimeException) == 0) {
                    // goto LABEL_583;
                }
                // goto LABEL_521;
            }
            // goto LABEL_121;
            // goto LABEL_184;
        }
        // label LABEL_37:
        if (Boolean.class == 0) {
            v43 = NativeSupport.exceptionOccurred();
            v100 = env;
            if ((NativeSupport.raw(a1, v43, RuntimeException.class)) == 0) {
                // goto LABEL_583;
            }
            // goto LABEL_142;
            // goto LABEL_582;
        }
        v40 = v636 instanceof Boolean;
        if (v40 == 0) {
            // label LABEL_113:
            v111 = env;
            if (ClassCastException.class == 0) {
                v112 = NativeSupport.raw(a1);
                // goto LABEL_140;
            }
            NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
            // label LABEL_115:
            v112 = NativeSupport.exceptionOccurred();
            // label LABEL_140:
            v45 = env;
            if (RuntimeException.class == 0) {
                // goto LABEL_154;
            }
            if ((NativeSupport.raw(a1, v112, RuntimeException.class)) == 0) {
                // goto LABEL_583;
            }
            // label LABEL_142:
            if (((int)(NativeSupport.raw(90318, v775))) == 0) {
                v147 = Object.lookup();
                return;
                v149 = new Class[3];
                v149[0] = MethodHandles.Lookup.class;
                v149[1] = String.class;
                v149[2] = MethodType.class;
                v156 = MethodType.methodType();
                return;
                v147.findStatic();
                return;
                v161 = new Class[3];
                v161[0] = Object.class;
                v161[1] = Long.TYPE;
                v161[2] = Long.TYPE;
                v170 = MethodType.methodType();
                v172 = new Object[3];
                v172[0] = v147;
                v172[1] = "F";
                v172[2] = v170;
                v775 = InternalUtil.invokeMethodHandle();
                v775 = InternalUtil.spreadOf();
                v178 = NewGlobalRef(v775);
                v775 = sub_46EF4360ED20(a1, 90318, v178);
            }
            v135 = new Object[3];
            v135[0] = v112;
            v140 = Long.valueOf();
            v135[1] = v140;
            v141 = Long.valueOf();
            v135[2] = v141;
            v145 = InternalUtil.invokeSpread();
            if (v145 != 0) {
                // label LABEL_153:
                Throw();
                return;
            }
            // goto LABEL_578;
        }
        if (Boolean.class == 0) {
            // goto LABEL_115;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_115;
        }
        if (v145 == 0) {
            // goto LABEL_113;
        }
        v776 = (int)(v145.booleanValue());
        if (NativeSupport.hasException()) {
            v43 = NativeSupport.exceptionOccurred();
            v45 = env;
            if ((NativeSupport.raw(a1, v43, RuntimeException.class)) == 0) {
                // goto LABEL_583;
            }
            // goto LABEL_142;
            // label LABEL_154:
            NativeSupport.raw(a1);
            // goto LABEL_583;
        }
        if (((int)v776) == 0) {
            if (self.J != 0) {
                v776 = self.J.stream();
                v777 = v25 ^ 0x5BE84B130416;
                if (((int)(NativeSupport.raw(90319, v775))) == 0) {
                    v673 = Object.lookup();
                    v679 = new Class[1];
                    v679[0] = Object.class;
                    v782 = MethodType.methodType();
                    v692 = new Class[3];
                    v692[0] = Long.TYPE;
                    v692[1] = Ne.class;
                    v692[2] = nI.class;
                    v701 = MethodType.methodType();
                    v784 = MethodHandleNatives.linkMethodHandleConstant();
                    v706 = new Class[1];
                    v706[0] = nI.class;
                    v708 = MethodType.methodType();
                    return;
                    v710 = new Class[6];
                    v710[0] = MethodHandles.Lookup.class;
                    v710[1] = String.class;
                    v710[2] = MethodType.class;
                    v710[3] = MethodType.class;
                    v710[4] = MethodHandle.class;
                    v710[5] = MethodType.class;
                    v718 = MethodType.methodType();
                    return;
                    v673.findStatic();
                    return;
                    v724 = new Class[2];
                    v724[0] = Long.TYPE;
                    v724[1] = Ne.class;
                    v731 = MethodType.methodType();
                    v735 = new Object[6];
                    v735[0] = v673;
                    v735[1] = "test";
                    v735[2] = v731;
                    v735[3] = v782;
                    v735[4] = v784;
                    v735[5] = v708;
                    v775 = InternalUtil.invokeMethodHandle();
                    v775 = InternalUtil.spreadOf();
                    v741 = NewGlobalRef(v775);
                    v775 = sub_46EF4360ED20(a1, 90319, v741);
                }
                v220 = new Object[2];
                v224 = Long.valueOf();
                v220[0] = v224;
                v220[1] = v777;
                v228 = InternalUtil.invokeSpread();
                if (v776 != 0) {
                    v776 = v776.filter(v228);
                    if (((int)(NativeSupport.raw(90320, v775))) == 0) {
                        v791 = Object.lookup();
                        v234 = env;
                        NativeSupport.raw(a1, Boolean.class);
                        v236 = new Class[1];
                        v236[0] = Object.class;
                        v792 = MethodType.methodType();
                        v248 = new Class[2];
                        v248[0] = Yk.class;
                        v248[1] = nI.class;
                        v749 = (int)(((int)(v248 >>> 32)) >>> 32);
                        v253 = MethodType.methodType();
                        v749 = 5;
                        v790 = MethodHandleNatives.linkMethodHandleConstant();
                        v255 = new Class[1];
                        v255[0] = nI.class;
                        v257 = MethodType.methodType();
                        return;
                        v259 = new Class[6];
                        v259[0] = MethodHandles.Lookup.class;
                        v259[1] = String.class;
                        v259[2] = MethodType.class;
                        v259[3] = MethodType.class;
                        v259[4] = MethodHandle.class;
                        v259[5] = MethodType.class;
                        v267 = MethodType.methodType();
                        return;
                        v784 = v791.findStatic();
                        return;
                        v272 = new Class[2];
                        v272[0] = CFQ.class;
                        v272[1] = Yk.class;
                        v275 = MethodType.methodType();
                        v280 = new Object[6];
                        v280[0] = v791;
                        v280[1] = "test";
                        v280[2] = v275;
                        v280[3] = v792;
                        v280[4] = v790;
                        v280[5] = v257;
                        v775 = InternalUtil.invokeMethodHandle();
                        v775 = InternalUtil.spreadOf();
                        v284 = NewGlobalRef(v775);
                        v775 = sub_46EF4360ED20(a1, 90320, v284);
                    }
                    v286 = new Object[2];
                    v286[0] = self;
                    v286[1] = v777;
                    v289 = InternalUtil.invokeSpread();
                    if (v776 != 0) {
                        v776 = v776.filter(v289);
                        v777 = (int)(v786 >>> 32);
                        v778 = v783;
                        if (((int)(NativeSupport.raw(90321, v775))) == 0) {
                            v784 = Object.lookup();
                            v297 = new Class[1];
                            v297[0] = Object.class;
                            v786 = MethodType.methodType();
                            v309 = new Class[3];
                            v309[0] = Long.TYPE;
                            v309[1] = Integer.TYPE;
                            v309[2] = nI.class;
                            v753 = (int)(((int)(v309 >>> 32)) >>> 32);
                            v322 = MethodType.methodType();
                            v753 = 6;
                            v323 = MethodHandleNatives.linkMethodHandleConstant();
                            v325 = new Class[1];
                            v325[0] = nI.class;
                            v327 = MethodType.methodType();
                            return;
                            v329 = new Class[6];
                            v329[0] = MethodHandles.Lookup.class;
                            v329[1] = String.class;
                            v329[2] = MethodType.class;
                            v329[3] = MethodType.class;
                            v329[4] = MethodHandle.class;
                            v329[5] = MethodType.class;
                            v337 = MethodType.methodType();
                            return;
                            v784.findStatic();
                            return;
                            v343 = new Class[2];
                            v343[0] = Long.TYPE;
                            v343[1] = Integer.TYPE;
                            v353 = MethodType.methodType();
                            v356 = new Object[6];
                            v356[0] = v784;
                            v356[1] = "applyAsInt";
                            v356[2] = v353;
                            v356[3] = v786;
                            v356[4] = v323;
                            v356[5] = v327;
                            v775 = InternalUtil.invokeMethodHandle();
                            v775 = InternalUtil.spreadOf();
                            v360 = NewGlobalRef(v775);
                            v775 = sub_46EF4360ED20(a1, 90321, v360);
                        }
                        v362 = new Object[2];
                        v366 = Long.valueOf();
                        v362[0] = v366;
                        v370 = Integer.valueOf();
                        v362[1] = v370;
                        v374 = InternalUtil.invokeSpread();
                        v777 = Comparator.comparingInt(v374);
                        if (((int)(NativeSupport.raw(90322, v775))) == 0) {
                            v782 = Object.lookup();
                            v383 = env;
                            NativeSupport.raw(a1, Long.class);
                            v385 = new Class[1];
                            v385[0] = Object.class;
                            v784 = MethodType.methodType();
                            v397 = new Class[1];
                            v397[0] = nI.class;
                            v756 = (int)(((int)(v397 >>> 32)) >>> 32);
                            v401 = MethodType.methodType();
                            v756 = 6;
                            v402 = MethodHandleNatives.linkMethodHandleConstant();
                            v404 = new Class[1];
                            v404[0] = nI.class;
                            v406 = MethodType.methodType();
                            return;
                            v408 = new Class[6];
                            v408[0] = MethodHandles.Lookup.class;
                            v408[1] = String.class;
                            v408[2] = MethodType.class;
                            v408[3] = MethodType.class;
                            v408[4] = MethodHandle.class;
                            v408[5] = MethodType.class;
                            v416 = MethodType.methodType();
                            return;
                            v782.findStatic();
                            return;
                            v758 = new Class[0];
                            v422 = MethodType.methodType();
                            v425 = new Object[6];
                            v425[0] = v782;
                            v425[1] = "applyAsLong";
                            v425[2] = v422;
                            v425[3] = v784;
                            v425[4] = v402;
                            v425[5] = v406;
                            v775 = InternalUtil.invokeMethodHandle();
                            v775 = InternalUtil.spreadOf();
                            v431 = NewGlobalRef(v775);
                            v775 = sub_46EF4360ED20(a1, 90322, v431);
                        }
                        new Object[0];
                        v435 = InternalUtil.invokeSpread();
                        if (v777 != 0) {
                            v777 = v777.thenComparingLong(v435);
                            if (v776 != 0) {
                                v776 = v776.max(v777);
                                v778 = (v25 ^ 0x7807D617C6CD) >> 32;
                                v779 = ((int)(v25 ^ 0xD617C6CD)) >> 24;
                                v780 = (v25 ^ 0xD617C6CD) & 0xFFFFFF;
                                if (((int)(NativeSupport.raw(90323, v775))) == 0) {
                                    v788 = Object.lookup();
                                    v444 = new Class[1];
                                    v444[0] = Object.class;
                                    v787 = MethodType.methodType();
                                    v457 = new Class[5];
                                    v457[0] = Integer.TYPE;
                                    v457[1] = Byte.TYPE;
                                    v457[2] = Integer.TYPE;
                                    v457[3] = Yk.class;
                                    v457[4] = nI.class;
                                    v474 = MethodType.methodType();
                                    v785 = MethodHandleNatives.linkMethodHandleConstant();
                                    v479 = new Class[1];
                                    v479[0] = nI.class;
                                    v786 = MethodType.methodType();
                                    return;
                                    v482 = new Class[6];
                                    v482[0] = MethodHandles.Lookup.class;
                                    v482[1] = String.class;
                                    v482[2] = MethodType.class;
                                    v482[3] = MethodType.class;
                                    v482[4] = MethodHandle.class;
                                    v482[5] = MethodType.class;
                                    v490 = MethodType.methodType();
                                    return;
                                    v788.findStatic();
                                    return;
                                    v496 = new Class[5];
                                    v496[0] = CFQ.class;
                                    v496[1] = Integer.TYPE;
                                    v496[2] = Byte.TYPE;
                                    v496[3] = Integer.TYPE;
                                    v496[4] = Yk.class;
                                    v511 = MethodType.methodType();
                                    v516 = new Object[6];
                                    v516[0] = v788;
                                    v516[1] = "accept";
                                    v516[2] = v511;
                                    v516[3] = v787;
                                    v516[4] = v785;
                                    v516[5] = v786;
                                    v775 = InternalUtil.invokeMethodHandle();
                                    v775 = InternalUtil.spreadOf();
                                    v520 = NewGlobalRef(v775);
                                    v775 = sub_46EF4360ED20(a1, 90323, v520);
                                }
                                v522 = new Object[5];
                                v522[0] = self;
                                v526 = Integer.valueOf();
                                v522[1] = v526;
                                v530 = Byte.valueOf();
                                v522[2] = v530;
                                v534 = Integer.valueOf();
                                v522[3] = v534;
                                v522[4] = v777;
                                v538 = InternalUtil.invokeSpread();
                                if (v776 != 0) {
                                    v776.ifPresent(v538);
                                    return;
                                }
                            }
                        }
                    }
                }
            }
            // label LABEL_48:
        }
    }

    // native EA: 0x46ef3746fa80  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean t(Object[] arg0) {
            long v8;
            long v9;
            long v18;
            long v21;
            long v24;

        if (arg0 == 0) {
            // goto LABEL_16;
        }
        if (arg0.length <= 0) {
            // goto LABEL_16;
        }
        if ((arg0[0] instanceof nI) == 0) {
            // label LABEL_16:
            return false;
        }
        if (arg0[0] == 0) {
            v8 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_22;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_21;
            }
        }
        v8 = env;
        if (self.C == 0) {
            // goto LABEL_22;
        }
        v9 = NativeSupport.raw(a1, arg0[0], self.C);
        if (arg0.length > 1) {
            if (Predicate.class == 0) {
                // goto LABEL_21;
            }
            if (self.test == 0) {
                // goto LABEL_21;
            }
            if (v9 != 0) {
                v24 = v9.test(arg0[1]);
                return false;
                // goto LABEL_21;
            }
        }
        v8 = env;
        NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
        // goto LABEL_21;
        // label LABEL_22:
        v18 = NativeSupport.raw(a1);
        // goto LABEL_23;
        // label LABEL_21:
        v18 = NativeSupport.exceptionOccurred();
        // label LABEL_23:
        v21 = env;
        if ((NativeSupport.raw(a1, v18, RuntimeException.class)) == 0) {
            // goto LABEL_27;
        }
    }

    // native EA: 0x46ef3746fe30  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void W(Object[] arg0) {
            byte v8;
            long v11;
            byte v20;
            long v29;
            long v33;
            long v37;
            long v46;
            long v48;
            long v58;
            long v66;
            long v68;
            long v70;
            long v75;
            long v80;
            long v83;
            long v90;
            long v96;
            long v99;
            long v105;
            long v110;
            long v116;
            long v123;
            long v125;
            long v126;
            long v127;
            long v128;
            long v130;
            long v132;

        if (arg0 == 0) {
            // goto LABEL_14;
        }
        if (arg0.length <= 0) {
            // goto LABEL_14;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_14:
            return;
        }
        if (arg0[0] == 0) {
            // label LABEL_37:
            // goto LABEL_38;
        }
        v11 = arg0[0].longValue();
        v132 = 1;
        if (arg0.length <= 1) {
            // goto LABEL_38;
        }
        v20 = arg0[1] instanceof nI;
        if (v20 == 0) {
            // label LABEL_38:
            return;
        }
        v132 = (v11 ^ CFQ.a) ^ 0x7BFD7705D3D9;
        if (((int)(NativeSupport.raw(90324, v125))) == 0) {
            v128 = Object.lookup();
            v46 = env;
            NativeSupport.raw(a1, Boolean.class);
            v48 = new Class[1];
            v48[0] = Object.class;
            v127 = MethodType.methodType();
            v58 = new Class[3];
            v58[0] = nI.class;
            v58[1] = Long.TYPE;
            v66 = env;
            NativeSupport.raw(a1, v58, 2);
            v68 = MethodType.methodType();
            v70 = MethodHandleNatives.linkMethodHandleConstant();
            v75 = new Class[1];
            v75[0] = pC.class;
            v126 = MethodType.methodType();
            v80 = new Class[6];
            v83 = env;
            NativeSupport.raw(a1, v80, 0, MethodHandles.Lookup.class);
            v80[1] = String.class;
            v80[2] = MethodType.class;
            v80[3] = MethodType.class;
            v80[4] = MethodHandle.class;
            v80[5] = MethodType.class;
            v90 = MethodType.methodType();
            v123 = v128.findStatic();
            return;
            v96 = new Class[2];
            v99 = env;
            NativeSupport.raw(a1, v96, 0, nI.class);
            v96[1] = Long.TYPE;
            v105 = MethodType.methodType();
            v110 = new Object[6];
            v110[0] = v128;
            v110[1] = "test";
            v110[2] = v105;
            v110[3] = v127;
            v110[4] = v70;
            v110[5] = v126;
            v125 = InternalUtil.invokeMethodHandle();
            v125 = InternalUtil.spreadOf();
            v116 = NewGlobalRef(v125);
            v125 = sub_46EF4360ED20(a1, 90324, v116);
        }
        v29 = new Object[2];
        v29[0] = arg0[1];
        v33 = Long.valueOf();
        v29[1] = v33;
        v37 = InternalUtil.invokeSpread();
        if (self.b != 0) {
            v130 = self.b.removeIf(v37);
            return;
        }
        // goto LABEL_37;
    }

    private void F(Object[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef37471100  ((La/nI;JLa/pC;)Z)
    // lift confidence: low
    private static boolean lambda$discardPending$0(nI arg0, long arg1, pC arg2) {
            long v11;
            long v16;
            long v17;
            long v21;
            long v22;
            long v27;
            long v30;
            long v38;
            long v42;
            long v48;
            long v51;
            long v53;
            long v59;
            long v61;
            long v63;
            long v64;
            long v69;
            long v72;
            long v73;
            long v79;
            long v80;
            long v84;
            long v86;
            long v87;
            byte v88;
            long v90;
            long v93;
            long v100;
            long v102;
            long v106;
            long v111;
            long v112;
            long v116;
            long v118;
            long v124;
            long v126;
            long v128;
            long v134;
            long v135;
            long v139;
            long v140;
            long v145;
            long v147;
            long v154;
            long v159;
            long v162;
            long v170;
            long v172;
            long v178;
            long v182;
            long v187;
            long v189;

        if (((int)(NativeSupport.raw(90325, v187))) == 0) {
            v27 = Object.lookup();
            v30 = new Class[3];
            v30[0] = MethodHandles.Lookup.class;
            v30[1] = String.class;
            v30[2] = MethodType.class;
            v38 = MethodType.methodType();
            v189 = v27.findStatic();
            return false;
            v42 = new Class[2];
            v48 = GetStaticObjectField(Long.class);
            v42[0] = v48;
            v42[1] = Long.TYPE;
            v51 = MethodType.methodType();
            v53 = new Object[3];
            v53[0] = v27;
            v53[1] = "F";
            v53[2] = v51;
            v187 = InternalUtil.invokeMethodHandle();
            v187 = InternalUtil.spreadOf();
            v59 = NewGlobalRef(v187);
            v187 = sub_46EF4360ED20(a1, 90325, v59);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (v21 != 0) {
            // goto LABEL_17;
        }
        if (arg0 == 0) {
            // goto LABEL_84;
        }
        // label LABEL_62:
        v64 = NativeSupport.exceptionOccurred();
        // label LABEL_63:
        v69 = env;
        if (RuntimeException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_162;
        }
        if ((NativeSupport.raw(a1, v64, RuntimeException.class)) == 0) {
            v88 = v64 instanceof RuntimeException;
            // label LABEL_118:
            if (v88 != 0) {
                if (((int)(NativeSupport.raw(90329, v187))) == 0) {
                    v145 = Object.lookup();
                    return false;
                    v147 = new Class[3];
                    v147[0] = MethodHandles.Lookup.class;
                    v147[1] = String.class;
                    v147[2] = MethodType.class;
                    v154 = MethodType.methodType();
                    return false;
                    v145.findStatic();
                    return false;
                    v159 = new Class[3];
                    v162 = env;
                    NativeSupport.raw(a1, v159, 0, Object.class);
                    v159[1] = Long.TYPE;
                    v159[2] = Long.TYPE;
                    v170 = MethodType.methodType();
                    v172 = new Object[3];
                    v172[0] = v145;
                    v172[1] = "F";
                    v172[2] = v170;
                    v187 = InternalUtil.invokeMethodHandle();
                    v187 = InternalUtil.spreadOf();
                    v178 = NewGlobalRef(v187);
                    v187 = sub_46EF4360ED20(a1, 90329, v178);
                }
                v128 = new Object[3];
                v128[0] = v64;
                v134 = Long.valueOf();
                v128[1] = v134;
                v135 = Long.valueOf();
                v128[2] = v135;
                v139 = InternalUtil.invokeSpread();
                if (v139 != 0) {
                    v140 = env;
                    // label LABEL_163:
                    NativeSupport.raw(a1, v139);
                    return false;
                }
                // label LABEL_131:
                return false;
            }
            // label LABEL_162:
            v140 = env;
            // goto LABEL_163;
        }
        if (((int)(NativeSupport.raw(90328, v187))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_82;
            }
            if (lookup == 0) {
                // goto LABEL_82;
            }
            v90 = Object.lookup();
            // goto LABEL_82;
            v72 = env;
            if (Class.class == 0) {
                // goto LABEL_115;
            }
            v93 = NativeSupport.raw(a1, 3, Class.class, 0);
            v72 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_115;
            }
            NativeSupport.raw(a1, v93, 0, MethodHandles.Lookup.class);
            v72 = env;
            if (String.class == 0) {
                // goto LABEL_115;
            }
            NativeSupport.raw(a1, v93, 1, String.class);
            v72 = env;
            if (MethodType.class == 0) {
                // goto LABEL_115;
            }
            NativeSupport.raw(a1, v93, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_82;
            }
            v100 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_82;
            }
            // goto LABEL_82;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_82;
            }
            v102 = env;
            if (self.findStatic == 0) {
                v87 = NativeSupport.raw(a1);
                // goto LABEL_116;
            }
            v182 = NativeSupport.raw(a1, aBxes);
            v90.findStatic();
            // goto LABEL_82;
            v72 = env;
            if (Class.class == 0) {
                // goto LABEL_115;
            }
            v106 = NativeSupport.raw(a1, 3, Class.class, 0, v182, v100);
            v72 = env;
            if (Object.class == 0) {
                // goto LABEL_115;
            }
            NativeSupport.raw(a1, v106, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_82;
            }
            v111 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_170;
            }
            v112 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v106[1] = v112;
            v106[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_82;
            }
            v116 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_82;
            }
            v72 = env;
            if (Object.class == 0) {
                // label LABEL_115:
                v87 = NativeSupport.raw(a1);
                // goto LABEL_116;
            }
            v118 = NativeSupport.raw(a1, 3, Object.class, 0, v106);
            v118[0] = v90;
            v118[1] = "F";
            v118[2] = v116;
            if (InternalUtil.class == 0) {
                // goto LABEL_82;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_82;
            }
            v187 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_82;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_82;
            }
            v187 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_82;
            }
            v124 = NewGlobalRef(v187);
            v187 = sub_46EF4360ED20(a1, 90328, v124);
        }
        v72 = env;
        v73 = NativeSupport.raw(a1, 3, Object.class, 0, v11);
        v73[0] = v64;
        v79 = Long.valueOf();
        v73[1] = v79;
        v80 = Long.valueOf();
        v73[2] = v80;
        v84 = InternalUtil.invokeSpread();
        v86 = env;
        if (NativeSupport.hasException()) {
            v87 = NativeSupport.raw(a1);
            // label LABEL_116:
            v126 = env;
            if (RuntimeException.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_162;
            }
            v88 = NativeSupport.raw(a1, v87, RuntimeException.class);
            // goto LABEL_118;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (v84 != 0) {
                Throw(v84);
                // goto LABEL_82;
            }
            v111 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_82;
            // label LABEL_170:
            v87 = NativeSupport.raw(a1);
            // goto LABEL_116;
        }
        // label LABEL_82:
        v87 = NativeSupport.exceptionOccurred();
        // goto LABEL_116;
        // goto LABEL_115;
        if (arg2 == 0) {
            v63 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_56;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_62;
        }
        v61 = arg2.method();
        v63 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_56:
            v64 = NativeSupport.raw(a1);
            // goto LABEL_63;
        }
        if ((NativeSupport.raw(a1, v61, arg0)) == 0) {
            return false;
        }
        // label LABEL_84:
        if (arg2 == 0) {
            // goto LABEL_131;
        }
        v22 = arg2.aY();
        // label LABEL_17:
        if (v22.G != 0) {
            v22.G.decrementAndGet();
            return false;
        }
        // goto LABEL_131;
    }

    // native EA: 0x46ef37472f90  ((IBILa/Yk;La/nI;)V)
    // lift confidence: low
    private void lambda$captureMatching$4(int arg0, byte arg1, int arg2, Yk arg3, nI arg4) {
            long v19;
            long v27;

        v19 = Long.valueOf(((((((long)arg0) << 32) | (arg1 << 24)) | (arg2 & 0xFFFFFF)) ^ CFQ.a) ^ 0x5483AB76DCAC);
        // [invalid target] ((((((long)arg0) << 32) | (arg1 << 24)) | (arg2 & 0xFFFFFF)) ^ CFQ.a) ^ 0x5483AB76DCAC[0] = /*value unresolved*/ null;
        if (arg3 == 0) {
            // goto LABEL_19;
        }
        arg3[0] = /*value unresolved*/ null;
        if (arg4 == 0) {
            // goto LABEL_19;
        }
        arg4[0] = /*value unresolved*/ null;
        v27 = self.h(arg4);
        return;
        // label LABEL_19:
    }

    // native EA: 0x46ef37473370  ((La/nI;)J)
    // lift confidence: high
    private static long lambda$captureMatching$3(nI arg0) {
            return arg0.F;
    }

    // native EA: 0x46ef37473470  ((JILa/nI;)I)
    // lift confidence: medium
    private static int lambda$captureMatching$2(long arg0, int arg1, nI arg2) {
            long v13;
            long v18;
            long v19;
            long v23;
            long v27;
            long v30;
            long v36;
            long v45;
            long v48;
            long v56;
            long v58;
            long v64;
            long v67;

        if (((int)(NativeSupport.raw(90330, v67))) == 0) {
            v27 = Object.lookup();
            v30 = new Class[3];
            v30[0] = MethodHandles.Lookup.class;
            v30[1] = String.class;
            v30[2] = MethodType.class;
            v36 = MethodType.methodType();
            v27.findStatic();
            v45 = new Class[3];
            v48 = env;
            NativeSupport.raw(a1, v45, 0, Object.class);
            v45[1] = Long.TYPE;
            v45[2] = Long.TYPE;
            v56 = MethodType.methodType();
            v58 = new Object[3];
            v58[0] = v27;
            v58[1] = "\u00ec";
            v58[2] = v56;
            v67 = InternalUtil.invokeMethodHandle();
            v67 = InternalUtil.spreadOf();
            v64 = NewGlobalRef(v67);
            v67 = sub_46EF4360ED20(a1, 90330, v64);
        }
        v13 = new Object[3];
        v13[0] = arg2.s;
        v18 = Long.valueOf();
        v13[1] = v18;
        v19 = Long.valueOf();
        v13[2] = v19;
        v23 = InternalUtil.invokeSpread();
            return v23.intValue();
    }

    // native EA: 0x46ef37473f80  ((La/Yk;La/nI;)Z)
    // lift confidence: low
    private boolean lambda$captureMatching$1(Yk arg0, nI arg1) {
            int v8;
            long v11;
            long v12;

        v11.m256i_i64[0] = arg1;
        v11.m256i_i64[1] = arg0;
        v11.m256i_i64[2] = new Object[2];
        if (v11.m256i_i64[2] != 0) {
            *(v11.m256i_u64[2]) = *(v11.m256i_u64[1]);
            v11.m256i_i64[1] = v11.m256i_i64[3];
            v12 = 1;
            v11.m256i_i64[3] = v12;
            if (v11.m256i_i64[1] == 0) {
                // label LABEL_11:
                return false;
            }
            v11.m256i_i64[3][0] = /*value unresolved*/ null;
            v8 = *v11.m256i_i8;
            v11.m256i_i64[0] = v11.m256i_i64[1];
            v11.m256i_i32[6] = 0;
            v11.m256i_i64[2] = v11.m256i_i64[3];
            v11.m256i_i64[3] = v8;
            *((v8) + 1)[0] = /*value unresolved*/ null;
            self.t(v11);
            return false;
            // goto LABEL_11;
        }
    }

    // native EA: 0x46ef37474190  ((JLa/Ne;La/nI;)Z)
    // lift confidence: low
    private static boolean lambda$captureMatching$0(long arg0, Ne arg1, nI arg2) {
            long v11;
            long v16;
            long v17;
            long v21;
            long v23;
            long v24;
            long v27;
            long v30;
            long v38;
            long v42;
            long v48;
            long v51;
            long v53;
            long v59;
            long v61;
            byte v62;
            long v64;
            long v85;
            long v87;
            long v90;
            long v91;
            long v97;
            long v98;
            long v102;
            long v104;
            long v105;
            byte v141;
            long v143;
            long v145;
            long v152;
            long v154;
            long v158;
            long v163;
            long v164;
            long v168;
            long v170;
            long v176;
            long v231;
            long v236;
            long v238;

        if (((int)(NativeSupport.raw(90331, v236))) == 0) {
            v27 = Object.lookup();
            v30 = new Class[3];
            v30[0] = MethodHandles.Lookup.class;
            v30[1] = String.class;
            v30[2] = MethodType.class;
            v38 = MethodType.methodType();
            v238 = v27.findStatic();
            return false;
            v42 = new Class[2];
            v48 = GetStaticObjectField(Long.class);
            v42[0] = v48;
            v42[1] = Long.TYPE;
            v51 = MethodType.methodType();
            v53 = new Object[3];
            v53[0] = v27;
            v53[1] = "F";
            v53[2] = v51;
            v236 = InternalUtil.invokeMethodHandle();
            v236 = InternalUtil.spreadOf();
            v59 = NewGlobalRef(v236);
            v236 = sub_46EF4360ED20(a1, 90331, v59);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (v21 != 0) {
            // goto LABEL_16;
        }
        // goto LABEL_48;
        v61 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_74;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_48:
        v61 = env;
        v62 = NativeSupport.raw(a1, arg2, self.Q);
        if (v62 != 0) {
            return false;
        }
        // label LABEL_16:
        // goto LABEL_17;
        v23 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_17:
        v23 = env;
        v24 = NativeSupport.raw(a1, arg2, self.W);
        v23 = env;
        NativeSupport.raw(a1, v24, arg1);
        return false;
        // goto LABEL_56;
        v64 = NativeSupport.exceptionOccurred();
        // goto LABEL_57;
        // goto LABEL_73;
        // label LABEL_74:
        v85 = NativeSupport.raw(a1);
        // label LABEL_75:
        v87 = env;
        if (RuntimeException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_166;
        }
        if ((NativeSupport.raw(a1, v85, RuntimeException.class)) == 0) {
            v141 = v85 instanceof RuntimeException;
            // goto LABEL_151;
        }
        if (((int)(NativeSupport.raw(90332, v236))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_122;
            }
            if (lookup == 0) {
                // goto LABEL_122;
            }
            v143 = Object.lookup();
            // goto LABEL_122;
            v90 = env;
            if (Class.class == 0) {
                // goto LABEL_148;
            }
            v145 = NativeSupport.raw(a1, 3, Class.class, 0);
            v90 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_148;
            }
            NativeSupport.raw(a1, v145, 0, MethodHandles.Lookup.class);
            v90 = env;
            if (String.class == 0) {
                // goto LABEL_148;
            }
            NativeSupport.raw(a1, v145, 1, String.class);
            v90 = env;
            if (MethodType.class == 0) {
                // goto LABEL_148;
            }
            NativeSupport.raw(a1, v145, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_122;
            }
            v152 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_122;
            }
            // goto LABEL_122;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_122;
            }
            v154 = env;
            if (self.findStatic == 0) {
                v105 = NativeSupport.raw(a1);
                // goto LABEL_149;
            }
            v231 = NativeSupport.raw(a1, aBxes);
            v143.findStatic();
            // goto LABEL_122;
            v90 = env;
            if (Class.class == 0) {
                // goto LABEL_148;
            }
            v158 = NativeSupport.raw(a1, 3, Class.class, 0, v231, v152);
            v90 = env;
            if (Object.class == 0) {
                // goto LABEL_148;
            }
            NativeSupport.raw(a1, v158, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_122;
            }
            v163 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_202;
            }
            v164 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v158[1] = v164;
            v158[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_122;
            }
            v168 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_122;
            }
            v90 = env;
            if (Object.class == 0) {
                // label LABEL_148:
                v105 = NativeSupport.raw(a1);
                // goto LABEL_149;
            }
            v170 = NativeSupport.raw(a1, 3, Object.class, 0, v158);
            v170[0] = v143;
            v170[1] = "F";
            v170[2] = v168;
            if (InternalUtil.class == 0) {
                // goto LABEL_122;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_122;
            }
            v236 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_122;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_122;
            }
            v236 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_122;
            }
            v176 = NewGlobalRef(v236);
            v236 = sub_46EF4360ED20(a1, 90332, v176);
        }
        v90 = env;
        v91 = NativeSupport.raw(a1, 3, Object.class, 0, v11);
        v91[0] = v85;
        v97 = Long.valueOf();
        v91[1] = v97;
        v98 = Long.valueOf();
        v91[2] = v98;
        v102 = InternalUtil.invokeSpread();
        v104 = env;
        if ((NativeSupport.raw(a1)) == 0) {
            if (v102 != 0) {
                Throw(v102);
                // goto LABEL_122;
            }
            v163 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_122;
            // label LABEL_202:
            v105 = NativeSupport.raw(a1);
            // goto LABEL_149;
        }
        // label LABEL_122:
        v105 = NativeSupport.exceptionOccurred();
        // goto LABEL_149;
        // goto LABEL_148;
        // label LABEL_73:
        v85 = NativeSupport.exceptionOccurred();
        // goto LABEL_75;
    }

    // native EA: 0x46ef374767d0  ((JLjava/util/function/ToLongFunction;JLa/nI;La/pC;)Z)
    // lift confidence: low
    private boolean lambda$releaseReady$0(long arg0, ToLongFunction arg1, long arg2, nI arg3, pC arg4) {
            long v14;
            long v16;
            long v22;
            long v23;
            long v27;
            long v31;
            long v37;
            byte v38;
            long v42;
            long v45;
            long v53;
            long v58;
            long v64;
            long v67;
            long v69;
            long v75;
            long v77;
            long v78;
            long v81;
            long v83;
            long v88;
            long v89;
            long v93;
            long v94;
            long v98;
            long v100;
            long v107;
            long v112;
            long v121;
            long v123;
            long v129;
            long v133;
            long v137;
            long v138;
            long v144;
            long v145;
            long v149;
            long v151;
            long v152;
            long v154;
            long v161;
            long v163;
            long v167;
            long v172;
            long v174;
            long v178;
            long v180;
            long v186;
            long v191;
            long v197;
            long v199;
            long v206;
            long v211;
            long v220;
            long v222;
            long v229;
            long v230;
            long v232;
            long v238;
            long v242;
            long v243;
            Object[] v244 = new Object[5];
            long v246;

        v14 = CFQ.a ^ arg0;
        if (((int)(NativeSupport.raw(90340, v242))) == 0) {
            v42 = Object.lookup();
            v45 = new Class[3];
            v45[0] = MethodHandles.Lookup.class;
            v45[1] = String.class;
            v45[2] = MethodType.class;
            v53 = MethodType.methodType();
            v246 = v42.findStatic();
            return false;
            v58 = new Class[2];
            v64 = GetStaticObjectField(Long.class);
            v58[0] = v64;
            v58[1] = Long.TYPE;
            v67 = MethodType.methodType();
            v69 = new Object[3];
            v69[0] = v42;
            v69[1] = "F";
            v69[2] = v67;
            v242 = InternalUtil.invokeMethodHandle();
            v242 = InternalUtil.spreadOf();
            v75 = NewGlobalRef(v242);
            v242 = sub_46EF4360ED20(a1, 90340, v75);
        }
        v16 = new Object[2];
        v22 = Long.valueOf();
        v16[0] = v22;
        v23 = Long.valueOf();
        v16[1] = v23;
        v27 = InternalUtil.invokeSpread();
        if (arg4 == 0) {
            // goto LABEL_91;
        }
        if (arg1 == 0) {
            // goto LABEL_91;
        }
        v31 = NativeSupport.raw(a1, 0, arg1.applyAsLong(arg4.Mj()));
        if (arg4 != 0) {
            v243 = arg4.xY();
            if ((v27 != 0) || (v243 > (arg2 - v31))) {
                return false;
            }
            // goto LABEL_31;
            v37 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_147;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_31:
            v37 = env;
            v38 = arg3.W == NativeSupport.raw(a1, Ne.class, Ne.U);
            if (v38 == 0) {
                if (Object.class == 0) {
                    // goto LABEL_146;
                }
                // goto LABEL_146;
                if (Long.class == 0) {
                    // goto LABEL_146;
                }
                if (Long.class == 0) {
                    // goto LABEL_146;
                }
                v137 = env;
                if (NativeSupport.hasException()) {
                    // goto LABEL_146;
                }
                v191 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] v14 ^ 0x524E95B1F945[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_146;
                }
                arg4[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_146;
                }
                if (CFQ.class == 0) {
                    // goto LABEL_146;
                }
                if (self.F == 0) {
                    // goto LABEL_146;
                }
                self.F(arg4);
                return false;
                // goto LABEL_146;
                // label LABEL_234:
                v172 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_146;
                // label LABEL_236:
                v152 = NativeSupport.raw(a1);
                // label LABEL_188:
                v81 = env;
                if ((NativeSupport.raw(a1, v152, RuntimeException.class)) != 0) {
                    // label LABEL_190:
                    if (((int)(NativeSupport.raw(90343, v242))) != 0) {
                        // goto LABEL_80;
                    }
                    v197 = Object.lookup();
                    return false;
                    v199 = new Class[3];
                    v199[0] = MethodHandles.Lookup.class;
                    v199[1] = String.class;
                    v199[2] = MethodType.class;
                    v206 = MethodType.methodType();
                    return false;
                    v197.findStatic();
                    return false;
                    v211 = new Class[3];
                    v211[0] = Object.class;
                    v211[1] = Long.TYPE;
                    v211[2] = Long.TYPE;
                    v220 = MethodType.methodType();
                    v222 = new Object[3];
                    v222[0] = v197;
                    v222[1] = "F";
                    v222[2] = v220;
                    v242 = InternalUtil.invokeMethodHandle();
                    v242 = InternalUtil.spreadOf();
                    v129 = NewGlobalRef(v242);
                    // goto LABEL_121;
                }
                // label LABEL_220:
                v94 = env;
                // goto LABEL_221;
                // goto LABEL_219;
                // goto LABEL_187;
            }
            if (self == 0) {
                v229 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_233;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // label LABEL_224:
                    v230 = NativeSupport.exceptionOccurred();
                    // label LABEL_225:
                    v232 = env;
                    if (RuntimeException.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_220;
                    }
                    if ((NativeSupport.raw(a1, v230, RuntimeException.class)) == 0) {
                        if ((v230 instanceof RuntimeException) == 0) {
                            // goto LABEL_220;
                        }
                        // goto LABEL_190;
                    }
                    // label LABEL_129:
                    if (((int)(NativeSupport.raw(90342, v242))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_146;
                        }
                        if (lookup == 0) {
                            // goto LABEL_146;
                        }
                        v151 = Object.lookup();
                        // goto LABEL_146;
                        v137 = env;
                        if (Class.class == 0) {
                            // goto LABEL_187;
                        }
                        v154 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v137 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_187;
                        }
                        NativeSupport.raw(a1, v154, 0, MethodHandles.Lookup.class);
                        v137 = env;
                        if (String.class == 0) {
                            // goto LABEL_187;
                        }
                        NativeSupport.raw(a1, v154, 1, String.class);
                        v137 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_187;
                        }
                        NativeSupport.raw(a1, v154, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_146;
                        }
                        v161 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_146;
                        }
                        // goto LABEL_146;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_146;
                        }
                        v163 = env;
                        if (self.findStatic == 0) {
                            v152 = NativeSupport.raw(a1);
                            // goto LABEL_188;
                        }
                        v238 = NativeSupport.raw(a1, aBxes);
                        v151.findStatic();
                        // goto LABEL_146;
                        v137 = env;
                        if (Class.class == 0) {
                            // goto LABEL_187;
                        }
                        v167 = NativeSupport.raw(a1, 3, Class.class, 0, v238, v161, MethodHandles.Lookup.class, v242);
                        v137 = env;
                        if (Object.class == 0) {
                            // goto LABEL_187;
                        }
                        NativeSupport.raw(a1, v167, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_146;
                        }
                        v172 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_236;
                        }
                        v174 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v167[1] = v174;
                        v167[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_146;
                        }
                        v178 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_146;
                        }
                        v137 = env;
                        if (Object.class == 0) {
                            // goto LABEL_187;
                        }
                        v180 = NativeSupport.raw(a1, 3, Object.class, 0, v167);
                        v180[0] = v151;
                        v180[1] = "F";
                        v180[2] = v178;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_146;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_146;
                        }
                        v242 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_146;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_146;
                        }
                        v242 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_146;
                        }
                        v186 = NewGlobalRef(v242);
                        v242 = sub_46EF4360ED20(a1, 90342, v186);
                    }
                    v137 = env;
                    v138 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v138[0] = v230;
                    if (Long.class == 0) {
                        // goto LABEL_146;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_146;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_146;
                    }
                    v144 = Long.valueOf();
                    v138[1] = v144;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_146;
                    }
                    v145 = Long.valueOf();
                    v138[2] = v145;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_146;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_146;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_146;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_146;
                    }
                    v149 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_146;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_146;
                    }
                    if (v149 != 0) {
                        Throw();
                        // label LABEL_146:
                        v152 = NativeSupport.exceptionOccurred();
                        // goto LABEL_188;
                    }
                    // goto LABEL_234;
                    // label LABEL_187:
                    v152 = NativeSupport.raw(a1);
                    // goto LABEL_188;
                }
            }
            if (CFQ.class == 0) {
                // goto LABEL_224;
            }
            if (self.b == 0) {
                // goto LABEL_224;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_224;
            }
            if (Queue.class == 0) {
                // goto LABEL_224;
            }
            if (self.add == 0) {
                // goto LABEL_224;
            }
            if (v149.b != 0) {
                v243 = v149.b.add(arg4);
                return false;
                // goto LABEL_224;
            }
            v229 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_224;
            // label LABEL_233:
            v230 = NativeSupport.raw(a1);
            // goto LABEL_225;
            // goto LABEL_126;
            // label LABEL_147:
            v133 = NativeSupport.raw(a1);
            // goto LABEL_127;
            // label LABEL_126:
            v133 = NativeSupport.exceptionOccurred();
            // label LABEL_127:
            v81 = env;
            if (RuntimeException.class == 0) {
                // goto LABEL_219;
            }
            if ((NativeSupport.raw(a1, v133, RuntimeException.class)) == 0) {
                // goto LABEL_220;
            }
            // goto LABEL_129;
        } else {
            v77 = env;
            if (NullPointerException.class == 0) {
                v78 = NativeSupport.raw(a1);
                // label LABEL_77:
                v81 = env;
                if ((NativeSupport.raw(a1, v78, RuntimeException.class)) != 0) {
                    if (((int)(NativeSupport.raw(90341, v242))) != 0) {
                        // label LABEL_80:
                        v83 = new Object[3];
                        v83[0] = v78;
                        v88 = Long.valueOf();
                        v83[1] = v88;
                        v89 = Long.valueOf();
                        v83[2] = v89;
                        v93 = InternalUtil.invokeSpread();
                        if (v93 != 0) {
                            v94 = env;
                            // label LABEL_221:
                            NativeSupport.raw(a1);
                            return false;
                        }
                        // label LABEL_91:
                        return false;
                    }
                    v98 = Object.lookup();
                    return false;
                    v100 = new Class[3];
                    v100[0] = MethodHandles.Lookup.class;
                    v100[1] = String.class;
                    v100[2] = MethodType.class;
                    v107 = MethodType.methodType();
                    return false;
                    v98.findStatic();
                    return false;
                    v112 = new Class[3];
                    v112[0] = Object.class;
                    v112[1] = Long.TYPE;
                    v112[2] = Long.TYPE;
                    v121 = MethodType.methodType();
                    v123 = new Object[3];
                    v123[0] = v98;
                    v123[1] = "F";
                    v123[2] = v121;
                    v242 = InternalUtil.invokeMethodHandle();
                    v242 = InternalUtil.spreadOf();
                    v129 = NewGlobalRef(v242);
                    // label LABEL_121:
                    v242 = sub_46EF4360ED20(a1, 90341, v129);
                    // goto LABEL_80;
                }
                // goto LABEL_220;
                // label LABEL_219:
                NativeSupport.raw(a1);
                // goto LABEL_220;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v78 = NativeSupport.exceptionOccurred();
        // goto LABEL_77;
    }

    // native EA: 0x46ef374793f0  ((Ljava/util/function/Predicate;La/Yk;)Z)
    // lift confidence: medium
    private static boolean lambda$openIncoming$0(Predicate arg0, Yk arg1) {
            byte v8;

        v8 = arg1 instanceof Yo;
        if (v8 == 0) {
            // label LABEL_8:
            return false;
        }
        arg0.test(arg1);
        return false;
        // goto LABEL_8;
    }

    // native EA: 0x46ef37479540  ((Ljava/util/function/Predicate;La/Yk;)Z)
    // lift confidence: medium
    private static boolean lambda$openOutgoing$0(Predicate arg0, Yk arg1) {
            byte v8;

        v8 = arg1 instanceof YW;
        if (v8 == 0) {
            // label LABEL_8:
            return false;
        }
        arg0.test(arg1);
        return false;
        // goto LABEL_8;
    }

    // native EA: 0x46ef37479690  (()Ljava/lang/Boolean;)
    // lift confidence: high
    private static Boolean lambda$new$0() {
            long v5;

        v5 = 0;
            return v5 = Boolean.valueOf(v5);
    }

    public static void J(int[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static int[] i() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef37479740  ((Ljava/lang/Exception;)Ljava/lang/Exception;)
    // lift confidence: high
    private static Exception a(Exception arg0) {
        return arg0;
    }

    // native EA: 0x46ef37479750  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x7C3D;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (CFQ.d == 0) {
            // goto LABEL_206;
        }
        v158 = CFQ.d.get(v9);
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
        if (CFQ.c == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= CFQ.c.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(CFQ.c, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(CFQ.c, v40, 2);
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
        if (CFQ.e == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = CFQ.e.get(v158);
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
            if (((int)(NativeSupport.raw(90344, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 90344, v119);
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
            if (((int)(NativeSupport.raw(90345, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 90345, v125);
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
                        if (((int)(NativeSupport.raw(90349, v181))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x460043002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 90349, v155);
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
            if (CFQ.class == 0) {
                // goto LABEL_185;
            }
            if (CFQ.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (CFQ.e == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, CFQ.class, CFQ.e);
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
        if (CFQ.d == 0) {
            // goto LABEL_206;
        }
        v158 = CFQ.d.putIfAbsent(v9);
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

    // native EA: 0x46ef3747ba40  ((IJIIJ)I)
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

    // native EA: 0x46ef3747bb40  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = CFQ.a(v73);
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

    // native EA: 0x46ef3747c740  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (CFQ.class == 0) {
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
        if (((int)(NativeSupport.raw(90346, v100))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(&0x460043002F0061);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 90346, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(90347, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 90347, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(90348, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 90348, v86);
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

    // native EA: 0x46ef3747d9b0  ((JJ)I)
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
        if (CFQ.class == 0) {
            // goto LABEL_138;
        }
        if (CFQ.g == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CFQ.g == 0) {
            // goto LABEL_135;
        }
        if (v6 >= CFQ.g.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (CFQ.g[0] != 0) {
            // goto LABEL_7;
        }
        if (CFQ.class == 0) {
            // goto LABEL_138;
        }
        if (CFQ.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CFQ.f == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= CFQ.f.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((CFQ.f[0] != 0) && ((CFQ.f[0] instanceof String) != 0)) {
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
                    v62 = ((-5) + ((v5 >> 35) & 0x7F)) + ((((-5) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = CFQ.f[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (CFQ.f[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = CFQ.f[0].toCharArray();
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
                        if (CFQ.class == 0) {
                            break;
                        }
                        if (CFQ.g == 0) {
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
                        if (CFQ.g == 0) {
                            // goto LABEL_135;
                        }
                        CFQ.g[(int)v6] = v50;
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

    // native EA: 0x46ef3747e870  (()V)
    // lift confidence: low
    private static void a() {
            long v35;
            long v37;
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
            long v69;
            long v71;
            long v72;
            long v74;
            long v75;
            long v77;
            long v78;
            long v80;
            long v81;
            long v83;
            long v85;
            long v87;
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
            long v161;
            long v162;
            long v163;
            long v164;
            long v165;
            long v166;
            long v167;
            long v168;
            long v169;
            long v170;
            long v171;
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
            Object[] v239 = new Object[2];
            Object[] v241 = new Object[4];
            Object[] v244 = new Object[3];
            Object[] v246 = new Object[4];
            Object[] v248 = new Object[4];
            Object[] v250 = new Object[5];
            Object[] v253 = new Object[5];
            Object[] v256 = new Object[5];
            Object[] v258 = new Object[8];
            Object[] v261 = new Object[8];
            Object[] v264 = new Object[8];
            Object[] v267 = new Object[8];
            Object[] v270 = new Object[8];
            Object[] v273 = new Object[4];
            Object[] v274 = new Object[8];
            Object[] v276 = new Object[8];
            Object[] v278 = new Object[6];
            Object[] v279 = new Object[6];
            Object[] v280 = new Object[6];
            Object[] v281 = new Object[6];
            Object[] v282 = new Object[11];

        if (((int)(NativeSupport.raw(90350, v192))) != 0) {
            if (CFQ.f != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x4B003D002C0027);
            v192 = v35.intern();
            v37 = NewGlobalRef(v192);
            v192 = sub_46EF4360ED20(env, 90350, v37);
            if (CFQ.f != 0) {
                // label LABEL_7:
                CFQ.f[0] = v192;
                CFQ.f[1] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(90351, v191))) != 0) {
                    if (CFQ.g != 0) {
                        // goto LABEL_17;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v39 = NativeSupport.newString(stack);
                    v191 = v39.intern();
                    v41 = NewGlobalRef(v191);
                    v191 = sub_46EF4360ED20(env, 90351, v41);
                    if (CFQ.g != 0) {
                        // label LABEL_17:
                        CFQ.g[1] = v191;
                        if (((int)(NativeSupport.raw(90352, v190))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v42 = NativeSupport.newString(&0x2A004C0005006E);
                            v190 = v42.intern();
                            v44 = NewGlobalRef(v190);
                            v190 = sub_46EF4360ED20(env, 90352, v44);
                        }
                        CFQ.f[2] = v190;
                        if (((int)(NativeSupport.raw(90353, v189))) != 0) {
                        } else {
                            __rdtsc();
                            v45 = NativeSupport.newString(&5505032);
                            v189 = v45.intern();
                            v47 = NewGlobalRef(v189);
                            v189 = sub_46EF4360ED20(env, 90353, v47);
                        }
                        CFQ.f[3] = v189;
                        if (((int)(NativeSupport.raw(90354, v188))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v48 = NativeSupport.newString(stack);
                            v188 = v48.intern();
                            v50 = NewGlobalRef(v188);
                            v188 = sub_46EF4360ED20(env, 90354, v50);
                        }
                        CFQ.f[4] = v188;
                        if (((int)(NativeSupport.raw(90355, v187))) != 0) {
                        } else {
                            __rdtsc();
                            v51 = NativeSupport.newString(&0x35000100530055);
                            v187 = v51.intern();
                            v53 = NewGlobalRef(v187);
                            v187 = sub_46EF4360ED20(env, 90355, v53);
                        }
                        CFQ.f[5] = v187;
                        CFQ.f[6] = Void.TYPE;
                        if (((int)(NativeSupport.raw(90356, v186))) != 0) {
                            if (CFQ.g != 0) {
                                // label LABEL_39:
                                CFQ.g[6] = v186;
                                if (((int)(NativeSupport.raw(90357, v185))) != 0) {
                                } else {
                                    __rdtsc();
                                    v57 = NativeSupport.newString(&0x5300390059001A);
                                    v185 = v57.intern();
                                    v59 = NewGlobalRef(v185);
                                    v185 = sub_46EF4360ED20(env, 90357, v59);
                                }
                                CFQ.f[7] = v185;
                                if (((int)(NativeSupport.raw(90358, v184))) != 0) {
                                } else {
                                    __rdtsc();
                                    v60 = NativeSupport.newString(&0x280012004E0056);
                                    v184 = v60.intern();
                                    v62 = NewGlobalRef(v184);
                                    v184 = sub_46EF4360ED20(env, 90358, v62);
                                }
                                CFQ.f[8] = v184;
                                if (((int)(NativeSupport.raw(90359, v183))) != 0) {
                                } else {
                                    __rdtsc();
                                    v63 = NativeSupport.newString(&0x130054007B002B);
                                    v183 = v63.intern();
                                    v65 = NewGlobalRef(v183);
                                    v183 = sub_46EF4360ED20(env, 90359, v65);
                                }
                                CFQ.f[9] = v183;
                                if (((int)(NativeSupport.raw(90360, v182))) != 0) {
                                } else {
                                    __rdtsc();
                                    v66 = NativeSupport.newString(&0x360003007B001B);
                                    v182 = v66.intern();
                                    v68 = NewGlobalRef(v182);
                                    v182 = sub_46EF4360ED20(env, 90360, v68);
                                }
                                CFQ.f[10] = v182;
                                if (((int)(NativeSupport.raw(90361, v181))) != 0) {
                                } else {
                                    __rdtsc();
                                    v69 = NativeSupport.newString(&0x7F00140065);
                                    v181 = v69.intern();
                                    v71 = NewGlobalRef(v181);
                                    v181 = sub_46EF4360ED20(env, 90361, v71);
                                }
                                CFQ.f[11] = v181;
                                if (((int)(NativeSupport.raw(90362, v180))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v72 = NativeSupport.newString(stack);
                                    v180 = v72.intern();
                                    v74 = NewGlobalRef(v180);
                                    v180 = sub_46EF4360ED20(env, 90362, v74);
                                }
                                CFQ.f[12] = v180;
                                if (((int)(NativeSupport.raw(90363, v179))) != 0) {
                                } else {
                                    __rdtsc();
                                    v75 = NativeSupport.newString(&1900665);
                                    v179 = v75.intern();
                                    v77 = NewGlobalRef(v179);
                                    v179 = sub_46EF4360ED20(env, 90363, v77);
                                }
                                CFQ.f[13] = v179;
                                if (((int)(NativeSupport.raw(90364, v178))) != 0) {
                                } else {
                                    __rdtsc();
                                    v78 = NativeSupport.newString(&0x1D001D00040037);
                                    v178 = v78.intern();
                                    v80 = NewGlobalRef(v178);
                                    v178 = sub_46EF4360ED20(env, 90364, v80);
                                }
                                CFQ.f[14] = v178;
                                if (((int)(NativeSupport.raw(90365, v177))) != 0) {
                                } else {
                                    __rdtsc();
                                    v81 = NativeSupport.newString(&0x220031000F000F);
                                    v177 = v81.intern();
                                    v83 = NewGlobalRef(v177);
                                    v177 = sub_46EF4360ED20(env, 90365, v83);
                                }
                                CFQ.f[15] = v177;
                                if (((int)(NativeSupport.raw(90366, v176))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v85 = NativeSupport.newString(stack);
                                    v176 = v85.intern();
                                    v87 = NewGlobalRef(v176);
                                    v176 = sub_46EF4360ED20(env, 90366, v87);
                                }
                                CFQ.f[16] = v176;
                                CFQ.f[17] = Integer.TYPE;
                                if (((int)(NativeSupport.raw(90367, v175))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v96 = NativeSupport.newString(stack);
                                    v175 = v96.intern();
                                    v98 = NewGlobalRef(v175);
                                    v175 = sub_46EF4360ED20(env, 90367, v98);
                                }
                                if (CFQ.g != 0) {
                                    CFQ.g[17] = v175;
                                    if (((int)(NativeSupport.raw(90368, v174))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v100 = NativeSupport.newString(stack);
                                        v174 = v100.intern();
                                        v102 = NewGlobalRef(v174);
                                        v174 = sub_46EF4360ED20(env, 90368, v102);
                                    }
                                    CFQ.f[18] = v174;
                                    if (((int)(NativeSupport.raw(90370, v173))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v104 = NativeSupport.newString(stack);
                                        v173 = v104.intern();
                                        v106 = NewGlobalRef(v173);
                                        v173 = sub_46EF4360ED20(env, 90370, v106);
                                    }
                                    CFQ.f[19] = v173;
                                    if (((int)(NativeSupport.raw(90371, v172))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v108 = NativeSupport.newString(stack);
                                        v172 = v108.intern();
                                        v110 = NewGlobalRef(v172);
                                        v172 = sub_46EF4360ED20(env, 90371, v110);
                                    }
                                    CFQ.f[20] = v172;
                                    if (((int)(NativeSupport.raw(90373, v171))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v112 = NativeSupport.newString(stack);
                                        v171 = v112.intern();
                                        v114 = NewGlobalRef(v171);
                                        v171 = sub_46EF4360ED20(env, 90373, v114);
                                    }
                                    CFQ.f[21] = v171;
                                    if (((int)(NativeSupport.raw(90374, v170))) != 0) {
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
                                        v170 = v116.intern();
                                        v118 = NewGlobalRef(v170);
                                        v170 = sub_46EF4360ED20(env, 90374, v118);
                                    }
                                    CFQ.f[22] = v170;
                                    if (((int)(NativeSupport.raw(90375, v169))) != 0) {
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
                                        v169 = v120.intern();
                                        v122 = NewGlobalRef(v169);
                                        v169 = sub_46EF4360ED20(env, 90375, v122);
                                    }
                                    CFQ.f[23] = v169;
                                    if (((int)(NativeSupport.raw(90376, v168))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v124 = NativeSupport.newString(stack);
                                        v168 = v124.intern();
                                        v126 = NewGlobalRef(v168);
                                        v168 = sub_46EF4360ED20(env, 90376, v126);
                                    }
                                    CFQ.f[24] = v168;
                                    if (((int)(NativeSupport.raw(90377, v167))) != 0) {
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
                                        v128 = NativeSupport.newString(stack);
                                        v167 = v128.intern();
                                        v130 = NewGlobalRef(v167);
                                        v167 = sub_46EF4360ED20(env, 90377, v130);
                                    }
                                    CFQ.f[25] = v167;
                                    if (((int)(NativeSupport.raw(90379, v166))) != 0) {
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
                                        v132 = NativeSupport.newString(stack);
                                        v166 = v132.intern();
                                        v134 = NewGlobalRef(v166);
                                        v166 = sub_46EF4360ED20(env, 90379, v134);
                                    }
                                    CFQ.f[26] = v166;
                                    if (((int)(NativeSupport.raw(90381, v165))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v136 = NativeSupport.newString(stack);
                                        v165 = v136.intern();
                                        v138 = NewGlobalRef(v165);
                                        v165 = sub_46EF4360ED20(env, 90381, v138);
                                    }
                                    CFQ.f[27] = v165;
                                    if (((int)(NativeSupport.raw(90383, v164))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v140 = NativeSupport.newString(stack);
                                        v164 = v140.intern();
                                        v142 = NewGlobalRef(v164);
                                        v164 = sub_46EF4360ED20(env, 90383, v142);
                                    }
                                    CFQ.f[28] = v164;
                                    if (((int)(NativeSupport.raw(90384, v163))) != 0) {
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
                                        v163 = v144.intern();
                                        v146 = NewGlobalRef(v163);
                                        v163 = sub_46EF4360ED20(env, 90384, v146);
                                    }
                                    CFQ.f[29] = v163;
                                    if (((int)(NativeSupport.raw(90386, v162))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v148 = NativeSupport.newString(stack);
                                        v162 = v148.intern();
                                        v150 = NewGlobalRef(v162);
                                        v162 = sub_46EF4360ED20(env, 90386, v150);
                                    }
                                    CFQ.f[30] = v162;
                                    if (((int)(NativeSupport.raw(90387, v161))) != 0) {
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
                                        v152 = NativeSupport.newString(stack);
                                        v161 = v152.intern();
                                        v154 = NewGlobalRef(v161);
                                        v161 = sub_46EF4360ED20(env, 90387, v154);
                                    }
                                    CFQ.f[31] = v161;
                                    if (((int)(NativeSupport.raw(90388, v160))) != 0) {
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
                                        v160 = v156.intern();
                                        v158 = NewGlobalRef(v160);
                                        v160 = sub_46EF4360ED20(env, 90388, v158);
                                    }
                                    CFQ.f[32] = v160;
                                    return;
                                }
                                // label LABEL_161:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v54 = NativeSupport.newString(stack);
                            v186 = v54.intern();
                            v56 = NewGlobalRef(v186);
                            v186 = sub_46EF4360ED20(env, 90356, v56);
                            if (CFQ.g != 0) {
                                // goto LABEL_39;
                            }
                        }
                        // goto LABEL_161;
                    }
                }
                // goto LABEL_161;
            }
        }
        // goto LABEL_161;
    }

    // native EA: 0x46ef37482030  ((JJ)Ljava/lang/Class;)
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

        v53 = CFQ.a(arg0);
        v54 = v53;
        if (CFQ.f == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= CFQ.f.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((CFQ.f[0] == 0) || (v15 = CFQ.f[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((CFQ.f[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (CFQ.class == 0) {
            // goto LABEL_41;
        }
        if (CFQ.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (CFQ.g == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, CFQ.class, CFQ.g);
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
        if (CFQ.class == 0) {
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
        if (CFQ.class == 0) {
            // goto LABEL_41;
        }
        if (CFQ.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, CFQ.class, CFQ.f);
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

    // native EA: 0x46ef37482810  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef37482c90  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (CFQ.class == 0) {
            // goto LABEL_4;
        }
        if (CFQ.a == 0) {
            // goto LABEL_4;
        }
        v30 = CFQ.a(arg0);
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
                if (CFQ.class == 0) {
                    // goto LABEL_4;
                }
                if (CFQ.b == 0) {
                    // goto LABEL_4;
                }
                v30 = CFQ.b(v30);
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

    // native EA: 0x46ef37483070  ((JJ)Ljava/lang/reflect/Field;)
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

        if (CFQ.class == 0) {
            // goto LABEL_4;
        }
        if (CFQ.a == 0) {
            // goto LABEL_4;
        }
        v150 = CFQ.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CFQ.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (CFQ.f == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= CFQ.f.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (CFQ.f[0] != 0) {
            v16 = CFQ.f[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (CFQ.g == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (CFQ.g == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < CFQ.g.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (CFQ.g[0] != 0) {
                        v150 = CFQ.g[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (CFQ.g[0] != 0) {
                            v150 = CFQ.g[0].substring(v151);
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
                            if (CFQ.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CFQ.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = CFQ.b(v150);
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
                            if (CFQ.g[0] != 0) {
                                v150 = CFQ.g[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (CFQ.g[0] != 0) {
                                    v150 = CFQ.g[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (CFQ.g[0] != 0) {
                                        v150 = CFQ.g[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = CFQ.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (CFQ.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = CFQ.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (CFQ.f == 0) {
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
                                                if (CFQ.f == 0) {
                                                    // goto LABEL_182;
                                                }
                                                CFQ.f[(int)v151] = v124;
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
                                                        if (CFQ.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (CFQ.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = CFQ.b(v150);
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
                                            if (CFQ.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CFQ.g[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(90369, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 90369, v94);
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
                                                if (((int)(NativeSupport.raw(90372, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 90372, v148);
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
                                            if (CFQ.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CFQ.g[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = CFQ.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (CFQ.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (CFQ.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = CFQ.b(&0x408D3174604EA);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = CFQ.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (CFQ.class == 0) {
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
        v108 = CFQ.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (CFQ.f[0] == 0) {
            // goto LABEL_182;
        }
        v150 = CFQ.f[0].getKey();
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

    // native EA: 0x46ef37485050  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef374857d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (CFQ.class == 0) {
            // goto LABEL_4;
        }
        if (CFQ.a == 0) {
            // goto LABEL_4;
        }
        v37 = CFQ.a(arg0);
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
                if (CFQ.class == 0) {
                    // goto LABEL_4;
                }
                if (CFQ.b == 0) {
                    // goto LABEL_4;
                }
                v37 = CFQ.b(v37);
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

    // native EA: 0x46ef37485c30  ((JJ)Ljava/lang/reflect/Method;)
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

        if (CFQ.class == 0) {
            // goto LABEL_4;
        }
        if (CFQ.a == 0) {
            // goto LABEL_4;
        }
        v315 = CFQ.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CFQ.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (CFQ.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= CFQ.f.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((CFQ.f[0] == 0) || (v16 = CFQ.f[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = CFQ.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (CFQ.f[0] != 0) {
                v315 = CFQ.f[0].getKey();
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
        if (CFQ.class == 0) {
            // goto LABEL_4;
        }
        if (CFQ.b == 0) {
            // goto LABEL_4;
        }
        v315 = CFQ.b(v315);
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
                if (CFQ.class == 0) {
                    // goto LABEL_4;
                }
                if (CFQ.b == 0) {
                    // goto LABEL_4;
                }
                v315 = CFQ.b(v315);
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
        if (CFQ.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (CFQ.a == 0) {
                // goto LABEL_4;
            }
            v315 = CFQ.a(&AbstractMap.SimpleImmutableEntry.g[0]);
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
            if (((int)(NativeSupport.raw(90378, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 90378, v105);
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
                v315 = CFQ.b(&0x408D3174604EA);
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
                            if (CFQ.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CFQ.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = CFQ.b(v315);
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
                        if (CFQ.f == 0) {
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
                        if (CFQ.f == 0) {
                            // goto LABEL_289;
                        }
                        CFQ.f[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(90380, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 90380, v172);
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
                        if (((int)(NativeSupport.raw(90382, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 90382, v197);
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
                        if (CFQ.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CFQ.f[0].getName();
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
                        if (CFQ.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CFQ.f[0].getName();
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
                                if (((int)(NativeSupport.raw(90385, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 90385, v223);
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
                        if (CFQ.class == 0) {
                            // goto LABEL_4;
                        }
                        if (CFQ.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = CFQ.b(&0x408D3174604EA);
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
            if (CFQ.class == 0) {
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

    // native EA: 0x46ef37489150  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 197)) > 0xE) || (, !(_bittest(&16417, (int)(v139 + 59))))) {
            if (((int)v139) != 73) {
                if (CFQ.class == 0) {
                    // goto LABEL_19;
                }
                if (CFQ.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (CFQ.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, CFQ.class, CFQ.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (CFQ.f == 0) {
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
                v139 = NativeSupport.raw(a1, CFQ.class, CFQ.f);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (CFQ.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, CFQ.class, CFQ.a, arg4);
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
                                    if (v139 == 70) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 236) {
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
        if (CFQ.class == 0) {
            // goto LABEL_19;
        }
        if (CFQ.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, CFQ.class, CFQ.c, arg4);
        v20 = env;
        if (CFQ.f == 0) {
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
        v139 = NativeSupport.raw(a1, CFQ.class, CFQ.f);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (CFQ.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, CFQ.class, CFQ.a, arg4);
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
                            case 211:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 202:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 73:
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
        if (((int)(NativeSupport.raw(90389, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 90389, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(90391, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 90391, v111);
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
        if (((int)(NativeSupport.raw(90393, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 90393, v114);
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

    // native EA: 0x46ef3748af60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = CFQ.a(arg0);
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

    // native EA: 0x46ef3748b5e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (CFQ.class == 0) {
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
        if (CFQ.class == 0) {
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
        if (((int)(NativeSupport.raw(90390, v93))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v58 = NativeSupport.newString(&0x460043002F0061);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 90390, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(90392, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 90392, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(90394, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 90394, v79);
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
            super.<init>(v86, CFQ.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3748c7a0  (()V)
    // lift confidence: low
    private static void _331891a94948278bc99dee7dd34056f1() {
            long v14;
            long v25;
            long v31;
            long v36;
            long v37;
            long v41;
            long v46;
            long v50;
            long v52;
            int v55;
            long v59;
            long v61;
            long v64;
            long v69;
            long v76;
            long v83;
            long v86;
            long v88;
            long v94;
            long v95;
            long v97;
            long v98;
            long v100;
            int v102;
            int v105;
            long v112;
            long v117;
            long v119;
            long v120;
            long v122;
            int v124;
            long v129;
            long v130;
            long v132;
            long v136;
            long v138;
            long v140;
            long v142;
            long v144;
            long v146;
            long v148;
            long v150;
            long v152;
            int v156;
            int v158;
            long v160;
            int v161;
            long v163;
            int v164;
            long v166;
            int v167;
            long v169;
            int v170;
            int v172;
            int v176;
            long v177;
            int v178;
            long v179;
            int v180;
            long v181;
            int v182;
            long v183;
            int v184;
            long v185;
            int v186;
            long v187;
            int v188;
            long v189;
            int v190;
            long v191;
            int v192;
            int v202;
            int v204;
            long v213;
            long v221;
            long v222;
            long v223;
            long v224;
            long v239;
            long v240;
            long v242;
            long v243;
            long v244;
            long v245;
            int v267;
            Object[] v268 = new Object[2];
            Object[] v270 = new Object[4];
            Object[] v272 = new Object[13];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v221 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v221 == 0) {
            // goto LABEL_223;
        }
        v221 = v221.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Wi == 0) {
            // goto LABEL_4;
        }
        v221 = odd.Wi(v221);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CFQ.class == 0) {
            // goto LABEL_4;
        }
        if (CFQ.a == 0) {
            // goto LABEL_4;
        }
        CFQ.a = v221;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = CFQ.a ^ 0x792CE76BC366;
        v221 = (int)(((CFQ.a ^ 0x792CE76BC366) >> 32) >>> 32);
        v221 = 33;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v221 = new Object[(int)v221];
        if (v221 == 0) {
            // goto LABEL_4;
        }
        if (CFQ.f == 0) {
            // goto LABEL_4;
        }
        CFQ.f = v221;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v221 = 33;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v221 = new String[(int)v221];
        if (v221 == 0) {
            // goto LABEL_4;
        }
        if (CFQ.g == 0) {
            // goto LABEL_4;
        }
        CFQ.g = v221;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CFQ.a == 0) {
            // goto LABEL_4;
        }
        CFQ.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v25 = new HashMap();
        if (v25 == 0) {
            // goto LABEL_4;
        }
        v223.m256i_i64[0] = v25;
        v223.m256i_i32[2] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v223.m256i_i64[0] == 0) {
            // goto LABEL_223;
        }
        super.<init>(v223.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CFQ.class == 0) {
            // goto LABEL_4;
        }
        if (CFQ.e == 0) {
            // goto LABEL_4;
        }
        CFQ.e = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v223.m256i_i64[0] = v14;
        if (((int)(NativeSupport.raw(90395, v240))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v59 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v61 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v64 = env;
            NativeSupport.raw(a1, v61, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v61[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v61[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v69 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v59.findStatic();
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
            v76 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v76[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v83 = GetStaticObjectField(Long.class);
            v76[1] = v83;
            v76[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v86 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v88 = new Object[3];
            v88[0] = v59;
            v88[1] = "F";
            v88[2] = v86;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v240 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v240 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v94 = NewGlobalRef(v240);
            v240 = sub_46EF4360ED20(a1, 90395, v94);
        }
        v31 = new Object[3];
        v31[0] = 0;
        v36 = Long.valueOf();
        v31[1] = v36;
        v37 = Long.valueOf();
        v31[2] = v37;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(90396, v245))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v95 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v245 = v95.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v97 = NewGlobalRef(v245);
            v41 = sub_46EF4360ED20(a1, 90396, v97);
        }
        v221 = Cipher.getInstance(v41);
        v222 = (int)(((int)(v221 >>> 32)) >>> 32);
        v222 = 2;
        if (((int)(NativeSupport.raw(90398, v244))) != 0) {
        } else {
            __rdtsc();
            v98 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v244 = v98.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v100 = NewGlobalRef(v244);
            v46 = sub_46EF4360ED20(a1, 90398, v100);
        }
        v223.m256i_i64[0] = v46;
        v223.m256i_i64[0] = SecretKeyFactory.getInstance(v223);
        v223.m256i_i32[2] = 8;
        v50 = new byte[8];
        v223.m256i_i64[1] = v50;
        if (v50 != 0) {
            v223.m256i_i64[2] = v50;
            v223.m256i_i32[6] = 0;
            v52 = HIBYTE(CFQ.a);
            v224 = (int)(((int)(v52 >>> 32)) >>> 32);
            v224 = (byte)v52;
            if ((v223.m256i_i32[6] >= v50.length) || (v223.m256i_i32[6] < 0)) {
                // label LABEL_211:
                // goto LABEL_224;
            }
            NativeSupport.setByteArrayRegion(v50, v223.m256i_u32[6], 1, v224);
            while (1) {
                v223.m256i_i64[2] = v223.m256i_i64[1];
                v223.m256i_i32[6] = 1;
                v224 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v223.m256i_i64[1] == 0) {
                    break;
                }
                v105 = v223.m256i_i64[1].length;
                if ((v223.m256i_i32[6] >= v105) || (v223.m256i_i32[6] < 0)) {
                    // goto LABEL_211;
                }
                NativeSupport.setByteArrayRegion(v223.m256i_i64[1], v223.m256i_u32[6], 1, v224);
                if (0 >= 0xFF) {
                    v267 = *v223.m256i_i8;
                    *v223.m256i_i8 = v267;
                } else {
                    v102 = 0 + 1;
                }
                v223.m256i_i32[4] = ++v55;
                v223.m256i_i32[6] = 8;
                if (8 == 64) {
                    v223.m256i_i64[2] = new DESKeySpec();
                    if (v223.m256i_i64[2] != 0) {
                        *(v223.m256i_u64[2]) = *(v223.m256i_u64[1]);
                        v223.m256i_i64[1] = v223.m256i_i64[3];
                        v223.m256i_i64[2] = v223.m256i_i64[3];
                        v223.m256i_i64[3] = v223.m256i_i64[2];
                        if (v223.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v223.m256i_u64[3]);
                        if (v223.m256i_i64[0] == 0) {
                            break;
                        }
                        v223.m256i_i64[0] = v223.m256i_i64[0].generateSecret(v223.m256i_u64[1]);
                        v112 = new IvParameterSpec();
                        v223.m256i_i64[1] = v112;
                        if (v112 != 0) {
                            v223.m256i_i64[2] = v112;
                            v223.m256i_i32[6] = 8;
                            v223.m256i_i64[3] = new byte[8];
                            if (v223.m256i_i64[3] != 0) {
                                if (v223.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v223.m256i_u64[3]);
                                if (v221 == 0) {
                                    break;
                                }
                                v221.init(v222);
                                v221 = 2;
                                v117 = new long[2];
                                if (v117 != 0) {
                                    v221 = 0;
                                    if (((int)(NativeSupport.raw(90400, v243))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v120 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v243 = v120.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v122 = NewGlobalRef(v243);
                                        v119 = sub_46EF4360ED20(a1, 90400, v122);
                                    }
                                    v221 = sub_46EF4360F510(a1, v119);
                                    v222 = 0;
                                    v223.m256i_i32[0] = 8;
                                    while (1) {
                                        v239 = 0;
                                        if (self.substring == 0) {
                                            break;
                                        }
                                        if (v119 == 0) {
                                            // goto LABEL_223;
                                        }
                                        v221 = v119.substring(v222);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (((int)(NativeSupport.raw(90402, v242))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v130 = NativeSupport.newString(stack);
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v242 = v130.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v132 = NewGlobalRef(v242);
                                            v129 = sub_46EF4360ED20(a1, 90402, v132);
                                        }
                                        if (self.getBytes == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v221 == 0) {
                                            // goto LABEL_223;
                                        }
                                        v221 = v221.getBytes(v129);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v222 = v239;
                                        v223.m256i_i64[0] = v221;
                                        v223.m256i_i32[2] = 0;
                                        if (v221 == 0) {
                                            // goto LABEL_223;
                                        }
                                        if (v223.m256i_i32[2] >= v221.length) {
                                            // goto LABEL_211;
                                        }
                                        if (v223.m256i_i32[2] < 0) {
                                            // goto LABEL_211;
                                        }
                                        v136 = GetPrimitiveArrayCritical(v221, 0);
                                        v223.m256i_i32[0] = *(v136 + v223.m256i_i32[2]);
                                        ReleasePrimitiveArrayCritical(v221, v136, 2);
                                        v223.m256i_i64[0] = ((long)v223.m256i_u32[0]) << 56;
                                        v223.m256i_i64[1] = v221;
                                        v223.m256i_i32[4] = 1;
                                        if (v223.m256i_i32[4] >= v221.length) {
                                            // goto LABEL_211;
                                        }
                                        if (v223.m256i_i32[4] < 0) {
                                            // goto LABEL_211;
                                        }
                                        v138 = GetPrimitiveArrayCritical(v221, 0);
                                        v223.m256i_i32[2] = *(v138 + v223.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v221, v138, 2);
                                        v223.m256i_i64[2] = 2;
                                        v223.m256i_i64[0] = ((long)v223.m256i_u8[8]) << 48;
                                        v223.m256i_i64[1] = v221;
                                        if (v223.m256i_i32[4] >= v221.length) {
                                            // goto LABEL_211;
                                        }
                                        if (v223.m256i_i32[4] < 0) {
                                            // goto LABEL_211;
                                        }
                                        v140 = GetPrimitiveArrayCritical(v221, 0);
                                        v223.m256i_i32[2] = *(v140 + v223.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v221, v140, 2);
                                        v223.m256i_i64[2] = 3;
                                        v223.m256i_i64[0] = ((long)v223.m256i_u8[8]) << 40;
                                        v223.m256i_i64[1] = v221;
                                        if (v223.m256i_i32[4] >= v221.length) {
                                            // goto LABEL_211;
                                        }
                                        if (v223.m256i_i32[4] < 0) {
                                            // goto LABEL_211;
                                        }
                                        v142 = GetPrimitiveArrayCritical(v221, 0);
                                        v223.m256i_i32[2] = *(v142 + v223.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v221, v142, 2);
                                        v223.m256i_i64[2] = 4;
                                        v223.m256i_i64[0] = ((long)v223.m256i_u8[8]) << 32;
                                        v223.m256i_i64[1] = v221;
                                        if (v223.m256i_i32[4] >= v221.length) {
                                            // goto LABEL_211;
                                        }
                                        if (v223.m256i_i32[4] < 0) {
                                            // goto LABEL_211;
                                        }
                                        v144 = GetPrimitiveArrayCritical(v221, 0);
                                        v223.m256i_i32[2] = *(v144 + v223.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v221, v144, 2);
                                        v223.m256i_i64[2] = 5;
                                        v223.m256i_i64[0] = (int)(v223.m256i_i32[2] << 24);
                                        v223.m256i_i64[1] = v221;
                                        if (v223.m256i_i32[4] >= v221.length) {
                                            // goto LABEL_211;
                                        }
                                        if (v223.m256i_i32[4] < 0) {
                                            // goto LABEL_211;
                                        }
                                        v146 = GetPrimitiveArrayCritical(v221, 0);
                                        v223.m256i_i32[2] = *(v146 + v223.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v221, v146, 2);
                                        v223.m256i_i64[2] = 6;
                                        v223.m256i_i64[0] = v223.m256i_u8[8] << 16;
                                        v223.m256i_i64[1] = v221;
                                        if (v223.m256i_i32[4] >= v221.length) {
                                            // goto LABEL_211;
                                        }
                                        if (v223.m256i_i32[4] < 0) {
                                            // goto LABEL_211;
                                        }
                                        v148 = GetPrimitiveArrayCritical(v221, 0);
                                        v223.m256i_i32[2] = *(v148 + v223.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v221, v148, 2);
                                        v223.m256i_i64[2] = 7;
                                        v223.m256i_i64[0] = (int)(v223.m256i_i16[4] << 8);
                                        v223.m256i_i64[1] = v221;
                                        if ((v223.m256i_i32[4] >= v221.length) || (v223.m256i_i32[4] < 0)) {
                                            // goto LABEL_211;
                                        }
                                        v150 = GetPrimitiveArrayCritical(v221, 0);
                                        v223.m256i_i32[2] = *(v150 + v223.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v221, v150, 2);
                                        v223.m256i_i64[0] = v223.m256i_u8[8];
                                        v223.m256i_i64[1] = 0xFFFFFFFF;
                                        *(v223.m256i_u64[1]) = *v223.m256i_i8;
                                        v223.m256i_i64[0] = v223.m256i_i64[2];
                                        v223.m256i_i32[2] = 8;
                                        v152 = new byte[8];
                                        v223.m256i_i64[1] = v152;
                                        if (v152 == 0) {
                                            // goto LABEL_4;
                                        }
                                        v223.m256i_i64[2] = v152;
                                        v223.m256i_i32[6] = 0;
                                        v224 = (int)(SHIBYTE(v223.m256i_u64[1]));
                                        if (v223.m256i_i32[6] >= v152.length) {
                                            // goto LABEL_211;
                                        }
                                        if (v223.m256i_i32[6] < 0) {
                                            // goto LABEL_211;
                                        }
                                        NativeSupport.setByteArrayRegion(v152, v223.m256i_u32[6], 1, v224);
                                        v223.m256i_i64[2] = v223.m256i_i64[1];
                                        v223.m256i_i32[6] = 1;
                                        v224 = (int)(SBYTE6(v223.m256i_u64[1]));
                                        v156 = v223.m256i_i64[1].length;
                                        if (v223.m256i_i32[6] >= v156) {
                                            // goto LABEL_211;
                                        }
                                        if (v223.m256i_i32[6] < 0) {
                                            // goto LABEL_211;
                                        }
                                        NativeSupport.setByteArrayRegion(v223.m256i_i64[1], v223.m256i_u32[6], 1, v224);
                                        v223.m256i_i64[2] = v223.m256i_i64[1];
                                        v223.m256i_i32[6] = 2;
                                        v224 = (int)(SBYTE5(v223.m256i_u64[1]));
                                        v158 = v223.m256i_i64[1].length;
                                        if (v223.m256i_i32[6] >= v158) {
                                            // goto LABEL_211;
                                        }
                                        if (v223.m256i_i32[6] < 0) {
                                            // goto LABEL_211;
                                        }
                                        NativeSupport.setByteArrayRegion(v223.m256i_i64[1], v223.m256i_u32[6], 1, v224);
                                        v223.m256i_i64[2] = v223.m256i_i64[1];
                                        v223.m256i_i32[6] = 3;
                                        v160 = (int)(v223.m256i_u64[1] >>> 32);
                                        v160 = SBYTE4(v223.m256i_u64[1]);
                                        v161 = v223.m256i_i64[1].length;
                                        if (v223.m256i_i32[6] >= v161) {
                                            // goto LABEL_211;
                                        }
                                        if (v223.m256i_i32[6] < 0) {
                                            // goto LABEL_211;
                                        }
                                        NativeSupport.setByteArrayRegion(v223.m256i_i64[1], v223.m256i_u32[6], 1, v160);
                                        v223.m256i_i64[2] = v223.m256i_i64[1];
                                        v223.m256i_i32[6] = 4;
                                        v163 = v223.m256i_u64[1] >> 24;
                                        v163 = SBYTE3(v223.m256i_u64[1]);
                                        v164 = v223.m256i_i64[1].length;
                                        if (v223.m256i_i32[6] >= v164) {
                                            // goto LABEL_211;
                                        }
                                        if (v223.m256i_i32[6] < 0) {
                                            // goto LABEL_211;
                                        }
                                        NativeSupport.setByteArrayRegion(v223.m256i_i64[1], v223.m256i_u32[6], 1, v163);
                                        v223.m256i_i64[2] = v223.m256i_i64[1];
                                        v223.m256i_i32[6] = 5;
                                        v166 = v223.m256i_u64[1] >> 16;
                                        v166 = SBYTE2(v223.m256i_u64[1]);
                                        v167 = v223.m256i_i64[1].length;
                                        if (v223.m256i_i32[6] >= v167) {
                                            // goto LABEL_211;
                                        }
                                        if (v223.m256i_i32[6] < 0) {
                                            // goto LABEL_211;
                                        }
                                        NativeSupport.setByteArrayRegion(v223.m256i_i64[1], v223.m256i_u32[6], 1, v166);
                                        v223.m256i_i64[2] = v223.m256i_i64[1];
                                        v223.m256i_i32[6] = 6;
                                        v169 = v223.m256i_u64[1] >> 8;
                                        v169 = SBYTE1(v223.m256i_u64[1]);
                                        v170 = v223.m256i_i64[1].length;
                                        if (v223.m256i_i32[6] >= v170) {
                                            // goto LABEL_211;
                                        }
                                        if (v223.m256i_i32[6] < 0) {
                                            // goto LABEL_211;
                                        }
                                        NativeSupport.setByteArrayRegion(v223.m256i_i64[1], v223.m256i_u32[6], 1, v169);
                                        v223.m256i_i64[2] = v223.m256i_i64[1];
                                        v223.m256i_i32[6] = 7;
                                        v224 = (int)(((int)(v223.m256i_u64[1] >>> 32)) >>> 32);
                                        v224 = (byte)v223.m256i_u64[1];
                                        v172 = v223.m256i_i64[1].length;
                                        if ((v223.m256i_i32[6] >= v172) || (v223.m256i_i32[6] < 0)) {
                                            // goto LABEL_211;
                                        }
                                        NativeSupport.setByteArrayRegion(v223.m256i_i64[1], v223.m256i_u32[6], 1, v224);
                                        v223.m256i_i64[1] = v221;
                                        v223.m256i_i64[2] = v223.m256i_i64[1];
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v223.m256i_i64[1] == 0) {
                                            // goto LABEL_223;
                                        }
                                        v223.m256i_i64[1] = v223.m256i_i64[1].doFinal(v223.m256i_u64[2]);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v223.m256i_i32[4] = 0;
                                        if (v223.m256i_i64[1] == 0) {
                                            // goto LABEL_223;
                                        }
                                        v176 = v223.m256i_i64[1].length;
                                        if (v223.m256i_i32[4] >= v176) {
                                            // goto LABEL_211;
                                        }
                                        if (v223.m256i_i32[4] < 0) {
                                            // goto LABEL_211;
                                        }
                                        v177 = GetPrimitiveArrayCritical(v223.m256i_i64[1], 0);
                                        v223.m256i_i32[2] = *(v177 + v223.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v223.m256i_i64[1], v177, 2);
                                        v223.m256i_i64[1] = ((long)v223.m256i_u32[2]) << 56;
                                        v223.m256i_i64[2] = v223.m256i_i64[1];
                                        v223.m256i_i32[6] = 1;
                                        v178 = v223.m256i_i64[1].length;
                                        if (v223.m256i_i32[6] >= v178) {
                                            // goto LABEL_211;
                                        }
                                        if (v223.m256i_i32[6] < 0) {
                                            // goto LABEL_211;
                                        }
                                        v179 = GetPrimitiveArrayCritical(v223.m256i_i64[1], 0);
                                        v223.m256i_i32[4] = *(v179 + v223.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v223.m256i_i64[1], v179, 2);
                                        v223.m256i_i64[3] = 2;
                                        v223.m256i_i64[1] = ((long)v223.m256i_u8[16]) << 48;
                                        v223.m256i_i64[2] = v223.m256i_i64[1];
                                        v180 = v223.m256i_i64[1].length;
                                        if (v223.m256i_i32[6] >= v180) {
                                            // goto LABEL_211;
                                        }
                                        if (v223.m256i_i32[6] < 0) {
                                            // goto LABEL_211;
                                        }
                                        v181 = GetPrimitiveArrayCritical(v223.m256i_i64[1], 0);
                                        v223.m256i_i32[4] = *(v181 + v223.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v223.m256i_i64[1], v181, 2);
                                        v223.m256i_i64[3] = 3;
                                        v223.m256i_i64[1] = ((long)v223.m256i_u8[16]) << 40;
                                        v223.m256i_i64[2] = v223.m256i_i64[1];
                                        v182 = v223.m256i_i64[1].length;
                                        if (v223.m256i_i32[6] >= v182) {
                                            // goto LABEL_211;
                                        }
                                        if (v223.m256i_i32[6] < 0) {
                                            // goto LABEL_211;
                                        }
                                        v183 = GetPrimitiveArrayCritical(v223.m256i_i64[1], 0);
                                        v223.m256i_i32[4] = *(v183 + v223.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v223.m256i_i64[1], v183, 2);
                                        v223.m256i_i64[3] = 4;
                                        v223.m256i_i64[1] = ((long)v223.m256i_u8[16]) << 32;
                                        v223.m256i_i64[2] = v223.m256i_i64[1];
                                        v184 = v223.m256i_i64[1].length;
                                        if (v223.m256i_i32[6] >= v184) {
                                            // goto LABEL_211;
                                        }
                                        if (v223.m256i_i32[6] < 0) {
                                            // goto LABEL_211;
                                        }
                                        v185 = GetPrimitiveArrayCritical(v223.m256i_i64[1], 0);
                                        v223.m256i_i32[4] = *(v185 + v223.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v223.m256i_i64[1], v185, 2);
                                        v223.m256i_i64[3] = 5;
                                        v223.m256i_i64[1] = (int)(v223.m256i_i32[4] << 24);
                                        v223.m256i_i64[2] = v223.m256i_i64[1];
                                        v186 = v223.m256i_i64[1].length;
                                        if (v223.m256i_i32[6] >= v186) {
                                            // goto LABEL_211;
                                        }
                                        if (v223.m256i_i32[6] < 0) {
                                            // goto LABEL_211;
                                        }
                                        v187 = GetPrimitiveArrayCritical(v223.m256i_i64[1], 0);
                                        v223.m256i_i32[4] = *(v187 + v223.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v223.m256i_i64[1], v187, 2);
                                        v223.m256i_i64[3] = 6;
                                        v223.m256i_i64[1] = v223.m256i_u8[16] << 16;
                                        v223.m256i_i64[2] = v223.m256i_i64[1];
                                        v188 = v223.m256i_i64[1].length;
                                        if (v223.m256i_i32[6] >= v188) {
                                            // goto LABEL_211;
                                        }
                                        if (v223.m256i_i32[6] < 0) {
                                            // goto LABEL_211;
                                        }
                                        v189 = GetPrimitiveArrayCritical(v223.m256i_i64[1], 0);
                                        v223.m256i_i32[4] = *(v189 + v223.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v223.m256i_i64[1], v189, 2);
                                        v223.m256i_i64[3] = 7;
                                        v223.m256i_i64[1] = (int)(v223.m256i_i16[8] << 8);
                                        v223.m256i_i64[2] = v223.m256i_i64[1];
                                        v190 = v223.m256i_i64[1].length;
                                        if ((v223.m256i_i32[6] >= v190) || (v223.m256i_i32[6] < 0)) {
                                            // goto LABEL_211;
                                        }
                                        v191 = GetPrimitiveArrayCritical(v223.m256i_i64[1], 0);
                                        v223.m256i_i32[4] = *(v191 + v223.m256i_i32[6]);
                                        ReleasePrimitiveArrayCritical(v223.m256i_i64[1], v191, 2);
                                        v223.m256i_i64[3] = 255;
                                        v223.m256i_i64[1] = v223.m256i_u8[16];
                                        *(v223.m256i_u64[1]) = *v223.m256i_i8;
                                        v223.m256i_i64[0] = v223.m256i_i64[2];
                                        v192 = v102 + 1;
                                        if ((v102 + 1) < 0x100) {
        }
                                        if (v117 == 0) {
                                            // goto LABEL_223;
                                        }
                                        if ((((int)v222) >= v117.length) || (((int)v222) < 0)) {
                                            // goto LABEL_211;
                                        }
                                        SetLongArrayRegion(v117, (int)v222, 1, v223.m256i_i64[0]);
                                        v221 = 8;
                                        v222 = v221;
                                        if (8 >= v221) {
                                            CFQ.c = v117;
                                            v213 = new ConcurrentHashMap();
                                            if (v213 != 0) {
                                                if (v213 == 0) {
                                                    // goto LABEL_223;
                                                }
                                                super.<init>();
                                                CFQ.d = v213;
                                            }
                                            // goto LABEL_4;
                                        }
                                        if (0 == 255) {
                                        } else {
                                            v202 = 0 + 1;
                                        }
                                        v222 = 8;
                                        v204 = 8 + 8;
                                        v223.m256i_i32[0] = 8 + 8;
                                        v124 = v239 + 1;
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
            // label LABEL_223:
            // label LABEL_224:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
