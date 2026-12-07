package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/f1
public class f1 {

    private static long a; // J
    private static String b; // Ljava/lang/String;
    private static Object[] c; // [Ljava/lang/Object;
    private static String[] d; // [Ljava/lang/String;

    public f1() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef38822b60  ((La/C0E;La/C0E;)La/C0E;)
    // lift confidence: low
    public static C0E E(C0E arg0, C0E arg1) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            long v27;
            int v30;
            long v33;
            long v42;
            byte v45;
            long v48;
            long v56;
            long v59;
            long v60;
            int v70;
            long v76;
            long v79;
            long v84;
            long v91;
            long v97;
            long v100;
            long v102;
            long v108;
            long v120;
            long v121;
            long v124;
            long v126;
            long v128;
            long v135;
            long v140;
            long v149;
            long v151;
            long v157;
            long v161;
            long v162;
            long v165;
            long v170;
            long v171;
            long v175;
            long v178;
            long v180;
            long v187;
            long v192;
            long v201;
            long v203;
            long v214;
            long v217;
            long v219;

        if (f1.class == 0) {
            // goto LABEL_4;
        }
        if (f1.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v11 = f1.a ^ 0x1F17A3F3FA84;
        if (((int)(NativeSupport.raw(53431, v214))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v217 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v76 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v79 = env;
            NativeSupport.raw(a1, v76, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v76[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v76[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v84 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v217.findStatic();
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
            v91 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v97 = GetStaticObjectField(Long.class);
            v91[0] = v97;
            v91[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v100 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v102 = new Object[3];
            v102[0] = v217;
            v102[1] = "t";
            v102[2] = v100;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v214 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v214 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v108 = NewGlobalRef(v214);
            v214 = sub_46EF4360ED20(a1, 53431, v108);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v13 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v18 = Long.valueOf();
        v13[0] = v18;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v19 = Long.valueOf();
        v13[1] = v19;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v23 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Boolean.class == 0) {
            // goto LABEL_4;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (C0E.class == 0) {
            // goto LABEL_4;
        }
        v27 = new C0E();
        if (v27 == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v27 == 0) {
            // goto LABEL_187;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = (int)(v23.booleanValue());
        if (self.O == 0) {
            // goto LABEL_4;
        }
        if (arg0 == 0) {
            // goto LABEL_187;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Set.class == 0) {
            // goto LABEL_4;
        }
        if (self.iterator == 0) {
            // goto LABEL_4;
        }
        if ((arg0.O()) == 0) {
            // goto LABEL_187;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v33 = arg0.O().iterator();
        if (Iterator.class == 0) {
            // goto LABEL_4;
        }
        v219 = f1.a ^ 0x21156616478E;
        while (1) {
            v217 = 0;
            if (self.hasNext == 0) {
                // goto LABEL_4;
            }
            if ((arg0.O().iterator()) == 0) {
                // goto LABEL_187;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)((int)(arg0.O().iterator().hasNext()))) == 0) {
                // goto LABEL_126;
            }
            if (self.next == 0) {
                // goto LABEL_4;
            }
            if (v33 == 0) {
                // goto LABEL_187;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Map.Entry.class == 0) {
                // goto LABEL_4;
            }
            if ((v33.next() instanceof Map.Entry) == 0) {
                // goto LABEL_123;
            }
            v42 = v33.next();
            if (v30 == 0) {
                // label LABEL_126:
                if (0 != 0) {
                    PopLocalFrame(arg1);
                }
                return null;
            }
            if (Map.Entry.class == 0) {
                // goto LABEL_4;
            }
            if (self.getKey == 0) {
                // goto LABEL_4;
            }
            if (v42 == 0) {
                // goto LABEL_187;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v45 = v42.getKey() instanceof String;
            if (v45 == 0) {
                // goto LABEL_130;
            }
            if (C0E.class == 0) {
                // goto LABEL_4;
            }
            if (self.k == 0) {
                // goto LABEL_4;
            }
            if (arg1 == 0) {
                // goto LABEL_187;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v48 = arg1.k(v42.getKey());
            if (v48 != 0) {
                if (Map.Entry.class == 0) {
                    // goto LABEL_4;
                }
                if (self.getValue == 0) {
                    // goto LABEL_4;
                }
                if (v42 == 0) {
                    // goto LABEL_187;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (CJQ.class == 0) {
                    // goto LABEL_4;
                }
                if ((v42.getValue() instanceof CJQ) != 0) {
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
                    v56 = Long.valueOf(v219);
                    v219[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (v48 == 0) {
                        // goto LABEL_187;
                    }
                    v48[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v59 = v42.getValue();
                    v60 = v42.getValue();
                    if ((v42.getValue()) == 0) {
                        // goto LABEL_187;
                    }
                    v60[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (f1.class == 0) {
                        // goto LABEL_4;
                    }
                    if (f1.O == 0) {
                        // goto LABEL_4;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_80;
                }
                // label LABEL_123:
                // label LABEL_130:
                // goto LABEL_188;
            }
            if (Map.Entry.class == 0) {
                // goto LABEL_172;
            }
            if (self.getValue == 0) {
                // goto LABEL_172;
            }
            if ((f1.O(v42.getValue())) == 0) {
                // goto LABEL_170;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_172;
            }
            if (CJQ.class == 0) {
                // goto LABEL_172;
            }
            if ((f1.O(v42.getValue()).getValue() instanceof CJQ) == 0) {
                // label LABEL_170:
                v161 = env;
                if (ClassCastException.class != 0) {
                    NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
                    // label LABEL_172:
                    v162 = NativeSupport.exceptionOccurred();
                } else {
                    v162 = NativeSupport.raw(a1);
                }
                v124 = env;
                if ((NativeSupport.raw(a1, v162, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(53433, v214))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        if (lookup == 0) {
                            // goto LABEL_4;
                        }
                        v178 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v180 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_4;
                        }
                        v180[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        v180[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v180[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_4;
                        }
                        v187 = MethodType.methodType();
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
                        v178.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v192 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v192[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_4;
                        }
                        v192[1] = Long.TYPE;
                        v192[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v201 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v203 = new Object[3];
                        v203[0] = v178;
                        v203[1] = "t";
                        v203[2] = v201;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_4;
                        }
                        v214 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_4;
                        }
                        v214 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v157 = NewGlobalRef(v214);
                        // label LABEL_220:
                        v214 = sub_46EF4360ED20(a1, 53433, v157);
                    }
                    // goto LABEL_176;
                }
                // label LABEL_191:
                Throw(v162);
                // goto LABEL_4;
                // label LABEL_190:
                NativeSupport.raw(a1);
                // goto LABEL_191;
            }
            // label LABEL_80:
            if (v162 == 0) {
                // goto LABEL_91;
            }
            if (Map.Entry.class == 0) {
                // goto LABEL_136;
            }
            if (self.getKey == 0) {
                // goto LABEL_136;
            }
            if (v42 == 0) {
                // goto LABEL_131;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_136;
            }
            if (String.class == 0) {
                // goto LABEL_136;
            }
            if ((v42.getKey() instanceof String) == 0) {
                break;
            }
            if (C0E.class == 0) {
                // goto LABEL_136;
            }
            if (self.w == 0) {
                // goto LABEL_136;
            }
            if (v27 == 0) {
                // label LABEL_131:
                // goto LABEL_134;
            }
            v27.w(v42.getKey(), v162);
            if (NativeSupport.hasException()) {
                // goto LABEL_136;
            }
            // label LABEL_91:
            if (((int)v217) >= 0xFF) {
            } else {
                v70 = v217 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_4;
            }
        }
        // label LABEL_134:
        v120 = env;
        if (ClassCastException.class != 0) {
            NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
            // label LABEL_136:
            v121 = NativeSupport.exceptionOccurred();
        } else {
            v121 = NativeSupport.raw(a1);
        }
        v124 = env;
        if (Pl.class == 0) {
            // goto LABEL_190;
        }
        if ((NativeSupport.raw(a1, v121, Pl.class)) == 0) {
            // goto LABEL_191;
        }
        if (((int)(NativeSupport.raw(53434, v214))) != 0) {
            // label LABEL_176:
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v165 = new Object[3];
            v165[0] = v121;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_4;
            }
            v170 = Long.valueOf();
            v165[1] = v170;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v171 = Long.valueOf();
            v165[2] = v171;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_4;
            }
            v175 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v175 != 0) {
                Throw();
                // goto LABEL_4;
            }
            // label LABEL_187:
            // label LABEL_188:
            // goto LABEL_4;
        }
        v126 = Object.lookup();
        v128 = new Class[3];
        v128[0] = MethodHandles.Lookup.class;
        v128[1] = String.class;
        v128[2] = MethodType.class;
        v135 = MethodType.methodType();
        v126.findStatic();
        v140 = new Class[3];
        v140[0] = Object.class;
        v140[1] = Long.TYPE;
        v140[2] = Long.TYPE;
        v149 = MethodType.methodType();
        v151 = new Object[3];
        v151[0] = v126;
        v151[1] = "t";
        v151[2] = v149;
        v214 = InternalUtil.invokeMethodHandle();
        v214 = InternalUtil.spreadOf();
        v157 = NewGlobalRef(v214);
        // goto LABEL_220;
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef38825480  (([Ljava/lang/Object;)La/CJQ;)
    // lift confidence: low
    private static CJQ O(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallStaticBooleanMethodA x2, CallStaticObjectMethodA x5, CallStaticVoidMethodA x1, ExceptionCheck x157, ExceptionClear x27, ExceptionOccurred x66, GetArrayLength x3, GetObjectArrayElement x3, GetStaticLongField x1, GetStaticObjectField x27, IsInstanceOf x32, NewGlobalRef x13, NewObjectArray x55, NewStringUTF x26, SetObjectArrayElement x160, Throw x8, ThrowNew x14
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef3882e7d0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private static void p(Object[] arg0) {
            byte v10;
            long v17;
            byte v26;
            long v31;
            long v40;
            long v43;
            long v45;
            long v50;
            long v51;
            long v55;
            long v56;
            long v60;
            long v62;
            long v69;
            long v74;
            long v83;
            long v85;
            long v91;
            long v94;
            long v95;
            long v96;
            Object[] v97 = new Object[9];

        v96 = 2;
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
        if (arg0[2] != 0) {
            v95 = arg0[2].longValue();
            v95 = (int)(((int)(v95 >>> 32)) >>> 32);
            v17 = f1.a ^ v95;
            v95 = 0;
            if ((((int)v95) >= arg0.length) || (((int)v95) < 0)) {
                // goto LABEL_63;
            }
            v94 = arg0[v95];
            if ((v94 instanceof C0E) == 0) {
                // goto LABEL_63;
            }
            if (v94 != 0) {
                v94 = v94.k(&f1.b);
                if (v94 == 0) {
                    return;
                }
                v95 = 1;
                if ((((int)v95) >= arg0.length) || (((int)v95) < 0)) {
                } else {
                    v94 = arg0[v95];
                    if (C0E.class == 0) {
                        // label LABEL_46:
                        v40 = NativeSupport.exceptionOccurred();
                        // goto LABEL_48;
                    }
                    v26 = v94 instanceof C0E;
                    if (v26 != 0) {
                        if (f1.class == 0) {
                            // goto LABEL_46;
                        }
                        if (f1.class == 0) {
                            // goto LABEL_46;
                        }
                        v31 = env;
                        if (f1.b == 0) {
                            // goto LABEL_47;
                        }
                        v95 = NativeSupport.raw(a1, f1.class, f1.b);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_46;
                        }
                        if (C0E.class == 0) {
                            // goto LABEL_46;
                        }
                        if (self.w == 0) {
                            // goto LABEL_46;
                        }
                        if (v94 != 0) {
                            v94.w(v95);
                            return;
                            // goto LABEL_46;
                        }
        }
                }
                v31 = env;
                NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
                // goto LABEL_46;
                // label LABEL_47:
                v40 = NativeSupport.raw(a1);
                // label LABEL_48:
                v43 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v40, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(53448, stack))) == 0) {
                            v60 = Object.lookup();
                            return;
                            v62 = new Class[3];
                            v62[0] = MethodHandles.Lookup.class;
                            v62[1] = String.class;
                            v62[2] = MethodType.class;
                            v69 = MethodType.methodType();
                            return;
                            v60.findStatic();
                            return;
                            v74 = new Class[3];
                            v74[0] = Object.class;
                            v74[1] = Long.TYPE;
                            v74[2] = Long.TYPE;
                            v83 = MethodType.methodType();
                            v85 = new Object[3];
                            v85[0] = v60;
                            v85[1] = "t";
                            v85[2] = v83;
                            v91 = NewGlobalRef(InternalUtil.spreadOf());
                        }
                        v45 = new Object[3];
                        v45[0] = v40;
                        v50 = Long.valueOf();
                        v45[1] = v50;
                        v51 = Long.valueOf();
                        v45[2] = v51;
                        v55 = InternalUtil.invokeSpread();
                        if (v55 != 0) {
                            v56 = env;
                            // label LABEL_68:
                            NativeSupport.raw(a1);
                            return;
                        }
                        // goto LABEL_62;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v56 = env;
                // goto LABEL_68;
            }
        }
        // label LABEL_62:
        // label LABEL_63:
    }

    // native EA: 0x46ef3882f770  (([Ljava/lang/Object;)La/CJG;)
    // lift confidence: low
    private static CJG y(Object[] arg0) {
            byte v12;
            long v15;
            long v19;
            long v21;
            long v26;
            long v27;
            long v31;
            long v35;
            long v40;
            int v41;
            int v42;
            long v62;
            long v66;
            long v67;
            long v71;
            long v77;
            long v90;
            long v93;
            long v94;
            long v99;
            int v107;
            int v108;
            long v116;
            long v124;
            long v126;
            long v129;
            long v134;
            long v141;
            long v147;
            long v150;
            long v152;
            long v158;
            long v163;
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
            long v219;
            long v220;
            long v223;
            long v224;
            long v228;
            long v236;
            long v237;

        if (arg0 == 0) {
            // label LABEL_226:
            // label LABEL_227:
            // goto LABEL_229;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_227;
        }
        if (CJG.class == 0) {
            // goto LABEL_229;
        }
        if ((arg0[2] instanceof CJG) == 0) {
            // label LABEL_171:
            // label LABEL_172:
            // goto LABEL_227;
        }
        if (arg0.length <= 1) {
            // goto LABEL_3;
        }
        if (Long.class == 0) {
            // goto LABEL_229;
        }
        v12 = arg0[1] instanceof Long;
        if (v12 == 0) {
            // label LABEL_201:
            // goto LABEL_172;
        }
        if (Long.class == 0) {
            // goto LABEL_229;
        }
        if (self.longValue == 0) {
            // goto LABEL_229;
        }
        if (arg0[1] == 0) {
            // goto LABEL_226;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_229;
        }
        v15 = arg0[1].longValue();
        if (f1.class == 0) {
            // goto LABEL_229;
        }
        if (f1.a == 0) {
            // goto LABEL_229;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_229;
        }
        v19 = f1.a ^ v15;
        if (((int)(NativeSupport.raw(53449, v220))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_229;
            }
            if (lookup == 0) {
                // goto LABEL_229;
            }
            v124 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            // goto LABEL_229;
            if (Class.class == 0) {
                // goto LABEL_229;
            }
            v126 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_229;
            }
            v129 = env;
            NativeSupport.raw(a1, v126, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_229;
            }
            v126[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_229;
            }
            v126[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_229;
            }
            v134 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_229;
            }
            if (self.findStatic == 0) {
                // goto LABEL_229;
            }
            v124.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            if (Boolean.class == 0) {
                // goto LABEL_229;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_229;
            }
            if (Class.class == 0) {
                // goto LABEL_229;
            }
            v141 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_229;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_229;
            }
            v147 = GetStaticObjectField(Long.class);
            v141[0] = v147;
            v141[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_229;
            }
            v150 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            if (Object.class == 0) {
                // goto LABEL_229;
            }
            v152 = new Object[3];
            v152[0] = v124;
            v152[1] = "t";
            v152[2] = v150;
            if (InternalUtil.class == 0) {
                // goto LABEL_229;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_229;
            }
            v220 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_229;
            }
            v220 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            v158 = NewGlobalRef(v220);
            v220 = sub_46EF4360ED20(a1, 53449, v158);
        }
        if (Object.class == 0) {
            // goto LABEL_229;
        }
        v21 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_229;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_229;
        }
        v26 = Long.valueOf();
        v21[0] = v26;
        if (NativeSupport.hasException()) {
            // goto LABEL_229;
        }
        v27 = Long.valueOf();
        v21[1] = v27;
        if (NativeSupport.hasException()) {
            // goto LABEL_229;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_229;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_229;
        }
        v31 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_229;
        }
        if (Boolean.class == 0) {
            // goto LABEL_229;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_229;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_229;
        }
        if (CJG.class == 0) {
            // goto LABEL_229;
        }
        v35 = new CJG();
        if (v35 == 0) {
            // goto LABEL_229;
        }
        if (self. >= init>) {
            // goto LABEL_229;
        }
        if (v35 == 0) {
            // goto LABEL_226;
        }
        super.<init>();
        if (NativeSupport.hasException()) {
            // goto LABEL_229;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof CJG) == 0) {
            // goto LABEL_201;
        }
        if (self.iterator == 0) {
            // goto LABEL_229;
        }
        if (arg0[0] == 0) {
            // goto LABEL_226;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_229;
        }
        v40 = arg0[0].iterator();
        v219 = (int)(v31.booleanValue());
        if (Iterator.class == 0) {
            // goto LABEL_229;
        }
        v236 = v19 ^ 0x3E664CDA0C93;
        v237 = v19 ^ 0x710EBF7744AC;
        v41 = -(v19 != 1);
        if (v19 <= 0) {
        }
        v42 = -(v19 != 0);
        if (v19 < 0) {
        }
        while (1) {
            if (self.hasNext == 0) {
                // goto LABEL_229;
            }
            if ((arg0[0].iterator()) == 0) {
                // goto LABEL_226;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            if (((int)((int)(arg0[0].iterator().hasNext()))) != 0) {
                break;
            }
            // label LABEL_134:
            if (1 < 0) {
                // label LABEL_204:
                if (0 != 0) {
                    PopLocalFrame(v35, v40, 0);
                }
                return null;
            }
            v107 = 0 + 1;
            if (v107 >= 0x100) {
                // label LABEL_138:
        }
            // label LABEL_139:
            if (Iterator.class == 0) {
                // goto LABEL_229;
            }
        }
        while (1) {
            if (Iterator.class == 0) {
                // goto LABEL_229;
            }
            if (self.next == 0) {
                // goto LABEL_229;
            }
            if (v40 == 0) {
                // goto LABEL_226;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            if (CJQ.class == 0) {
                // goto LABEL_229;
            }
            if ((v40.next() instanceof CJQ) == 0) {
                // goto LABEL_171;
            }
            v228 = v40.next();
            if (CJQ.class == 0) {
                // goto LABEL_229;
            }
            if (self.e == 0) {
                // goto LABEL_229;
            }
            if ((v40.next()) == 0) {
                // goto LABEL_226;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            if (C0E.class == 0) {
                // goto LABEL_229;
            }
            if (self.O == 0) {
                // goto LABEL_229;
            }
            if ((v40.next().e()) == 0) {
                // goto LABEL_226;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            if (Set.class == 0) {
                // goto LABEL_229;
            }
            if (self.iterator == 0) {
                // goto LABEL_229;
            }
            if ((v40.next().e().O()) == 0) {
                // goto LABEL_226;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            if (Iterator.class == 0) {
                // goto LABEL_229;
            }
            if (self.next == 0) {
                // goto LABEL_229;
            }
            if ((v40.next().e().O().iterator()) == 0) {
                // goto LABEL_226;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            if (Map.Entry.class == 0) {
                // goto LABEL_229;
            }
            if ((v40.next().e().O().iterator().next() instanceof Map.Entry) == 0) {
                // goto LABEL_171;
            }
            v223 = v40.next().e().O().iterator().next();
            if (v19 < 0) {
                if (((int)v219) == 0) {
                    // goto LABEL_113;
                }
            } else {
                if (((int)v219) == 0) {
                    // goto LABEL_204;
                }
                if (Map.Entry.class == 0) {
                    // goto LABEL_229;
                }
                if (self.getKey == 0) {
                    // goto LABEL_229;
                }
                if (v223 == 0) {
                    // goto LABEL_226;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_229;
                }
                if (String.class == 0) {
                    // goto LABEL_229;
                }
                if ((v223.getKey() instanceof String) == 0) {
                    // goto LABEL_171;
                }
                if (Object.class == 0) {
                    // goto LABEL_229;
                }
                // goto LABEL_229;
                v66 = v223.getKey();
                v67 = v223.getKey();
                if ((v223.getKey()) == 0) {
                    // goto LABEL_226;
                }
                v67[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_229;
                }
                if (Long.class == 0) {
                    // goto LABEL_229;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_229;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_229;
                }
                v71 = Long.valueOf(v223.getKey());
                v223.getKey()[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_229;
                }
                if (arg0[2] == 0) {
                    // goto LABEL_226;
                }
                arg0[2][0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_229;
                }
                if (f1.class == 0) {
                    // goto LABEL_229;
                }
                if (f1.m == 0) {
                    // goto LABEL_229;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_229;
                }
                v77 = f1.m(arg0[2]);
            }
            if (v77 == 0) {
                break;
            }
            if (Map.Entry.class == 0) {
                // goto LABEL_229;
            }
            if (self.getValue == 0) {
                // goto LABEL_229;
            }
            if (v223 == 0) {
                // goto LABEL_226;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            if (CJQ.class == 0) {
                // goto LABEL_229;
            }
            if ((v223.getValue() instanceof CJQ) == 0) {
                // goto LABEL_171;
            }
            // label LABEL_113:
            LOBYTE(v224) = 0;
            if (Object.class == 0) {
                // goto LABEL_229;
            }
            // goto LABEL_229;
            if (Long.class == 0) {
                // goto LABEL_229;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_229;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            v90 = Long.valueOf(v236);
            v236[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            if (v77 == 0) {
                // goto LABEL_226;
            }
            v77[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            v93 = v223.getValue();
            v94 = v223.getValue();
            if ((v223.getValue()) == 0) {
                // goto LABEL_226;
            }
            v94[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            if (f1.class == 0) {
                // goto LABEL_229;
            }
            if (f1.O == 0) {
                // goto LABEL_229;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_229;
            }
            // label LABEL_126:
            v99 = f1.O(v223.getValue());
            if ((f1.O(v223.getValue())) != 0) {
                // label LABEL_144:
                if (C0E.class == 0) {
                    // goto LABEL_229;
                }
                v116 = new C0E();
                if (v116 == 0) {
                    // goto LABEL_229;
                }
                if (self. >= init>) {
                    // goto LABEL_229;
                }
                if (v116 == 0) {
                    // goto LABEL_226;
                }
                super.<init>();
                if (NativeSupport.hasException()) {
                    // goto LABEL_229;
                }
                if (Map.Entry.class == 0) {
                    // goto LABEL_229;
                }
                if (self.getKey == 0) {
                    // goto LABEL_229;
                }
                if (v223 == 0) {
                    // goto LABEL_226;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_229;
                }
                if (String.class == 0) {
                    // goto LABEL_229;
                }
                if ((v223.getKey() instanceof String) == 0) {
                    // goto LABEL_171;
                }
                if (C0E.class == 0) {
                    // goto LABEL_229;
                }
                if (self.w == 0) {
                    // goto LABEL_229;
                }
                if (v116 == 0) {
                    // goto LABEL_226;
                }
                v116.w(v223.getKey(), v99);
                if (NativeSupport.hasException()) {
                    // goto LABEL_229;
                }
                if (CJG.class == 0) {
                    // goto LABEL_229;
                }
                if (self.e == 0) {
                    // goto LABEL_229;
                }
                if (v35 == 0) {
                    // goto LABEL_226;
                }
                v35.e(v116);
                if (NativeSupport.hasException()) {
                    // goto LABEL_229;
                }
                if (((int)v219) == 0) {
                    // goto LABEL_134;
                }
                v108 = v107 + 1;
                if ((v107 + 1) < 0x100) {
                    // goto LABEL_139;
                }
                // goto LABEL_138;
            }
            if (v19 >= 0) {
                if (v224 == 0) {
                    if (v107 < 0xFF) {
                        v108 = v107 + 1;
                        // goto LABEL_139;
                    }
                    // goto LABEL_138;
                }
                // goto LABEL_144;
            }
            if (v107 >= 0xFF) {
            } else {
                v62 = v107 + 1;
            }
            if (v219 == 0) {
                // goto LABEL_134;
            }
        }
        if (Map.Entry.class == 0) {
            // goto LABEL_211;
        }
        if (self.getValue == 0) {
            // goto LABEL_211;
        }
        if (v219 == 0) {
            // goto LABEL_209;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_211;
        }
        if (CJQ.class == 0) {
            // goto LABEL_211;
        }
        if ((v219.getValue() instanceof CJQ) != 0) {
            // goto LABEL_126;
        }
        // label LABEL_209:
        v163 = env;
        if (ClassCastException.class != 0) {
            NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
            // label LABEL_211:
            v164 = NativeSupport.exceptionOccurred();
        } else {
            v164 = NativeSupport.raw(a1);
        }
        v167 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_233;
        }
        if ((NativeSupport.raw(a1, v164, Pl.class)) == 0) {
            // label LABEL_233:
            Throw(v164);
            // goto LABEL_229;
        }
        if (((int)(NativeSupport.raw(53451, v220))) != 0) {
            // goto LABEL_215;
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
        v207[1] = "t";
        v207[2] = v205;
        v220 = InternalUtil.invokeMethodHandle();
        v220 = InternalUtil.spreadOf();
        v213 = NewGlobalRef(v220);
        v220 = sub_46EF4360ED20(a1, 53451, v213);
        // label LABEL_215:
        v169 = new Object[3];
        v169[0] = v164;
        v174 = Long.valueOf();
        v169[1] = v174;
        v175 = Long.valueOf();
        v169[2] = v175;
        v179 = InternalUtil.invokeSpread();
        if (v179 == 0) {
            // goto LABEL_226;
        }
        Throw();
        // label LABEL_229:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef388323f0  (([Ljava/lang/Object;)La/CJQ;)
    // lift confidence: low
    private static CJQ m(Object[] arg0) {
            byte v10;
            long v21;
            long v23;
            long v28;
            long v29;
            long v33;
            byte v37;
            int v41;
            int v42;
            int v44;
            long v55;
            long v57;
            long v64;
            long v71;
            long v79;
            long v81;
            long v87;
            long v88;
            long v92;
            long v93;
            long v94;
            long v96;
            long v98;
            long v99;
            long v101;
            long v104;
            long v105;
            long v111;
            long v112;
            long v116;
            long v118;
            long v120;
            long v127;
            long v129;
            long v134;
            long v135;
            long v140;
            long v142;
            long v145;
            long v146;
            byte v147;
            long v148;
            long v150;
            long v151;
            long v155;
            long v156;
            long v162;
            long v163;
            long v167;
            byte v168;
            long v170;
            long v171;
            long v175;
            long v182;
            long v184;
            long v189;
            long v190;
            long v195;
            long v197;
            long v200;
            long v202;
            long v208;
            long v211;
            long v213;
            long v220;
            long v225;
            long v234;
            long v236;
            long v242;
            long v246;
            long v249;
            long v254;
            long v255;
            long v259;
            long v262;
            long v264;
            long v271;
            long v276;
            long v285;
            long v287;
            long v294;
            long v298;
            long v304;
            long v306;
            long v307;
            long v309;
            long v315;
            long v316;
            long v317;
            long v319;
            long v322;

        v317 = 1;
        if (arg0 == 0) {
            // goto LABEL_281;
        }
        if (arg0.length <= 1) {
            // goto LABEL_3;
        }
        if (Long.class == 0) {
            // goto LABEL_284;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // label LABEL_81:
            // label LABEL_82:
            // goto LABEL_282;
        }
        if (Long.class == 0) {
            // goto LABEL_284;
        }
        if (self.longValue == 0) {
            // goto LABEL_284;
        }
        if (arg0[1] == 0) {
            // goto LABEL_281;
        }
        v316 = arg0[1].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_284;
        }
        v317 = 2;
        if (arg0 == 0) {
            // goto LABEL_281;
        }
        if ((((int)v317) >= arg0.length) || (((int)v317) < 0)) {
            // goto LABEL_3;
        }
        v316 = arg0[v317];
        if (String.class == 0) {
            // goto LABEL_284;
        }
        if ((v316 instanceof String) == 0) {
            // label LABEL_83:
            // goto LABEL_82;
        }
        if (f1.class == 0) {
            // goto LABEL_284;
        }
        if (f1.a == 0) {
            // goto LABEL_284;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_284;
        }
        v21 = f1.a ^ v316;
        if (((int)(NativeSupport.raw(53463, v319))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_284;
            }
            if (lookup == 0) {
                // goto LABEL_284;
            }
            v55 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_284;
            }
            // goto LABEL_284;
            if (Class.class == 0) {
                // goto LABEL_284;
            }
            v57 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_284;
            }
            v57[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_284;
            }
            v57[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_284;
            }
            v57[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_284;
            }
            v64 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_284;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_284;
            }
            if (self.findStatic == 0) {
                // goto LABEL_284;
            }
            v55.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_284;
            }
            if (Boolean.class == 0) {
                // goto LABEL_284;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_284;
            }
            if (Class.class == 0) {
                // goto LABEL_284;
            }
            v71 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_284;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_284;
            }
            v71[0] = Long.TYPE;
            v71[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_284;
            }
            v79 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_284;
            }
            if (Object.class == 0) {
                // goto LABEL_284;
            }
            v81 = new Object[3];
            v81[0] = v55;
            v81[1] = "t";
            v81[2] = v79;
            if (InternalUtil.class == 0) {
                // goto LABEL_284;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_284;
            }
            v319 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_284;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_284;
            }
            v319 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_284;
            }
            v87 = NewGlobalRef(v319);
            v319 = sub_46EF4360ED20(a1, 53463, v87);
        }
        v23 = new Object[2];
        v28 = Long.valueOf();
        v23[0] = v28;
        v29 = Long.valueOf();
        v23[1] = v29;
        v33 = InternalUtil.invokeSpread();
        v315 = (int)(v33.booleanValue());
        v317 = 0;
        if ((((int)v317) >= arg0.length) || (((int)v317) < 0)) {
            // label LABEL_3:
            // goto LABEL_282;
        }
        v316 = arg0[v317];
        if (CJG.class == 0) {
            // goto LABEL_284;
        }
        v37 = v316 instanceof CJG;
        if (v37 != 0) {
            if (CJG.class == 0) {
                // goto LABEL_284;
            }
            if (self.iterator == 0) {
                // goto LABEL_284;
            }
            if (v316 == 0) {
                // goto LABEL_281;
            }
            v316 = v316.iterator();
            if (NativeSupport.hasException()) {
                // goto LABEL_284;
            }
            if (Iterator.class == 0) {
                // goto LABEL_284;
            }
            v41 = -(v21 != 0);
            if (v21 <= 0) {
                v42 = -(v21 != 0);
            }
            if (v21 < 0) {
            }
            v322 = 1;
            while (1) {
                if (self.hasNext == 0) {
                    // goto LABEL_284;
                }
                if (v316 == 0) {
                    // goto LABEL_281;
                }
                v315 = (int)(v316.hasNext());
                if (NativeSupport.hasException()) {
                    // goto LABEL_284;
                }
                if (((int)v315) == 0) {
                    // goto LABEL_111;
                }
                if (self.next == 0) {
                    // goto LABEL_284;
                }
                if (v316 == 0) {
                    // goto LABEL_281;
                }
                v315 = v316.next();
                if (NativeSupport.hasException()) {
                    // goto LABEL_284;
                }
                if (CJQ.class == 0) {
                    // goto LABEL_284;
                }
                if ((v315 instanceof CJQ) == 0) {
                    // goto LABEL_83;
                }
                v316 = __PAIR64__((int)(v21 >>> 32), v42);
                if (v21 >= 0) {
                    v316 = v315;
                    if (v315 != 0) {
                        if (CJQ.class == 0) {
                            // goto LABEL_164;
                        }
                        if (self.p == 0) {
                            // goto LABEL_164;
                        }
                        if (v315 == 0) {
                            v150 = env;
                            if (NullPointerException.class != 0) {
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // label LABEL_164:
                                v151 = NativeSupport.exceptionOccurred();
                            } else {
                                v151 = NativeSupport.raw(a1);
                            }
                            v101 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_181;
                            }
                            if ((NativeSupport.raw(a1, v151, Pl.class)) == 0) {
                                v168 = v151 instanceof Pl;
                                // goto LABEL_231;
                            }
                            if (((int)(NativeSupport.raw(53466, v319))) != 0) {
                                // goto LABEL_168;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_187;
                            }
                            if (lookup == 0) {
                                // goto LABEL_187;
                            }
                            v170 = Object.lookup();
                            // goto LABEL_187;
                            v155 = env;
                            if (Class.class == 0) {
                                // goto LABEL_228;
                            }
                            v175 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v155 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_228;
                            }
                            NativeSupport.raw(a1, v175, 0, MethodHandles.Lookup.class);
                            v155 = env;
                            if (String.class == 0) {
                                // goto LABEL_228;
                            }
                            NativeSupport.raw(a1, v175, 1, String.class);
                            v155 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_228;
                            }
                            NativeSupport.raw(a1, v175, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_187;
                            }
                            v182 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_187;
                            }
                            // goto LABEL_187;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_187;
                            }
                            v184 = env;
                            if (self.findStatic == 0) {
                                v171 = NativeSupport.raw(a1);
                                // goto LABEL_229;
                            }
                            v309 = NativeSupport.raw(a1, "a");
                            v170.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_187;
                            }
                            if (Pl.class == 0) {
                                // goto LABEL_320;
                            }
                            v189 = env;
                            if (Class.class == 0) {
                                // goto LABEL_324;
                            }
                            v190 = NativeSupport.raw(a1, 3, Class.class, 0, v309, v182);
                            v189 = env;
                            if (Object.class == 0) {
                                // goto LABEL_324;
                            }
                            NativeSupport.raw(a1, v190, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_227;
                            }
                            v195 = env;
                            if (Long.TYPE != 0) {
                                v197 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                v190[1] = v197;
                                v190[2] = Long.TYPE;
                                if ((MethodType.class == 0) || (, v200 = MethodType.methodType(), NativeSupport.hasException())) {
                                    // label LABEL_227:
                                } else {
                                    v189 = env;
                                    v202 = NativeSupport.raw(a1, 3, Object.class, 0, v190);
                                    v202[0] = v170;
                                    v202[1] = "t";
                                    v202[2] = v200;
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_227;
                                    }
                                    if (InternalUtil.invokeMethodHandle == 0) {
                                        // goto LABEL_227;
                                    }
                                    v319 = InternalUtil.invokeMethodHandle();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_227;
                                    }
                                    if (InternalUtil.spreadOf == 0) {
                                        // goto LABEL_227;
                                    }
                                    v319 = InternalUtil.spreadOf();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_227;
                                    }
                                    v306 = NewGlobalRef(v319);
                                    v319 = sub_46EF4360ED20(a1, 53466, v306);
                                    // label LABEL_168:
                                    v155 = env;
                                    v156 = NativeSupport.raw(a1, 3, Object.class, 0);
                                    v156[0] = v151;
                                    v162 = Long.valueOf();
                                    v156[1] = v162;
                                    v163 = Long.valueOf();
                                    v156[2] = v163;
                                    v167 = InternalUtil.invokeSpread();
                                    if (v167 != 0) {
                                        Throw();
                                        // goto LABEL_187;
                                    }
                                    v294 = env;
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    // goto LABEL_187;
                                    v171 = NativeSupport.raw(a1);
                                    // label LABEL_229:
                                    v96 = env;
                                    if (Pl.class == 0) {
                                        // goto LABEL_287;
                                    }
                                    v168 = NativeSupport.raw(a1, v171, Pl.class);
                                    // label LABEL_231:
                                    if (v168 == 0) {
                                        // goto LABEL_288;
                                    }
                                    // label LABEL_233:
                                    if (((int)(NativeSupport.raw(53471, v319))) == 0) {
                                        if (Object.class == 0) {
                                            // goto LABEL_284;
                                        }
                                        if (lookup == 0) {
                                            // goto LABEL_284;
                                        }
                                        v211 = Object.lookup();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_284;
                                        }
                                        // goto LABEL_284;
                                        if (Class.class == 0) {
                                            // goto LABEL_284;
                                        }
                                        v213 = new Class[3];
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_284;
                                        }
                                        v213[0] = MethodHandles.Lookup.class;
                                        if (String.class == 0) {
                                            // goto LABEL_284;
                                        }
                                        v213[1] = String.class;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_284;
                                        }
                                        v213[2] = MethodType.class;
                                        if (MethodType.methodType == 0) {
                                            // goto LABEL_284;
                                        }
                                        v220 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_284;
                                        }
                                        // goto LABEL_284;
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_284;
                                        }
                                        if (self.findStatic == 0) {
                                            // goto LABEL_284;
                                        }
                                        v211.findStatic();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_284;
                                        }
                                        // goto LABEL_284;
                                        if (Class.class == 0) {
                                            // goto LABEL_284;
                                        }
                                        v225 = new Class[3];
                                        if (Object.class == 0) {
                                            // goto LABEL_284;
                                        }
                                        v225[0] = Object.class;
                                        if (Long.class == 0) {
                                            // goto LABEL_284;
                                        }
                                        if (Long.TYPE == 0) {
                                            // goto LABEL_284;
                                        }
                                        v225[1] = Long.TYPE;
                                        v225[2] = Long.TYPE;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_284;
                                        }
                                        v234 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_284;
                                        }
                                        if (Object.class == 0) {
                                            // goto LABEL_284;
                                        }
                                        v236 = new Object[3];
                                        v236[0] = v211;
                                        v236[1] = "t";
                                        v236[2] = v234;
                                        if (InternalUtil.class == 0) {
                                            // goto LABEL_284;
                                        }
                                        if (InternalUtil.invokeMethodHandle == 0) {
                                            // goto LABEL_284;
                                        }
                                        v319 = InternalUtil.invokeMethodHandle();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_284;
                                        }
                                        if (InternalUtil.spreadOf == 0) {
                                            // goto LABEL_284;
                                        }
                                        v319 = InternalUtil.spreadOf();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_284;
                                        }
                                        v242 = NewGlobalRef(v319);
                                        // goto LABEL_317;
                                    }
                                    // label LABEL_270:
                                    if (Object.class == 0) {
                                        // goto LABEL_284;
                                    }
                                    v249 = new Object[3];
                                    v249[0] = v171;
                                    if (Long.class == 0) {
                                        // goto LABEL_284;
                                    }
                                    if (Long.valueOf == 0) {
                                        // goto LABEL_284;
                                    }
                                    v254 = Long.valueOf();
                                    v249[1] = v254;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_284;
                                    }
                                    v255 = Long.valueOf();
                                    v249[2] = v255;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_284;
                                    }
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_284;
                                    }
                                    if (InternalUtil.invokeSpread == 0) {
                                        // goto LABEL_284;
                                    }
                                    v259 = InternalUtil.invokeSpread();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_284;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_284;
                                    }
                                    if (v259 != 0) {
                                        Throw();
                                        // goto LABEL_284;
                                    }
                                    // label LABEL_281:
                                    // label LABEL_282:
                                    // goto LABEL_284;
                                    // label LABEL_187:
                                    v171 = NativeSupport.exceptionOccurred();
                                    // goto LABEL_229;
                                    // label LABEL_228:
                                    v171 = NativeSupport.raw(a1);
                                    // goto LABEL_229;
                                    // label LABEL_324:
                                    v208 = NativeSupport.raw(a1);
                                }
                            } else {
                                v208 = NativeSupport.raw(a1);
                            }
                            if ((v208 instanceof Pl) == 0) {
                                // goto LABEL_339;
                            }
                            // goto LABEL_233;
                        }
                        v315 = (int)(v208.p());
                        if (NativeSupport.hasException()) {
                            // goto LABEL_164;
                        }
                        v316 = __PAIR64__((int)(v21 >>> 32), v42);
                        if (v42 == 0) {
                            // goto LABEL_72;
                        }
                        if (((int)v315) == 0) {
                            // goto LABEL_75;
                        }
                    }
                }
                if (CJQ.class == 0) {
                    // goto LABEL_115;
                }
                if (self.e == 0) {
                    // goto LABEL_115;
                }
                if (Pl.class == 0) {
                    v92 = env;
                    if (NullPointerException.class != 0) {
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_115:
                        v93 = NativeSupport.exceptionOccurred();
                    } else {
                        v93 = NativeSupport.raw(a1);
                    }
                    v96 = env;
                    if ((NativeSupport.raw(a1, v93, Pl.class)) != 0) {
                        // goto LABEL_124;
                    }
                    // goto LABEL_288;
                    // goto LABEL_287;
                }
                v315 = Pl.class.e();
                if (NativeSupport.hasException()) {
                    // goto LABEL_115;
                }
                v316 = v315;
                if (v315 == 0) {
                    // goto LABEL_198;
                }
                if (C0E.class == 0) {
                    // goto LABEL_121;
                }
                if (self.M == 0) {
                    // goto LABEL_121;
                }
                if (v315 == 0) {
                    v98 = env;
                    if (NullPointerException.class != 0) {
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_121:
                        v99 = NativeSupport.exceptionOccurred();
                    } else {
                        v99 = NativeSupport.raw(a1);
                    }
                    v101 = env;
                    if ((NativeSupport.raw(a1, v99, Pl.class)) == 0) {
                        v147 = v99 instanceof Pl;
                        // goto LABEL_267;
                    }
                    // label LABEL_124:
                    if (((int)(NativeSupport.raw(53474, v319))) != 0) {
                        // goto LABEL_125;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_264;
                    }
                    if (lookup == 0) {
                        // goto LABEL_264;
                    }
                    v118 = Object.lookup();
                    // goto LABEL_264;
                    v104 = env;
                    if (Class.class == 0) {
                        // goto LABEL_161;
                    }
                    v120 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v104 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_161;
                    }
                    NativeSupport.raw(a1, v120, 0, MethodHandles.Lookup.class);
                    v104 = env;
                    if (String.class == 0) {
                        // goto LABEL_161;
                    }
                    NativeSupport.raw(a1, v120, 1, String.class);
                    v104 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_161;
                    }
                    NativeSupport.raw(a1, v120, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_264;
                    }
                    v127 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_264;
                    }
                    // goto LABEL_264;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_264;
                    }
                    v129 = env;
                    if (self.findStatic == 0) {
                        v148 = NativeSupport.raw(a1);
                        // goto LABEL_265;
                    }
                    v307 = NativeSupport.raw(a1, "a");
                    v118.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_264;
                    }
                    v134 = env;
                    if (Class.class == 0) {
                        // goto LABEL_336;
                    }
                    v135 = NativeSupport.raw(a1, 3, Class.class, 0, v307, v127);
                    v134 = env;
                    if (Object.class == 0) {
                        // goto LABEL_336;
                    }
                    NativeSupport.raw(a1, v135, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_159;
                    }
                    v140 = env;
                    if (Long.TYPE != 0) {
                        v142 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v135[1] = v142;
                        v135[2] = Long.TYPE;
                        // label LABEL_159:
                        // goto LABEL_337;
                        v134 = env;
                        v298 = NativeSupport.raw(a1, 3, Object.class, 0, v135);
                        v298[0] = v118;
                        v298[1] = "t";
                        v298[2] = v145;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_159;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_159;
                        }
                        v319 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_159;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_159;
                        }
                        v319 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_159;
                        }
                        v304 = NewGlobalRef(v319);
                        v319 = sub_46EF4360ED20(a1, 53474, v304);
                        // label LABEL_125:
                        v104 = env;
                        v105 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v105[0] = v99;
                        v111 = Long.valueOf();
                        v105[1] = v111;
                        v112 = Long.valueOf();
                        v105[2] = v112;
                        v116 = InternalUtil.invokeSpread();
                        if (v116 != 0) {
                            Throw();
                            // goto LABEL_264;
                        }
                        // label LABEL_262:
                        v246 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_264;
                        v148 = NativeSupport.raw(a1);
                        // label LABEL_265:
                        v96 = env;
                        v147 = NativeSupport.raw(a1, v148, Pl.class);
                        // label LABEL_267:
                        if (v147 != 0) {
                            // goto LABEL_269;
                        }
                        // label LABEL_288:
                        Throw(v148);
                        // goto LABEL_284;
                        // label LABEL_287:
                        NativeSupport.raw(a1);
                        // goto LABEL_288;
                        // label LABEL_264:
                        v148 = NativeSupport.exceptionOccurred();
                        // goto LABEL_265;
                        // label LABEL_161:
                        v148 = NativeSupport.raw(a1);
                        // goto LABEL_265;
                        // label LABEL_336:
                        v146 = NativeSupport.raw(a1);
                    } else {
                        v146 = NativeSupport.raw(a1);
                    }
                    // label LABEL_337:
                    if ((v146 instanceof Pl) != 0) {
                        // label LABEL_269:
                        if (((int)(NativeSupport.raw(53476, v319))) != 0) {
                            // goto LABEL_270;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_284;
                        }
                        if (lookup == 0) {
                            // goto LABEL_284;
                        }
                        v262 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_284;
                        }
                        // goto LABEL_284;
                        if (Class.class == 0) {
                            // goto LABEL_284;
                        }
                        v264 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_284;
                        }
                        v264[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_284;
                        }
                        v264[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_284;
                        }
                        v264[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_284;
                        }
                        v271 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_284;
                        }
                        // goto LABEL_284;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_284;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_284;
                        }
                        v262.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_284;
                        }
                        // goto LABEL_284;
                        if (Class.class == 0) {
                            // goto LABEL_284;
                        }
                        v276 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_284;
                        }
                        v276[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_284;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_284;
                        }
                        v276[1] = Long.TYPE;
                        v276[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_284;
                        }
                        v285 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_284;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_284;
                        }
                        v287 = new Object[3];
                        v287[0] = v262;
                        v287[1] = "t";
                        v287[2] = v285;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_284;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_284;
                        }
                        v319 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_284;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_284;
                        }
                        v319 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_284;
                        }
                        v242 = NewGlobalRef(v319);
                        // label LABEL_317:
                        v319 = sub_46EF4360ED20(a1, 53476, v242);
                        // goto LABEL_270;
                    }
                    // label LABEL_339:
                    Throw(v146);
                    // goto LABEL_284;
                    // label LABEL_320:
                    v94 = NativeSupport.exceptionOccurred();
                    // label LABEL_182:
                    // goto LABEL_288;
                    // label LABEL_181:
                    NativeSupport.raw(a1);
                    // goto LABEL_182;
                }
                v315 = v146.M(&0xFB0D31EA39A76A6);
                if (NativeSupport.hasException()) {
                    // goto LABEL_121;
                }
                v316 = (int)v322;
                if (((int)v322) < 0) {
                    if (((int)v315) != 0) {
                        if (CJQ.class == 0) {
                            // goto LABEL_264;
                        }
                        if (self.e == 0) {
                            // goto LABEL_264;
                        }
                        if (Pl.class == 0) {
                            // goto LABEL_262;
                        }
                        v315 = Pl.class.e();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_264;
                        }
                        if (C0E.class == 0) {
                            // goto LABEL_264;
                        }
                        if (self.k == 0) {
                            // goto LABEL_264;
                        }
                        if (v315 == 0) {
                            // goto LABEL_262;
                        }
                        v315 = v315.k(v316);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_264;
                        }
                        // label LABEL_198:
                        if (0 == 0) {
                            return null;
                        }
                        v88 = env;
                        // label LABEL_200:
                        NativeSupport.raw(a1, v315);
                        return null;
                    }
                    // label LABEL_75:
                    v315 = v315;
                    // goto LABEL_76;
                }
                // label LABEL_72:
                if (((int)v315) == 0) {
                    // label LABEL_111:
                    if (0 == 0) {
                        return null;
                    }
                    v88 = env;
                    // goto LABEL_200;
                }
                // label LABEL_76:
                if (0 >= 0xFF) {
                } else {
                    ++v44;
                }
                if (Iterator.class == 0) {
                    // goto LABEL_284;
                }
            }
        }
        // goto LABEL_81;
        // label LABEL_284:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef38835ca0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean H(Object[] arg0) {
            byte v13;
            long v16;
            long v21;
            long v26;
            long v27;
            long v28;
            long v32;
            byte v34;
            long v36;
            int v39;
            byte v42;
            long v44;
            byte v47;
            byte v49;
            long v51;
            long v53;
            int v55;
            long v58;
            long v61;
            long v66;
            long v81;
            long v83;
            long v88;
            byte v90;
            long v91;
            long v93;
            long v96;
            long v97;
            long v101;
            long v102;
            long v108;
            long v109;
            long v113;
            long v115;
            long v116;
            long v118;
            long v119;
            byte v123;
            long v125;
            long v128;
            long v132;
            long v134;
            long v139;
            long v140;
            long v145;
            long v147;
            long v151;
            long v152;
            long v154;
            long v156;
            long v162;
            long v163;
            long v167;
            long v168;
            long v172;
            long v174;
            long v181;
            long v186;
            long v189;
            long v197;
            long v199;
            long v205;
            long v207;
            long v208;
            long v212;
            long v213;
            long v219;
            long v220;
            long v224;
            long v226;
            long v227;
            long v229;
            long v231;
            long v232;
            long v235;
            long v236;
            long v242;
            long v243;
            long v247;
            long v249;
            long v250;
            long v252;
            long v255;
            long v256;
            long v262;
            long v263;
            long v267;
            long v269;
            long v270;
            long v272;
            long v275;
            long v282;
            long v284;
            long v289;
            long v290;
            long v295;
            long v297;
            long v301;
            long v302;
            long v305;
            long v306;
            long v312;
            long v313;
            long v317;
            long v319;
            long v320;
            long v322;
            long v324;
            long v331;
            long v333;
            long v338;
            long v339;
            long v344;
            long v346;
            long v350;
            long v351;
            long v354;
            long v360;
            long v361;
            long v367;
            long v369;
            long v376;
            long v381;
            long v384;
            long v392;
            long v394;
            long v400;
            long v402;
            long v403;
            long v410;
            long v412;
            long v417;
            long v418;
            long v423;
            long v425;
            long v429;
            long v430;
            long v432;
            long v439;
            long v441;
            long v446;
            long v447;
            long v452;
            long v454;
            long v458;
            long v459;
            long v462;
            long v464;
            long v466;
            long v468;
            long v474;
            long v477;
            long v479;
            long v481;
            long v487;
            long v490;
            long v496;
            long v499;
            long v505;
            long v508;
            long v514;
            long v517;
            long v521;
            long v523;
            long v527;
            long v529;
            long v534;
            long v535;
            long v537;

        if (arg0 == 0) {
            // label LABEL_338:
            // label LABEL_339:
            // goto LABEL_341;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_339;
        }
        if (CJG.class == 0) {
            // goto LABEL_341;
        }
        if ((arg0[0] instanceof CJG) == 0) {
            // label LABEL_8:
            // goto LABEL_339;
        }
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        if (Long.class == 0) {
            // goto LABEL_341;
        }
        v13 = arg0[1] instanceof Long;
        if (v13 == 0) {
            // label LABEL_71:
            // goto LABEL_8;
        }
        if (Long.class == 0) {
            // goto LABEL_341;
        }
        if (self.longValue == 0) {
            // goto LABEL_341;
        }
        if (arg0[1] == 0) {
            // goto LABEL_338;
        }
        v16 = arg0[1].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_341;
        }
        if (f1.class == 0) {
            // goto LABEL_341;
        }
        if (f1.a == 0) {
            // goto LABEL_341;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_341;
        }
        if (((int)(NativeSupport.raw(53456, v534))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_341;
            }
            if (lookup == 0) {
                // goto LABEL_341;
            }
            v535 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_341;
            }
            // goto LABEL_341;
            if (Class.class == 0) {
                // goto LABEL_341;
            }
            v58 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_341;
            }
            v61 = env;
            NativeSupport.raw(a1, v58, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_341;
            }
            v58[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_341;
            }
            v58[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_341;
            }
            v66 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_341;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_341;
            }
            if (self.findStatic == 0) {
                // goto LABEL_341;
            }
            v535.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_341;
            }
            if (Boolean.class == 0) {
                // goto LABEL_341;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_341;
            }
            if (Class.class == 0) {
                // goto LABEL_341;
            }
            v537 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_341;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_341;
            }
            v537[0] = Long.TYPE;
            v537[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_341;
            }
            v81 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_341;
            }
            if (Object.class == 0) {
                // goto LABEL_341;
            }
            v83 = new Object[3];
            v83[0] = v535;
            v83[1] = "t";
            v83[2] = v81;
            if (InternalUtil.class == 0) {
                // goto LABEL_341;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_341;
            }
            v534 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_341;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_341;
            }
            v534 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_341;
            }
            v88 = NewGlobalRef(v534);
            v534 = sub_46EF4360ED20(a1, 53456, v88);
        }
        if (Object.class == 0) {
            // goto LABEL_341;
        }
        v21 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_341;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_341;
        }
        v26 = Long.valueOf();
        v21[0] = v26;
        if (NativeSupport.hasException()) {
            // goto LABEL_341;
        }
        v27 = v16 ^ f1.a;
        v28 = Long.valueOf();
        v21[1] = v28;
        if (NativeSupport.hasException()) {
            // goto LABEL_341;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_341;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_341;
        }
        v32 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_341;
        }
        if (Boolean.class == 0) {
            // goto LABEL_341;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_341;
        }
        v34 = v32.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_341;
        }
        if (v34 == 0) {
            if (arg0[0] != 0) {
                v90 = arg0[0].t();
                if (v90 != 0) {
                    // goto LABEL_341;
                }
                // goto LABEL_31;
                v91 = NativeSupport.exceptionOccurred();
                v93 = env;
                if ((NativeSupport.raw(a1, v91, Pl.class)) == 0) {
                    if ((v91 instanceof Pl) == 0) {
                        // goto LABEL_419;
                    }
                    // goto LABEL_156;
                }
                // goto LABEL_112;
                // goto LABEL_214;
            }
            v96 = env;
            if (NullPointerException.class == 0) {
                v97 = NativeSupport.raw(a1);
                // label LABEL_110:
                v93 = env;
                if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                    v119 = env;
                    // label LABEL_129:
                    v123 = NativeSupport.raw(a1, v97, Pl.class);
                    // label LABEL_155:
                    if (v123 != 0) {
                        // label LABEL_156:
                        if (((int)(NativeSupport.raw(53458, v534))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_341;
                            }
                            if (lookup == 0) {
                                // goto LABEL_341;
                            }
                            v172 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_341;
                            }
                            // goto LABEL_341;
                            if (Class.class == 0) {
                                // goto LABEL_341;
                            }
                            v174 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_341;
                            }
                            v174[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_341;
                            }
                            v174[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_341;
                            }
                            v174[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_341;
                            }
                            v181 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_341;
                            }
                            // goto LABEL_341;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_341;
                            }
                            if (self.findStatic == 0) {
                                // goto LABEL_341;
                            }
                            v172.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_341;
                            }
                            // goto LABEL_341;
                            if (Class.class == 0) {
                                // goto LABEL_341;
                            }
                            v186 = new Class[3];
                            if (Object.class == 0) {
                                // goto LABEL_341;
                            }
                            v189 = env;
                            NativeSupport.raw(a1, v186, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_341;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_341;
                            }
                            v186[1] = Long.TYPE;
                            v186[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_341;
                            }
                            v197 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_341;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_341;
                            }
                            v199 = new Object[3];
                            v199[0] = v172;
                            v199[1] = "t";
                            v199[2] = v197;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_341;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_341;
                            }
                            v534 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_341;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_341;
                            }
                            v534 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_341;
                            }
                            v205 = NewGlobalRef(v534);
                            v534 = sub_46EF4360ED20(a1, 53458, v205);
                        }
                        if (Object.class == 0) {
                            // goto LABEL_341;
                        }
                        v156 = new Object[3];
                        v156[0] = v97;
                        if (Long.class == 0) {
                            // goto LABEL_341;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_341;
                        }
                        v162 = Long.valueOf();
                        v156[1] = v162;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_341;
                        }
                        v163 = Long.valueOf();
                        v156[2] = v163;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_341;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_341;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_341;
                        }
                        v167 = InternalUtil.invokeSpread();
                        if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                            // goto LABEL_341;
                        }
                        if (v167 == 0) {
                            // goto LABEL_338;
                        }
                        // label LABEL_167:
                        v168 = env;
                        // label LABEL_420:
                        NativeSupport.raw(a1, v167);
                        // goto LABEL_341;
                    }
                    // label LABEL_419:
                    v168 = env;
                    // goto LABEL_420;
                }
                // label LABEL_112:
                if (((int)(NativeSupport.raw(53457, v534))) != 0) {
                    // goto LABEL_113;
                }
                if (Object.class == 0) {
                    // goto LABEL_127;
                }
                if (lookup == 0) {
                    // goto LABEL_127;
                }
                v118 = Object.lookup();
                // goto LABEL_127;
                v101 = env;
                if (Class.class == 0) {
                    // goto LABEL_152;
                }
                v125 = NativeSupport.raw(a1, 3, Class.class, 0);
                v101 = env;
                // label LABEL_152:
                v116 = NativeSupport.raw(a1);
                // goto LABEL_153;
                NativeSupport.raw(a1, v125, 2, v128);
                if (methodType == 0) {
                    // goto LABEL_127;
                }
                v132 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_127;
                }
                // goto LABEL_127;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_127;
                }
                v134 = env;
                if (self.findStatic == 0) {
                    v116 = NativeSupport.raw(a1);
                    // goto LABEL_153;
                }
                v517 = NativeSupport.raw(a1, "a");
                v118.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_127;
                }
                if (Pl.class == 0) {
                    // label LABEL_424:
                    v167 = NativeSupport.exceptionOccurred();
                    // goto LABEL_167;
                }
                v139 = env;
                v140 = NativeSupport.raw(a1, 3, Class.class, 0, v517, v132);
                v139 = env;
                NativeSupport.raw(a1, v140, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_151;
                }
                v145 = env;
                if (Long.TYPE == 0) {
                    v152 = NativeSupport.raw(a1);
                    // goto LABEL_454;
                }
                v147 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v140[1] = v147;
                v140[2] = Long.TYPE;
                // label LABEL_151:
                // label LABEL_454:
                v119 = env;
                // goto LABEL_129;
                v139 = env;
                v468 = NativeSupport.raw(a1, 3, Object.class, 0, v140);
                v468[0] = v118;
                v468[1] = "t";
                v468[2] = v151;
                v534 = InternalUtil.invokeMethodHandle();
                v534 = InternalUtil.spreadOf();
                v474 = NewGlobalRef(v534);
                v534 = sub_46EF4360ED20(a1, 53457, v474);
                // label LABEL_113:
                v101 = env;
                v102 = NativeSupport.raw(a1, 3, Object.class, 0);
                v102[0] = v152;
                v108 = Long.valueOf();
                v102[1] = v108;
                v109 = Long.valueOf();
                v102[2] = v109;
                v113 = InternalUtil.invokeSpread();
                v115 = env;
                if (NativeSupport.hasException()) {
                    v116 = NativeSupport.raw(a1);
                    // label LABEL_153:
                    v154 = env;
                    if (Pl.class == 0) {
                        // label LABEL_418:
                        NativeSupport.raw(a1);
                        // goto LABEL_419;
                    }
                    v123 = NativeSupport.raw(a1, v116, Pl.class);
                    // goto LABEL_155;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    if (v113 != 0) {
                        Throw(v113);
                    } else {
                        v462 = env;
                        if (NullPointerException.class == 0) {
                            v116 = NativeSupport.raw(a1);
                            // goto LABEL_153;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                }
                // label LABEL_127:
                v116 = NativeSupport.exceptionOccurred();
                // goto LABEL_153;
                // goto LABEL_152;
                // goto LABEL_151;
                v152 = NativeSupport.raw(a1);
                // goto LABEL_454;
                // label LABEL_214:
                NativeSupport.raw(a1);
                // goto LABEL_419;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            v97 = NativeSupport.exceptionOccurred();
            // goto LABEL_110;
        }
        // label LABEL_31:
        if (CJG.class == 0) {
            // goto LABEL_341;
        }
        if (self.iterator == 0) {
            // goto LABEL_341;
        }
        if (arg0[0] == 0) {
            // goto LABEL_338;
        }
        v36 = arg0[0].iterator();
        while (1) {
            if (self.hasNext == 0) {
                // goto LABEL_341;
            }
            if (v36 == 0) {
                // goto LABEL_338;
            }
            v42 = v36.hasNext();
            if (NativeSupport.hasException()) {
                // goto LABEL_341;
            }
            if (v42 == 0) {
                // goto LABEL_221;
            }
            if (self.next == 0) {
                // goto LABEL_341;
            }
            v44 = v36.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_341;
            }
            if (CJQ.class == 0) {
                // goto LABEL_341;
            }
            v47 = v44 instanceof CJQ;
            if (v47 == 0) {
                // goto LABEL_71;
            }
            if (CJQ.class == 0) {
                // goto LABEL_225;
            }
            if (self.p == 0) {
                // goto LABEL_225;
            }
            if (v44 == 0) {
                break;
            }
            v49 = v44.p();
            if (NativeSupport.hasException()) {
                // goto LABEL_225;
            }
            if (v27 < 0) {
                if (v34 != 0) {
                    // goto LABEL_221;
                }
            } else {
                if (v34 != 0) {
                    // goto LABEL_221;
                }
            }
            if (v49 == 0) {
                // goto LABEL_221;
            }
            if (CJQ.class == 0) {
                // goto LABEL_199;
            }
            if (self.e == 0) {
                // goto LABEL_199;
            }
            v51 = v44.e();
            if (NativeSupport.hasException()) {
                // goto LABEL_199;
            }
            if (C0E.class == 0) {
                // goto LABEL_199;
            }
            if (self.O == 0) {
                // goto LABEL_199;
            }
            if (v51 == 0) {
                // goto LABEL_197;
            }
            v53 = v51.O();
            if (NativeSupport.hasException()) {
                // goto LABEL_199;
            }
            if (Set.class == 0) {
                // goto LABEL_199;
            }
            if (self.size == 0) {
                // goto LABEL_199;
            }
            if (v53 == 0) {
                // label LABEL_197:
                v207 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_199:
                    v208 = NativeSupport.exceptionOccurred();
                } else {
                    v208 = NativeSupport.raw(a1);
                }
                v93 = env;
                if (Pl.class == 0) {
                    // goto LABEL_214;
                }
                if ((NativeSupport.raw(a1, v208, Pl.class)) == 0) {
                    if ((v208 instanceof Pl) == 0) {
                        // goto LABEL_419;
                    }
                    // goto LABEL_289;
                }
                // label LABEL_202:
                if (((int)(NativeSupport.raw(53461, v534))) != 0) {
                    // goto LABEL_203;
                }
                if (Object.class == 0) {
                    // goto LABEL_220;
                }
                if (lookup == 0) {
                    // goto LABEL_220;
                }
                v229 = Object.lookup();
                // goto LABEL_220;
                v212 = env;
                v275 = NativeSupport.raw(a1, 3, Class.class, 0);
                v212 = env;
                NativeSupport.raw(a1, v275, 0, MethodHandles.Lookup.class);
                v212 = env;
                NativeSupport.raw(a1, v275, 1, String.class);
                v212 = env;
                NativeSupport.raw(a1, v275, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_220;
                }
                v282 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_220;
                }
                // goto LABEL_220;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_220;
                }
                v284 = env;
                if (self.findStatic == 0) {
                    v227 = NativeSupport.raw(a1);
                    // goto LABEL_287;
                }
                v521 = NativeSupport.raw(a1, "a");
                v229.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_220;
                }
                if (Pl.class == 0) {
                    // goto LABEL_424;
                }
                v289 = env;
                if (Class.class == 0) {
                    // goto LABEL_474;
                }
                v290 = NativeSupport.raw(a1, 3, Class.class, 0, v521, v282);
                v289 = env;
                if (Object.class == 0) {
                    // goto LABEL_474;
                }
                NativeSupport.raw(a1, v290, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_285;
                }
                v295 = env;
                if (Long.TYPE == 0) {
                    v302 = NativeSupport.raw(a1);
                    // goto LABEL_475;
                }
                v297 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v290[1] = v297;
                v290[2] = Long.TYPE;
                // label LABEL_285:
                // label LABEL_475:
                if ((v302 instanceof Pl) == 0) {
                    // goto LABEL_419;
                }
                // label LABEL_289:
                if (((int)(NativeSupport.raw(53462, v534))) != 0) {
                    // label LABEL_290:
                    v305 = env;
                    v306 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v306[0] = v302;
                    v312 = Long.valueOf();
                    v306[1] = v312;
                    v313 = Long.valueOf();
                    v306[2] = v313;
                    v317 = InternalUtil.invokeSpread();
                    v319 = env;
                    if (NativeSupport.hasException()) {
                        v320 = NativeSupport.raw(a1);
                        // label LABEL_325:
                        v154 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_418;
                        }
                        if ((NativeSupport.raw(a1, v320, Pl.class)) == 0) {
                            // goto LABEL_419;
                        }
                        // label LABEL_327:
                        if (((int)(NativeSupport.raw(53464, v534))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_341;
                            }
                            if (lookup == 0) {
                                // goto LABEL_341;
                            }
                            v367 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_341;
                            }
                            // goto LABEL_341;
                            if (Class.class == 0) {
                                // goto LABEL_341;
                            }
                            v369 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_341;
                            }
                            v369[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_341;
                            }
                            v369[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_341;
                            }
                            v369[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_341;
                            }
                            v376 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_341;
                            }
                            // goto LABEL_341;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_341;
                            }
                            if (self.findStatic == 0) {
                                // goto LABEL_341;
                            }
                            v367.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_341;
                            }
                            // goto LABEL_341;
                            if (Class.class == 0) {
                                // goto LABEL_341;
                            }
                            v381 = new Class[3];
                            if (Object.class == 0) {
                                // goto LABEL_341;
                            }
                            v384 = env;
                            NativeSupport.raw(a1, v381, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_341;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_341;
                            }
                            v381[1] = Long.TYPE;
                            v381[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_341;
                            }
                            v392 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_341;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_341;
                            }
                            v394 = new Object[3];
                            v394[0] = v367;
                            v394[1] = "t";
                            v394[2] = v392;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_341;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_341;
                            }
                            v534 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_341;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_341;
                            }
                            v534 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_341;
                            }
                            v400 = NewGlobalRef(v534);
                            v534 = sub_46EF4360ED20(a1, 53464, v400);
                        }
                        if (Object.class == 0) {
                            // goto LABEL_341;
                        }
                        v354 = new Object[3];
                        v354[0] = v320;
                        if (Long.class == 0) {
                            // goto LABEL_341;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_341;
                        }
                        v360 = Long.valueOf();
                        v354[1] = v360;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_341;
                        }
                        v361 = Long.valueOf();
                        v354[2] = v361;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_341;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_341;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_341;
                        }
                        v167 = InternalUtil.invokeSpread();
                        if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                            // goto LABEL_341;
                        }
                        if (v167 != 0) {
                            // goto LABEL_167;
                        }
                        // goto LABEL_338;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        if (v317 != 0) {
                            Throw(v317);
                        } else {
                            v466 = env;
                            if (NullPointerException.class == 0) {
                                v320 = NativeSupport.raw(a1);
                                // goto LABEL_325;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                    }
                    // label LABEL_304:
                    v320 = NativeSupport.exceptionOccurred();
                    // goto LABEL_325;
                    // label LABEL_324:
                    v320 = NativeSupport.raw(a1);
                    // goto LABEL_325;
                }
                if (Object.class == 0) {
                    // goto LABEL_304;
                }
                if (lookup == 0) {
                    // goto LABEL_304;
                }
                v322 = Object.lookup();
                // goto LABEL_304;
                v305 = env;
                if (Class.class == 0) {
                    // goto LABEL_324;
                }
                v324 = NativeSupport.raw(a1, 3, Class.class, 0);
                v305 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_324;
                }
                NativeSupport.raw(a1, v324, 0, MethodHandles.Lookup.class);
                v305 = env;
                if (String.class == 0) {
                    // goto LABEL_324;
                }
                NativeSupport.raw(a1, v324, 1, String.class);
                v305 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_324;
                }
                NativeSupport.raw(a1, v324, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_304;
                }
                v331 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_304;
                }
                // goto LABEL_304;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_304;
                }
                v333 = env;
                if (self.findStatic == 0) {
                    v320 = NativeSupport.raw(a1);
                    // goto LABEL_325;
                }
                v523 = NativeSupport.raw(a1, "a");
                v322.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_304;
                }
                if (Pl.class == 0) {
                    // goto LABEL_424;
                }
                v338 = env;
                if (Class.class == 0) {
                    // goto LABEL_484;
                }
                v339 = NativeSupport.raw(a1, 3, Class.class, 0, v523, v331);
                v338 = env;
                if (Object.class == 0) {
                    // goto LABEL_484;
                }
                NativeSupport.raw(a1, v339, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_323;
                }
                v344 = env;
                if (Long.TYPE == 0) {
                    v351 = NativeSupport.raw(a1);
                    // goto LABEL_485;
                }
                v346 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v339[1] = v346;
                v339[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_323;
                }
                v350 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_323;
                }
                v338 = env;
                if (Object.class != 0) {
                    v490 = NativeSupport.raw(a1, 3, Object.class, 0, v339);
                    v490[0] = v322;
                    v490[1] = "t";
                    v490[2] = v350;
                    v534 = InternalUtil.invokeMethodHandle();
                    v534 = InternalUtil.spreadOf();
                    v496 = NewGlobalRef(v534);
                    v534 = sub_46EF4360ED20(a1, 53462, v496);
                    // goto LABEL_290;
                    // label LABEL_323:
                    v351 = NativeSupport.exceptionOccurred();
                } else {
                    // label LABEL_484:
                    v351 = NativeSupport.raw(a1);
                }
                // label LABEL_485:
                if ((v351 instanceof Pl) == 0) {
                    // goto LABEL_419;
                }
                // goto LABEL_327;
                v289 = env;
                if (Object.class == 0) {
                    // label LABEL_474:
                    v302 = NativeSupport.raw(a1);
                    // goto LABEL_475;
                }
                v481 = NativeSupport.raw(a1, 3, Object.class, 0, v290);
                v481[0] = v229;
                v481[1] = "t";
                v481[2] = v301;
                if (InternalUtil.class == 0) {
                    // goto LABEL_285;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_285;
                }
                v534 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_285;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_285;
                }
                v534 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_285;
                }
                v487 = NewGlobalRef(v534);
                v534 = sub_46EF4360ED20(a1, 53461, v487);
                // label LABEL_203:
                v212 = env;
                v213 = NativeSupport.raw(a1, 3, Object.class, 0);
                v213[0] = v351;
                v219 = Long.valueOf();
                v213[1] = v219;
                v220 = Long.valueOf();
                v213[2] = v220;
                v224 = InternalUtil.invokeSpread();
                v226 = env;
                if (NativeSupport.hasException()) {
                    v227 = NativeSupport.raw(a1);
                    // goto LABEL_287;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    if (v224 != 0) {
                        Throw(v224);
                        // goto LABEL_220;
                    }
                    v464 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_220;
                    v227 = NativeSupport.raw(a1);
                    // label LABEL_287:
                    v154 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_418;
                    }
                    if ((NativeSupport.raw(a1, v227, Pl.class)) == 0) {
                        // goto LABEL_419;
                    }
                    // goto LABEL_289;
                }
                // label LABEL_220:
                v227 = NativeSupport.exceptionOccurred();
                // goto LABEL_287;
                v227 = NativeSupport.raw(a1);
                // goto LABEL_287;
            }
            v55 = v53.size();
            if (NativeSupport.hasException()) {
                // goto LABEL_199;
            }
            if (v55 != 1) {
                // label LABEL_221:
                if (0 != 0) {
                    // goto LABEL_342;
                }
                return false;
            }
            if (0 >= 0xFF) {
            } else {
                ++v39;
            }
            if (Iterator.class == 0) {
                // goto LABEL_341;
            }
        }
        v231 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_225:
            v232 = NativeSupport.exceptionOccurred();
        } else {
            v232 = NativeSupport.raw(a1);
        }
        v154 = env;
        if (Pl.class == 0) {
            // goto LABEL_418;
        }
        if ((NativeSupport.raw(a1, v232, Pl.class)) != 0) {
            if (((int)(NativeSupport.raw(53459, v534))) != 0) {
                // goto LABEL_229;
            }
            if (Object.class == 0) {
                // goto LABEL_243;
            }
            if (lookup == 0) {
                // goto LABEL_243;
            }
            v252 = Object.lookup();
            // goto LABEL_243;
            v402 = env;
            v403 = NativeSupport.raw(a1, 3, Class.class, 0);
            v402 = env;
            NativeSupport.raw(a1, v403, 0, MethodHandles.Lookup.class);
            v402 = env;
            NativeSupport.raw(a1, v403, 1, String.class);
            v402 = env;
            NativeSupport.raw(a1, v403, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_243;
            }
            v410 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_243;
            }
            // goto LABEL_243;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_243;
            }
            v412 = env;
            if (self.findStatic == 0) {
                v250 = NativeSupport.raw(a1);
                // goto LABEL_244;
            }
            v527 = NativeSupport.raw(a1, "a");
            v252.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_243:
                v250 = NativeSupport.exceptionOccurred();
                // goto LABEL_244;
            }
            if (Pl.class == 0) {
                // goto LABEL_424;
            }
            v417 = env;
            v418 = NativeSupport.raw(a1, 3, Class.class, 0, v527, v410);
            v417 = env;
            NativeSupport.raw(a1, v418, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_390:
                v430 = NativeSupport.exceptionOccurred();
                // goto LABEL_495;
            }
            v423 = env;
            if (Long.TYPE == 0) {
                v430 = NativeSupport.raw(a1);
                // goto LABEL_495;
            }
            v425 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v418[1] = v425;
            v418[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_390;
            }
            v429 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_390;
            }
            v417 = env;
            v499 = NativeSupport.raw(a1, 3, Object.class, 0, v418);
            v499[0] = v252;
            v499[1] = "t";
            v499[2] = v429;
            v534 = InternalUtil.invokeMethodHandle();
            v534 = InternalUtil.spreadOf();
            v505 = NewGlobalRef(v534);
            v534 = sub_46EF4360ED20(a1, 53459, v505);
            // label LABEL_229:
            v235 = env;
            if (Object.class == 0) {
                v91 = NativeSupport.raw(a1);
                v154 = env;
                if (Pl.class == 0) {
                    // goto LABEL_418;
                }
                if ((NativeSupport.raw(a1, v91, Pl.class)) == 0) {
                    // goto LABEL_419;
                }
                // label LABEL_246:
                if (((int)(NativeSupport.raw(53460, v534))) != 0) {
                    // goto LABEL_247;
                }
                if (Object.class == 0) {
                    // goto LABEL_263;
                }
                if (lookup == 0) {
                    // goto LABEL_263;
                }
                v272 = Object.lookup();
                // goto LABEL_263;
                v255 = env;
                if (Class.class == 0) {
                    // goto LABEL_414;
                }
                v432 = NativeSupport.raw(a1, 3, Class.class, 0);
                v255 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_414;
                }
                NativeSupport.raw(a1, v432, 0, MethodHandles.Lookup.class);
                v255 = env;
                if (String.class == 0) {
                    // goto LABEL_414;
                }
                NativeSupport.raw(a1, v432, 1, String.class);
                v255 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_414;
                }
                NativeSupport.raw(a1, v432, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_263;
                }
                v439 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_263;
                }
                // goto LABEL_263;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_263;
                }
                v441 = env;
                if (self.findStatic == 0) {
                    v270 = NativeSupport.raw(a1);
                    // goto LABEL_415;
                }
                v529 = NativeSupport.raw(a1, "a");
                v272.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_263:
                    v270 = NativeSupport.exceptionOccurred();
                    // goto LABEL_415;
                }
                if (Pl.class == 0) {
                    // goto LABEL_424;
                }
                v446 = env;
                v447 = NativeSupport.raw(a1, 3, Class.class, 0, v529, v439);
                v446 = env;
                NativeSupport.raw(a1, v447, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_413:
                    v459 = NativeSupport.exceptionOccurred();
                    // goto LABEL_506;
                }
                v452 = env;
                if (Long.TYPE == 0) {
                    v459 = NativeSupport.raw(a1);
                    // goto LABEL_506;
                }
                v454 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v447[1] = v454;
                v447[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_413;
                }
                v458 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_413;
                }
                v446 = env;
                v508 = NativeSupport.raw(a1, 3, Object.class, 0, v447);
                v508[0] = v272;
                v508[1] = "t";
                v508[2] = v458;
                v534 = InternalUtil.invokeMethodHandle();
                v534 = InternalUtil.spreadOf();
                v514 = NewGlobalRef(v534);
                v534 = sub_46EF4360ED20(a1, 53460, v514);
                // label LABEL_247:
                v255 = env;
                v256 = NativeSupport.raw(a1, 3, Object.class, 0);
                v256[0] = v91;
                if (Long.class == 0) {
                    // goto LABEL_263;
                }
                if (Long.class == 0) {
                    // goto LABEL_263;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_263;
                }
                v262 = Long.valueOf();
                v256[1] = v262;
                if (NativeSupport.hasException()) {
                    // goto LABEL_263;
                }
                v263 = Long.valueOf();
                v256[2] = v263;
                if (NativeSupport.hasException()) {
                    // goto LABEL_263;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_263;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_263;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_263;
                }
                v267 = InternalUtil.invokeSpread();
                v269 = env;
                if (NativeSupport.hasException()) {
                    v270 = NativeSupport.raw(a1);
                    // goto LABEL_415;
                }
                if ((NativeSupport.raw(a1)) != 0) {
                    // goto LABEL_263;
                }
                if (v267 != 0) {
                    Throw(v267);
                    // goto LABEL_263;
                }
                v479 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_263;
                v270 = NativeSupport.raw(a1);
                // label LABEL_415:
                v154 = env;
                if (Pl.class == 0) {
                    // goto LABEL_418;
                }
                if ((NativeSupport.raw(a1, v270, Pl.class)) == 0) {
                    // goto LABEL_419;
                }
                // goto LABEL_202;
                // label LABEL_414:
                v270 = NativeSupport.raw(a1);
                // goto LABEL_415;
                // goto LABEL_413;
                v459 = NativeSupport.raw(a1);
                // label LABEL_506:
                if ((v459 instanceof Pl) == 0) {
                    // goto LABEL_419;
                }
                // goto LABEL_202;
            }
            v236 = NativeSupport.raw(a1, 3, Object.class, 0);
            v236[0] = v459;
            if (Long.class == 0) {
                // goto LABEL_243;
            }
            if (Long.class == 0) {
                // goto LABEL_243;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_243;
            }
            v242 = Long.valueOf();
            v236[1] = v242;
            if (NativeSupport.hasException()) {
                // goto LABEL_243;
            }
            v243 = Long.valueOf();
            v236[2] = v243;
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
            v247 = InternalUtil.invokeSpread();
            v249 = env;
            if (NativeSupport.hasException()) {
                v250 = NativeSupport.raw(a1);
                // goto LABEL_244;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_243;
            }
            if (v247 != 0) {
                Throw(v247);
                // goto LABEL_243;
            }
            v477 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_243;
            v250 = NativeSupport.raw(a1);
            // label LABEL_244:
            v154 = env;
            if (Pl.class == 0) {
                // goto LABEL_418;
            }
            if ((NativeSupport.raw(a1, v250, Pl.class)) == 0) {
                // goto LABEL_419;
            }
            // goto LABEL_246;
            // goto LABEL_390;
            v430 = NativeSupport.raw(a1);
            // label LABEL_495:
            if ((v430 instanceof Pl) == 0) {
                // goto LABEL_419;
            }
            // goto LABEL_246;
            v250 = NativeSupport.raw(a1);
            // goto LABEL_244;
        }
        // goto LABEL_419;
        // label LABEL_341:
        if (0 != 0) {
            // label LABEL_342:
            PopLocalFrame(0);
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3883b390  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3883b3a0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3883bb30  ((JJ)I)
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
        if (f1.class == 0) {
            // goto LABEL_138;
        }
        if (f1.d == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (f1.d == 0) {
            // goto LABEL_135;
        }
        if (v6 >= f1.d.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (f1.d[0] != 0) {
            // goto LABEL_7;
        }
        if (f1.class == 0) {
            // goto LABEL_138;
        }
        if (f1.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (f1.c == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= f1.c.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((f1.c[0] != 0) && ((f1.c[0] instanceof String) != 0)) {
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
                    v62 = ((-19) + ((v5 >> 35) & 0x7F)) + ((((-19) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = f1.c[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (f1.c[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = f1.c[0].toCharArray();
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
                        if (f1.class == 0) {
                            break;
                        }
                        if (f1.d == 0) {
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
                        if (f1.d == 0) {
                            // goto LABEL_135;
                        }
                        f1.d[(int)v6] = v50;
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

    // native EA: 0x46ef3883c9f0  (()V)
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
            Object[] v70 = new Object[5];
            Object[] v73 = new Object[8];
            Object[] v76 = new Object[9];

        if (((int)(NativeSupport.raw(53465, v53))) != 0) {
            if (f1.c == 0) {
                // goto LABEL_40;
            }
        } else {
            __rdtsc();
            v20 = NativeSupport.newString(&0x7B005A00350079);
            v53 = v20.intern();
            v22 = NewGlobalRef(v53);
            v53 = sub_46EF4360ED20(env, 53465, v22);
            if (f1.c == 0) {
                // goto LABEL_40;
            }
        }
        f1.c[0] = v53;
        f1.c[1] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(53467, v52))) != 0) {
            if (f1.d != 0) {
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
            v52 = sub_46EF4360ED20(env, 53467, v26);
            if (f1.d != 0) {
                // label LABEL_17:
                f1.d[1] = v52;
                if (((int)(NativeSupport.raw(53468, v51))) != 0) {
                } else {
                    __rdtsc();
                    v27 = NativeSupport.newString(&0x9006C000D0053);
                    v51 = v27.intern();
                    v29 = NewGlobalRef(v51);
                    v51 = sub_46EF4360ED20(env, 53468, v29);
                }
                f1.c[2] = v51;
                if (((int)(NativeSupport.raw(53469, v50))) != 0) {
                } else {
                    __rdtsc();
                    v30 = NativeSupport.newString(&0x380033003C0030);
                    v50 = v30.intern();
                    v32 = NewGlobalRef(v50);
                    v50 = sub_46EF4360ED20(env, 53469, v32);
                }
                f1.c[3] = v50;
                if (((int)(NativeSupport.raw(53470, v49))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v33 = NativeSupport.newString(stack);
                    v49 = v33.intern();
                    v35 = NewGlobalRef(v49);
                    v49 = sub_46EF4360ED20(env, 53470, v35);
                }
                f1.c[4] = v49;
                if (((int)(NativeSupport.raw(53472, v48))) != 0) {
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
                    v48 = sub_46EF4360ED20(env, 53472, v38);
                }
                f1.c[5] = v48;
                if (((int)(NativeSupport.raw(53473, v47))) != 0) {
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
                    v47 = sub_46EF4360ED20(env, 53473, v41);
                }
                f1.c[6] = v47;
                if (((int)(NativeSupport.raw(53475, v46))) != 0) {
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
                    v46 = sub_46EF4360ED20(env, 53475, v44);
                }
                f1.c[7] = v46;
                return;
            }
        }
        // label LABEL_40:
    }

    // native EA: 0x46ef3883d7c0  ((JJ)Ljava/lang/Class;)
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

        v53 = f1.a(arg0);
        v54 = v53;
        if (f1.c == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= f1.c.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((f1.c[0] == 0) || (v15 = f1.c[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((f1.c[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (f1.class == 0) {
            // goto LABEL_41;
        }
        if (f1.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (f1.d == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, f1.class, f1.d);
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
        if (f1.class == 0) {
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
        if (f1.class == 0) {
            // goto LABEL_41;
        }
        if (f1.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, f1.class, f1.c);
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

    // native EA: 0x46ef3883dfa0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3883e420  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (f1.class == 0) {
            // goto LABEL_4;
        }
        if (f1.a == 0) {
            // goto LABEL_4;
        }
        v30 = f1.a(arg0);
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
                if (f1.class == 0) {
                    // goto LABEL_4;
                }
                if (f1.b == 0) {
                    // goto LABEL_4;
                }
                v30 = f1.b(v30);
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

    // native EA: 0x46ef3883e800  ((JJ)Ljava/lang/reflect/Field;)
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

        if (f1.class == 0) {
            // goto LABEL_4;
        }
        if (f1.a == 0) {
            // goto LABEL_4;
        }
        v150 = f1.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (f1.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (f1.c == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= f1.c.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (f1.c[0] != 0) {
            v16 = f1.c[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (f1.d == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (f1.d == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < f1.d.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (f1.d[0] != 0) {
                        v150 = f1.d[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (f1.d[0] != 0) {
                            v150 = f1.d[0].substring(v151);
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
                            if (f1.class == 0) {
                                // goto LABEL_4;
                            }
                            if (f1.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = f1.b(v150);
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
                            if (f1.d[0] != 0) {
                                v150 = f1.d[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (f1.d[0] != 0) {
                                    v150 = f1.d[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (f1.d[0] != 0) {
                                        v150 = f1.d[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = f1.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (f1.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = f1.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (f1.c == 0) {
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
                                                if (f1.c == 0) {
                                                    // goto LABEL_182;
                                                }
                                                f1.c[(int)v151] = v124;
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
                                                        if (f1.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (f1.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = f1.b(v150);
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
                                            if (f1.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = f1.d[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(53477, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 53477, v94);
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
                                                if (((int)(NativeSupport.raw(53478, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 53478, v148);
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
                                            if (f1.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = f1.d[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = f1.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (f1.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (f1.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = f1.b(&0x12E575F00F1E3);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = f1.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (f1.class == 0) {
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
        v108 = f1.c[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (f1.c[0] == 0) {
            // goto LABEL_182;
        }
        v150 = f1.c[0].getKey();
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

    // native EA: 0x46ef388407e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef38840f60  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (f1.class == 0) {
            // goto LABEL_4;
        }
        if (f1.a == 0) {
            // goto LABEL_4;
        }
        v37 = f1.a(arg0);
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
                if (f1.class == 0) {
                    // goto LABEL_4;
                }
                if (f1.b == 0) {
                    // goto LABEL_4;
                }
                v37 = f1.b(v37);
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

    // native EA: 0x46ef388413c0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (f1.class == 0) {
            // goto LABEL_4;
        }
        if (f1.a == 0) {
            // goto LABEL_4;
        }
        v315 = f1.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (f1.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (f1.c == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= f1.c.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((f1.c[0] == 0) || (v16 = f1.c[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = f1.c[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (f1.c[0] != 0) {
                v315 = f1.c[0].getKey();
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
        if (f1.class == 0) {
            // goto LABEL_4;
        }
        if (f1.b == 0) {
            // goto LABEL_4;
        }
        v315 = f1.b(v315);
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
                if (f1.class == 0) {
                    // goto LABEL_4;
                }
                if (f1.b == 0) {
                    // goto LABEL_4;
                }
                v315 = f1.b(v315);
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
        if (f1.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (f1.a == 0) {
                // goto LABEL_4;
            }
            v315 = f1.a(&AbstractMap.SimpleImmutableEntry.d[0]);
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
            if (((int)(NativeSupport.raw(53479, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 53479, v105);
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
                v315 = f1.b(&0x12E575F00F1E3);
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
                            if (f1.class == 0) {
                                // goto LABEL_4;
                            }
                            if (f1.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = f1.b(v315);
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
                        if (f1.c == 0) {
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
                        if (f1.c == 0) {
                            // goto LABEL_289;
                        }
                        f1.c[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(53480, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 53480, v172);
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
                        if (((int)(NativeSupport.raw(53481, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 53481, v197);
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
                        if (f1.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = f1.c[0].getName();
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
                        if (f1.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = f1.c[0].getName();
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
                                if (((int)(NativeSupport.raw(53482, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 53482, v223);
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
                        if (f1.class == 0) {
                            // goto LABEL_4;
                        }
                        if (f1.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = f1.b(&0x12E575F00F1E3);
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
            if (f1.class == 0) {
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

    // native EA: 0x46ef388448e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 208) {
            if ((((int)v138) != 67) && (((int)v138) != 114)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 241) || (((int)v138) == 209)) {
            // label LABEL_11:
            if (f1.class == 0) {
                // goto LABEL_22;
            }
            if (f1.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (f1.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, f1.class, f1.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (f1.c == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, f1.class, f1.c);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (f1.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, f1.class, f1.a, arg4);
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
                        case 209:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 114:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 67:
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
        if (f1.class == 0) {
            // goto LABEL_22;
        }
        if (f1.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, f1.class, f1.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (f1.c == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, f1.class, f1.c);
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
        if (f1.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, f1.class, f1.a, arg4);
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
                                if (v138 == 116) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 204) {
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
        if (((int)(NativeSupport.raw(53489, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 53489, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(53491, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 53491, v110);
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
        if (((int)(NativeSupport.raw(53492, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 53492, v113);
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

    // native EA: 0x46ef38846700  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = f1.a(arg0);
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

    // native EA: 0x46ef38846d80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (f1.class == 0) {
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
        if (f1.class == 0) {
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
        if (((int)(NativeSupport.raw(53483, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 53483, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(53484, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 53484, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(53485, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 53485, v79);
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
            super.<init>(v86, f1.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef38847f30  (()V)
    // lift confidence: low
    private static void _04ba766fbfcbbd647992aea5c46052e2() {
            long v23;
            long v24;
            long v29;
            long v33;
            long v35;
            int v38;
            long v41;
            long v43;
            long v44;
            long v46;
            int v48;
            int v51;
            long v61;
            long v66;
            long v67;
            long v82;
            long v84;
            long v85;
            long v87;
            long v92;
            long v93;
            long v94;
            long v95;
            long v98;
            long v99;
            long v100;
            long v101;
            int v110;
            Object[] v113 = new Object[2];
            Object[] v115 = new Object[4];
            Object[] v116 = new Object[13];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v92 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v92 == 0) {
            // goto LABEL_103;
        }
        v92 = v92.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.vv == 0) {
            // goto LABEL_4;
        }
        v92 = odd.vv(v92);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (f1.class == 0) {
            // goto LABEL_4;
        }
        if (f1.a == 0) {
            // goto LABEL_4;
        }
        f1.a = v92;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v92 = 8;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v92 = new Object[(int)v92];
        if (v92 == 0) {
            // goto LABEL_4;
        }
        if (f1.c == 0) {
            // goto LABEL_4;
        }
        f1.c = v92;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v92 = 8;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v92 = new String[(int)v92];
        if (v92 == 0) {
            // goto LABEL_4;
        }
        if (f1.d == 0) {
            // goto LABEL_4;
        }
        f1.d = v92;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (f1.a == 0) {
            // goto LABEL_4;
        }
        f1.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (f1.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v23 = f1.a ^ 0x3065651507A0;
        if (((int)(NativeSupport.raw(53486, v101))) != 0) {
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
            v101 = v41.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v43 = NewGlobalRef(v101);
            v24 = sub_46EF4360ED20(env, 53486, v43);
        }
        v92 = Cipher.getInstance(v24);
        v93 = (int)(((int)(v92 >>> 32)) >>> 32);
        v93 = 2;
        if (((int)(NativeSupport.raw(53487, v100))) != 0) {
        } else {
            __rdtsc();
            v44 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v100 = v44.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v46 = NewGlobalRef(v100);
            v29 = sub_46EF4360ED20(env, 53487, v46);
        }
        v94.m256i_i64[0] = v29;
        v94.m256i_i64[0] = SecretKeyFactory.getInstance(v94);
        v94.m256i_i32[2] = 8;
        v33 = new byte[8];
        v94.m256i_i64[1] = v33;
        if (v33 != 0) {
            v94.m256i_i64[2] = v33;
            v94.m256i_i32[6] = 0;
            v35 = HIBYTE(f1.a);
            v95 = (int)(((int)(v35 >>> 32)) >>> 32);
            v95 = (byte)v35;
            if ((v94.m256i_i32[6] >= v33.length) || (v94.m256i_i32[6] < 0)) {
                // label LABEL_58:
                // goto LABEL_104;
            }
            NativeSupport.setByteArrayRegion(v33, v94.m256i_u32[6], 1, v95);
            while (1) {
                v94.m256i_i64[2] = v94.m256i_i64[1];
                v94.m256i_i32[6] = 1;
                v95 = (int)((byte)(((long)(v23 << 8)) >> 56));
                if (v94.m256i_i64[1] == 0) {
                    break;
                }
                v51 = v94.m256i_i64[1].length;
                if ((v94.m256i_i32[6] >= v51) || (v94.m256i_i32[6] < 0)) {
                    // goto LABEL_58;
                }
                NativeSupport.setByteArrayRegion(v94.m256i_i64[1], v94.m256i_u32[6], 1, v95);
                if (0 >= 0xFF) {
                    v110 = *v94.m256i_i8;
                    *v94.m256i_i8 = v110;
                } else {
                    v48 = 0 + 1;
                }
                v94.m256i_i32[4] = ++v38;
                v94.m256i_i32[6] = 8;
                if (8 == 64) {
                    v94.m256i_i64[2] = new DESKeySpec();
                    if (v94.m256i_i64[2] != 0) {
                        *(v94.m256i_u64[2]) = *(v94.m256i_u64[1]);
                        v94.m256i_i64[1] = v94.m256i_i64[3];
                        v94.m256i_i64[2] = v94.m256i_i64[3];
                        v94.m256i_i64[3] = v94.m256i_i64[2];
                        if (v94.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v94.m256i_u64[3]);
                        if (v94.m256i_i64[0] == 0) {
                            break;
                        }
                        v94.m256i_i64[0] = v94.m256i_i64[0].generateSecret(v94.m256i_u64[1]);
                        v61 = new IvParameterSpec();
                        v94.m256i_i64[1] = v61;
                        if (v61 != 0) {
                            v94.m256i_i64[2] = v61;
                            v94.m256i_i32[6] = 8;
                            v94.m256i_i64[3] = new byte[8];
                            if (v94.m256i_i64[3] != 0) {
                                if (v94.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v94.m256i_u64[3]);
                                if (v92 == 0) {
                                    break;
                                }
                                v92.init(v93);
                                if (((int)(NativeSupport.raw(53488, v99))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v82 = NativeSupport.newString(stack);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v99 = v82.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v84 = NewGlobalRef(v99);
                                    v66 = sub_46EF4360ED20(env, 53488, v84);
                                }
                                v93 = -1;
                                if (((int)(NativeSupport.raw(53490, v98))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v85 = NativeSupport.newString(stack);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v98 = v85.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v87 = NewGlobalRef(v98);
                                    v67 = sub_46EF4360ED20(env, 53490, v87);
                                }
                                v94.m256i_i64[0] = v67;
                                if (v66 == 0) {
                                    break;
                                }
                                v93 = v66.getBytes(v94);
                                v94.m256i_i64[0] = v93;
                                if (v92 == 0) {
                                    break;
                                }
                                v93 = v92.doFinal(v94);
                                v93 = f1.a(v93);
                                if (v93 == 0) {
                                    break;
                                }
                                v93 = v93.intern();
                                if ((v48 - 255) <= 0xFFFFFEFF) {
                                }
                                f1.b = v93;
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_103:
            // label LABEL_104:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
