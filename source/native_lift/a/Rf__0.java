package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Rf
public class Rf {

    public static String n; // Ljava/lang/String;
    public static String T; // Ljava/lang/String;
    public static String t; // Ljava/lang/String;
    public static String r; // Ljava/lang/String;
    public static String u; // Ljava/lang/String;
    public static String d; // Ljava/lang/String;
    public static String X; // Ljava/lang/String;
    public static String M; // Ljava/lang/String;
    public static String Y; // Ljava/lang/String;
    private static Set v; // Ljava/util/Set;
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public Rf() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3fd86210  ((La/xr;)Ljava/lang/String;)
    // lift confidence: low
    public static String y(xr arg0) {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v24;
            long v25;
            long v29;
            long v37;
            long v42;
            long v43;
            long v47;
            long v53;
            long v55;
            long v62;
            long v70;
            long v76;
            long v79;
            long v81;
            long v87;
            long v89;
            long v90;
            long v96;
            long v104;
            long v108;
            long v113;
            long v115;
            long v119;
            long v121;
            long v127;
            long v130;
            long v133;
            long v134;
            long v140;
            long v141;
            long v145;
            byte v146;
            long v148;
            long v149;
            long v151;
            long v154;
            long v158;
            long v160;
            long v165;
            long v166;
            long v171;
            long v173;
            long v176;
            long v177;
            long v179;
            long v181;
            long v186;
            long v187;
            long v191;
            long v192;
            long v195;
            long v197;
            long v204;
            long v209;
            long v218;
            long v220;
            long v226;
            byte v228;
            long v239;
            long v241;
            long v243;
            long v250;
            long v258;
            long v267;
            long v269;
            long v275;
            long v277;
            long v283;
            long v288;
            long v294;
            long v295;
            long v296;
            long v300;

        v8 = Rf.a ^ 0x793D37ADB634;
        if (((int)(NativeSupport.raw(64948, v294))) == 0) {
            v53 = Object.lookup();
            return null;
            v55 = new Class[3];
            v55[0] = MethodHandles.Lookup.class;
            v55[1] = String.class;
            v55[2] = MethodType.class;
            v62 = MethodType.methodType();
            v53.findStatic();
            v70 = new Class[2];
            v76 = GetStaticObjectField(Long.class);
            v70[0] = v76;
            v70[1] = Long.TYPE;
            v79 = MethodType.methodType();
            v81 = new Object[3];
            v81[0] = v53;
            v81[1] = "N";
            v81[2] = v79;
            v294 = InternalUtil.invokeMethodHandle();
            v294 = InternalUtil.spreadOf();
            v87 = NewGlobalRef(v294);
            v294 = sub_46EF4360ED20(a1, 64948, v87);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v295 = (int)(v20.booleanValue());
        v296 = __PAIR64__((int)(arg0 >>> 32), v295);
        if (v295 == 0) {
            // goto LABEL_198;
        }
        v296 = 0;
        if (((int)(NativeSupport.raw(64951, v294))) != 0) {
            // goto LABEL_19;
        }
        if (Object.class == 0) {
            // goto LABEL_77;
        }
        if (lookup == 0) {
            // goto LABEL_77;
        }
        v89 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_77;
        }
        if (xC.class == 0) {
            // goto LABEL_77;
        }
        if (UI.class == 0) {
            // goto LABEL_77;
        }
        // goto LABEL_77;
        v24 = env;
        if (Class.class == 0) {
            // goto LABEL_106;
        }
        v96 = NativeSupport.raw(a1, 4, Class.class, 0);
        v24 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_106;
        }
        NativeSupport.raw(a1, v96, 0, MethodHandles.Lookup.class);
        v24 = env;
        if (String.class == 0) {
            // goto LABEL_106;
        }
        NativeSupport.raw(a1, v96, 1, String.class);
        v24 = env;
        if (MethodType.class == 0) {
            // goto LABEL_106;
        }
        NativeSupport.raw(a1, v96, 2, MethodType.class);
        v24 = env;
        if (Object[].class == 0) {
            // goto LABEL_106;
        }
        NativeSupport.raw(a1, v96, 3, Object[].class);
        if (MethodType.class == 0) {
            // goto LABEL_77;
        }
        if (MethodType.methodType == 0) {
            // goto LABEL_77;
        }
        v104 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_77;
        }
        if (SwitchBootstraps.class == 0) {
            // goto LABEL_77;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_77;
        }
        v108 = env;
        if (self.findStatic == 0) {
            v90 = NativeSupport.raw(a1);
            // goto LABEL_107;
        }
        NativeSupport.raw(a1, "typeSwitch");
        v89.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_77;
        }
        if (Integer.class == 0) {
            // goto LABEL_77;
        }
        v113 = env;
        if (Integer.TYPE == 0) {
            v90 = NativeSupport.raw(a1);
            // label LABEL_107:
            v130 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v90, Pl.class)) == 0) {
                    v146 = v90 instanceof Pl;
                    // label LABEL_152:
                    if (v146 != 0) {
                        // label LABEL_154:
                        if (((int)(NativeSupport.raw(64980, v294))) == 0) {
                            v195 = Object.lookup();
                            return null;
                            v197 = new Class[3];
                            v197[0] = MethodHandles.Lookup.class;
                            v197[1] = String.class;
                            v197[2] = MethodType.class;
                            v204 = MethodType.methodType();
                            return null;
                            v195.findStatic();
                            return null;
                            v209 = new Class[3];
                            v209[0] = Object.class;
                            v209[1] = Long.TYPE;
                            v209[2] = Long.TYPE;
                            v218 = MethodType.methodType();
                            v220 = new Object[3];
                            v220[0] = v195;
                            v220[1] = "N";
                            v220[2] = v218;
                            v294 = InternalUtil.invokeMethodHandle();
                            v294 = InternalUtil.spreadOf();
                            v226 = NewGlobalRef(v294);
                            v294 = sub_46EF4360ED20(a1, 64980, v226);
                        }
                        v181 = new Object[3];
                        v181[0] = v90;
                        v186 = Long.valueOf();
                        v181[1] = v186;
                        v187 = Long.valueOf();
                        v181[2] = v187;
                        v191 = InternalUtil.invokeSpread();
                        if (v191 == 0) {
                            // goto LABEL_212;
                        }
                        v192 = env;
                        // label LABEL_196:
                        NativeSupport.raw(a1);
                        return null;
                    }
                    // label LABEL_195:
                    v192 = env;
                    // goto LABEL_196;
                }
                if (((int)(NativeSupport.raw(64978, v294))) != 0) {
                    // label LABEL_110:
                    v133 = env;
                    v134 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v134[0] = v90;
                    v140 = Long.valueOf();
                    v134[1] = v140;
                    v141 = Long.valueOf();
                    v134[2] = v141;
                    v145 = InternalUtil.invokeSpread();
                    if (v145 != 0) {
                        Throw();
                    } else {
                        v239 = env;
                        if (NullPointerException.class == 0) {
                            v149 = NativeSupport.raw(a1);
                            // goto LABEL_150;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_129;
                    // goto LABEL_149;
                }
                // label LABEL_129:
                v149 = NativeSupport.exceptionOccurred();
                // label LABEL_150:
                v179 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_195;
                }
                v146 = NativeSupport.raw(a1, v149, Pl.class);
                // goto LABEL_152;
                v133 = env;
                if (Class.class == 0) {
                    // goto LABEL_149;
                }
                v151 = NativeSupport.raw(a1, 3, Class.class, 0);
                v133 = env;
                // label LABEL_149:
                v149 = NativeSupport.raw(a1);
                // goto LABEL_150;
                NativeSupport.raw(a1, v151, 2, v154);
                if (methodType == 0) {
                    // goto LABEL_129;
                }
                v158 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_129;
                }
                // goto LABEL_129;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_129;
                }
                v160 = env;
                if (self.findStatic == 0) {
                    v149 = NativeSupport.raw(a1);
                    // goto LABEL_150;
                }
                v288 = NativeSupport.raw(a1, "a");
                v148.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_129;
                }
                v165 = env;
                v166 = NativeSupport.raw(a1, 3, Class.class, 0, v288, v158, MethodHandles.Lookup.class);
                v165 = env;
                NativeSupport.raw(a1, v166, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_148;
                }
                v171 = env;
                if (Long.TYPE == 0) {
                    v177 = NativeSupport.raw(a1);
                    // goto LABEL_260;
                }
                v173 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v166[1] = v173;
                v166[2] = Long.TYPE;
                // label LABEL_148:
                // label LABEL_260:
                if ((v177 instanceof Pl) == 0) {
                    v192 = env;
                    // goto LABEL_196;
                }
                // goto LABEL_154;
                v165 = env;
                v277 = NativeSupport.raw(a1, 3, Object.class, 0, v166);
                v277[0] = v148;
                v277[1] = "N";
                v277[2] = v176;
                v294 = InternalUtil.invokeMethodHandle();
                v294 = InternalUtil.spreadOf();
                v283 = NewGlobalRef(v294);
                v294 = sub_46EF4360ED20(a1, 64978, v283);
                // goto LABEL_110;
                // goto LABEL_148;
                v177 = NativeSupport.raw(a1);
                // goto LABEL_260;
                NativeSupport.exceptionOccurred();
            } else {
                NativeSupport.raw(a1);
            }
            // goto LABEL_195;
        }
        v300 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v24 = env;
        if (Class.class == 0) {
            // goto LABEL_106;
        }
        v115 = NativeSupport.raw(a1, 2, Class.class, 0);
        v24 = env;
        if (xr.class == 0) {
            // goto LABEL_106;
        }
        NativeSupport.raw(a1, v115, 0, xr.class);
        v115[1] = Integer.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_77;
        }
        v119 = MethodType.class.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_77;
        }
        v24 = env;
        if (Object.class == 0) {
            // goto LABEL_106;
        }
        v121 = NativeSupport.raw(a1, 5, Object.class, 0, v115, v104);
        v121[0] = v89;
        v121[1] = "typeSwitch";
        v121[2] = v119;
        v121[3] = xC.class;
        v121[4] = UI.class;
        if (InternalUtil.class == 0) {
            // goto LABEL_77;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_77;
        }
        v294 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_77;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_77;
        }
        v294 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_77;
        }
        v127 = NewGlobalRef(v294);
        v294 = sub_46EF4360ED20(a1, 64951, v127);
        // label LABEL_19:
        v24 = env;
        if (Object.class == 0) {
            // label LABEL_106:
            v90 = NativeSupport.raw(a1);
            // goto LABEL_107;
        }
        v25 = NativeSupport.raw(a1, 2, Object.class, 0);
        v25[0] = v177;
        if (Integer.class == 0) {
            // goto LABEL_77;
        }
        if (Integer.class == 0) {
            // goto LABEL_77;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_77;
        }
        v29 = Integer.valueOf();
        v25[1] = v29;
        if (NativeSupport.hasException()) {
            // goto LABEL_77;
        }
        // label LABEL_77:
        v90 = NativeSupport.exceptionOccurred();
        // goto LABEL_107;
        if (((int)v177) == 0) {
            // label LABEL_198:
            v228 = arg0 instanceof xC;
            if (v228 == 0) {
                // label LABEL_209:
                // goto LABEL_210;
            }
            // label LABEL_204:
            v295 = arg0.O();
            v295 = String.valueOf(v295);
            return null;
            // label LABEL_212:
            // label LABEL_210:
            return null;
        }
        if (((int)v295) != 1) {
            return null;
        }
        if ((arg0 instanceof UI) != 0) {
            if (((int)(NativeSupport.raw(64981, v294))) == 0) {
                v241 = Object.lookup();
                return null;
                v243 = new Class[3];
                v243[0] = MethodHandles.Lookup.class;
                v243[1] = String.class;
                v243[2] = MethodType.class;
                v250 = MethodType.methodType();
                return null;
                v241.findStatic();
                v258 = new Class[3];
                v258[0] = Object.class;
                v258[1] = Long.TYPE;
                v258[2] = Long.TYPE;
                v267 = MethodType.methodType();
                v269 = new Object[3];
                v269[0] = v241;
                v269[1] = "\u00d3";
                v269[2] = v267;
                v294 = InternalUtil.invokeMethodHandle();
                v294 = InternalUtil.spreadOf();
                v275 = NewGlobalRef(v294);
                v294 = sub_46EF4360ED20(a1, 64981, v275);
            }
            v37 = new Object[3];
            v37[0] = arg0;
            v42 = Long.valueOf();
            v37[1] = v42;
            v43 = Long.valueOf();
            v37[2] = v43;
            v47 = InternalUtil.invokeSpread();
            // goto LABEL_204;
        }
        // goto LABEL_209;
    }

    // native EA: 0x46ef3fd894d0  ((Ljava/lang/String;)Z)
    // lift confidence: low
    public static boolean Z(String arg0) {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v25;
            long v26;
            long v29;
            long v31;
            long v36;
            long v37;
            long v41;
            long v42;
            long v45;
            long v47;
            long v54;
            long v62;
            long v68;
            long v71;
            long v73;
            long v79;
            long v81;
            long v83;
            long v90;
            long v95;
            long v104;
            long v106;
            long v112;
            long v120;
            long v121;

        v8 = Rf.a ^ 0x36ABF049CF53;
        if (((int)(NativeSupport.raw(64952, v120))) == 0) {
            v45 = Object.lookup();
            return false;
            v47 = new Class[3];
            v47[0] = MethodHandles.Lookup.class;
            v47[1] = String.class;
            v47[2] = MethodType.class;
            v54 = MethodType.methodType();
            v45.findStatic();
            v62 = new Class[2];
            v68 = GetStaticObjectField(Long.class);
            v62[0] = v68;
            v62[1] = Long.TYPE;
            v71 = MethodType.methodType();
            v73 = new Object[3];
            v73[0] = v45;
            v73[1] = "N";
            v73[2] = v71;
            v120 = InternalUtil.invokeMethodHandle();
            v120 = InternalUtil.spreadOf();
            v79 = NewGlobalRef(v120);
            v120 = sub_46EF4360ED20(a1, 64952, v79);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v121 = (int)(v20.booleanValue());
        if (Rf.class == 0) {
            // goto LABEL_21;
        }
        if (Rf.class == 0) {
            // goto LABEL_21;
        }
        v25 = env;
        v121 = NativeSupport.raw(a1, Rf.class, Rf.v);
        if (NativeSupport.hasException()) {
            // goto LABEL_21;
        }
        if (Set.class == 0) {
            // goto LABEL_21;
        }
        if (self.contains == 0) {
            // goto LABEL_21;
        }
        if (v121 != 0) {
            v121 = v121.contains(arg0);
            return false;
            // goto LABEL_21;
        }
        v25 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_21:
        v26 = NativeSupport.exceptionOccurred();
        // goto LABEL_22;
        v26 = NativeSupport.raw(a1);
        // label LABEL_22:
        v29 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v26, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(64953, v120))) == 0) {
                    v81 = Object.lookup();
                    return false;
                    v83 = new Class[3];
                    v83[0] = MethodHandles.Lookup.class;
                    v83[1] = String.class;
                    v83[2] = MethodType.class;
                    v90 = MethodType.methodType();
                    return false;
                    v81.findStatic();
                    return false;
                    v95 = new Class[3];
                    v95[0] = Object.class;
                    v95[1] = Long.TYPE;
                    v95[2] = Long.TYPE;
                    v104 = MethodType.methodType();
                    v106 = new Object[3];
                    v106[0] = v81;
                    v106[1] = "N";
                    v106[2] = v104;
                    v120 = InternalUtil.invokeMethodHandle();
                    v120 = InternalUtil.spreadOf();
                    v112 = NewGlobalRef(v120);
                    v120 = sub_46EF4360ED20(a1, 64953, v112);
                }
                v31 = new Object[3];
                v31[0] = v26;
                v36 = Long.valueOf();
                v31[1] = v36;
                v37 = Long.valueOf();
                v31[2] = v37;
                v41 = InternalUtil.invokeSpread();
                if (v41 == 0) {
                    return false;
                }
                v42 = env;
                // label LABEL_65:
                NativeSupport.raw(a1);
                return false;
            }
        } else {
            NativeSupport.raw(a1);
        }
        v42 = env;
        // goto LABEL_65;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3fd8a930  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3fd8a940  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3fd8b230  ((JJ)I)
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
        if (Rf.class == 0) {
            // goto LABEL_138;
        }
        if (Rf.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Rf.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Rf.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Rf.c[0] != 0) {
            // goto LABEL_7;
        }
        if (Rf.class == 0) {
            // goto LABEL_138;
        }
        if (Rf.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Rf.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Rf.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Rf.b[0] != 0) && ((Rf.b[0] instanceof String) != 0)) {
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
                    v62 = ((-37) + ((v5 >> 35) & 0x7F)) + ((((-37) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = Rf.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Rf.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Rf.b[0].toCharArray();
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
                        if (Rf.class == 0) {
                            break;
                        }
                        if (Rf.c == 0) {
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
                        if (Rf.c == 0) {
                            // goto LABEL_135;
                        }
                        Rf.c[(int)v6] = v50;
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

    // native EA: 0x46ef3fd8c0f0  (()V)
    // lift confidence: low
    private static void a() {
            long v29;
            long v31;
            long v33;
            long v35;
            long v36;
            long v38;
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
            long v61;
            long v62;
            long v63;
            long v64;
            long v65;
            long v66;
            long v67;
            long v68;
            long v69;
            long v70;
            Object[] v85 = new Object[4];
            Object[] v87 = new Object[4];
            Object[] v89 = new Object[5];
            Object[] v92 = new Object[8];
            Object[] v95 = new Object[4];
            Object[] v96 = new Object[11];

        if (((int)(NativeSupport.raw(64954, v70))) != 0) {
            if (Rf.b == 0) {
                // goto LABEL_53;
            }
        } else {
            __rdtsc();
            v29 = NativeSupport.newString(&0x7F006600260060);
            v70 = v29.intern();
            v31 = NewGlobalRef(v70);
            v70 = sub_46EF4360ED20(env, 64954, v31);
            if (Rf.b == 0) {
                // goto LABEL_53;
            }
        }
        Rf.b[0] = v70;
        Rf.b[1] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(64955, v69))) != 0) {
            if (Rf.c == 0) {
                // goto LABEL_53;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v33 = NativeSupport.newString(stack);
            v69 = v33.intern();
            v35 = NewGlobalRef(v69);
            v69 = sub_46EF4360ED20(env, 64955, v35);
            if (Rf.c == 0) {
                // goto LABEL_53;
            }
        }
        Rf.c[1] = v69;
        if (((int)(NativeSupport.raw(64956, v68))) != 0) {
        } else {
            __rdtsc();
            v36 = NativeSupport.newString(&0x65006C00200009);
            v68 = v36.intern();
            v38 = NewGlobalRef(v68);
            v68 = sub_46EF4360ED20(env, 64956, v38);
        }
        Rf.b[2] = v68;
        if (((int)(NativeSupport.raw(64957, v67))) != 0) {
        } else {
            __rdtsc();
            v39 = NativeSupport.newString(&0x1A002A007B0065);
            v67 = v39.intern();
            v41 = NewGlobalRef(v67);
            v67 = sub_46EF4360ED20(env, 64957, v41);
        }
        Rf.b[3] = v67;
        if (((int)(NativeSupport.raw(64958, v66))) != 0) {
        } else {
            __rdtsc();
            v42 = NativeSupport.newString(&0x6A00340030007D);
            v66 = v42.intern();
            v44 = NewGlobalRef(v66);
            v66 = sub_46EF4360ED20(env, 64958, v44);
        }
        Rf.b[4] = v66;
        Rf.b[5] = Integer.TYPE;
        if (((int)(NativeSupport.raw(64959, v65))) != 0) {
            if (Rf.c != 0) {
                // goto LABEL_36;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v45 = NativeSupport.newString(stack);
            v65 = v45.intern();
            v47 = NewGlobalRef(v65);
            v65 = sub_46EF4360ED20(env, 64959, v47);
            if (Rf.c != 0) {
                // label LABEL_36:
                Rf.c[5] = v65;
                if (((int)(NativeSupport.raw(64960, v64))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v48 = NativeSupport.newString(stack);
                    v64 = v48.intern();
                    v50 = NewGlobalRef(v64);
                    v64 = sub_46EF4360ED20(env, 64960, v50);
                }
                Rf.b[6] = v64;
                if (((int)(NativeSupport.raw(64961, v63))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v51 = NativeSupport.newString(stack);
                    v63 = v51.intern();
                    v53 = NewGlobalRef(v63);
                    v63 = sub_46EF4360ED20(env, 64961, v53);
                }
                Rf.b[7] = v63;
                if (((int)(NativeSupport.raw(64962, v62))) != 0) {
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
                    v54 = NativeSupport.newString(stack);
                    v62 = v54.intern();
                    v56 = NewGlobalRef(v62);
                    v62 = sub_46EF4360ED20(env, 64962, v56);
                }
                Rf.b[8] = v62;
                if (((int)(NativeSupport.raw(64963, v61))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v57 = NativeSupport.newString(stack);
                    v61 = v57.intern();
                    v59 = NewGlobalRef(v61);
                    v61 = sub_46EF4360ED20(env, 64963, v59);
                }
                Rf.b[9] = v61;
                return;
            }
        }
        // label LABEL_53:
    }

    // native EA: 0x46ef3fd8d2e0  ((JJ)Ljava/lang/Class;)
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

        v53 = Rf.a(arg0);
        v54 = v53;
        if (Rf.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= Rf.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((Rf.b[0] == 0) || (v15 = Rf.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((Rf.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (Rf.class == 0) {
            // goto LABEL_41;
        }
        if (Rf.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (Rf.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, Rf.class, Rf.c);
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
        if (Rf.class == 0) {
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
        if (Rf.class == 0) {
            // goto LABEL_41;
        }
        if (Rf.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, Rf.class, Rf.b);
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

    // native EA: 0x46ef3fd8dac0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3fd8df40  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (Rf.class == 0) {
            // goto LABEL_4;
        }
        if (Rf.a == 0) {
            // goto LABEL_4;
        }
        v30 = Rf.a(arg0);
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
                if (Rf.class == 0) {
                    // goto LABEL_4;
                }
                if (Rf.b == 0) {
                    // goto LABEL_4;
                }
                v30 = Rf.b(v30);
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

    // native EA: 0x46ef3fd8e320  ((JJ)Ljava/lang/reflect/Field;)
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

        if (Rf.class == 0) {
            // goto LABEL_4;
        }
        if (Rf.a == 0) {
            // goto LABEL_4;
        }
        v150 = Rf.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Rf.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Rf.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Rf.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Rf.b[0] != 0) {
            v16 = Rf.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Rf.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Rf.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Rf.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Rf.c[0] != 0) {
                        v150 = Rf.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Rf.c[0] != 0) {
                            v150 = Rf.c[0].substring(v151);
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
                            if (Rf.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Rf.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Rf.b(v150);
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
                            if (Rf.c[0] != 0) {
                                v150 = Rf.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Rf.c[0] != 0) {
                                    v150 = Rf.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Rf.c[0] != 0) {
                                        v150 = Rf.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Rf.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Rf.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Rf.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Rf.b == 0) {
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
                                                if (Rf.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Rf.b[(int)v151] = v124;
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
                                                        if (Rf.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Rf.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Rf.b(v150);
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
                                            if (Rf.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Rf.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(64964, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 64964, v94);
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
                                                if (((int)(NativeSupport.raw(64965, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 64965, v148);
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
                                            if (Rf.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Rf.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Rf.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Rf.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Rf.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Rf.b(&0x1BD16A07B6029);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Rf.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Rf.class == 0) {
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
        v108 = Rf.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (Rf.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Rf.b[0].getKey();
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

    // native EA: 0x46ef3fd90330  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3fd90ab0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (Rf.class == 0) {
            // goto LABEL_4;
        }
        if (Rf.a == 0) {
            // goto LABEL_4;
        }
        v37 = Rf.a(arg0);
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
                if (Rf.class == 0) {
                    // goto LABEL_4;
                }
                if (Rf.b == 0) {
                    // goto LABEL_4;
                }
                v37 = Rf.b(v37);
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

    // native EA: 0x46ef3fd90f10  ((JJ)Ljava/lang/reflect/Method;)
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

        if (Rf.class == 0) {
            // goto LABEL_4;
        }
        if (Rf.a == 0) {
            // goto LABEL_4;
        }
        v315 = Rf.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Rf.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (Rf.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= Rf.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((Rf.b[0] == 0) || (v16 = Rf.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = Rf.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (Rf.b[0] != 0) {
                v315 = Rf.b[0].getKey();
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
        if (Rf.class == 0) {
            // goto LABEL_4;
        }
        if (Rf.b == 0) {
            // goto LABEL_4;
        }
        v315 = Rf.b(v315);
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
                if (Rf.class == 0) {
                    // goto LABEL_4;
                }
                if (Rf.b == 0) {
                    // goto LABEL_4;
                }
                v315 = Rf.b(v315);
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
        if (Rf.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (Rf.a == 0) {
                // goto LABEL_4;
            }
            v315 = Rf.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (((int)(NativeSupport.raw(64966, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 64966, v105);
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
                v315 = Rf.b(&0x1BD16A07B6029);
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
                            if (Rf.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Rf.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = Rf.b(v315);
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
                        if (Rf.b == 0) {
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
                        if (Rf.b == 0) {
                            // goto LABEL_289;
                        }
                        Rf.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(64967, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 64967, v172);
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
                        if (((int)(NativeSupport.raw(64968, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 64968, v197);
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
                        if (Rf.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Rf.b[0].getName();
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
                        if (Rf.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Rf.b[0].getName();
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
                                if (((int)(NativeSupport.raw(64969, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 64969, v223);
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
                        if (Rf.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Rf.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = Rf.b(&0x1BD16A07B6029);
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
            if (Rf.class == 0) {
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

    // native EA: 0x46ef3fd94430  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 226) {
            if ((((int)v138) != 110) && (((int)v138) != 121)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 234) || (((int)v138) == 227)) {
            // label LABEL_11:
            if (Rf.class == 0) {
                // goto LABEL_22;
            }
            if (Rf.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (Rf.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, Rf.class, Rf.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (Rf.b == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, Rf.class, Rf.b);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (Rf.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, Rf.class, Rf.a, arg4);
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
                        case 110:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 227:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 234:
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
        if (Rf.class == 0) {
            // goto LABEL_22;
        }
        if (Rf.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, Rf.class, Rf.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (Rf.b == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, Rf.class, Rf.b);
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
        if (Rf.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, Rf.class, Rf.a, arg4);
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
                                if (v138 == 78) {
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
        if (((int)(NativeSupport.raw(64970, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 64970, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(64971, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 64971, v110);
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
        if (((int)(NativeSupport.raw(64973, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 64973, v113);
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

    // native EA: 0x46ef3fd96250  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = Rf.a(arg0);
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

    // native EA: 0x46ef3fd96900  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Rf.class == 0) {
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
        if (Rf.class == 0) {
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
        if (((int)(NativeSupport.raw(64972, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 64972, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(64974, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 64974, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(64975, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 64975, v79);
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
            super.<init>(v86, Rf.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3fd97ab0  (()V)
    // lift confidence: low
    private static void _b5d297b1b26dda010a4c5efb61136fe6() {
            long v14;
            long v23;
            long v28;
            long v32;
            long v34;
            int v38;
            long v41;
            long v43;
            long v44;
            long v46;
            int v47;
            int v50;
            long v57;
            long v64;
            long v66;
            int v71;
            int v74;
            int v80;
            long v81;
            long v94;
            long v95;
            long v97;
            long v106;
            int v110;
            long v111;
            long v118;
            long v120;
            int v123;
            long v124;
            int v129;
            long v131;
            long v133;
            long v185;
            long v186;
            long v187;
            long v188;
            long v197;
            long v198;
            long v199;
            long v200;
            long v201;
            int v225;
            Object[] v226 = new Object[2];
            Object[] v228 = new Object[4];
            Object[] v230 = new Object[6];
            Object[] v231 = new Object[28];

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
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v185 == 0) {
            // goto LABEL_208;
        }
        v185 = v185.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.wv == 0) {
            // goto LABEL_4;
        }
        v185 = odd.wv(v185);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Rf.class == 0) {
            // goto LABEL_4;
        }
        if (Rf.a == 0) {
            // goto LABEL_4;
        }
        Rf.a = v185;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = Rf.a ^ 0x42BD4935C53D;
        v185 = (int)(((Rf.a ^ 0x42BD4935C53D) >> 32) >>> 32);
        v185 = 10;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v185 = new Object[(int)v185];
        if (v185 == 0) {
            // goto LABEL_4;
        }
        if (Rf.b == 0) {
            // goto LABEL_4;
        }
        Rf.b = v185;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v185 = 10;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v185 = new String[(int)v185];
        if (v185 == 0) {
            // goto LABEL_4;
        }
        if (Rf.c == 0) {
            // goto LABEL_4;
        }
        Rf.c = v185;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Rf.a == 0) {
            // goto LABEL_4;
        }
        Rf.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(64976, v201))) != 0) {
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
            v201 = v41.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v43 = NewGlobalRef(v201);
            v23 = sub_46EF4360ED20(env, 64976, v43);
        }
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (Cipher.getInstance == 0) {
            // goto LABEL_4;
        }
        v185 = Cipher.getInstance(v23);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v186 = (int)(((int)(v185 >>> 32)) >>> 32);
        v186 = 2;
        if (((int)(NativeSupport.raw(64977, v200))) != 0) {
        } else {
            __rdtsc();
            v44 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v200 = v44.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v46 = NewGlobalRef(v200);
            v28 = sub_46EF4360ED20(env, 64977, v46);
        }
        v187.m256i_i64[0] = v28;
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_4;
        }
        if (SecretKeyFactory.getInstance == 0) {
            // goto LABEL_4;
        }
        v187.m256i_i64[0] = SecretKeyFactory.getInstance(v187);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v187.m256i_i32[2] = 8;
        v32 = new byte[8];
        v187.m256i_i64[1] = v32;
        if (v32 == 0) {
            // goto LABEL_4;
        }
        v187.m256i_i64[2] = v32;
        v187.m256i_i32[6] = 0;
        v34 = HIBYTE(Rf.a);
        v188 = (int)(((int)(v34 >>> 32)) >>> 32);
        v188 = (byte)v34;
        if ((v187.m256i_i32[6] >= v32.length) || (v187.m256i_i32[6] < 0)) {
            // label LABEL_211:
            // label LABEL_209:
            // goto LABEL_4;
        }
        NativeSupport.setByteArrayRegion(v32, v187.m256i_u32[6], 1, v188);
        do {
            v187.m256i_i64[2] = v187.m256i_i64[1];
            v187.m256i_i32[6] = 1;
            v188 = (int)((byte)(((long)(v14 << 8)) >> 56));
            if (v187.m256i_i64[1] == 0) {
                // goto LABEL_208;
            }
            v50 = v187.m256i_i64[1].length;
            if ((v187.m256i_i32[6] >= v50) || (v187.m256i_i32[6] < 0)) {
                // goto LABEL_211;
            }
            NativeSupport.setByteArrayRegion(v187.m256i_i64[1], v187.m256i_u32[6], 1, v188);
            if (0 < 0xFF) {
                v47 = 0 + 1;
            } else {
                v225 = *v187.m256i_i8;
                *v187.m256i_i8 = v225;
            }
            v187.m256i_i32[4] = ++v38;
            v187.m256i_i32[6] = 8;
        } while (8 != 64);
        if (DESKeySpec.class == 0) {
            // goto LABEL_4;
        }
        v187.m256i_i64[2] = new DESKeySpec();
        if (v187.m256i_i64[2] == 0) {
            // goto LABEL_4;
        }
        *(v187.m256i_u64[2]) = *(v187.m256i_u64[1]);
        v187.m256i_i64[1] = v187.m256i_i64[3];
        v187.m256i_i64[2] = v187.m256i_i64[3];
        v187.m256i_i64[3] = v187.m256i_i64[2];
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v187.m256i_i64[2] == 0) {
            // goto LABEL_208;
        }
        super.<init>(v187.m256i_u64[3]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_4;
        }
        if (self.generateSecret == 0) {
            // goto LABEL_4;
        }
        if (v187.m256i_i64[0] == 0) {
            // goto LABEL_208;
        }
        v187.m256i_i64[0] = v187.m256i_i64[0].generateSecret(v187.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_4;
        }
        v57 = new IvParameterSpec();
        v187.m256i_i64[1] = v57;
        if (v57 == 0) {
            // goto LABEL_4;
        }
        v187.m256i_i64[2] = v57;
        v187.m256i_i32[6] = 8;
        v187.m256i_i64[3] = new byte[8];
        if (v187.m256i_i64[3] == 0) {
            // goto LABEL_4;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v187.m256i_i64[2] == 0) {
            // goto LABEL_208;
        }
        super.<init>(v187.m256i_u64[3]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Cipher.class == 0) {
            // goto LABEL_4;
        }
        if (self.init == 0) {
            // goto LABEL_4;
        }
        if (v185 == 0) {
            // label LABEL_208:
            // goto LABEL_209;
        }
        v185.init(v186);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v185 = 13;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v64 = new String[(int)v185];
        if (v64 == 0) {
            // goto LABEL_4;
        }
        v185 = 0;
        if (((int)(NativeSupport.raw(64979, v199))) != 0) {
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
            v131 = NativeSupport.newString(stack);
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v199 = v131.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v133 = NewGlobalRef(v199);
            v66 = sub_46EF4360ED20(env, 64979, v133);
        }
        v185 = sub_46EF4360F510(env, v66);
        while (2) {
            v80 = (-1) + 1;
            v186 = (-1) + 1;
            v81 = (int)(((int)(v186 >>> 32)) >>> 32);
            v187.m256i_i32[2] = 8;
            v81 = (8 + (-1)) + 1;
            v187.m256i_i64[0] = v81;
            if (v66 != 0) {
                v185 = v66.substring(v186);
                while (1) {
                    v186 = -1;
                    if (((int)(NativeSupport.raw(64985, v197))) != 0) {
                    } else {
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
                        v197 = v95.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v97 = NewGlobalRef(v197);
                        v94 = sub_46EF4360ED20(env, 64985, v97);
                    }
                    v187.m256i_i64[0] = v94;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.getBytes == 0) {
                        // goto LABEL_4;
                    }
                    if (v185 == 0) {
                        // goto LABEL_208;
                    }
                    v186 = v185.getBytes(v187);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v187.m256i_i64[0] = v186;
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.doFinal == 0) {
                        // goto LABEL_4;
                    }
                    if (v185 == 0) {
                        // goto LABEL_208;
                    }
                    v186 = v185.doFinal(v187);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Rf.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Rf.a == 0) {
                        // goto LABEL_4;
                    }
                    v186 = Rf.a(v186);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.intern == 0) {
                        // goto LABEL_4;
                    }
                    if (v186 == 0) {
                        // goto LABEL_208;
                    }
                    v186 = v186.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (0 >= 0xFF) {
                        v106 = v186;
                    } else {
                        v110 = 0 + 1;
                    }
                    v187.m256i_i32[0] = 0;
                    v187.m256i_i64[0] = v186;
                    if (((int)v106) != 0) {
                        break;
                    }
                    if (v64 == 0) {
                        // goto LABEL_208;
                    }
                    v64[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v185 = v80 + 8;
                    if ((v80 + 8) >= v185) {
                        v187.m256i_i32[0] = 10;
                        if ((v187.m256i_i32[0] < v64.length) && (v187.m256i_i32[0] >= 0)) {
                            if (Rf.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Rf.Y == 0) {
                                // goto LABEL_4;
                            }
                            Rf.Y = v64[0];
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v187.m256i_i32[0] = 3;
                            if (v64 == 0) {
                                // goto LABEL_208;
                            }
                            if ((v187.m256i_i32[0] < v64.length) && (v187.m256i_i32[0] >= 0)) {
                                if (Rf.u == 0) {
                                    // goto LABEL_4;
                                }
                                Rf.u = v64[0];
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v187.m256i_i32[0] = 7;
                                if (v64 == 0) {
                                    // goto LABEL_208;
                                }
                                if ((v187.m256i_i32[0] < v64.length) && (v187.m256i_i32[0] >= 0)) {
                                    if (Rf.d == 0) {
                                        // goto LABEL_4;
                                    }
                                    Rf.d = v64[0];
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v187.m256i_i32[0] = 5;
                                    if (v64 == 0) {
                                        // goto LABEL_208;
                                    }
                                    if ((v187.m256i_i32[0] < v64.length) && (v187.m256i_i32[0] >= 0)) {
                                        if (Rf.r == 0) {
                                            // goto LABEL_4;
                                        }
                                        Rf.r = v64[0];
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v187.m256i_i32[0] = 0;
                                        if (v64 == 0) {
                                            // goto LABEL_208;
                                        }
                                        if ((v187.m256i_i32[0] < v64.length) && (v187.m256i_i32[0] >= 0)) {
                                            if (Rf.T == 0) {
                                                // goto LABEL_4;
                                            }
                                            Rf.T = v64[0];
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v187.m256i_i32[0] = 9;
                                            if (v64 == 0) {
                                                // goto LABEL_208;
                                            }
                                            if ((v187.m256i_i32[0] < v64.length) && (v187.m256i_i32[0] >= 0)) {
                                                if (Rf.t == 0) {
                                                    // goto LABEL_4;
                                                }
                                                Rf.t = v64[0];
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v187.m256i_i32[0] = 2;
                                                if (v64 == 0) {
                                                    // goto LABEL_208;
                                                }
                                                if ((v187.m256i_i32[0] < v64.length) && (v187.m256i_i32[0] >= 0)) {
                                                    if (Rf.X == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    Rf.X = v64[0];
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v187.m256i_i32[0] = 4;
                                                    if (v64 == 0) {
                                                        // goto LABEL_208;
                                                    }
                                                    if ((v187.m256i_i32[0] < v64.length) && (v187.m256i_i32[0] >= 0)) {
                                                        if (Rf.M == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        Rf.M = v64[0];
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        v187.m256i_i32[0] = 1;
                                                        if (v64 == 0) {
                                                            // goto LABEL_208;
                                                        }
                                                        if ((v187.m256i_i32[0] < v64.length) && (v187.m256i_i32[0] >= 0)) {
                                                            Rf.n = v64[0];
                                                            v186 = 6;
                                                            if (((int)v186) >= v64.length) {
                                                                // goto LABEL_211;
                                                            }
                                                            if (((int)v186) < 0) {
                                                                // goto LABEL_211;
                                                            }
                                                            v185 = v64[v186];
                                                            v187.m256i_i32[0] = 11;
                                                            if (v187.m256i_i32[0] >= v64.length) {
                                                                // goto LABEL_211;
                                                            }
                                                            if (v187.m256i_i32[0] < 0) {
                                                                // goto LABEL_211;
                                                            }
                                                            v186 = v64[v186];
                                                            v187.m256i_i64[0] = v64;
                                                            v187.m256i_i32[2] = 8;
                                                            if (v187.m256i_i32[2] >= v64.length) {
                                                                // goto LABEL_211;
                                                            }
                                                            if (v187.m256i_i32[2] < 0) {
                                                                // goto LABEL_211;
                                                            }
                                                            v187.m256i_i64[0] = v64[v186];
                                                            v187.m256i_i64[1] = v64;
                                                            v187.m256i_i32[4] = 12;
                                                            if ((v187.m256i_i32[4] >= v64.length) || (v187.m256i_i32[4] < 0)) {
                                                                // goto LABEL_211;
                                                            }
                                                            v187.m256i_i64[1] = v64[v186];
                                                            v185 = Set.of(v185);
                                                            Rf.v = v185;
                                                            // goto LABEL_4;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        // goto LABEL_211;
                    }
                    v186 = v80 + 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.charAt == 0) {
                        // goto LABEL_4;
                    }
                    if (v66 == 0) {
                        // goto LABEL_208;
                    }
                    v185 = v66.charAt(v186);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (v110 != 255) {
                        ++v110;
                        // label LABEL_134:
                        // goto LABEL_135;
                    }
                    // label LABEL_135:
                    v123 = v185 + 1;
                    v186 = v123;
                    v124 = (int)(((int)(v186 >>> 32)) >>> 32);
                    v187.m256i_i32[2] = v185;
                    v124 = v185 + v123;
                    v187.m256i_i64[0] = v124;
                    if (v66 == 0) {
                        // goto LABEL_208;
                    }
                    v185 = v66.substring(v186);
                    v74 = 0 + 1;
                    continue;
                    // goto LABEL_4;
                }
                if (v64 == 0) {
                    // goto LABEL_208;
                }
                v64[v186] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    break;
                }
                v185 = v80 + 8;
                v186 = __PAIR64__((int)(v185 >>> 32), v185);
                if ((v80 + 8) < v185) {
                    v186 = v80 + 8;
                    if (v66 == 0) {
                        // goto LABEL_208;
                    }
                    v185 = v66.charAt(v186);
                    v129 = 0 + 1;
                    v71 = 0 + 1;
                    v74 = 0 + 1;
                    if (0 == 255) {
                    }
                    continue;
                    break;
                }
                if (((int)(NativeSupport.raw(64982, v198))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v118 = NativeSupport.newString(stack);
                    if (String.class == 0) {
                        break;
                    }
                    if (self.intern == 0) {
                        break;
                    }
                    v198 = v118.intern();
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    v120 = NewGlobalRef(v198);
                    v111 = sub_46EF4360ED20(env, 64982, v120);
                }
                v185 = sub_46EF4360F510(env, v111);
                if (NativeSupport.hasException()) {
                    break;
                }
                // goto LABEL_134;
                break;
            }
            // goto LABEL_208;
            break;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
