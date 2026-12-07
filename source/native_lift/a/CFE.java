package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CFE
public class CFE {

    private static long e; // J
    private Map D; // Ljava/util/Map;
    private Map d; // Ljava/util/Map;
    private m6 j; // La/m6;
    private Map z; // Ljava/util/Map;
    private int s; // I
    private int C; // I
    private Fy k; // La/Fy;
    private static AY[] x; // [La/AY;
    private static long a; // J
    private static String b; // Ljava/lang/String;
    private static long[] c; // [J
    private static ConcurrentMap f; // Ljava/util/concurrent/ConcurrentMap;
    private static Map g; // Ljava/util/Map;
    private static long[] h; // [J
    private static ConcurrentMap i; // Ljava/util/concurrent/ConcurrentMap;
    private static Map l; // Ljava/util/Map;
    private static Object[] m; // [Ljava/lang/Object;
    private static String[] n; // [Ljava/lang/String;

    public CFE() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef372a1760  ((La/Yw;)V)
    // lift confidence: low
    public void m(Yw arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x2, CallObjectMethodA x3, CallStaticObjectMethodA x3, CallVoidMethodA x1, ExceptionCheck x565, ExceptionClear x57, ExceptionOccurred x114, GetIntField x3, GetObjectField x8, GetStaticLongField x1, GetStaticObjectField x120, IsInstanceOf x52, NewGlobalRef x52, NewObjectArray x209, NewStringUTF x105, PopLocalFrame x1, SetIntField x3, SetObjectArrayElement x597, SetObjectField x1, 
        return;
    }

    // native EA: 0x46ef372c15a0  ((La/JL;)V)
    // lift confidence: low
    public void C(JL arg0) {
            long v11;
            long v16;
            long v17;
            long v21;
            long v23;
            long v29;
            long v30;
            long v34;
            long v38;
            long v40;
            long v43;
            long v48;
            long v52;
            long v58;
            long v61;
            long v63;
            long v69;
            long v72;
            long v75;
            long v80;
            long v83;
            long v86;
            long v94;
            long v96;
            long v100;
            long v106;
            long v108;
            long v111;
            long v112;
            long v118;
            long v119;
            long v123;
            long v125;
            long v126;
            long v128;
            long v130;
            long v138;
            long v140;
            long v144;
            long v145;
            long v150;
            long v152;
            long v156;
            long v157;
            long v159;
            long v161;
            long v167;
            long v168;
            long v172;
            long v174;
            long v176;
            long v184;
            long v188;
            long v191;
            long v199;
            long v201;
            long v207;
            long v209;
            long v211;
            long v217;
            long v224;
            long v229;
            long v230;
            long v231;
            long v233;
            long v236;
            long v237;

        v236 = CFE.a ^ 0x4FB108EDA4F9;
        v233 = CFE.a ^ 0x4FB108EDA4F9;
        if (((int)(NativeSupport.raw(90469, v229))) == 0) {
            v38 = Object.lookup();
            return;
            v40 = new Class[3];
            v43 = env;
            NativeSupport.raw(a1, v40, 0, MethodHandles.Lookup.class);
            v40[1] = String.class;
            v40[2] = MethodType.class;
            v48 = MethodType.methodType();
            v231 = v38.findStatic();
            return;
            v52 = new Class[2];
            v58 = GetStaticObjectField(Long.class);
            v52[0] = v58;
            v52[1] = Long.TYPE;
            v61 = MethodType.methodType();
            v63 = new Object[3];
            v63[0] = v38;
            v63[1] = "\u00c2";
            v63[2] = v61;
            v229 = InternalUtil.invokeMethodHandle();
            v229 = InternalUtil.spreadOf();
            v69 = NewGlobalRef(v229);
            v229 = sub_46EF4360ED20(a1, 90469, v69);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(90470, v229))) == 0) {
            v230 = Object.lookup();
            return;
            v72 = new Class[3];
            v75 = env;
            NativeSupport.raw(a1, v72, 0, MethodHandles.Lookup.class);
            v72[1] = String.class;
            v72[2] = MethodType.class;
            v80 = MethodType.methodType();
            return;
            v237 = v230.findStatic();
            return;
            v83 = new Class[3];
            v86 = env;
            NativeSupport.raw(a1, v83, 0, Object.class);
            v83[1] = Long.TYPE;
            v83[2] = Long.TYPE;
            v94 = MethodType.methodType();
            v96 = new Object[3];
            v96[0] = v230;
            v96[1] = aWd;
            v96[2] = v94;
            v229 = InternalUtil.invokeMethodHandle();
            v229 = InternalUtil.spreadOf();
            v100 = NewGlobalRef(v229);
            v229 = sub_46EF4360ED20(a1, 90470, v100);
        }
        v23 = new Object[3];
        v23[0] = arg0;
        v29 = Long.valueOf();
        v23[1] = v29;
        v30 = Long.valueOf();
        v23[2] = v30;
        v34 = InternalUtil.invokeSpread();
        if (v21 != 0) {
            // goto LABEL_26;
        }
        if ((v34 == 0) || ((v34 instanceof CEs) == 0)) {
            return;
        }
        // label LABEL_26:
        if ((v34 instanceof CEs) == 0) {
            // goto LABEL_90;
        }
        self.x(v34);
        return;
        // label LABEL_147:
        // label LABEL_90:
        return;
        v106 = NativeSupport.exceptionOccurred();
        v108 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_177;
        }
        if ((NativeSupport.raw(a1, v106, Pl.class)) == 0) {
            if ((v106 instanceof Pl) != 0) {
                // goto LABEL_135;
            }
            // goto LABEL_177;
        }
        if (((int)(NativeSupport.raw(90471, v229))) != 0) {
            // label LABEL_95:
            v111 = env;
            v112 = NativeSupport.raw(a1, 3, Object.class, 0, v23);
            v112[0] = v106;
            if (Long.class == 0) {
                // goto LABEL_112;
            }
            if (Long.class == 0) {
                // goto LABEL_112;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_112;
            }
            v118 = Long.valueOf();
            v112[1] = v118;
            if (NativeSupport.hasException()) {
                // goto LABEL_112;
            }
            v119 = Long.valueOf();
            v112[2] = v119;
            if (NativeSupport.hasException()) {
                // goto LABEL_112;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_112;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_112;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_112;
            }
            v123 = InternalUtil.invokeSpread();
            v125 = env;
            if (NativeSupport.hasException()) {
                v126 = NativeSupport.raw(a1);
                // goto LABEL_133;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_112;
            }
            if (v123 != 0) {
                Throw(v123);
                // goto LABEL_112;
            }
            v209 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_112;
            v126 = NativeSupport.raw(a1);
            // label LABEL_133:
            v159 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v126, Pl.class)) != 0) {
                    // goto LABEL_135;
                }
            } else {
                NativeSupport.raw(a1);
            }
            // goto LABEL_177;
            // label LABEL_132:
            v126 = NativeSupport.raw(a1);
            // goto LABEL_133;
        }
        if (Object.class == 0) {
            // goto LABEL_112;
        }
        if (lookup == 0) {
            // goto LABEL_112;
        }
        v128 = Object.lookup();
        // goto LABEL_112;
        v111 = env;
        if (Class.class == 0) {
            // goto LABEL_132;
        }
        v130 = NativeSupport.raw(a1, 3, Class.class, 0);
        v111 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_132;
        }
        NativeSupport.raw(a1, v130, 0, MethodHandles.Lookup.class);
        v111 = env;
        if (String.class == 0) {
            // goto LABEL_132;
        }
        NativeSupport.raw(a1, v130, 1, String.class);
        v111 = env;
        if (MethodType.class == 0) {
            // goto LABEL_132;
        }
        NativeSupport.raw(a1, v130, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_112;
        }
        v138 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_112;
        }
        // goto LABEL_112;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_112;
        }
        v140 = env;
        if (self.findStatic == 0) {
            v126 = NativeSupport.raw(a1);
            // goto LABEL_133;
        }
        v224 = NativeSupport.raw(a1, "c");
        v128.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_112:
            v126 = NativeSupport.exceptionOccurred();
            // goto LABEL_133;
        }
        if (Pl.class == 0) {
            v172 = NativeSupport.exceptionOccurred();
            // goto LABEL_146;
        }
        v144 = env;
        v145 = NativeSupport.raw(a1, 3, Class.class, 0, v224, v138, MethodHandles.Lookup.class);
        v144 = env;
        NativeSupport.raw(a1, v145, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_131:
            v157 = NativeSupport.exceptionOccurred();
            // goto LABEL_195;
        }
        v150 = env;
        if (Long.TYPE == 0) {
            v157 = NativeSupport.raw(a1);
            // goto LABEL_195;
        }
        v152 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v145[1] = v152;
        v145[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_131;
        }
        v156 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_131;
        }
        v144 = env;
        v211 = NativeSupport.raw(a1, 3, Object.class, 0, v145);
        v211[0] = v128;
        v211[1] = "\u00c2";
        v211[2] = v156;
        v229 = InternalUtil.invokeMethodHandle();
        v229 = InternalUtil.spreadOf();
        v217 = NewGlobalRef(v229);
        v229 = sub_46EF4360ED20(a1, 90471, v217);
        // goto LABEL_95;
        // goto LABEL_131;
        v157 = NativeSupport.raw(a1);
        // label LABEL_195:
        if ((v157 instanceof Pl) != 0) {
            // label LABEL_135:
            if (((int)(NativeSupport.raw(90472, v229))) == 0) {
                v174 = Object.lookup();
                return;
                v176 = new Class[3];
                v176[0] = MethodHandles.Lookup.class;
                v176[1] = String.class;
                v176[2] = MethodType.class;
                v184 = MethodType.methodType();
                return;
                v174.findStatic();
                return;
                v188 = new Class[3];
                v191 = env;
                NativeSupport.raw(a1, v188, 0, Object.class);
                v188[1] = Long.TYPE;
                v188[2] = Long.TYPE;
                v199 = MethodType.methodType();
                v201 = new Object[3];
                v201[0] = v174;
                v201[1] = "\u00c2";
                v201[2] = v199;
                v229 = InternalUtil.invokeMethodHandle();
                v229 = InternalUtil.spreadOf();
                v207 = NewGlobalRef(v229);
                v229 = sub_46EF4360ED20(a1, 90472, v207);
            }
            v161 = new Object[3];
            v161[0] = v157;
            v167 = Long.valueOf();
            v161[1] = v167;
            v168 = Long.valueOf();
            v161[2] = v168;
            v172 = InternalUtil.invokeSpread();
            if (v172 == 0) {
                // goto LABEL_147;
            }
            // label LABEL_146:
            Throw(v172);
            return;
        }
        // label LABEL_177:
        Throw(v157);
    }

    // native EA: 0x46ef372c3be0  ((La/Yo;)V)
    // lift confidence: low
    public void X(Yo arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x1, CallVoidMethodA x2, ExceptionCheck x175, ExceptionClear x10, ExceptionOccurred x20, GetStaticLongField x1, GetStaticObjectField x45, IsInstanceOf x11, NewGlobalRef x17, NewObjectArray x72, NewStringUTF x36, SetObjectArrayElement x212, Throw x3, ThrowNew x4
        return;
    }

    // native EA: 0x46ef372ce0c0  ((La/Yr;)V)
    // lift confidence: high
    public void t(Yr arg0) {
        if (self != 0) {
            self.K();
        }
    }

    // native EA: 0x46ef372ce190  ((La/CEs;)V)
    // lift confidence: low
    public void w(CEs arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v27;
            long v31;
            long v34;
            long v36;
            long v39;
            long v45;
            long v48;
            long v54;
            long v57;
            long v59;
            long v65;
            long v67;
            long v68;
            long v71;
            long v73;
            long v74;
            long v80;
            long v81;
            long v85;
            long v87;
            long v88;
            byte v90;
            long v91;
            long v93;
            long v94;
            long v101;
            long v103;
            long v108;
            long v109;
            long v114;
            long v116;
            long v119;
            long v120;
            long v126;
            long v132;
            long v143;
            long v148;
            long v149;
            long v151;
            long v156;
            long v164;
            long v168;
            long v171;
            long v175;
            long v181;
            long v183;
            long v184;
            long v186;
            long v189;
            long v192;
            long v197;
            long v198;
            long v202;
            long v203;
            long v206;
            long v208;
            long v215;
            long v220;
            long v229;
            long v231;
            long v237;
            long v240;
            long v242;
            long v248;
            long v253;
            long v255;
            long v261;
            long v262;
            long v263;
            long v266;
            long v267;

        v9 = CFE.a ^ 0x38F4E86D1A1;
        if (((int)(NativeSupport.raw(90487, v261))) == 0) {
            v34 = Object.lookup();
            return;
            v36 = new Class[3];
            v39 = env;
            NativeSupport.raw(a1, v36, 0, MethodHandles.Lookup.class);
            v36[1] = String.class;
            v36[2] = MethodType.class;
            v45 = MethodType.methodType();
            v262 = v34.findStatic();
            return;
            v48 = new Class[2];
            v54 = GetStaticObjectField(Long.class);
            v48[0] = v54;
            v48[1] = Long.TYPE;
            v57 = MethodType.methodType();
            v59 = new Object[3];
            v59[0] = v34;
            v59[1] = "\u00c2";
            v59[2] = v57;
            v261 = InternalUtil.invokeMethodHandle();
            v261 = InternalUtil.spreadOf();
            v65 = NewGlobalRef(v261);
            v261 = sub_46EF4360ED20(a1, 90487, v65);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        return;
        if (self == 0) {
            v67 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_118;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_67;
            }
        }
        if (CFE.class == 0) {
            // goto LABEL_67;
        }
        if (self.j == 0) {
            // goto LABEL_67;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_67;
        }
        if (m6.class == 0) {
            // goto LABEL_67;
        }
        if (self.c == 0) {
            // goto LABEL_67;
        }
        if (self.j != 0) {
            self.j.c(arg0);
            if (NativeSupport.hasException()) {
                // goto LABEL_67;
            }
            // label LABEL_25:
            if (v21 != 0) {
                // label LABEL_29:
                if (((int)(NativeSupport.raw(90507, v261))) == 0) {
                    v126 = Object.lookup();
                    v132 = new Class[2];
                    v132[0] = Object.class;
                    v132[1] = Object.class;
                    v262 = MethodType.methodType();
                    v143 = new Class[3];
                    v143[0] = CEs.class;
                    v143[1] = String.class;
                    v143[2] = Consumer.class;
                    v255 = (int)(((int)(v143 >>> 32)) >>> 32);
                    v148 = MethodType.methodType();
                    v255 = 6;
                    v149 = MethodHandleNatives.linkMethodHandleConstant();
                    v151 = new Class[2];
                    v151[0] = String.class;
                    v151[1] = Consumer.class;
                    v266 = MethodType.methodType();
                    return;
                    v156 = new Class[6];
                    v156[0] = MethodHandles.Lookup.class;
                    v156[1] = String.class;
                    v156[2] = MethodType.class;
                    v156[3] = MethodType.class;
                    v156[4] = MethodHandle.class;
                    v156[5] = MethodType.class;
                    v164 = MethodType.methodType();
                    return;
                    v267 = v126.findStatic();
                    return;
                    v168 = new Class[1];
                    v168[0] = CEs.class;
                    v171 = MethodType.methodType();
                    v175 = new Object[6];
                    v175[0] = v126;
                    v175[1] = "accept";
                    v175[2] = v171;
                    v175[3] = v262;
                    v175[4] = v149;
                    v175[5] = v266;
                    v261 = InternalUtil.invokeMethodHandle();
                    v261 = InternalUtil.spreadOf();
                    v181 = NewGlobalRef(v261);
                    v261 = sub_46EF4360ED20(a1, 90507, v181);
                }
                v27 = new Object[1];
                v27[0] = arg0;
                v31 = InternalUtil.invokeSpread();
                if (self.d != 0) {
                    self.d.forEach(v31);
                    return;
                }
                // goto LABEL_236;
            }
            if (self.d != 0) {
                v263 = self.d.containsKey(arg0);
                if (((int)v263) == 0) {
                    return;
                }
                // label LABEL_125:
                // goto LABEL_29;
                // goto LABEL_87;
                v240 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_125;
                // label LABEL_87:
                v88 = NativeSupport.exceptionOccurred();
                // goto LABEL_88;
                v88 = NativeSupport.raw(a1);
                // label LABEL_88:
                v71 = env;
                v90 = NativeSupport.raw(a1, v88, Pl.class);
                // goto LABEL_90;
                // goto LABEL_205;
            } else {
                v183 = env;
                if (NullPointerException.class == 0) {
                    v184 = NativeSupport.raw(a1);
                    // goto LABEL_182;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v184 = NativeSupport.exceptionOccurred();
            // label LABEL_182:
            v186 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_186;
            }
            if ((NativeSupport.raw(a1, v184, Pl.class)) == 0) {
                v90 = v184 instanceof Pl;
                // label LABEL_90:
                if (v90 == 0) {
                    // goto LABEL_206;
                }
                // goto LABEL_192;
            }
            // label LABEL_70:
            if (((int)(NativeSupport.raw(90503, v261))) != 0) {
                // goto LABEL_71;
            }
            if (Object.class == 0) {
                // goto LABEL_87;
            }
            if (lookup == 0) {
                // goto LABEL_87;
            }
            v87 = Object.lookup();
            // goto LABEL_87;
            v93 = env;
            v94 = NativeSupport.raw(a1, 3, Class.class, 0);
            v93 = env;
            NativeSupport.raw(a1, v94, 0, MethodHandles.Lookup.class);
            v93 = env;
            NativeSupport.raw(a1, v94, 1, String.class);
            v93 = env;
            NativeSupport.raw(a1, v94, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_87;
            }
            v101 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            // goto LABEL_87;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_87;
            }
            v103 = env;
            if (self.findStatic == 0) {
                v88 = NativeSupport.raw(a1);
                // goto LABEL_88;
            }
            v253 = NativeSupport.raw(a1, "c");
            v87.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            v108 = env;
            v109 = NativeSupport.raw(a1, 3, Class.class, 0, v253, v101);
            v108 = env;
            NativeSupport.raw(a1, v109, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_111;
            }
            v114 = env;
            if (Long.TYPE == 0) {
                v120 = NativeSupport.raw(a1);
                // goto LABEL_254;
            }
            v116 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v109[1] = v116;
            v109[2] = Long.TYPE;
            // label LABEL_111:
            // label LABEL_254:
            if ((v120 instanceof Pl) == 0) {
                v203 = env;
                // goto LABEL_207;
            }
            // goto LABEL_193;
            v108 = env;
            v242 = NativeSupport.raw(a1, 3, Object.class, 0, v109);
            v242[0] = v87;
            v242[1] = "\u00c2";
            v242[2] = v119;
            v261 = InternalUtil.invokeMethodHandle();
            v261 = InternalUtil.spreadOf();
            v248 = NewGlobalRef(v261);
            v261 = sub_46EF4360ED20(a1, 90503, v248);
            // label LABEL_71:
            v73 = env;
            if (Object.class == 0) {
                v91 = NativeSupport.raw(a1);
                // goto LABEL_190;
            }
            v74 = NativeSupport.raw(a1, 3, Object.class, 0, v11);
            v74[0] = v120;
            v80 = Long.valueOf();
            v74[1] = v80;
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            v81 = Long.valueOf();
            v74[2] = v81;
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            v85 = InternalUtil.invokeSpread();
            if (v85 != 0) {
                Throw();
            } else {
                v189 = env;
                if (NullPointerException.class == 0) {
                    v91 = NativeSupport.raw(a1);
                    // label LABEL_190:
                    v71 = env;
                    if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                        // label LABEL_192:
                        // label LABEL_193:
                        if (((int)(NativeSupport.raw(90506, v261))) == 0) {
                            v206 = Object.lookup();
                            return;
                            v208 = new Class[3];
                            v208[0] = MethodHandles.Lookup.class;
                            v208[1] = String.class;
                            v208[2] = MethodType.class;
                            v215 = MethodType.methodType();
                            return;
                            v206.findStatic();
                            return;
                            v220 = new Class[3];
                            v220[0] = Object.class;
                            v220[1] = Long.TYPE;
                            v220[2] = Long.TYPE;
                            v229 = MethodType.methodType();
                            v231 = new Object[3];
                            v231[0] = v206;
                            v231[1] = "\u00c2";
                            v231[2] = v229;
                            v261 = InternalUtil.invokeMethodHandle();
                            v261 = InternalUtil.spreadOf();
                            v237 = NewGlobalRef(v261);
                            v261 = sub_46EF4360ED20(a1, 90506, v237);
                        }
                        v192 = new Object[3];
                        v192[0] = v91;
                        v197 = Long.valueOf();
                        v192[1] = v197;
                        v198 = Long.valueOf();
                        v192[2] = v198;
                        v202 = InternalUtil.invokeSpread();
                        if (v202 == 0) {
                            // label LABEL_236:
                            return;
                        }
                        v203 = env;
                        // label LABEL_207:
                        NativeSupport.raw(a1);
                        return;
                    }
                    // label LABEL_206:
                    v203 = env;
                    // goto LABEL_207;
                    // label LABEL_205:
                    NativeSupport.raw(a1);
                    // goto LABEL_206;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v91 = NativeSupport.exceptionOccurred();
            // goto LABEL_190;
            // goto LABEL_111;
            v120 = NativeSupport.raw(a1);
            // goto LABEL_254;
            NativeSupport.exceptionOccurred();
            // label LABEL_186:
            // goto LABEL_206;
            v88 = NativeSupport.raw(a1);
            // goto LABEL_88;
            // goto LABEL_67;
            v67 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_25;
            // label LABEL_67:
            v68 = NativeSupport.exceptionOccurred();
            // label LABEL_68:
            v71 = env;
            if (Pl.class == 0) {
                // goto LABEL_205;
            }
            if ((NativeSupport.raw(a1, v68, Pl.class)) == 0) {
                // goto LABEL_206;
            }
            // goto LABEL_70;
        } else {
            v67 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_67;
        }
        // label LABEL_118:
        v68 = NativeSupport.raw(a1);
        // goto LABEL_68;
    }

    // native EA: 0x46ef372d1070  ((Ljava/lang/String;Ljava/util/function/Consumer;)V)
    // lift confidence: high
    public void P(String arg0, Consumer arg1) {
            long v14;

        if (self.z != 0) {
            v14 = self.z.put(arg0, arg1);
        }
    }

    // native EA: 0x46ef372d1240  ((Ljava/lang/String;)V)
    // lift confidence: high
    public void D(String arg0) {
            long v12;

        if (self.z != 0) {
            v12 = self.z.remove(arg0);
        }
    }

    // native EA: 0x46ef372d1410  ((DDD)V)
    // lift confidence: low
    public void x(double arg0, double arg1, double arg2) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallNonvirtualVoidMethodA x1, CallObjectMethodA x3, CallStaticObjectMethodA x4, CallVoidMethodA x2, ExceptionCheck x335, ExceptionClear x29, ExceptionOccurred x59, GetIntField x2, GetObjectField x3, GetStaticLongField x1, GetStaticObjectField x72, IsInstanceOf x31, IsSameObject x1, NewGlobalRef x30, NewObjectArray x121, NewStringUTF x60, PopLocalFrame x1, SetObjectArrayElement x355
        return;
    }

    // native EA: 0x46ef372e4b50  (([Ljava/lang/Object;)La/CEs;)
    // lift confidence: low
    private CEs E(Object[] arg0) {
            byte v8;
            double v11;
            byte v17;
            long v19;
            byte v23;
            double v26;
            double v28;
            byte v31;
            long v36;
            long v41;
            long v44;
            long v45;
            long v50;
            long v55;
            long v56;
            long v60;
            long v63;
            long v68;
            long v69;
            long v74;
            long v80;
            long v87;
            long v96;
            long v98;
            long v102;
            long v105;
            long v110;
            long v111;
            long v115;
            long v117;
            byte v129;
            long v131;
            long v134;
            int v135;
            long v145;
            long v147;
            long v154;
            long v162;
            long v171;
            long v173;
            long v179;
            long v181;
            long v186;
            long v187;
            long v190;
            double v192;
            long v194;
            long v196;
            long v203;
            long v210;
            long v219;
            long v221;
            long v225;
            long v227;
            long v232;
            long v233;
            long v236;
            double v238;
            long v240;
            long v242;
            long v249;
            long v256;
            long v265;
            long v267;
            long v271;
            long v273;
            long v278;
            long v279;
            long v283;
            int v285;
            int v287;
            long v298;
            long v304;
            long v308;
            long v314;
            long v317;
            long v319;
            long v325;
            long v328;
            long v331;
            long v336;
            long v347;
            long v349;
            long v353;
            long v356;
            long v359;
            long v368;
            long v371;
            long v379;
            long v381;
            long v385;
            long v401;
            long v402;
            long v403;
            long v404;
            long v405;
            long v406;
            long v408;
            long v409;
            long v411;

        if (arg0 == 0) {
            // goto LABEL_258;
        }
        if (arg0.length <= 0) {
            // label LABEL_10:
            // goto LABEL_259;
        }
        if (Double.class == 0) {
            // goto LABEL_261;
        }
        v8 = arg0[0] instanceof Double;
        if (v8 == 0) {
            // goto LABEL_264;
        }
        if (Double.class == 0) {
            // goto LABEL_261;
        }
        if (self.doubleValue == 0) {
            // goto LABEL_261;
        }
        if (arg0[0] == 0) {
            // goto LABEL_258;
        }
        v11 = arg0[0].doubleValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_261;
        }
        if (arg0.length <= 1) {
            // goto LABEL_10;
        }
        if (Long.class == 0) {
            // goto LABEL_261;
        }
        v17 = arg0[1] instanceof Long;
        if (v17 == 0) {
            // goto LABEL_264;
        }
        if (Long.class == 0) {
            // goto LABEL_261;
        }
        if (self.longValue == 0) {
            // goto LABEL_261;
        }
        if (arg0[1] == 0) {
            // goto LABEL_258;
        }
        v19 = arg0[1].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_261;
        }
        if (arg0.length <= 2) {
            // goto LABEL_10;
        }
        if (Double.class == 0) {
            // goto LABEL_261;
        }
        v23 = arg0[2] instanceof Double;
        if (v23 == 0) {
            // goto LABEL_264;
        }
        if (Double.class == 0) {
            // goto LABEL_261;
        }
        if (self.doubleValue == 0) {
            // goto LABEL_261;
        }
        if (arg0[2] == 0) {
            // goto LABEL_258;
        }
        v26 = arg0[2].doubleValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_261;
        }
        if (arg0.length <= 3) {
            // goto LABEL_10;
        }
        if ((arg0[3] instanceof Double) == 0) {
            // label LABEL_266:
            // goto LABEL_265;
        }
        if (arg0[3] == 0) {
            // label LABEL_258:
            // goto LABEL_259;
        }
        v28 = arg0[3].doubleValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_261;
        }
        if (arg0.length <= 4) {
            // goto LABEL_10;
        }
        if (z1.class == 0) {
            // goto LABEL_261;
        }
        v31 = arg0[4] instanceof z1;
        if (v31 == 0) {
            // label LABEL_264:
            // label LABEL_265:
            // label LABEL_259:
            // goto LABEL_261;
        }
        if (CFE.class == 0) {
            // goto LABEL_261;
        }
        if (CFE.a == 0) {
            // goto LABEL_261;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_261;
        }
        if (((int)(NativeSupport.raw(90562, v401))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_261;
            }
            if (lookup == 0) {
                // goto LABEL_261;
            }
            v402 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_261;
            }
            if (CallSite.class == 0) {
                // goto LABEL_261;
            }
            if (Class.class == 0) {
                // goto LABEL_261;
            }
            v298 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_261;
            }
            v298[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_261;
            }
            v298[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_261;
            }
            v298[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_261;
            }
            v304 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_261;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_261;
            }
            if (self.findStatic == 0) {
                // goto LABEL_261;
            }
            v402 = v402.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_261;
            }
            // goto LABEL_261;
            if (Class.class == 0) {
                // goto LABEL_261;
            }
            v308 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_261;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_261;
            }
            v314 = GetStaticObjectField(Long.class);
            v308[0] = v314;
            v308[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_261;
            }
            v317 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_261;
            }
            if (Object.class == 0) {
                // goto LABEL_261;
            }
            v319 = new Object[3];
            v319[0] = v402;
            v319[1] = "\u00c2";
            v319[2] = v317;
            if (InternalUtil.class == 0) {
                // goto LABEL_261;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_261;
            }
            v401 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_261;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_261;
            }
            v401 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_261;
            }
            v325 = NewGlobalRef(v401);
            v401 = sub_46EF4360ED20(a1, 90562, v325);
        }
        v36 = new Object[2];
        v41 = Long.valueOf();
        v36[0] = v41;
        v44 = v19 ^ CFE.a;
        v45 = Long.valueOf();
        v36[1] = v45;
        v405 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(90564, v401))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_261;
            }
            if (lookup == 0) {
                // goto LABEL_261;
            }
            v402 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_261;
            }
            // goto LABEL_261;
            if (Class.class == 0) {
                // goto LABEL_261;
            }
            v328 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_261;
            }
            v331 = env;
            NativeSupport.raw(a1, v328, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_261;
            }
            v328[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_261;
            }
            v328[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_261;
            }
            v336 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_261;
            }
            // goto LABEL_261;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_261;
            }
            if (self.findStatic == 0) {
                // goto LABEL_261;
            }
            v404 = v402.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_261;
            }
            if (mx.class == 0) {
                // goto LABEL_261;
            }
            if (Class.class == 0) {
                // goto LABEL_261;
            }
            v406 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_261;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_261;
            }
            v406[0] = Long.TYPE;
            v406[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_261;
            }
            v347 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_261;
            }
            if (Object.class == 0) {
                // goto LABEL_261;
            }
            v349 = new Object[3];
            v349[0] = v402;
            v349[1] = aBxes;
            v349[2] = v347;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_261;
            }
            v401 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_261;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_261;
            }
            v401 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_261;
            }
            v353 = NewGlobalRef(v401);
            v401 = sub_46EF4360ED20(a1, 90564, v353);
        }
        v50 = new Object[2];
        v55 = Long.valueOf();
        v50[0] = v55;
        v56 = Long.valueOf();
        v50[1] = v56;
        v60 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(90566, v401))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_261;
            }
            if (lookup == 0) {
                // goto LABEL_261;
            }
            v402 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_261;
            }
            if (CallSite.class == 0) {
                // goto LABEL_261;
            }
            if (Class.class == 0) {
                // goto LABEL_261;
            }
            v356 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_261;
            }
            v359 = env;
            NativeSupport.raw(a1, v356, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_261;
            }
            v356[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_261;
            }
            v356[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_261;
            }
            v403 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_261;
            }
            if (CFE.class == 0) {
                // goto LABEL_261;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_261;
            }
            if (self.findStatic == 0) {
                // goto LABEL_261;
            }
            v403 = v402.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_261;
            }
            if (CE2.class == 0) {
                // goto LABEL_261;
            }
            if (Class.class == 0) {
                // goto LABEL_261;
            }
            v368 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_261;
            }
            v371 = env;
            NativeSupport.raw(a1, v368, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_261;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_261;
            }
            v368[1] = Long.TYPE;
            v368[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_261;
            }
            v379 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_261;
            }
            if (Object.class == 0) {
                // goto LABEL_261;
            }
            v381 = new Object[3];
            v381[0] = v402;
            v381[1] = aWd;
            v381[2] = v379;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_261;
            }
            v401 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_261;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_261;
            }
            v401 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_261;
            }
            v385 = NewGlobalRef(v401);
            v401 = sub_46EF4360ED20(a1, 90566, v385);
        }
        v63 = new Object[3];
        v63[0] = v60;
        v68 = Long.valueOf();
        v63[1] = v68;
        v69 = Long.valueOf();
        v63[2] = v69;
        v403 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(90568, v401))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_261;
            }
            if (lookup == 0) {
                // goto LABEL_261;
            }
            v404 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_261;
            }
            // goto LABEL_261;
            if (Class.class == 0) {
                // goto LABEL_261;
            }
            v74 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_261;
            }
            v74[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_261;
            }
            v74[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_261;
            }
            v74[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_261;
            }
            v80 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_261;
            }
            if (CFE.class == 0) {
                // goto LABEL_261;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_261;
            }
            if (self.findStatic == 0) {
                // goto LABEL_261;
            }
            v404 = v404.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_261;
            }
            if (List.class == 0) {
                // goto LABEL_261;
            }
            if (Class.class == 0) {
                // goto LABEL_261;
            }
            v87 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_261;
            }
            v87[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_261;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_261;
            }
            v87[1] = Long.TYPE;
            v87[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_261;
            }
            v96 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_261;
            }
            if (Object.class == 0) {
                // goto LABEL_261;
            }
            v98 = new Object[3];
            v98[0] = v404;
            v98[1] = aWd;
            v98[2] = v96;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_261;
            }
            v401 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_261;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_261;
            }
            v401 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_261;
            }
            v102 = NewGlobalRef(v401);
            v401 = sub_46EF4360ED20(a1, 90568, v102);
        }
        v105 = new Object[3];
        v105[0] = v403;
        v110 = Long.valueOf();
        v105[1] = v110;
        v111 = Long.valueOf();
        v105[2] = v111;
        v115 = InternalUtil.invokeSpread();
        if (v115 != 0) {
            v117 = v115.iterator();
            while (1) {
                while (1) {
                    v409 = 0;
                    if (self.hasNext == 0) {
                        // goto LABEL_261;
                    }
                    if (v117 == 0) {
                        // goto LABEL_258;
                    }
                    v129 = v117.hasNext();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_261;
                    }
                    if (v129 != 0) {
                        break;
                    }
                    if (v44 > 0) {
                        // label LABEL_348:
                        if (0 != 0) {
                            PopLocalFrame(0);
                        }
                        return null;
                    }
                    if (((int)v409) >= 0xFF) {
                        // goto LABEL_126;
                    }
                    v135 = v409 + 1;
                    // label LABEL_123:
                    // label LABEL_127:
                    if (Iterator.class == 0) {
                        // goto LABEL_261;
                    }
                }
                if (self.next == 0) {
                    // goto LABEL_261;
                }
                v131 = arg0[4].next();
                if (NativeSupport.hasException()) {
                    // goto LABEL_261;
                }
                if (CEs.class == 0) {
                    // goto LABEL_261;
                }
                v134 = env;
                if ((NativeSupport.raw(a1, v131, CEs.class)) == 0) {
                    // goto LABEL_266;
                }
                if (v405 != 0) {
                    // goto LABEL_348;
                }
                if (v131 == arg0[4]) {
                    break;
                }
                if (((int)(NativeSupport.raw(90576, v401))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_261;
                    }
                    if (lookup == 0) {
                        // goto LABEL_261;
                    }
                    v145 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_261;
                    }
                    // goto LABEL_261;
                    if (Class.class == 0) {
                        // goto LABEL_261;
                    }
                    v147 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_261;
                    }
                    v147[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_261;
                    }
                    v147[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_261;
                    }
                    v147[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_261;
                    }
                    v154 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_261;
                    }
                    // goto LABEL_261;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_261;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_261;
                    }
                    v408 = v145.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_261;
                    }
                    if (Double.class == 0) {
                        // goto LABEL_261;
                    }
                    if (Double.TYPE == 0) {
                        // goto LABEL_261;
                    }
                    if (Class.class == 0) {
                        // goto LABEL_261;
                    }
                    v162 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_261;
                    }
                    v162[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_261;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_261;
                    }
                    v162[1] = Long.TYPE;
                    v162[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_261;
                    }
                    v171 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_261;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_261;
                    }
                    v173 = new Object[3];
                    v173[0] = v145;
                    v173[1] = aWd;
                    v173[2] = v171;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_261;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_261;
                    }
                    v401 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_261;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_261;
                    }
                    v401 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_261;
                    }
                    v179 = NewGlobalRef(v401);
                    v401 = sub_46EF4360ED20(a1, 90576, v179);
                }
                v181 = new Object[3];
                v181[0] = v131;
                v186 = Long.valueOf();
                v181[1] = v186;
                v187 = Long.valueOf();
                v181[2] = v187;
                v190 = InternalUtil.invokeSpread();
                v192 = v190.doubleValue();
                if (((int)(NativeSupport.raw(90579, v401))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_261;
                    }
                    if (lookup == 0) {
                        // goto LABEL_261;
                    }
                    v194 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_261;
                    }
                    // goto LABEL_261;
                    if (Class.class == 0) {
                        // goto LABEL_261;
                    }
                    v196 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_261;
                    }
                    v196[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_261;
                    }
                    v196[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_261;
                    }
                    v196[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_261;
                    }
                    v203 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_261;
                    }
                    // goto LABEL_261;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_261;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_261;
                    }
                    v411 = v194.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_261;
                    }
                    if (Double.class == 0) {
                        // goto LABEL_261;
                    }
                    if (Double.TYPE == 0) {
                        // goto LABEL_261;
                    }
                    if (Class.class == 0) {
                        // goto LABEL_261;
                    }
                    v210 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_261;
                    }
                    v210[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_261;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_261;
                    }
                    v210[1] = Long.TYPE;
                    v210[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_261;
                    }
                    v219 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_261;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_261;
                    }
                    v221 = new Object[3];
                    v221[0] = v194;
                    v221[1] = aWd;
                    v221[2] = v219;
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_261;
                    }
                    v401 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_261;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_261;
                    }
                    v401 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_261;
                    }
                    v225 = NewGlobalRef(v401);
                    v401 = sub_46EF4360ED20(a1, 90579, v225);
                }
                v227 = new Object[3];
                v227[0] = v131;
                v232 = Long.valueOf();
                v227[1] = v232;
                v233 = Long.valueOf();
                v227[2] = v233;
                v236 = InternalUtil.invokeSpread();
                v238 = v236.doubleValue();
                if (((int)(NativeSupport.raw(90581, v401))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_261;
                    }
                    if (lookup == 0) {
                        // goto LABEL_261;
                    }
                    v240 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_261;
                    }
                    // goto LABEL_261;
                    if (Class.class == 0) {
                        // goto LABEL_261;
                    }
                    v242 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_261;
                    }
                    v242[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_261;
                    }
                    v242[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_261;
                    }
                    v242[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_261;
                    }
                    v249 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_261;
                    }
                    // goto LABEL_261;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_261;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_261;
                    }
                    v411 = v240.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_261;
                    }
                    if (Double.class == 0) {
                        // goto LABEL_261;
                    }
                    if (Double.TYPE == 0) {
                        // goto LABEL_261;
                    }
                    if (Class.class == 0) {
                        // goto LABEL_261;
                    }
                    v256 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_261;
                    }
                    v256[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_261;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_261;
                    }
                    v256[1] = Long.TYPE;
                    v256[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_261;
                    }
                    v265 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_261;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_261;
                    }
                    v267 = new Object[3];
                    v267[0] = v240;
                    v267[1] = aWd;
                    v267[2] = v265;
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_261;
                    }
                    v401 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_261;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_261;
                    }
                    v401 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_261;
                    }
                    v271 = NewGlobalRef(v401);
                    v401 = sub_46EF4360ED20(a1, 90581, v271);
                }
                v273 = new Object[3];
                v273[0] = v131;
                v278 = Long.valueOf();
                v273[1] = v278;
                v279 = Long.valueOf();
                v273[2] = v279;
                v283 = InternalUtil.invokeSpread();
                v285 = v283.doubleValue();
                v285 = (((v285 - v28) * (v285 - v28)) + ((v238 - v26) * (v238 - v26))) + ((v192 - v11) * (v192 - v11));
                if ((v285 > 0x7FF0000000000000) || (, 0x7FF0000000000000 <= v285)) {
                }
                v287 = v409 + 1;
                if (((int)(v409 + 1)) >= 0x100) {
        }
                continue;
                // goto LABEL_261;
            }
            if (((int)v409) >= 0xFF) {
                // label LABEL_126:
                // goto LABEL_127;
            }
            v135 = v409 + 1;
            // goto LABEL_123;
            // goto LABEL_261;
        }
        // goto LABEL_258;
        // label LABEL_261:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef372e93b0  ((La/CEs;La/Do;)V)
    // lift confidence: low
    public void U(CEs arg0, Do arg1) {
            long v11;
            long v13;
            long v14;
            long v20;
            long v21;
            long v25;
            long v27;
            long v28;
            long v34;
            long v35;
            long v39;
            long v41;
            long v42;
            long v48;
            long v49;
            long v53;
            long v56;
            long v57;
            long v59;
            long v66;
            long v68;
            long v71;
            long v74;
            long v78;
            long v79;
            long v85;
            long v86;
            long v87;
            long v89;
            long v90;
            byte v92;
            long v95;
            long v100;
            long v101;
            long v105;
            long v106;
            long v109;
            long v111;
            long v118;
            long v123;
            long v132;
            long v134;
            long v140;
            long v142;
            long v143;
            long v146;
            long v150;
            long v152;
            long v157;
            long v158;
            long v163;
            long v165;
            long v168;
            long v169;
            long v173;
            long v175;
            long v176;
            long v180;
            long v183;
            long v186;
            long v188;
            long v194;
            long v196;
            long v197;
            long v200;
            long v202;
            long v209;
            long v213;
            long v216;
            long v220;
            long v223;
            long v226;
            long v228;
            long v234;
            long v236;
            long v239;
            long v245;
            long v249;
            long v250;
            long v252;
            long v258;
            long v260;
            long v264;
            long v269;
            long v270;
            long v274;
            long v276;
            long v282;
            long v286;
            long v289;
            long v291;
            long v293;
            long v294;
            long v301;
            long v302;
            long v303;

        v11 = CFE.a ^ 0x2A83BE3618E3;
        if (((int)(NativeSupport.raw(90573, v302))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_50;
            }
            if (lookup == 0) {
                // goto LABEL_50;
            }
            v56 = Object.lookup();
            // goto LABEL_50;
            v13 = env;
            if (Class.class == 0) {
                // goto LABEL_66;
            }
            v59 = NativeSupport.raw(a1, 3, Class.class, 0);
            v13 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_66;
            }
            NativeSupport.raw(a1, v59, 0, MethodHandles.Lookup.class);
            v13 = env;
            if (String.class == 0) {
                // goto LABEL_66;
            }
            NativeSupport.raw(a1, v59, 1, String.class);
            v13 = env;
            if (MethodType.class == 0) {
                // goto LABEL_66;
            }
            NativeSupport.raw(a1, v59, 2, MethodType.class);
            // label LABEL_50:
            // goto LABEL_67;
            v68 = env;
            if (self.findStatic == 0) {
                v71 = NativeSupport.raw(a1);
                // goto LABEL_63;
            }
            v289 = NativeSupport.raw(a1, "c");
            v303 = v56.findStatic();
            v175 = env;
            if (Class.class == 0) {
                // label LABEL_184:
                v71 = NativeSupport.raw(a1);
                // goto LABEL_63;
            }
            v176 = NativeSupport.raw(a1, 2, Class.class, 0, v289, v66);
            v180 = env;
            if (Long.TYPE == 0) {
                v71 = NativeSupport.raw(a1);
                // label LABEL_63:
                v74 = env;
                if ((NativeSupport.raw(a1, v71, Pl.class)) != 0) {
                    // goto LABEL_70;
                }
                // label LABEL_103:
                v106 = env;
                // goto LABEL_104;
                // label LABEL_102:
                NativeSupport.raw(a1);
                // goto LABEL_103;
            }
            v183 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v176[0] = v183;
            v176[1] = Long.TYPE;
            v186 = MethodType.methodType();
            v175 = env;
            v188 = NativeSupport.raw(a1, 3, Object.class, 0, v176);
            v188[0] = v56;
            v188[1] = aBxes;
            v188[2] = v186;
            v302 = InternalUtil.invokeMethodHandle();
            v302 = InternalUtil.spreadOf();
            v194 = NewGlobalRef(v302);
            v302 = sub_46EF4360ED20(a1, 90573, v194);
            // goto LABEL_5;
            // goto LABEL_62;
            // goto LABEL_184;
            // label LABEL_62:
            v71 = NativeSupport.exceptionOccurred();
            // goto LABEL_63;
        }
        // label LABEL_5:
        v13 = env;
        v14 = NativeSupport.raw(a1, 2, Object.class, 0);
        v20 = Long.valueOf();
        v14[0] = v20;
        v21 = Long.valueOf();
        v14[1] = v21;
        v25 = InternalUtil.invokeSpread();
        if (v71 != v25) {
            return;
        }
        if (((int)(NativeSupport.raw(90578, v302))) != 0) {
            // label LABEL_18:
            v27 = env;
            v28 = NativeSupport.raw(a1, 2, Object.class, 0, v14);
            v34 = Long.valueOf();
            v28[0] = v34;
            v35 = Long.valueOf();
            v28[1] = v35;
            v39 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(90584, v302))) != 0) {
                // goto LABEL_30;
            }
            v249 = Object.lookup();
            // goto LABEL_233;
            v41 = env;
            if (Class.class == 0) {
                // goto LABEL_259;
            }
            v252 = NativeSupport.raw(a1, 3, Class.class, 0);
            v41 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_259;
            }
            NativeSupport.raw(a1, v252, 0, MethodHandles.Lookup.class);
            v41 = env;
            if (String.class == 0) {
                // goto LABEL_259;
            }
            NativeSupport.raw(a1, v252, 1, String.class);
            v41 = env;
            if (MethodType.class == 0) {
                // goto LABEL_259;
            }
            NativeSupport.raw(a1, v252, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_233;
            }
            v258 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_233;
            }
            // goto LABEL_233;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_233;
            }
            v260 = env;
            if (self.findStatic != 0) {
                v294 = NativeSupport.raw(a1, "c");
                v249.findStatic();
                // goto LABEL_233;
                v41 = env;
                if (Class.class == 0) {
                    // goto LABEL_259;
                }
                v264 = NativeSupport.raw(a1, 3, Class.class, 0, v294, v258);
                v41 = env;
                if (Object.class == 0) {
                    // goto LABEL_259;
                }
                NativeSupport.raw(a1, v264, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_233;
                }
                v269 = env;
                v270 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v264[1] = v270;
                v264[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_233;
                }
                v274 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_233;
                }
                v41 = env;
                v276 = NativeSupport.raw(a1, 3, Object.class, 0, v264);
                v276[0] = v249;
                v276[1] = aWd;
                v276[2] = v274;
                v302 = InternalUtil.invokeMethodHandle();
                v302 = InternalUtil.spreadOf();
                v282 = NewGlobalRef(v302);
                v302 = sub_46EF4360ED20(a1, 90584, v282);
                // label LABEL_30:
                v41 = env;
                v42 = NativeSupport.raw(a1, 3, Object.class, 0, v28);
                v42[0] = v39;
                v48 = Long.valueOf();
                v42[1] = v48;
                v49 = Long.valueOf();
                v42[2] = v49;
                v53 = InternalUtil.invokeSpread();
                if (arg0 == v53) {
                    return;
                }
                if (CFE.class == 0) {
                    // goto LABEL_81;
                }
                if (self.w == 0) {
                    // goto LABEL_81;
                }
                self.w(arg0);
                return;
                // goto LABEL_81;
                v286 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_81;
                v90 = NativeSupport.raw(a1);
                // label LABEL_82:
                v74 = env;
                v92 = NativeSupport.raw(a1, v90, Pl.class);
                // goto LABEL_84;
                // goto LABEL_102;
                // goto LABEL_233;
                // goto LABEL_259;
                // label LABEL_233:
                v250 = NativeSupport.exceptionOccurred();
                // goto LABEL_260;
                // label LABEL_259:
                v250 = NativeSupport.raw(a1);
                // goto LABEL_260;
                v250 = NativeSupport.raw(a1);
            } else {
                v250 = NativeSupport.raw(a1);
            }
            // label LABEL_260:
            v236 = env;
            if ((NativeSupport.raw(a1, v250, Pl.class)) == 0) {
                v92 = v250 instanceof Pl;
                // label LABEL_84:
                if (v92 == 0) {
                    // goto LABEL_103;
                }
                // goto LABEL_89;
            }
            // goto LABEL_69;
            // label LABEL_263:
            NativeSupport.raw(a1);
            // goto LABEL_264;
            // goto LABEL_178;
            // goto LABEL_211;
        }
        // label LABEL_178:
        v197 = NativeSupport.exceptionOccurred();
        // goto LABEL_212;
        v27 = env;
        v202 = NativeSupport.raw(a1, 3, Class.class, 0);
        v27 = env;
        NativeSupport.raw(a1, v202, 0, MethodHandles.Lookup.class);
        v27 = env;
        NativeSupport.raw(a1, v202, 1, String.class);
        v27 = env;
        NativeSupport.raw(a1, v202, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_178;
        }
        v209 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_178;
        }
        if (CFE.class == 0) {
            // goto LABEL_178;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_178;
        }
        v213 = env;
        if (self.findStatic != 0) {
            v293 = NativeSupport.raw(a1, "c");
            v301 = v196.findStatic();
            // goto LABEL_178;
            v27 = env;
            if (Class.class == 0) {
                // goto LABEL_211;
            }
            v216 = NativeSupport.raw(a1, 2, Class.class, 0, v293, v209);
            if (Long.class == 0) {
                // goto LABEL_178;
            }
            v220 = env;
            v223 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v216[0] = v223;
            v216[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_178;
            }
            v226 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_178;
            }
            v27 = env;
            v228 = NativeSupport.raw(a1, 3, Object.class, 0, v216);
            v228[0] = v196;
            v228[1] = aBxes;
            v228[2] = v226;
            v302 = InternalUtil.invokeMethodHandle();
            v302 = InternalUtil.spreadOf();
            v234 = NewGlobalRef(v302);
            v302 = sub_46EF4360ED20(a1, 90578, v234);
            // goto LABEL_18;
            // goto LABEL_178;
            // goto LABEL_211;
            v197 = NativeSupport.raw(a1);
        } else {
            v197 = NativeSupport.raw(a1);
        }
        // label LABEL_212:
        v236 = env;
        if ((NativeSupport.raw(a1, v197, Pl.class)) == 0) {
            if ((v197 instanceof Pl) == 0) {
                // goto LABEL_103;
            }
            // goto LABEL_89;
        }
        // goto LABEL_69;
        // goto LABEL_263;
        // label LABEL_211:
        v197 = NativeSupport.raw(a1);
        // goto LABEL_212;
        // goto LABEL_50;
        // label LABEL_66:
        v57 = NativeSupport.raw(a1);
        // label LABEL_67:
        v74 = env;
        if (Pl.class == 0) {
            // goto LABEL_102;
        }
        if ((NativeSupport.raw(a1, v57, Pl.class)) == 0) {
            // goto LABEL_103;
        }
        // label LABEL_69:
        // label LABEL_70:
        if (((int)(NativeSupport.raw(90589, v302))) != 0) {
            // goto LABEL_71;
        }
        if (Object.class == 0) {
            // goto LABEL_81;
        }
        if (lookup == 0) {
            // goto LABEL_81;
        }
        v89 = Object.lookup();
        // goto LABEL_81;
        v142 = env;
        if (Class.class == 0) {
            // goto LABEL_153;
        }
        v143 = NativeSupport.raw(a1, 3, Class.class, 0);
        v142 = env;
        // label LABEL_153:
        v90 = NativeSupport.raw(a1);
        // goto LABEL_82;
        NativeSupport.raw(a1, v143, 2, v146);
        if (methodType == 0) {
            // goto LABEL_81;
        }
        v150 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        // goto LABEL_81;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_81;
        }
        v152 = env;
        if (self.findStatic == 0) {
            v90 = NativeSupport.raw(a1);
            // goto LABEL_82;
        }
        v291 = NativeSupport.raw(a1, "c");
        v89.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_81;
        }
        if (Pl.class == 0) {
            NativeSupport.exceptionOccurred();
            // label LABEL_264:
            // goto LABEL_103;
        }
        v157 = env;
        if (Class.class == 0) {
            // goto LABEL_225;
        }
        v158 = NativeSupport.raw(a1, 3, Class.class, 0, v291, v150);
        v157 = env;
        if (Object.class == 0) {
            // goto LABEL_225;
        }
        NativeSupport.raw(a1, v158, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_152;
        }
        v163 = env;
        if (Long.TYPE == 0) {
            v169 = NativeSupport.raw(a1);
            // goto LABEL_226;
        }
        v165 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v158[1] = v165;
        v158[2] = Long.TYPE;
        // label LABEL_152:
        // label LABEL_226:
        if ((v169 instanceof Pl) == 0) {
            v106 = env;
            // goto LABEL_104;
        }
        // goto LABEL_90;
        v157 = env;
        if (Object.class == 0) {
            // label LABEL_225:
            v169 = NativeSupport.raw(a1);
            // goto LABEL_226;
        }
        v239 = NativeSupport.raw(a1, 3, Object.class, 0, v158);
        v239[0] = v89;
        v239[1] = "\u00c2";
        v239[2] = v168;
        if (InternalUtil.class == 0) {
            // goto LABEL_152;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_152;
        }
        v302 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_152;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_152;
        }
        v302 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_152;
        }
        v245 = NewGlobalRef(v302);
        v302 = sub_46EF4360ED20(a1, 90589, v245);
        // label LABEL_71:
        v78 = env;
        if (Object.class == 0) {
            v87 = NativeSupport.raw(a1);
            // goto LABEL_87;
        }
        v79 = NativeSupport.raw(a1, 3, Object.class, 0);
        v79[0] = v169;
        if (Long.class == 0) {
            // goto LABEL_77;
        }
        if (Long.class == 0) {
            // goto LABEL_77;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_77;
        }
        v85 = Long.valueOf();
        v79[1] = v85;
        if (NativeSupport.hasException()) {
            // label LABEL_81:
            v90 = NativeSupport.exceptionOccurred();
            // goto LABEL_82;
        }
        v86 = Long.valueOf();
        v79[2] = v86;
        if (NativeSupport.hasException()) {
            // goto LABEL_77;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_77;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_77;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_77;
        }
        v173 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_77;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_77;
        }
        if (v173 != 0) {
            Throw();
            // label LABEL_77:
            v87 = NativeSupport.exceptionOccurred();
            // goto LABEL_87;
        }
        v200 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_77;
        v87 = NativeSupport.raw(a1);
        // label LABEL_87:
        v74 = env;
        if (Pl.class == 0) {
            // goto LABEL_102;
        }
        if ((NativeSupport.raw(a1, v87, Pl.class)) == 0) {
            // goto LABEL_103;
        }
        // label LABEL_89:
        // label LABEL_90:
        if (((int)(NativeSupport.raw(90594, v302))) == 0) {
            v109 = Object.lookup();
            return;
            v111 = new Class[3];
            v111[0] = MethodHandles.Lookup.class;
            v111[1] = String.class;
            v111[2] = MethodType.class;
            v118 = MethodType.methodType();
            return;
            v109.findStatic();
            return;
            v123 = new Class[3];
            v123[0] = Object.class;
            v123[1] = Long.TYPE;
            v123[2] = Long.TYPE;
            v132 = MethodType.methodType();
            v134 = new Object[3];
            v134[0] = v109;
            v134[1] = "\u00c2";
            v134[2] = v132;
            v302 = InternalUtil.invokeMethodHandle();
            v302 = InternalUtil.spreadOf();
            v140 = NewGlobalRef(v302);
            v302 = sub_46EF4360ED20(a1, 90594, v140);
        }
        v95 = new Object[3];
        v95[0] = v87;
        v100 = Long.valueOf();
        v95[1] = v100;
        v101 = Long.valueOf();
        v95[2] = v101;
        v105 = InternalUtil.invokeSpread();
        if (v105 != 0) {
            v106 = env;
            // label LABEL_104:
            NativeSupport.raw(a1);
            return;
        }
    }

    // native EA: 0x46ef372ec550  ((La/CEs;)V)
    // lift confidence: low
    public void x(CEs arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v27;
            byte v30;
            long v33;
            long v35;
            long v36;
            long v42;
            long v43;
            long v47;
            long v49;
            long v55;
            long v56;
            long v60;
            long v63;
            long v64;
            long v70;
            long v72;
            long v76;
            long v80;
            long v82;
            long v85;
            long v87;
            long v93;
            long v95;
            long v96;
            long v102;
            long v103;
            long v107;
            long v109;
            long v111;
            long v117;
            long v123;
            long v129;
            long v132;
            long v134;
            long v140;
            long v142;
            long v148;
            long v149;
            long v153;
            long v155;
            long v157;
            long v159;
            long v166;
            long v171;
            long v177;
            long v180;
            long v182;
            long v188;
            long v190;
            long v191;
            long v194;
            long v196;
            long v197;
            long v203;
            long v204;
            long v208;
            long v210;
            long v211;
            long v213;
            long v220;
            long v222;
            long v227;
            long v228;
            long v233;
            long v235;
            long v238;
            long v239;
            long v243;
            long v248;
            long v249;
            long v253;
            long v254;
            long v257;
            long v259;
            long v266;
            long v271;
            long v280;
            long v282;
            long v288;
            long v297;
            long v299;
            long v300;
            long v302;
            long v308;
            long v312;
            long v315;
            long v319;
            long v322;
            long v325;
            long v327;
            long v333;
            long v335;
            long v341;
            long v345;
            long v347;
            long v353;
            long v359;
            long v365;
            long v369;
            long v371;
            long v377;
            long v381;
            long v383;
            long v390;
            long v395;
            long v404;
            long v406;
            long v414;
            long v417;
            long v419;
            long v420;
            long v427;
            long v429;
            long v435;
            long v436;
            long v441;
            long v443;
            long v446;
            long v448;
            long v454;
            long v455;
            long v457;
            long v459;
            long v462;
            long v464;
            long v466;
            long v467;
            long v473;
            long v475;
            long v479;
            long v483;
            long v485;
            long v488;
            long v490;
            long v496;
            long v498;
            long v504;
            long v505;
            long v509;
            long v511;
            long v513;
            long v519;
            long v524;
            long v530;
            long v533;
            long v535;
            long v541;
            long v543;
            long v549;
            long v550;
            long v554;
            long v556;
            long v558;
            long v564;
            long v569;
            long v575;
            long v578;
            long v580;
            long v586;
            long v589;
            long v591;
            long v598;
            long v603;
            long v612;
            long v614;
            long v622;
            long v624;
            long v630;
            long v631;
            long v635;
            byte v638;
            long v639;
            long v640;
            long v642;
            long v648;
            long v649;
            long v653;
            long v655;
            long v657;
            long v658;
            long v665;
            long v667;
            long v671;
            long v676;
            long v678;
            long v681;
            long v683;
            long v689;
            long v691;
            long v697;
            long v698;
            long v702;
            long v712;
            long v718;
            long v721;
            long v723;
            long v726;
            long v727;
            long v730;
            long v732;
            long v734;
            long v736;
            long v739;
            long v741;
            long v742;
            long v744;
            long v748;
            long v749;
            long v750;
            long v751;
            long v752;

        v9 = CFE.a ^ 0x294FED873258;
        if (((int)(NativeSupport.raw(90587, v741))) == 0) {
            v157 = Object.lookup();
            return;
            v159 = new Class[3];
            v159[0] = MethodHandles.Lookup.class;
            v159[1] = String.class;
            v159[2] = MethodType.class;
            v166 = MethodType.methodType();
            v752 = v157.findStatic();
            return;
            v171 = new Class[2];
            v177 = GetStaticObjectField(Long.class);
            v171[0] = v177;
            v171[1] = Long.TYPE;
            v180 = MethodType.methodType();
            v182 = new Object[3];
            v182[0] = v157;
            v182[1] = "\u00c2";
            v182[2] = v180;
            v741 = InternalUtil.invokeMethodHandle();
            v741 = InternalUtil.spreadOf();
            v188 = NewGlobalRef(v741);
            v741 = sub_46EF4360ED20(a1, 90587, v188);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (self == 0) {
            v190 = env;
            if (NullPointerException.class == 0) {
                // label LABEL_262:
                v191 = NativeSupport.raw(a1);
                // label LABEL_174:
                v194 = env;
                if (Pl.class == 0) {
                    // goto LABEL_674;
                }
                if ((NativeSupport.raw(a1, v191, Pl.class)) == 0) {
                    // goto LABEL_675;
                }
                if (((int)(NativeSupport.raw(90592, v741))) != 0) {
                    // label LABEL_177:
                    v196 = env;
                    v197 = NativeSupport.raw(a1, 3, Object.class, 0, v11);
                    v197[0] = v191;
                    if (Long.class == 0) {
                        // goto LABEL_193;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_193;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_193;
                    }
                    v203 = Long.valueOf();
                    v197[1] = v203;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_193;
                    }
                    v204 = Long.valueOf();
                    v197[2] = v204;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_193;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_193;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_193;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_193;
                    }
                    v208 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_193;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_193;
                    }
                    if (v208 != 0) {
                        Throw();
                        // label LABEL_193:
                        v211 = NativeSupport.exceptionOccurred();
                        // goto LABEL_214;
                    }
                    v297 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_193;
                    v211 = NativeSupport.raw(a1);
                    // label LABEL_214:
                    v194 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_674;
                    }
                    if ((NativeSupport.raw(a1, v211, Pl.class)) != 0) {
                        // goto LABEL_217;
                    }
                    // label LABEL_675:
                    v254 = env;
                    // goto LABEL_676;
                    // label LABEL_213:
                    v211 = NativeSupport.raw(a1);
                    // goto LABEL_214;
                }
                if (Object.class == 0) {
                    // goto LABEL_193;
                }
                if (lookup == 0) {
                    // goto LABEL_193;
                }
                v210 = Object.lookup();
                // goto LABEL_193;
                v196 = env;
                if (Class.class == 0) {
                    // goto LABEL_213;
                }
                v213 = NativeSupport.raw(a1, 3, Class.class, 0);
                v196 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_213;
                }
                NativeSupport.raw(a1, v213, 0, MethodHandles.Lookup.class);
                v196 = env;
                if (String.class == 0) {
                    // goto LABEL_213;
                }
                NativeSupport.raw(a1, v213, 1, String.class);
                v196 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_213;
                }
                NativeSupport.raw(a1, v213, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_193;
                }
                v220 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_193;
                }
                // goto LABEL_193;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_193;
                }
                v222 = env;
                if (self.findStatic == 0) {
                    v211 = NativeSupport.raw(a1);
                    // goto LABEL_214;
                }
                v723 = NativeSupport.raw(a1, "c");
                v210.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_193;
                }
                if (Pl.class == 0) {
                    // label LABEL_403:
                    NativeSupport.exceptionOccurred();
                    // label LABEL_404:
                    // goto LABEL_675;
                }
                v227 = env;
                v228 = NativeSupport.raw(a1, 3, Class.class, 0, v723, v220, MethodHandles.Lookup.class, v741);
                v227 = env;
                NativeSupport.raw(a1, v228, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_212;
                }
                v233 = env;
                if (Long.TYPE == 0) {
                    v239 = NativeSupport.raw(a1);
                    // goto LABEL_307;
                }
                v235 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v228[1] = v235;
                v228[2] = Long.TYPE;
                // label LABEL_212:
                // label LABEL_307:
                if ((v239 instanceof Pl) == 0) {
                    // goto LABEL_569;
                }
                // label LABEL_217:
                if (((int)(NativeSupport.raw(90596, v741))) != 0) {
                    // goto LABEL_218;
                }
                v257 = Object.lookup();
                return;
                v259 = new Class[3];
                v259[0] = MethodHandles.Lookup.class;
                v259[1] = String.class;
                v259[2] = MethodType.class;
                v266 = MethodType.methodType();
                return;
                v257.findStatic();
                return;
                v271 = new Class[3];
                v271[0] = Object.class;
                v271[1] = Long.TYPE;
                v271[2] = Long.TYPE;
                v280 = MethodType.methodType();
                v282 = new Object[3];
                v282[0] = v257;
                v282[1] = "\u00c2";
                v282[2] = v280;
                v741 = InternalUtil.invokeMethodHandle();
                v741 = InternalUtil.spreadOf();
                v288 = NewGlobalRef(v741);
                // goto LABEL_257;
                v227 = env;
                v335 = NativeSupport.raw(a1, 3, Object.class, 0, v228);
                v335[0] = v210;
                v335[1] = "\u00c2";
                v335[2] = v238;
                v741 = InternalUtil.invokeMethodHandle();
                v741 = InternalUtil.spreadOf();
                v341 = NewGlobalRef(v741);
                v741 = sub_46EF4360ED20(a1, 90592, v341);
                // goto LABEL_177;
                // goto LABEL_212;
                v239 = NativeSupport.raw(a1);
                // goto LABEL_307;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_173:
                v191 = NativeSupport.exceptionOccurred();
                // goto LABEL_174;
            }
        }
        if (CFE.class == 0) {
            // goto LABEL_173;
        }
        if (self.D == 0) {
            // goto LABEL_173;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_173;
        }
        v744 = 0;
        if (Integer.class == 0) {
            // goto LABEL_173;
        }
        if (Integer.class == 0) {
            // goto LABEL_173;
        }
        v27 = env;
        if (Integer.valueOf == 0) {
            v191 = NativeSupport.raw(a1);
            // goto LABEL_174;
        }
        v744 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, v744);
        if (NativeSupport.hasException()) {
            // goto LABEL_173;
        }
        if (Map.class == 0) {
            // goto LABEL_173;
        }
        if (self.getOrDefault == 0) {
            // goto LABEL_173;
        }
        if (v239.D != 0) {
            v742 = v239.D.getOrDefault(arg0);
            if (NativeSupport.hasException()) {
                // goto LABEL_173;
            }
            if (Integer.class == 0) {
                // goto LABEL_173;
            }
            v30 = v742 instanceof Integer;
            if (v30 == 0) {
                // label LABEL_260:
                v190 = env;
                NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
                // goto LABEL_173;
                // goto LABEL_262;
            }
            if (Integer.class == 0) {
                // goto LABEL_173;
            }
            if (self.intValue == 0) {
                // goto LABEL_173;
            }
            if (v742 != 0) {
                v742 = v742.intValue();
                v33 = ((int)v742) >= 3;
                if (v21 != 0) {
                }
                v752 = v742;
                if (((int)(NativeSupport.raw(90599, v741))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_273;
                    }
                    if (lookup == 0) {
                        // goto LABEL_273;
                    }
                    v299 = Object.lookup();
                    // goto LABEL_273;
                    v35 = env;
                    if (Class.class == 0) {
                        // goto LABEL_337;
                    }
                    v302 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v35 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_337;
                    }
                    NativeSupport.raw(a1, v302, 0, MethodHandles.Lookup.class);
                    v35 = env;
                    if (String.class == 0) {
                        // goto LABEL_337;
                    }
                    NativeSupport.raw(a1, v302, 1, String.class);
                    v35 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_337;
                    }
                    NativeSupport.raw(a1, v302, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_273;
                    }
                    v308 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_273;
                    }
                    if (CFE.class == 0) {
                        // goto LABEL_273;
                    }
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_273;
                    }
                    v312 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_369;
                    }
                    v726 = NativeSupport.raw(a1, "c");
                    v751 = v299.findStatic();
                    // goto LABEL_273;
                    v35 = env;
                    if (Class.class == 0) {
                        // goto LABEL_337;
                    }
                    v315 = NativeSupport.raw(a1, 2, Class.class, 0, v726, v308, MethodHandles.Lookup.class, v741);
                    if (Long.class == 0) {
                        // goto LABEL_273;
                    }
                    v319 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_370;
                    }
                    v322 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v315[0] = v322;
                    v315[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_273;
                    }
                    v325 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_273;
                    }
                    v35 = env;
                    if (Object.class == 0) {
                        // goto LABEL_337;
                    }
                    v327 = NativeSupport.raw(a1, 3, Object.class, 0, v315);
                    v327[0] = v299;
                    v327[1] = aBxes;
                    v327[2] = v325;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_273;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_273;
                    }
                    v741 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_273;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_273;
                    }
                    v741 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_273;
                    }
                    v333 = NewGlobalRef(v741);
                    v741 = sub_46EF4360ED20(a1, 90599, v333);
                }
                v35 = env;
                if (Object.class == 0) {
                    // goto LABEL_337;
                }
                v36 = NativeSupport.raw(a1, 2, Object.class, 0);
                if (Long.class == 0) {
                    // goto LABEL_273;
                }
                if (Long.class == 0) {
                    // goto LABEL_273;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_273;
                }
                v42 = Long.valueOf();
                v36[0] = v42;
                if (NativeSupport.hasException()) {
                    // goto LABEL_273;
                }
                v43 = Long.valueOf();
                v36[1] = v43;
                if (NativeSupport.hasException()) {
                    // goto LABEL_273;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_273;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_273;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_273;
                }
                v47 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_273;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_273;
                }
                if (((int)(NativeSupport.raw(90601, v741))) != 0) {
                    // goto LABEL_48;
                }
                if (Object.class == 0) {
                    // goto LABEL_273;
                }
                if (lookup == 0) {
                    // goto LABEL_273;
                }
                v345 = Object.lookup();
                // goto LABEL_273;
                v35 = env;
                if (Class.class == 0) {
                    // goto LABEL_337;
                }
                v347 = NativeSupport.raw(a1, 3, Class.class, 0);
                v35 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_337;
                }
                NativeSupport.raw(a1, v347, 0, MethodHandles.Lookup.class);
                v35 = env;
                if (String.class == 0) {
                    // goto LABEL_337;
                }
                NativeSupport.raw(a1, v347, 1, String.class);
                v35 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_337;
                }
                NativeSupport.raw(a1, v347, 2, MethodType.class);
                // label LABEL_273:
                v300 = NativeSupport.exceptionOccurred();
                // label LABEL_338:
                v194 = env;
                if (Pl.class == 0) {
                    // goto LABEL_674;
                }
                if ((NativeSupport.raw(a1, v300, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(90605, v741))) == 0) {
                        v381 = Object.lookup();
                        return;
                        v383 = new Class[3];
                        v383[0] = MethodHandles.Lookup.class;
                        v383[1] = String.class;
                        v383[2] = MethodType.class;
                        v390 = MethodType.methodType();
                        return;
                        v381.findStatic();
                        return;
                        v395 = new Class[3];
                        v395[0] = Object.class;
                        v395[1] = Long.TYPE;
                        v395[2] = Long.TYPE;
                        v404 = MethodType.methodType();
                        v406 = new Object[3];
                        v406[0] = v381;
                        v406[1] = "\u00c2";
                        v406[2] = v404;
                        v741 = InternalUtil.invokeMethodHandle();
                        v741 = InternalUtil.spreadOf();
                        v288 = NewGlobalRef(v741);
                        // goto LABEL_257;
                    }
                    // label LABEL_218:
                    v243 = new Object[3];
                    v243[0] = v300;
                    v248 = Long.valueOf();
                    v243[1] = v248;
                    v249 = Long.valueOf();
                    v243[2] = v249;
                    v253 = InternalUtil.invokeSpread();
                    if (v253 == 0) {
                        return;
                    }
                    v254 = env;
                    // label LABEL_676:
                    NativeSupport.raw(a1);
                    return;
                }
                // goto LABEL_675;
                v312 = env;
                v727 = NativeSupport.raw(a1, "c");
                v751 = v345.findStatic();
                // goto LABEL_273;
                v35 = env;
                if (Class.class == 0) {
                    // goto LABEL_337;
                }
                v359 = NativeSupport.raw(a1, 3, Class.class, 0, v727, v353, InternalUtil.class);
                v35 = env;
                if (Object.class == 0) {
                    // goto LABEL_337;
                }
                NativeSupport.raw(a1, v359, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_273;
                }
                v319 = env;
                v365 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v359[1] = v365;
                v359[2] = Long.TYPE;
                v369 = MethodType.class.method();
                v35 = env;
                if (Object.class == 0) {
                    // goto LABEL_337;
                }
                v371 = NativeSupport.raw(a1, 3, Object.class, 0, v359);
                v371[0] = v345;
                v371[1] = aWd;
                v371[2] = v369;
                v741 = InternalUtil.invokeMethodHandle();
                v741 = InternalUtil.spreadOf();
                v377 = NewGlobalRef(v741);
                v741 = sub_46EF4360ED20(a1, 90601, v377);
                // label LABEL_48:
                v35 = env;
                v49 = NativeSupport.raw(a1, 3, Object.class, 0, v36);
                v49[0] = v253;
                v55 = Long.valueOf();
                v49[1] = v55;
                v56 = Long.valueOf();
                v49[2] = v56;
                v60 = InternalUtil.invokeSpread();
                if (v60 == 0) {
                    return;
                }
                if (v21 != 0) {
                    return;
                }
                if (((int)(NativeSupport.raw(90606, v741))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_144;
                    }
                    if (lookup == 0) {
                        // goto LABEL_144;
                    }
                    v750 = Object.lookup();
                    // goto LABEL_144;
                    v63 = env;
                    if (Class.class == 0) {
                        // goto LABEL_371;
                    }
                    v64 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v63 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_371;
                    }
                    NativeSupport.raw(a1, v64, 0, MethodHandles.Lookup.class);
                    v63 = env;
                    if (String.class == 0) {
                        // goto LABEL_371;
                    }
                    NativeSupport.raw(a1, v64, 1, String.class);
                    v63 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_371;
                    }
                    NativeSupport.raw(a1, v64, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_144;
                    }
                    v70 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_144;
                    }
                    // goto LABEL_144;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_144;
                    }
                    v72 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_408;
                    }
                    v718 = NativeSupport.raw(a1, "c");
                    v750 = v750.findStatic();
                    // goto LABEL_144;
                    v63 = env;
                    if (Class.class == 0) {
                        // goto LABEL_371;
                    }
                    v76 = NativeSupport.raw(a1, 2, Class.class, 0, v718, v70, MethodHandles.Lookup.class);
                    if (Long.class == 0) {
                        // goto LABEL_144;
                    }
                    v80 = env;
                    if (Long.TYPE == 0) {
                        // label LABEL_409:
                        v155 = NativeSupport.raw(a1);
                        // label LABEL_372:
                        v414 = env;
                        if ((NativeSupport.raw(a1, v155, Pl.class)) != 0) {
                            // goto LABEL_374;
                        }
                        if ((v155 instanceof Pl) == 0) {
                            // goto LABEL_675;
                        }
                        // label LABEL_534:
                        // goto LABEL_535;
                        // label LABEL_588:
                        NativeSupport.raw(a1);
                        // goto LABEL_404;
                    }
                    v82 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v76[0] = v82;
                    v76[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_144;
                    }
                    v85 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_144;
                    }
                    v63 = env;
                    if (Object.class == 0) {
                        // label LABEL_371:
                        v155 = NativeSupport.raw(a1);
                        // goto LABEL_372;
                    }
                    v87 = NativeSupport.raw(a1, 3, Object.class, 0, v76);
                    v87[0] = v750;
                    v87[1] = aBxes;
                    v87[2] = v85;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_144;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_144;
                    }
                    v741 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_144;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_144;
                    }
                    v741 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_144;
                    }
                    v93 = NewGlobalRef(v741);
                    v741 = sub_46EF4360ED20(a1, 90606, v93);
                }
                v95 = env;
                if (Object.class == 0) {
                    // goto LABEL_410;
                }
                v96 = NativeSupport.raw(a1, 2, Object.class, 0, v49);
                if (Long.class == 0) {
                    // goto LABEL_413;
                }
                if (Long.class == 0) {
                    // goto LABEL_413;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_413;
                }
                v102 = Long.valueOf();
                v96[0] = v102;
                if (NativeSupport.hasException()) {
                    // goto LABEL_144;
                }
                v103 = Long.valueOf();
                v96[1] = v103;
                if (NativeSupport.hasException()) {
                    // goto LABEL_144;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_413;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_413;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_413;
                }
                v107 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_144;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_144;
                }
                if (((int)(NativeSupport.raw(90610, v741))) != 0) {
                    // label LABEL_129:
                    v95 = env;
                    v142 = NativeSupport.raw(a1, 3, Object.class, 0, v96);
                    v142[0] = v107;
                    v148 = Long.valueOf();
                    v142[1] = v148;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_144;
                    }
                    v149 = Long.valueOf();
                    v142[2] = v149;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_144;
                    }
                    v153 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_144;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_144;
                    }
                    if (v155 != 0) {
                        v742 = v155.O(v153);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_144;
                        }
                        if (((int)v742) == 0) {
                            return;
                        }
                        if (self == 0) {
                            v459 = env;
                            if (NullPointerException.class == 0) {
                                // goto LABEL_660;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_530;
                            }
                        }
                        if (CFE.class == 0) {
                            // goto LABEL_659;
                        }
                        if (self.d == 0) {
                            // goto LABEL_659;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_530;
                        }
                        v429 = env;
                        if (AE.class == 0) {
                            // goto LABEL_589;
                        }
                        v462 = NativeSupport.raw(a1, AE.class);
                        if (v462 == 0) {
                            // goto LABEL_659;
                        }
                        if (((int)(NativeSupport.raw(90616, v741))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_530;
                            }
                            if (lookup == 0) {
                                // goto LABEL_530;
                            }
                            v464 = Object.lookup();
                            // goto LABEL_530;
                            v466 = env;
                            if (Class.class == 0) {
                                // goto LABEL_531;
                            }
                            v467 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v466 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_531;
                            }
                            NativeSupport.raw(a1, v467, 0, MethodHandles.Lookup.class);
                            v466 = env;
                            if (String.class == 0) {
                                // goto LABEL_531;
                            }
                            NativeSupport.raw(a1, v467, 1, String.class);
                            v466 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_531;
                            }
                            NativeSupport.raw(a1, v467, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_530;
                            }
                            v473 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_530;
                            }
                            // goto LABEL_530;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_530;
                            }
                            v475 = env;
                            if (self.findStatic == 0) {
                                // label LABEL_564:
                                v586 = NativeSupport.raw(a1);
                                // goto LABEL_532;
                            }
                            v732 = NativeSupport.raw(a1, "c");
                            v750 = v464.findStatic();
                            // goto LABEL_530;
                            v466 = env;
                            if (Class.class == 0) {
                                // goto LABEL_531;
                            }
                            v479 = NativeSupport.raw(a1, 2, Class.class, 0, v732, v473, MethodHandles.Lookup.class);
                            if (Long.class == 0) {
                                // goto LABEL_530;
                            }
                            v483 = env;
                            if (Long.TYPE == 0) {
                                // goto LABEL_565;
                            }
                            v485 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v479[0] = v485;
                            v479[1] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_530;
                            }
                            v488 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_530;
                            }
                            v466 = env;
                            if (Object.class == 0) {
                                // goto LABEL_531;
                            }
                            v490 = NativeSupport.raw(a1, 3, Object.class, 0, v479);
                            v490[0] = v464;
                            v490[1] = aBxes;
                            v490[2] = v488;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_530;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_530;
                            }
                            v741 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_530;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_530;
                            }
                            v741 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_530;
                            }
                            v496 = NewGlobalRef(v741);
                            v741 = sub_46EF4360ED20(a1, 90616, v496);
                        }
                        v419 = env;
                        if (Object.class == 0) {
                            // goto LABEL_656;
                        }
                        v498 = NativeSupport.raw(a1, 2, Object.class, 0);
                        if (Long.class == 0) {
                            // goto LABEL_659;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_659;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_659;
                        }
                        v504 = Long.valueOf();
                        v498[0] = v504;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_530;
                        }
                        v505 = Long.valueOf();
                        v498[1] = v505;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_530;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_659;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_659;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_659;
                        }
                        v509 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_530;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_530;
                        }
                        if (((int)(NativeSupport.raw(90638, v741))) != 0) {
                            // goto LABEL_491;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_530;
                        }
                        if (lookup == 0) {
                            // goto LABEL_530;
                        }
                        v511 = Object.lookup();
                        // goto LABEL_530;
                        v466 = env;
                        if (Class.class == 0) {
                            // goto LABEL_531;
                        }
                        v513 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v466 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_531;
                        }
                        NativeSupport.raw(a1, v513, 0, MethodHandles.Lookup.class);
                        v466 = env;
                        if (String.class == 0) {
                            // goto LABEL_531;
                        }
                        NativeSupport.raw(a1, v513, 1, String.class);
                        v466 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_531;
                        }
                        NativeSupport.raw(a1, v513, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_530;
                        }
                        v519 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_530;
                        }
                        // goto LABEL_530;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_530;
                        }
                        v475 = env;
                        if (self.findStatic == 0) {
                            // goto LABEL_564;
                        }
                        v734 = NativeSupport.raw(a1, "c");
                        v750 = v511.findStatic();
                        // goto LABEL_530;
                        v466 = env;
                        if (Class.class == 0) {
                            // goto LABEL_531;
                        }
                        v524 = NativeSupport.raw(a1, 3, Class.class, 0, v734, v519, MethodHandles.Lookup.class);
                        v466 = env;
                        if (Object.class == 0) {
                            // goto LABEL_531;
                        }
                        NativeSupport.raw(a1, v524, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_530;
                        }
                        v483 = env;
                        v530 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v524[1] = v530;
                        v524[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_530;
                        }
                        v533 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_530;
                        }
                        v466 = env;
                        if (Object.class == 0) {
                            // goto LABEL_531;
                        }
                        v535 = NativeSupport.raw(a1, 3, Object.class, 0, v524);
                        v535[0] = v511;
                        v535[1] = aWd;
                        v535[2] = v533;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_530;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_530;
                        }
                        v741 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_530;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_530;
                        }
                        v741 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_530;
                        }
                        v541 = NewGlobalRef(v741);
                        v741 = sub_46EF4360ED20(a1, 90638, v541);
                        // label LABEL_491:
                        v419 = env;
                        if (Object.class == 0) {
                            // goto LABEL_656;
                        }
                        v543 = NativeSupport.raw(a1, 3, Object.class, 0, v498);
                        v543[0] = v509;
                        if (Long.class == 0) {
                            // goto LABEL_659;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_659;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_659;
                        }
                        v549 = Long.valueOf();
                        v543[1] = v549;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_530;
                        }
                        v550 = Long.valueOf();
                        v543[2] = v550;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_530;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_659;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_659;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_659;
                        }
                        v554 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_530;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_530;
                        }
                        if (((int)(NativeSupport.raw(90640, v741))) != 0) {
                            // goto LABEL_591;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_669;
                        }
                        if (lookup == 0) {
                            // goto LABEL_669;
                        }
                        v556 = Object.lookup();
                        // goto LABEL_530;
                        v466 = env;
                        if (Class.class == 0) {
                            // goto LABEL_531;
                        }
                        v558 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v466 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_531;
                        }
                        NativeSupport.raw(a1, v558, 0, MethodHandles.Lookup.class);
                        v466 = env;
                        if (String.class == 0) {
                            // goto LABEL_531;
                        }
                        NativeSupport.raw(a1, v558, 1, String.class);
                        v466 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_531;
                        }
                        NativeSupport.raw(a1, v558, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_530;
                        }
                        v564 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_530;
                        }
                        // goto LABEL_530;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_530;
                        }
                        v475 = env;
                        v736 = NativeSupport.raw(a1, "c");
                        v750 = v556.findStatic();
                        // goto LABEL_530;
                        v466 = env;
                        v569 = NativeSupport.raw(a1, 3, Class.class, 0, v736, v564, MethodHandles.Lookup.class);
                        v466 = env;
                        NativeSupport.raw(a1, v569, 0, Object.class);
                        v483 = env;
                        v575 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v569[1] = v575;
                        v569[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_530;
                        }
                        v578 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_530;
                        }
                        v466 = env;
                        v580 = NativeSupport.raw(a1, 3, Object.class, 0, v569);
                        v580[0] = v556;
                        v580[1] = aWd;
                        v580[2] = v578;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_530;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_530;
                        }
                        v741 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_530;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_530;
                        }
                        v741 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_530;
                        }
                        v640 = NewGlobalRef(v741);
                        v741 = sub_46EF4360ED20(a1, 90640, v640);
                        // label LABEL_591:
                        v419 = env;
                        if (Object.class == 0) {
                            // goto LABEL_656;
                        }
                        v642 = NativeSupport.raw(a1, 3, Object.class, 0, v543);
                        v642[0] = v554;
                        if (Long.class == 0) {
                            // goto LABEL_659;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_659;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_659;
                        }
                        v648 = Long.valueOf();
                        v642[1] = v648;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_669;
                        }
                        v649 = Long.valueOf();
                        v642[2] = v649;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_669;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_659;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_659;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_659;
                        }
                        v653 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_669;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_669;
                        }
                        if (((int)(NativeSupport.raw(90642, v741))) != 0) {
                            // goto LABEL_631;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_669;
                        }
                        if (lookup == 0) {
                            // goto LABEL_669;
                        }
                        v655 = Object.lookup();
                        // goto LABEL_669;
                        v657 = env;
                        v658 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v657 = env;
                        NativeSupport.raw(a1, v658, 0, MethodHandles.Lookup.class);
                        v657 = env;
                        NativeSupport.raw(a1, v658, 1, String.class);
                        v657 = env;
                        NativeSupport.raw(a1, v658, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_669;
                        }
                        v665 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_669;
                        }
                        // goto LABEL_669;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_669;
                        }
                        v667 = env;
                        if (self.findStatic == 0) {
                            v712 = NativeSupport.raw(a1);
                            // label LABEL_671:
                            v194 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_674;
                            }
                            if ((NativeSupport.raw(a1, v712, Pl.class)) != 0) {
                                // goto LABEL_673;
                            }
                            // goto LABEL_675;
                        }
                        v739 = NativeSupport.raw(a1, "c");
                        v750 = v655.findStatic();
                        // goto LABEL_669;
                        v657 = env;
                        v671 = NativeSupport.raw(a1, 3, Class.class, 0, v739, v665, MethodHandles.Lookup.class);
                        v657 = env;
                        NativeSupport.raw(a1, v671, 0, Object.class);
                        if (Long.class == 0) {
                            // label LABEL_669:
                            v712 = NativeSupport.exceptionOccurred();
                            // goto LABEL_671;
                        }
                        v676 = env;
                        if (Long.TYPE == 0) {
                            // label LABEL_670:
                            v712 = NativeSupport.raw(a1);
                            // goto LABEL_671;
                        }
                        v678 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v671[1] = v678;
                        v671[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_669;
                        }
                        v681 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_669;
                        }
                        v657 = env;
                        v683 = NativeSupport.raw(a1, 3, Object.class, 0, v671);
                        v683[0] = v655;
                        v683[1] = aWd;
                        v683[2] = v681;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_669;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_669;
                        }
                        v741 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_669;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_669;
                        }
                        v741 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_669;
                        }
                        v689 = NewGlobalRef(v741);
                        v741 = sub_46EF4360ED20(a1, 90642, v689);
                        // label LABEL_631:
                        v419 = env;
                        if (Object.class == 0) {
                            // goto LABEL_656;
                        }
                        v691 = NativeSupport.raw(a1, 3, Object.class, 0, v642);
                        v691[0] = arg0;
                        if (Long.class == 0) {
                            // goto LABEL_659;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_659;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_659;
                        }
                        v697 = Long.valueOf();
                        v691[1] = v697;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_669;
                        }
                        v698 = Long.valueOf();
                        v691[2] = v698;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_669;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_659;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_659;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_659;
                        }
                        v702 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_669;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_669;
                        }
                        if (System.class == 0) {
                            // goto LABEL_659;
                        }
                        if (System.class == 0) {
                            // goto LABEL_659;
                        }
                        if (System.currentTimeMillis == 0) {
                            // goto LABEL_659;
                        }
                        v748 = System.currentTimeMillis();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_669;
                        }
                        v749 = v752;
                        if (AE.class == 0) {
                            // goto LABEL_659;
                        }
                        if (AE.class == 0) {
                            // goto LABEL_659;
                        }
                        if (self. >= init>) {
                            // goto LABEL_659;
                        }
                        if (v462 == 0) {
                            // label LABEL_657:
                            v459 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_659;
                            // label LABEL_660:
                            v639 = NativeSupport.raw(a1);
                            // label LABEL_661:
                            v194 = env;
                            v638 = NativeSupport.raw(a1, v639, Pl.class);
                            // label LABEL_663:
                            if (v638 == 0) {
                                // goto LABEL_675;
                            }
                            // label LABEL_673:
                            // label LABEL_535:
                            if (((int)(NativeSupport.raw(90645, v741))) == 0) {
                                v589 = Object.lookup();
                                return;
                                v591 = new Class[3];
                                v591[0] = MethodHandles.Lookup.class;
                                v591[1] = String.class;
                                v591[2] = MethodType.class;
                                v598 = MethodType.methodType();
                                return;
                                v589.findStatic();
                                return;
                                v603 = new Class[3];
                                v603[0] = Object.class;
                                v603[1] = Long.TYPE;
                                v603[2] = Long.TYPE;
                                v612 = MethodType.methodType();
                                v614 = new Object[3];
                                v614[0] = v589;
                                v614[1] = "\u00c2";
                                v614[2] = v612;
                                v741 = InternalUtil.invokeMethodHandle();
                                v741 = InternalUtil.spreadOf();
                                v288 = NewGlobalRef(v741);
                                // label LABEL_257:
                                v741 = sub_46EF4360ED20(a1, 90645, v288);
                                // goto LABEL_218;
                            }
                            // goto LABEL_218;
                            // goto LABEL_674;
                        }
                        super.<init>(v653);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_669;
                        }
                        if (Map.class == 0) {
                            // goto LABEL_659;
                        }
                        if (self.put == 0) {
                            // goto LABEL_669;
                        }
                        if (v639 != 0) {
                            v742 = v639.put(&0xFB00E523F13B93E1);
                            return;
                            // goto LABEL_669;
                        }
                        v676 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_669;
                        // goto LABEL_670;
                        v712 = NativeSupport.raw(a1);
                        // goto LABEL_671;
                        // goto LABEL_531;
                        // goto LABEL_565;
                        // label LABEL_530:
                        v586 = NativeSupport.exceptionOccurred();
                        // goto LABEL_532;
                        // label LABEL_531:
                        v586 = NativeSupport.raw(a1);
                        // goto LABEL_532;
                        // goto LABEL_564;
                        // label LABEL_565:
                        v586 = NativeSupport.raw(a1);
                        // label LABEL_532:
                        v194 = env;
                        if ((NativeSupport.raw(a1, v586, Pl.class)) == 0) {
                            // goto LABEL_675;
                        }
                        // goto LABEL_534;
                        // label LABEL_674:
                        NativeSupport.raw(a1);
                        // goto LABEL_675;
                    }
                    v457 = env;
                    if (NullPointerException.class == 0) {
                        v455 = NativeSupport.raw(a1);
                        // label LABEL_585:
                        v414 = env;
                        if ((NativeSupport.raw(a1, v455, Pl.class)) == 0) {
                            v638 = v455 instanceof Pl;
                            // goto LABEL_663;
                        }
                        // label LABEL_374:
                        if (((int)(NativeSupport.raw(90615, v741))) != 0) {
                            // goto LABEL_571;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_659;
                        }
                        if (lookup == 0) {
                            // goto LABEL_659;
                        }
                        v417 = Object.lookup();
                        // goto LABEL_659;
                        v419 = env;
                        if (Class.class == 0) {
                            // goto LABEL_656;
                        }
                        v420 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v419 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_656;
                        }
                        NativeSupport.raw(a1, v420, 0, MethodHandles.Lookup.class);
                        v419 = env;
                        if (String.class == 0) {
                            // goto LABEL_656;
                        }
                        NativeSupport.raw(a1, v420, 1, String.class);
                        v419 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_656;
                        }
                        NativeSupport.raw(a1, v420, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_659;
                        }
                        v427 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_659;
                        }
                        // goto LABEL_659;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_659;
                        }
                        v429 = env;
                        v730 = NativeSupport.raw(a1, "c");
                        v417.findStatic();
                        v435 = env;
                        v436 = NativeSupport.raw(a1, 3, Class.class, 0, v730, v427, MethodHandles.Lookup.class);
                        v435 = env;
                        NativeSupport.raw(a1, v436, 0, Object.class);
                        if (Long.class == 0) {
                            // label LABEL_402:
                            v454 = NativeSupport.exceptionOccurred();
                            // goto LABEL_567;
                        }
                        v441 = env;
                        if (Long.TYPE == 0) {
                            v454 = NativeSupport.raw(a1);
                            // label LABEL_567:
                            if ((v454 instanceof Pl) != 0) {
                                // goto LABEL_535;
                            }
                            // label LABEL_569:
                            v254 = env;
                            // goto LABEL_676;
                        }
                        v443 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v436[1] = v443;
                        v436[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_402;
                        }
                        v446 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_402;
                        }
                        v435 = env;
                        v448 = NativeSupport.raw(a1, 3, Object.class, 0, v436);
                        v448[0] = v417;
                        v448[1] = "\u00c2";
                        v448[2] = v446;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_402;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_402;
                        }
                        v741 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_402;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_402;
                        }
                        v741 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_402;
                        }
                        v622 = NewGlobalRef(v741);
                        v741 = sub_46EF4360ED20(a1, 90615, v622);
                        // label LABEL_571:
                        v419 = env;
                        v624 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v624[0] = v454;
                        if (Long.class == 0) {
                            // goto LABEL_659;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_659;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_659;
                        }
                        v630 = Long.valueOf();
                        v624[1] = v630;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_659;
                        }
                        v631 = Long.valueOf();
                        v624[2] = v631;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_659;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_659;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_659;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_659;
                        }
                        v635 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_659;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_659;
                        }
                        if (v635 != 0) {
                            Throw();
                            // goto LABEL_659;
                        }
                        // goto LABEL_657;
                        // label LABEL_656:
                        v639 = NativeSupport.raw(a1);
                        // goto LABEL_661;
                        v454 = NativeSupport.raw(a1);
                        // goto LABEL_567;
                        // goto LABEL_403;
                        // label LABEL_659:
                        v639 = NativeSupport.exceptionOccurred();
                        // goto LABEL_661;
                        // label LABEL_589:
                        v639 = NativeSupport.raw(a1);
                        // goto LABEL_661;
                        // goto LABEL_588;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_413:
                    v455 = NativeSupport.exceptionOccurred();
                    // goto LABEL_585;
                    // label LABEL_410:
                    v455 = NativeSupport.raw(a1);
                    // goto LABEL_585;
                }
                if (Object.class == 0) {
                    // goto LABEL_144;
                }
                if (lookup == 0) {
                    // goto LABEL_144;
                }
                v109 = Object.lookup();
                // goto LABEL_144;
                v63 = env;
                if (Class.class == 0) {
                    // goto LABEL_371;
                }
                v111 = NativeSupport.raw(a1, 3, Class.class, 0);
                v63 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_371;
                }
                NativeSupport.raw(a1, v111, 0, MethodHandles.Lookup.class);
                v63 = env;
                if (String.class == 0) {
                    // goto LABEL_371;
                }
                NativeSupport.raw(a1, v111, 1, String.class);
                v63 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_371;
                }
                NativeSupport.raw(a1, v111, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_144;
                }
                v117 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_144;
                }
                // goto LABEL_144;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_144;
                }
                v72 = env;
                v721 = NativeSupport.raw(a1, "c");
                v750 = v109.findStatic();
                // goto LABEL_144;
                v63 = env;
                v123 = NativeSupport.raw(a1, 3, Class.class, 0, v721, v117, MethodHandles.Lookup.class);
                v63 = env;
                NativeSupport.raw(a1, v123, 0, Object.class);
                v80 = env;
                v129 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v123[1] = v129;
                v123[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_144;
                }
                v132 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_144;
                }
                v63 = env;
                v134 = NativeSupport.raw(a1, 3, Object.class, 0, v123);
                v134[0] = v109;
                v134[1] = aWd;
                v134[2] = v132;
                if (InternalUtil.class == 0) {
                    // goto LABEL_144;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_144;
                }
                v741 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_144;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_144;
                }
                v741 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_144;
                }
                v140 = NewGlobalRef(v741);
                v741 = sub_46EF4360ED20(a1, 90610, v140);
                // goto LABEL_129;
                // goto LABEL_371;
                // goto LABEL_409;
                // label LABEL_144:
                v155 = NativeSupport.exceptionOccurred();
                // goto LABEL_372;
                // goto LABEL_371;
                // label LABEL_408:
                v155 = NativeSupport.raw(a1);
                // goto LABEL_372;
                // goto LABEL_273;
                // label LABEL_337:
                v300 = NativeSupport.raw(a1);
                // goto LABEL_338;
                // goto LABEL_273;
                // label LABEL_370:
                v300 = NativeSupport.raw(a1);
                // goto LABEL_338;
                // label LABEL_369:
                v300 = NativeSupport.raw(a1);
                // goto LABEL_338;
                // goto LABEL_173;
            }
        }
        // goto LABEL_260;
    }

    // native EA: 0x46ef372f4960  ((La/CEs;)Z)
    // lift confidence: low
    public boolean N(CEs arg0) {
            long v9;
            long v11;
            long v12;
            long v18;
            long v19;
            long v25;
            long v26;
            long v32;
            long v33;
            long v37;
            long v39;
            long v45;
            long v46;
            long v50;
            long v52;
            long v58;
            long v59;
            long v63;
            long v65;
            long v71;
            long v72;
            long v76;
            long v78;
            long v80;
            long v87;
            long v89;
            long v93;
            long v97;
            long v99;
            long v102;
            long v104;
            long v110;
            long v112;
            long v118;
            long v119;
            long v123;
            long v125;
            long v127;
            long v134;
            long v139;
            long v145;
            long v148;
            long v150;
            long v156;
            long v158;
            long v164;
            long v165;
            long v169;
            long v171;
            long v173;
            long v180;
            long v185;
            long v190;
            long v193;
            long v195;
            long v201;
            long v203;
            long v209;
            long v210;
            long v214;
            long v216;
            long v218;
            long v225;
            long v230;
            long v237;
            long v240;
            long v242;
            long v248;
            long v250;
            long v256;
            long v257;
            long v261;
            long v263;
            long v265;
            long v268;
            long v272;
            long v280;
            long v287;
            long v290;
            long v292;
            long v298;
            long v300;
            long v306;
            long v307;
            long v311;
            long v314;
            long v315;
            long v317;
            long v320;
            long v324;
            long v325;
            long v328;
            long v331;
            long v336;
            long v337;
            long v341;
            long v343;
            long v345;
            long v352;
            long v357;
            long v366;
            long v368;
            long v374;
            long v380;
            long v386;
            long v389;
            long v391;
            long v397;
            long v399;
            long v401;
            long v407;
            long v412;
            long v417;
            long v421;
            long v423;
            long v429;
            long v434;
            long v436;
            long v443;
            long v448;
            long v453;
            long v456;
            long v458;
            long v464;
            long v467;
            long v469;
            long v476;
            long v481;
            long v487;
            long v490;
            long v492;
            long v498;
            long v500;
            long v502;
            long v509;
            long v514;
            long v520;
            long v523;
            long v525;
            long v531;
            long v532;
            long v537;
            long v539;
            long v541;
            long v543;
            long v546;
            long v547;
            long v549;
            long v550;
            long v551;
            long v555;
            long v556;
            long v561;

        v9 = CFE.a ^ 0x48708C069CD2;
        if (((int)(NativeSupport.raw(90598, v555))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_270;
            }
            if (lookup == 0) {
                // goto LABEL_270;
            }
            v314 = Object.lookup();
            // goto LABEL_270;
            v11 = env;
            if (Class.class == 0) {
                // goto LABEL_282;
            }
            v317 = NativeSupport.raw(a1, 3, Class.class, 0);
            v11 = env;
            // label LABEL_282:
            v315 = NativeSupport.raw(a1);
            // label LABEL_283:
            v328 = env;
            if ((NativeSupport.raw(a1, v315, Pl.class)) != 0) {
                // goto LABEL_286;
            }
            // label LABEL_299:
            Throw(v315);
            return false;
            // label LABEL_298:
            NativeSupport.raw(a1);
            // goto LABEL_299;
            NativeSupport.raw(a1, v317, 2, v320);
            if (methodType == 0) {
                // goto LABEL_278;
            }
            v324 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_278;
            }
            if (CFE.class == 0) {
                // goto LABEL_278;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_278;
            }
            v89 = env;
            if (self.findStatic == 0) {
                // goto LABEL_470;
            }
            v546 = NativeSupport.raw(a1, "c");
            v561 = v314.findStatic();
            // goto LABEL_278;
            v25 = env;
            if (Class.class == 0) {
                // goto LABEL_471;
            }
            v380 = NativeSupport.raw(a1, 2, Class.class, 0, v546, v324);
            if (Long.class == 0) {
                // goto LABEL_278;
            }
            v97 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_472;
            }
            v386 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v380[0] = v386;
            v380[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_278;
            }
            v389 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_278;
            }
            v25 = env;
            if (Object.class == 0) {
                // goto LABEL_471;
            }
            v391 = NativeSupport.raw(a1, 3, Object.class, 0, v380);
            v391[0] = v314;
            v391[1] = aBxes;
            v391[2] = v389;
            if (InternalUtil.class == 0) {
                // goto LABEL_278;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_278;
            }
            v555 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_278;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_278;
            }
            v555 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_278;
            }
            v397 = NewGlobalRef(v555);
            v555 = sub_46EF4360ED20(a1, 90598, v397);
        }
        v11 = env;
        if (Object.class == 0) {
            // goto LABEL_282;
        }
        v12 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_270;
        }
        if (Long.class == 0) {
            // goto LABEL_270;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_270;
        }
        v18 = Long.valueOf();
        v12[0] = v18;
        if (NativeSupport.hasException()) {
            // goto LABEL_270;
        }
        v19 = Long.valueOf();
        v12[1] = v19;
        // label LABEL_270:
        v315 = NativeSupport.exceptionOccurred();
        // goto LABEL_283;
        if (((int)(NativeSupport.raw(90600, v555))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_278;
            }
            if (lookup == 0) {
                // goto LABEL_278;
            }
            v399 = Object.lookup();
            // goto LABEL_278;
            v25 = env;
            if (Class.class == 0) {
                // goto LABEL_471;
            }
            v401 = NativeSupport.raw(a1, 3, Class.class, 0);
            v25 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_471;
            }
            NativeSupport.raw(a1, v401, 0, MethodHandles.Lookup.class);
            v25 = env;
            if (String.class == 0) {
                // goto LABEL_471;
            }
            NativeSupport.raw(a1, v401, 1, String.class);
            v25 = env;
            if (MethodType.class == 0) {
                // goto LABEL_471;
            }
            NativeSupport.raw(a1, v401, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_278;
            }
            v407 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_278;
            }
            // goto LABEL_278;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_278;
            }
            v89 = env;
            if (self.findStatic == 0) {
                // goto LABEL_470;
            }
            v547 = NativeSupport.raw(a1, "c");
            v399.findStatic();
            // goto LABEL_278;
            v25 = env;
            if (Class.class == 0) {
                // goto LABEL_471;
            }
            v412 = NativeSupport.raw(a1, 3, Class.class, 0, v547, v407);
            v25 = env;
            if (Object.class == 0) {
                // goto LABEL_471;
            }
            NativeSupport.raw(a1, v412, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_278;
            }
            v97 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_472;
            }
            v417 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v412[1] = v417;
            v412[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_278;
            }
            v421 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_278;
            }
            v25 = env;
            if (Object.class == 0) {
                // goto LABEL_471;
            }
            v423 = NativeSupport.raw(a1, 3, Object.class, 0, v412);
            v423[0] = v399;
            v423[1] = aWd;
            v423[2] = v421;
            if (InternalUtil.class == 0) {
                // goto LABEL_278;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_278;
            }
            v555 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_278;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_278;
            }
            v555 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_278;
            }
            v429 = NewGlobalRef(v555);
            v555 = sub_46EF4360ED20(a1, 90600, v429);
        }
        v25 = env;
        if (Object.class == 0) {
            // goto LABEL_471;
        }
        v26 = NativeSupport.raw(a1, 3, Object.class, 0, v532);
        v26[0] = 0x5591291F5D93BADE;
        if (Long.class == 0) {
            // goto LABEL_278;
        }
        if (Long.class == 0) {
            // goto LABEL_278;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_278;
        }
        v32 = Long.valueOf();
        v26[1] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_278;
        }
        v33 = Long.valueOf();
        v26[2] = v33;
        if (NativeSupport.hasException()) {
            // goto LABEL_278;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_278;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_278;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_278;
        }
        v37 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_278;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_278;
        }
        if (v315 == v37) {
            if (((int)(NativeSupport.raw(90604, v555))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_278;
                }
                if (lookup == 0) {
                    // goto LABEL_278;
                }
                v434 = Object.lookup();
                // goto LABEL_278;
                v25 = env;
                if (Class.class == 0) {
                    // goto LABEL_471;
                }
                v436 = NativeSupport.raw(a1, 3, Class.class, 0);
                v25 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_471;
                }
                NativeSupport.raw(a1, v436, 0, MethodHandles.Lookup.class);
                v25 = env;
                if (String.class == 0) {
                    // goto LABEL_471;
                }
                NativeSupport.raw(a1, v436, 1, String.class);
                v25 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_471;
                }
                NativeSupport.raw(a1, v436, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_278;
                }
                v443 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_278;
                }
                // goto LABEL_278;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_278;
                }
                v89 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_470;
                }
                v549 = NativeSupport.raw(a1, "c");
                v434.findStatic();
                // goto LABEL_278;
                v25 = env;
                if (Class.class == 0) {
                    // goto LABEL_471;
                }
                v448 = NativeSupport.raw(a1, 2, Class.class, 0, v549, v443);
                if (Long.class == 0) {
                    // goto LABEL_278;
                }
                v97 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_472;
                }
                v453 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v448[0] = v453;
                v448[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_278;
                }
                v456 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_278;
                }
                v25 = env;
                if (Object.class == 0) {
                    // goto LABEL_471;
                }
                v458 = NativeSupport.raw(a1, 3, Object.class, 0, v448);
                v458[0] = v434;
                v458[1] = aBxes;
                v458[2] = v456;
                if (InternalUtil.class == 0) {
                    // goto LABEL_278;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_278;
                }
                v555 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_278;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_278;
                }
                v555 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_278;
                }
                v464 = NewGlobalRef(v555);
                v555 = sub_46EF4360ED20(a1, 90604, v464);
            }
            v25 = env;
            if (Object.class == 0) {
                // goto LABEL_471;
            }
            v39 = NativeSupport.raw(a1, 2, Object.class, 0, v26);
            if (Long.class == 0) {
                // goto LABEL_278;
            }
            if (Long.class == 0) {
                // goto LABEL_278;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_278;
            }
            v45 = Long.valueOf();
            v39[0] = v45;
            if (NativeSupport.hasException()) {
                // goto LABEL_278;
            }
            v46 = Long.valueOf();
            v39[1] = v46;
            if (NativeSupport.hasException()) {
                // goto LABEL_278;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_278;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_278;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_278;
            }
            v50 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_278;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_278;
            }
            if (((int)(NativeSupport.raw(90608, v555))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_278;
                }
                if (lookup == 0) {
                    // goto LABEL_278;
                }
                v467 = Object.lookup();
                // goto LABEL_278;
                v25 = env;
                if (Class.class == 0) {
                    // goto LABEL_471;
                }
                v469 = NativeSupport.raw(a1, 3, Class.class, 0);
                v25 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_471;
                }
                NativeSupport.raw(a1, v469, 0, MethodHandles.Lookup.class);
                v25 = env;
                if (String.class == 0) {
                    // goto LABEL_471;
                }
                NativeSupport.raw(a1, v469, 1, String.class);
                v25 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_471;
                }
                NativeSupport.raw(a1, v469, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_278;
                }
                v476 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_278;
                }
                // goto LABEL_278;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_278;
                }
                v89 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_470;
                }
                v550 = NativeSupport.raw(a1, "c");
                v467.findStatic();
                // goto LABEL_278;
                v25 = env;
                if (Class.class == 0) {
                    // goto LABEL_471;
                }
                v481 = NativeSupport.raw(a1, 3, Class.class, 0, v550, v476);
                v25 = env;
                if (Object.class == 0) {
                    // goto LABEL_471;
                }
                NativeSupport.raw(a1, v481, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_278;
                }
                v97 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_472;
                }
                v487 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v481[1] = v487;
                v481[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_278;
                }
                v490 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_278;
                }
                v25 = env;
                if (Object.class == 0) {
                    // goto LABEL_471;
                }
                v492 = NativeSupport.raw(a1, 3, Object.class, 0, v481);
                v492[0] = v467;
                v492[1] = aWd;
                v492[2] = v490;
                if (InternalUtil.class == 0) {
                    // goto LABEL_278;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_278;
                }
                v555 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_278;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_278;
                }
                v555 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_278;
                }
                v498 = NewGlobalRef(v555);
                v555 = sub_46EF4360ED20(a1, 90608, v498);
            }
            v25 = env;
            if (Object.class == 0) {
                // goto LABEL_471;
            }
            v52 = NativeSupport.raw(a1, 3, Object.class, 0, v39);
            v52[0] = v50;
            if (Long.class == 0) {
                // goto LABEL_278;
            }
            if (Long.class == 0) {
                // goto LABEL_278;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_278;
            }
            v58 = Long.valueOf();
            v52[1] = v58;
            if (NativeSupport.hasException()) {
                // goto LABEL_278;
            }
            v59 = Long.valueOf();
            v52[2] = v59;
            if (NativeSupport.hasException()) {
                // goto LABEL_278;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_278;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_278;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_278;
            }
            v63 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_278;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_278;
            }
            if (((int)(NativeSupport.raw(90612, v555))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_278;
                }
                if (lookup == 0) {
                    // goto LABEL_278;
                }
                v500 = Object.lookup();
                // goto LABEL_278;
                v25 = env;
                if (Class.class == 0) {
                    // goto LABEL_471;
                }
                v502 = NativeSupport.raw(a1, 3, Class.class, 0);
                v25 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_471;
                }
                NativeSupport.raw(a1, v502, 0, MethodHandles.Lookup.class);
                v25 = env;
                if (String.class == 0) {
                    // goto LABEL_471;
                }
                NativeSupport.raw(a1, v502, 1, String.class);
                v25 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_471;
                }
                NativeSupport.raw(a1, v502, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_278;
                }
                v509 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_278;
                }
                // goto LABEL_278;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_278;
                }
                v89 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_470;
                }
                v551 = NativeSupport.raw(a1, "c");
                v500.findStatic();
                // goto LABEL_278;
                v25 = env;
                if (Class.class == 0) {
                    // goto LABEL_471;
                }
                v514 = NativeSupport.raw(a1, 3, Class.class, 0, v551, v509);
                v25 = env;
                if (Object.class == 0) {
                    // goto LABEL_471;
                }
                NativeSupport.raw(a1, v514, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_278;
                }
                v97 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_472;
                }
                v520 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v514[1] = v520;
                v514[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_278;
                }
                v523 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_278;
                }
                v25 = env;
                if (Object.class == 0) {
                    // goto LABEL_471;
                }
                v525 = NativeSupport.raw(a1, 3, Object.class, 0, v514);
                v525[0] = v500;
                v525[1] = aWd;
                v525[2] = v523;
                if (InternalUtil.class == 0) {
                    // goto LABEL_278;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_278;
                }
                v555 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_278;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_278;
                }
                v555 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_278;
                }
                v531 = NewGlobalRef(v555);
                v555 = sub_46EF4360ED20(a1, 90612, v531);
            }
            v25 = env;
            if (Object.class == 0) {
                // goto LABEL_471;
            }
            v65 = NativeSupport.raw(a1, 3, Object.class, 0, v52);
            v65[0] = v63;
            if (Long.class == 0) {
                // goto LABEL_278;
            }
            if (Long.class == 0) {
                // goto LABEL_278;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_278;
            }
            v71 = Long.valueOf();
            v65[1] = v71;
            if (NativeSupport.hasException()) {
                // goto LABEL_278;
            }
            v72 = Long.valueOf();
            v65[2] = v72;
            if (NativeSupport.hasException()) {
                // goto LABEL_278;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_278;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_278;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_278;
            }
            v76 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_278;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_278;
            }
            if (((int)(NativeSupport.raw(90618, v555))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_278;
                }
                if (lookup == 0) {
                    // goto LABEL_278;
                }
                v78 = Object.lookup();
                // goto LABEL_278;
                v25 = env;
                if (Class.class == 0) {
                    // goto LABEL_471;
                }
                v80 = NativeSupport.raw(a1, 3, Class.class, 0);
                v25 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_471;
                }
                NativeSupport.raw(a1, v80, 0, MethodHandles.Lookup.class);
                v25 = env;
                if (String.class == 0) {
                    // goto LABEL_471;
                }
                NativeSupport.raw(a1, v80, 1, String.class);
                v25 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_471;
                }
                NativeSupport.raw(a1, v80, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_278;
                }
                v87 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_278;
                }
                // goto LABEL_278;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_278;
                }
                v89 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_470;
                }
                v537 = NativeSupport.raw(a1, "c");
                v78.findStatic();
                // goto LABEL_278;
                v25 = env;
                if (Class.class == 0) {
                    // goto LABEL_471;
                }
                v93 = NativeSupport.raw(a1, 2, Class.class, 0, v537, v87);
                if (Long.class == 0) {
                    // goto LABEL_278;
                }
                v97 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_472;
                }
                v99 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v93[0] = v99;
                v93[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_278;
                }
                v102 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_278;
                }
                v25 = env;
                if (Object.class == 0) {
                    // goto LABEL_471;
                }
                v104 = NativeSupport.raw(a1, 3, Object.class, 0, v93);
                v104[0] = v78;
                v104[1] = "\u00c2";
                v104[2] = v102;
                if (InternalUtil.class == 0) {
                    // goto LABEL_278;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_278;
                }
                v555 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_278;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_278;
                }
                v555 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_278;
                }
                v110 = NewGlobalRef(v555);
                v555 = sub_46EF4360ED20(a1, 90618, v110);
            }
            v25 = env;
            if (Object.class == 0) {
                // goto LABEL_471;
            }
            v112 = NativeSupport.raw(a1, 2, Object.class, 0, v65);
            if (Long.class == 0) {
                // goto LABEL_278;
            }
            if (Long.class == 0) {
                // goto LABEL_278;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_278;
            }
            v118 = Long.valueOf();
            v112[0] = v118;
            if (NativeSupport.hasException()) {
                // goto LABEL_278;
            }
            v119 = Long.valueOf();
            v112[1] = v119;
            if (NativeSupport.hasException()) {
                // goto LABEL_278;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_278;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_278;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_278;
            }
            v123 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_278;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_278;
            }
            if (((int)(NativeSupport.raw(90621, v555))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_278;
                }
                if (lookup == 0) {
                    // goto LABEL_278;
                }
                v125 = Object.lookup();
                // goto LABEL_278;
                v25 = env;
                if (Class.class == 0) {
                    // goto LABEL_471;
                }
                v127 = NativeSupport.raw(a1, 3, Class.class, 0);
                v25 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_471;
                }
                NativeSupport.raw(a1, v127, 0, MethodHandles.Lookup.class);
                v25 = env;
                if (String.class == 0) {
                    // goto LABEL_471;
                }
                NativeSupport.raw(a1, v127, 1, String.class);
                v25 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_471;
                }
                NativeSupport.raw(a1, v127, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_278;
                }
                v134 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_278;
                }
                // goto LABEL_278;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_278;
                }
                v89 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_470;
                }
                v539 = NativeSupport.raw(a1, "c");
                v125.findStatic();
                // goto LABEL_278;
                v25 = env;
                if (Class.class == 0) {
                    // goto LABEL_471;
                }
                v139 = NativeSupport.raw(a1, 3, Class.class, 0, v539, v134);
                v25 = env;
                if (Object.class == 0) {
                    // goto LABEL_471;
                }
                NativeSupport.raw(a1, v139, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_278;
                }
                v97 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_472;
                }
                v145 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v139[1] = v145;
                v139[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_278;
                }
                v148 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_278;
                }
                v25 = env;
                if (Object.class == 0) {
                    // goto LABEL_471;
                }
                v150 = NativeSupport.raw(a1, 3, Object.class, 0, v139);
                v150[0] = v125;
                v150[1] = aWd;
                v150[2] = v148;
                if (InternalUtil.class == 0) {
                    // goto LABEL_278;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_278;
                }
                v555 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_278;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_278;
                }
                v555 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_278;
                }
                v156 = NewGlobalRef(v555);
                v555 = sub_46EF4360ED20(a1, 90621, v156);
            }
            v25 = env;
            if (Object.class == 0) {
                // goto LABEL_471;
            }
            v158 = NativeSupport.raw(a1, 3, Object.class, 0, v112);
            v158[0] = v123;
            if (Long.class == 0) {
                // goto LABEL_278;
            }
            if (Long.class == 0) {
                // goto LABEL_278;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_278;
            }
            v164 = Long.valueOf();
            v158[1] = v164;
            if (NativeSupport.hasException()) {
                // goto LABEL_278;
            }
            v165 = Long.valueOf();
            v158[2] = v165;
            if (NativeSupport.hasException()) {
                // goto LABEL_278;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_278;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_278;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_278;
            }
            v169 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_278;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_278;
            }
            if (((int)(NativeSupport.raw(90622, v555))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_278;
                }
                if (lookup == 0) {
                    // goto LABEL_278;
                }
                v171 = Object.lookup();
                // goto LABEL_278;
                v25 = env;
                if (Class.class == 0) {
                    // goto LABEL_471;
                }
                v173 = NativeSupport.raw(a1, 3, Class.class, 0);
                v25 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_471;
                }
                NativeSupport.raw(a1, v173, 0, MethodHandles.Lookup.class);
                v25 = env;
                if (String.class == 0) {
                    // goto LABEL_471;
                }
                NativeSupport.raw(a1, v173, 1, String.class);
                v25 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_471;
                }
                NativeSupport.raw(a1, v173, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_278;
                }
                v180 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_278;
                }
                // goto LABEL_278;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_278;
                }
                v89 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_470;
                }
                v541 = NativeSupport.raw(a1, "c");
                v171.findStatic();
                // goto LABEL_278;
                v25 = env;
                if (Class.class == 0) {
                    // goto LABEL_471;
                }
                v185 = NativeSupport.raw(a1, 2, Class.class, 0, v541, v180);
                if (Long.class == 0) {
                    // goto LABEL_278;
                }
                v97 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_472;
                }
                v190 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v185[0] = v190;
                v185[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_278;
                }
                v193 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_278;
                }
                v25 = env;
                if (Object.class == 0) {
                    // goto LABEL_471;
                }
                v195 = NativeSupport.raw(a1, 3, Object.class, 0, v185);
                v195[0] = v171;
                v195[1] = aBxes;
                v195[2] = v193;
                if (InternalUtil.class == 0) {
                    // goto LABEL_278;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_278;
                }
                v555 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_278;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_278;
                }
                v555 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_278;
                }
                v201 = NewGlobalRef(v555);
                v555 = sub_46EF4360ED20(a1, 90622, v201);
            }
            v25 = env;
            if (Object.class == 0) {
                // goto LABEL_471;
            }
            v203 = NativeSupport.raw(a1, 2, Object.class, 0, v158);
            if (Long.class == 0) {
                // goto LABEL_278;
            }
            if (Long.class == 0) {
                // goto LABEL_278;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_278;
            }
            v209 = Long.valueOf();
            v203[0] = v209;
            if (NativeSupport.hasException()) {
                // goto LABEL_278;
            }
            v210 = Long.valueOf();
            v203[1] = v210;
            if (NativeSupport.hasException()) {
                // goto LABEL_278;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_278;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_278;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_278;
            }
            v214 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_278;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_278;
            }
            if (((int)(NativeSupport.raw(90624, v555))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_278;
                }
                if (lookup == 0) {
                    // goto LABEL_278;
                }
                v216 = Object.lookup();
                // goto LABEL_278;
                v25 = env;
                if (Class.class == 0) {
                    // goto LABEL_471;
                }
                v218 = NativeSupport.raw(a1, 3, Class.class, 0);
                v25 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_471;
                }
                NativeSupport.raw(a1, v218, 0, MethodHandles.Lookup.class);
                v25 = env;
                if (String.class == 0) {
                    // goto LABEL_471;
                }
                NativeSupport.raw(a1, v218, 1, String.class);
                v25 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_471;
                }
                NativeSupport.raw(a1, v218, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_278;
                }
                v225 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_278;
                }
                // goto LABEL_278;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_278;
                }
                v89 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_470;
                }
                v543 = NativeSupport.raw(a1, "c");
                v216.findStatic();
                // goto LABEL_278;
                v25 = env;
                if (Class.class == 0) {
                    // goto LABEL_471;
                }
                v230 = NativeSupport.raw(a1, 4, Class.class, 0, v543, v225);
                v25 = env;
                if (Object.class == 0) {
                    // goto LABEL_471;
                }
                NativeSupport.raw(a1, v230, 0, Object.class);
                v230[1] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_278;
                }
                v97 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_472;
                }
                v237 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v230[2] = v237;
                v230[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_278;
                }
                v240 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_278;
                }
                v25 = env;
                if (Object.class == 0) {
                    // goto LABEL_471;
                }
                v242 = NativeSupport.raw(a1, 3, Object.class, 0, v230);
                v242[0] = v216;
                v242[1] = aWd;
                v242[2] = v240;
                if (InternalUtil.class == 0) {
                    // goto LABEL_278;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_278;
                }
                v555 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_278;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_278;
                }
                v555 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_278;
                }
                v248 = NewGlobalRef(v555);
                v555 = sub_46EF4360ED20(a1, 90624, v248);
            }
            v25 = env;
            if (Object.class == 0) {
                // goto LABEL_471;
            }
            v250 = NativeSupport.raw(a1, 4, Object.class, 0, v203);
            v250[0] = v169;
            v250[1] = v214;
            if (Long.class == 0) {
                // goto LABEL_278;
            }
            if (Long.class == 0) {
                // goto LABEL_278;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_278;
            }
            v256 = Long.valueOf();
            v250[2] = v256;
            if (NativeSupport.hasException()) {
                // goto LABEL_278;
            }
            v257 = Long.valueOf();
            v250[3] = v257;
            if (NativeSupport.hasException()) {
                // goto LABEL_278;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_278;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_278;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_278;
            }
            v261 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_278;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_278;
            }
            if (((int)(NativeSupport.raw(90626, v555))) != 0) {
                // goto LABEL_253;
            }
            // label LABEL_278:
            v325 = NativeSupport.exceptionOccurred();
            // goto LABEL_279;
            v25 = env;
            if (Class.class == 0) {
                // goto LABEL_471;
            }
            v265 = NativeSupport.raw(a1, 3, Class.class, 0);
            v25 = env;
            // label LABEL_471:
            v325 = NativeSupport.raw(a1);
            // goto LABEL_279;
            NativeSupport.raw(a1, v265, 2, v268);
            if (methodType == 0) {
                // goto LABEL_278;
            }
            v272 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_278;
            }
            // goto LABEL_278;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_278;
            }
            v89 = env;
            NativeSupport.raw(a1, "c");
            v263.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_278;
            }
            if (Boolean.class == 0) {
                // goto LABEL_278;
            }
            v97 = env;
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v25 = env;
            if (Class.class == 0) {
                // goto LABEL_471;
            }
            v280 = NativeSupport.raw(a1, 4, Class.class, 0);
            v25 = env;
            if (Object.class == 0) {
                // goto LABEL_471;
            }
            NativeSupport.raw(a1, v280, 0, Object.class);
            v280[1] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_278;
            }
            v97 = env;
            v287 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v280[2] = v287;
            v280[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_278;
            }
            v290 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_278;
            }
            v25 = env;
            v292 = NativeSupport.raw(a1, 3, Object.class, 0, v280, v272);
            v292[0] = v263;
            v292[1] = aWd;
            v292[2] = v290;
            v555 = InternalUtil.invokeMethodHandle();
            v555 = InternalUtil.spreadOf();
            v298 = NewGlobalRef(v555);
            v555 = sub_46EF4360ED20(a1, 90626, v298);
            // label LABEL_253:
            v25 = env;
            v300 = NativeSupport.raw(a1, 4, Object.class, 0, v250);
            v300[0] = v76;
            v300[1] = v261;
            v306 = Long.valueOf();
            v300[2] = v306;
            v307 = Long.valueOf();
            v300[3] = v307;
            v311 = InternalUtil.invokeSpread();
            v556 = (int)(v311.booleanValue());
            return false;
            // goto LABEL_278;
            // goto LABEL_471;
            // goto LABEL_278;
            // goto LABEL_471;
            // label LABEL_472:
            v325 = NativeSupport.raw(a1);
            // label LABEL_279:
            v328 = env;
            if ((NativeSupport.raw(a1, v325, Pl.class)) != 0) {
                // label LABEL_286:
                if (((int)(NativeSupport.raw(90628, v555))) == 0) {
                    v343 = Object.lookup();
                    return false;
                    v345 = new Class[3];
                    v345[0] = MethodHandles.Lookup.class;
                    v345[1] = String.class;
                    v345[2] = MethodType.class;
                    v352 = MethodType.methodType();
                    return false;
                    v343.findStatic();
                    return false;
                    v357 = new Class[3];
                    v357[0] = Object.class;
                    v357[1] = Long.TYPE;
                    v357[2] = Long.TYPE;
                    v366 = MethodType.methodType();
                    v368 = new Object[3];
                    v368[0] = v343;
                    v368[1] = "\u00c2";
                    v368[2] = v366;
                    v555 = InternalUtil.invokeMethodHandle();
                    v555 = InternalUtil.spreadOf();
                    v374 = NewGlobalRef(v555);
                    v555 = sub_46EF4360ED20(a1, 90628, v374);
                }
                v331 = new Object[3];
                v331[0] = v325;
                v336 = Long.valueOf();
                v331[1] = v336;
                v337 = Long.valueOf();
                v331[2] = v337;
                v341 = InternalUtil.invokeSpread();
                if (v341 != 0) {
                    Throw();
                    return false;
                }
                // label LABEL_382:
                return false;
            }
            // goto LABEL_299;
            // goto LABEL_298;
            // label LABEL_470:
            v325 = NativeSupport.raw(a1);
            // goto LABEL_279;
        }
        if (self.j != 0) {
            v556 = self.j.s(arg0);
            return false;
        }
        // goto LABEL_382;
    }

    // native EA: 0x46ef372fad40  ((La/CEs;)F)
    // lift confidence: low
    public float a(CEs arg0) {
        // assembly fallback; JNI calls observed: CallIntMethodA x1, CallStaticFloatMethodA x1, ExceptionCheck x126, ExceptionClear x304, ExceptionOccurred x302, GetObjectField x1, GetStaticLongField x1, GetStaticObjectField x26, IsInstanceOf x299, IsSameObject x1, NewGlobalRef x12, NewObjectArray x48, NewStringUTF x24, SetObjectArrayElement x140, Throw x2, ThrowNew x2
        // no recoverable value in 0-byte assembly body; defaulted
        return 0.0f;
    }

    // native EA: 0x46ef373087d0  ((La/CEs;)Z)
    // lift confidence: low
    public boolean v(CEs arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v26;
            byte v29;
            long v33;
            long v36;
            long v44;
            long v49;
            long v55;
            long v58;
            long v60;
            long v66;
            long v68;
            long v69;
            long v72;
            long v74;
            long v75;
            long v81;
            long v82;
            long v86;
            long v88;
            long v89;
            long v91;
            long v98;
            long v100;
            long v105;
            long v106;
            long v111;
            long v113;
            long v117;
            long v118;
            long v122;
            long v127;
            long v128;
            long v132;
            long v133;
            long v136;
            long v138;
            long v145;
            long v150;
            long v159;
            long v161;
            long v167;
            long v173;
            long v176;
            long v182;
            long v187;
            long v191;
            long v192;
            long v196;

        v9 = CFE.a ^ 0x44C8B1C541BE;
        if (((int)(NativeSupport.raw(90630, v191))) == 0) {
            v33 = Object.lookup();
            v36 = new Class[3];
            v36[0] = MethodHandles.Lookup.class;
            v36[1] = String.class;
            v36[2] = MethodType.class;
            v44 = MethodType.methodType();
            v196 = v33.findStatic();
            return false;
            v49 = new Class[2];
            v55 = GetStaticObjectField(Long.class);
            v49[0] = v55;
            v49[1] = Long.TYPE;
            v58 = MethodType.methodType();
            v60 = new Object[3];
            v60[0] = v33;
            v60[1] = "\u00c2";
            v60[2] = v58;
            v191 = InternalUtil.invokeMethodHandle();
            v191 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v191);
            v191 = sub_46EF4360ED20(a1, 90630, v66);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (self == 0) {
            v68 = env;
            if (NullPointerException.class == 0) {
                // label LABEL_153:
                v69 = NativeSupport.raw(a1);
                // label LABEL_63:
                v72 = env;
                if (Pl.class == 0) {
                    // goto LABEL_118;
                }
                if ((NativeSupport.raw(a1, v69, Pl.class)) == 0) {
                    // goto LABEL_119;
                }
                if (((int)(NativeSupport.raw(90632, v191))) != 0) {
                    // label LABEL_66:
                    v74 = env;
                    v75 = NativeSupport.raw(a1, 3, Object.class, 0, v11);
                    v75[0] = v69;
                    if (Long.class == 0) {
                        // goto LABEL_82;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_82;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_82;
                    }
                    v81 = Long.valueOf();
                    v75[1] = v81;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_82;
                    }
                    v82 = Long.valueOf();
                    v75[2] = v82;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_82;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_82;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_82;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_82;
                    }
                    v86 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_82;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_82;
                    }
                    if (v86 != 0) {
                        Throw();
                        // label LABEL_82:
                        v89 = NativeSupport.exceptionOccurred();
                        // goto LABEL_103;
                    }
                    v173 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_82;
                    v89 = NativeSupport.raw(a1);
                    // label LABEL_103:
                    v72 = env;
                    if ((NativeSupport.raw(a1, v89, Pl.class)) != 0) {
                        // label LABEL_106:
                        if (((int)(NativeSupport.raw(90634, v191))) == 0) {
                            v136 = Object.lookup();
                            return false;
                            v138 = new Class[3];
                            v138[0] = MethodHandles.Lookup.class;
                            v138[1] = String.class;
                            v138[2] = MethodType.class;
                            v145 = MethodType.methodType();
                            return false;
                            v136.findStatic();
                            return false;
                            v150 = new Class[3];
                            v150[0] = Object.class;
                            v150[1] = Long.TYPE;
                            v150[2] = Long.TYPE;
                            v159 = MethodType.methodType();
                            v161 = new Object[3];
                            v161[0] = v136;
                            v161[1] = "\u00c2";
                            v161[2] = v159;
                            v191 = InternalUtil.invokeMethodHandle();
                            v191 = InternalUtil.spreadOf();
                            v167 = NewGlobalRef(v191);
                            v191 = sub_46EF4360ED20(a1, 90634, v167);
                        }
                        v122 = new Object[3];
                        v122[0] = v89;
                        v127 = Long.valueOf();
                        v122[1] = v127;
                        v128 = Long.valueOf();
                        v122[2] = v128;
                        v132 = InternalUtil.invokeSpread();
                        if (v132 == 0) {
                            return false;
                        }
                        v133 = env;
                        // label LABEL_120:
                        NativeSupport.raw(a1);
                        return false;
                    }
                    // label LABEL_119:
                    v133 = env;
                    // goto LABEL_120;
                    // label LABEL_118:
                    NativeSupport.raw(a1);
                    // goto LABEL_119;
                    // label LABEL_102:
                    v89 = NativeSupport.raw(a1);
                    // goto LABEL_103;
                }
                if (Object.class == 0) {
                    // goto LABEL_82;
                }
                if (lookup == 0) {
                    // goto LABEL_82;
                }
                v88 = Object.lookup();
                // goto LABEL_82;
                v74 = env;
                if (Class.class == 0) {
                    // goto LABEL_102;
                }
                v91 = NativeSupport.raw(a1, 3, Class.class, 0);
                v74 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_102;
                }
                NativeSupport.raw(a1, v91, 0, MethodHandles.Lookup.class);
                v74 = env;
                if (String.class == 0) {
                    // goto LABEL_102;
                }
                NativeSupport.raw(a1, v91, 1, String.class);
                v74 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_102;
                }
                NativeSupport.raw(a1, v91, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_82;
                }
                v98 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_82;
                }
                // goto LABEL_82;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_82;
                }
                v100 = env;
                if (self.findStatic == 0) {
                    v89 = NativeSupport.raw(a1);
                    // goto LABEL_103;
                }
                v187 = NativeSupport.raw(a1, "c");
                v88.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_82;
                }
                if (Pl.class == 0) {
                    NativeSupport.exceptionOccurred();
                    // goto LABEL_119;
                }
                v105 = env;
                v106 = NativeSupport.raw(a1, 3, Class.class, 0, v187, v98, MethodHandles.Lookup.class, v191);
                v105 = env;
                NativeSupport.raw(a1, v106, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_101;
                }
                v111 = env;
                if (Long.TYPE == 0) {
                    v118 = NativeSupport.raw(a1);
                    // goto LABEL_171;
                }
                v113 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v106[1] = v113;
                v106[2] = Long.TYPE;
                // label LABEL_101:
                // label LABEL_171:
                if ((v118 instanceof Pl) == 0) {
                    v133 = env;
                    // goto LABEL_120;
                }
                // goto LABEL_106;
                v105 = env;
                v176 = NativeSupport.raw(a1, 3, Object.class, 0, v106);
                v176[0] = v88;
                v176[1] = "\u00c2";
                v176[2] = v117;
                v191 = InternalUtil.invokeMethodHandle();
                v191 = InternalUtil.spreadOf();
                v182 = NewGlobalRef(v191);
                v191 = sub_46EF4360ED20(a1, 90632, v182);
                // goto LABEL_66;
                // goto LABEL_101;
                v118 = NativeSupport.raw(a1);
                // goto LABEL_171;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_62:
                v69 = NativeSupport.exceptionOccurred();
                // goto LABEL_63;
            }
        }
        if (CFE.class == 0) {
            // goto LABEL_62;
        }
        if (self.D == 0) {
            // goto LABEL_62;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_62;
        }
        if (Integer.class == 0) {
            // goto LABEL_62;
        }
        if (Integer.class == 0) {
            // goto LABEL_62;
        }
        v26 = env;
        if (Integer.valueOf == 0) {
            v69 = NativeSupport.raw(a1);
            // goto LABEL_63;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_62;
        }
        if (Map.class == 0) {
            // goto LABEL_62;
        }
        if (self.getOrDefault == 0) {
            // goto LABEL_62;
        }
        if (v118.D != 0) {
            v192 = v118.D.getOrDefault(arg0);
            if (NativeSupport.hasException()) {
                // goto LABEL_62;
            }
            if (Integer.class == 0) {
                // goto LABEL_62;
            }
            v29 = v192 instanceof Integer;
            if (v29 == 0) {
                // label LABEL_151:
                v68 = env;
                NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
                // goto LABEL_62;
                // goto LABEL_153;
            }
            if (Integer.class == 0) {
                // goto LABEL_62;
            }
            if (self.intValue == 0) {
                // goto LABEL_62;
            }
            if (v192 != 0) {
                v192 = v192.intValue();
                return false;
                // goto LABEL_62;
            }
        }
        // goto LABEL_151;
    }

    // native EA: 0x46ef3730a780  ((La/CEs;)Z)
    // lift confidence: low
    public boolean Y(CEs arg0) {
            long v10;
            long v12;
            long v17;
            long v18;
            long v22;
            long v24;
            long v25;
            long v31;
            long v32;
            long v36;
            long v38;
            long v44;
            long v45;
            long v49;
            long v51;
            long v57;
            long v58;
            long v62;
            long v65;
            long v67;
            long v74;
            long v79;
            long v85;
            long v88;
            long v90;
            long v96;
            long v98;
            long v99;
            long v101;
            long v108;
            long v110;
            long v114;
            long v119;
            long v120;
            long v124;
            long v126;
            long v132;
            long v134;
            long v136;
            long v143;
            long v149;
            long v155;
            long v158;
            long v160;
            long v166;
            long v168;
            long v170;
            long v173;
            long v176;
            long v184;
            long v192;
            long v195;
            long v197;
            long v203;
            long v204;
            long v206;
            long v208;
            long v209;
            long v211;
            long v215;
            long v216;
            long v220;
            long v222;
            long v223;
            long v225;
            long v228;
            long v229;
            long v231;
            long v235;
            long v236;
            long v240;
            long v242;
            long v243;
            long v245;
            long v248;
            long v249;
            long v255;
            long v256;
            long v260;
            long v262;
            long v263;
            long v265;
            long v266;
            long v269;
            long v273;
            long v275;
            long v281;
            long v282;
            long v287;
            long v289;
            long v292;
            long v293;
            long v295;
            long v296;
            long v299;
            long v303;
            long v305;
            long v311;
            long v312;
            long v317;
            long v319;
            long v322;
            long v323;
            long v325;
            long v332;
            long v334;
            long v340;
            long v341;
            long v346;
            long v348;
            long v351;
            long v352;
            long v354;
            long v356;
            long v358;
            long v364;
            long v368;
            long v374;
            long v377;
            long v383;
            long v385;
            int v389;
            long v397;
            long v402;
            long v403;
            long v407;
            long v409;
            long v411;
            long v418;
            long v423;
            long v432;
            long v434;
            long v440;
            long v442;
            long v445;
            long v447;
            long v448;
            long v454;
            long v456;
            long v460;
            long v465;
            long v467;
            long v470;
            long v472;
            long v478;
            long v480;
            long v486;
            long v487;
            long v491;
            long v493;
            long v495;
            long v501;
            long v506;
            long v511;
            long v514;
            long v516;
            long v522;
            long v524;
            long v530;
            long v531;
            long v535;
            long v537;
            long v539;
            long v542;
            long v545;
            long v553;
            long v560;
            long v563;
            long v565;
            long v571;
            long v573;
            long v579;
            long v580;
            long v584;
            long v586;
            long v588;
            long v594;
            long v596;
            long v597;
            long v599;
            long v601;
            long v604;
            long v606;
            long v611;
            long v612;
            long v613;
            long v614;
            long v615;
            long v617;
            long v618;

        v10 = CFE.a ^ 0x775CE4CACFB6;
        v612.m256i_i64[1] = 0x525B83A4C68F;
        v612.m256i_i64[0] = v10;
        if (((int)(NativeSupport.raw(90922, v614))) == 0) {
            v65 = Object.lookup();
            return false;
            v67 = new Class[3];
            v67[0] = MethodHandles.Lookup.class;
            v67[1] = String.class;
            v67[2] = MethodType.class;
            v74 = MethodType.methodType();
            v617 = v65.findStatic();
            return false;
            v79 = new Class[2];
            v85 = GetStaticObjectField(Long.class);
            v79[0] = v85;
            v79[1] = Long.TYPE;
            v88 = MethodType.methodType();
            v90 = new Object[3];
            v90[0] = v65;
            v90[1] = "\u00c2";
            v90[2] = v88;
            v614 = InternalUtil.invokeMethodHandle();
            v614 = InternalUtil.spreadOf();
            v96 = NewGlobalRef(v614);
            v614 = sub_46EF4360ED20(a1, 90922, v96);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v612.m256i_i64[0] = 0x6E895369A206BA6;
        v612.m256i_i64[1] = v10;
        if (((int)(NativeSupport.raw(90923, v614))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_84;
            }
            if (lookup == 0) {
                // goto LABEL_84;
            }
            v98 = Object.lookup();
            // goto LABEL_84;
            v24 = env;
            if (Class.class == 0) {
                // goto LABEL_166;
            }
            v101 = NativeSupport.raw(a1, 3, Class.class, 0);
            v24 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_166;
            }
            NativeSupport.raw(a1, v101, 0, MethodHandles.Lookup.class);
            v24 = env;
            if (String.class == 0) {
                // goto LABEL_166;
            }
            NativeSupport.raw(a1, v101, 1, String.class);
            v24 = env;
            if (MethodType.class == 0) {
                // goto LABEL_166;
            }
            NativeSupport.raw(a1, v101, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_84;
            }
            v108 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_84;
            }
            // goto LABEL_84;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_84;
            }
            v110 = env;
            if (self.findStatic == 0) {
                // goto LABEL_298;
            }
            v594 = NativeSupport.raw(a1, "c");
            v98.findStatic();
            // goto LABEL_84;
            v24 = env;
            if (Class.class == 0) {
                // goto LABEL_166;
            }
            v114 = NativeSupport.raw(a1, 3, Class.class, 0, v594, v108);
            v24 = env;
            if (Object.class == 0) {
                // goto LABEL_166;
            }
            NativeSupport.raw(a1, v114, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_84;
            }
            v119 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_309;
            }
            v120 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v114[1] = v120;
            v114[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_84;
            }
            v124 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_84;
            }
            v24 = env;
            if (Object.class == 0) {
                // goto LABEL_166;
            }
            v126 = NativeSupport.raw(a1, 3, Object.class, 0, v114);
            v126[0] = v98;
            v126[1] = aWd;
            v126[2] = v124;
            if (InternalUtil.class == 0) {
                // goto LABEL_84;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_84;
            }
            v614 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_84;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_84;
            }
            v614 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_84;
            }
            v132 = NewGlobalRef(v614);
            v614 = sub_46EF4360ED20(a1, 90923, v132);
        }
        v24 = env;
        if (Object.class == 0) {
            // goto LABEL_166;
        }
        v25 = NativeSupport.raw(a1, 3, Object.class, 0, v12);
        v25[0] = arg0;
        if (Long.class == 0) {
            // goto LABEL_84;
        }
        if (Long.class == 0) {
            // goto LABEL_84;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_84;
        }
        v31 = Long.valueOf();
        v25[1] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_84;
        }
        v32 = Long.valueOf();
        v25[2] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_84;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_84;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_84;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_84;
        }
        v36 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_84;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_84;
        }
        v612.m256i_i64[0] = 0x6F1B77AB3CFC9AB;
        v612.m256i_i64[1] = v10;
        if (((int)(NativeSupport.raw(90926, v614))) != 0) {
            // goto LABEL_28;
        }
        if (Object.class == 0) {
            // goto LABEL_84;
        }
        if (lookup == 0) {
            // goto LABEL_84;
        }
        v134 = Object.lookup();
        // goto LABEL_84;
        v24 = env;
        if (Class.class == 0) {
            // goto LABEL_166;
        }
        v136 = NativeSupport.raw(a1, 3, Class.class, 0);
        v24 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_166;
        }
        NativeSupport.raw(a1, v136, 0, MethodHandles.Lookup.class);
        v24 = env;
        if (String.class == 0) {
            // goto LABEL_166;
        }
        NativeSupport.raw(a1, v136, 1, String.class);
        v24 = env;
        if (MethodType.class == 0) {
            // goto LABEL_166;
        }
        NativeSupport.raw(a1, v136, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_84;
        }
        v143 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_84;
        }
        if (CFE.class == 0) {
            // goto LABEL_84;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_84;
        }
        v110 = env;
        if (self.findStatic == 0) {
            // goto LABEL_298;
        }
        v596 = NativeSupport.raw(a1, "c");
        v615 = v134.findStatic();
        // goto LABEL_84;
        v24 = env;
        if (Class.class == 0) {
            // goto LABEL_166;
        }
        v149 = NativeSupport.raw(a1, 2, Class.class, 0, v596, v143);
        if (Long.class == 0) {
            // goto LABEL_84;
        }
        v119 = env;
        v155 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v149[0] = v155;
        v149[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_84;
        }
        v158 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_84;
        }
        v24 = env;
        if (Object.class == 0) {
            // goto LABEL_166;
        }
        v160 = NativeSupport.raw(a1, 3, Object.class, 0, v149);
        v160[0] = v134;
        v160[1] = aBxes;
        v160[2] = v158;
        if (InternalUtil.class == 0) {
            // goto LABEL_84;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_84;
        }
        v614 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_84;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_84;
        }
        v614 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_84;
        }
        v166 = NewGlobalRef(v614);
        v614 = sub_46EF4360ED20(a1, 90926, v166);
        // label LABEL_28:
        v24 = env;
        if (Object.class == 0) {
            // goto LABEL_166;
        }
        v38 = NativeSupport.raw(a1, 2, Object.class, 0, v25);
        if (Long.class == 0) {
            // goto LABEL_84;
        }
        if (Long.class == 0) {
            // goto LABEL_84;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_84;
        }
        v44 = Long.valueOf();
        v38[0] = v44;
        if (NativeSupport.hasException()) {
            // goto LABEL_84;
        }
        v45 = Long.valueOf();
        v38[1] = v45;
        if (NativeSupport.hasException()) {
            // goto LABEL_84;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_84;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_84;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_84;
        }
        v49 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_84;
        }
        v612.m256i_i64[0] = v49;
        if (NativeSupport.hasException()) {
            // goto LABEL_84;
        }
        v612.m256i_i64[1] = 0x6EB71C0B861D547;
        v612.m256i_i64[2] = v10;
        if (((int)(NativeSupport.raw(90927, v614))) != 0) {
            // goto LABEL_40;
        }
        // label LABEL_84:
        v99 = NativeSupport.exceptionOccurred();
        // goto LABEL_167;
        v24 = env;
        if (Class.class == 0) {
            // goto LABEL_166;
        }
        v170 = NativeSupport.raw(a1, 3, Class.class, 0);
        v24 = env;
        // label LABEL_166:
        v99 = NativeSupport.raw(a1);
        // goto LABEL_167;
        NativeSupport.raw(a1, v170, 2, v173);
        if (methodType == 0) {
            // goto LABEL_84;
        }
        v176 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_84;
        }
        // goto LABEL_84;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_84;
        }
        v110 = env;
        NativeSupport.raw(a1, "c");
        v168.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_84;
        }
        if (Boolean.class == 0) {
            // goto LABEL_84;
        }
        v119 = env;
        v618 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v24 = env;
        if (Class.class == 0) {
            // goto LABEL_166;
        }
        v184 = NativeSupport.raw(a1, 4, Class.class, 0);
        v24 = env;
        if (Object.class == 0) {
            // goto LABEL_166;
        }
        NativeSupport.raw(a1, v184, 0, Object.class);
        v184[1] = Object.class;
        if (Long.class == 0) {
            // goto LABEL_84;
        }
        v119 = env;
        v192 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v184[2] = v192;
        v184[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_84;
        }
        v195 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_84;
        }
        v24 = env;
        v197 = NativeSupport.raw(a1, 3, Object.class, 0, v184, v176);
        v197[0] = v168;
        v197[1] = aWd;
        v197[2] = v195;
        v614 = InternalUtil.invokeMethodHandle();
        v614 = InternalUtil.spreadOf();
        v203 = NewGlobalRef(v614);
        v614 = sub_46EF4360ED20(a1, 90927, v203);
        // label LABEL_40:
        v24 = env;
        v51 = NativeSupport.raw(a1, 4, Object.class, 0, v38);
        v51[0] = v36;
        v51[1] = v612.m256i_i64[0];
        v57 = Long.valueOf();
        v51[2] = v57;
        v58 = Long.valueOf();
        v51[3] = v58;
        v62 = InternalUtil.invokeSpread();
        v611 = (int)(v62.booleanValue());
        if (v22 != 0) {
            return false;
        }
        if (((int)v611) != 0) {
            // label LABEL_346:
            v612.m256i_i64[0] = CFE.a ^ 0x2507676E0939;
            v612.m256i_i64[1] = arg0;
            v612.m256i_i32[4] = 2;
            if (Object.class == 0) {
                // goto LABEL_238;
            }
            v612.m256i_i64[2] = new Object[v612.m256i_u32[4]];
            if (v612.m256i_i64[2] == 0) {
                // goto LABEL_238;
            }
            *(v612.m256i_u64[2]) = *(v612.m256i_u64[1]);
            v389 = *(v612.m256i_u64[2]);
            v612.m256i_i64[1] = v612.m256i_i64[3];
            v612.m256i_i64[2] = v612.m256i_i64[3];
            v613 = 1;
            v612.m256i_i64[3] = v613;
            if (v612.m256i_i64[1] != 0) {
                *((v389) + 1)[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_238;
                }
                *(v612.m256i_u64[1]) = *v612.m256i_i8;
                v612.m256i_i64[0] = v612.m256i_i64[2];
                *(v612.m256i_u64[2]) = *(v612.m256i_u64[1]);
                v612.m256i_i64[1] = v612.m256i_i64[3];
                if (Long.class == 0) {
                    // goto LABEL_238;
                }
                if (Long.class == 0) {
                    // goto LABEL_238;
                }
                v248 = env;
                v612.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v612.m256i_u64[2]);
                if (NativeSupport.hasException()) {
                    // goto LABEL_238;
                }
                v612.m256i_i32[6] = 0;
                v612.m256i_i64[2] = v612.m256i_i64[3];
                v612.m256i_i64[3] = v612.m256i_i64[2];
                v612.m256i_i64[1][0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_238;
                }
                if (CFE.class == 0) {
                    // goto LABEL_238;
                }
                if (self.Q == 0) {
                    // goto LABEL_238;
                }
                v611 = self.Q(v612);
                return false;
                // goto LABEL_238;
                // goto LABEL_407;
                // label LABEL_360:
                v263 = NativeSupport.raw(a1);
                // goto LABEL_361;
            }
            // goto LABEL_407;
        }
        v612.m256i_i64[0] = 0x6EFE28E1DE48BAC;
        v612.m256i_i64[1] = v10;
        if (((int)(NativeSupport.raw(90931, v614))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_534;
            }
            if (lookup == 0) {
                // goto LABEL_534;
            }
            v445 = Object.lookup();
            // goto LABEL_534;
            v447 = env;
            if (Class.class == 0) {
                // goto LABEL_535;
            }
            v448 = NativeSupport.raw(a1, 3, Class.class, 0);
            v447 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_535;
            }
            NativeSupport.raw(a1, v448, 0, MethodHandles.Lookup.class);
            v447 = env;
            if (String.class == 0) {
                // goto LABEL_535;
            }
            NativeSupport.raw(a1, v448, 1, String.class);
            v447 = env;
            if (MethodType.class == 0) {
                // goto LABEL_535;
            }
            NativeSupport.raw(a1, v448, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_534;
            }
            v454 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_534;
            }
            // goto LABEL_534;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_534;
            }
            v456 = env;
            if (self.findStatic == 0) {
                // goto LABEL_541;
            }
            v604 = NativeSupport.raw(a1, "c");
            v617 = v445.findStatic();
            // goto LABEL_534;
            v447 = env;
            if (Class.class == 0) {
                // goto LABEL_535;
            }
            v460 = NativeSupport.raw(a1, 3, Class.class, 0, v604, v454);
            v447 = env;
            if (Object.class == 0) {
                // goto LABEL_535;
            }
            NativeSupport.raw(a1, v460, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_534;
            }
            v465 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_540;
            }
            v467 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v460[1] = v467;
            v460[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_534;
            }
            v470 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_534;
            }
            v447 = env;
            if (Object.class == 0) {
                // goto LABEL_535;
            }
            v472 = NativeSupport.raw(a1, 3, Object.class, 0, v460);
            v472[0] = v445;
            v472[1] = aWd;
            v472[2] = v470;
            if (InternalUtil.class == 0) {
                // goto LABEL_534;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_534;
            }
            v614 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_534;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_534;
            }
            v614 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_534;
            }
            v478 = NewGlobalRef(v614);
            v614 = sub_46EF4360ED20(a1, 90931, v478);
        }
        v447 = env;
        if (Object.class == 0) {
            // goto LABEL_535;
        }
        v480 = NativeSupport.raw(a1, 3, Object.class, 0);
        v480[0] = arg0;
        if (Long.class == 0) {
            // goto LABEL_534;
        }
        if (Long.class == 0) {
            // goto LABEL_534;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_534;
        }
        v486 = Long.valueOf();
        v480[1] = v486;
        if (NativeSupport.hasException()) {
            // goto LABEL_534;
        }
        v487 = Long.valueOf();
        v480[2] = v487;
        if (NativeSupport.hasException()) {
            // goto LABEL_534;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_534;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_534;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_534;
        }
        v491 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_534;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_534;
        }
        v612.m256i_i64[0] = 0x6F1B77AB3CFC9AB;
        v612.m256i_i64[1] = v10;
        if (((int)(NativeSupport.raw(90933, v614))) != 0) {
            // goto LABEL_480;
        }
        if (Object.class == 0) {
            // goto LABEL_534;
        }
        if (lookup == 0) {
            // goto LABEL_534;
        }
        v493 = Object.lookup();
        // goto LABEL_534;
        v447 = env;
        if (Class.class == 0) {
            // goto LABEL_535;
        }
        v495 = NativeSupport.raw(a1, 3, Class.class, 0);
        v447 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_535;
        }
        NativeSupport.raw(a1, v495, 0, MethodHandles.Lookup.class);
        v447 = env;
        if (String.class == 0) {
            // goto LABEL_535;
        }
        NativeSupport.raw(a1, v495, 1, String.class);
        v447 = env;
        if (MethodType.class == 0) {
            // goto LABEL_535;
        }
        NativeSupport.raw(a1, v495, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_534;
        }
        v501 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_534;
        }
        // goto LABEL_534;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_534;
        }
        v456 = env;
        if (self.findStatic == 0) {
            // goto LABEL_541;
        }
        v606 = NativeSupport.raw(a1, "c");
        v617 = v493.findStatic();
        // goto LABEL_534;
        v447 = env;
        if (Class.class == 0) {
            // goto LABEL_535;
        }
        v506 = NativeSupport.raw(a1, 2, Class.class, 0, v606, v501);
        if (Long.class == 0) {
            // goto LABEL_534;
        }
        v465 = env;
        v511 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v506[0] = v511;
        v506[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_534;
        }
        v514 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_534;
        }
        v447 = env;
        if (Object.class == 0) {
            // goto LABEL_535;
        }
        v516 = NativeSupport.raw(a1, 3, Object.class, 0, v506);
        v516[0] = v493;
        v516[1] = aBxes;
        v516[2] = v514;
        if (InternalUtil.class == 0) {
            // goto LABEL_534;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_534;
        }
        v614 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_534;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_534;
        }
        v614 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_534;
        }
        v522 = NewGlobalRef(v614);
        v614 = sub_46EF4360ED20(a1, 90933, v522);
        // label LABEL_480:
        v447 = env;
        if (Object.class == 0) {
            // goto LABEL_535;
        }
        v524 = NativeSupport.raw(a1, 2, Object.class, 0, v480);
        if (Long.class == 0) {
            // goto LABEL_534;
        }
        if (Long.class == 0) {
            // goto LABEL_534;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_534;
        }
        v530 = Long.valueOf();
        v524[0] = v530;
        if (NativeSupport.hasException()) {
            // goto LABEL_534;
        }
        v531 = Long.valueOf();
        v524[1] = v531;
        if (NativeSupport.hasException()) {
            // goto LABEL_534;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_534;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_534;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_534;
        }
        v535 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_534;
        }
        v612.m256i_i64[0] = v535;
        if (NativeSupport.hasException()) {
            // goto LABEL_534;
        }
        v612.m256i_i64[1] = 0x6EB71C0B861D547;
        v612.m256i_i64[2] = v10;
        if (((int)(NativeSupport.raw(90935, v614))) != 0) {
            // goto LABEL_521;
        }
        // label LABEL_534:
        v586 = NativeSupport.exceptionOccurred();
        // goto LABEL_536;
        v447 = env;
        if (Class.class == 0) {
            // goto LABEL_535;
        }
        v539 = NativeSupport.raw(a1, 3, Class.class, 0);
        v447 = env;
        // label LABEL_535:
        v586 = NativeSupport.raw(a1);
        // goto LABEL_536;
        NativeSupport.raw(a1, v539, 2, v542);
        if (methodType == 0) {
            // goto LABEL_534;
        }
        v545 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_534;
        }
        // goto LABEL_534;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_534;
        }
        v456 = env;
        NativeSupport.raw(a1, "c");
        v617 = v537.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_534;
        }
        if (Boolean.class == 0) {
            // goto LABEL_534;
        }
        v465 = env;
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v447 = env;
        if (Class.class == 0) {
            // goto LABEL_535;
        }
        v553 = NativeSupport.raw(a1, 4, Class.class, 0);
        v447 = env;
        if (Object.class == 0) {
            // goto LABEL_535;
        }
        NativeSupport.raw(a1, v553, 0, Object.class);
        v553[1] = Object.class;
        if (Long.class == 0) {
            // goto LABEL_534;
        }
        v465 = env;
        v560 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v553[2] = v560;
        v553[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_534;
        }
        v563 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_534;
        }
        v447 = env;
        v565 = NativeSupport.raw(a1, 3, Object.class, 0, v553, v545);
        v565[0] = v537;
        v565[1] = aWd;
        v565[2] = v563;
        v614 = InternalUtil.invokeMethodHandle();
        v614 = InternalUtil.spreadOf();
        v571 = NewGlobalRef(v614);
        v614 = sub_46EF4360ED20(a1, 90935, v571);
        // label LABEL_521:
        v447 = env;
        v573 = NativeSupport.raw(a1, 4, Object.class, 0, v524);
        v573[0] = v491;
        v573[1] = v612.m256i_i64[0];
        v579 = Long.valueOf();
        v573[2] = v579;
        v580 = Long.valueOf();
        v573[3] = v580;
        v584 = InternalUtil.invokeSpread();
        v611 = (int)(v584.booleanValue());
        if (((int)v611) == 0) {
            return false;
        }
        // goto LABEL_346;
        // goto LABEL_534;
        // goto LABEL_535;
        // goto LABEL_534;
        // goto LABEL_535;
        // goto LABEL_540;
        // label LABEL_541:
        v586 = NativeSupport.raw(a1);
        // label LABEL_536:
        v588 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_304;
        }
        if ((NativeSupport.raw(a1, v586, Pl.class)) == 0) {
            if ((v586 instanceof Pl) == 0) {
                // goto LABEL_377;
            }
            // label LABEL_215:
            // goto LABEL_221;
        }
        // goto LABEL_189;
        // label LABEL_540:
        v586 = NativeSupport.raw(a1);
        // goto LABEL_536;
        // goto LABEL_84;
        // goto LABEL_166;
        // goto LABEL_84;
        // goto LABEL_166;
        // goto LABEL_309;
        // label LABEL_298:
        v99 = NativeSupport.raw(a1);
        // goto LABEL_167;
        // label LABEL_309:
        v99 = NativeSupport.raw(a1);
        // label LABEL_167:
        v206 = env;
        if (Pl.class == 0) {
            // goto LABEL_376;
        }
        if ((NativeSupport.raw(a1, v99, Pl.class)) == 0) {
            // goto LABEL_377;
        }
        v612.m256i_i64[0] = 0x6EEBB30F8766E0F;
        v612.m256i_i64[1] = v10;
        if (((int)(NativeSupport.raw(90929, v614))) != 0) {
            // goto LABEL_170;
        }
        if (Object.class == 0) {
            // goto LABEL_186;
        }
        if (lookup == 0) {
            // goto LABEL_186;
        }
        v222 = Object.lookup();
        // goto LABEL_186;
        v265 = env;
        if (Class.class == 0) {
            // goto LABEL_258;
        }
        v266 = NativeSupport.raw(a1, 3, Class.class, 0);
        v265 = env;
        // label LABEL_258:
        v223 = NativeSupport.raw(a1);
        // goto LABEL_187;
        NativeSupport.raw(a1, v266, 2, v269);
        if (methodType == 0) {
            // goto LABEL_186;
        }
        v273 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        // goto LABEL_186;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_186;
        }
        v275 = env;
        if (self.findStatic == 0) {
            v223 = NativeSupport.raw(a1);
            // goto LABEL_187;
        }
        v597 = NativeSupport.raw(a1, "c");
        v222.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        if (Pl.class == 0) {
            // goto LABEL_303;
        }
        v281 = env;
        v282 = NativeSupport.raw(a1, 3, Class.class, 0, v597, v273);
        v281 = env;
        NativeSupport.raw(a1, v282, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_257;
        }
        v287 = env;
        if (Long.TYPE == 0) {
            v293 = NativeSupport.raw(a1);
            // goto LABEL_320;
        }
        v289 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v282[1] = v289;
        v282[2] = Long.TYPE;
        // label LABEL_257:
        // label LABEL_320:
        if ((v293 instanceof Pl) == 0) {
            // goto LABEL_344;
        }
        // label LABEL_195:
        v612.m256i_i64[0] = 0x6EEBB30F8766E0F;
        v612.m256i_i64[1] = v10;
        if (((int)(NativeSupport.raw(90936, v614))) != 0) {
            // label LABEL_196:
            v228 = env;
            if (Object.class == 0) {
                v245 = NativeSupport.raw(a1);
                // goto LABEL_218;
            }
            v229 = NativeSupport.raw(a1, 3, Object.class, 0);
            v229[0] = v293;
            // label LABEL_216:
            v245 = NativeSupport.exceptionOccurred();
            // label LABEL_218:
            v206 = env;
            if (Pl.class == 0) {
                // goto LABEL_376;
            }
            if ((NativeSupport.raw(a1, v245, Pl.class)) == 0) {
                // goto LABEL_377;
            }
            // goto LABEL_221;
            v235 = v231.method();
            v229[1] = v235;
            v236 = Long.class.method();
            v229[2] = v236;
            v240 = InternalUtil.invokeSpread();
            if (v240 != 0) {
                Throw();
            } else {
                v356 = env;
                if (NullPointerException.class == 0) {
                    v243 = NativeSupport.raw(a1);
                    // goto LABEL_213;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_212;
            // goto LABEL_216;
            // label LABEL_212:
            v243 = NativeSupport.exceptionOccurred();
            // label LABEL_213:
            v206 = env;
            if (Pl.class == 0) {
                // goto LABEL_376;
            }
            if ((NativeSupport.raw(a1, v243, Pl.class)) == 0) {
                // goto LABEL_377;
            }
            // goto LABEL_215;
        }
        if (Object.class == 0) {
            // goto LABEL_212;
        }
        if (lookup == 0) {
            // goto LABEL_212;
        }
        v242 = Object.lookup();
        // goto LABEL_212;
        v295 = env;
        if (Class.class == 0) {
            // goto LABEL_278;
        }
        v296 = NativeSupport.raw(a1, 3, Class.class, 0);
        v295 = env;
        // label LABEL_278:
        v243 = NativeSupport.raw(a1);
        // goto LABEL_213;
        NativeSupport.raw(a1, v296, 2, v299);
        if (methodType == 0) {
            // goto LABEL_212;
        }
        v303 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_212;
        }
        // goto LABEL_212;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_212;
        }
        v305 = env;
        if (self.findStatic == 0) {
            v243 = NativeSupport.raw(a1);
            // goto LABEL_213;
        }
        v599 = NativeSupport.raw(a1, "c");
        v242.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_212;
        }
        v311 = env;
        v312 = NativeSupport.raw(a1, 3, Class.class, 0, v599, v303);
        v311 = env;
        NativeSupport.raw(a1, v312, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_277;
        }
        v317 = env;
        if (Long.TYPE == 0) {
            v323 = NativeSupport.raw(a1);
            // goto LABEL_331;
        }
        v319 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v312[1] = v319;
        v312[2] = Long.TYPE;
        // label LABEL_277:
        // label LABEL_331:
        if ((v323 instanceof Pl) == 0) {
            // goto LABEL_344;
        }
        // label LABEL_221:
        v612.m256i_i64[0] = 0x6EEBB30F8766E0F;
        v612.m256i_i64[1] = v10;
        if (((int)(NativeSupport.raw(90937, v614))) != 0) {
            // label LABEL_222:
            v248 = env;
            if (Object.class == 0) {
                // goto LABEL_360;
            }
            v249 = NativeSupport.raw(a1, 3, Object.class, 0);
            v249[0] = v323;
            if (Long.class == 0) {
                // goto LABEL_238;
            }
            if (Long.class == 0) {
                // goto LABEL_238;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_238;
            }
            v255 = Long.valueOf();
            v249[1] = v255;
            if (NativeSupport.hasException()) {
                // goto LABEL_238;
            }
            v256 = Long.valueOf();
            v249[2] = v256;
            if (NativeSupport.hasException()) {
                // goto LABEL_238;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_238;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_238;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_238;
            }
            v260 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_238;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_238;
            }
            if (v260 == 0) {
                // label LABEL_407:
                v442 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_238;
                v263 = NativeSupport.raw(a1);
                // label LABEL_361:
                v206 = env;
                if ((NativeSupport.raw(a1, v263, Pl.class)) != 0) {
                    // goto LABEL_364;
                }
                // label LABEL_377:
                v385 = env;
                // goto LABEL_378;
                // label LABEL_376:
                NativeSupport.raw(a1);
                // goto LABEL_377;
            }
            Throw();
            // label LABEL_238:
            v263 = NativeSupport.exceptionOccurred();
            // goto LABEL_361;
        }
        if (Object.class == 0) {
            // goto LABEL_238;
        }
        if (lookup == 0) {
            // goto LABEL_238;
        }
        v262 = Object.lookup();
        // goto LABEL_238;
        v248 = env;
        if (Class.class == 0) {
            // goto LABEL_360;
        }
        v325 = NativeSupport.raw(a1, 3, Class.class, 0);
        v248 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_360;
        }
        NativeSupport.raw(a1, v325, 0, MethodHandles.Lookup.class);
        v248 = env;
        if (String.class == 0) {
            // goto LABEL_360;
        }
        NativeSupport.raw(a1, v325, 1, String.class);
        v248 = env;
        if (MethodType.class == 0) {
            // goto LABEL_360;
        }
        NativeSupport.raw(a1, v325, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_238;
        }
        v332 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_238;
        }
        // goto LABEL_238;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_238;
        }
        v334 = env;
        if (self.findStatic == 0) {
            v263 = NativeSupport.raw(a1);
            // goto LABEL_361;
        }
        v601 = NativeSupport.raw(a1, "c");
        v262.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_238;
        }
        v340 = env;
        v341 = NativeSupport.raw(a1, 3, Class.class, 0, v601, v332);
        v340 = env;
        NativeSupport.raw(a1, v341, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_297:
            v352 = NativeSupport.exceptionOccurred();
            // goto LABEL_342;
        }
        v346 = env;
        if (Long.TYPE == 0) {
            v352 = NativeSupport.raw(a1);
            // goto LABEL_342;
        }
        v348 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v341[1] = v348;
        v341[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_297;
        }
        v351 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_297;
        }
        v340 = env;
        v377 = NativeSupport.raw(a1, 3, Object.class, 0, v341);
        v377[0] = v262;
        v377[1] = "\u00c2";
        v377[2] = v351;
        v614 = InternalUtil.invokeMethodHandle();
        v614 = InternalUtil.spreadOf();
        v383 = NewGlobalRef(v614);
        v614 = sub_46EF4360ED20(a1, 90937, v383);
        // goto LABEL_222;
        // goto LABEL_297;
        v352 = NativeSupport.raw(a1);
        // label LABEL_342:
        if ((v352 instanceof Pl) != 0) {
            // label LABEL_364:
            v612.m256i_i64[0] = 0x6EEBB30F8766E0F;
            v612.m256i_i64[1] = v10;
            if (((int)(NativeSupport.raw(90938, v614))) == 0) {
                v409 = Object.lookup();
                return false;
                v411 = new Class[3];
                v411[0] = MethodHandles.Lookup.class;
                v411[1] = String.class;
                v411[2] = MethodType.class;
                v418 = MethodType.methodType();
                return false;
                v409.findStatic();
                return false;
                v423 = new Class[3];
                v423[0] = Object.class;
                v423[1] = Long.TYPE;
                v423[2] = Long.TYPE;
                v432 = MethodType.methodType();
                v434 = new Object[3];
                v434[0] = v409;
                v434[1] = "\u00c2";
                v434[2] = v432;
                v614 = InternalUtil.invokeMethodHandle();
                v614 = InternalUtil.spreadOf();
                v440 = NewGlobalRef(v614);
                v614 = sub_46EF4360ED20(a1, 90938, v440);
            }
            v397 = new Object[3];
            v397[0] = v352;
            v402 = Long.valueOf();
            v397[1] = v402;
            v403 = Long.valueOf();
            v397[2] = v403;
            v407 = InternalUtil.invokeSpread();
            if (v407 == 0) {
                return false;
            }
            v385 = env;
            // label LABEL_378:
            NativeSupport.raw(a1, v407);
            return false;
        }
        // label LABEL_344:
        v385 = env;
        // goto LABEL_378;
        // goto LABEL_303;
        v311 = env;
        v368 = NativeSupport.raw(a1, 3, Object.class, 0, v312);
        v368[0] = v242;
        v368[1] = "\u00c2";
        v368[2] = v322;
        v614 = InternalUtil.invokeMethodHandle();
        v614 = InternalUtil.spreadOf();
        v374 = NewGlobalRef(v614);
        v614 = sub_46EF4360ED20(a1, 90936, v374);
        // goto LABEL_196;
        // goto LABEL_277;
        v323 = NativeSupport.raw(a1);
        // goto LABEL_331;
        // label LABEL_303:
        v204 = NativeSupport.exceptionOccurred();
        // label LABEL_304:
        // goto LABEL_377;
        v281 = env;
        v358 = NativeSupport.raw(a1, 3, Object.class, 0, v282);
        v358[0] = v222;
        v358[1] = "\u00c2";
        v358[2] = v292;
        v614 = InternalUtil.invokeMethodHandle();
        v614 = InternalUtil.spreadOf();
        v364 = NewGlobalRef(v614);
        v614 = sub_46EF4360ED20(a1, 90929, v364);
        // label LABEL_170:
        v208 = env;
        if (Object.class == 0) {
            v225 = NativeSupport.raw(a1);
            // goto LABEL_192;
        }
        v209 = NativeSupport.raw(a1, 3, Object.class, 0);
        v209[0] = v407;
        // label LABEL_190:
        v225 = NativeSupport.exceptionOccurred();
        // label LABEL_192:
        v206 = env;
        if (Pl.class == 0) {
            // goto LABEL_376;
        }
        if ((NativeSupport.raw(a1, v225, Pl.class)) == 0) {
            // goto LABEL_377;
        }
        // goto LABEL_195;
        v215 = v211.method();
        v209[1] = v215;
        v216 = InternalUtil.class.method();
        v209[2] = v216;
        v220 = InternalUtil.invokeSpread();
        if (v220 != 0) {
            Throw();
        } else {
            v354 = env;
            if (NullPointerException.class == 0) {
                v223 = NativeSupport.raw(a1);
                // goto LABEL_187;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_186;
        // goto LABEL_190;
        // label LABEL_186:
        v223 = NativeSupport.exceptionOccurred();
        // label LABEL_187:
        v206 = env;
        if (Pl.class == 0) {
            // goto LABEL_376;
        }
        if ((NativeSupport.raw(a1, v223, Pl.class)) == 0) {
            // goto LABEL_377;
        }
        // label LABEL_189:
        // goto LABEL_195;
        // goto LABEL_257;
        v293 = NativeSupport.raw(a1);
        // goto LABEL_320;
    }

    // native EA: 0x46ef373112a0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean Q(Object[] arg0) {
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
            long v84;
            long v91;
            long v95;
            long v98;
            long v102;
            long v105;
            long v108;
            long v110;
            long v116;
            long v119;
            long v125;
            long v126;
            long v130;
            long v133;
            long v138;
            long v139;
            long v146;
            long v152;
            long v162;
            long v169;
            long v172;
            long v174;
            long v180;
            long v184;
            long v190;
            long v191;
            long v195;
            int v197;
            long v199;
            long v201;
            long v202;
            long v208;
            long v210;
            long v215;
            long v220;
            long v222;
            long v225;
            long v227;
            long v233;
            long v235;
            long v241;
            long v242;
            long v247;
            long v250;
            long v252;
            long v259;
            long v265;
            long v270;
            long v273;
            long v275;
            long v281;
            long v283;
            long v289;
            long v290;
            long v296;
            long v298;
            long v305;
            long v313;
            long v320;
            long v323;
            long v325;
            long v331;
            long v335;
            long v341;
            long v342;
            long v346;
            long v349;
            long v351;
            long v357;
            long v363;
            long v368;
            long v372;
            long v374;
            long v380;
            long v382;
            long v384;
            long v390;
            long v396;
            long v402;
            long v405;
            long v407;
            long v413;
            long v416;
            long v418;
            long v424;
            long v425;
            long v429;
            long v431;
            long v433;
            long v435;
            long v442;
            long v448;
            long v449;
            long v454;
            long v456;
            long v460;
            long v461;
            long v464;
            long v470;
            long v471;
            long v475;
            long v476;
            long v481;
            long v483;
            long v490;
            long v495;
            long v498;
            long v506;
            long v508;
            long v514;
            long v517;
            long v523;
            long v528;
            long v532;
            long v534;
            long v536;
            long v538;
            long v539;
            long v546;
            long v547;
            long v548;
            long v549;
            long v551;

        if (arg0 == 0) {
            // goto LABEL_397;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_398;
        }
        if ((arg0[1] instanceof CEs) == 0) {
            // label LABEL_39:
            // goto LABEL_398;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v12 = arg0[0] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_39;
        }
        if (arg0[0] == 0) {
            // label LABEL_397:
            // label LABEL_398:
            return false;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(90648, v546))) == 0) {
            v49 = Object.lookup();
            return false;
            v51 = new Class[3];
            v54 = env;
            NativeSupport.raw(a1, v51, 0, MethodHandles.Lookup.class);
            v51[1] = String.class;
            v51[2] = MethodType.class;
            v60 = MethodType.methodType();
            v547 = v49.findStatic();
            return false;
            v63 = new Class[2];
            v69 = GetStaticObjectField(Long.class);
            v63[0] = v69;
            v63[1] = Long.TYPE;
            v72 = MethodType.methodType();
            v74 = new Object[3];
            v74[0] = v49;
            v74[1] = "\u00c2";
            v74[2] = v72;
            v546 = InternalUtil.invokeMethodHandle();
            v546 = InternalUtil.spreadOf();
            v80 = NewGlobalRef(v546);
            v546 = sub_46EF4360ED20(a1, 90648, v80);
        }
        v19 = new Object[2];
        v24 = Long.valueOf();
        v19[0] = v24;
        v25 = Long.valueOf();
        v19[1] = v25;
        v29 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(90650, v546))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_70;
            }
            if (lookup == 0) {
                // goto LABEL_70;
            }
            v82 = Object.lookup();
            // goto LABEL_70;
            v31 = env;
            if (Class.class == 0) {
                // goto LABEL_344;
            }
            v84 = NativeSupport.raw(a1, 3, Class.class, 0);
            v31 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_344;
            }
            NativeSupport.raw(a1, v84, 0, MethodHandles.Lookup.class);
            v31 = env;
            if (String.class == 0) {
                // goto LABEL_344;
            }
            NativeSupport.raw(a1, v84, 1, String.class);
            v31 = env;
            if (MethodType.class == 0) {
                // goto LABEL_344;
            }
            NativeSupport.raw(a1, v84, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_70;
            }
            v91 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_70;
            }
            if (CFE.class == 0) {
                // goto LABEL_70;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_70;
            }
            v95 = env;
            if (self.findStatic == 0) {
                // goto LABEL_435;
            }
            v528 = NativeSupport.raw(a1, "c");
            v547 = v82.findStatic();
            // goto LABEL_70;
            v31 = env;
            if (Class.class == 0) {
                // goto LABEL_344;
            }
            v98 = NativeSupport.raw(a1, 2, Class.class, 0, v528, v91, MethodHandles.Lookup.class, v546);
            if (Long.class == 0) {
                // goto LABEL_70;
            }
            v102 = env;
            if (Long.TYPE == 0) {
                // label LABEL_441:
                v47 = NativeSupport.raw(a1);
                // label LABEL_345:
                v416 = env;
                if (Pl.class == 0) {
                    // label LABEL_401:
                    NativeSupport.raw(a1);
                    // goto LABEL_402;
                }
                if ((NativeSupport.raw(a1, v47, Pl.class)) == 0) {
                    // label LABEL_402:
                    v476 = env;
                    // goto LABEL_403;
                }
                if (((int)(NativeSupport.raw(90659, v546))) != 0) {
                    // goto LABEL_348;
                }
                if (Object.class == 0) {
                    // goto LABEL_362;
                }
                if (lookup == 0) {
                    // goto LABEL_362;
                }
                v433 = Object.lookup();
                // goto LABEL_362;
                v201 = env;
                if (Class.class == 0) {
                    // goto LABEL_382;
                }
                v435 = NativeSupport.raw(a1, 3, Class.class, 0);
                v201 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_382;
                }
                NativeSupport.raw(a1, v435, 0, MethodHandles.Lookup.class);
                v201 = env;
                if (String.class == 0) {
                    // goto LABEL_382;
                }
                NativeSupport.raw(a1, v435, 1, String.class);
                v201 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_382;
                }
                NativeSupport.raw(a1, v435, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_362;
                }
                v442 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_362;
                }
                // goto LABEL_362;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_362;
                }
                v210 = env;
                v539 = NativeSupport.raw(a1, "c");
                v433.findStatic();
                if (Pl.class == 0) {
                    v475 = NativeSupport.exceptionOccurred();
                    // goto LABEL_396;
                }
                v448 = env;
                v449 = NativeSupport.raw(a1, 3, Class.class, 0, v539, v442, MethodHandles.Lookup.class);
                v448 = env;
                NativeSupport.raw(a1, v449, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_381:
                    v461 = NativeSupport.exceptionOccurred();
                    // goto LABEL_451;
                }
                v454 = env;
                if (Long.TYPE == 0) {
                    v461 = NativeSupport.raw(a1);
                    // goto LABEL_451;
                }
                v456 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v449[1] = v456;
                v449[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_381;
                }
                v460 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_381;
                }
                v448 = env;
                v517 = NativeSupport.raw(a1, 3, Object.class, 0, v449);
                v517[0] = v433;
                v517[1] = "\u00c2";
                v517[2] = v460;
                v546 = InternalUtil.invokeMethodHandle();
                v546 = InternalUtil.spreadOf();
                v523 = NewGlobalRef(v546);
                v546 = sub_46EF4360ED20(a1, 90659, v523);
                // label LABEL_348:
                v201 = env;
                v418 = NativeSupport.raw(a1, 3, Object.class, 0);
                v418[0] = v47;
                if (Long.class == 0) {
                    // goto LABEL_362;
                }
                if (Long.class == 0) {
                    // goto LABEL_362;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_362;
                }
                v424 = Long.valueOf();
                v418[1] = v424;
                if (NativeSupport.hasException()) {
                    // goto LABEL_362;
                }
                v425 = Long.valueOf();
                v418[2] = v425;
                if (NativeSupport.hasException()) {
                    // goto LABEL_362;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_362;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_362;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_362;
                }
                v429 = InternalUtil.invokeSpread();
                v247 = env;
                if (NativeSupport.hasException()) {
                    // goto LABEL_358;
                }
                if ((NativeSupport.raw(a1)) != 0) {
                    // goto LABEL_362;
                }
                if (v429 != 0) {
                    Throw(v429);
                    // goto LABEL_362;
                }
                v220 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_362;
                // goto LABEL_440;
                // label LABEL_382:
                v431 = NativeSupport.raw(a1);
                // goto LABEL_383;
                // goto LABEL_381;
                v461 = NativeSupport.raw(a1);
                // label LABEL_451:
                if ((v461 instanceof Pl) != 0) {
                    // goto LABEL_385;
                }
                // goto LABEL_402;
                // label LABEL_362:
                v431 = NativeSupport.exceptionOccurred();
                // goto LABEL_383;
                // label LABEL_436:
                v431 = NativeSupport.raw(a1);
                // goto LABEL_383;
            }
            v105 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v98[0] = v105;
            v98[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_70;
            }
            v108 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_70;
            }
            v31 = env;
            if (Object.class == 0) {
                // goto LABEL_344;
            }
            v110 = NativeSupport.raw(a1, 3, Object.class, 0, v98);
            v110[0] = v449;
            v110[1] = "\u00c2";
            v110[2] = v108;
            if (InternalUtil.class == 0) {
                // goto LABEL_70;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_70;
            }
            v546 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_70;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_70;
            }
            v546 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_70;
            }
            v116 = NewGlobalRef(v546);
            v546 = sub_46EF4360ED20(a1, 90650, v116);
        }
        v31 = env;
        if (Object.class == 0) {
            // goto LABEL_344;
        }
        v32 = NativeSupport.raw(a1, 2, Object.class, 0, v19);
        if (Long.class == 0) {
            // goto LABEL_70;
        }
        if (Long.class == 0) {
            // goto LABEL_70;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_70;
        }
        v38 = Long.valueOf();
        v32[0] = v38;
        if (NativeSupport.hasException()) {
            // goto LABEL_70;
        }
        v39 = Long.valueOf();
        v32[1] = v39;
        if (NativeSupport.hasException()) {
            // goto LABEL_70;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_70;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_70;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_70;
        }
        v43 = InternalUtil.invokeSpread();
        v45 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_37:
            v47 = NativeSupport.raw(a1);
            // goto LABEL_345;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_70;
        }
        if (((int)(NativeSupport.raw(90654, v546))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_70;
            }
            if (lookup == 0) {
                // goto LABEL_70;
            }
            v349 = Object.lookup();
            // goto LABEL_70;
            v31 = env;
            if (Class.class == 0) {
                // goto LABEL_344;
            }
            v351 = NativeSupport.raw(a1, 3, Class.class, 0);
            v31 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_344;
            }
            NativeSupport.raw(a1, v351, 0, MethodHandles.Lookup.class);
            v31 = env;
            if (String.class == 0) {
                // goto LABEL_344;
            }
            NativeSupport.raw(a1, v351, 1, String.class);
            v31 = env;
            if (MethodType.class == 0) {
                // goto LABEL_344;
            }
            NativeSupport.raw(a1, v351, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_70;
            }
            v357 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_70;
            }
            if (CFE.class == 0) {
                // goto LABEL_70;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_70;
            }
            v95 = env;
            if (self.findStatic == 0) {
                // goto LABEL_435;
            }
            v536 = NativeSupport.raw(a1, "c");
            v349.findStatic();
            // goto LABEL_70;
            v31 = env;
            if (Class.class == 0) {
                // goto LABEL_344;
            }
            v363 = NativeSupport.raw(a1, 3, Class.class, 0, v536, v357, MethodHandles.Lookup.class);
            v31 = env;
            if (Object.class == 0) {
                // goto LABEL_344;
            }
            NativeSupport.raw(a1, v363, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_70;
            }
            v102 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_441;
            }
            v368 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v363[1] = v368;
            v363[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_70;
            }
            v372 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_70;
            }
            v31 = env;
            if (Object.class == 0) {
                // goto LABEL_344;
            }
            v374 = NativeSupport.raw(a1, 3, Object.class, 0, v363);
            v374[0] = v349;
            v374[1] = aWd;
            v374[2] = v372;
            if (InternalUtil.class == 0) {
                // goto LABEL_70;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_70;
            }
            v546 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_70;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_70;
            }
            v546 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_70;
            }
            v380 = NewGlobalRef(v546);
            v546 = sub_46EF4360ED20(a1, 90654, v380);
        }
        v31 = env;
        if (Object.class == 0) {
            // label LABEL_344:
            v47 = NativeSupport.raw(a1);
            // goto LABEL_345;
        }
        v119 = NativeSupport.raw(a1, 3, Object.class, 0, v32);
        v119[0] = v43;
        if (Long.class == 0) {
            // goto LABEL_70;
        }
        if (Long.class == 0) {
            // goto LABEL_70;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_70;
        }
        v125 = Long.valueOf();
        v119[1] = v125;
        if (NativeSupport.hasException()) {
            // goto LABEL_70;
        }
        v126 = Long.valueOf();
        v119[2] = v126;
        if (NativeSupport.hasException()) {
            // goto LABEL_70;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_70;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_70;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_70;
        }
        v130 = InternalUtil.invokeSpread();
        v45 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_37;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_70;
        }
        if (((int)(NativeSupport.raw(90657, v546))) != 0) {
            // goto LABEL_109;
        }
        if (Object.class == 0) {
            // goto LABEL_70;
        }
        if (lookup == 0) {
            // goto LABEL_70;
        }
        v382 = Object.lookup();
        // goto LABEL_70;
        v31 = env;
        if (Class.class == 0) {
            // goto LABEL_344;
        }
        v384 = NativeSupport.raw(a1, 3, Class.class, 0);
        v31 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_344;
        }
        NativeSupport.raw(a1, v384, 0, MethodHandles.Lookup.class);
        v31 = env;
        if (String.class == 0) {
            // goto LABEL_344;
        }
        NativeSupport.raw(a1, v384, 1, String.class);
        v31 = env;
        if (MethodType.class == 0) {
            // goto LABEL_344;
        }
        NativeSupport.raw(a1, v384, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_70;
        }
        v390 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_70;
        }
        if (CFE.class == 0) {
            // goto LABEL_70;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_70;
        }
        v95 = env;
        if (self.findStatic == 0) {
            // label LABEL_435:
            v47 = NativeSupport.raw(a1);
            // goto LABEL_345;
        }
        v538 = NativeSupport.raw(a1, "c");
        v548 = v382.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_70;
        }
        if (Pg.class == 0) {
            // goto LABEL_70;
        }
        v31 = env;
        if (Class.class == 0) {
            // goto LABEL_344;
        }
        v396 = NativeSupport.raw(a1, 3, Class.class, 0, v538, v390, MethodHandles.Lookup.class);
        v31 = env;
        if (Object.class == 0) {
            // goto LABEL_344;
        }
        NativeSupport.raw(a1, v396, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_70;
        }
        v102 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_441;
        }
        v402 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v396[1] = v402;
        v396[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_70;
        }
        v405 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_70;
        }
        v31 = env;
        if (Object.class == 0) {
            // goto LABEL_344;
        }
        v407 = NativeSupport.raw(a1, 3, Object.class, 0, v396);
        v407[0] = v382;
        v407[1] = aWd;
        v407[2] = v405;
        if (InternalUtil.class == 0) {
            // goto LABEL_70;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_70;
        }
        v546 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_70;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_70;
        }
        v546 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_70;
        }
        v413 = NewGlobalRef(v546);
        v546 = sub_46EF4360ED20(a1, 90657, v413);
        // label LABEL_109:
        v31 = env;
        if (Object.class == 0) {
            // goto LABEL_344;
        }
        v133 = NativeSupport.raw(a1, 3, Object.class, 0, v119);
        v133[0] = arg0[1];
        if (Long.class == 0) {
            // goto LABEL_70;
        }
        if (Long.class == 0) {
            // goto LABEL_70;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_70;
        }
        v138 = Long.valueOf();
        v133[1] = v138;
        if (NativeSupport.hasException()) {
            // goto LABEL_70;
        }
        v139 = Long.valueOf();
        v133[2] = v139;
        if (NativeSupport.hasException()) {
            // goto LABEL_70;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_70;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_70;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_70;
        }
        v547 = InternalUtil.invokeSpread();
        v45 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_37;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_70;
        }
        if (((int)(NativeSupport.raw(90658, v546))) != 0) {
            // goto LABEL_150;
        }
        if (Object.class == 0) {
            // goto LABEL_70;
        }
        if (lookup == 0) {
            // goto LABEL_70;
        }
        v548 = Object.lookup();
        // goto LABEL_70;
        v31 = env;
        if (Class.class == 0) {
            // goto LABEL_344;
        }
        v146 = NativeSupport.raw(a1, 3, Class.class, 0);
        v31 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_344;
        }
        NativeSupport.raw(a1, v146, 0, MethodHandles.Lookup.class);
        v31 = env;
        if (String.class == 0) {
            // goto LABEL_344;
        }
        NativeSupport.raw(a1, v146, 1, String.class);
        v31 = env;
        if (MethodType.class == 0) {
            // goto LABEL_344;
        }
        NativeSupport.raw(a1, v146, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_70;
        }
        v152 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_70;
        }
        if (CFE.class == 0) {
            // goto LABEL_70;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_70;
        }
        v95 = env;
        if (self.findStatic == 0) {
            // goto LABEL_435;
        }
        NativeSupport.raw(a1, "c");
        v548 = v548.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_70;
        }
        if (Integer.class == 0) {
            // goto LABEL_70;
        }
        v102 = env;
        if (Integer.TYPE == 0) {
            // goto LABEL_441;
        }
        v551 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v31 = env;
        if (Class.class == 0) {
            // goto LABEL_344;
        }
        v162 = NativeSupport.raw(a1, 5, Class.class, 0);
        v31 = env;
        if (Object.class == 0) {
            // goto LABEL_344;
        }
        NativeSupport.raw(a1, v162, 0, Object.class);
        v162[1] = Object.class;
        v162[2] = Object.class;
        if (Long.class == 0) {
            // label LABEL_70:
            v47 = NativeSupport.exceptionOccurred();
            // goto LABEL_345;
        }
        v102 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_441;
        }
        v169 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v162[3] = v169;
        v162[4] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_70;
        }
        v172 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_70;
        }
        v31 = env;
        if (Object.class == 0) {
            // goto LABEL_344;
        }
        v174 = NativeSupport.raw(a1, 3, Object.class, 0, v162, v152);
        v174[0] = v548;
        v174[1] = aWd;
        v174[2] = v172;
        if (InternalUtil.class == 0) {
            // goto LABEL_70;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_70;
        }
        v546 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_70;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_70;
        }
        v546 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_70;
        }
        v180 = NewGlobalRef(v546);
        v546 = sub_46EF4360ED20(a1, 90658, v180);
        // label LABEL_150:
        v31 = env;
        if (Object.class == 0) {
            // goto LABEL_344;
        }
        v184 = NativeSupport.raw(a1, 5, Object.class, 0, v133);
        v184[0] = v130;
        v184[1] = v547;
        v184[2] = arg0[1];
        if (Long.class == 0) {
            // goto LABEL_70;
        }
        if (Long.class == 0) {
            // goto LABEL_70;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_70;
        }
        v190 = Long.valueOf();
        v184[3] = v190;
        if (NativeSupport.hasException()) {
            // goto LABEL_70;
        }
        v191 = Long.valueOf();
        v184[4] = v191;
        if (NativeSupport.hasException()) {
            // goto LABEL_70;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_70;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_70;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_70;
        }
        v195 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_70;
        }
        if (Integer.class == 0) {
            // goto LABEL_70;
        }
        if (self.intValue == 0) {
            // goto LABEL_70;
        }
        v197 = v195.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_70;
        }
        if ((v29 != 0) || (v197 == 0)) {
            return false;
        }
        if (((int)(NativeSupport.raw(90662, v546))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_362;
            }
            if (lookup == 0) {
                // goto LABEL_362;
            }
            v199 = Object.lookup();
            // goto LABEL_362;
            v201 = env;
            if (Class.class == 0) {
                // goto LABEL_382;
            }
            v202 = NativeSupport.raw(a1, 3, Class.class, 0);
            v201 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_382;
            }
            NativeSupport.raw(a1, v202, 0, MethodHandles.Lookup.class);
            v201 = env;
            if (String.class == 0) {
                // goto LABEL_382;
            }
            NativeSupport.raw(a1, v202, 1, String.class);
            v201 = env;
            if (MethodType.class == 0) {
                // goto LABEL_382;
            }
            NativeSupport.raw(a1, v202, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_362;
            }
            v208 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_362;
            }
            // goto LABEL_362;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_362;
            }
            v210 = env;
            if (self.findStatic == 0) {
                // goto LABEL_436;
            }
            v532 = NativeSupport.raw(a1, "c");
            v547 = v199.findStatic();
            // goto LABEL_362;
            v201 = env;
            if (Class.class == 0) {
                // goto LABEL_382;
            }
            v215 = NativeSupport.raw(a1, 3, Class.class, 0, v532, v208, MethodHandles.Lookup.class);
            v201 = env;
            if (Object.class == 0) {
                // goto LABEL_382;
            }
            NativeSupport.raw(a1, v215, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_362;
            }
            v220 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_440;
            }
            v222 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v215[1] = v222;
            v215[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_362;
            }
            v225 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_362;
            }
            v201 = env;
            if (Object.class == 0) {
                // goto LABEL_382;
            }
            v227 = NativeSupport.raw(a1, 3, Object.class, 0, v215);
            v227[0] = v199;
            v227[1] = aWd;
            v227[2] = v225;
            if (InternalUtil.class == 0) {
                // goto LABEL_362;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_362;
            }
            v546 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_362;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_362;
            }
            v546 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_362;
            }
            v233 = NewGlobalRef(v546);
            v546 = sub_46EF4360ED20(a1, 90662, v233);
        }
        v201 = env;
        if (Object.class == 0) {
            // goto LABEL_382;
        }
        v235 = NativeSupport.raw(a1, 3, Object.class, 0);
        v235[0] = arg0[1];
        if (Long.class == 0) {
            // goto LABEL_362;
        }
        if (Long.class == 0) {
            // goto LABEL_362;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_362;
        }
        v241 = Long.valueOf();
        v235[1] = v241;
        if (NativeSupport.hasException()) {
            // goto LABEL_362;
        }
        v242 = Long.valueOf();
        v235[2] = v242;
        if (NativeSupport.hasException()) {
            // goto LABEL_362;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_362;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_362;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_362;
        }
        v547 = InternalUtil.invokeSpread();
        v247 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_358;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_362;
        }
        if (((int)(NativeSupport.raw(90664, v546))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_362;
            }
            if (lookup == 0) {
                // goto LABEL_362;
            }
            v250 = Object.lookup();
            // goto LABEL_362;
            v201 = env;
            if (Class.class == 0) {
                // goto LABEL_382;
            }
            v252 = NativeSupport.raw(a1, 3, Class.class, 0);
            v201 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_382;
            }
            NativeSupport.raw(a1, v252, 0, MethodHandles.Lookup.class);
            v201 = env;
            if (String.class == 0) {
                // goto LABEL_382;
            }
            NativeSupport.raw(a1, v252, 1, String.class);
            v201 = env;
            if (MethodType.class == 0) {
                // goto LABEL_382;
            }
            NativeSupport.raw(a1, v252, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_362;
            }
            v259 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_362;
            }
            // goto LABEL_362;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_362;
            }
            v210 = env;
            if (self.findStatic == 0) {
                // goto LABEL_436;
            }
            v534 = NativeSupport.raw(a1, "c");
            v548 = v250.findStatic();
            // goto LABEL_362;
            v201 = env;
            if (Class.class == 0) {
                // goto LABEL_382;
            }
            v265 = NativeSupport.raw(a1, 2, Class.class, 0, v534, v259, MethodHandles.Lookup.class);
            if (Long.class == 0) {
                // goto LABEL_362;
            }
            v220 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_440;
            }
            v270 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v265[0] = v270;
            v265[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_362;
            }
            v273 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_362;
            }
            v201 = env;
            if (Object.class == 0) {
                // goto LABEL_382;
            }
            v275 = NativeSupport.raw(a1, 3, Object.class, 0, v265);
            v275[0] = v250;
            v275[1] = aBxes;
            v275[2] = v273;
            if (InternalUtil.class == 0) {
                // goto LABEL_362;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_362;
            }
            v546 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_362;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_362;
            }
            v546 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_362;
            }
            v281 = NewGlobalRef(v546);
            v546 = sub_46EF4360ED20(a1, 90664, v281);
        }
        v201 = env;
        if (Object.class == 0) {
            // goto LABEL_382;
        }
        v283 = NativeSupport.raw(a1, 2, Object.class, 0, v235);
        if (Long.class == 0) {
            // goto LABEL_362;
        }
        if (Long.class == 0) {
            // goto LABEL_362;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_362;
        }
        v289 = Long.valueOf();
        v283[0] = v289;
        if (NativeSupport.hasException()) {
            // goto LABEL_362;
        }
        v290 = Long.valueOf();
        v283[1] = v290;
        if (NativeSupport.hasException()) {
            // goto LABEL_362;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_362;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_362;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_362;
        }
        v548 = InternalUtil.invokeSpread();
        v247 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_358:
            v431 = NativeSupport.raw(a1);
            // goto LABEL_383;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_362;
        }
        if (((int)(NativeSupport.raw(90667, v546))) != 0) {
            // label LABEL_274:
            v201 = env;
            v335 = NativeSupport.raw(a1, 4, Object.class, 0, v283);
            v335[0] = v547;
            v335[1] = v548;
            v341 = Long.valueOf();
            v335[2] = v341;
            v342 = Long.valueOf();
            v335[3] = v342;
            v346 = InternalUtil.invokeSpread();
            v346.booleanValue();
            return false;
            // goto LABEL_362;
            // goto LABEL_382;
        }
        if (Object.class == 0) {
            // goto LABEL_362;
        }
        if (lookup == 0) {
            // goto LABEL_362;
        }
        v296 = Object.lookup();
        // goto LABEL_362;
        v201 = env;
        if (Class.class == 0) {
            // goto LABEL_382;
        }
        v298 = NativeSupport.raw(a1, 3, Class.class, 0);
        v201 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_382;
        }
        NativeSupport.raw(a1, v298, 0, MethodHandles.Lookup.class);
        v201 = env;
        if (String.class == 0) {
            // goto LABEL_382;
        }
        NativeSupport.raw(a1, v298, 1, String.class);
        v201 = env;
        if (MethodType.class == 0) {
            // goto LABEL_382;
        }
        NativeSupport.raw(a1, v298, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_362;
        }
        v305 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_362;
        }
        // goto LABEL_362;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_362;
        }
        v210 = env;
        if (self.findStatic == 0) {
            // goto LABEL_436;
        }
        NativeSupport.raw(a1, "c");
        v549 = v296.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_362;
        }
        if (Boolean.class == 0) {
            // goto LABEL_362;
        }
        v220 = env;
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v201 = env;
        if (Class.class == 0) {
            // goto LABEL_382;
        }
        v313 = NativeSupport.raw(a1, 4, Class.class, 0);
        v201 = env;
        if (Object.class == 0) {
            // goto LABEL_382;
        }
        NativeSupport.raw(a1, v313, 0, Object.class);
        v313[1] = Object.class;
        if (Long.class == 0) {
            // goto LABEL_362;
        }
        v220 = env;
        v320 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v313[2] = v320;
        v313[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_362;
        }
        v323 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_362;
        }
        v201 = env;
        if (Object.class == 0) {
            // goto LABEL_382;
        }
        v325 = NativeSupport.raw(a1, 3, Object.class, 0, v313, v305);
        v325[0] = v296;
        v325[1] = aWd;
        v325[2] = v323;
        if (InternalUtil.class == 0) {
            // goto LABEL_362;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_362;
        }
        v546 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_362;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_362;
        }
        v546 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_362;
        }
        v331 = NewGlobalRef(v546);
        v546 = sub_46EF4360ED20(a1, 90667, v331);
        // goto LABEL_274;
        // label LABEL_440:
        v431 = NativeSupport.raw(a1);
        // label LABEL_383:
        v416 = env;
        if (Pl.class == 0) {
            // goto LABEL_401;
        }
        if ((NativeSupport.raw(a1, v431, Pl.class)) == 0) {
            // goto LABEL_402;
        }
        // label LABEL_385:
        if (((int)(NativeSupport.raw(90672, v546))) == 0) {
            v481 = Object.lookup();
            return false;
            v483 = new Class[3];
            v483[0] = MethodHandles.Lookup.class;
            v483[1] = String.class;
            v483[2] = MethodType.class;
            v490 = MethodType.methodType();
            return false;
            v481.findStatic();
            return false;
            v495 = new Class[3];
            v498 = env;
            NativeSupport.raw(a1, v495, 0, Object.class);
            v495[1] = Long.TYPE;
            v495[2] = Long.TYPE;
            v506 = MethodType.methodType();
            v508 = new Object[3];
            v508[0] = v481;
            v508[1] = "\u00c2";
            v508[2] = v506;
            v546 = InternalUtil.invokeMethodHandle();
            v546 = InternalUtil.spreadOf();
            v514 = NewGlobalRef(v546);
            v546 = sub_46EF4360ED20(a1, 90672, v514);
        }
        v464 = new Object[3];
        v464[0] = v431;
        v470 = Long.valueOf();
        v464[1] = v470;
        v471 = Long.valueOf();
        v464[2] = v471;
        v475 = InternalUtil.invokeSpread();
        if (v475 != 0) {
            // label LABEL_396:
            v476 = env;
            // label LABEL_403:
            NativeSupport.raw(a1, v475);
            return false;
        }
        // goto LABEL_397;
    }

    // native EA: 0x46ef37316f10  ((La/CEs;)Z)
    // lift confidence: medium
    public boolean O(CEs arg0) {
            long v9;
            long v15;
            long v16;
            long v20;
            long v22;
            long v27;
            long v28;
            long v32;
            long v35;
            long v40;
            long v41;
            long v45;
            long v48;
            long v50;
            long v57;
            long v62;
            long v65;
            long v73;
            long v75;
            long v81;
            long v83;
            long v85;
            long v91;
            long v96;
            long v102;
            long v105;
            long v107;
            long v111;
            long v113;
            long v115;
            long v118;
            long v123;
            long v133;
            long v136;
            long v145;
            long v147;
            long v151;
            long v160;
            long v162;

        if (((int)(NativeSupport.raw(90651, v160))) == 0) {
            v48 = Object.lookup();
            return false;
            v50 = new Class[3];
            v50[0] = MethodHandles.Lookup.class;
            v50[1] = String.class;
            v50[2] = MethodType.class;
            v57 = MethodType.methodType();
            v48.findStatic();
            return false;
            v62 = new Class[3];
            v65 = env;
            NativeSupport.raw(a1, v62, 0, Object.class);
            v62[1] = Long.TYPE;
            v62[2] = Long.TYPE;
            v73 = MethodType.methodType();
            v75 = new Object[3];
            v75[0] = v48;
            v75[1] = aWd;
            v75[2] = v73;
            v160 = InternalUtil.invokeMethodHandle();
            v160 = InternalUtil.spreadOf();
            v81 = NewGlobalRef(v160);
            v160 = sub_46EF4360ED20(a1, 90651, v81);
        }
        v9 = new Object[3];
        v9[0] = arg0;
        v15 = Long.valueOf();
        v9[1] = v15;
        v16 = Long.valueOf();
        v9[2] = v16;
        v20 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(90652, v160))) == 0) {
            v83 = Object.lookup();
            return false;
            v85 = new Class[3];
            v85[0] = MethodHandles.Lookup.class;
            v85[1] = String.class;
            v85[2] = MethodType.class;
            v91 = MethodType.methodType();
            return false;
            v162 = v83.findStatic();
            return false;
            v96 = new Class[2];
            v102 = GetStaticObjectField(Long.class);
            v96[0] = v102;
            v96[1] = Long.TYPE;
            v105 = MethodType.methodType();
            v107 = new Object[3];
            v107[0] = v83;
            v107[1] = aBxes;
            v107[2] = v105;
            v160 = InternalUtil.invokeMethodHandle();
            v160 = InternalUtil.spreadOf();
            v111 = NewGlobalRef(v160);
            v160 = sub_46EF4360ED20(a1, 90652, v111);
        }
        v22 = new Object[2];
        v27 = Long.valueOf();
        v22[0] = v27;
        v28 = Long.valueOf();
        v22[1] = v28;
        v32 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(90653, v160))) == 0) {
            v113 = Object.lookup();
            return false;
            v115 = new Class[3];
            v118 = env;
            NativeSupport.raw(a1, v115, 0, MethodHandles.Lookup.class);
            v115[1] = String.class;
            v115[2] = MethodType.class;
            v123 = MethodType.methodType();
            v162 = v113.findStatic();
            v133 = new Class[4];
            v133[0] = Object.class;
            v136 = env;
            NativeSupport.raw(a1, v133, 1, Object.class);
            v133[2] = Long.TYPE;
            v133[3] = Long.TYPE;
            v145 = MethodType.methodType();
            v147 = new Object[3];
            v147[0] = v113;
            v147[1] = aWd;
            v147[2] = v145;
            v160 = InternalUtil.invokeMethodHandle();
            v160 = InternalUtil.spreadOf();
            v151 = NewGlobalRef(v160);
            v160 = sub_46EF4360ED20(a1, 90653, v151);
        }
        v35 = new Object[4];
        v35[0] = v20;
        v35[1] = v32;
        v40 = Long.valueOf();
        v35[2] = v40;
        v41 = Long.valueOf();
        v35[3] = v41;
        v45 = InternalUtil.invokeSpread();
        v45.booleanValue();
    }

    // native EA: 0x46ef37318940  (()V)
    // lift confidence: medium
    public void K() {
            long v18;
            long v22;
            long v26;
            long v30;
            int v32;
            long v35;
            long v39;
            long v43;
            long v47;
            int v49;
            long v58;
            long v60;
            long v67;
            long v76;
            long v83;
            long v85;
            long v91;
            long v94;
            long v96;
            long v103;
            long v112;
            long v119;
            long v121;
            long v127;
            long v132;

        if (self.D == 0) {
            // goto LABEL_69;
        }
        self.D.clear();
        if (self == 0) {
        }
        if (self.d == 0) {
            // goto LABEL_69;
        }
        self.d.clear();
        if (self == 0) {
        }
        if (self.j != 0) {
            self.j.N();
            if (((int)(NativeSupport.raw(90655, v132))) == 0) {
                v58 = Object.lookup();
                return;
                v60 = new Class[3];
                v60[0] = MethodHandles.Lookup.class;
                v60[1] = String.class;
                v60[2] = MethodType.class;
                v67 = MethodType.methodType();
                return;
                v58.findStatic();
                v76 = new Class[2];
                v76[0] = Integer.TYPE;
                v76[1] = Long.TYPE;
                v83 = MethodType.methodType();
                v85 = new Object[3];
                v85[0] = v58;
                v85[1] = "a";
                v85[2] = v83;
                v132 = InternalUtil.invokeMethodHandle();
                v132 = InternalUtil.spreadOf();
                v91 = NewGlobalRef(v132);
                v132 = sub_46EF4360ED20(env, 90655, v91);
            }
            v18 = new Object[2];
            v22 = Integer.valueOf();
            v18[0] = v22;
            v26 = Long.valueOf();
            v18[1] = v26;
            v30 = InternalUtil.invokeSpread();
            v32 = v30.intValue();
            self.s = v32;
            if (((int)(NativeSupport.raw(90656, v132))) == 0) {
                v94 = Object.lookup();
                return;
                v96 = new Class[3];
                v96[0] = MethodHandles.Lookup.class;
                v96[1] = String.class;
                v96[2] = MethodType.class;
                v103 = MethodType.methodType();
                return;
                v94.findStatic();
                v112 = new Class[2];
                v112[0] = Integer.TYPE;
                v112[1] = Long.TYPE;
                v119 = MethodType.methodType();
                v121 = new Object[3];
                v121[0] = v94;
                v121[1] = "a";
                v121[2] = v119;
                v132 = InternalUtil.invokeMethodHandle();
                v132 = InternalUtil.spreadOf();
                v127 = NewGlobalRef(v132);
                v132 = sub_46EF4360ED20(env, 90656, v127);
            }
            v35 = new Object[2];
            v39 = Integer.valueOf();
            v35[0] = v39;
            v43 = Long.valueOf();
            v35[1] = v43;
            v47 = InternalUtil.invokeSpread();
            v49 = v47.intValue();
            self.C = v49;
            self.k = 0;
        } else {
            // label LABEL_69:
        }
    }

    // native EA: 0x46ef3731a270  ((La/CEs;Ljava/lang/String;Ljava/util/function/Consumer;)V)
    // lift confidence: high
    private static void lambda$disable$0(CEs arg0, String arg1, Consumer arg2) {
        if (arg2 != 0) {
            arg2.accept(arg0);
        }
    }

    // native EA: 0x46ef3731a350  ((CILa/or;S)V)
    // lift confidence: medium
    private void lambda$onPacket$1(char arg0, int arg1, or arg2, short arg3) {
            long v9;
            long v14;
            long v16;
            long v21;
            long v22;
            long v26;
            long v29;
            long v34;
            long v35;
            long v39;
            long v42;
            long v47;
            long v48;
            long v52;
            long v56;
            long v58;
            long v61;
            long v66;
            long v73;
            long v80;
            long v83;
            long v85;
            long v91;
            long v93;
            long v95;
            long v98;
            long v103;
            long v112;
            long v115;
            long v124;
            long v126;
            long v130;
            long v132;
            long v134;
            long v137;
            long v142;
            long v151;
            long v154;
            long v163;
            long v165;
            long v169;
            long v177;
            double v183;
            double v184;
            double v185;

        v9 = ((long)arg0) << 48;
        v183 = arg1;
        v14 = ((v9 | arg3) | (((long)arg1) << 16)) ^ CFE.a;
        v184 = -1.4162506073800355e70;
        if (((int)(NativeSupport.raw(90660, v177))) == 0) {
            v56 = Object.lookup();
            return;
            v58 = new Class[3];
            v61 = env;
            NativeSupport.raw(a1, v58, 0, MethodHandles.Lookup.class);
            v58[1] = String.class;
            v58[2] = MethodType.class;
            v66 = MethodType.methodType();
            v56.findStatic();
            v73 = new Class[3];
            v73[0] = Object.class;
            v80 = GetStaticObjectField(Long.class);
            v73[1] = v80;
            v73[2] = Long.TYPE;
            v83 = MethodType.methodType();
            v85 = new Object[3];
            v85[0] = v56;
            v85[1] = aWd;
            v85[2] = v83;
            v177 = InternalUtil.invokeMethodHandle();
            v177 = InternalUtil.spreadOf();
            v91 = NewGlobalRef(v177);
            v177 = sub_46EF4360ED20(a1, 90660, v91);
        }
        v16 = new Object[3];
        v16[0] = COERCE_DOUBLE(arg2);
        v21 = Long.valueOf();
        v16[1] = v21;
        v22 = Long.valueOf();
        v16[2] = v22;
        v26 = InternalUtil.invokeSpread();
        v183 = v26.doubleValue();
        v185 = -1.567399021971533e70;
        if (((int)(NativeSupport.raw(90661, v177))) == 0) {
            v93 = Object.lookup();
            return;
            v95 = new Class[3];
            v98 = env;
            NativeSupport.raw(a1, v95, 0, MethodHandles.Lookup.class);
            v95[1] = String.class;
            v95[2] = MethodType.class;
            v103 = MethodType.methodType();
            v93.findStatic();
            v112 = new Class[3];
            v115 = env;
            NativeSupport.raw(a1, v112, 0, Object.class);
            v112[1] = Long.TYPE;
            v112[2] = Long.TYPE;
            v124 = MethodType.methodType();
            v126 = new Object[3];
            v126[0] = v93;
            v126[1] = aWd;
            v126[2] = v124;
            v177 = InternalUtil.invokeMethodHandle();
            v177 = InternalUtil.spreadOf();
            v130 = NewGlobalRef(v177);
            v177 = sub_46EF4360ED20(a1, 90661, v130);
        }
        v29 = new Object[3];
        v29[0] = COERCE_DOUBLE(arg2);
        v34 = Long.valueOf();
        v29[1] = v34;
        v35 = Long.valueOf();
        v29[2] = v35;
        v39 = InternalUtil.invokeSpread();
        v184 = v39.doubleValue();
        if (((int)(NativeSupport.raw(90663, v177))) == 0) {
            v132 = Object.lookup();
            return;
            v134 = new Class[3];
            v137 = env;
            NativeSupport.raw(a1, v134, 0, MethodHandles.Lookup.class);
            v134[1] = String.class;
            v134[2] = MethodType.class;
            v142 = MethodType.methodType();
            v132.findStatic();
            v151 = new Class[3];
            v154 = env;
            NativeSupport.raw(a1, v151, 0, Object.class);
            v151[1] = Long.TYPE;
            v151[2] = Long.TYPE;
            v163 = MethodType.methodType();
            v165 = new Object[3];
            v165[0] = v132;
            v165[1] = aWd;
            v165[2] = v163;
            v177 = InternalUtil.invokeMethodHandle();
            v177 = InternalUtil.spreadOf();
            v169 = NewGlobalRef(v177);
            v177 = sub_46EF4360ED20(a1, 90663, v169);
        }
        v42 = new Object[3];
        v42[0] = COERCE_DOUBLE(arg2);
        v47 = Long.valueOf();
        v42[1] = v47;
        v48 = Long.valueOf();
        v42[2] = v48;
        v52 = InternalUtil.invokeSpread();
        v185 = v52.doubleValue();
        if (self != 0) {
            self.x(v183);
        }
    }

    // native EA: 0x46ef3731c0b0  ((La/vx;J)V)
    // lift confidence: low
    private void lambda$onPacket$0(vx arg0, long arg1) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            long v25;
            long v30;
            long v31;
            long v35;
            long v37;
            long v42;
            long v43;
            long v47;
            long v49;
            long v54;
            long v55;
            long v59;
            long v61;
            long v66;
            long v67;
            long v71;
            long v73;
            long v75;
            long v81;
            long v87;
            long v97;
            long v99;
            long v103;
            long v105;
            long v110;
            long v111;
            long v115;
            long v121;
            long v123;
            long v130;
            long v135;
            long v144;
            long v146;
            long v152;
            long v154;
            long v159;
            long v160;
            long v164;
            long v167;
            long v169;
            long v176;
            long v181;
            long v187;
            long v190;
            long v192;
            long v198;
            long v200;
            long v202;
            long v209;
            long v215;
            long v221;
            long v224;
            long v226;
            long v230;
            long v232;
            long v234;
            long v240;
            long v245;
            long v248;
            long v256;
            long v258;
            long v262;
            long v264;
            long v266;
            long v273;
            long v279;
            long v285;
            long v288;
            long v290;
            long v294;
            long v296;
            long v298;
            long v304;
            long v309;
            long v318;
            long v320;
            long v324;
            long v325;
            long v327;
            long v330;
            long v332;
            long v333;
            long v336;
            long v340;
            long v342;
            long v348;
            long v349;
            long v354;
            long v356;
            long v359;
            long v361;
            long v367;
            long v371;
            long v375;
            long v377;
            long v384;
            long v389;
            long v398;
            long v400;
            long v406;
            long v408;
            long v413;
            long v414;
            long v418;
            long v420;
            long v422;
            long v428;
            long v429;
            long v433;
            long v435;
            long v437;
            long v452;
            long v456;
            long v462;
            long v463;
            long v466;

        v11 = CFE.a ^ arg1;
        if (((int)(NativeSupport.raw(90665, v456))) == 0) {
            v167 = Object.lookup();
            return;
            v169 = new Class[3];
            v169[0] = MethodHandles.Lookup.class;
            v169[1] = String.class;
            v169[2] = MethodType.class;
            v176 = MethodType.methodType();
            v466 = v167.findStatic();
            return;
            v181 = new Class[2];
            v187 = GetStaticObjectField(Long.class);
            v181[0] = v187;
            v181[1] = Long.TYPE;
            v190 = MethodType.methodType();
            v192 = new Object[3];
            v192[0] = v167;
            v192[1] = "\u00c2";
            v192[2] = v190;
            v456 = InternalUtil.invokeMethodHandle();
            v456 = InternalUtil.spreadOf();
            v198 = NewGlobalRef(v456);
            v456 = sub_46EF4360ED20(a1, 90665, v198);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(90666, v456))) == 0) {
            v200 = Object.lookup();
            return;
            v202 = new Class[3];
            v202[0] = MethodHandles.Lookup.class;
            v202[1] = String.class;
            v202[2] = MethodType.class;
            v209 = MethodType.methodType();
            v462 = v200.findStatic();
            return;
            v215 = new Class[2];
            v221 = GetStaticObjectField(Long.class);
            v215[0] = v221;
            v215[1] = Long.TYPE;
            v224 = MethodType.methodType();
            v226 = new Object[3];
            v226[0] = v200;
            v226[1] = aBxes;
            v226[2] = v224;
            v456 = InternalUtil.invokeMethodHandle();
            v456 = InternalUtil.spreadOf();
            v230 = NewGlobalRef(v456);
            v456 = sub_46EF4360ED20(a1, 90666, v230);
        }
        v25 = new Object[2];
        v30 = Long.valueOf();
        v25[0] = v30;
        v31 = Long.valueOf();
        v25[1] = v31;
        v35 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(90668, v456))) == 0) {
            v232 = Object.lookup();
            return;
            v234 = new Class[3];
            v234[0] = MethodHandles.Lookup.class;
            v234[1] = String.class;
            v234[2] = MethodType.class;
            v240 = MethodType.methodType();
            return;
            v232.findStatic();
            return;
            v245 = new Class[3];
            v248 = env;
            NativeSupport.raw(a1, v245, 0, Object.class);
            v245[1] = Long.TYPE;
            v245[2] = Long.TYPE;
            v256 = MethodType.methodType();
            v258 = new Object[3];
            v258[0] = v232;
            v258[1] = aWd;
            v258[2] = v256;
            v456 = InternalUtil.invokeMethodHandle();
            v456 = InternalUtil.spreadOf();
            v262 = NewGlobalRef(v456);
            v456 = sub_46EF4360ED20(a1, 90668, v262);
        }
        v37 = new Object[3];
        v37[0] = v35;
        v42 = Long.valueOf();
        v37[1] = v42;
        v43 = Long.valueOf();
        v37[2] = v43;
        v47 = InternalUtil.invokeSpread();
        return;
        if (((int)(NativeSupport.raw(90669, v456))) == 0) {
            v264 = Object.lookup();
            return;
            v266 = new Class[3];
            v266[0] = MethodHandles.Lookup.class;
            v266[1] = String.class;
            v266[2] = MethodType.class;
            v273 = MethodType.methodType();
            v462 = v264.findStatic();
            return;
            v279 = new Class[2];
            v285 = GetStaticObjectField(Long.class);
            v279[0] = v285;
            v279[1] = Long.TYPE;
            v288 = MethodType.methodType();
            v290 = new Object[3];
            v290[0] = v264;
            v290[1] = aBxes;
            v290[2] = v288;
            v456 = InternalUtil.invokeMethodHandle();
            v456 = InternalUtil.spreadOf();
            v294 = NewGlobalRef(v456);
            v456 = sub_46EF4360ED20(a1, 90669, v294);
        }
        v49 = new Object[2];
        v54 = Long.valueOf();
        v49[0] = v54;
        v55 = Long.valueOf();
        v49[1] = v55;
        v59 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(90670, v456))) == 0) {
            v296 = Object.lookup();
            return;
            v298 = new Class[3];
            v298[0] = MethodHandles.Lookup.class;
            v298[1] = String.class;
            v298[2] = MethodType.class;
            v304 = MethodType.methodType();
            return;
            v463 = v296.findStatic();
            return;
            v309 = new Class[3];
            v309[0] = Object.class;
            v309[1] = Long.TYPE;
            v309[2] = Long.TYPE;
            v318 = MethodType.methodType();
            v320 = new Object[3];
            v320[0] = v296;
            v320[1] = aWd;
            v320[2] = v318;
            v456 = InternalUtil.invokeMethodHandle();
            v456 = InternalUtil.spreadOf();
            v324 = NewGlobalRef(v456);
            v456 = sub_46EF4360ED20(a1, 90670, v324);
        }
        v61 = new Object[3];
        v61[0] = v59;
        v66 = Long.valueOf();
        v61[1] = v66;
        v67 = Long.valueOf();
        v61[2] = v67;
        v71 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(90671, v456))) == 0) {
            v73 = Object.lookup();
            return;
            v75 = new Class[3];
            v75[0] = MethodHandles.Lookup.class;
            v75[1] = String.class;
            v75[2] = MethodType.class;
            v81 = MethodType.methodType();
            return;
            v462 = v73.findStatic();
            return;
            v87 = new Class[4];
            v87[0] = Object.class;
            v87[1] = Object.class;
            v87[2] = Long.TYPE;
            v87[3] = Long.TYPE;
            v97 = MethodType.methodType();
            v99 = new Object[3];
            v99[0] = v73;
            v99[1] = aWd;
            v99[2] = v97;
            v456 = InternalUtil.invokeMethodHandle();
            v456 = InternalUtil.spreadOf();
            v103 = NewGlobalRef(v456);
            v456 = sub_46EF4360ED20(a1, 90671, v103);
        }
        v105 = new Object[4];
        v105[0] = arg0;
        v105[1] = v71;
        v110 = Long.valueOf();
        v105[2] = v110;
        v111 = Long.valueOf();
        v105[3] = v111;
        v115 = InternalUtil.invokeSpread();
        if (v23 != 0) {
            // goto LABEL_98;
        }
        if ((v115 == 0) || ((v115 instanceof CEs) == 0)) {
            return;
        }
        // label LABEL_98:
        if ((v115 instanceof CEs) == 0) {
            // goto LABEL_357;
        }
        if (((int)(NativeSupport.raw(90677, v456))) == 0) {
            v121 = Object.lookup();
            return;
            v123 = new Class[3];
            v123[0] = MethodHandles.Lookup.class;
            v123[1] = String.class;
            v123[2] = MethodType.class;
            v130 = MethodType.methodType();
            return;
            v121.findStatic();
            return;
            v135 = new Class[3];
            v135[0] = Object.class;
            v135[1] = Long.TYPE;
            v135[2] = Long.TYPE;
            v144 = MethodType.methodType();
            v146 = new Object[3];
            v146[0] = v121;
            v146[1] = aWd;
            v146[2] = v144;
            v456 = InternalUtil.invokeMethodHandle();
            v456 = InternalUtil.spreadOf();
            v152 = NewGlobalRef(v456);
            v456 = sub_46EF4360ED20(a1, 90677, v152);
        }
        v154 = new Object[3];
        v154[0] = arg0;
        v159 = Long.valueOf();
        v154[1] = v159;
        v160 = Long.valueOf();
        v154[2] = v160;
        v164 = InternalUtil.invokeSpread();
        self.U(v115);
        return;
        // label LABEL_356:
        // label LABEL_357:
        return;
        v325 = NativeSupport.exceptionOccurred();
        v327 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v325, Pl.class)) == 0) {
                if ((v325 instanceof Pl) != 0) {
                    // label LABEL_381:
                    // label LABEL_316:
                    if (((int)(NativeSupport.raw(90675, v456))) == 0) {
                        v375 = Object.lookup();
                        return;
                        v377 = new Class[3];
                        v377[0] = MethodHandles.Lookup.class;
                        v377[1] = String.class;
                        v377[2] = MethodType.class;
                        v384 = MethodType.methodType();
                        return;
                        v375.findStatic();
                        return;
                        v389 = new Class[3];
                        v389[0] = Object.class;
                        v389[1] = Long.TYPE;
                        v389[2] = Long.TYPE;
                        v398 = MethodType.methodType();
                        v400 = new Object[3];
                        v400[0] = v375;
                        v400[1] = "\u00c2";
                        v400[2] = v398;
                        v456 = InternalUtil.invokeMethodHandle();
                        v456 = InternalUtil.spreadOf();
                        v406 = NewGlobalRef(v456);
                        v456 = sub_46EF4360ED20(a1, 90675, v406);
                    }
                    v408 = new Object[3];
                    v408[0] = v325;
                    v413 = Long.valueOf();
                    v408[1] = v413;
                    v414 = Long.valueOf();
                    v408[2] = v414;
                    v418 = InternalUtil.invokeSpread();
                    if (v418 != 0) {
                        Throw();
                        return;
                    }
                    // goto LABEL_356;
                }
                // label LABEL_383:
                Throw(v325);
                return;
            }
            if (((int)(NativeSupport.raw(90673, v456))) != 0) {
                // label LABEL_360:
                v332 = env;
                v422 = NativeSupport.raw(a1, 3, Object.class, 0, v105);
                v422[0] = v325;
                v428 = Long.valueOf();
                v422[1] = v428;
                v429 = Long.valueOf();
                v422[2] = v429;
                v433 = InternalUtil.invokeSpread();
                if (v433 != 0) {
                    Throw();
                } else {
                    v435 = env;
                    if (NullPointerException.class == 0) {
                        v371 = NativeSupport.raw(a1);
                        // label LABEL_379:
                        v437 = env;
                        if (Pl.class != 0) {
                            if ((NativeSupport.raw(a1, v371, Pl.class)) != 0) {
                                // goto LABEL_381;
                            }
                        } else {
                            NativeSupport.raw(a1);
                        }
                        // goto LABEL_383;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // label LABEL_377:
                v371 = NativeSupport.exceptionOccurred();
                // goto LABEL_379;
                // goto LABEL_374;
            }
            if (Object.class == 0) {
                // goto LABEL_377;
            }
            if (lookup == 0) {
                // goto LABEL_377;
            }
            v330 = Object.lookup();
            // goto LABEL_377;
            v332 = env;
            if (Class.class == 0) {
                // goto LABEL_374;
            }
            v333 = NativeSupport.raw(a1, 3, Class.class, 0);
            v332 = env;
            // label LABEL_374:
            v371 = NativeSupport.raw(a1);
            // goto LABEL_379;
            NativeSupport.raw(a1, v333, 2, v336);
            if (methodType == 0) {
                // goto LABEL_377;
            }
            v340 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_377;
            }
            // goto LABEL_377;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_377;
            }
            v342 = env;
            if (self.findStatic == 0) {
                v371 = NativeSupport.raw(a1);
                // goto LABEL_379;
            }
            v452 = NativeSupport.raw(a1, "c");
            v330.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_377;
            }
            v348 = env;
            v349 = NativeSupport.raw(a1, 3, Class.class, 0, v452, v340, MethodHandles.Lookup.class);
            v348 = env;
            NativeSupport.raw(a1, v349, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_304;
            }
            v354 = env;
            if (Long.TYPE == 0) {
                v367 = NativeSupport.raw(a1);
                // goto LABEL_314;
            }
            v356 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v349[1] = v356;
            v349[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_304;
            }
            v359 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_304;
            }
            v348 = env;
            v361 = NativeSupport.raw(a1, 3, Object.class, 0, v349);
            v361[0] = v330;
            v361[1] = "\u00c2";
            v361[2] = v359;
            // label LABEL_304:
            v367 = NativeSupport.exceptionOccurred();
            // label LABEL_314:
            if ((v367 instanceof Pl) == 0) {
                Throw(v367);
                return;
            }
            // goto LABEL_316;
            v420 = NewGlobalRef(v456);
            v456 = sub_46EF4360ED20(a1, 90673, v420);
            // goto LABEL_360;
            v367 = NativeSupport.raw(a1);
            // goto LABEL_314;
            v325 = NativeSupport.exceptionOccurred();
        } else {
            NativeSupport.raw(a1);
        }
        // goto LABEL_383;
    }

    // native EA: 0x46ef37321040  ((JJLjava/util/Map$Entry;)Z)
    // lift confidence: low
    private static boolean lambda$onTick$0(long arg0, long arg1, Map.Entry arg2) {
            long v10;
            long v15;
            long v16;
            long v21;
            long v23;
            long v25;
            long v26;
            long v32;
            long v33;
            long v37;
            long v40;
            long v44;
            long v48;
            long v52;
            long v55;
            long v58;
            long v66;
            long v70;
            long v76;
            long v79;
            long v81;
            long v87;
            long v92;
            long v95;
            long v97;
            long v103;
            long v104;
            long v108;
            long v109;
            long v113;
            long v115;
            long v122;
            long v127;
            long v130;
            long v138;
            long v140;
            long v146;
            long v148;
            long v150;
            long v156;
            long v160;
            long v168;
            long v173;
            long v175;
            long v181;
            long v184;
            long v186;
            long v189;
            long v192;
            long v202;
            long v206;
            long v207;
            long v211;
            long v213;
            long v215;
            long v221;
            long v229;
            long v231;
            long v233;

        if (((int)(NativeSupport.raw(90676, v229))) == 0) {
            v55 = Object.lookup();
            v58 = new Class[3];
            v58[0] = MethodHandles.Lookup.class;
            v58[1] = String.class;
            v58[2] = MethodType.class;
            v66 = MethodType.methodType();
            v231 = v55.findStatic();
            return false;
            v70 = new Class[2];
            v76 = GetStaticObjectField(Long.class);
            v70[0] = v76;
            v70[1] = Long.TYPE;
            v79 = MethodType.methodType();
            v81 = new Object[3];
            v81[0] = v55;
            v81[1] = "\u00c2";
            v81[2] = v79;
            v229 = InternalUtil.invokeMethodHandle();
            v229 = InternalUtil.spreadOf();
            v87 = NewGlobalRef(v229);
            v229 = sub_46EF4360ED20(a1, 90676, v87);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        InternalUtil.invokeSpread();
        if (Map.Entry.class == 0) {
            // goto LABEL_82;
        }
        if (self.getValue == 0) {
            // goto LABEL_82;
        }
        if (arg2 != 0) {
            v21 = arg2.getValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_82;
            }
            v23 = env;
            if (AE.class == 0) {
                // goto LABEL_188;
            }
            if ((NativeSupport.raw(a1, v21, AE.class)) != 0) {
                if (((int)(NativeSupport.raw(90678, v229))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_82;
                    }
                    if (lookup == 0) {
                        // goto LABEL_82;
                    }
                    v148 = Object.lookup();
                    // goto LABEL_82;
                    v25 = env;
                    if (Class.class == 0) {
                        // goto LABEL_189;
                    }
                    v150 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v25 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_189;
                    }
                    NativeSupport.raw(a1, v150, 0, MethodHandles.Lookup.class);
                    v25 = env;
                    if (String.class == 0) {
                        // goto LABEL_189;
                    }
                    NativeSupport.raw(a1, v150, 1, String.class);
                    v25 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_189;
                    }
                    NativeSupport.raw(a1, v150, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_82;
                    }
                    v156 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_82;
                    }
                    if (CFE.class == 0) {
                        // goto LABEL_82;
                    }
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_82;
                    }
                    v160 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_190;
                    }
                    NativeSupport.raw(a1, "c");
                    v231 = v148.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_82;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_82;
                    }
                    v23 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_188;
                    }
                    v233 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v25 = env;
                    if (Class.class == 0) {
                        // goto LABEL_189;
                    }
                    v168 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v25 = env;
                    if (Object.class == 0) {
                        // goto LABEL_189;
                    }
                    NativeSupport.raw(a1, v168, 0, Object.class);
                    v168[1] = Long.TYPE;
                    v168[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_82;
                    }
                    v173 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_82;
                    }
                    v25 = env;
                    if (Object.class == 0) {
                        // goto LABEL_189;
                    }
                    v175 = NativeSupport.raw(a1, 3, Object.class, 0, v168, v156);
                    v175[0] = v148;
                    v175[1] = aWd;
                    v175[2] = v173;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_82;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_82;
                    }
                    v229 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_82;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_82;
                    }
                    v229 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_82;
                    }
                    v181 = NewGlobalRef(v229);
                    v229 = sub_46EF4360ED20(a1, 90678, v181);
                }
                v25 = env;
                if (Object.class == 0) {
                    // goto LABEL_189;
                }
                v26 = NativeSupport.raw(a1, 3, Object.class, 0);
                v26[0] = v21;
                if (Long.class == 0) {
                    // goto LABEL_82;
                }
                if (Long.class == 0) {
                    // goto LABEL_82;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_82;
                }
                v32 = Long.valueOf();
                v26[1] = v32;
                if (NativeSupport.hasException()) {
                    // goto LABEL_82;
                }
                v33 = Long.valueOf();
                v26[2] = v33;
                if (NativeSupport.hasException()) {
                    // goto LABEL_82;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_82;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_82;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_82;
                }
                v37 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_82;
                }
                if (Long.class == 0) {
                    // goto LABEL_82;
                }
                if (self.longValue == 0) {
                    // goto LABEL_82;
                }
                v37.longValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_82;
                }
                if (((int)(NativeSupport.raw(90679, v229))) != 0) {
                    // goto LABEL_36;
                }
                // label LABEL_82:
                v92 = NativeSupport.exceptionOccurred();
                // goto LABEL_83;
                v25 = env;
                if (Class.class == 0) {
                    // goto LABEL_189;
                }
                v186 = NativeSupport.raw(a1, 3, Class.class, 0);
                v25 = env;
                // label LABEL_189:
                v92 = NativeSupport.raw(a1);
                // goto LABEL_83;
                NativeSupport.raw(a1, MethodType.methodType, 2, v189);
                if (methodType == 0) {
                    // goto LABEL_82;
                }
                v192 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_82;
                }
                if (CFE.class == 0) {
                    // goto LABEL_82;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_82;
                }
                v160 = env;
                NativeSupport.raw(a1, aBxes);
                v231 = v184.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_82;
                }
                if (Long.class == 0) {
                    // goto LABEL_82;
                }
                v23 = env;
                v233 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v25 = env;
                if (Class.class == 0) {
                    // goto LABEL_189;
                }
                v202 = NativeSupport.raw(a1, 2, Class.class, 0);
                if (Integer.class == 0) {
                    // goto LABEL_82;
                }
                v23 = env;
                v206 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v207 = env;
                NativeSupport.raw(a1, v202, 0, v206);
                if (Long.class == 0) {
                    // goto LABEL_82;
                }
                v23 = env;
                v211 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v202[1] = v211;
                if (MethodType.class == 0) {
                    // goto LABEL_82;
                }
                v213 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_82;
                }
                v25 = env;
                v215 = NativeSupport.raw(a1, 3, Object.class, 0, v202, v192);
                v215[0] = v184;
                v215[1] = aWd;
                v215[2] = v213;
                v229 = InternalUtil.invokeMethodHandle();
                v229 = InternalUtil.spreadOf();
                v221 = NewGlobalRef(v229);
                v229 = sub_46EF4360ED20(a1, 90679, v221);
                // label LABEL_36:
                v25 = env;
                v40 = NativeSupport.raw(a1, 2, Object.class, 0);
                v44 = Integer.valueOf();
                v40[0] = v44;
                v48 = Long.valueOf();
                v40[1] = v48;
                v52 = InternalUtil.invokeSpread();
                v52.longValue();
                return false;
                // goto LABEL_82;
                // goto LABEL_189;
                // goto LABEL_82;
                // goto LABEL_189;
                // label LABEL_188:
                v92 = NativeSupport.raw(a1);
                // goto LABEL_83;
                // label LABEL_190:
                v92 = NativeSupport.raw(a1);
                // label LABEL_83:
                v95 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v92, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(90680, v229))) == 0) {
                            v113 = Object.lookup();
                            return false;
                            v115 = new Class[3];
                            v115[0] = MethodHandles.Lookup.class;
                            v115[1] = String.class;
                            v115[2] = MethodType.class;
                            v122 = MethodType.methodType();
                            return false;
                            v113.findStatic();
                            return false;
                            v127 = new Class[3];
                            v130 = env;
                            NativeSupport.raw(a1, v127, 0, Object.class);
                            v127[1] = Long.TYPE;
                            v127[2] = Long.TYPE;
                            v138 = MethodType.methodType();
                            v140 = new Object[3];
                            v140[0] = v113;
                            v140[1] = "\u00c2";
                            v140[2] = v138;
                            v229 = InternalUtil.invokeMethodHandle();
                            v229 = InternalUtil.spreadOf();
                            v146 = NewGlobalRef(v229);
                            v229 = sub_46EF4360ED20(a1, 90680, v146);
                        }
                        v97 = new Object[3];
                        v97[0] = v92;
                        v103 = Long.valueOf();
                        v97[1] = v103;
                        v104 = Long.valueOf();
                        v97[2] = v104;
                        v108 = InternalUtil.invokeSpread();
                        if (v108 == 0) {
                            return false;
                        }
                        v109 = env;
                        // label LABEL_99:
                        NativeSupport.raw(a1, v108);
                        return false;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v109 = env;
                // goto LABEL_99;
            }
        }
        v23 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_82;
        // goto LABEL_188;
    }

    public static void z(AY[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static AY[] T() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef373236f0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef37323700  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef37323e90  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x1AA;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (CFE.f == 0) {
            // goto LABEL_206;
        }
        v158 = CFE.f.get(v9);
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
        if (CFE.c == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= CFE.c.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(CFE.c, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(CFE.c, v40, 2);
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
        if (CFE.g == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = CFE.g.get(v158);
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
            if (((int)(NativeSupport.raw(90681, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 90681, v119);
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
            if (((int)(NativeSupport.raw(90682, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 90682, v125);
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
                        if (((int)(NativeSupport.raw(90686, v181))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x460043002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 90686, v155);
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
            if (CFE.class == 0) {
                // goto LABEL_185;
            }
            if (CFE.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (CFE.g == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, CFE.class, CFE.g);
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
        if (CFE.f == 0) {
            // goto LABEL_206;
        }
        v158 = CFE.f.putIfAbsent(v9);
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

    // native EA: 0x46ef37326180  ((IJIIJ)I)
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

    // native EA: 0x46ef37326280  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = CFE.a(v73);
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

    // native EA: 0x46ef37326e80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (CFE.class == 0) {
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
        if (((int)(NativeSupport.raw(90683, v100))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(&0x460043002F0061);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 90683, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(90684, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 90684, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(90685, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 90685, v86);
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

    // native EA: 0x46ef373280f0  ((IJ)J)
    // lift confidence: low
    private static long b(int arg0, long arg1) {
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
            long v101;
            long v103;
            long v105;
            long v107;
            long v120;
            long v122;
            long v127;
            long v129;
            long v130;
            long v131;
            long v133;
            long v138;
            long v145;
            long v149;
            long v152;
            long v156;
            long v157;
            long v158;
            long v161;
            long v163;
            long v166;
            long v167;
            long v168;
            long v169;
            long v188;
            long v189;
            long v190;
            long v191;
            Object[] v199 = new Object[4];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0xB49;
        v166 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0L;
        }
        super.<init>(v6);
        if (CFE.i == 0) {
            // goto LABEL_214;
        }
        v166 = CFE.i.get(v9);
        if (v166 != 0) {
            // goto LABEL_13;
        }
        v166 = 8;
        v20 = new byte[8];
        if (v20 == 0) {
            return 0L;
        }
        v168 = 0;
        v169 = (int)(SHIBYTE(arg1));
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v168 = 1;
        v169 = (int)(SBYTE6(arg1));
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v168 = 2;
        v169 = (int)(SBYTE5(arg1));
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v168 = 3;
        v25 = (int)(arg1 >>> 32);
        v25 = SBYTE4(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v25);
        v168 = 4;
        v27 = arg1 >> 24;
        v27 = SBYTE3(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v27);
        v168 = 5;
        v29 = arg1 >> 16;
        v29 = SBYTE2(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v29);
        v168 = 6;
        v31 = arg1 >> 8;
        v31 = SBYTE1(arg1);
        if (((int)v168) >= v20.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v31);
        v168 = 7;
        v169 = (int)(((int)(arg1 >>> 32)) >>> 32);
        v169 = (byte)arg1;
        if ((((int)v168) >= v20.length) || (((int)v168) < 0)) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v168, 1, v169);
        v167 = v6;
        if (CFE.h == 0) {
            // goto LABEL_214;
        }
        if ((((int)v167) >= CFE.h.length) || (((int)v167) < 0)) {
            // goto LABEL_137;
        }
        v40 = GetPrimitiveArrayCritical(CFE.h, 0);
        v166 = *(v40 + (8 * ((int)v167)));
        ReleasePrimitiveArrayCritical(CFE.h, v40, 2);
        v166 = 8;
        v42 = new byte[8];
        if (v42 == 0) {
            return 0L;
        }
        v168 = 0;
        v169 = (int)(SHIBYTE(v166));
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v168 = 1;
        v169 = (int)(SBYTE6(v166));
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v168 = 2;
        v169 = (int)(SBYTE5(v166));
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v168 = 3;
        v47 = (int)(v166 >>> 32);
        v47 = SBYTE4(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v47);
        v168 = 4;
        v49 = v166 >> 24;
        v49 = SBYTE3(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v49);
        v168 = 5;
        v51 = v166 >> 16;
        v51 = SBYTE2(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v51);
        v168 = 6;
        v53 = v166 >> 8;
        v53 = SBYTE1(v166);
        if (((int)v168) >= v42.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v53);
        v168 = 7;
        v169 = (int)(((int)(v166 >>> 32)) >>> 32);
        v169 = (byte)v166;
        if ((((int)v168) >= v42.length) || (((int)v168) < 0)) {
            // goto LABEL_137;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v168, 1, v169);
        v166 = Thread.currentThread();
        if (v166 == 0) {
            // goto LABEL_214;
        }
        v166 = v166.threadId();
        v166 = Long.valueOf(v166);
        if (CFE.l == 0) {
            // label LABEL_214:
            // label LABEL_215:
            return 0L;
        }
        v166 = CFE.l.get(v166);
        if ((v166 instanceof Object[]) == 0) {
            // goto LABEL_139;
        }
        if (v166 == 0) {
            v166 = 3;
            if (Object.class == 0) {
                // goto LABEL_193;
            }
            v120 = new Object[(int)v166];
            if (v120 == 0) {
                // goto LABEL_193;
            }
            v167 = 0;
            if (((int)(NativeSupport.raw(90687, v191))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v188 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_193;
                }
                if (self.intern == 0) {
                    // goto LABEL_193;
                }
                v191 = v188.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_193;
                }
                v127 = NewGlobalRef(v191);
                v122 = sub_46EF4360ED20(a1, 90687, v127);
            }
            if (Cipher.class == 0) {
                // goto LABEL_193;
            }
            if (Cipher.class == 0) {
                // goto LABEL_193;
            }
            v129 = env;
            if (Cipher.getInstance == 0) {
                // goto LABEL_196;
            }
            v168 = NativeSupport.raw(a1, Cipher.class, Cipher.getInstance, v122);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (v120 == 0) {
                // goto LABEL_190;
            }
            v120[(int)v167] = v168;
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            v167 = 1;
            if (((int)(NativeSupport.raw(90688, v190))) != 0) {
            } else {
                __rdtsc();
                v131 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_193;
                }
                if (self.intern == 0) {
                    // goto LABEL_193;
                }
                v190 = v131.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_193;
                }
                v133 = NewGlobalRef(v190);
                v130 = sub_46EF4360ED20(a1, 90688, v133);
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_193;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_193;
            }
            v129 = env;
            if (SecretKeyFactory.getInstance == 0) {
                // label LABEL_196:
                v149 = NativeSupport.raw(a1);
                // label LABEL_197:
                v152 = env;
                if (Exception.class != 0) {
                    if ((NativeSupport.raw(a1, v149, Exception.class)) != 0) {
                        v156 = new RuntimeException();
                        if (v156 == 0) {
                            return 0L;
                        }
                        if (((int)(NativeSupport.raw(90692, v189))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v161 = NativeSupport.newString(&0x460043002F0061);
                            v189 = v161.intern();
                            v163 = NewGlobalRef(v189);
                            v157 = sub_46EF4360ED20(a1, 90692, v163);
                        }
                        if (v156 == 0) {
                            // goto LABEL_214;
                        }
                        super.<init>(v157);
                        v158 = env;
                        // label LABEL_205:
                        NativeSupport.raw(a1, v156);
                        return 0L;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v158 = env;
                // goto LABEL_205;
            }
            v168 = NativeSupport.raw(a1, SecretKeyFactory.class, SecretKeyFactory.getInstance, v157);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (v156 == 0) {
                // goto LABEL_190;
            }
            v156[(int)v156] = v168;
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            v167 = 2;
            v72 = env;
            if (IvParameterSpec.class == 0) {
                // label LABEL_195:
                v149 = NativeSupport.raw(a1);
                // goto LABEL_197;
            }
            v138 = NativeSupport.raw(a1, IvParameterSpec.class);
            if (v138 == 0) {
                // goto LABEL_193;
            }
            // goto LABEL_193;
            if (IvParameterSpec.class == 0) {
                // goto LABEL_193;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_193;
            }
            if (self. >= init>) {
                // goto LABEL_193;
            }
            if (v138 == 0) {
                // goto LABEL_190;
            }
            super.<init>(new byte[8]);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (v120 == 0) {
                // goto LABEL_190;
            }
            v120[(int)v167] = v138;
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (CFE.class == 0) {
                // goto LABEL_193;
            }
            if (CFE.class == 0) {
                // goto LABEL_193;
            }
            v145 = env;
            if (CFE.l == 0) {
                // label LABEL_194:
                v149 = NativeSupport.raw(a1);
                // goto LABEL_197;
            }
            v166 = NativeSupport.raw(a1, CFE.class, CFE.l);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
            if (Map.class == 0) {
                // goto LABEL_193;
            }
            if (self.put == 0) {
                // goto LABEL_193;
            }
            if (v166 == 0) {
                // goto LABEL_190;
            }
            v166 = v166.put(v166);
            if (NativeSupport.hasException()) {
                // goto LABEL_193;
            }
        }
        v72 = env;
        if (DESKeySpec.class == 0) {
            // goto LABEL_195;
        }
        v73 = NativeSupport.raw(a1, DESKeySpec.class);
        if (v73 == 0) {
            // goto LABEL_193;
        }
        if (DESKeySpec.class == 0) {
            // goto LABEL_193;
        }
        if (DESKeySpec.class == 0) {
            // goto LABEL_193;
        }
        if (self. >= init>) {
            // goto LABEL_193;
        }
        if (v73 == 0) {
            // goto LABEL_190;
        }
        super.<init>(v20);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        v167 = 1;
        if ((((int)v167) >= v120.length) || (((int)v167) < 0)) {
            // goto LABEL_145;
        }
        v166 = v120[v167];
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_193;
        }
        if ((v166 instanceof SecretKeyFactory) == 0) {
            // label LABEL_146:
            // label LABEL_148:
            // goto LABEL_191;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_193;
        }
        if (self.generateSecret == 0) {
            // goto LABEL_193;
        }
        if (v166 == 0) {
            // label LABEL_190:
            // label LABEL_191:
            v145 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_193;
            // goto LABEL_194;
        }
        v166 = v166.generateSecret(v73);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        v167 = 0;
        if ((((int)v167) >= v120.length) || (((int)v167) < 0)) {
            // goto LABEL_145;
        }
        v166 = v120[v167];
        if (Cipher.class == 0) {
            // label LABEL_193:
            v149 = NativeSupport.exceptionOccurred();
            // goto LABEL_197;
        }
        if ((v166 instanceof Cipher) == 0) {
            // goto LABEL_146;
        }
        v167 = 2;
        if ((((int)2) >= v120.length) || (((int)2) < 0)) {
            // label LABEL_145:
            // goto LABEL_191;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_193;
        }
        v87 = v120[2] instanceof IvParameterSpec;
        if (v87 == 0) {
            // goto LABEL_148;
        }
        if (Cipher.class == 0) {
            // goto LABEL_193;
        }
        if (self.init == 0) {
            // goto LABEL_193;
        }
        if (v166 == 0) {
            // goto LABEL_190;
        }
        v166.init(v167);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        if (self.doFinal == 0) {
            // goto LABEL_193;
        }
        if (v166 == 0) {
            // goto LABEL_190;
        }
        v166 = v166.doFinal(v42);
        if (NativeSupport.hasException()) {
            // goto LABEL_193;
        }
        v167 = 0;
        if (v166 == 0) {
            // goto LABEL_214;
        }
        if (((int)v167) >= v166.length) {
            // goto LABEL_137;
        }
        if (((int)v167) < 0) {
            // goto LABEL_137;
        }
        v93 = GetPrimitiveArrayCritical(v166, 0);
        v166 = *(v93 + ((int)v167));
        ReleasePrimitiveArrayCritical(v166, v93, 2);
        v166 = ((long)((int)v166)) << 56;
        v168 = 1;
        if (((int)v168) >= v166.length) {
            // goto LABEL_137;
        }
        if (((int)v168) < 0) {
            // goto LABEL_137;
        }
        v95 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v95 + ((int)v168));
        ReleasePrimitiveArrayCritical(v166, v95, 2);
        v166 = ((long)((int)v167)) << 48;
        if (2 >= v166.length) {
            // goto LABEL_137;
        }
        if (2 < 0) {
            // goto LABEL_137;
        }
        v97 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v97 + 2);
        ReleasePrimitiveArrayCritical(v166, v97, 2);
        v166 = ((long)((int)v167)) << 40;
        if (3 >= v166.length) {
            // goto LABEL_137;
        }
        if (3 < 0) {
            // goto LABEL_137;
        }
        v99 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v99 + 3);
        ReleasePrimitiveArrayCritical(v166, v99, 2);
        v166 = ((long)((int)v167)) << 32;
        if (4 >= v166.length) {
            // goto LABEL_137;
        }
        if (4 < 0) {
            // goto LABEL_137;
        }
        v101 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v101 + 4);
        ReleasePrimitiveArrayCritical(v166, v101, 2);
        v166 = (int)(((int)v167) << 24);
        if (5 >= v166.length) {
            // goto LABEL_137;
        }
        if (5 < 0) {
            // goto LABEL_137;
        }
        v103 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v103 + 5);
        ReleasePrimitiveArrayCritical(v166, v103, 2);
        v166 = ((int)v167) << 16;
        if ((((6 >= v166.length) || (6 < 0)) || (v105 = GetPrimitiveArrayCritical(v166, 0), v167 = *(v105 + 6), ReleasePrimitiveArrayCritical(v166, v105, 2), , v166 = (int)(((int)v167) << 8), , , 7 >= v166.length)) || (7 < 0)) {
            // label LABEL_137:
            // goto LABEL_215;
        }
        v107 = GetPrimitiveArrayCritical(v166, 0);
        v167 = *(v107 + 7);
        ReleasePrimitiveArrayCritical(v166, v107, 2);
        v167 = (int)v167;
        v166 = (int)v167;
        v166 = Long.valueOf(v166);
        if (CFE.i == 0) {
            // goto LABEL_214;
        }
        v166 = CFE.i.putIfAbsent(v9);
        if (v166 == 0) {
        }
        // label LABEL_13:
        v17 = v166 instanceof Long;
        if (v17 == 0) {
            // label LABEL_139:
            // goto LABEL_215;
        }
        if (v166 != 0) {
            v166 = v166.longValue();
            return 0L;
        }
        // goto LABEL_214;
    }

    // native EA: 0x46ef3732a5e0  ((IJJIJ)J)
    // lift confidence: low
    private static long a(int arg0, long arg1, long arg2, int arg3, long arg4) {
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

    // native EA: 0x46ef3732a6b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J)
    // lift confidence: low
    private static long b(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
            byte v10;
            byte v16;
            long v31;
            long v36;
            long v54;
            long v56;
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
            return 0L;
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
        v73 = CFE.b(v73);
        v31 = new Class[5];
        v36 = env;
        NativeSupport.raw(a1, v31, 0, Integer.TYPE);
        v31[1] = Long.TYPE;
        v31[2] = Long.TYPE;
        v31[3] = Integer.TYPE;
        v31[4] = Long.TYPE;
        v70 = (int)(((int)(v31 >>> 32)) >>> 32);
        v54 = MethodType.methodType();
        v70 = 6;
        v74 = MethodHandleNatives.linkMethodHandleConstant();
        v76 = 3;
        v56 = new Object[(int)v76];
        if (v56 != 0) {
            v56[0] = Integer.valueOf(v73);
            v56[1] = Long.valueOf(v73);
            v56[2] = Long.valueOf(v73);
            v74 = Object.insertArguments(v74);
            arg1.setTarget(v74);
            return 0L;
            // goto LABEL_55;
        }
    }

    // native EA: 0x46ef3732b2b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (CFE.class == 0) {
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
        if (((int)(NativeSupport.raw(90689, v100))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v63 = NativeSupport.newString(&0x460043002F0061);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 90689, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(90690, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 90690, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(90691, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 90691, v86);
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

    // native EA: 0x46ef3732c520  ((JJ)I)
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
        if (CFE.class == 0) {
            // goto LABEL_138;
        }
        if (CFE.n == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CFE.n == 0) {
            // goto LABEL_135;
        }
        if (v6 >= CFE.n.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (CFE.n[0] != 0) {
            // goto LABEL_7;
        }
        if (CFE.class == 0) {
            // goto LABEL_138;
        }
        if (CFE.m == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CFE.m == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= CFE.m.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((CFE.m[0] != 0) && ((CFE.m[0] instanceof String) != 0)) {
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
                    v62 = ((-17) + ((v5 >> 35) & 0x7F)) + ((((-17) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = CFE.m[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (CFE.m[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = CFE.m[0].toCharArray();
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
                        if (CFE.class == 0) {
                            break;
                        }
                        if (CFE.n == 0) {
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
                        if (CFE.n == 0) {
                            // goto LABEL_135;
                        }
                        CFE.n[(int)v6] = v50;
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

    // native EA: 0x46ef3732d3e0  (()V)
    // lift confidence: low
    private static void a() {
        // assembly fallback; JNI calls observed: ExceptionCheck x197, GetStaticObjectField x13, NewGlobalRef x89, NewString x89, SetObjectArrayElement x95, ThrowNew x7
        return;
    }

    // native EA: 0x46ef37336680  ((JJ)Ljava/lang/Class;)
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

        v53 = CFE.a(arg0);
        v54 = v53;
        if (CFE.m == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= CFE.m.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((CFE.m[0] == 0) || (v15 = CFE.m[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((CFE.m[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (CFE.class == 0) {
            // goto LABEL_41;
        }
        if (CFE.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (CFE.n == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, CFE.class, CFE.n);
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
        if (CFE.class == 0) {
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
        if (CFE.class == 0) {
            // goto LABEL_41;
        }
        if (CFE.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, CFE.class, CFE.m);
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

    // native EA: 0x46ef37336e60  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef373372e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (CFE.class == 0) {
            // goto LABEL_4;
        }
        if (CFE.a == 0) {
            // goto LABEL_4;
        }
        v30 = CFE.a(arg0);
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
                if (CFE.class == 0) {
                    // goto LABEL_4;
                }
                if (CFE.b == 0) {
                    // goto LABEL_4;
                }
                v30 = CFE.b(v30);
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

    // native EA: 0x46ef373376c0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (CFE.class == 0) {
            // goto LABEL_4;
        }
        if (CFE.a == 0) {
            // goto LABEL_4;
        }
        v150 = CFE.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CFE.m == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (CFE.m == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= CFE.m.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (CFE.m[0] != 0) {
            v16 = CFE.m[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (CFE.n == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (CFE.n == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < CFE.n.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (CFE.n[0] != 0) {
                        v150 = CFE.n[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (CFE.n[0] != 0) {
                            v150 = CFE.n[0].substring(v151);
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
                            if (CFE.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CFE.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = CFE.b(v150);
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
                            if (CFE.n[0] != 0) {
                                v150 = CFE.n[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (CFE.n[0] != 0) {
                                    v150 = CFE.n[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (CFE.n[0] != 0) {
                                        v150 = CFE.n[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = CFE.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (CFE.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = CFE.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (CFE.m == 0) {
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
                                                if (CFE.m == 0) {
                                                    // goto LABEL_182;
                                                }
                                                CFE.m[(int)v151] = v124;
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
                                                        if (CFE.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (CFE.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = CFE.b(v150);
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
                                            if (CFE.n[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CFE.n[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(90718, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 90718, v94);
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
                                                if (((int)(NativeSupport.raw(90721, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 90721, v148);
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
                                            if (CFE.n[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CFE.n[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = CFE.n[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (CFE.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (CFE.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = CFE.b(&0x7300F50D81948);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = CFE.n[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (CFE.class == 0) {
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
        v108 = CFE.m[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (CFE.m[0] == 0) {
            // goto LABEL_182;
        }
        v150 = CFE.m[0].getKey();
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

    // native EA: 0x46ef373396a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef37339e20  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (CFE.class == 0) {
            // goto LABEL_4;
        }
        if (CFE.a == 0) {
            // goto LABEL_4;
        }
        v37 = CFE.a(arg0);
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
                if (CFE.class == 0) {
                    // goto LABEL_4;
                }
                if (CFE.b == 0) {
                    // goto LABEL_4;
                }
                v37 = CFE.b(v37);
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

    // native EA: 0x46ef3733a280  ((JJ)Ljava/lang/reflect/Method;)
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

        if (CFE.class == 0) {
            // goto LABEL_4;
        }
        if (CFE.a == 0) {
            // goto LABEL_4;
        }
        v315 = CFE.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CFE.m == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (CFE.m == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= CFE.m.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((CFE.m[0] == 0) || (v16 = CFE.m[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = CFE.m[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (CFE.m[0] != 0) {
                v315 = CFE.m[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.n == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.n == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.n.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.n[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.n[0].substring(v316);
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
        if (CFE.class == 0) {
            // goto LABEL_4;
        }
        if (CFE.b == 0) {
            // goto LABEL_4;
        }
        v315 = CFE.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.n[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.n[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.n[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.n[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.n[0].substring(v316);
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
                if (CFE.class == 0) {
                    // goto LABEL_4;
                }
                if (CFE.b == 0) {
                    // goto LABEL_4;
                }
                v315 = CFE.b(v315);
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
        if (CFE.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (CFE.a == 0) {
                // goto LABEL_4;
            }
            v315 = CFE.a(&AbstractMap.SimpleImmutableEntry.n[0]);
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
            if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.n[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(90741, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 90741, v105);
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
            if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.n[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = CFE.b(&0x7300F50D81948);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.n[0].getInterfaces();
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
                            if (CFE.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CFE.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = CFE.b(v315);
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
                        if (CFE.m == 0) {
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
                        if (CFE.m == 0) {
                            // goto LABEL_289;
                        }
                        CFE.m[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(90744, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 90744, v172);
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
                        if (((int)(NativeSupport.raw(90746, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 90746, v197);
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
                        if (CFE.m[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CFE.m[0].getName();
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
                        if (CFE.m[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CFE.m[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.n[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.n[0][0];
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
                                if (((int)(NativeSupport.raw(90749, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 90749, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.n[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.n[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.n[0].toString();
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
                        if (CFE.class == 0) {
                            // goto LABEL_4;
                        }
                        if (CFE.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = CFE.b(&0x7300F50D81948);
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
            if (CFE.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.m == 0) {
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
        if (Class.m == 0) {
            // goto LABEL_289;
        }
        Class.m[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3733d7a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 212) {
            if ((((int)v138) != 83) && (((int)v138) != 98)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 250) || (((int)v138) == 213)) {
            // label LABEL_11:
            if (CFE.class == 0) {
                // goto LABEL_22;
            }
            if (CFE.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (CFE.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, CFE.class, CFE.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (CFE.m == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, CFE.class, CFE.m);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (CFE.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, CFE.class, CFE.a, arg4);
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
                        case 250:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 98:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 83:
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
        if (CFE.class == 0) {
            // goto LABEL_22;
        }
        if (CFE.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, CFE.class, CFE.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (CFE.m == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, CFE.class, CFE.m);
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
        if (CFE.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, CFE.class, CFE.a, arg4);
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
                                if (v138 == 194) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 119) {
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
        if (((int)(NativeSupport.raw(90764, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 90764, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(90766, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 90766, v110);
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
        if (((int)(NativeSupport.raw(90768, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 90768, v113);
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

    // native EA: 0x46ef3733f5c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = CFE.a(arg0);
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

    // native EA: 0x46ef3733fc40  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_61:
            return null;
        }
        super.<init>(arg2);
        if (CFE.class == 0) {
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
        if (CFE.class == 0) {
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
        if (((int)(NativeSupport.raw(90776, v93))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v58 = NativeSupport.newString(&0x460043002F0061);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 90776, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(90778, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 90778, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(90779, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 90779, v79);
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
            super.<init>(v86, CFE.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef37340e00  (()V)
    // lift confidence: low
    private static void _8e47fecbf2e1db1b45938fc6cb63ce23() {
            long v14;
            long v24;
            long v29;
            long v30;
            long v34;
            long v37;
            long v42;
            long v43;
            long v47;
            long v52;
            long v56;
            int v60;
            long v64;
            long v66;
            long v73;
            long v79;
            long v85;
            long v88;
            long v90;
            long v96;
            long v97;
            long v99;
            long v101;
            long v103;
            long v110;
            long v118;
            long v125;
            long v128;
            long v130;
            long v136;
            long v137;
            long v139;
            int v141;
            int v144;
            long v151;
            long v156;
            long v157;
            long v159;
            long v160;
            long v161;
            long v163;
            int v174;
            long v181;
            long v186;
            long v187;
            long v189;
            long v194;
            long v195;
            long v197;
            long v201;
            long v204;
            int v205;
            int v206;
            long v211;
            int v213;
            long v221;
            long v226;
            long v228;
            long v229;
            long v231;
            long v243;
            long v244;
            long v246;
            long v250;
            long v252;
            long v254;
            long v256;
            long v258;
            long v260;
            long v262;
            long v264;
            long v266;
            int v278;
            int v280;
            int v282;
            long v284;
            int v285;
            long v287;
            int v288;
            long v290;
            int v291;
            long v293;
            int v294;
            int v296;
            int v300;
            long v301;
            int v302;
            long v303;
            int v304;
            long v305;
            int v306;
            long v307;
            int v308;
            long v309;
            int v310;
            long v311;
            int v312;
            long v313;
            int v314;
            long v315;
            int v316;
            long v324;
            int v329;
            long v330;
            long v332;
            long v334;
            long v335;
            long v337;
            long v340;
            long v342;
            long v344;
            long v346;
            long v348;
            long v350;
            long v352;
            long v354;
            int v358;
            int v360;
            long v366;
            long v373;
            long v378;
            long v379;
            long v381;
            long v386;
            long v387;
            long v389;
            long v393;
            long v396;
            int v397;
            int v409;
            int v410;
            long v422;
            long v427;
            long v429;
            long v430;
            long v432;
            int v441;
            int v442;
            long v445;
            long v446;
            long v448;
            long v452;
            long v454;
            long v456;
            long v458;
            long v460;
            long v462;
            long v464;
            long v466;
            long v468;
            int v472;
            int v474;
            long v476;
            int v477;
            long v479;
            int v480;
            long v482;
            int v483;
            long v485;
            int v486;
            int v488;
            int v492;
            long v493;
            int v494;
            long v495;
            int v496;
            long v497;
            int v498;
            long v499;
            int v500;
            long v501;
            int v502;
            long v503;
            int v504;
            long v505;
            int v506;
            long v507;
            int v519;
            int v529;
            long v538;
            long v544;
            long v546;
            long v553;
            long v561;
            long v571;
            long v573;
            long v579;
            long v581;
            long v585;
            long v589;
            long v593;
            long v604;
            long v605;
            long v606;
            long v607;
            long v610;
            long v611;
            long v612;
            long v614;
            long v615;
            long v616;
            long v617;
            long v618;
            long v641;
            long v642;
            long v645;
            long v646;
            long v647;
            long v648;
            long v649;
            long v650;
            long v651;
            long v652;
            long v653;
            long v654;
            long v655;
            long v656;
            long v657;
            long v658;
            int v729;
            int v748;
            int v751;
            Object[] v752 = new Object[2];
            Object[] v754 = new Object[2];
            Object[] v756 = new Object[2];
            Object[] v758 = new Object[2];
            Object[] v760 = new Object[4];
            Object[] v762 = new Object[4];
            Object[] v764 = new Object[4];
            Object[] v765 = new Object[4];
            Object[] v766 = new Object[4];
            Object[] v767 = new Object[6];
            Object[] v768 = new Object[19];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v604 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v604 == 0) {
            // goto LABEL_595;
        }
        v604 = v604.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Eh == 0) {
            // goto LABEL_4;
        }
        v604 = odd.Eh(v604);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CFE.class == 0) {
            // goto LABEL_4;
        }
        if (CFE.a == 0) {
            // goto LABEL_4;
        }
        CFE.a = v604;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = CFE.a ^ 0x701A84884D3B;
        v604 = (int)(((CFE.a ^ 0x701A84884D3B) >> 32) >>> 32);
        v604 = 89;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v604 = new Object[(int)v604];
        if (v604 == 0) {
            // goto LABEL_4;
        }
        if (CFE.m == 0) {
            // goto LABEL_4;
        }
        CFE.m = v604;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v604 = 89;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v604 = new String[(int)v604];
        if (v604 == 0) {
            // goto LABEL_4;
        }
        if (CFE.n == 0) {
            // goto LABEL_4;
        }
        CFE.n = v604;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CFE.a == 0) {
            // goto LABEL_4;
        }
        CFE.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(90796, v618))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v64 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v66 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v66[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v66[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v66[2] = MethodType.class;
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
            v617 = v64.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v79 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v85 = GetStaticObjectField(Long.class);
            v79[0] = v85;
            v79[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v88 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v90 = new Object[3];
            v90[0] = v64;
            v90[1] = "\u00c2";
            v90[2] = v88;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v618 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v618 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v96 = NewGlobalRef(v618);
            v618 = sub_46EF4360ED20(env, 90796, v96);
        }
        v24 = new Object[2];
        v29 = Long.valueOf();
        v24[0] = v29;
        v30 = Long.valueOf();
        v24[1] = v30;
        v34 = InternalUtil.invokeSpread();
        if (v34 == 0) {
            // goto LABEL_51;
        }
        v604 = 5;
        if (AY.class == 0) {
            // goto LABEL_4;
        }
        v604 = new AY[(int)v604];
        if (v604 == 0) {
            // goto LABEL_4;
        }
        v606.m256i_i64[0] = v14;
        if (((int)(NativeSupport.raw(90797, v618))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v101 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v103 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v103[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v103[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v103[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v110 = MethodType.methodType();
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
            v101.findStatic();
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
            v118 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v118[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v125 = GetStaticObjectField(Long.class);
            v118[1] = v125;
            v118[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v128 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v130 = new Object[3];
            v130[0] = v101;
            v130[1] = "\u00c2";
            v130[2] = v128;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v618 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v618 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v136 = NewGlobalRef(v618);
            v618 = sub_46EF4360ED20(env, 90797, v136);
        }
        v37 = new Object[3];
        v37[0] = v604;
        v42 = Long.valueOf();
        v37[1] = v42;
        v43 = Long.valueOf();
        v37[2] = v43;
        InternalUtil.invokeSpread();
        // label LABEL_51:
        if (((int)(NativeSupport.raw(90798, v658))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v97 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v658 = v97.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v99 = NewGlobalRef(v658);
            v47 = sub_46EF4360ED20(env, 90798, v99);
        }
        v604 = Cipher.getInstance(v47);
        v605 = (int)(((int)(v604 >>> 32)) >>> 32);
        v605 = 2;
        if (((int)(NativeSupport.raw(90799, v657))) != 0) {
        } else {
            __rdtsc();
            v137 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v657 = v137.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v139 = NewGlobalRef(v657);
            v52 = sub_46EF4360ED20(env, 90799, v139);
        }
        v606.m256i_i64[0] = v52;
        v606.m256i_i64[0] = SecretKeyFactory.getInstance(v606);
        v606.m256i_i32[2] = 8;
        v56 = new byte[8];
        v606.m256i_i64[1] = v56;
        if (v56 != 0) {
            v606.m256i_i64[2] = v56;
            v606.m256i_i32[6] = 0;
            v617 = HIBYTE(CFE.a);
            v642 = SHIBYTE(CFE.a);
            v607 = (int)(SHIBYTE(CFE.a));
            if ((v606.m256i_i32[6] >= v56.length) || (v606.m256i_i32[6] < 0)) {
                // label LABEL_537:
                // goto LABEL_596;
            }
            NativeSupport.setByteArrayRegion(v56, v606.m256i_u32[6], 1, v607);
            while (1) {
                v606.m256i_i64[2] = v606.m256i_i64[1];
                v606.m256i_i32[6] = 1;
                v607 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v606.m256i_i64[1] == 0) {
                    break;
                }
                v144 = v606.m256i_i64[1].length;
                if ((v606.m256i_i32[6] >= v144) || (v606.m256i_i32[6] < 0)) {
                    // goto LABEL_537;
                }
                NativeSupport.setByteArrayRegion(v606.m256i_i64[1], v606.m256i_u32[6], 1, v607);
                if (0 >= 0xFF) {
                    v751 = *v606.m256i_i8;
                    *v606.m256i_i8 = v751;
                } else {
                    v141 = 0 + 1;
                }
                v606.m256i_i32[4] = ++v60;
                v606.m256i_i32[6] = 8;
                if (8 == 64) {
                    v606.m256i_i64[2] = new DESKeySpec();
                    if (v606.m256i_i64[2] != 0) {
                        *(v606.m256i_u64[2]) = *(v606.m256i_u64[1]);
                        v606.m256i_i64[1] = v606.m256i_i64[3];
                        v606.m256i_i64[2] = v606.m256i_i64[3];
                        v606.m256i_i64[3] = v606.m256i_i64[2];
                        if (v606.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v606.m256i_u64[3]);
                        if (v606.m256i_i64[0] == 0) {
                            break;
                        }
                        v606.m256i_i64[0] = v606.m256i_i64[0].generateSecret(v606.m256i_u64[1]);
                        v151 = new IvParameterSpec();
                        v606.m256i_i64[1] = v151;
                        if (v151 != 0) {
                            v606.m256i_i64[2] = v151;
                            v606.m256i_i32[6] = 8;
                            v606.m256i_i64[3] = new byte[8];
                            if (v606.m256i_i64[3] != 0) {
                                if (v606.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v606.m256i_u64[3]);
                                if (v604 == 0) {
                                    break;
                                }
                                v604.init(v605);
                                if (((int)(NativeSupport.raw(90800, v656))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v157 = NativeSupport.newString(stack);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v656 = v157.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v159 = NewGlobalRef(v656);
                                    v156 = sub_46EF4360ED20(env, 90800, v159);
                                }
                                v605 = -1;
                                if (((int)(NativeSupport.raw(90801, v655))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v161 = NativeSupport.newString(stack);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v655 = v161.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v163 = NewGlobalRef(v655);
                                    v160 = sub_46EF4360ED20(env, 90801, v163);
                                }
                                v606.m256i_i64[0] = v160;
                                if (v156 == 0) {
                                    break;
                                }
                                v605 = v156.getBytes(v606);
                                v606.m256i_i64[0] = v605;
                                if (v604 == 0) {
                                    break;
                                }
                                v605 = v604.doFinal(v606);
                                v605 = CFE.a(v605);
                                if (v605 == 0) {
                                    break;
                                }
                                v605 = v605.intern();
                                if (v141 == 255) {
                                } else {
                                    v174 = v141 + 1;
                                }
                                CFE.b = v605;
                                v181 = new HashMap();
                                if (v181 != 0) {
                                    v606.m256i_i32[0] = 13;
                                    if (v181 == 0) {
                                        break;
                                    }
                                    super.<init>(v606);
                                    CFE.g = v181;
                                    if (((int)(NativeSupport.raw(90803, v654))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v187 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v654 = v187.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v189 = NewGlobalRef(v654);
                                        v186 = sub_46EF4360ED20(env, 90803, v189);
                                    }
                                    if (Cipher.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (Cipher.getInstance == 0) {
                                        // goto LABEL_4;
                                    }
                                    v604 = Cipher.getInstance(v186);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v605 = (int)(((int)(v604 >>> 32)) >>> 32);
                                    v605 = 2;
                                    if (((int)(NativeSupport.raw(90806, v653))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v195 = NativeSupport.newString(&4522052);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v653 = v195.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v197 = NewGlobalRef(v653);
                                        v194 = sub_46EF4360ED20(env, 90806, v197);
                                    }
                                    v606.m256i_i64[0] = v194;
                                    if (SecretKeyFactory.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (SecretKeyFactory.getInstance == 0) {
                                        // goto LABEL_4;
                                    }
                                    v606.m256i_i64[0] = SecretKeyFactory.getInstance(v606);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v606.m256i_i32[2] = 8;
                                    v201 = new byte[8];
                                    v606.m256i_i64[1] = v201;
                                    if (v201 == 0) {
                                        // goto LABEL_4;
                                    }
                                    v606.m256i_i64[2] = v201;
                                    v606.m256i_i32[6] = 0;
                                    v607 = __PAIR64__((int)(v617 >>> 32), v642);
                                    if ((v606.m256i_i32[6] >= v201.length) || (v606.m256i_i32[6] < 0)) {
                                        // goto LABEL_537;
                                    }
                                    NativeSupport.setByteArrayRegion(v201, v606.m256i_u32[6], 1, v607);
                                    while (1) {
                                        v606.m256i_i64[2] = v606.m256i_i64[1];
                                        v610 = 1;
                                        v606.m256i_i32[6] = 1;
                                        v211 = ((long)(v14 << 8)) >> 56;
                                        v607 = (int)(((int)(v211 >>> 32)) >>> 32);
                                        v607 = (byte)v211;
                                        if (v606.m256i_i64[1] == 0) {
                                            // goto LABEL_595;
                                        }
                                        v213 = v606.m256i_i64[1].length;
                                        if ((v606.m256i_i32[6] >= v213) || (v606.m256i_i32[6] < 0)) {
                                            // goto LABEL_537;
                                        }
                                        NativeSupport.setByteArrayRegion(v606.m256i_i64[1], v606.m256i_u32[6], 1, v607);
                                        if (v174 >= 0xFF) {
                                            v748 = *v606.m256i_i8;
                                            *v606.m256i_i8 = v748;
                                        } else {
                                            ++v206;
                                        }
                                        v205 = v610 + 1;
                                        v606.m256i_i32[4] = v610 + 1;
                                        v606.m256i_i32[6] = 8;
                                        v204 = 8 + 8;
                                        v610 = 0;
                                        if (v204 == 64) {
                                            if (DESKeySpec.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v606.m256i_i64[2] = new DESKeySpec();
                                            if (v606.m256i_i64[2] == 0) {
                                                // goto LABEL_4;
                                            }
                                            *(v606.m256i_u64[2]) = *(v606.m256i_u64[1]);
                                            v606.m256i_i64[1] = v606.m256i_i64[3];
                                            v606.m256i_i64[2] = v606.m256i_i64[3];
                                            v606.m256i_i64[3] = v606.m256i_i64[2];
                                            if (self. >= init>) {
                                                // goto LABEL_4;
                                            }
                                            if (v606.m256i_i64[2] == 0) {
                                                // goto LABEL_595;
                                            }
                                            super.<init>(v606.m256i_u64[3]);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (SecretKeyFactory.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.generateSecret == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (v606.m256i_i64[0] == 0) {
                                                // goto LABEL_595;
                                            }
                                            v606.m256i_i64[0] = v606.m256i_i64[0].generateSecret(v606.m256i_u64[1]);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (IvParameterSpec.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v221 = new IvParameterSpec();
                                            v606.m256i_i64[1] = v221;
                                            if (v221 == 0) {
                                                // goto LABEL_4;
                                            }
                                            v606.m256i_i64[2] = v221;
                                            v606.m256i_i32[6] = 8;
                                            v606.m256i_i64[3] = new byte[8];
                                            if (v606.m256i_i64[3] == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (IvParameterSpec.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self. >= init>) {
                                                // goto LABEL_4;
                                            }
                                            if (v606.m256i_i64[2] == 0) {
                                                // goto LABEL_595;
                                            }
                                            super.<init>(v606.m256i_u64[3]);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (Cipher.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.init == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (v604 == 0) {
                                                // goto LABEL_595;
                                            }
                                            v604.init(v605);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v604 = 7;
                                            v226 = new long[7];
                                            if (v226 == 0) {
                                                // goto LABEL_4;
                                            }
                                            v604 = 0;
                                            if (((int)(NativeSupport.raw(90807, v652))) != 0) {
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
                                                v229 = NativeSupport.newString(stack);
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.intern == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v652 = v229.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v231 = NewGlobalRef(v652);
                                                v228 = sub_46EF4360ED20(env, 90807, v231);
                                            }
                                            v604 = sub_46EF4360F510(env, v228);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v605 = 0;
                                            v606.m256i_i32[0] = 8;
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            // label LABEL_255:
                                            v611 = v604;
                                            v612 = 8;
                                            if (self.substring == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (v228 == 0) {
                                                // goto LABEL_595;
                                            }
                                            v604 = v228.substring(v605);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(90809, v651))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v244 = NativeSupport.newString(stack);
                                                if (self.intern == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v651 = v244.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v246 = NewGlobalRef(v651);
                                                v243 = sub_46EF4360ED20(env, 90809, v246);
                                            }
                                            if (self.getBytes == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (v604 != 0) {
                                                v604 = v604.getBytes(v243);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v605 = 0;
                                                v606.m256i_i64[0] = v604;
                                                v606.m256i_i32[2] = 0;
                                                if (v604 != 0) {
                                                    if ((v606.m256i_i32[2] < v604.length) && (v606.m256i_i32[2] >= 0)) {
                                                        v250 = GetPrimitiveArrayCritical(v604, 0);
                                                        v606.m256i_i32[0] = *(v250 + v606.m256i_i32[2]);
                                                        ReleasePrimitiveArrayCritical(v604, v250, 2);
                                                        v606.m256i_i64[0] = ((long)v606.m256i_u32[0]) << 56;
                                                        v606.m256i_i64[1] = v604;
                                                        v606.m256i_i32[4] = 1;
                                                        if ((v606.m256i_i32[4] < v604.length) && (v606.m256i_i32[4] >= 0)) {
                                                            v252 = GetPrimitiveArrayCritical(v604, 0);
                                                            v606.m256i_i32[2] = *(v252 + v606.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v604, v252, 2);
                                                            v606.m256i_i64[2] = 2;
                                                            v606.m256i_i64[0] = ((long)v606.m256i_u8[8]) << 48;
                                                            v606.m256i_i64[1] = v604;
                                                            if ((v606.m256i_i32[4] < v604.length) && (v606.m256i_i32[4] >= 0)) {
                                                                v254 = GetPrimitiveArrayCritical(v604, 0);
                                                                v606.m256i_i32[2] = *(v254 + v606.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v604, v254, 2);
                                                                v606.m256i_i64[2] = 3;
                                                                v606.m256i_i64[0] = ((long)v606.m256i_u8[8]) << 40;
                                                                v606.m256i_i64[1] = v604;
                                                                if ((v606.m256i_i32[4] < v604.length) && (v606.m256i_i32[4] >= 0)) {
                                                                    v256 = GetPrimitiveArrayCritical(v604, 0);
                                                                    v606.m256i_i32[2] = *(v256 + v606.m256i_i32[4]);
                                                                    ReleasePrimitiveArrayCritical(v604, v256, 2);
                                                                    v606.m256i_i64[2] = 4;
                                                                    v606.m256i_i64[0] = ((long)v606.m256i_u8[8]) << 32;
                                                                    v606.m256i_i64[1] = v604;
                                                                    if ((v606.m256i_i32[4] < v604.length) && (v606.m256i_i32[4] >= 0)) {
                                                                        v258 = GetPrimitiveArrayCritical(v604, 0);
                                                                        v606.m256i_i32[2] = *(v258 + v606.m256i_i32[4]);
                                                                        ReleasePrimitiveArrayCritical(v604, v258, 2);
                                                                        v606.m256i_i64[2] = 5;
                                                                        v606.m256i_i64[0] = (int)(v606.m256i_i32[2] << 24);
                                                                        v606.m256i_i64[1] = v604;
                                                                        if ((v606.m256i_i32[4] < v604.length) && (v606.m256i_i32[4] >= 0)) {
                                                                            v260 = GetPrimitiveArrayCritical(v604, 0);
                                                                            v606.m256i_i32[2] = *(v260 + v606.m256i_i32[4]);
                                                                            ReleasePrimitiveArrayCritical(v604, v260, 2);
                                                                            v606.m256i_i64[2] = 6;
                                                                            v606.m256i_i64[0] = v606.m256i_u8[8] << 16;
                                                                            v606.m256i_i64[1] = v604;
                                                                            if ((v606.m256i_i32[4] < v604.length) && (v606.m256i_i32[4] >= 0)) {
                                                                                v262 = GetPrimitiveArrayCritical(v604, 0);
                                                                                v606.m256i_i32[2] = *(v262 + v606.m256i_i32[4]);
                                                                                ReleasePrimitiveArrayCritical(v604, v262, 2);
                                                                                v606.m256i_i64[2] = 7;
                                                                                v606.m256i_i64[0] = (int)(v606.m256i_i16[4] << 8);
                                                                                v606.m256i_i64[1] = v604;
                                                                                if ((v606.m256i_i32[4] < v604.length) && (v606.m256i_i32[4] >= 0)) {
                                                                                    v264 = GetPrimitiveArrayCritical(v604, 0);
                                                                                    v606.m256i_i32[2] = *(v264 + v606.m256i_i32[4]);
                                                                                    ReleasePrimitiveArrayCritical(v604, v264, 2);
                                                                                    v606.m256i_i64[0] = v606.m256i_u8[8];
                                                                                    v606.m256i_i64[1] = 0xFFFFFFFF;
                                                                                    *(v606.m256i_u64[1]) = *v606.m256i_i8;
                                                                                    v606.m256i_i64[0] = v606.m256i_i64[2];
                                                                                    v606.m256i_i32[2] = 8;
                                                                                    v266 = new byte[8];
                                                                                    v606.m256i_i64[1] = v266;
                                                                                    if (v266 == 0) {
                                                                                        // goto LABEL_4;
                                                                                    }
                                                                                    v641 = 0 + 1;
                                                                                    while (1) {
                                                                                        v614 = v612;
                                                                                        v615 = v611;
                                                                                        v616 = v610;
                                                                                        v606.m256i_i64[2] = v266;
                                                                                        v606.m256i_i32[6] = 0;
                                                                                        v607 = (int)(SHIBYTE(v606.m256i_i64[1]));
                                                                                        v278 = jni_558(env);
                                                                                        if (v606.m256i_i32[6] >= v278) {
                                                                                            break;
                                                                                        }
                                                                                        if (v606.m256i_i32[6] < 0) {
                                                                                            break;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v266, v606.m256i_u32[6], 1, v607);
                                                                                        v606.m256i_i64[2] = v606.m256i_i64[1];
                                                                                        v606.m256i_i32[6] = 1;
                                                                                        v607 = (int)(SBYTE6(v606.m256i_i64[1]));
                                                                                        v280 = v606.m256i_i64[1].length;
                                                                                        if (v606.m256i_i32[6] >= v280) {
                                                                                            break;
                                                                                        }
                                                                                        if (v606.m256i_i32[6] < 0) {
                                                                                            break;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v606.m256i_i64[1], v606.m256i_u32[6], 1, v607);
                                                                                        v606.m256i_i64[2] = v606.m256i_i64[1];
                                                                                        v606.m256i_i32[6] = 2;
                                                                                        v607 = (int)(SBYTE5(v606.m256i_i64[1]));
                                                                                        v282 = v606.m256i_i64[1].length;
                                                                                        if (v606.m256i_i32[6] >= v282) {
                                                                                            break;
                                                                                        }
                                                                                        if (v606.m256i_i32[6] < 0) {
                                                                                            break;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v606.m256i_i64[1], v606.m256i_u32[6], 1, v607);
                                                                                        v606.m256i_i64[2] = v606.m256i_i64[1];
                                                                                        v606.m256i_i32[6] = 3;
                                                                                        v284 = (int)(v606.m256i_i64[1] >>> 32);
                                                                                        v284 = SBYTE4(v606.m256i_i64[1]);
                                                                                        v285 = v606.m256i_i64[1].length;
                                                                                        if (v606.m256i_i32[6] >= v285) {
                                                                                            break;
                                                                                        }
                                                                                        if (v606.m256i_i32[6] < 0) {
                                                                                            break;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v606.m256i_i64[1], v606.m256i_u32[6], 1, v284);
                                                                                        v606.m256i_i64[2] = v606.m256i_i64[1];
                                                                                        v606.m256i_i32[6] = 4;
                                                                                        v287 = v606.m256i_i64[1] >> 24;
                                                                                        v287 = SBYTE3(v606.m256i_i64[1]);
                                                                                        v288 = v606.m256i_i64[1].length;
                                                                                        if (v606.m256i_i32[6] >= v288) {
                                                                                            break;
                                                                                        }
                                                                                        if (v606.m256i_i32[6] < 0) {
                                                                                            break;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v606.m256i_i64[1], v606.m256i_u32[6], 1, v287);
                                                                                        v606.m256i_i64[2] = v606.m256i_i64[1];
                                                                                        v606.m256i_i32[6] = 5;
                                                                                        v290 = v606.m256i_i64[1] >> 16;
                                                                                        v290 = SBYTE2(v606.m256i_i64[1]);
                                                                                        v291 = v606.m256i_i64[1].length;
                                                                                        if (v606.m256i_i32[6] >= v291) {
                                                                                            break;
                                                                                        }
                                                                                        if (v606.m256i_i32[6] < 0) {
                                                                                            break;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v606.m256i_i64[1], v606.m256i_u32[6], 1, v290);
                                                                                        v606.m256i_i64[2] = v606.m256i_i64[1];
                                                                                        v606.m256i_i32[6] = 6;
                                                                                        v293 = v606.m256i_i64[1] >> 8;
                                                                                        v293 = SBYTE1(v606.m256i_i64[1]);
                                                                                        v294 = v606.m256i_i64[1].length;
                                                                                        if (v606.m256i_i32[6] >= v294) {
                                                                                            break;
                                                                                        }
                                                                                        if (v606.m256i_i32[6] < 0) {
                                                                                            break;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v606.m256i_i64[1], v606.m256i_u32[6], 1, v293);
                                                                                        v606.m256i_i64[2] = v606.m256i_i64[1];
                                                                                        v606.m256i_i32[6] = 7;
                                                                                        v607 = (int)(((int)(v606.m256i_i64[1] >>> 32)) >>> 32);
                                                                                        v607 = (byte)v606.m256i_i64[1];
                                                                                        v296 = v606.m256i_i64[1].length;
                                                                                        if ((v606.m256i_i32[6] >= v296) || (v606.m256i_i32[6] < 0)) {
                                                                                            break;
                                                                                        }
                                                                                        NativeSupport.setByteArrayRegion(v606.m256i_i64[1], v606.m256i_u32[6], 1, v607);
                                                                                        v606.m256i_i64[1] = v604;
                                                                                        v606.m256i_i64[2] = v606.m256i_i64[1];
                                                                                        if (Cipher.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (self.doFinal == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v606.m256i_i64[1] == 0) {
                                                                                            // goto LABEL_595;
                                                                                        }
                                                                                        v606.m256i_i64[1] = v606.m256i_i64[1].doFinal(v606.m256i_u64[2]);
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v606.m256i_i32[4] = 0;
                                                                                        if (v606.m256i_i64[1] == 0) {
                                                                                            // goto LABEL_595;
                                                                                        }
                                                                                        v300 = v606.m256i_i64[1].length;
                                                                                        if (v606.m256i_i32[4] >= v300) {
                                                                                            break;
                                                                                        }
                                                                                        if (v606.m256i_i32[4] < 0) {
                                                                                            break;
                                                                                        }
                                                                                        v301 = GetPrimitiveArrayCritical(v606.m256i_i64[1], 0);
                                                                                        v606.m256i_i32[2] = *(v301 + v606.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v606.m256i_i64[1], v301, 2);
                                                                                        v606.m256i_i64[1] = ((long)v606.m256i_u32[2]) << 56;
                                                                                        v606.m256i_i64[2] = v606.m256i_i64[1];
                                                                                        v606.m256i_i32[6] = 1;
                                                                                        v302 = v606.m256i_i64[1].length;
                                                                                        if (v606.m256i_i32[6] >= v302) {
                                                                                            break;
                                                                                        }
                                                                                        if (v606.m256i_i32[6] < 0) {
                                                                                            break;
                                                                                        }
                                                                                        v303 = GetPrimitiveArrayCritical(v606.m256i_i64[1], 0);
                                                                                        v606.m256i_i32[4] = *(v303 + v606.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v606.m256i_i64[1], v303, 2);
                                                                                        v606.m256i_i64[3] = 2;
                                                                                        v606.m256i_i64[1] = ((long)v606.m256i_u8[16]) << 48;
                                                                                        v606.m256i_i64[2] = v606.m256i_i64[1];
                                                                                        v304 = v606.m256i_i64[1].length;
                                                                                        if (v606.m256i_i32[6] >= v304) {
                                                                                            break;
                                                                                        }
                                                                                        if (v606.m256i_i32[6] < 0) {
                                                                                            break;
                                                                                        }
                                                                                        v305 = GetPrimitiveArrayCritical(v606.m256i_i64[1], 0);
                                                                                        v606.m256i_i32[4] = *(v305 + v606.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v606.m256i_i64[1], v305, 2);
                                                                                        v606.m256i_i64[3] = 3;
                                                                                        v606.m256i_i64[1] = ((long)v606.m256i_u8[16]) << 40;
                                                                                        v606.m256i_i64[2] = v606.m256i_i64[1];
                                                                                        v306 = v606.m256i_i64[1].length;
                                                                                        if (v606.m256i_i32[6] >= v306) {
                                                                                            break;
                                                                                        }
                                                                                        if (v606.m256i_i32[6] < 0) {
                                                                                            break;
                                                                                        }
                                                                                        v307 = GetPrimitiveArrayCritical(v606.m256i_i64[1], 0);
                                                                                        v606.m256i_i32[4] = *(v307 + v606.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v606.m256i_i64[1], v307, 2);
                                                                                        v606.m256i_i64[3] = 4;
                                                                                        v606.m256i_i64[1] = ((long)v606.m256i_u8[16]) << 32;
                                                                                        v606.m256i_i64[2] = v606.m256i_i64[1];
                                                                                        v308 = v606.m256i_i64[1].length;
                                                                                        if (v606.m256i_i32[6] >= v308) {
                                                                                            break;
                                                                                        }
                                                                                        if (v606.m256i_i32[6] < 0) {
                                                                                            break;
                                                                                        }
                                                                                        v309 = GetPrimitiveArrayCritical(v606.m256i_i64[1], 0);
                                                                                        v606.m256i_i32[4] = *(v309 + v606.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v606.m256i_i64[1], v309, 2);
                                                                                        v606.m256i_i64[3] = 5;
                                                                                        v606.m256i_i64[1] = (int)(v606.m256i_i32[4] << 24);
                                                                                        v606.m256i_i64[2] = v606.m256i_i64[1];
                                                                                        v310 = v606.m256i_i64[1].length;
                                                                                        if (v606.m256i_i32[6] >= v310) {
                                                                                            break;
                                                                                        }
                                                                                        if (v606.m256i_i32[6] < 0) {
                                                                                            break;
                                                                                        }
                                                                                        v311 = GetPrimitiveArrayCritical(v606.m256i_i64[1], 0);
                                                                                        v606.m256i_i32[4] = *(v311 + v606.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v606.m256i_i64[1], v311, 2);
                                                                                        v606.m256i_i64[3] = 6;
                                                                                        v606.m256i_i64[1] = v606.m256i_u8[16] << 16;
                                                                                        v606.m256i_i64[2] = v606.m256i_i64[1];
                                                                                        v312 = v606.m256i_i64[1].length;
                                                                                        if (v606.m256i_i32[6] >= v312) {
                                                                                            break;
                                                                                        }
                                                                                        if (v606.m256i_i32[6] < 0) {
                                                                                            break;
                                                                                        }
                                                                                        v313 = GetPrimitiveArrayCritical(v606.m256i_i64[1], 0);
                                                                                        v606.m256i_i32[4] = *(v313 + v606.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v606.m256i_i64[1], v313, 2);
                                                                                        v606.m256i_i64[3] = 7;
                                                                                        v606.m256i_i64[1] = (int)(v606.m256i_i16[8] << 8);
                                                                                        v606.m256i_i64[2] = v606.m256i_i64[1];
                                                                                        v314 = v606.m256i_i64[1].length;
                                                                                        if ((v606.m256i_i32[6] >= v314) || (v606.m256i_i32[6] < 0)) {
                                                                                            break;
                                                                                        }
                                                                                        v315 = GetPrimitiveArrayCritical(v606.m256i_i64[1], 0);
                                                                                        v606.m256i_i32[4] = *(v315 + v606.m256i_i32[6]);
                                                                                        ReleasePrimitiveArrayCritical(v606.m256i_i64[1], v315, 2);
                                                                                        v606.m256i_i64[3] = 255;
                                                                                        v606.m256i_i64[1] = v606.m256i_u8[16];
                                                                                        *(v606.m256i_u64[1]) = *v606.m256i_i8;
                                                                                        v606.m256i_i64[0] = v606.m256i_i64[2];
                                                                                        if (((int)v616) >= 0xFF) {
                                                                                        } else {
                                                                                            v316 = v616 + 1;
                                                                                        }
                                                                                        v612 = v316;
                                                                                        if (v606.m256i_i32[2] != 0) {
                                                                                            if (v226 == 0) {
                                                                                                // goto LABEL_595;
                                                                                            }
                                                                                            if ((((int)v605) >= v226.length) || (((int)v605) < 0)) {
                                                                                                // goto LABEL_537;
                                                                                            }
                                                                                            SetLongArrayRegion(v226, (int)v605, 1, v606.m256i_i64[0]);
                                                                                            v604 = v614;
                                                                                            v605 = v615;
                                                                                            if (((int)v614) < ((int)v615)) {
                                                                                                if (((int)v612) == 255) {
                                                                                                } else {
                                                                                                    v358 = v612 + 1;
                                                                                                }
                                                                                                v610 = v358;
                                                                                                v605 = v614;
                                                                                                v360 = v614 + 8;
                                                                                                v606.m256i_i32[0] = v614 + 8;
                                                                                                // goto LABEL_255;
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            if (((int)(NativeSupport.raw(90811, v650))) != 0) {
                                                                                            } else {
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                __rdtsc();
                                                                                                v330 = NativeSupport.newString(stack);
                                                                                                if (String.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (self.intern == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v650 = v330.intern();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v332 = NewGlobalRef(v650);
                                                                                                v324 = sub_46EF4360ED20(env, 90811, v332);
                                                                                            }
                                                                                            v604 = sub_46EF4360F510(env, v324);
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                        } else {
                                                                                            if (v604 == 0) {
                                                                                                // goto LABEL_595;
                                                                                            }
                                                                                            if ((((int)v324) >= v604.length) || (((int)v324) < 0)) {
                                                                                                // goto LABEL_537;
                                                                                            }
                                                                                            SetLongArrayRegion(v226, (int)v324, 1, v606.m256i_i64[0]);
                                                                                            v604 = v614;
                                                                                            v605 = v615;
                                                                                            if (((int)v614) >= ((int)v615)) {
                                                                                                if (CFE.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (CFE.c == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                CFE.c = v226;
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (ConcurrentHashMap.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v366 = new ConcurrentHashMap();
                                                                                                if (v366 == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (self. >= init>) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (v366 == 0) {
                                                                                                    // goto LABEL_595;
                                                                                                }
                                                                                                super.<init>();
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (CFE.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (CFE.f == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                CFE.f = v366;
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (HashMap.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v373 = new HashMap();
                                                                                                if (v373 == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v606.m256i_i32[0] = 13;
                                                                                                if (self. >= init>) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (v373 == 0) {
                                                                                                    // goto LABEL_595;
                                                                                                }
                                                                                                super.<init>(v606);
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (CFE.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (CFE.l == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                CFE.l = v373;
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (((int)(NativeSupport.raw(90816, v648))) != 0) {
                                                                                                } else {
                                                                                                    __rdtsc();
                                                                                                    __rdtsc();
                                                                                                    __rdtsc();
                                                                                                    __rdtsc();
                                                                                                    __rdtsc();
                                                                                                    v379 = NativeSupport.newString(stack);
                                                                                                    if (String.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (self.intern == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v648 = v379.intern();
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v381 = NewGlobalRef(v648);
                                                                                                    v378 = sub_46EF4360ED20(env, 90816, v381);
                                                                                                }
                                                                                                if (Cipher.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (Cipher.getInstance == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v604 = Cipher.getInstance(v378);
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v605 = (int)(((int)(v604 >>> 32)) >>> 32);
                                                                                                v605 = 2;
                                                                                                if (((int)(NativeSupport.raw(90818, v647))) != 0) {
                                                                                                } else {
                                                                                                    __rdtsc();
                                                                                                    v387 = NativeSupport.newString(&4522052);
                                                                                                    if (String.class == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    if (self.intern == 0) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v647 = v387.intern();
                                                                                                    if (NativeSupport.hasException()) {
                                                                                                        // goto LABEL_4;
                                                                                                    }
                                                                                                    v389 = NewGlobalRef(v647);
                                                                                                    v386 = sub_46EF4360ED20(env, 90818, v389);
                                                                                                }
                                                                                                v606.m256i_i64[0] = v386;
                                                                                                if (SecretKeyFactory.class == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                if (SecretKeyFactory.getInstance == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v606.m256i_i64[0] = SecretKeyFactory.getInstance(v606);
                                                                                                if (NativeSupport.hasException()) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v606.m256i_i32[2] = 8;
                                                                                                v393 = new byte[8];
                                                                                                v606.m256i_i64[1] = v393;
                                                                                                if (v393 == 0) {
                                                                                                    // goto LABEL_4;
                                                                                                }
                                                                                                v606.m256i_i64[2] = v393;
                                                                                                v606.m256i_i32[6] = 0;
                                                                                                v607 = __PAIR64__((int)(v617 >>> 32), v642);
                                                                                                if ((v606.m256i_i32[6] >= v393.length) || (v606.m256i_i32[6] < 0)) {
                                                                                                    // goto LABEL_537;
                                                                                                }
                                                                                                NativeSupport.setByteArrayRegion(v393, v606.m256i_u32[6], 1, v607);
                                                                                                while (1) {
                                                                                                    v606.m256i_i64[2] = v606.m256i_i64[1];
                                                                                                    v614 = 1;
                                                                                                    v606.m256i_i32[6] = 1;
                                                                                                    v607 = (int)((byte)(((long)(v14 << 8)) >> 56));
                                                                                                    if (v606.m256i_i64[1] == 0) {
                                                                                                        // goto LABEL_595;
                                                                                                    }
                                                                                                    v409 = v606.m256i_i64[1].length;
                                                                                                    if ((v606.m256i_i32[6] >= v409) || (v606.m256i_i32[6] < 0)) {
                                                                                                        // goto LABEL_537;
                                                                                                    }
                                                                                                    NativeSupport.setByteArrayRegion(v606.m256i_i64[1], v606.m256i_u32[6], 1, v607);
                                                                                                    if (v612 >= 0xFF) {
                                                                                                        v729 = *v606.m256i_i8;
                                                                                                        *v606.m256i_i8 = v729;
                                                                                                    } else {
                                                                                                        v410 = v612 + 1;
                                                                                                    }
                                                                                                    v397 = v614 + 1;
                                                                                                    v606.m256i_i32[4] = v614 + 1;
                                                                                                    v606.m256i_i32[6] = 8;
                                                                                                    v396 = 8 + 8;
                                                                                                    v611 = v410;
                                                                                                    if (v396 == 64) {
                                                                                                        v606.m256i_i64[2] = new DESKeySpec();
                                                                                                        if (v606.m256i_i64[2] != 0) {
                                                                                                            *(v606.m256i_u64[2]) = *(v606.m256i_u64[1]);
                                                                                                            v606.m256i_i64[1] = v606.m256i_i64[3];
                                                                                                            v606.m256i_i64[2] = v606.m256i_i64[3];
                                                                                                            v606.m256i_i64[3] = v606.m256i_i64[2];
                                                                                                            if (v606.m256i_i64[2] == 0) {
                                                                                                                // goto LABEL_595;
                                                                                                            }
                                                                                                            super.<init>(v606.m256i_u64[3]);
                                                                                                            if (v606.m256i_i64[0] == 0) {
                                                                                                                // goto LABEL_595;
                                                                                                            }
                                                                                                            v606.m256i_i64[0] = v606.m256i_i64[0].generateSecret(v606.m256i_u64[1]);
                                                                                                            v422 = new IvParameterSpec();
                                                                                                            v606.m256i_i64[1] = v422;
                                                                                                            if (v422 != 0) {
                                                                                                                v606.m256i_i64[2] = v422;
                                                                                                                v606.m256i_i32[6] = 8;
                                                                                                                v606.m256i_i64[3] = new byte[8];
                                                                                                                if (v606.m256i_i64[3] != 0) {
                                                                                                                    if (v606.m256i_i64[2] == 0) {
                                                                                                                        // goto LABEL_595;
                                                                                                                    }
                                                                                                                    super.<init>(v606.m256i_u64[3]);
                                                                                                                    if (v604 == 0) {
                                                                                                                        // goto LABEL_595;
                                                                                                                    }
                                                                                                                    v604.init(v605);
                                                                                                                    v604 = 2;
                                                                                                                    v427 = new long[2];
                                                                                                                    if (v427 != 0) {
                                                                                                                        v604 = 0;
                                                                                                                        if (((int)(NativeSupport.raw(90819, v646))) != 0) {
                                                                                                                        } else {
                                                                                                                            __rdtsc();
                                                                                                                            __rdtsc();
                                                                                                                            __rdtsc();
                                                                                                                            __rdtsc();
                                                                                                                            v430 = NativeSupport.newString(stack);
                                                                                                                            if (String.class == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (self.intern == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v646 = v430.intern();
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v432 = NewGlobalRef(v646);
                                                                                                                            v429 = sub_46EF4360ED20(env, 90819, v432);
                                                                                                                        }
                                                                                                                        v604 = sub_46EF4360F510(env, v429);
                                                                                                                        v605 = 0;
                                                                                                                        v606.m256i_i32[0] = 8;
                                                                                                                        while (1) {
                                                                                                                            v642 = 0;
                                                                                                                            v611 = 8;
                                                                                                                            if (self.substring == 0) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            if (v429 == 0) {
                                                                                                                                // goto LABEL_595;
                                                                                                                            }
                                                                                                                            v604 = v429.substring(v605);
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            if (((int)(NativeSupport.raw(90821, v645))) != 0) {
                                                                                                                            } else {
                                                                                                                                __rdtsc();
                                                                                                                                __rdtsc();
                                                                                                                                __rdtsc();
                                                                                                                                v446 = NativeSupport.newString(stack);
                                                                                                                                if (self.intern == 0) {
                                                                                                                                    // goto LABEL_4;
                                                                                                                                }
                                                                                                                                v645 = v446.intern();
                                                                                                                                if (NativeSupport.hasException()) {
                                                                                                                                    // goto LABEL_4;
                                                                                                                                }
                                                                                                                                v448 = NewGlobalRef(v645);
                                                                                                                                v445 = sub_46EF4360ED20(env, 90821, v448);
                                                                                                                            }
                                                                                                                            if (self.getBytes == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (v604 == 0) {
                                                                                                                                // goto LABEL_595;
                                                                                                                            }
                                                                                                                            v604 = v604.getBytes(v445);
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v605 = v642;
                                                                                                                            v606.m256i_i64[0] = v604;
                                                                                                                            v606.m256i_i32[2] = 0;
                                                                                                                            if (v604 == 0) {
                                                                                                                                // goto LABEL_595;
                                                                                                                            }
                                                                                                                            if (v606.m256i_i32[2] >= v604.length) {
                                                                                                                                // goto LABEL_537;
                                                                                                                            }
                                                                                                                            if (v606.m256i_i32[2] < 0) {
                                                                                                                                // goto LABEL_537;
                                                                                                                            }
                                                                                                                            v452 = GetPrimitiveArrayCritical(v604, 0);
                                                                                                                            v606.m256i_i32[0] = *(v452 + v606.m256i_i32[2]);
                                                                                                                            ReleasePrimitiveArrayCritical(v604, v452, 2);
                                                                                                                            v606.m256i_i64[0] = ((long)v606.m256i_u32[0]) << 56;
                                                                                                                            v606.m256i_i64[1] = v604;
                                                                                                                            v606.m256i_i32[4] = 1;
                                                                                                                            if (v606.m256i_i32[4] >= v604.length) {
                                                                                                                                // goto LABEL_537;
                                                                                                                            }
                                                                                                                            if (v606.m256i_i32[4] < 0) {
                                                                                                                                // goto LABEL_537;
                                                                                                                            }
                                                                                                                            v454 = GetPrimitiveArrayCritical(v604, 0);
                                                                                                                            v606.m256i_i32[2] = *(v454 + v606.m256i_i32[4]);
                                                                                                                            ReleasePrimitiveArrayCritical(v604, v454, 2);
                                                                                                                            v606.m256i_i64[2] = 2;
                                                                                                                            v606.m256i_i64[0] = ((long)v606.m256i_u8[8]) << 48;
                                                                                                                            v606.m256i_i64[1] = v604;
                                                                                                                            if (v606.m256i_i32[4] >= v604.length) {
                                                                                                                                // goto LABEL_537;
                                                                                                                            }
                                                                                                                            if (v606.m256i_i32[4] < 0) {
                                                                                                                                // goto LABEL_537;
                                                                                                                            }
                                                                                                                            v456 = GetPrimitiveArrayCritical(v604, 0);
                                                                                                                            v606.m256i_i32[2] = *(v456 + v606.m256i_i32[4]);
                                                                                                                            ReleasePrimitiveArrayCritical(v604, v456, 2);
                                                                                                                            v606.m256i_i64[2] = 3;
                                                                                                                            v606.m256i_i64[0] = ((long)v606.m256i_u8[8]) << 40;
                                                                                                                            v606.m256i_i64[1] = v604;
                                                                                                                            if (v606.m256i_i32[4] >= v604.length) {
                                                                                                                                // goto LABEL_537;
                                                                                                                            }
                                                                                                                            if (v606.m256i_i32[4] < 0) {
                                                                                                                                // goto LABEL_537;
                                                                                                                            }
                                                                                                                            v458 = GetPrimitiveArrayCritical(v604, 0);
                                                                                                                            v606.m256i_i32[2] = *(v458 + v606.m256i_i32[4]);
                                                                                                                            ReleasePrimitiveArrayCritical(v604, v458, 2);
                                                                                                                            v606.m256i_i64[2] = 4;
                                                                                                                            v606.m256i_i64[0] = ((long)v606.m256i_u8[8]) << 32;
                                                                                                                            v606.m256i_i64[1] = v604;
                                                                                                                            if (v606.m256i_i32[4] >= v604.length) {
                                                                                                                                // goto LABEL_537;
                                                                                                                            }
                                                                                                                            if (v606.m256i_i32[4] < 0) {
                                                                                                                                // goto LABEL_537;
                                                                                                                            }
                                                                                                                            v460 = GetPrimitiveArrayCritical(v604, 0);
                                                                                                                            v606.m256i_i32[2] = *(v460 + v606.m256i_i32[4]);
                                                                                                                            ReleasePrimitiveArrayCritical(v604, v460, 2);
                                                                                                                            v606.m256i_i64[2] = 5;
                                                                                                                            v606.m256i_i64[0] = (int)(v606.m256i_i32[2] << 24);
                                                                                                                            v606.m256i_i64[1] = v604;
                                                                                                                            if (v606.m256i_i32[4] >= v604.length) {
                                                                                                                                // goto LABEL_537;
                                                                                                                            }
                                                                                                                            if (v606.m256i_i32[4] < 0) {
                                                                                                                                // goto LABEL_537;
                                                                                                                            }
                                                                                                                            v462 = GetPrimitiveArrayCritical(v604, 0);
                                                                                                                            v606.m256i_i32[2] = *(v462 + v606.m256i_i32[4]);
                                                                                                                            ReleasePrimitiveArrayCritical(v604, v462, 2);
                                                                                                                            v606.m256i_i64[2] = 6;
                                                                                                                            v606.m256i_i64[0] = v606.m256i_u8[8] << 16;
                                                                                                                            v606.m256i_i64[1] = v604;
                                                                                                                            if (v606.m256i_i32[4] >= v604.length) {
                                                                                                                                // goto LABEL_537;
                                                                                                                            }
                                                                                                                            if (v606.m256i_i32[4] < 0) {
                                                                                                                                // goto LABEL_537;
                                                                                                                            }
                                                                                                                            v464 = GetPrimitiveArrayCritical(v604, 0);
                                                                                                                            v606.m256i_i32[2] = *(v464 + v606.m256i_i32[4]);
                                                                                                                            ReleasePrimitiveArrayCritical(v604, v464, 2);
                                                                                                                            v606.m256i_i64[2] = 7;
                                                                                                                            v606.m256i_i64[0] = (int)(v606.m256i_i16[4] << 8);
                                                                                                                            v606.m256i_i64[1] = v604;
                                                                                                                            if ((v606.m256i_i32[4] >= v604.length) || (v606.m256i_i32[4] < 0)) {
                                                                                                                                // goto LABEL_537;
                                                                                                                            }
                                                                                                                            v466 = GetPrimitiveArrayCritical(v604, 0);
                                                                                                                            v606.m256i_i32[2] = *(v466 + v606.m256i_i32[4]);
                                                                                                                            ReleasePrimitiveArrayCritical(v604, v466, 2);
                                                                                                                            v606.m256i_i64[0] = v606.m256i_u8[8];
                                                                                                                            v606.m256i_i64[1] = 0xFFFFFFFF;
                                                                                                                            *(v606.m256i_u64[1]) = *v606.m256i_i8;
                                                                                                                            v606.m256i_i64[0] = v606.m256i_i64[2];
                                                                                                                            v606.m256i_i32[2] = 8;
                                                                                                                            v468 = new byte[8];
                                                                                                                            v606.m256i_i64[1] = v468;
                                                                                                                            if (v468 == 0) {
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            v606.m256i_i64[2] = v468;
                                                                                                                            v606.m256i_i32[6] = 0;
                                                                                                                            v607 = (int)(SHIBYTE(v606.m256i_u64[1]));
                                                                                                                            if (v606.m256i_i32[6] >= v468.length) {
                                                                                                                                // goto LABEL_537;
                                                                                                                            }
                                                                                                                            if (v606.m256i_i32[6] < 0) {
                                                                                                                                // goto LABEL_537;
                                                                                                                            }
                                                                                                                            NativeSupport.setByteArrayRegion(v468, v606.m256i_u32[6], 1, v607);
                                                                                                                            v606.m256i_i64[2] = v606.m256i_i64[1];
                                                                                                                            v606.m256i_i32[6] = 1;
                                                                                                                            v607 = (int)(SBYTE6(v606.m256i_u64[1]));
                                                                                                                            v472 = v606.m256i_i64[1].length;
                                                                                                                            if (v606.m256i_i32[6] >= v472) {
                                                                                                                                // goto LABEL_537;
                                                                                                                            }
                                                                                                                            if (v606.m256i_i32[6] < 0) {
                                                                                                                                // goto LABEL_537;
                                                                                                                            }
                                                                                                                            NativeSupport.setByteArrayRegion(v606.m256i_i64[1], v606.m256i_u32[6], 1, v607);
                                                                                                                            v606.m256i_i64[2] = v606.m256i_i64[1];
                                                                                                                            v606.m256i_i32[6] = 2;
                                                                                                                            v607 = (int)(SBYTE5(v606.m256i_u64[1]));
                                                                                                                            v474 = v606.m256i_i64[1].length;
                                                                                                                            if (v606.m256i_i32[6] >= v474) {
                                                                                                                                // goto LABEL_537;
                                                                                                                            }
                                                                                                                            if (v606.m256i_i32[6] < 0) {
                                                                                                                                // goto LABEL_537;
                                                                                                                            }
                                                                                                                            NativeSupport.setByteArrayRegion(v606.m256i_i64[1], v606.m256i_u32[6], 1, v607);
                                                                                                                            v606.m256i_i64[2] = v606.m256i_i64[1];
                                                                                                                            v606.m256i_i32[6] = 3;
                                                                                                                            v476 = (int)(v606.m256i_u64[1] >>> 32);
                                                                                                                            v476 = SBYTE4(v606.m256i_u64[1]);
                                                                                                                            v477 = v606.m256i_i64[1].length;
                                                                                                                            if (v606.m256i_i32[6] >= v477) {
                                                                                                                                // goto LABEL_537;
                                                                                                                            }
                                                                                                                            if (v606.m256i_i32[6] < 0) {
                                                                                                                                // goto LABEL_537;
                                                                                                                            }
                                                                                                                            NativeSupport.setByteArrayRegion(v606.m256i_i64[1], v606.m256i_u32[6], 1, v476);
                                                                                                                            v606.m256i_i64[2] = v606.m256i_i64[1];
                                                                                                                            v606.m256i_i32[6] = 4;
                                                                                                                            v479 = v606.m256i_u64[1] >> 24;
                                                                                                                            v479 = SBYTE3(v606.m256i_u64[1]);
                                                                                                                            v480 = v606.m256i_i64[1].length;
                                                                                                                            if (v606.m256i_i32[6] >= v480) {
                                                                                                                                // goto LABEL_537;
                                                                                                                            }
                                                                                                                            if (v606.m256i_i32[6] < 0) {
                                                                                                                                // goto LABEL_537;
                                                                                                                            }
                                                                                                                            NativeSupport.setByteArrayRegion(v606.m256i_i64[1], v606.m256i_u32[6], 1, v479);
                                                                                                                            v606.m256i_i64[2] = v606.m256i_i64[1];
                                                                                                                            v606.m256i_i32[6] = 5;
                                                                                                                            v482 = v606.m256i_u64[1] >> 16;
                                                                                                                            v482 = SBYTE2(v606.m256i_u64[1]);
                                                                                                                            v483 = v606.m256i_i64[1].length;
                                                                                                                            if (v606.m256i_i32[6] >= v483) {
                                                                                                                                // goto LABEL_537;
                                                                                                                            }
                                                                                                                            if (v606.m256i_i32[6] < 0) {
                                                                                                                                // goto LABEL_537;
                                                                                                                            }
                                                                                                                            NativeSupport.setByteArrayRegion(v606.m256i_i64[1], v606.m256i_u32[6], 1, v482);
                                                                                                                            v606.m256i_i64[2] = v606.m256i_i64[1];
                                                                                                                            v606.m256i_i32[6] = 6;
                                                                                                                            v485 = v606.m256i_u64[1] >> 8;
                                                                                                                            v485 = SBYTE1(v606.m256i_u64[1]);
                                                                                                                            v486 = v606.m256i_i64[1].length;
                                                                                                                            if (v606.m256i_i32[6] >= v486) {
                                                                                                                                // goto LABEL_537;
                                                                                                                            }
                                                                                                                            if (v606.m256i_i32[6] < 0) {
                                                                                                                                // goto LABEL_537;
                                                                                                                            }
                                                                                                                            NativeSupport.setByteArrayRegion(v606.m256i_i64[1], v606.m256i_u32[6], 1, v485);
                                                                                                                            v606.m256i_i64[2] = v606.m256i_i64[1];
                                                                                                                            v606.m256i_i32[6] = 7;
                                                                                                                            v607 = (int)(((int)(v606.m256i_u64[1] >>> 32)) >>> 32);
                                                                                                                            v607 = (byte)v606.m256i_u64[1];
                                                                                                                            v488 = v606.m256i_i64[1].length;
                                                                                                                            if ((v606.m256i_i32[6] >= v488) || (v606.m256i_i32[6] < 0)) {
                                                                                                                                // goto LABEL_537;
                                                                                                                            }
                                                                                                                            NativeSupport.setByteArrayRegion(v606.m256i_i64[1], v606.m256i_u32[6], 1, v607);
                                                                                                                            v606.m256i_i64[1] = v604;
                                                                                                                            v606.m256i_i64[2] = v606.m256i_i64[1];
                                                                                                                            if (Cipher.class == 0) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            if (self.doFinal == 0) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            if (v606.m256i_i64[1] == 0) {
                                                                                                                                // goto LABEL_595;
                                                                                                                            }
                                                                                                                            v606.m256i_i64[1] = v606.m256i_i64[1].doFinal(v606.m256i_u64[2]);
                                                                                                                            if (NativeSupport.hasException()) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            v606.m256i_i32[4] = 0;
                                                                                                                            if (v606.m256i_i64[1] == 0) {
                                                                                                                                // goto LABEL_595;
                                                                                                                            }
                                                                                                                            v492 = v606.m256i_i64[1].length;
                                                                                                                            if (v606.m256i_i32[4] >= v492) {
                                                                                                                                // goto LABEL_537;
                                                                                                                            }
                                                                                                                            if (v606.m256i_i32[4] < 0) {
                                                                                                                                // goto LABEL_537;
                                                                                                                            }
                                                                                                                            v493 = GetPrimitiveArrayCritical(v606.m256i_i64[1], 0);
                                                                                                                            v606.m256i_i32[2] = *(v493 + v606.m256i_i32[4]);
                                                                                                                            ReleasePrimitiveArrayCritical(v606.m256i_i64[1], v493, 2);
                                                                                                                            v606.m256i_i64[1] = ((long)v606.m256i_u32[2]) << 56;
                                                                                                                            v606.m256i_i64[2] = v606.m256i_i64[1];
                                                                                                                            v606.m256i_i32[6] = 1;
                                                                                                                            v494 = v606.m256i_i64[1].length;
                                                                                                                            if (v606.m256i_i32[6] >= v494) {
                                                                                                                                // goto LABEL_537;
                                                                                                                            }
                                                                                                                            if (v606.m256i_i32[6] < 0) {
                                                                                                                                // goto LABEL_537;
                                                                                                                            }
                                                                                                                            v495 = GetPrimitiveArrayCritical(v606.m256i_i64[1], 0);
                                                                                                                            v606.m256i_i32[4] = *(v495 + v606.m256i_i32[6]);
                                                                                                                            ReleasePrimitiveArrayCritical(v606.m256i_i64[1], v495, 2);
                                                                                                                            v606.m256i_i64[3] = 2;
                                                                                                                            v606.m256i_i64[1] = ((long)v606.m256i_u8[16]) << 48;
                                                                                                                            v606.m256i_i64[2] = v606.m256i_i64[1];
                                                                                                                            v496 = v606.m256i_i64[1].length;
                                                                                                                            if (v606.m256i_i32[6] >= v496) {
                                                                                                                                // goto LABEL_537;
                                                                                                                            }
                                                                                                                            if (v606.m256i_i32[6] < 0) {
                                                                                                                                // goto LABEL_537;
                                                                                                                            }
                                                                                                                            v497 = GetPrimitiveArrayCritical(v606.m256i_i64[1], 0);
                                                                                                                            v606.m256i_i32[4] = *(v497 + v606.m256i_i32[6]);
                                                                                                                            ReleasePrimitiveArrayCritical(v606.m256i_i64[1], v497, 2);
                                                                                                                            v606.m256i_i64[3] = 3;
                                                                                                                            v606.m256i_i64[1] = ((long)v606.m256i_u8[16]) << 40;
                                                                                                                            v606.m256i_i64[2] = v606.m256i_i64[1];
                                                                                                                            v498 = v606.m256i_i64[1].length;
                                                                                                                            if (v606.m256i_i32[6] >= v498) {
                                                                                                                                // goto LABEL_537;
                                                                                                                            }
                                                                                                                            if (v606.m256i_i32[6] < 0) {
                                                                                                                                // goto LABEL_537;
                                                                                                                            }
                                                                                                                            v499 = GetPrimitiveArrayCritical(v606.m256i_i64[1], 0);
                                                                                                                            v606.m256i_i32[4] = *(v499 + v606.m256i_i32[6]);
                                                                                                                            ReleasePrimitiveArrayCritical(v606.m256i_i64[1], v499, 2);
                                                                                                                            v606.m256i_i64[3] = 4;
                                                                                                                            v606.m256i_i64[1] = ((long)v606.m256i_u8[16]) << 32;
                                                                                                                            v606.m256i_i64[2] = v606.m256i_i64[1];
                                                                                                                            v500 = v606.m256i_i64[1].length;
                                                                                                                            if (v606.m256i_i32[6] >= v500) {
                                                                                                                                // goto LABEL_537;
                                                                                                                            }
                                                                                                                            if (v606.m256i_i32[6] < 0) {
                                                                                                                                // goto LABEL_537;
                                                                                                                            }
                                                                                                                            v501 = GetPrimitiveArrayCritical(v606.m256i_i64[1], 0);
                                                                                                                            v606.m256i_i32[4] = *(v501 + v606.m256i_i32[6]);
                                                                                                                            ReleasePrimitiveArrayCritical(v606.m256i_i64[1], v501, 2);
                                                                                                                            v606.m256i_i64[3] = 5;
                                                                                                                            v606.m256i_i64[1] = (int)(v606.m256i_i32[4] << 24);
                                                                                                                            v606.m256i_i64[2] = v606.m256i_i64[1];
                                                                                                                            v502 = v606.m256i_i64[1].length;
                                                                                                                            if (v606.m256i_i32[6] >= v502) {
                                                                                                                                // goto LABEL_537;
                                                                                                                            }
                                                                                                                            if (v606.m256i_i32[6] < 0) {
                                                                                                                                // goto LABEL_537;
                                                                                                                            }
                                                                                                                            v503 = GetPrimitiveArrayCritical(v606.m256i_i64[1], 0);
                                                                                                                            v606.m256i_i32[4] = *(v503 + v606.m256i_i32[6]);
                                                                                                                            ReleasePrimitiveArrayCritical(v606.m256i_i64[1], v503, 2);
                                                                                                                            v606.m256i_i64[3] = 6;
                                                                                                                            v606.m256i_i64[1] = v606.m256i_u8[16] << 16;
                                                                                                                            v606.m256i_i64[2] = v606.m256i_i64[1];
                                                                                                                            v504 = v606.m256i_i64[1].length;
                                                                                                                            if (v606.m256i_i32[6] >= v504) {
                                                                                                                                // goto LABEL_537;
                                                                                                                            }
                                                                                                                            if (v606.m256i_i32[6] < 0) {
                                                                                                                                // goto LABEL_537;
                                                                                                                            }
                                                                                                                            v505 = GetPrimitiveArrayCritical(v606.m256i_i64[1], 0);
                                                                                                                            v606.m256i_i32[4] = *(v505 + v606.m256i_i32[6]);
                                                                                                                            ReleasePrimitiveArrayCritical(v606.m256i_i64[1], v505, 2);
                                                                                                                            v606.m256i_i64[3] = 7;
                                                                                                                            v606.m256i_i64[1] = (int)(v606.m256i_i16[8] << 8);
                                                                                                                            v606.m256i_i64[2] = v606.m256i_i64[1];
                                                                                                                            v506 = v606.m256i_i64[1].length;
                                                                                                                            if ((v606.m256i_i32[6] >= v506) || (v606.m256i_i32[6] < 0)) {
                                                                                                                                // goto LABEL_537;
                                                                                                                            }
                                                                                                                            v507 = GetPrimitiveArrayCritical(v606.m256i_i64[1], 0);
                                                                                                                            v606.m256i_i32[4] = *(v507 + v606.m256i_i32[6]);
                                                                                                                            ReleasePrimitiveArrayCritical(v606.m256i_i64[1], v507, 2);
                                                                                                                            v606.m256i_i64[3] = 255;
                                                                                                                            v606.m256i_i64[1] = v606.m256i_u8[16];
                                                                                                                            *(v606.m256i_u64[1]) = *v606.m256i_i8;
                                                                                                                            v606.m256i_i64[0] = v606.m256i_i64[2];
                                                                                                                            if (v611 < 0xFF) {
                                                                                                                                v519 = v611 + 1;
        }
                                                                                                                            if (v427 == 0) {
                                                                                                                                // goto LABEL_595;
                                                                                                                            }
                                                                                                                            if ((((int)v605) >= v427.length) || (((int)v605) < 0)) {
                                                                                                                                // goto LABEL_537;
                                                                                                                            }
                                                                                                                            SetLongArrayRegion(v427, (int)v605, 1, v606.m256i_i64[0]);
                                                                                                                            v604 = v611;
                                                                                                                            v605 = v604;
                                                                                                                            if (((int)v611) >= v604) {
                                                                                                                                CFE.h = v427;
                                                                                                                                v538 = new ConcurrentHashMap();
                                                                                                                                if (v538 != 0) {
                                                                                                                                    if (v538 == 0) {
                                                                                                                                        // goto LABEL_595;
                                                                                                                                    }
                                                                                                                                    super.<init>();
                                                                                                                                    CFE.i = v538;
                                                                                                                                    v604 = 6331;
                                                                                                                                    v606.m256i_i64[0] = 0x4972CBB4A2DA179B;
                                                                                                                                    v605 = CFE.a ^ 0x4972BBAE26525AA0;
                                                                                                                                    if (((int)(NativeSupport.raw(90823, v618))) == 0) {
                                                                                                                                        if (Object.class == 0) {
                                                                                                                                            // goto LABEL_4;
                                                                                                                                        }
                                                                                                                                        if (lookup == 0) {
                                                                                                                                            // goto LABEL_4;
                                                                                                                                        }
                                                                                                                                        v544 = Object.lookup();
                                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                                            // goto LABEL_4;
                                                                                                                                        }
                                                                                                                                        // goto LABEL_4;
                                                                                                                                        if (Class.class == 0) {
                                                                                                                                            // goto LABEL_4;
                                                                                                                                        }
                                                                                                                                        v546 = new Class[3];
                                                                                                                                        if (MethodHandles.Lookup.class == 0) {
                                                                                                                                            // goto LABEL_4;
                                                                                                                                        }
                                                                                                                                        v546[0] = MethodHandles.Lookup.class;
                                                                                                                                        if (String.class == 0) {
                                                                                                                                            // goto LABEL_4;
                                                                                                                                        }
                                                                                                                                        v546[1] = String.class;
                                                                                                                                        if (MethodType.class == 0) {
                                                                                                                                            // goto LABEL_4;
                                                                                                                                        }
                                                                                                                                        v546[2] = MethodType.class;
                                                                                                                                        if (MethodType.methodType == 0) {
                                                                                                                                            // goto LABEL_4;
                                                                                                                                        }
                                                                                                                                        v553 = MethodType.methodType();
                                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                                            // goto LABEL_4;
                                                                                                                                        }
                                                                                                                                        if (MethodHandles.Lookup.class == 0) {
                                                                                                                                            // goto LABEL_4;
                                                                                                                                        }
                                                                                                                                        if (self.findStatic == 0) {
                                                                                                                                            // goto LABEL_4;
                                                                                                                                        }
                                                                                                                                        v544.findStatic();
                                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                                            // goto LABEL_4;
                                                                                                                                        }
                                                                                                                                        if (Long.class == 0) {
                                                                                                                                            // goto LABEL_4;
                                                                                                                                        }
                                                                                                                                        if (Long.TYPE == 0) {
                                                                                                                                            // goto LABEL_4;
                                                                                                                                        }
                                                                                                                                        if (Class.class == 0) {
                                                                                                                                            // goto LABEL_4;
                                                                                                                                        }
                                                                                                                                        v561 = new Class[2];
                                                                                                                                        if (Integer.class == 0) {
                                                                                                                                            // goto LABEL_4;
                                                                                                                                        }
                                                                                                                                        if (Integer.TYPE == 0) {
                                                                                                                                            // goto LABEL_4;
                                                                                                                                        }
                                                                                                                                        v561[0] = Integer.TYPE;
                                                                                                                                        if (Long.class == 0) {
                                                                                                                                            // goto LABEL_4;
                                                                                                                                        }
                                                                                                                                        if (Long.TYPE == 0) {
                                                                                                                                            // goto LABEL_4;
                                                                                                                                        }
                                                                                                                                        v561[1] = Long.TYPE;
                                                                                                                                        if (MethodType.class == 0) {
                                                                                                                                            // goto LABEL_4;
                                                                                                                                        }
                                                                                                                                        v571 = MethodType.methodType();
                                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                                            // goto LABEL_4;
                                                                                                                                        }
                                                                                                                                        if (Object.class == 0) {
                                                                                                                                            // goto LABEL_4;
                                                                                                                                        }
                                                                                                                                        v573 = new Object[3];
                                                                                                                                        v573[0] = v544;
                                                                                                                                        v573[1] = aWd;
                                                                                                                                        v573[2] = v571;
                                                                                                                                        if (InternalUtil.class == 0) {
                                                                                                                                            // goto LABEL_4;
                                                                                                                                        }
                                                                                                                                        if (InternalUtil.invokeMethodHandle == 0) {
                                                                                                                                            // goto LABEL_4;
                                                                                                                                        }
                                                                                                                                        v618 = InternalUtil.invokeMethodHandle();
                                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                                            // goto LABEL_4;
                                                                                                                                        }
                                                                                                                                        if (InternalUtil.spreadOf == 0) {
                                                                                                                                            // goto LABEL_4;
                                                                                                                                        }
                                                                                                                                        v618 = InternalUtil.spreadOf();
                                                                                                                                        if (NativeSupport.hasException()) {
                                                                                                                                            // goto LABEL_4;
                                                                                                                                        }
                                                                                                                                        v579 = NewGlobalRef(v618);
                                                                                                                                        v618 = sub_46EF4360ED20(env, 90823, v579);
                                                                                                                                    }
                                                                                                                                    v581 = new Object[2];
                                                                                                                                    v585 = Integer.valueOf();
                                                                                                                                    v581[0] = v585;
                                                                                                                                    v589 = Long.valueOf();
                                                                                                                                    v581[1] = v589;
                                                                                                                                    v593 = InternalUtil.invokeSpread();
                                                                                                                                    v604 = v593.longValue();
                                                                                                                                    CFE.e = v604;
                                                                                                                                }
                                                                                                                                // goto LABEL_4;
                                                                                                                            }
                                                                                                                            if (0 == 255) {
                                                                                                                            } else {
                                                                                                                                v529 = 0 + 1;
                                                                                                                            }
                                                                                                                            v641 = v529;
                                                                                                                            v605 = v611;
                                                                                                                            v441 = v611 + 8;
                                                                                                                            v606.m256i_i32[0] = v611 + 8;
                                                                                                                            v442 = v642 + 1;
                                                                                                                            v611 = v641;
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
                                                                                            }
                                                                                            if (((int)v226) == 255) {
                                                                                            } else {
                                                                                                v329 = v226 + 1;
                                                                                            }
                                                                                        }
                                                                                        v615 = v329;
                                                                                        v611 = v610;
                                                                                        v605 = v605;
                                                                                        v614 = v605 + 8;
                                                                                        v606.m256i_i32[0] = v605 + 8;
                                                                                        if (String.class == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (self.substring == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v604 == 0) {
                                                                                            // goto LABEL_595;
                                                                                        }
                                                                                        v604 = v604.substring(v605);
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (((int)(NativeSupport.raw(90813, v649))) != 0) {
                                                                                        } else {
                                                                                            __rdtsc();
                                                                                            __rdtsc();
                                                                                            __rdtsc();
                                                                                            v335 = NativeSupport.newString(stack);
                                                                                            if (self.intern == 0) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v649 = v335.intern();
                                                                                            if (NativeSupport.hasException()) {
                                                                                                // goto LABEL_4;
                                                                                            }
                                                                                            v337 = NewGlobalRef(v649);
                                                                                            v334 = sub_46EF4360ED20(env, 90813, v337);
                                                                                        }
                                                                                        if (self.getBytes == 0) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        if (v604 == 0) {
                                                                                            // goto LABEL_595;
                                                                                        }
                                                                                        v604 = v604.getBytes(v334);
                                                                                        if (NativeSupport.hasException()) {
                                                                                            // goto LABEL_4;
                                                                                        }
                                                                                        v605 = v641;
                                                                                        v606.m256i_i64[0] = v604;
                                                                                        v606.m256i_i32[2] = 0;
                                                                                        if (v604 == 0) {
                                                                                            // goto LABEL_595;
                                                                                        }
                                                                                        if (v606.m256i_i32[2] >= v604.length) {
                                                                                            // goto LABEL_537;
                                                                                        }
                                                                                        if (v606.m256i_i32[2] < 0) {
                                                                                            // goto LABEL_537;
                                                                                        }
                                                                                        v340 = GetPrimitiveArrayCritical(v604, 0);
                                                                                        v606.m256i_i32[0] = *(v340 + v606.m256i_i32[2]);
                                                                                        ReleasePrimitiveArrayCritical(v604, v340, 2);
                                                                                        v606.m256i_i64[0] = ((long)v606.m256i_u32[0]) << 56;
                                                                                        v606.m256i_i64[1] = v604;
                                                                                        v606.m256i_i32[4] = 1;
                                                                                        if (v606.m256i_i32[4] >= v604.length) {
                                                                                            // goto LABEL_537;
                                                                                        }
                                                                                        if (v606.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_537;
                                                                                        }
                                                                                        v342 = GetPrimitiveArrayCritical(v604, 0);
                                                                                        v606.m256i_i32[2] = *(v342 + v606.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v604, v342, 2);
                                                                                        v606.m256i_i64[2] = 2;
                                                                                        v606.m256i_i64[0] = ((long)v606.m256i_u8[8]) << 48;
                                                                                        v606.m256i_i64[1] = v604;
                                                                                        if (v606.m256i_i32[4] >= v604.length) {
                                                                                            // goto LABEL_537;
                                                                                        }
                                                                                        if (v606.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_537;
                                                                                        }
                                                                                        v344 = GetPrimitiveArrayCritical(v604, 0);
                                                                                        v606.m256i_i32[2] = *(v344 + v606.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v604, v344, 2);
                                                                                        v606.m256i_i64[2] = 3;
                                                                                        v606.m256i_i64[0] = ((long)v606.m256i_u8[8]) << 40;
                                                                                        v606.m256i_i64[1] = v604;
                                                                                        if (v606.m256i_i32[4] >= v604.length) {
                                                                                            // goto LABEL_537;
                                                                                        }
                                                                                        if (v606.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_537;
                                                                                        }
                                                                                        v346 = GetPrimitiveArrayCritical(v604, 0);
                                                                                        v606.m256i_i32[2] = *(v346 + v606.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v604, v346, 2);
                                                                                        v606.m256i_i64[2] = 4;
                                                                                        v606.m256i_i64[0] = ((long)v606.m256i_u8[8]) << 32;
                                                                                        v606.m256i_i64[1] = v604;
                                                                                        if (v606.m256i_i32[4] >= v604.length) {
                                                                                            // goto LABEL_537;
                                                                                        }
                                                                                        if (v606.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_537;
                                                                                        }
                                                                                        v348 = GetPrimitiveArrayCritical(v604, 0);
                                                                                        v606.m256i_i32[2] = *(v348 + v606.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v604, v348, 2);
                                                                                        v606.m256i_i64[2] = 5;
                                                                                        v606.m256i_i64[0] = (int)(v606.m256i_i32[2] << 24);
                                                                                        v606.m256i_i64[1] = v604;
                                                                                        if (v606.m256i_i32[4] >= v604.length) {
                                                                                            // goto LABEL_537;
                                                                                        }
                                                                                        if (v606.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_537;
                                                                                        }
                                                                                        v350 = GetPrimitiveArrayCritical(v604, 0);
                                                                                        v606.m256i_i32[2] = *(v350 + v606.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v604, v350, 2);
                                                                                        v606.m256i_i64[2] = 6;
                                                                                        v606.m256i_i64[0] = v606.m256i_u8[8] << 16;
                                                                                        v606.m256i_i64[1] = v604;
                                                                                        if (v606.m256i_i32[4] >= v604.length) {
                                                                                            // goto LABEL_537;
                                                                                        }
                                                                                        if (v606.m256i_i32[4] < 0) {
                                                                                            // goto LABEL_537;
                                                                                        }
                                                                                        v352 = GetPrimitiveArrayCritical(v604, 0);
                                                                                        v606.m256i_i32[2] = *(v352 + v606.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v604, v352, 2);
                                                                                        v606.m256i_i64[2] = 7;
                                                                                        v606.m256i_i64[0] = (int)(v606.m256i_i16[4] << 8);
                                                                                        v606.m256i_i64[1] = v604;
                                                                                        if ((v606.m256i_i32[4] >= v604.length) || (v606.m256i_i32[4] < 0)) {
                                                                                            // goto LABEL_537;
                                                                                        }
                                                                                        v354 = GetPrimitiveArrayCritical(v604, 0);
                                                                                        v606.m256i_i32[2] = *(v354 + v606.m256i_i32[4]);
                                                                                        ReleasePrimitiveArrayCritical(v604, v354, 2);
                                                                                        *v606.m256i_i8 = v606.m256i_u8[8] | ((int)v606.m256i_u64[0]);
                                                                                        *(v606.m256i_u64[1]) = *v606.m256i_i8;
                                                                                        v606.m256i_i64[0] = v606.m256i_i64[2];
                                                                                        v606.m256i_i32[2] = 8;
                                                                                        v606.m256i_i64[1] = new byte[8];
                                                                                        v641 = v641 + 1;
                                                                                        if (v606.m256i_i64[1] == 0) {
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
                                                    }
                                                    // goto LABEL_537;
                                                }
                                            }
                                            // goto LABEL_595;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_595:
            // label LABEL_596:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
