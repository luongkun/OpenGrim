package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/N9
public class N9 implements CharSequence {

     int[] Z; // [I
     int[] h; // [I
    private static String L; // Ljava/lang/String;
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static Object[] e; // [Ljava/lang/Object;
    private static String[] f; // [Ljava/lang/String;

    public N9(String arg0) {
        // non-native constructor; body in original jar
    }

    public N9(byte[] arg0) {
        // non-native constructor; body in original jar
    }

    public N9(int[] arg0) {
        // non-native constructor; body in original jar
    }

    public N9(int[] arg0, int[] arg1) {
        // non-native constructor; body in original jar
    }

    public static N9 W(String arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    public static N9 N(int[] arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    public static C8 k() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    public int[] k() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef3d12a7a0  (([Ljava/lang/Object;)[I)
    // lift confidence: low
    private static int[] g(Object[] arg0) {
            byte v10;
            long v18;
            int v20;
            int v21;
            int v22;
            long v23;
            int v31;
            long v33;
            long v38;
            int v42;
            int v44;
            long v52;
            int v58;
            int v60;
            int v62;
            int v63;
            long v66;
            long v71;
            boolean v72;
            long v93;
            long v95;
            long v97;
            long v99;
            long v102;
            long v104;
            long v109;
            long v110;
            long v114;
            long v117;
            long v119;
            long v126;
            long v131;
            long v134;
            long v143;
            long v145;
            long v151;
            long v154;
            long v155;
            long v156;
            long v161;
            long v164;
            long v166;
            long v173;
            long v178;
            long v181;
            long v190;
            long v192;
            long v202;
            long v203;
            long v204;
            Object[] v209 = new Object[4];
            int v218;
            int v219;
            long v220;
            long v223;
            long v229;
            long v230;
            long v231;
            long v232;
            Object[] v233 = new Object[6];

        if (arg0 == 0) {
            // goto LABEL_116;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_117;
        }
        if (Long.class == 0) {
            // goto LABEL_119;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // label LABEL_41:
            // goto LABEL_117;
        }
        if (Long.class == 0) {
            // goto LABEL_119;
        }
        if (self.longValue == 0) {
            // goto LABEL_119;
        }
        if (arg0[1] == 0) {
            // goto LABEL_116;
        }
        v232 = arg0[1].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_119;
        }
        if (arg0 == 0) {
            // goto LABEL_116;
        }
        if (0 >= arg0.length) {
            // goto LABEL_3;
        }
        if (int[].class == 0) {
            // goto LABEL_119;
        }
        if ((arg0[0] instanceof int[]) == 0) {
            // goto LABEL_41;
        }
        if (N9.class == 0) {
            // goto LABEL_119;
        }
        if (N9.a == 0) {
            // goto LABEL_119;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_119;
        }
        v18 = N9.a ^ v232;
        if (arg0[0] == 0) {
            // goto LABEL_116;
        }
        v20 = arg0[0].length;
        v232 = v20;
        if (v20 <= 0) {
            v231 = 0;
        } else {
            if (v18 >= 0) {
                v21 = -(v18 != 0);
            }
            while (1) {
                v220 = 0;
                v232 = 0;
                if (arg0[0] == 0) {
                    // goto LABEL_116;
                }
                v31 = arg0[0].length;
                if ((((int)v232) >= v31) || (((int)v232) < 0)) {
                    // goto LABEL_3;
                }
                v33 = GetPrimitiveArrayCritical(arg0[0], 0);
                v231 = *(v33 + (4 * ((int)v232)));
                ReleasePrimitiveArrayCritical(arg0[0], v33, 2);
                if (v18 < 0xB0338E8EF6A2A389) {
                    break;
                }
                if (v18 <= 0) {
                    // goto LABEL_46;
                }
                v231 = v231;
                if (Character.class == 0) {
                    // goto LABEL_99;
                }
                if (Character.class == 0) {
                    // goto LABEL_99;
                }
                v38 = env;
                if (Character.isValidCodePoint == 0) {
                    // goto LABEL_100;
                }
                v231 = NativeSupport.raw(a1, Character.class, Character.isValidCodePoint, v231);
                if (NativeSupport.hasException()) {
                    // goto LABEL_99;
                }
                if (((int)v231) == 0) {
                    v93 = env;
                    v95 = NativeSupport.raw(a1, IllegalArgumentException.class);
                    if (v95 == 0) {
                        v155 = NativeSupport.exceptionOccurred();
                        if ((v155 instanceof IllegalArgumentException) == 0) {
                            Throw(v155);
                            // goto LABEL_119;
                        }
                        // goto LABEL_104;
                    }
                    v38 = env;
                    v231 = NativeSupport.raw(a1, v97, Character.toHexString, stack);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_99;
                    }
                    v231 = 0;
                    if (self. >= init>) {
                        // goto LABEL_206;
                    }
                    if (v95 != 0) {
                        super.<init>(v231);
                        Throw(v155);
                        // label LABEL_206:
                        v203 = NativeSupport.exceptionOccurred();
                    } else {
                        v202 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_206;
                        v203 = NativeSupport.raw(a1);
                    }
                    v204 = env;
                    if ((NativeSupport.raw(a1, v203)) == 0) {
                        // goto LABEL_195;
                    }
                    // label LABEL_103:
                    // label LABEL_104:
                    v231 = v18;
                    if (((int)(NativeSupport.raw(73779, v230))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_119;
                        }
                        if (lookup == 0) {
                            // goto LABEL_119;
                        }
                        v117 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_119;
                        }
                        // goto LABEL_119;
                        if (Class.class == 0) {
                            // goto LABEL_119;
                        }
                        v119 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_119;
                        }
                        v119[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_119;
                        }
                        v119[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_119;
                        }
                        v119[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_119;
                        }
                        v126 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_119;
                        }
                        // goto LABEL_119;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_119;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_119;
                        }
                        v117.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_119;
                        }
                        // goto LABEL_119;
                        if (Class.class == 0) {
                            // goto LABEL_119;
                        }
                        v131 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_119;
                        }
                        v134 = env;
                        NativeSupport.raw(a1, v131, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_119;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_119;
                        }
                        v131[1] = Long.TYPE;
                        v131[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_119;
                        }
                        v143 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_119;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_119;
                        }
                        v145 = new Object[3];
                        v145[0] = v117;
                        v145[1] = "\u00f3";
                        v145[2] = v143;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_119;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_119;
                        }
                        v230 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_119;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_119;
                        }
                        v230 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_119;
                        }
                        v151 = NewGlobalRef(v230);
                        // label LABEL_150:
                        v230 = sub_46EF4360ED20(a1, 73779, v151);
                    }
                    // label LABEL_105:
                    if (Object.class == 0) {
                        // goto LABEL_119;
                    }
                    v104 = new Object[3];
                    v104[0] = v203;
                    if (Long.class == 0) {
                        // goto LABEL_119;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_119;
                    }
                    v109 = Long.valueOf();
                    v104[1] = v109;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_119;
                    }
                    v110 = Long.valueOf();
                    v104[2] = v110;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_119;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_119;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_119;
                    }
                    v114 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_119;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_119;
                    }
                    if (v114 != 0) {
                        Throw();
                        // goto LABEL_119;
                    }
                    // label LABEL_116:
                    // label LABEL_117:
                    // goto LABEL_119;
                    NativeSupport.raw(a1);
                    // label LABEL_195:
                    Throw(v203);
                    // goto LABEL_119;
                    v154 = NativeSupport.exceptionOccurred();
                    // label LABEL_152:
                    // goto LABEL_195;
                    // label LABEL_100:
                    v99 = NativeSupport.raw(a1);
                    v102 = env;
                    if (IllegalArgumentException.class != 0) {
                        if ((NativeSupport.raw(a1, v99, IllegalArgumentException.class)) != 0) {
                            // goto LABEL_103;
                        }
                    } else {
                        // label LABEL_194:
                        NativeSupport.raw(a1);
                    }
                    // goto LABEL_195;
                    v154 = NativeSupport.raw(a1);
                    // goto LABEL_152;
                }
                v231 = 0;
                v232 = v231;
                if (Character.class == 0) {
                    // goto LABEL_119;
                }
                if (Character.charCount == 0) {
                    // goto LABEL_119;
                }
                v232 = Character.charCount(v232);
                if (NativeSupport.hasException()) {
                    // goto LABEL_119;
                }
                v42 = v231 + v232;
                if (((int)v220) >= 0xFF) {
                } else {
                    v44 = v220 + 1;
                }
                v22 = 0 + 1;
                v231 = 0 + 1;
                v232 = v20;
                v23 = (0 + 1) | (0 & 0xFFFFFFFF00000000);
                if (v20 <= (0 + 1)) {
                    // goto LABEL_87;
                }
            }
            // label LABEL_87:
            v231 = v42;
            if (v42 < 0) {
                sub_46EF43746ED0(stack, (int)v231);
                if (v209[3] >= 0x10) {
                }
                NativeSupport.raw(stack);
                // goto LABEL_119;
            }
        }
        v52 = new int[v42];
        if (v52 == 0) {
            // goto LABEL_119;
        }
        // label LABEL_46:
        if (v131 == 0) {
            // goto LABEL_116;
        }
        v232 = v131.length;
        v223 = v232;
        if (((int)v232) <= 0) {
            // label LABEL_83:
            // label LABEL_84:
            if (0 != 0) {
                // label LABEL_85:
                PopLocalFrame();
            }
            return null;
        }
        v58 = -(v18 != 1);
        if (v18 <= 0) {
        }
        while (1) {
            v229 = 0;
            v231 = v18;
            if (v18 <= 0) {
                if (0 != 0) {
                    // goto LABEL_85;
                }
                return null;
            }
            v232 = 0;
            if (v131 == 0) {
                // goto LABEL_116;
            }
            if ((((int)v232) >= v131.length) || (((int)v232) < 0)) {
                // goto LABEL_3;
            }
            v66 = GetPrimitiveArrayCritical(v131, 0);
            v231 = *(v66 + (4 * ((int)v232)));
            ReleasePrimitiveArrayCritical(v131, v66, 2);
            v231 = (int)(0 >>> 32);
            if (Character.class == 0) {
                // goto LABEL_162;
            }
            if (Character.class == 0) {
                // goto LABEL_162;
            }
            v71 = env;
            if (Character.isBmpCodePoint == 0) {
                v156 = NativeSupport.raw(a1);
                // goto LABEL_163;
            }
            v231 = NativeSupport.raw(a1, Character.class, Character.isBmpCodePoint, v231);
            if (NativeSupport.hasException()) {
                // goto LABEL_162;
            }
            v72 = ((int)v231) == 0;
            v232 = 0;
            if (!v72) {
                break;
            }
            if (Character.class == 0) {
                // goto LABEL_119;
            }
            if (Character.highSurrogate == 0) {
                // goto LABEL_119;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_119;
            }
            if (v52 == 0) {
                // goto LABEL_116;
            }
            if ((((int)v232) >= v52.length) || (((int)v232) < 0)) {
                // goto LABEL_3;
            }
            ++v62;
            v218 = Character.highSurrogate(v231);
            NativeSupport.setIntArrayRegion(v52, (int)v232, 1, v218);
            v232 = 0;
            if (Character.class == 0) {
                // goto LABEL_119;
            }
            if (Character.lowSurrogate == 0) {
                // goto LABEL_119;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_119;
            }
            if (v52 == 0) {
                // goto LABEL_116;
            }
            if ((((int)v232) >= v52.length) || (((int)v232) < 0)) {
                // goto LABEL_3;
            }
            v219 = Character.lowSurrogate(v231);
            NativeSupport.setIntArrayRegion(v52, (int)v232, 1, v219);
            // label LABEL_77:
            v231 = (int)v58;
            if (v18 == 1) {
                // goto LABEL_83;
            }
            if (((int)v229) >= 0xFF) {
            } else {
                v60 = v229 + 1;
            }
            v231 = ++v63;
            v232 = v223;
            ++v62;
            if (((int)v223) == 0) {
                // goto LABEL_84;
            }
        }
        if (v52 == 0) {
            // goto LABEL_160;
        }
        if ((((int)v232) < v52.length) && (((int)v232) >= 0)) {
            NativeSupport.setIntArrayRegion(v52, (int)v232, 1, v231);
            // goto LABEL_77;
        }
        // label LABEL_160:
        v161 = env;
        NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
        // label LABEL_162:
        v156 = NativeSupport.exceptionOccurred();
        // goto LABEL_163;
        v156 = NativeSupport.raw(a1);
        // label LABEL_163:
        v102 = env;
        if (IllegalArgumentException.class == 0) {
            // goto LABEL_194;
        }
        if ((NativeSupport.raw(a1, v156, IllegalArgumentException.class)) == 0) {
            // goto LABEL_195;
        }
        v231 = v18;
        if (((int)(NativeSupport.raw(73780, v230))) != 0) {
            // goto LABEL_105;
        }
        v164 = Object.lookup();
        v166 = new Class[3];
        v166[0] = MethodHandles.Lookup.class;
        v166[1] = String.class;
        v166[2] = MethodType.class;
        v173 = MethodType.methodType();
        v164.findStatic();
        v178 = new Class[3];
        v181 = env;
        NativeSupport.raw(a1, v178, 0, Object.class);
        v178[1] = Long.TYPE;
        v178[2] = Long.TYPE;
        v190 = MethodType.methodType();
        v192 = new Object[3];
        v192[0] = v164;
        v192[1] = "\u00f3";
        v192[2] = v190;
        v230 = InternalUtil.invokeMethodHandle();
        v230 = InternalUtil.spreadOf();
        v151 = NewGlobalRef(v230);
        // goto LABEL_150;
        // label LABEL_119:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3d1296d0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private static void P(Object[] arg0) {
            byte v10;
            long v13;
            byte v20;
            int v23;
            int v25;
            long v30;
            int v35;
            int v37;
            long v38;
            int v39;
            int v40;
            long v43;
            int v44;
            long v45;
            int v46;
            long v51;
            long v54;
            long v56;
            long v61;
            long v62;
            long v66;
            long v69;
            long v71;
            long v78;
            long v83;
            long v86;
            long v95;
            long v97;
            long v103;
            long v108;
            long v109;
            int v110;
            int v111;
            long v116;

        if (arg0 == 0) {
            // goto LABEL_71;
        }
        if (arg0.length <= 4) {
            // label LABEL_3:
            // goto LABEL_72;
        }
        if (Long.class == 0) {
            // goto LABEL_74;
        }
        v10 = arg0[4] instanceof Long;
        if (v10 == 0) {
            // goto LABEL_32;
        }
        if (Long.class == 0) {
            // goto LABEL_74;
        }
        if (self.longValue == 0) {
            // goto LABEL_74;
        }
        if (arg0[4] == 0) {
            // goto LABEL_71;
        }
        v13 = arg0[4].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_74;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if (int[].class == 0) {
            // goto LABEL_74;
        }
        if ((arg0[0] instanceof int[]) == 0) {
            // goto LABEL_34;
        }
        if (arg0.length <= 1) {
            // goto LABEL_3;
        }
        if (int[].class == 0) {
            // goto LABEL_74;
        }
        if ((arg0[1] instanceof int[]) == 0) {
            // goto LABEL_34;
        }
        if (arg0.length <= 3) {
            // goto LABEL_3;
        }
        if (Integer.class == 0) {
            // goto LABEL_74;
        }
        v20 = arg0[3] instanceof Integer;
        if (v20 == 0) {
            // label LABEL_32:
            // label LABEL_33:
            // goto LABEL_72;
        }
        if (Integer.class == 0) {
            // goto LABEL_74;
        }
        if (self.intValue == 0) {
            // goto LABEL_74;
        }
        if (arg0[3] == 0) {
            // goto LABEL_71;
        }
        v23 = arg0[3].intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_74;
        }
        if (arg0.length <= 2) {
            // goto LABEL_3;
        }
        if ((arg0[2] instanceof Integer) == 0) {
            // label LABEL_34:
            // goto LABEL_33;
        }
        if (arg0[2] == 0) {
            // label LABEL_71:
            // label LABEL_72:
            // goto LABEL_74;
        }
        v25 = arg0[2].intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_74;
        }
        if (N9.class == 0) {
            // goto LABEL_74;
        }
        if (N9.a == 0) {
            // goto LABEL_74;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_74;
        }
        v110 = v25 + v23;
        if (v25 >= (v25 + v23)) {
            // goto LABEL_74;
        }
        v116 = v13 ^ N9.a;
        v30 = (int)v25;
        while (1) {
            v109 = 0;
            if (arg0[0] == 0) {
                break;
            }
            v37 = arg0[0].length;
            if ((v25 < 0) || (v37 <= ((int)v30))) {
                // label LABEL_51:
                // goto LABEL_53;
            }
            v38 = GetPrimitiveArrayCritical(arg0[0], 0);
            v39 = *(v38 + (4 * v30));
            ReleasePrimitiveArrayCritical(arg0[0], v38, 2);
            if (arg0[1] == 0) {
                break;
            }
            v40 = arg0[1].length;
            if (v40 == (-1)) {
            } else {
                if (v40 == 0) {
                    v43 = env;
                    if (ArithmeticException.class == 0) {
                        // goto LABEL_56;
                    }
                    NativeSupport.raw(a1, ArithmeticException.class, "/ by zero");
                    if (NativeSupport.hasException()) {
                        // goto LABEL_55;
                    }
                }
                v44 = ((int)v30) % v40;
            }
            if (v44 >= arg0[1].length) {
                // goto LABEL_51;
            }
            v45 = GetPrimitiveArrayCritical(arg0[1], 0);
            v46 = *(v45 + (4 * ((int)v44)));
            ReleasePrimitiveArrayCritical(arg0[1], v45, 2);
            if (arg0[0].length <= ((int)v30)) {
                // goto LABEL_51;
            }
            v111 = (int)(v39 ^ v46);
            NativeSupport.setIntArrayRegion(arg0[0], (int)v30, 1, v111);
            if (((int)v109) >= 0xFF) {
            } else {
                v35 = v109 + 1;
            }
            ++v30;
            if (v110 <= ((int)v30)) {
                // goto LABEL_74;
            }
        }
        // label LABEL_53:
        v43 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_55:
        v51 = NativeSupport.exceptionOccurred();
        // goto LABEL_57;
        // label LABEL_56:
        v51 = NativeSupport.raw(a1);
        // label LABEL_57:
        v54 = env;
        if (IllegalArgumentException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_78;
        }
        if ((NativeSupport.raw(a1, v51, IllegalArgumentException.class)) == 0) {
            // label LABEL_78:
            Throw(v51);
            // goto LABEL_74;
        }
        if (((int)(NativeSupport.raw(73778, v108))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_74;
            }
            if (lookup == 0) {
                // goto LABEL_74;
            }
            v69 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_74;
            }
            // goto LABEL_74;
            if (Class.class == 0) {
                // goto LABEL_74;
            }
            v71 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_74;
            }
            v71[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_74;
            }
            v71[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_74;
            }
            v71[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_74;
            }
            v78 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_74;
            }
            // goto LABEL_74;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_74;
            }
            if (self.findStatic == 0) {
                // goto LABEL_74;
            }
            v69.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_74;
            }
            // goto LABEL_74;
            if (Class.class == 0) {
                // goto LABEL_74;
            }
            v83 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_74;
            }
            v86 = env;
            NativeSupport.raw(a1, v83, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_74;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_74;
            }
            v83[1] = Long.TYPE;
            v83[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_74;
            }
            v95 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_74;
            }
            if (Object.class == 0) {
                // goto LABEL_74;
            }
            v97 = new Object[3];
            v97[0] = v69;
            v97[1] = "\u00f3";
            v97[2] = v95;
            if (InternalUtil.class == 0) {
                // goto LABEL_74;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_74;
            }
            v108 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_74;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_74;
            }
            v108 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_74;
            }
            v103 = NewGlobalRef(v108);
            v108 = sub_46EF4360ED20(a1, 73778, v103);
        }
        v56 = new Object[3];
        v56[0] = v51;
        v61 = Long.valueOf();
        v56[1] = v61;
        v62 = Long.valueOf();
        v56[2] = v62;
        v66 = InternalUtil.invokeSpread();
        if (v66 != 0) {
            Throw(v66);
            // goto LABEL_74;
        }
        // goto LABEL_71;
        // label LABEL_74:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3d12c8c0  (()I)
    // lift confidence: high
    public int length() {
        if (self.h != 0) {
        }
            return self.h.length;
    }

    // native EA: 0x46ef3d12ca10  ((I)C)
    // lift confidence: low
    public char charAt(int arg0) {
            long v9;
            int v17;
            long v21;

        if (self.h == 0) {
            // goto LABEL_32;
        }
        if ((arg0 < 0) || (self.h.length <= arg0)) {
            // label LABEL_33:
            // label LABEL_34:
            return 0;
        }
        v9 = GetPrimitiveArrayCritical(self.h, 0);
        ReleasePrimitiveArrayCritical(self.h, v9, 2);
        if (self.Z == 0) {
            // goto LABEL_32;
        }
        if (self.Z.length == (-1)) {
            // label LABEL_29:
            if (self.Z != 0) {
                if (0 < self.Z.length) {
                    v21 = GetPrimitiveArrayCritical(self.Z, 0);
                    ReleasePrimitiveArrayCritical(self.Z, v21, 2);
                    return 0;
                }
                // goto LABEL_33;
            }
            // label LABEL_32:
            // goto LABEL_34;
        }
        v17 = arg0 % self.Z.length;
        // goto LABEL_29;
    }

    // native EA: 0x46ef3d12cde0  ((Ljava/lang/Object;)Z)
    // lift confidence: low
    public boolean equals(Object arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v24;
            long v26;
            long v33;
            long v38;
            long v44;
            long v47;
            long v49;
            long v55;
            byte v57;
            int v62;
            int v63;
            long v71;
            long v73;
            long v75;
            long v80;
            long v81;
            long v85;
            long v87;
            long v89;
            long v96;
            long v101;
            long v110;
            long v112;
            long v118;
            long v124;
            long v125;
            long v127;
            long v129;
            long v130;
            long v136;
            long v137;
            long v141;
            long v143;
            long v144;
            long v147;
            long v154;
            long v156;
            long v162;
            long v163;
            long v168;
            long v170;
            long v173;
            long v174;
            long v177;
            long v182;
            long v183;
            long v187;
            long v189;
            long v191;
            long v198;
            long v203;
            long v212;
            long v214;
            long v220;
            long v222;
            long v224;
            long v227;
            long v231;
            long v232;
            long v235;
            long v236;
            long v242;
            long v243;
            long v247;
            long v249;
            long v250;
            byte v253;
            long v255;
            long v256;
            long v258;
            long v260;
            long v267;
            long v269;
            long v275;
            long v276;
            long v281;
            long v283;
            long v286;
            long v287;
            long v290;
            long v291;
            long v297;
            long v298;
            long v302;
            long v304;
            long v305;
            long v308;
            long v313;
            long v314;
            long v318;
            long v320;
            long v322;
            long v329;
            long v334;
            long v343;
            long v345;
            long v351;
            long v354;
            long v355;
            long v358;
            long v362;
            long v364;
            long v370;
            long v371;
            long v376;
            long v378;
            long v381;
            long v382;
            long v384;
            long v390;
            long v394;
            long v396;
            long v398;
            long v404;
            long v407;
            long v413;
            long v418;
            long v421;
            long v424;
            long v427;
            long v428;
            long v430;
            long v438;

        if (N9.class == 0) {
            // goto LABEL_4;
        }
        if (N9.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v9 = N9.a ^ 0x2F1F0F04406C;
        if (((int)(NativeSupport.raw(73781, v430))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v24 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v26 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v26[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v26[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v26[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v33 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v438 = v24.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v38 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v44 = GetStaticObjectField(Long.class);
            v38[0] = v44;
            v38[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v47 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v49 = new Object[3];
            v49[0] = v24;
            v49[1] = "\u00f3";
            v49[2] = v47;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v430 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v430 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v55 = NewGlobalRef(v430);
            v430 = sub_46EF4360ED20(a1, 73781, v55);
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
        if (v21 == 0) {
            // label LABEL_48:
            if (N9.class == 0) {
                v71 = NativeSupport.exceptionOccurred();
                v73 = env;
                if (IllegalArgumentException.class != 0) {
                    if ((NativeSupport.raw(a1, v71, IllegalArgumentException.class)) != 0) {
                        if (((int)(NativeSupport.raw(73786, v430))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            if (lookup == 0) {
                                // goto LABEL_4;
                            }
                            v87 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (Class.class == 0) {
                                // goto LABEL_4;
                            }
                            v89 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_4;
                            }
                            v89[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_4;
                            }
                            v89[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v89[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_4;
                            }
                            v96 = MethodType.methodType();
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
                            v87.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (Class.class == 0) {
                                // goto LABEL_4;
                            }
                            v101 = new Class[3];
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v101[0] = Object.class;
                            if (Long.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_4;
                            }
                            v101[1] = Long.TYPE;
                            v101[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v110 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v112 = new Object[3];
                            v112[0] = v87;
                            v112[1] = "\u00f3";
                            v112[2] = v110;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_4;
                            }
                            v430 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_4;
                            }
                            v430 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v118 = NewGlobalRef(v430);
                            v430 = sub_46EF4360ED20(a1, 73786, v118);
                        }
                        v75 = new Object[3];
                        v75[0] = v71;
                        v80 = Long.valueOf();
                        v75[1] = v80;
                        v81 = Long.valueOf();
                        v75[2] = v81;
                        v85 = InternalUtil.invokeSpread();
                        if (v85 != 0) {
                            // label LABEL_101:
                            Throw();
                            // goto LABEL_4;
                        }
                        // label LABEL_140:
                        // goto LABEL_4;
                        // goto LABEL_4;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                // goto LABEL_109;
            }
            if (v85 == 0) {
                v427 = 0;
                if (v21 == 0) {
                    // goto LABEL_105;
                }
                // goto LABEL_104;
            }
            v57 = v427 instanceof N9;
            v427 = v57 != 0;
            if (v21 == 0) {
                // goto LABEL_105;
            }
            if (v57 == 0) {
                // label LABEL_104:
                v427 = 0;
                // label LABEL_105:
                if (0 != 0) {
                    PopLocalFrame(0);
                }
                return false;
            }
            if (N9.class == 0) {
                // goto LABEL_4;
            }
            if ((arg0 instanceof N9) == 0) {
                // goto LABEL_139;
            }
            if (arg0 == 0) {
                v124 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_166;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // label LABEL_143:
                    v125 = NativeSupport.exceptionOccurred();
                    // label LABEL_144:
                    v127 = env;
                    if (IllegalArgumentException.class == 0) {
                        // goto LABEL_376;
                    }
                    if ((NativeSupport.raw(a1, v125, IllegalArgumentException.class)) == 0) {
                        // goto LABEL_109;
                    }
                    // goto LABEL_146;
                }
            }
            if (N9.class == 0) {
                // goto LABEL_143;
            }
            if (self.h == 0) {
                // goto LABEL_143;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_143;
            }
            if (arg0.h != 0) {
                v427 = jni_558(a1);
                // goto LABEL_60;
                v222 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_239;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_60:
                if (N9.class == 0) {
                    // goto LABEL_238;
                }
                if (self.h == 0) {
                    // goto LABEL_238;
                }
                if (self.h != 0) {
                    v428 = jni_558(a1);
                    if (((int)v427) == ((int)v428)) {
                        while (1) {
                            v427 = 0;
                            if (self == 0) {
                                if (NullPointerException.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                            }
                            if (N9.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self.h == 0) {
                                // goto LABEL_4;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (self.h == 0) {
                                // goto LABEL_246;
                            }
                            v428 = jni_558(a1);
                            if (((int)v427) >= ((int)v428)) {
                                v427 = 1;
                                // label LABEL_248:
                                if (0 != 0) {
                                    // goto LABEL_20;
                                }
                                return false;
                            }
                            v428 = 0;
                            if (N9.class == 0) {
                                // goto LABEL_252;
                            }
                            if (self.charAt == 0) {
                                // goto LABEL_252;
                            }
                            if (arg0 == 0) {
                                break;
                            }
                            v427 = arg0.charAt(v428);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_252;
                            }
                            if (v21 == 0) {
                                // goto LABEL_248;
                            }
                            if (N9.class == 0) {
                                // goto LABEL_271;
                            }
                            if (self.charAt == 0) {
                                // goto LABEL_271;
                            }
                            if (self == 0) {
                                v249 = env;
                                if (NullPointerException.class != 0) {
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    // label LABEL_271:
                                    v250 = NativeSupport.exceptionOccurred();
                                } else {
                                    v250 = NativeSupport.raw(a1);
                                }
                                v224 = env;
                                if (IllegalArgumentException.class == 0) {
                                    // goto LABEL_275;
                                }
                                if ((NativeSupport.raw(a1, v250, IllegalArgumentException.class)) == 0) {
                                    v253 = v250 instanceof IllegalArgumentException;
                                    // label LABEL_332:
                                    if (v253 == 0) {
                                        // goto LABEL_109;
                                    }
                                    // label LABEL_333:
                                    // label LABEL_334:
                                    if (((int)(NativeSupport.raw(73793, v430))) == 0) {
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (lookup == 0) {
                                            // goto LABEL_4;
                                        }
                                        v320 = Object.lookup();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        // goto LABEL_4;
                                        if (Class.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v322 = new Class[3];
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v322[0] = MethodHandles.Lookup.class;
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v322[1] = String.class;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v322[2] = MethodType.class;
                                        if (MethodType.methodType == 0) {
                                            // goto LABEL_4;
                                        }
                                        v329 = MethodType.methodType();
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
                                        v320.findStatic();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        // goto LABEL_4;
                                        if (Class.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v334 = new Class[3];
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v334[0] = Object.class;
                                        if (Long.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (Long.TYPE == 0) {
                                            // goto LABEL_4;
                                        }
                                        v334[1] = Long.TYPE;
                                        v334[2] = Long.TYPE;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v343 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v345 = new Object[3];
                                        v345[0] = v320;
                                        v345[1] = "\u00f3";
                                        v345[2] = v343;
                                        if (InternalUtil.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (InternalUtil.invokeMethodHandle == 0) {
                                            // goto LABEL_4;
                                        }
                                        v430 = InternalUtil.invokeMethodHandle();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (InternalUtil.spreadOf == 0) {
                                            // goto LABEL_4;
                                        }
                                        v430 = InternalUtil.spreadOf();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v351 = NewGlobalRef(v430);
                                        v430 = sub_46EF4360ED20(a1, 73793, v351);
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v308 = new Object[3];
                                    v308[0] = v250;
                                    if (Long.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (Long.valueOf == 0) {
                                        // goto LABEL_4;
                                    }
                                    v313 = Long.valueOf();
                                    v308[1] = v313;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v314 = Long.valueOf();
                                    v308[2] = v314;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (InternalUtil.invokeSpread == 0) {
                                        // goto LABEL_4;
                                    }
                                    v318 = InternalUtil.invokeSpread();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    // goto LABEL_200;
                                }
                                // label LABEL_311:
                                // label LABEL_312:
                                if (((int)(NativeSupport.raw(73791, v430))) != 0) {
                                    // label LABEL_313:
                                    v290 = env;
                                    if (Object.class == 0) {
                                        v71 = NativeSupport.raw(a1);
                                        v127 = env;
                                        if (IllegalArgumentException.class == 0) {
                                            // goto LABEL_376;
                                        }
                                        if ((NativeSupport.raw(a1, v71, IllegalArgumentException.class)) == 0) {
                                            // goto LABEL_109;
                                        }
                                        // goto LABEL_333;
                                    }
                                    v291 = NativeSupport.raw(a1, 3, Object.class, 0);
                                    v291[0] = v250;
                                    v297 = Long.valueOf();
                                    v291[1] = v297;
                                    v298 = Long.valueOf();
                                    v291[2] = v298;
                                    v302 = InternalUtil.invokeSpread();
                                    if (v302 != 0) {
                                        Throw();
                                        // goto LABEL_329;
                                    }
                                    v394 = env;
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    // goto LABEL_329;
                                    v305 = NativeSupport.raw(a1);
                                    // label LABEL_330:
                                    v127 = env;
                                    if (IllegalArgumentException.class == 0) {
                                        // goto LABEL_376;
                                    }
                                    v253 = NativeSupport.raw(a1, v305, IllegalArgumentException.class);
                                    // goto LABEL_332;
                                    // label LABEL_329:
                                    v305 = NativeSupport.exceptionOccurred();
                                    // goto LABEL_330;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_329;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_329;
                                }
                                v304 = Object.lookup();
                                // goto LABEL_329;
                                v354 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_398;
                                }
                                v355 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v354 = env;
                                // label LABEL_398:
                                v305 = NativeSupport.raw(a1);
                                // goto LABEL_330;
                                NativeSupport.raw(a1, v355, 2, v358);
                                if (methodType == 0) {
                                    // goto LABEL_329;
                                }
                                v362 = Object.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_329;
                                }
                                // goto LABEL_329;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_329;
                                }
                                v364 = env;
                                if (self.findStatic == 0) {
                                    v305 = NativeSupport.raw(a1);
                                    // goto LABEL_330;
                                }
                                v424 = NativeSupport.raw(a1, aBxes);
                                v304.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_329;
                                }
                                if (IllegalArgumentException.class == 0) {
                                    // goto LABEL_397;
                                }
                                v370 = env;
                                v371 = NativeSupport.raw(a1, 3, Class.class, 0, v424, v362);
                                v370 = env;
                                NativeSupport.raw(a1, v371, 0, Object.class);
                                if (Long.class == 0) {
                                    // goto LABEL_396;
                                }
                                v376 = env;
                                if (Long.TYPE == 0) {
                                    v382 = NativeSupport.raw(a1);
                                    // goto LABEL_428;
                                }
                                v378 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                v371[1] = v378;
                                v371[2] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_396;
                                }
                                v381 = Object.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_396;
                                }
                                v370 = env;
                                v398 = NativeSupport.raw(a1, 3, Object.class, 0, v371);
                                v398[0] = v304;
                                v398[1] = "\u00f3";
                                v398[2] = v381;
                                v430 = InternalUtil.invokeMethodHandle();
                                v430 = InternalUtil.spreadOf();
                                v404 = NewGlobalRef(v430);
                                v430 = sub_46EF4360ED20(a1, 73791, v404);
                                // goto LABEL_313;
                                // label LABEL_396:
                                v382 = NativeSupport.exceptionOccurred();
                                // label LABEL_428:
                                if ((v382 instanceof IllegalArgumentException) == 0) {
                                    // goto LABEL_440;
                                }
                                // goto LABEL_334;
                                v382 = NativeSupport.raw(a1);
                                // goto LABEL_428;
                            }
                            v428 = 0xCE79F92D8F5CFF98.charAt(v9);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_271;
                            }
                            if (((int)v382) != ((int)v428)) {
                                v427 = 0;
                                if (0 != 0) {
                                    // goto LABEL_20;
                                }
                                return false;
                            }
                            if (0 >= 0xFF) {
                            } else {
                                ++v63;
                            }
                            v62 = 0 + 1;
                        }
                        v231 = env;
                        if (NullPointerException.class != 0) {
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // label LABEL_252:
                            v232 = NativeSupport.exceptionOccurred();
                        } else {
                            v232 = NativeSupport.raw(a1);
                        }
                        v127 = env;
                        if (IllegalArgumentException.class == 0) {
                            // goto LABEL_376;
                        }
                        if ((NativeSupport.raw(a1, v232, IllegalArgumentException.class)) != 0) {
                            if (((int)(NativeSupport.raw(73790, v430))) != 0) {
                                // goto LABEL_256;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_282;
                            }
                            if (lookup == 0) {
                                // goto LABEL_282;
                            }
                            v255 = Object.lookup();
                            // goto LABEL_282;
                            v235 = env;
                            if (Class.class == 0) {
                                // goto LABEL_308;
                            }
                            v260 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v235 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_308;
                            }
                            NativeSupport.raw(a1, v260, 0, MethodHandles.Lookup.class);
                            v235 = env;
                            if (String.class == 0) {
                                // goto LABEL_308;
                            }
                            NativeSupport.raw(a1, v260, 1, String.class);
                            v235 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_308;
                            }
                            NativeSupport.raw(a1, v260, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_282;
                            }
                            v267 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_282;
                            }
                            // goto LABEL_282;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_282;
                            }
                            v269 = env;
                            if (self.findStatic == 0) {
                                v256 = NativeSupport.raw(a1);
                                // goto LABEL_309;
                            }
                            v421 = NativeSupport.raw(a1, aBxes);
                            v255.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_282;
                            }
                            if (IllegalArgumentException.class == 0) {
                                // goto LABEL_397;
                            }
                            v275 = env;
                            v276 = NativeSupport.raw(a1, 3, Class.class, 0, v421, v267);
                            v275 = env;
                            NativeSupport.raw(a1, v276, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_307;
                            }
                            v281 = env;
                            if (Long.TYPE == 0) {
                                v287 = NativeSupport.raw(a1);
                                // goto LABEL_438;
                            }
                            v283 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v276[1] = v283;
                            v276[2] = Long.TYPE;
                            // label LABEL_307:
                            // label LABEL_438:
                            if ((v287 instanceof IllegalArgumentException) == 0) {
                                // goto LABEL_440;
                            }
                            // goto LABEL_312;
                            v275 = env;
                            v407 = NativeSupport.raw(a1, 3, Object.class, 0, v276);
                            v407[0] = v255;
                            v407[1] = "\u00f3";
                            v407[2] = v286;
                            v430 = InternalUtil.invokeMethodHandle();
                            v430 = InternalUtil.spreadOf();
                            v413 = NewGlobalRef(v430);
                            v430 = sub_46EF4360ED20(a1, 73790, v413);
                            // label LABEL_256:
                            v235 = env;
                            v236 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v236[0] = v287;
                            if (Long.class == 0) {
                                // goto LABEL_282;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_282;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_282;
                            }
                            v242 = Long.valueOf();
                            v236[1] = v242;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_282;
                            }
                            v243 = Long.valueOf();
                            v236[2] = v243;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_282;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_282;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_282;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_282;
                            }
                            v247 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_282;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_282;
                            }
                            if (v247 != 0) {
                                Throw();
                                // label LABEL_282:
                                v256 = NativeSupport.exceptionOccurred();
                                // goto LABEL_309;
                            }
                            v396 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_282;
                            v256 = NativeSupport.raw(a1);
                            // label LABEL_309:
                            v127 = env;
                            if (IllegalArgumentException.class == 0) {
                                // goto LABEL_376;
                            }
                            if ((NativeSupport.raw(a1, v256, IllegalArgumentException.class)) == 0) {
                                // goto LABEL_109;
                            }
                            // goto LABEL_311;
                            // label LABEL_308:
                            v256 = NativeSupport.raw(a1);
                            // goto LABEL_309;
                            // goto LABEL_307;
                            v287 = NativeSupport.raw(a1);
                            // goto LABEL_438;
                        }
                        // goto LABEL_109;
                    }
                    // goto LABEL_104;
                }
                v222 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_238:
                v227 = NativeSupport.exceptionOccurred();
                // goto LABEL_240;
                // label LABEL_239:
                v227 = NativeSupport.raw(a1);
                // label LABEL_240:
                v224 = env;
                if ((NativeSupport.raw(a1, v227, IllegalArgumentException.class)) == 0) {
                    if ((v227 instanceof IllegalArgumentException) == 0) {
                        // goto LABEL_109;
                    }
                    // goto LABEL_189;
                }
                // goto LABEL_146;
                // label LABEL_275:
                NativeSupport.raw(a1);
                // label LABEL_276:
                // goto LABEL_109;
                v71 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (IllegalArgumentException.class == 0) {
                    // goto LABEL_275;
                }
                if ((NativeSupport.raw(a1, v71, IllegalArgumentException.class)) != 0) {
                    // label LABEL_146:
                    if (((int)(NativeSupport.raw(73787, v430))) != 0) {
                        // goto LABEL_147;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_163;
                    }
                    if (lookup == 0) {
                        // goto LABEL_163;
                    }
                    v143 = Object.lookup();
                    // goto LABEL_163;
                    v129 = env;
                    if (Class.class == 0) {
                        // goto LABEL_186;
                    }
                    v147 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v129 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_186;
                    }
                    NativeSupport.raw(a1, v147, 0, MethodHandles.Lookup.class);
                    v129 = env;
                    if (String.class == 0) {
                        // goto LABEL_186;
                    }
                    NativeSupport.raw(a1, v147, 1, String.class);
                    v129 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_186;
                    }
                    NativeSupport.raw(a1, v147, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_163;
                    }
                    v154 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_163;
                    }
                    // goto LABEL_163;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_163;
                    }
                    v156 = env;
                    if (self.findStatic == 0) {
                        v144 = NativeSupport.raw(a1);
                        // goto LABEL_187;
                    }
                    v418 = NativeSupport.raw(a1, aBxes);
                    v143.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_163;
                    }
                    v162 = env;
                    v163 = NativeSupport.raw(a1, 3, Class.class, 0, v418, v154);
                    v162 = env;
                    NativeSupport.raw(a1, v163, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_185;
                    }
                    v168 = env;
                    if (Long.TYPE == 0) {
                        v174 = NativeSupport.raw(a1);
                        // goto LABEL_408;
                    }
                    v170 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v163[1] = v170;
                    v163[2] = Long.TYPE;
                    // label LABEL_185:
                    // label LABEL_408:
                    if ((v174 instanceof IllegalArgumentException) == 0) {
                        // label LABEL_440:
                        Throw(v174);
                        // goto LABEL_4;
                    }
                    // goto LABEL_190;
                    v162 = env;
                    v384 = NativeSupport.raw(a1, 3, Object.class, 0, v163);
                    v384[0] = v143;
                    v384[1] = "\u00f3";
                    v384[2] = v173;
                    v430 = InternalUtil.invokeMethodHandle();
                    v430 = InternalUtil.spreadOf();
                    v390 = NewGlobalRef(v430);
                    v430 = sub_46EF4360ED20(a1, 73787, v390);
                    // label LABEL_147:
                    v129 = env;
                    v130 = NativeSupport.raw(a1, 3, Object.class, 0, v11);
                    v130[0] = v174;
                    if (Long.class == 0) {
                        // goto LABEL_163;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_163;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_163;
                    }
                    v136 = Long.valueOf();
                    v130[1] = v136;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_163;
                    }
                    v137 = Long.valueOf();
                    v130[2] = v137;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_163;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_163;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_163;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_163;
                    }
                    v141 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_163;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_163;
                    }
                    if (v141 != 0) {
                        Throw();
                        // label LABEL_163:
                        v144 = NativeSupport.exceptionOccurred();
                        // goto LABEL_187;
                    }
                    v258 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_163;
                    v144 = NativeSupport.raw(a1);
                    // label LABEL_187:
                    v127 = env;
                    if ((NativeSupport.raw(a1, v144, IllegalArgumentException.class)) == 0) {
                        // goto LABEL_109;
                    }
                    // goto LABEL_189;
                    // label LABEL_376:
                    NativeSupport.raw(a1);
                    // goto LABEL_109;
                    // label LABEL_186:
                    v144 = NativeSupport.raw(a1);
                    // goto LABEL_187;
                    // goto LABEL_185;
                    v174 = NativeSupport.raw(a1);
                    // goto LABEL_408;
                    // label LABEL_397:
                    v71 = NativeSupport.exceptionOccurred();
                    // goto LABEL_276;
                }
                if ((v71 instanceof IllegalArgumentException) != 0) {
                    // label LABEL_189:
                    // label LABEL_190:
                    if (((int)(NativeSupport.raw(73789, v430))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        if (lookup == 0) {
                            // goto LABEL_4;
                        }
                        v189 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v191 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_4;
                        }
                        v191[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        v191[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v191[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_4;
                        }
                        v198 = MethodType.methodType();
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
                        v189.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v203 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v203[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_4;
                        }
                        v203[1] = Long.TYPE;
                        v203[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v212 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v214 = new Object[3];
                        v214[0] = v189;
                        v214[1] = "\u00f3";
                        v214[2] = v212;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_4;
                        }
                        v430 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_4;
                        }
                        v430 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v220 = NewGlobalRef(v430);
                        v430 = sub_46EF4360ED20(a1, 73789, v220);
                    }
                    v177 = new Object[3];
                    v177[0] = v71;
                    v182 = Long.valueOf();
                    v177[1] = v182;
                    v183 = Long.valueOf();
                    v177[2] = v183;
                    v187 = InternalUtil.invokeSpread();
                    // label LABEL_200:
                    if (v187 != 0) {
                        // goto LABEL_101;
                    }
                    // label LABEL_246:
                    // label LABEL_139:
                    if (NullPointerException.class == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_140;
                    // label LABEL_4:
                    if (0 != 0) {
                        PopLocalFrame(0);
                    }
                    return false;
                }
                // label LABEL_109:
                Throw(v71);
                // goto LABEL_4;
            }
            v124 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_143;
            // label LABEL_166:
            v125 = NativeSupport.raw(a1);
            // goto LABEL_144;
        }
        if (arg0 != self) {
            // goto LABEL_48;
        }
        v427 = 1;
        if (0 != 0) {
            // label LABEL_20:
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3d131990  (()I)
    // lift confidence: low
    public int hashCode() {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            int v22;
            int v23;
            long v28;
            long v30;
            long v37;
            long v46;
            long v53;
            long v55;
            long v61;
            long v63;
            long v67;
            long v71;
            long v75;
            int v78;
            long v80;
            long v82;
            long v89;
            long v92;
            long v98;
            long v101;
            long v103;
            long v109;
            long v115;
            long v116;
            long v119;
            long v120;
            long v128;

        if (N9.class == 0) {
            // goto LABEL_4;
        }
        if (N9.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v8 = N9.a ^ 0x76381FCABBF;
        if (((int)(NativeSupport.raw(73783, v115))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v80 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v82 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v82[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v82[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v82[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v89 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v116 = v80.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v92 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v98 = GetStaticObjectField(Long.class);
            v92[0] = v98;
            v92[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v101 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v103 = new Object[3];
            v103[0] = v80;
            v103[1] = "\u00f3";
            v103[2] = v101;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v115 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v115 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v109 = NewGlobalRef(v115);
            v115 = sub_46EF4360ED20(env, 73783, v109);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v128 = N9.a ^ 0x4850FBFD30B94AF7;
        while (1) {
            v119 = 0;
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    break;
                }
                if (NativeSupport.hasException()) {
                    break;
                }
            }
            if (N9.class == 0) {
                break;
            }
            if (self.h == 0) {
                break;
            }
            if (NativeSupport.hasException()) {
                break;
            }
            if (self.h == 0) {
                // goto LABEL_103;
            }
            v120 = jni_558(env);
            if (((int)v119) >= ((int)v120)) {
                v119 = 0;
                // label LABEL_106:
                if (0 != 0) {
                    PopLocalFrame(0);
                }
                return 0;
            }
            v119 = 14959;
            if (((int)(NativeSupport.raw(73784, v115))) == 0) {
                if (Object.class == 0) {
                    break;
                }
                if (lookup == 0) {
                    break;
                }
                v28 = Object.lookup();
                if (NativeSupport.hasException()) {
                    break;
                }
                break;
                if (Class.class == 0) {
                    break;
                }
                v30 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    break;
                }
                v30[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    break;
                }
                v30[1] = String.class;
                if (MethodType.class == 0) {
                    break;
                }
                v30[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    break;
                }
                v37 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    break;
                }
                break;
                if (MethodHandles.Lookup.class == 0) {
                    break;
                }
                if (self.findStatic == 0) {
                    break;
                }
                v28.findStatic();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (Integer.class == 0) {
                    break;
                }
                if (Integer.TYPE == 0) {
                    break;
                }
                if (Class.class == 0) {
                    break;
                }
                v46 = new Class[2];
                v46[0] = Integer.TYPE;
                if (Long.class == 0) {
                    break;
                }
                if (Long.TYPE == 0) {
                    break;
                }
                v46[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    break;
                }
                v53 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (Object.class == 0) {
                    break;
                }
                v55 = new Object[3];
                v55[0] = v28;
                v55[1] = "f";
                v55[2] = v53;
                if (InternalUtil.class == 0) {
                    break;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    break;
                }
                v115 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (InternalUtil.spreadOf == 0) {
                    break;
                }
                v115 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    break;
                }
                v61 = NewGlobalRef(v115);
                v115 = sub_46EF4360ED20(env, 73784, v61);
            }
            if (Object.class == 0) {
                break;
            }
            v63 = new Object[2];
            if (Integer.class == 0) {
                break;
            }
            if (Integer.valueOf == 0) {
                break;
            }
            v67 = Integer.valueOf();
            v63[0] = v67;
            if (NativeSupport.hasException()) {
                break;
            }
            if (Long.class == 0) {
                break;
            }
            if (Long.valueOf == 0) {
                break;
            }
            v71 = Long.valueOf();
            v63[1] = v71;
            if (NativeSupport.hasException()) {
                break;
            }
            if (InternalUtil.class == 0) {
                break;
            }
            if (InternalUtil.invokeSpread == 0) {
                break;
            }
            v75 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                break;
            }
            if (Integer.class == 0) {
                break;
            }
            if (self.intValue == 0) {
                break;
            }
            v119 = v75.intValue();
            if (NativeSupport.hasException()) {
                break;
            }
            v119 = v119 * 0;
            if (v20 == 0) {
                // goto LABEL_106;
            }
            if (N9.class == 0) {
                break;
            }
            if (self.charAt == 0) {
                break;
            }
            if (self == 0) {
                // label LABEL_103:
                break;
            }
            v120 = self.charAt(0);
            if (NativeSupport.hasException()) {
                break;
            }
            v22 = v119 + v120;
            if (0 >= 0xFF) {
            } else {
                v78 = 0 + 1;
            }
            v23 = 0 + 1;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3d132f10  (()Ljava/lang/String;)
    // lift confidence: low
    public String toString() {
            long v8;
            long v15;
            long v17;
            long v24;
            long v25;
            long v34;
            long v35;
            long v41;
            long v43;
            long v51;
            long v53;
            long v58;
            long v59;
            long v63;
            long v70;
            long v72;
            long v79;
            long v81;
            long v85;
            long v86;
            long v91;
            long v95;
            long v97;
            long v103;
            long v104;
            Object[] v107 = new Object[8];
            long v108;

        v8 = N9.a ^ 0x5F1FDCA77E8F;
        if (self == 0) {
        }
        if (self.h == 0) {
            // goto LABEL_35;
        }
        v15 = Arrays.copyOf(self.h, jni_558(a1));
        if (self == 0) {
            v24 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_77;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_28:
                v25 = NativeSupport.exceptionOccurred();
                // label LABEL_29:
                // goto LABEL_30;
            }
        }
        if (N9.class == 0) {
            // goto LABEL_28;
        }
        if (self.Z == 0) {
            // goto LABEL_28;
        }
        if (NativeSupport.hasException()) {
            // label LABEL_18:
            v17 = NativeSupport.exceptionOccurred();
            // label LABEL_19:
            // label LABEL_30:
            Arrays.fill(v15, 0);
            if (v17 != 0) {
                Throw(v17);
                return null;
            }
            // label LABEL_35:
            return null;
            return null;
        }
        if (v15 != 0) {
            if (Object.class == 0) {
                // goto LABEL_28;
            }
            // goto LABEL_28;
            if (Long.class == 0) {
                // goto LABEL_28;
            }
            v34 = env;
            if (Long.valueOf == 0) {
                // goto LABEL_74;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_18;
            }
            v35 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+6);
            v8[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_18;
            }
            if (Integer.class == 0) {
                // goto LABEL_28;
            }
            v34 = env;
            if (Integer.valueOf == 0) {
                // label LABEL_74:
                v25 = NativeSupport.raw(a1);
                // goto LABEL_29;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_18;
            }
            v41 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, stack+5);
            if (v15.length != 0) {
                v15.length[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_18;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_18;
                }
                v43 = Integer.valueOf(0);
                if (0 != 0) {
                    0[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_18;
                    }
                    if (0 != 0) {
                        0[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_18;
                        }
                        if (v17 != 0) {
                            v17[0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_18;
                            }
                            if (N9.class == 0) {
                                // goto LABEL_18;
                            }
                            v51 = env;
                            if (N9.P == 0) {
                                // goto LABEL_107;
                            }
                            NativeSupport.raw(a1, N9.class, N9.P, stack);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_18;
                            }
                            if (((int)(NativeSupport.raw(73788, v108))) != 0) {
                                // goto LABEL_60;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_18;
                            }
                            if (lookup == 0) {
                                // goto LABEL_18;
                            }
                            v70 = Object.lookup();
                            // goto LABEL_18;
                            v51 = env;
                            if (Class.class == 0) {
                                // goto LABEL_107;
                            }
                            v72 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v51 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_107;
                            }
                            NativeSupport.raw(a1, v72, 0, MethodHandles.Lookup.class);
                            v51 = env;
                            if (String.class == 0) {
                                // goto LABEL_107;
                            }
                            NativeSupport.raw(a1, v72, 1, String.class);
                            v51 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_107;
                            }
                            NativeSupport.raw(a1, v72, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_18;
                            }
                            v79 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_18;
                            }
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_18;
                            }
                            v81 = env;
                            if (self.findStatic == 0) {
                                v17 = NativeSupport.raw(a1);
                                // goto LABEL_19;
                            }
                            v104 = NativeSupport.raw(a1, aBxes);
                            v70.findStatic();
                            // goto LABEL_18;
                            v51 = env;
                            // label LABEL_107:
                            v17 = NativeSupport.raw(a1);
                            // goto LABEL_19;
                            NativeSupport.raw(a1, v85, 0, v86);
                            if (Long.class == 0) {
                                // goto LABEL_18;
                            }
                            v24 = env;
                            v91 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v85[1] = v91;
                            v85[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_18;
                            }
                            v95 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_18;
                            }
                            v51 = env;
                            v97 = NativeSupport.raw(a1, 3, Object.class, 0, v85);
                            v97[0] = v70;
                            v97[1] = "\u00f3";
                            v97[2] = v95;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_18;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_18;
                            }
                            v108 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_18;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_18;
                            }
                            v108 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_18;
                            }
                            v103 = NewGlobalRef(v108);
                            v108 = sub_46EF4360ED20(a1, 73788, v103);
                            // label LABEL_60:
                            v51 = env;
                            v53 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v53[0] = v15;
                            v58 = Long.valueOf();
                            v53[1] = v58;
                            v59 = Long.valueOf();
                            v53[2] = v59;
                            v63 = InternalUtil.invokeSpread();
                            Arrays.fill(v15, 0);
                            return null;
                            // goto LABEL_18;
                            // goto LABEL_107;
                            // goto LABEL_107;
                            // label LABEL_79:
                            v17 = NativeSupport.raw(a1);
                            // goto LABEL_19;
                        }
                        v24 = env;
                        if (NullPointerException.class == 0) {
                            // goto LABEL_79;
                        }
                        // label LABEL_76:
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_18;
                    }
                    v24 = env;
                    // goto LABEL_76;
                    // goto LABEL_77;
                }
            }
        }
        v24 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_28;
        // label LABEL_77:
        v25 = NativeSupport.raw(a1);
        // goto LABEL_29;
    }

    // native EA: 0x46ef3d1342a0  ((II)Ljava/lang/CharSequence;)
    // lift confidence: low
    public CharSequence subSequence(int arg0, int arg1) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            int v24;
            long v25;
            long v27;
            long v37;
            long v38;
            long v43;
            long v44;
            long v50;
            long v51;
            long v55;
            long v57;
            long v59;
            long v65;
            long v66;
            long v71;
            long v72;
            long v75;
            long v78;
            long v83;
            long v87;
            long v93;
            long v96;
            long v98;
            long v104;
            int v109;
            int v115;
            int v123;
            long v126;
            int v129;
            long v135;
            long v137;
            long v139;
            long v146;
            long v154;
            long v159;
            long v162;
            long v164;
            long v170;
            long v171;
            long v173;
            long v175;
            long v177;
            long v184;
            long v192;
            long v198;
            long v201;
            long v203;
            long v209;
            long v212;
            long v214;
            long v219;
            long v220;
            long v224;
            long v226;
            long v228;
            long v235;
            long v240;
            long v243;
            long v252;
            long v254;
            long v260;
            Object[] v267 = new Object[4];
            long v278;
            long v283;
            long v284;
            long v285;
            long v286;
            long v287;
            long v288;
            long v289;

        if (N9.class == 0) {
            // goto LABEL_4;
        }
        if (N9.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v11 = N9.a ^ 0x553AAC502BD1;
        if (((int)(NativeSupport.raw(73792, v289))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v283 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v75 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v78 = env;
            NativeSupport.raw(a1, v75, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v75[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v75[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v83 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v283 = v283.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v87 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v93 = GetStaticObjectField(Long.class);
            v87[0] = v93;
            v87[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v96 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v98 = new Object[3];
            v98[0] = v283;
            v98[1] = "\u00f3";
            v98[2] = v96;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v289 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v289 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v104 = NewGlobalRef(v289);
            v289 = sub_46EF4360ED20(a1, 73792, v104);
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
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v286 = arg0;
        v24 = arg1 - arg0;
        v285 = arg1 - arg0;
        if ((arg1 - arg0) < 0) {
            sub_46EF43746ED0(stack, (int)v285);
            if (v267[3] >= 0x10) {
            }
            NativeSupport.raw(stack);
            // goto LABEL_4;
        }
        v25 = new int[(int)v24];
        if (v25 == 0) {
            // goto LABEL_4;
        }
        v284 = arg1 - arg0;
        v27 = new int[(int)v24];
        if (v27 == 0) {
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
        if (N9.class == 0) {
            // goto LABEL_4;
        }
        if (self.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v285 = arg0;
        v287 = 0;
        v288 = arg1 - arg0;
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
        return null;
        v284 = 0;
        v285 = arg1 - arg0;
        if (arg1 != arg0) {
            if (v24 >= 2) {
                v109 = arg1 - arg0;
            }
            while (1) {
                v283 = 0;
                v285 = 0;
                if (self == 0) {
                    if (NullPointerException.class == 0) {
                        // goto LABEL_4;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                }
                if (N9.class == 0) {
                    // goto LABEL_4;
                }
                if (self.Z == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v287 = arg0 + 0;
                if (self == 0) {
                    if (NullPointerException.class == 0) {
                        // goto LABEL_4;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (self.Z == 0) {
                    // goto LABEL_243;
                }
                v288 = jni_558(a1);
                if (((int)v288) == 0) {
                    if (ArithmeticException.class == 0) {
                        // goto LABEL_4;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                }
                v123 = v288 == (-1) ? 0 : ((int)v287) % v288;
                v287 = v123;
                if (self.Z == 0) {
                    // goto LABEL_243;
                }
                if ((((int)v287) >= self.Z.length) || (((int)v287) < 0)) {
                    // goto LABEL_132;
                }
                v126 = GetPrimitiveArrayCritical(self.Z, 0);
                v286 = *(v126 + (4 * ((int)v287)));
                ReleasePrimitiveArrayCritical(self.Z, v126, 2);
                if (v27 == 0) {
                    // goto LABEL_243;
                }
                if ((((int)v285) >= v27.length) || ((v285 & 0x80000000) != 0)) {
                    // label LABEL_132:
                    // goto LABEL_244;
                }
                NativeSupport.setIntArrayRegion(v27, (int)v285, 1, v286);
                if (v23 == 0) {
                    // goto LABEL_29;
                }
                if (((int)v283) >= 0xFF) {
                } else {
                    v129 = v283 + 1;
                }
                v284 = ++v115;
                v285 = v24;
                if (v109 == 0) {
                    // goto LABEL_29;
                }
            }
        }
        // label LABEL_29:
        v37 = env;
        if (N9.class == 0) {
            // goto LABEL_198;
        }
        v38 = NativeSupport.raw(a1, N9.class);
        if (v38 == 0) {
            // goto LABEL_136;
        }
        if (N9.class == 0) {
            // goto LABEL_136;
        }
        if (N9.class == 0) {
            // goto LABEL_136;
        }
        if (self. >= init>) {
            // goto LABEL_136;
        }
        if (v38 == 0) {
            v135 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_136;
            // goto LABEL_246;
        }
        super.<init>(v27);
        if (NativeSupport.hasException()) {
            // goto LABEL_136;
        }
        if (((int)(NativeSupport.raw(73794, v289))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_136;
            }
            if (lookup == 0) {
                // goto LABEL_136;
            }
            v137 = Object.lookup();
            // goto LABEL_136;
            v43 = env;
            if (Class.class == 0) {
                // goto LABEL_247;
            }
            v139 = NativeSupport.raw(a1, 3, Class.class, 0);
            v43 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_247;
            }
            NativeSupport.raw(a1, v139, 0, MethodHandles.Lookup.class);
            v43 = env;
            if (String.class == 0) {
                // goto LABEL_247;
            }
            NativeSupport.raw(a1, v139, 1, String.class);
            v43 = env;
            if (MethodType.class == 0) {
                // goto LABEL_247;
            }
            NativeSupport.raw(a1, v139, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_136;
            }
            v146 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_136;
            }
            // goto LABEL_136;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_136;
            }
            v37 = env;
            if (self.findStatic == 0) {
                // label LABEL_198:
                v72 = NativeSupport.raw(a1);
                // goto LABEL_199;
            }
            NativeSupport.raw(a1, aBxes);
            v137.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_136;
            }
            if (Boolean.class == 0) {
                // goto LABEL_136;
            }
            v135 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_246;
            }
            v283 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v43 = env;
            if (Class.class == 0) {
                // goto LABEL_247;
            }
            v154 = NativeSupport.raw(a1, 2, Class.class, 0);
            if (Long.class == 0) {
                // goto LABEL_136;
            }
            v135 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_246;
            }
            v159 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v154[0] = v159;
            v154[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_136;
            }
            v162 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_136;
            }
            v43 = env;
            if (Object.class == 0) {
                // goto LABEL_247;
            }
            v164 = NativeSupport.raw(a1, 3, Object.class, 0, v154, v146);
            v164[0] = v137;
            v164[1] = "\u00f3";
            v164[2] = v162;
            // label LABEL_136:
            v72 = NativeSupport.exceptionOccurred();
            // goto LABEL_199;
            v170 = NewGlobalRef(v289);
            v289 = sub_46EF4360ED20(a1, 73794, v170);
        }
        v43 = env;
        if (Object.class == 0) {
            // label LABEL_247:
            v72 = NativeSupport.raw(a1);
            // label LABEL_199:
            v212 = env;
            if (IllegalArgumentException.class != 0) {
                if ((NativeSupport.raw(a1, v72, IllegalArgumentException.class)) != 0) {
                    if (((int)(NativeSupport.raw(73799, v289))) != 0) {
                        // label LABEL_202:
                        v214 = new Object[3];
                        v214[0] = v72;
                        v219 = Long.valueOf();
                        v214[1] = v219;
                        v220 = Long.valueOf();
                        v214[2] = v220;
                        v224 = InternalUtil.invokeSpread();
                        if (v224 != 0) {
                            Throw();
                        } else {
                            // label LABEL_243:
                            // label LABEL_244:
                        }
                        // goto LABEL_4;
                    }
                    v226 = Object.lookup();
                    v228 = new Class[3];
                    v228[0] = MethodHandles.Lookup.class;
                    v228[1] = String.class;
                    v228[2] = MethodType.class;
                    v235 = MethodType.methodType();
                    v226.findStatic();
                    v240 = new Class[3];
                    v243 = env;
                    NativeSupport.raw(a1, v240, 0, Object.class);
                    v240[1] = Long.TYPE;
                    v240[2] = Long.TYPE;
                    v252 = MethodType.methodType();
                    v254 = new Object[3];
                    v254[0] = v226;
                    v254[1] = "\u00f3";
                    v254[2] = v252;
                    v289 = InternalUtil.invokeMethodHandle();
                    v289 = InternalUtil.spreadOf();
                    v260 = NewGlobalRef(v289);
                    v289 = sub_46EF4360ED20(a1, 73799, v260);
                    // goto LABEL_202;
                    // goto LABEL_4;
                }
            } else {
                NativeSupport.raw(a1);
            }
            Throw(v72);
            // goto LABEL_4;
        }
        v44 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_136;
        }
        if (Long.class == 0) {
            // goto LABEL_136;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_136;
        }
        v50 = Long.valueOf();
        v44[0] = v50;
        if (NativeSupport.hasException()) {
            // goto LABEL_136;
        }
        v51 = Long.valueOf();
        v44[1] = v51;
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
        v55 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_136;
        }
        if (Boolean.class == 0) {
            // goto LABEL_136;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_136;
        }
        v285 = (int)(v55.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_136;
        }
        if (((int)v285) == 0) {
            // goto LABEL_249;
        }
        if (((int)(NativeSupport.raw(73795, v278))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v171 = NativeSupport.newString(&0x71003300390046);
            if (String.class == 0) {
                // goto LABEL_136;
            }
            if (self.intern == 0) {
                // goto LABEL_136;
            }
            v278 = v171.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_136;
            }
            v173 = NewGlobalRef(v278);
            v57 = sub_46EF4360ED20(a1, 73795, v173);
        }
        if (((int)(NativeSupport.raw(73796, v289))) != 0) {
            // goto LABEL_54;
        }
        if (Object.class == 0) {
            // goto LABEL_136;
        }
        if (lookup == 0) {
            // goto LABEL_136;
        }
        v175 = Object.lookup();
        // goto LABEL_136;
        v43 = env;
        if (Class.class == 0) {
            // goto LABEL_247;
        }
        v177 = NativeSupport.raw(a1, 3, Class.class, 0);
        v43 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_247;
        }
        NativeSupport.raw(a1, v177, 0, MethodHandles.Lookup.class);
        v43 = env;
        if (String.class == 0) {
            // goto LABEL_247;
        }
        NativeSupport.raw(a1, v177, 1, String.class);
        v43 = env;
        if (MethodType.class == 0) {
            // goto LABEL_247;
        }
        NativeSupport.raw(a1, v177, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_136;
        }
        v184 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_136;
        }
        // goto LABEL_136;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_136;
        }
        v37 = env;
        if (self.findStatic == 0) {
            // goto LABEL_198;
        }
        NativeSupport.raw(a1, aBxes);
        v283 = v175.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_136;
        }
        if (Void.class == 0) {
            // goto LABEL_136;
        }
        v135 = env;
        if (Void.TYPE == 0) {
            // goto LABEL_246;
        }
        NativeSupport.raw(a1, Void.class, Void.TYPE);
        v43 = env;
        if (Class.class == 0) {
            // goto LABEL_247;
        }
        v192 = NativeSupport.raw(a1, 3, Class.class, 0);
        v43 = env;
        if (Object.class == 0) {
            // goto LABEL_247;
        }
        NativeSupport.raw(a1, v192, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_136;
        }
        v135 = env;
        if (Long.TYPE == 0) {
            // label LABEL_246:
            v72 = NativeSupport.raw(a1);
            // goto LABEL_199;
        }
        v198 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v192[1] = v198;
        v192[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_136;
        }
        v201 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_136;
        }
        v43 = env;
        if (Object.class == 0) {
            // goto LABEL_247;
        }
        v203 = NativeSupport.raw(a1, 3, Object.class, 0, v192, v184);
        v203[0] = v175;
        v203[1] = "\u00f3";
        v203[2] = v201;
        if (InternalUtil.class == 0) {
            // goto LABEL_136;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_136;
        }
        v289 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_136;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_136;
        }
        v289 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_136;
        }
        v209 = NewGlobalRef(v289);
        v289 = sub_46EF4360ED20(a1, 73796, v209);
        // label LABEL_54:
        v43 = env;
        if (Object.class == 0) {
            // goto LABEL_247;
        }
        v59 = NativeSupport.raw(a1, 3, Object.class, 0);
        v59[0] = v57;
        if (Long.class == 0) {
            // goto LABEL_136;
        }
        if (Long.class == 0) {
            // goto LABEL_136;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_136;
        }
        v65 = Long.valueOf();
        v59[1] = v65;
        if (NativeSupport.hasException()) {
            // goto LABEL_136;
        }
        v66 = Long.valueOf();
        v59[2] = v66;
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
        InternalUtil.invokeSpread();
        v71 = env;
        if (NativeSupport.hasException()) {
            v72 = NativeSupport.raw(a1);
            // goto LABEL_199;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_136;
        }
        // label LABEL_249:
        if (0 != 0) {
            PopLocalFrame(v224);
        }
    }

    public static void A(String arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static String m() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3d136fd0  ((Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;)
    // lift confidence: high
    private static IllegalArgumentException a(IllegalArgumentException arg0) {
        return arg0;
    }

    // native EA: 0x46ef3d136fe0  ((IJ)I)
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
            Object[] v190 = new Object[4];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x7E8E;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (N9.c == 0) {
            // goto LABEL_206;
        }
        v158 = N9.c.get(v9);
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
        if (N9.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= N9.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(N9.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(N9.b, v40, 2);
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
        if (N9.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = N9.d.get(v158);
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
            if (((int)(NativeSupport.raw(73797, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 73797, v119);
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
            if (((int)(NativeSupport.raw(73798, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 73798, v125);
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
                        if (((int)(NativeSupport.raw(73800, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x39004E002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 73800, v155);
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
            if (N9.class == 0) {
                // goto LABEL_185;
            }
            if (N9.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (N9.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, N9.class, N9.d);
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
        if (N9.c == 0) {
            // goto LABEL_206;
        }
        v158 = N9.c.putIfAbsent(v9);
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

    // native EA: 0x46ef3d1392c0  ((IJIIJ)I)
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

    // native EA: 0x46ef3d1393c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = N9.a(v73);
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

    // native EA: 0x46ef3d13ae80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (N9.class == 0) {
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
        if (((int)(NativeSupport.raw(73801, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 73801, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(73802, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 73802, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(73803, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 73803, v86);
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

    // native EA: 0x46ef3d139fc0  ((JJ)I)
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
        if (N9.class == 0) {
            // goto LABEL_138;
        }
        if (N9.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (N9.f == 0) {
            // goto LABEL_135;
        }
        if (v6 >= N9.f.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (N9.f[0] != 0) {
            // goto LABEL_7;
        }
        if (N9.class == 0) {
            // goto LABEL_138;
        }
        if (N9.e == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (N9.e == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= N9.e.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((N9.e[0] != 0) && ((N9.e[0] instanceof String) != 0)) {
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
                    v62 = ((-4) + ((v5 >> 35) & 0x7F)) + ((((-4) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = N9.e[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (N9.e[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = N9.e[0].toCharArray();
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
                        if (N9.class == 0) {
                            break;
                        }
                        if (N9.f == 0) {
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
                        if (N9.f == 0) {
                            // goto LABEL_135;
                        }
                        N9.f[(int)v6] = v50;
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

    // native EA: 0x46ef3d13c0f0  (()V)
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
            long v89;
            long v90;
            long v91;
            long v92;
            long v93;
            long v94;
            long v95;
            long v96;
            long v97;
            long v98;
            long v99;
            long v100;
            long v101;
            long v102;
            long v103;
            long v104;
            long v105;
            Object[] v107 = new Object[18];
            Object[] v111 = new Object[3];
            Object[] v113 = new Object[4];
            Object[] v115 = new Object[5];
            Object[] v118 = new Object[8];
            Object[] v121 = new Object[8];
            Object[] v124 = new Object[8];
            Object[] v127 = new Object[4];
            Object[] v128 = new Object[4];
            Object[] v129 = new Object[8];
            Object[] v131 = new Object[8];
            Object[] v133 = new Object[6];
            Object[] v134 = new Object[13];

        if (((int)(NativeSupport.raw(73804, v105))) != 0) {
            if (N9.e == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x200053006E001D);
            v105 = v35.intern();
            v37 = NewGlobalRef(v105);
            v105 = sub_46EF4360ED20(env, 73804, v37);
            if (N9.e == 0) {
                // goto LABEL_70;
            }
        }
        N9.e[0] = v105;
        if (((int)(NativeSupport.raw(73805, v104))) != 0) {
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
            v104 = v39.intern();
            v41 = NewGlobalRef(v104);
            v104 = sub_46EF4360ED20(env, 73805, v41);
        }
        N9.e[1] = v104;
        if (((int)(NativeSupport.raw(73806, v103))) != 0) {
        } else {
            __rdtsc();
            v42 = NativeSupport.newString(&0x1D00320032001D);
            v103 = v42.intern();
            v44 = NewGlobalRef(v103);
            v103 = sub_46EF4360ED20(env, 73806, v44);
        }
        N9.e[2] = v103;
        N9.e[3] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(73807, v102))) != 0) {
            if (N9.f == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v45 = NativeSupport.newString(stack);
            v102 = v45.intern();
            v47 = NewGlobalRef(v102);
            v102 = sub_46EF4360ED20(env, 73807, v47);
            if (N9.f == 0) {
                // goto LABEL_70;
            }
        }
        N9.f[3] = v102;
        if (((int)(NativeSupport.raw(73808, v101))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v48 = NativeSupport.newString(stack);
            v101 = v48.intern();
            v50 = NewGlobalRef(v101);
            v101 = sub_46EF4360ED20(env, 73808, v50);
        }
        N9.e[4] = v101;
        N9.e[5] = Void.TYPE;
        if (((int)(NativeSupport.raw(73809, v100))) != 0) {
            if (N9.f != 0) {
                // goto LABEL_36;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v51 = NativeSupport.newString(stack);
            v100 = v51.intern();
            v53 = NewGlobalRef(v100);
            v100 = sub_46EF4360ED20(env, 73809, v53);
            if (N9.f != 0) {
                // label LABEL_36:
                N9.f[5] = v100;
                if (((int)(NativeSupport.raw(73810, v99))) != 0) {
                } else {
                    __rdtsc();
                    v54 = NativeSupport.newString(&0x5D006E00380012);
                    v99 = v54.intern();
                    v56 = NewGlobalRef(v99);
                    v99 = sub_46EF4360ED20(env, 73810, v56);
                }
                N9.e[6] = v99;
                if (((int)(NativeSupport.raw(73811, v98))) != 0) {
                } else {
                    __rdtsc();
                    v57 = NativeSupport.newString(stack);
                    v98 = v57.intern();
                    v59 = NewGlobalRef(v98);
                    v98 = sub_46EF4360ED20(env, 73811, v59);
                }
                N9.e[7] = v98;
                if (((int)(NativeSupport.raw(73812, v97))) != 0) {
                } else {
                    __rdtsc();
                    v60 = NativeSupport.newString(&1507368);
                    v97 = v60.intern();
                    v62 = NewGlobalRef(v97);
                    v97 = sub_46EF4360ED20(env, 73812, v62);
                }
                N9.e[8] = v97;
                if (((int)(NativeSupport.raw(73813, v96))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v63 = NativeSupport.newString(stack);
                    v96 = v63.intern();
                    v65 = NewGlobalRef(v96);
                    v96 = sub_46EF4360ED20(env, 73813, v65);
                }
                N9.e[9] = v96;
                if (((int)(NativeSupport.raw(73814, v95))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v66 = NativeSupport.newString(stack);
                    v95 = v66.intern();
                    v68 = NewGlobalRef(v95);
                    v95 = sub_46EF4360ED20(env, 73814, v68);
                }
                N9.e[10] = v95;
                if (((int)(NativeSupport.raw(73815, v94))) != 0) {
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
                    v69 = NativeSupport.newString(stack);
                    v94 = v69.intern();
                    v71 = NewGlobalRef(v94);
                    v94 = sub_46EF4360ED20(env, 73815, v71);
                }
                N9.e[11] = v94;
                if (((int)(NativeSupport.raw(73817, v93))) != 0) {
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
                    v72 = NativeSupport.newString(stack);
                    v93 = v72.intern();
                    v74 = NewGlobalRef(v93);
                    v93 = sub_46EF4360ED20(env, 73817, v74);
                }
                N9.e[12] = v93;
                if (((int)(NativeSupport.raw(73819, v92))) != 0) {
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
                    v92 = v75.intern();
                    v77 = NewGlobalRef(v92);
                    v92 = sub_46EF4360ED20(env, 73819, v77);
                }
                N9.e[13] = v92;
                if (((int)(NativeSupport.raw(73820, v91))) != 0) {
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
                    v78 = NativeSupport.newString(stack);
                    v91 = v78.intern();
                    v80 = NewGlobalRef(v91);
                    v91 = sub_46EF4360ED20(env, 73820, v80);
                }
                N9.e[14] = v91;
                if (((int)(NativeSupport.raw(73821, v90))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v81 = NativeSupport.newString(stack);
                    v90 = v81.intern();
                    v83 = NewGlobalRef(v90);
                    v90 = sub_46EF4360ED20(env, 73821, v83);
                }
                N9.e[15] = v90;
                if (((int)(NativeSupport.raw(73822, v89))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v85 = NativeSupport.newString(stack);
                    v89 = v85.intern();
                    v87 = NewGlobalRef(v89);
                    v89 = sub_46EF4360ED20(env, 73822, v87);
                }
                N9.e[16] = v89;
                return;
            }
        }
        // label LABEL_70:
    }

    // native EA: 0x46ef3d13dee0  ((JJ)Ljava/lang/Class;)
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

        v53 = N9.a(arg0);
        v54 = v53;
        if (N9.e == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= N9.e.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((N9.e[0] == 0) || (v15 = N9.e[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((N9.e[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (N9.class == 0) {
            // goto LABEL_41;
        }
        if (N9.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (N9.f == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, N9.class, N9.f);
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
        if (N9.class == 0) {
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
        if (N9.class == 0) {
            // goto LABEL_41;
        }
        if (N9.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, N9.class, N9.e);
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

    // native EA: 0x46ef3d13e6c0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3d13eb40  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (N9.class == 0) {
            // goto LABEL_4;
        }
        if (N9.a == 0) {
            // goto LABEL_4;
        }
        v30 = N9.a(arg0);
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
                if (N9.class == 0) {
                    // goto LABEL_4;
                }
                if (N9.b == 0) {
                    // goto LABEL_4;
                }
                v30 = N9.b(v30);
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

    // native EA: 0x46ef3d13ef20  ((JJ)Ljava/lang/reflect/Field;)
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

        if (N9.class == 0) {
            // goto LABEL_4;
        }
        if (N9.a == 0) {
            // goto LABEL_4;
        }
        v150 = N9.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (N9.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (N9.e == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= N9.e.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (N9.e[0] != 0) {
            v16 = N9.e[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (N9.f == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (N9.f == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < N9.f.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (N9.f[0] != 0) {
                        v150 = N9.f[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (N9.f[0] != 0) {
                            v150 = N9.f[0].substring(v151);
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
                            if (N9.class == 0) {
                                // goto LABEL_4;
                            }
                            if (N9.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = N9.b(v150);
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
                            if (N9.f[0] != 0) {
                                v150 = N9.f[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (N9.f[0] != 0) {
                                    v150 = N9.f[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (N9.f[0] != 0) {
                                        v150 = N9.f[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = N9.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (N9.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = N9.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (N9.e == 0) {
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
                                                if (N9.e == 0) {
                                                    // goto LABEL_182;
                                                }
                                                N9.e[(int)v151] = v124;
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
                                                        if (N9.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (N9.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = N9.b(v150);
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
                                            if (N9.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = N9.f[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(73816, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 73816, v94);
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
                                                if (((int)(NativeSupport.raw(73818, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 73818, v148);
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
                                            if (N9.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = N9.f[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = N9.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (N9.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (N9.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = N9.b(&0x24B577C668220);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = N9.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (N9.class == 0) {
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
        v108 = N9.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (N9.e[0] == 0) {
            // goto LABEL_182;
        }
        v150 = N9.e[0].getKey();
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

    // native EA: 0x46ef3d140f00  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3d141680  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (N9.class == 0) {
            // goto LABEL_4;
        }
        if (N9.a == 0) {
            // goto LABEL_4;
        }
        v37 = N9.a(arg0);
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
                if (N9.class == 0) {
                    // goto LABEL_4;
                }
                if (N9.b == 0) {
                    // goto LABEL_4;
                }
                v37 = N9.b(v37);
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

    // native EA: 0x46ef3d141ae0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (N9.class == 0) {
            // goto LABEL_4;
        }
        if (N9.a == 0) {
            // goto LABEL_4;
        }
        v315 = N9.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (N9.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (N9.e == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= N9.e.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((N9.e[0] == 0) || (v16 = N9.e[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = N9.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (N9.e[0] != 0) {
                v315 = N9.e[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.f.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.f[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.f[0].substring(v316);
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
        if (N9.class == 0) {
            // goto LABEL_4;
        }
        if (N9.b == 0) {
            // goto LABEL_4;
        }
        v315 = N9.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.f[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.f[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.f[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.f[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.f[0].substring(v316);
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
                if (N9.class == 0) {
                    // goto LABEL_4;
                }
                if (N9.b == 0) {
                    // goto LABEL_4;
                }
                v315 = N9.b(v315);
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
        if (N9.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (N9.a == 0) {
                // goto LABEL_4;
            }
            v315 = N9.a(&AbstractMap.SimpleImmutableEntry.f[0]);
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
            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.f[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(73823, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 73823, v105);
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
            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.f[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = N9.b(&0x24B577C668220);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.f[0].getInterfaces();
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
                            if (N9.class == 0) {
                                // goto LABEL_4;
                            }
                            if (N9.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = N9.b(v315);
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
                        if (N9.e == 0) {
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
                        if (N9.e == 0) {
                            // goto LABEL_289;
                        }
                        N9.e[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(73824, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 73824, v172);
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
                        if (((int)(NativeSupport.raw(73825, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 73825, v197);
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
                        if (N9.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = N9.e[0].getName();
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
                        if (N9.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = N9.e[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.f[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.f[0][0];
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
                                if (((int)(NativeSupport.raw(73826, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 73826, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.f[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.f[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.f[0].toString();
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
                        if (N9.class == 0) {
                            // goto LABEL_4;
                        }
                        if (N9.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = N9.b(&0x24B577C668220);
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
            if (N9.class == 0) {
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

    // native EA: 0x46ef3d145000  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 193) {
            if ((((int)v138) != 66) && (((int)v138) != 78)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 220) || (((int)v138) == 194)) {
            // label LABEL_11:
            if (N9.class == 0) {
                // goto LABEL_22;
            }
            if (N9.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (N9.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, N9.class, N9.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (N9.e == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, N9.class, N9.e);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (N9.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, N9.class, N9.a, arg4);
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
                        case 220:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 194:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 78:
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
        if (N9.class == 0) {
            // goto LABEL_22;
        }
        if (N9.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, N9.class, N9.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (N9.e == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, N9.class, N9.e);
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
        if (N9.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, N9.class, N9.a, arg4);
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
                                if (v138 == 243) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 253) {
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
        if (((int)(NativeSupport.raw(73830, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 73830, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(73831, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 73831, v110);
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
        if (((int)(NativeSupport.raw(73832, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 73832, v113);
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

    // native EA: 0x46ef3d146e20  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = N9.a(arg0);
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

    // native EA: 0x46ef3d1474a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (N9.class == 0) {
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
        if (N9.class == 0) {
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
        if (((int)(NativeSupport.raw(73827, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 73827, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(73828, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 73828, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(73829, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 73829, v79);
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
            super.<init>(v86, N9.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3d148650  (()V)
    // lift confidence: low
    private static void _c5ddc9677c3b06ae72ab66b9734471b8() {
            long v14;
            long v23;
            long v26;
            long v32;
            long v37;
            long v38;
            long v42;
            long v47;
            long v51;
            long v53;
            int v56;
            long v59;
            long v61;
            long v63;
            long v65;
            long v68;
            long v73;
            long v80;
            long v87;
            long v90;
            long v92;
            long v98;
            long v99;
            long v101;
            long v102;
            long v104;
            int v106;
            int v109;
            long v116;
            long v121;
            long v123;
            long v124;
            long v126;
            int v128;
            long v133;
            long v134;
            long v136;
            long v140;
            long v142;
            long v144;
            long v146;
            long v148;
            long v150;
            long v152;
            long v154;
            long v156;
            int v160;
            int v162;
            long v164;
            int v165;
            long v167;
            int v168;
            long v170;
            int v171;
            long v173;
            int v174;
            int v176;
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
            long v193;
            int v194;
            long v195;
            int v196;
            int v206;
            int v208;
            long v217;
            long v225;
            long v226;
            long v227;
            long v228;
            long v243;
            long v244;
            long v246;
            long v247;
            long v248;
            long v249;
            long v250;
            int v275;
            Object[] v276 = new Object[2];
            Object[] v278 = new Object[4];
            Object[] v280 = new Object[15];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v225 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v225 == 0) {
            // goto LABEL_229;
        }
        v225 = v225.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.tv == 0) {
            // goto LABEL_4;
        }
        v225 = odd.tv(v225);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (N9.class == 0) {
            // goto LABEL_4;
        }
        if (N9.a == 0) {
            // goto LABEL_4;
        }
        N9.a = v225;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = N9.a ^ 0x180494819AD8;
        v225 = (int)(((N9.a ^ 0x180494819AD8) >> 32) >>> 32);
        v225 = 17;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v225 = new Object[(int)v225];
        if (v225 == 0) {
            // goto LABEL_4;
        }
        if (N9.e == 0) {
            // goto LABEL_4;
        }
        N9.e = v225;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v225 = 17;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v225 = new String[(int)v225];
        if (v225 == 0) {
            // goto LABEL_4;
        }
        if (N9.f == 0) {
            // goto LABEL_4;
        }
        N9.f = v225;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (N9.a == 0) {
            // goto LABEL_4;
        }
        N9.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(73833, v250))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v59 = NativeSupport.newString(&0x4C00330045006E);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v250 = v59.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v61 = NewGlobalRef(v250);
            v23 = sub_46EF4360ED20(a1, 73833, v61);
        }
        v26 = new HashMap();
        if (v26 != 0) {
            v227.m256i_i64[0] = v26;
            v227.m256i_i32[2] = 13;
            if (v227.m256i_i64[0] == 0) {
                // goto LABEL_229;
            }
            super.<init>(v227.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (N9.class == 0) {
                // goto LABEL_4;
            }
            if (N9.d == 0) {
                // goto LABEL_4;
            }
            N9.d = v26;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v227.m256i_i64[0] = v14;
            if (((int)(NativeSupport.raw(73834, v244))) == 0) {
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
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v80[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v87 = GetStaticObjectField(Long.class);
                v80[1] = v87;
                v80[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v90 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v92 = new Object[3];
                v92[0] = v63;
                v92[1] = "\u00f3";
                v92[2] = v90;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v244 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v244 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v98 = NewGlobalRef(v244);
                v244 = sub_46EF4360ED20(a1, 73834, v98);
            }
            v32 = new Object[3];
            v32[0] = v23;
            v37 = Long.valueOf();
            v32[1] = v37;
            v38 = Long.valueOf();
            v32[2] = v38;
            InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(73835, v249))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v99 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v249 = v99.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v101 = NewGlobalRef(v249);
                v42 = sub_46EF4360ED20(a1, 73835, v101);
            }
            v225 = Cipher.getInstance(v42);
            v226 = (int)(((int)(v225 >>> 32)) >>> 32);
            v226 = 2;
            if (((int)(NativeSupport.raw(73836, v248))) != 0) {
            } else {
                __rdtsc();
                v102 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v248 = v102.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v104 = NewGlobalRef(v248);
                v47 = sub_46EF4360ED20(a1, 73836, v104);
            }
            v227.m256i_i64[0] = v47;
            v227.m256i_i64[0] = SecretKeyFactory.getInstance(v227);
            v227.m256i_i32[2] = 8;
            v51 = new byte[8];
            v227.m256i_i64[1] = v51;
            if (v51 != 0) {
                v227.m256i_i64[2] = v51;
                v227.m256i_i32[6] = 0;
                v53 = HIBYTE(N9.a);
                v228 = (int)(((int)(v53 >>> 32)) >>> 32);
                v228 = (byte)v53;
                if ((v227.m256i_i32[6] >= v51.length) || (v227.m256i_i32[6] < 0)) {
                    // label LABEL_217:
                    // goto LABEL_230;
                }
                NativeSupport.setByteArrayRegion(v51, v227.m256i_u32[6], 1, v228);
                while (1) {
                    v227.m256i_i64[2] = v227.m256i_i64[1];
                    v227.m256i_i32[6] = 1;
                    v228 = (int)((byte)(((long)(v14 << 8)) >> 56));
                    if (v227.m256i_i64[1] == 0) {
                        break;
                    }
                    v109 = v227.m256i_i64[1].length;
                    if ((v227.m256i_i32[6] >= v109) || (v227.m256i_i32[6] < 0)) {
                        // goto LABEL_217;
                    }
                    NativeSupport.setByteArrayRegion(v227.m256i_i64[1], v227.m256i_u32[6], 1, v228);
                    if (0 >= 0xFF) {
                        v275 = *v227.m256i_i8;
                        *v227.m256i_i8 = v275;
                    } else {
                        v106 = 0 + 1;
                    }
                    v227.m256i_i32[4] = ++v56;
                    v227.m256i_i32[6] = 8;
                    if (8 == 64) {
                        v227.m256i_i64[2] = new DESKeySpec();
                        if (v227.m256i_i64[2] != 0) {
                            *(v227.m256i_u64[2]) = *(v227.m256i_u64[1]);
                            v227.m256i_i64[1] = v227.m256i_i64[3];
                            v227.m256i_i64[2] = v227.m256i_i64[3];
                            v227.m256i_i64[3] = v227.m256i_i64[2];
                            if (v227.m256i_i64[2] == 0) {
                                break;
                            }
                            super.<init>(v227.m256i_u64[3]);
                            if (v227.m256i_i64[0] == 0) {
                                break;
                            }
                            v227.m256i_i64[0] = v227.m256i_i64[0].generateSecret(v227.m256i_u64[1]);
                            v116 = new IvParameterSpec();
                            v227.m256i_i64[1] = v116;
                            if (v116 != 0) {
                                v227.m256i_i64[2] = v116;
                                v227.m256i_i32[6] = 8;
                                v227.m256i_i64[3] = new byte[8];
                                if (v227.m256i_i64[3] != 0) {
                                    if (v227.m256i_i64[2] == 0) {
                                        break;
                                    }
                                    super.<init>(v227.m256i_u64[3]);
                                    if (v225 == 0) {
                                        break;
                                    }
                                    v225.init(v226);
                                    v225 = 3;
                                    v121 = new long[3];
                                    if (v121 != 0) {
                                        v225 = 0;
                                        if (((int)(NativeSupport.raw(73837, v247))) != 0) {
                                        } else {
                                            __rdtsc();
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
                                            v247 = v124.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v126 = NewGlobalRef(v247);
                                            v123 = sub_46EF4360ED20(a1, 73837, v126);
                                        }
                                        v225 = sub_46EF4360F510(a1, v123);
                                        v226 = 0;
                                        v227.m256i_i32[0] = 8;
                                        while (1) {
                                            v243 = 0;
                                            if (self.substring == 0) {
                                                break;
                                            }
                                            if (v123 == 0) {
                                                // goto LABEL_229;
                                            }
                                            v225 = v123.substring(v226);
                                            if (NativeSupport.hasException()) {
                                                break;
                                            }
                                            if (((int)(NativeSupport.raw(73839, v246))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v134 = NativeSupport.newString(stack);
                                                if (self.intern == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v246 = v134.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v136 = NewGlobalRef(v246);
                                                v133 = sub_46EF4360ED20(a1, 73839, v136);
                                            }
                                            if (self.getBytes == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (v225 == 0) {
                                                // goto LABEL_229;
                                            }
                                            v225 = v225.getBytes(v133);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v226 = v243;
                                            v227.m256i_i64[0] = v225;
                                            v227.m256i_i32[2] = 0;
                                            if (v225 == 0) {
                                                // goto LABEL_229;
                                            }
                                            if (v227.m256i_i32[2] >= v225.length) {
                                                // goto LABEL_217;
                                            }
                                            if (v227.m256i_i32[2] < 0) {
                                                // goto LABEL_217;
                                            }
                                            v140 = GetPrimitiveArrayCritical(v225, 0);
                                            v227.m256i_i32[0] = *(v140 + v227.m256i_i32[2]);
                                            ReleasePrimitiveArrayCritical(v225, v140, 2);
                                            v227.m256i_i64[0] = ((long)v227.m256i_u32[0]) << 56;
                                            v227.m256i_i64[1] = v225;
                                            v227.m256i_i32[4] = 1;
                                            if (v227.m256i_i32[4] >= v225.length) {
                                                // goto LABEL_217;
                                            }
                                            if (v227.m256i_i32[4] < 0) {
                                                // goto LABEL_217;
                                            }
                                            v142 = GetPrimitiveArrayCritical(v225, 0);
                                            v227.m256i_i32[2] = *(v142 + v227.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v225, v142, 2);
                                            v227.m256i_i64[2] = 2;
                                            v227.m256i_i64[0] = ((long)v227.m256i_u8[8]) << 48;
                                            v227.m256i_i64[1] = v225;
                                            if (v227.m256i_i32[4] >= v225.length) {
                                                // goto LABEL_217;
                                            }
                                            if (v227.m256i_i32[4] < 0) {
                                                // goto LABEL_217;
                                            }
                                            v144 = GetPrimitiveArrayCritical(v225, 0);
                                            v227.m256i_i32[2] = *(v144 + v227.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v225, v144, 2);
                                            v227.m256i_i64[2] = 3;
                                            v227.m256i_i64[0] = ((long)v227.m256i_u8[8]) << 40;
                                            v227.m256i_i64[1] = v225;
                                            if (v227.m256i_i32[4] >= v225.length) {
                                                // goto LABEL_217;
                                            }
                                            if (v227.m256i_i32[4] < 0) {
                                                // goto LABEL_217;
                                            }
                                            v146 = GetPrimitiveArrayCritical(v225, 0);
                                            v227.m256i_i32[2] = *(v146 + v227.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v225, v146, 2);
                                            v227.m256i_i64[2] = 4;
                                            v227.m256i_i64[0] = ((long)v227.m256i_u8[8]) << 32;
                                            v227.m256i_i64[1] = v225;
                                            if (v227.m256i_i32[4] >= v225.length) {
                                                // goto LABEL_217;
                                            }
                                            if (v227.m256i_i32[4] < 0) {
                                                // goto LABEL_217;
                                            }
                                            v148 = GetPrimitiveArrayCritical(v225, 0);
                                            v227.m256i_i32[2] = *(v148 + v227.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v225, v148, 2);
                                            v227.m256i_i64[2] = 5;
                                            v227.m256i_i64[0] = (int)(v227.m256i_i32[2] << 24);
                                            v227.m256i_i64[1] = v225;
                                            if (v227.m256i_i32[4] >= v225.length) {
                                                // goto LABEL_217;
                                            }
                                            if (v227.m256i_i32[4] < 0) {
                                                // goto LABEL_217;
                                            }
                                            v150 = GetPrimitiveArrayCritical(v225, 0);
                                            v227.m256i_i32[2] = *(v150 + v227.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v225, v150, 2);
                                            v227.m256i_i64[2] = 6;
                                            v227.m256i_i64[0] = v227.m256i_u8[8] << 16;
                                            v227.m256i_i64[1] = v225;
                                            if (v227.m256i_i32[4] >= v225.length) {
                                                // goto LABEL_217;
                                            }
                                            if (v227.m256i_i32[4] < 0) {
                                                // goto LABEL_217;
                                            }
                                            v152 = GetPrimitiveArrayCritical(v225, 0);
                                            v227.m256i_i32[2] = *(v152 + v227.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v225, v152, 2);
                                            v227.m256i_i64[2] = 7;
                                            v227.m256i_i64[0] = (int)(v227.m256i_i16[4] << 8);
                                            v227.m256i_i64[1] = v225;
                                            if ((v227.m256i_i32[4] >= v225.length) || (v227.m256i_i32[4] < 0)) {
                                                // goto LABEL_217;
                                            }
                                            v154 = GetPrimitiveArrayCritical(v225, 0);
                                            v227.m256i_i32[2] = *(v154 + v227.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v225, v154, 2);
                                            v227.m256i_i64[0] = v227.m256i_u8[8];
                                            v227.m256i_i64[1] = 0xFFFFFFFF;
                                            *(v227.m256i_u64[1]) = *v227.m256i_i8;
                                            v227.m256i_i64[0] = v227.m256i_i64[2];
                                            v227.m256i_i32[2] = 8;
                                            v156 = new byte[8];
                                            v227.m256i_i64[1] = v156;
                                            if (v156 == 0) {
                                                // goto LABEL_4;
                                            }
                                            v227.m256i_i64[2] = v156;
                                            v227.m256i_i32[6] = 0;
                                            v228 = (int)(SHIBYTE(v227.m256i_u64[1]));
                                            if (v227.m256i_i32[6] >= v156.length) {
                                                // goto LABEL_217;
                                            }
                                            if (v227.m256i_i32[6] < 0) {
                                                // goto LABEL_217;
                                            }
                                            NativeSupport.setByteArrayRegion(v156, v227.m256i_u32[6], 1, v228);
                                            v227.m256i_i64[2] = v227.m256i_i64[1];
                                            v227.m256i_i32[6] = 1;
                                            v228 = (int)(SBYTE6(v227.m256i_u64[1]));
                                            v160 = v227.m256i_i64[1].length;
                                            if (v227.m256i_i32[6] >= v160) {
                                                // goto LABEL_217;
                                            }
                                            if (v227.m256i_i32[6] < 0) {
                                                // goto LABEL_217;
                                            }
                                            NativeSupport.setByteArrayRegion(v227.m256i_i64[1], v227.m256i_u32[6], 1, v228);
                                            v227.m256i_i64[2] = v227.m256i_i64[1];
                                            v227.m256i_i32[6] = 2;
                                            v228 = (int)(SBYTE5(v227.m256i_u64[1]));
                                            v162 = v227.m256i_i64[1].length;
                                            if (v227.m256i_i32[6] >= v162) {
                                                // goto LABEL_217;
                                            }
                                            if (v227.m256i_i32[6] < 0) {
                                                // goto LABEL_217;
                                            }
                                            NativeSupport.setByteArrayRegion(v227.m256i_i64[1], v227.m256i_u32[6], 1, v228);
                                            v227.m256i_i64[2] = v227.m256i_i64[1];
                                            v227.m256i_i32[6] = 3;
                                            v164 = (int)(v227.m256i_u64[1] >>> 32);
                                            v164 = SBYTE4(v227.m256i_u64[1]);
                                            v165 = v227.m256i_i64[1].length;
                                            if (v227.m256i_i32[6] >= v165) {
                                                // goto LABEL_217;
                                            }
                                            if (v227.m256i_i32[6] < 0) {
                                                // goto LABEL_217;
                                            }
                                            NativeSupport.setByteArrayRegion(v227.m256i_i64[1], v227.m256i_u32[6], 1, v164);
                                            v227.m256i_i64[2] = v227.m256i_i64[1];
                                            v227.m256i_i32[6] = 4;
                                            v167 = v227.m256i_u64[1] >> 24;
                                            v167 = SBYTE3(v227.m256i_u64[1]);
                                            v168 = v227.m256i_i64[1].length;
                                            if (v227.m256i_i32[6] >= v168) {
                                                // goto LABEL_217;
                                            }
                                            if (v227.m256i_i32[6] < 0) {
                                                // goto LABEL_217;
                                            }
                                            NativeSupport.setByteArrayRegion(v227.m256i_i64[1], v227.m256i_u32[6], 1, v167);
                                            v227.m256i_i64[2] = v227.m256i_i64[1];
                                            v227.m256i_i32[6] = 5;
                                            v170 = v227.m256i_u64[1] >> 16;
                                            v170 = SBYTE2(v227.m256i_u64[1]);
                                            v171 = v227.m256i_i64[1].length;
                                            if (v227.m256i_i32[6] >= v171) {
                                                // goto LABEL_217;
                                            }
                                            if (v227.m256i_i32[6] < 0) {
                                                // goto LABEL_217;
                                            }
                                            NativeSupport.setByteArrayRegion(v227.m256i_i64[1], v227.m256i_u32[6], 1, v170);
                                            v227.m256i_i64[2] = v227.m256i_i64[1];
                                            v227.m256i_i32[6] = 6;
                                            v173 = v227.m256i_u64[1] >> 8;
                                            v173 = SBYTE1(v227.m256i_u64[1]);
                                            v174 = v227.m256i_i64[1].length;
                                            if (v227.m256i_i32[6] >= v174) {
                                                // goto LABEL_217;
                                            }
                                            if (v227.m256i_i32[6] < 0) {
                                                // goto LABEL_217;
                                            }
                                            NativeSupport.setByteArrayRegion(v227.m256i_i64[1], v227.m256i_u32[6], 1, v173);
                                            v227.m256i_i64[2] = v227.m256i_i64[1];
                                            v227.m256i_i32[6] = 7;
                                            v228 = (int)(((int)(v227.m256i_u64[1] >>> 32)) >>> 32);
                                            v228 = (byte)v227.m256i_u64[1];
                                            v176 = v227.m256i_i64[1].length;
                                            if ((v227.m256i_i32[6] >= v176) || (v227.m256i_i32[6] < 0)) {
                                                // goto LABEL_217;
                                            }
                                            NativeSupport.setByteArrayRegion(v227.m256i_i64[1], v227.m256i_u32[6], 1, v228);
                                            v227.m256i_i64[1] = v225;
                                            v227.m256i_i64[2] = v227.m256i_i64[1];
                                            if (Cipher.class == 0) {
                                                break;
                                            }
                                            if (self.doFinal == 0) {
                                                break;
                                            }
                                            if (v227.m256i_i64[1] == 0) {
                                                // goto LABEL_229;
                                            }
                                            v227.m256i_i64[1] = v227.m256i_i64[1].doFinal(v227.m256i_u64[2]);
                                            if (NativeSupport.hasException()) {
                                                break;
                                            }
                                            v227.m256i_i32[4] = 0;
                                            if (v227.m256i_i64[1] == 0) {
                                                // goto LABEL_229;
                                            }
                                            v180 = v227.m256i_i64[1].length;
                                            if (v227.m256i_i32[4] >= v180) {
                                                // goto LABEL_217;
                                            }
                                            if (v227.m256i_i32[4] < 0) {
                                                // goto LABEL_217;
                                            }
                                            v181 = GetPrimitiveArrayCritical(v227.m256i_i64[1], 0);
                                            v227.m256i_i32[2] = *(v181 + v227.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v227.m256i_i64[1], v181, 2);
                                            v227.m256i_i64[1] = ((long)v227.m256i_u32[2]) << 56;
                                            v227.m256i_i64[2] = v227.m256i_i64[1];
                                            v227.m256i_i32[6] = 1;
                                            v182 = v227.m256i_i64[1].length;
                                            if (v227.m256i_i32[6] >= v182) {
                                                // goto LABEL_217;
                                            }
                                            if (v227.m256i_i32[6] < 0) {
                                                // goto LABEL_217;
                                            }
                                            v183 = GetPrimitiveArrayCritical(v227.m256i_i64[1], 0);
                                            v227.m256i_i32[4] = *(v183 + v227.m256i_i32[6]);
                                            ReleasePrimitiveArrayCritical(v227.m256i_i64[1], v183, 2);
                                            v227.m256i_i64[3] = 2;
                                            v227.m256i_i64[1] = ((long)v227.m256i_u8[16]) << 48;
                                            v227.m256i_i64[2] = v227.m256i_i64[1];
                                            v184 = v227.m256i_i64[1].length;
                                            if (v227.m256i_i32[6] >= v184) {
                                                // goto LABEL_217;
                                            }
                                            if (v227.m256i_i32[6] < 0) {
                                                // goto LABEL_217;
                                            }
                                            v185 = GetPrimitiveArrayCritical(v227.m256i_i64[1], 0);
                                            v227.m256i_i32[4] = *(v185 + v227.m256i_i32[6]);
                                            ReleasePrimitiveArrayCritical(v227.m256i_i64[1], v185, 2);
                                            v227.m256i_i64[3] = 3;
                                            v227.m256i_i64[1] = ((long)v227.m256i_u8[16]) << 40;
                                            v227.m256i_i64[2] = v227.m256i_i64[1];
                                            v186 = v227.m256i_i64[1].length;
                                            if (v227.m256i_i32[6] >= v186) {
                                                // goto LABEL_217;
                                            }
                                            if (v227.m256i_i32[6] < 0) {
                                                // goto LABEL_217;
                                            }
                                            v187 = GetPrimitiveArrayCritical(v227.m256i_i64[1], 0);
                                            v227.m256i_i32[4] = *(v187 + v227.m256i_i32[6]);
                                            ReleasePrimitiveArrayCritical(v227.m256i_i64[1], v187, 2);
                                            v227.m256i_i64[3] = 4;
                                            v227.m256i_i64[1] = ((long)v227.m256i_u8[16]) << 32;
                                            v227.m256i_i64[2] = v227.m256i_i64[1];
                                            v188 = v227.m256i_i64[1].length;
                                            if (v227.m256i_i32[6] >= v188) {
                                                // goto LABEL_217;
                                            }
                                            if (v227.m256i_i32[6] < 0) {
                                                // goto LABEL_217;
                                            }
                                            v189 = GetPrimitiveArrayCritical(v227.m256i_i64[1], 0);
                                            v227.m256i_i32[4] = *(v189 + v227.m256i_i32[6]);
                                            ReleasePrimitiveArrayCritical(v227.m256i_i64[1], v189, 2);
                                            v227.m256i_i64[3] = 5;
                                            v227.m256i_i64[1] = (int)(v227.m256i_i32[4] << 24);
                                            v227.m256i_i64[2] = v227.m256i_i64[1];
                                            v190 = v227.m256i_i64[1].length;
                                            if (v227.m256i_i32[6] >= v190) {
                                                // goto LABEL_217;
                                            }
                                            if (v227.m256i_i32[6] < 0) {
                                                // goto LABEL_217;
                                            }
                                            v191 = GetPrimitiveArrayCritical(v227.m256i_i64[1], 0);
                                            v227.m256i_i32[4] = *(v191 + v227.m256i_i32[6]);
                                            ReleasePrimitiveArrayCritical(v227.m256i_i64[1], v191, 2);
                                            v227.m256i_i64[3] = 6;
                                            v227.m256i_i64[1] = v227.m256i_u8[16] << 16;
                                            v227.m256i_i64[2] = v227.m256i_i64[1];
                                            v192 = v227.m256i_i64[1].length;
                                            if (v227.m256i_i32[6] >= v192) {
                                                // goto LABEL_217;
                                            }
                                            if (v227.m256i_i32[6] < 0) {
                                                // goto LABEL_217;
                                            }
                                            v193 = GetPrimitiveArrayCritical(v227.m256i_i64[1], 0);
                                            v227.m256i_i32[4] = *(v193 + v227.m256i_i32[6]);
                                            ReleasePrimitiveArrayCritical(v227.m256i_i64[1], v193, 2);
                                            v227.m256i_i64[3] = 7;
                                            v227.m256i_i64[1] = (int)(v227.m256i_i16[8] << 8);
                                            v227.m256i_i64[2] = v227.m256i_i64[1];
                                            v194 = v227.m256i_i64[1].length;
                                            if ((v227.m256i_i32[6] >= v194) || (v227.m256i_i32[6] < 0)) {
                                                // goto LABEL_217;
                                            }
                                            v195 = GetPrimitiveArrayCritical(v227.m256i_i64[1], 0);
                                            v227.m256i_i32[4] = *(v195 + v227.m256i_i32[6]);
                                            ReleasePrimitiveArrayCritical(v227.m256i_i64[1], v195, 2);
                                            v227.m256i_i64[3] = 255;
                                            v227.m256i_i64[1] = v227.m256i_u8[16];
                                            *(v227.m256i_u64[1]) = *v227.m256i_i8;
                                            v227.m256i_i64[0] = v227.m256i_i64[2];
                                            v196 = v106 + 1;
                                            if ((v106 + 1) < 0x100) {
        }
                                            if (v121 == 0) {
                                                // goto LABEL_229;
                                            }
                                            if ((((int)v226) >= v121.length) || (((int)v226) < 0)) {
                                                // goto LABEL_217;
                                            }
                                            SetLongArrayRegion(v121, (int)v226, 1, v227.m256i_i64[0]);
                                            v225 = 8;
                                            v226 = v225;
                                            if (8 >= v225) {
                                                N9.b = v121;
                                                v217 = new ConcurrentHashMap();
                                                if (v217 != 0) {
                                                    if (v217 == 0) {
                                                        // goto LABEL_229;
                                                    }
                                                    super.<init>();
                                                    N9.c = v217;
                                                }
                                                // goto LABEL_4;
                                            }
                                            if (0 == 255) {
                                            } else {
                                                v206 = 0 + 1;
                                            }
                                            v226 = 8;
                                            v208 = 8 + 8;
                                            v227.m256i_i32[0] = 8 + 8;
                                            v128 = v243 + 1;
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
                // label LABEL_229:
                // label LABEL_230:
            }
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
