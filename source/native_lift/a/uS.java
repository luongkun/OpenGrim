package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/uS
public class uS extends xC {

    static int O; // I
    static int l; // I
    static int Z; // I
    private Aj J; // La/Aj;
    private bZ G; // La/bZ;
    private ri d; // La/ri;
    private ri a; // La/ri;
    private bN v; // La/bN;
    private AV c; // La/AV;
    private aZ o; // La/aZ;
    private NL z; // La/NL;
    private ov j; // La/ov;
    private t4 u; // La/t4;
    private C0h q; // La/C0h;
    private OC s; // La/OC;
    private lb w; // La/lb;
    private pH U; // La/pH;
    private C0K k; // La/C0K;
    private tt r; // La/tt;
    private int S; // I
    private static long b; // J
    private static String f; // Ljava/lang/String;
    private static long[] g; // [J
    private static ConcurrentMap h; // Ljava/util/concurrent/ConcurrentMap;
    private static Map n; // Ljava/util/Map;
    private static Object[] p; // [Ljava/lang/Object;
    private static String[] A; // [Ljava/lang/String;

    public uS() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef417f4880  (()V)
    // lift confidence: low
    public void W() {
            long v8;
            long v13;
            long v18;
            long v19;
            long v23;
            long v26;
            long v31;
            long v32;
            long v36;
            long v45;
            long v47;
            long v54;
            long v62;
            long v71;
            long v73;
            long v79;
            long v81;
            long v86;
            long v87;
            long v93;
            long v95;
            long v102;
            long v107;
            long v113;
            long v116;
            long v118;
            long v124;
            long v126;
            long v128;
            long v131;
            long v136;
            long v142;
            long v148;
            long v151;
            long v153;
            long v157;
            long v165;
            long v166;
            long v168;
            long v169;
            int v170;
            long v171;
            long v172;

        v8 = uS.b ^ 0x49E8BE41038B;
        v168 = uS.b ^ 0x49E8BE41038B;
        v169 = ((int)uS.b) ^ 0x38B;
        if (self == 0) {
            // goto LABEL_99;
        }
        super.W();
        v172 = uS.b ^ 0x13A2AA21218E;
        v168 = uS.b ^ 0x13A2AA21218E;
        if (((int)(NativeSupport.raw(14077, v165))) == 0) {
            v93 = Object.lookup();
            return;
            v95 = new Class[3];
            v95[0] = MethodHandles.Lookup.class;
            v95[1] = String.class;
            v95[2] = MethodType.class;
            v102 = MethodType.methodType();
            return;
            v166 = v93.findStatic();
            return;
            v107 = new Class[2];
            v113 = GetStaticObjectField(Long.class);
            v107[0] = v113;
            v107[1] = Long.TYPE;
            v116 = MethodType.methodType();
            v118 = new Object[3];
            v118[0] = v93;
            v118[1] = "a";
            v118[2] = v116;
            v165 = InternalUtil.invokeMethodHandle();
            v165 = InternalUtil.spreadOf();
            v124 = NewGlobalRef(v165);
            v165 = sub_46EF4360ED20(a1, 14077, v124);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        if (v23 == 0) {
            // goto LABEL_99;
        }
        v23.x(self);
        if (((int)(NativeSupport.raw(14079, v165))) == 0) {
            v126 = Object.lookup();
            return;
            v128 = new Class[3];
            v131 = env;
            NativeSupport.raw(a1, v128, 0, MethodHandles.Lookup.class);
            v128[1] = String.class;
            v128[2] = MethodType.class;
            v136 = MethodType.methodType();
            v171 = v126.findStatic();
            return;
            v142 = new Class[2];
            v148 = GetStaticObjectField(Long.class);
            v142[0] = v148;
            v142[1] = Long.TYPE;
            v151 = MethodType.methodType();
            v153 = new Object[3];
            v153[0] = v126;
            v153[1] = "a";
            v153[2] = v151;
            v165 = InternalUtil.invokeMethodHandle();
            v165 = InternalUtil.spreadOf();
            v157 = NewGlobalRef(v165);
            v165 = sub_46EF4360ED20(a1, 14079, v157);
        }
        v26 = new Object[2];
        v31 = Long.valueOf();
        v26[0] = v31;
        v32 = Long.valueOf();
        v26[1] = v32;
        v36 = InternalUtil.invokeSpread();
        if (v36 == 0) {
            // goto LABEL_99;
        }
        v36.l(self);
        if (self == 0) {
        }
        if (self.s == 0) {
            // goto LABEL_99;
        }
        self.s.K();
        v168 = (int)(v8 >>> 32);
        v169 = WORD1(v8);
        v170 = (int)v8;
        if (self == 0) {
            // goto LABEL_99;
        }
        self.z(v168);
        if (self == 0) {
        }
        if (self.U != 0) {
            self.U.M();
            if (((int)(NativeSupport.raw(14080, v165))) == 0) {
                v45 = Object.lookup();
                return;
                v47 = new Class[3];
                v47[0] = MethodHandles.Lookup.class;
                v47[1] = String.class;
                v47[2] = MethodType.class;
                v54 = MethodType.methodType();
                return;
                v45.findStatic();
                v62 = new Class[3];
                v62[0] = Object.class;
                v62[1] = Long.TYPE;
                v62[2] = Long.TYPE;
                v71 = MethodType.methodType();
                v73 = new Object[3];
                v73[0] = v45;
                v73[1] = "\u00c5";
                v73[2] = v71;
                v165 = InternalUtil.invokeMethodHandle();
                v165 = InternalUtil.spreadOf();
                v79 = NewGlobalRef(v165);
                v165 = sub_46EF4360ED20(a1, 14080, v79);
            }
            v81 = new Object[3];
            v81[0] = self.o;
            v86 = Long.valueOf();
            v81[1] = v86;
            v87 = Long.valueOf();
            v81[2] = v87;
            InternalUtil.invokeSpread();
        } else {
            // label LABEL_99:
        }
    }

    // native EA: 0x46ef417f69a0  ((La/Y5;)V)
    // lift confidence: low
    public void Q(Y5 arg0) {
        // assembly fallback; JNI calls observed: CallObjectMethodA x1, CallStaticObjectMethodA x3, CallVoidMethodA x5, ExceptionCheck x326, ExceptionClear x51, ExceptionOccurred x110, GetIntField x1, GetObjectField x7, GetStaticLongField x1, GetStaticObjectField x62, IsInstanceOf x51, IsSameObject x1, NewGlobalRef x29, NewObjectArray x118, NewStringUTF x58, SetObjectArrayElement x334, Throw x17, ThrowNew x23
        return;
    }

    // native EA: 0x46ef418090f0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void s(Object[] arg0) {
            byte v8;
            long v18;
            long v20;
            long v25;
            long v26;
            long v30;
            long v33;
            long v38;
            long v39;
            long v43;
            long v46;
            long v51;
            long v52;
            long v56;
            long v62;
            long v67;
            long v69;
            long v77;
            long v79;
            long v86;
            long v91;
            long v99;
            long v101;
            long v107;
            long v109;
            long v111;
            long v117;
            long v125;
            long v131;
            long v134;
            long v136;
            long v140;
            long v142;
            long v144;
            long v151;
            long v157;
            long v163;
            long v166;
            long v168;
            long v172;
            long v175;
            long v176;
            long v178;
            long v180;
            long v181;
            long v183;
            long v188;
            long v190;
            long v192;
            long v193;
            long v196;
            long v200;
            long v202;
            long v208;
            long v209;
            long v214;
            long v216;
            long v219;
            long v221;
            long v227;
            long v231;
            long v234;
            long v236;
            long v242;
            long v243;
            long v247;
            long v249;
            long v252;
            long v254;
            long v261;
            long v266;
            long v275;
            long v277;
            long v283;
            long v285;
            long v290;
            long v291;
            long v295;
            long v299;
            long v304;
            long v305;
            long v306;
            long v307;
            int v308;
            long v309;
            long v313;

        v307 = 0;
        if (arg0 == 0) {
            // goto LABEL_90;
        }
        if (arg0.length <= 0) {
            // goto LABEL_90;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_90:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_309;
        }
        v306 = arg0[0].longValue();
        v307 = 1;
        if (arg0 == 0) {
            // goto LABEL_309;
        }
        if ((((int)v307) >= arg0.length) || (((int)v307) < 0)) {
            // goto LABEL_310;
        }
        v306 = arg0[v307];
        if ((v306 instanceof tt) == 0) {
            // goto LABEL_310;
        }
        v18 = uS.b ^ v306;
        v313 = v18 ^ 0x28CC882079C2;
        v307 = ((int)v18) ^ 0x79C2;
        if (((int)(NativeSupport.raw(14081, v304))) == 0) {
            v77 = Object.lookup();
            return;
            v79 = new Class[3];
            v79[0] = MethodHandles.Lookup.class;
            v79[1] = String.class;
            v79[2] = MethodType.class;
            v86 = MethodType.methodType();
            v309 = v77.findStatic();
            return;
            v91 = new Class[2];
            v91[0] = Long.TYPE;
            v91[1] = Long.TYPE;
            v99 = MethodType.methodType();
            v101 = new Object[3];
            v101[0] = v77;
            v101[1] = "a";
            v101[2] = v99;
            v304 = InternalUtil.invokeMethodHandle();
            v304 = InternalUtil.spreadOf();
            v107 = NewGlobalRef(v304);
            v304 = sub_46EF4360ED20(a1, 14081, v107);
        }
        v20 = new Object[2];
        v25 = Long.valueOf();
        v20[0] = v25;
        v26 = Long.valueOf();
        v20[1] = v26;
        v30 = InternalUtil.invokeSpread();
        if (v30 == 0) {
            // goto LABEL_309;
        }
        v30.x(self);
        if (((int)(NativeSupport.raw(14083, v304))) == 0) {
            v109 = Object.lookup();
            return;
            v111 = new Class[3];
            v111[0] = MethodHandles.Lookup.class;
            v111[1] = String.class;
            v111[2] = MethodType.class;
            v117 = MethodType.methodType();
            return;
            v109.findStatic();
            v125 = new Class[2];
            v131 = GetStaticObjectField(Long.class);
            v125[0] = v131;
            v125[1] = Long.TYPE;
            v134 = MethodType.methodType();
            v136 = new Object[3];
            v136[0] = v109;
            v136[1] = "a";
            v136[2] = v134;
            v304 = InternalUtil.invokeMethodHandle();
            v304 = InternalUtil.spreadOf();
            v140 = NewGlobalRef(v304);
            v304 = sub_46EF4360ED20(a1, 14083, v140);
        }
        v33 = new Object[2];
        v38 = Long.valueOf();
        v33[0] = v38;
        v39 = Long.valueOf();
        v33[1] = v39;
        v43 = InternalUtil.invokeSpread();
        v305 = (int)(v43.booleanValue());
        if (((int)(NativeSupport.raw(14085, v304))) == 0) {
            v142 = Object.lookup();
            return;
            v144 = new Class[3];
            v144[0] = MethodHandles.Lookup.class;
            v144[1] = String.class;
            v144[2] = MethodType.class;
            v151 = MethodType.methodType();
            v309 = v142.findStatic();
            return;
            v157 = new Class[2];
            v163 = GetStaticObjectField(Long.class);
            v157[0] = v163;
            v157[1] = Long.TYPE;
            v166 = MethodType.methodType();
            v168 = new Object[3];
            v168[0] = v142;
            v168[1] = "a";
            v168[2] = v166;
            v304 = InternalUtil.invokeMethodHandle();
            v304 = InternalUtil.spreadOf();
            v172 = NewGlobalRef(v304);
            v304 = sub_46EF4360ED20(a1, 14085, v172);
        }
        v46 = new Object[2];
        v51 = Long.valueOf();
        v46[0] = v51;
        v52 = Long.valueOf();
        v46[1] = v52;
        v56 = InternalUtil.invokeSpread();
        if (v56 == 0) {
            // label LABEL_309:
            // label LABEL_310:
            return;
        }
        v56.l(self);
        if (self == 0) {
            v62 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_196;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_184;
            }
        }
        if (uS.class == 0) {
            // goto LABEL_178;
        }
        if (self.s == 0) {
            // goto LABEL_178;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_184;
        }
        if (OC.class == 0) {
            // goto LABEL_178;
        }
        if (self.K == 0) {
            // goto LABEL_178;
        }
        if (self.s != 0) {
            self.s.K();
            if (NativeSupport.hasException()) {
                // goto LABEL_184;
            }
            // label LABEL_68:
            if (self.U == 0) {
                // goto LABEL_184;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_184;
            }
            if (pH.class == 0) {
                // goto LABEL_184;
            }
            if (self.M == 0) {
                // goto LABEL_184;
            }
            if (self.U != 0) {
                self.U.M();
                if (NativeSupport.hasException()) {
                    // goto LABEL_184;
                }
                v306 = (int)(v313 >>> 32);
                v307 = WORD1(v313);
                v308 = (int)v313;
                if (uS.class == 0) {
                    // goto LABEL_184;
                }
                if (self.z == 0) {
                    // goto LABEL_184;
                }
                self.z(v306);
                v307 = v305;
                if (v305 == 0) {
                    // goto LABEL_191;
                }
                if (self == 0) {
                    v67 = env;
                    if (NullPointerException.class == 0) {
                        v69 = NativeSupport.raw(a1);
                        // goto LABEL_186;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_86;
                    }
                }
                // label LABEL_86:
                v69 = NativeSupport.exceptionOccurred();
                // label LABEL_186:
                v183 = env;
                if ((NativeSupport.raw(a1, v69, Pl.class)) == 0) {
                    if ((v69 instanceof Pl) == 0) {
                        // goto LABEL_240;
                    }
                    // goto LABEL_268;
                }
                // goto LABEL_200;
                NativeSupport.raw(a1);
                // label LABEL_240:
                Throw(v69);
                return;
                if (v306 == 0) {
                    v306 = 0;
                } else {
                    // label LABEL_191:
                    if (v306 == 0) {
                        return;
                    }
                    v306 = v306.E();
                }
                self.S = (int)v306;
                return;
                // goto LABEL_184;
            }
            v180 = env;
            if (NullPointerException.class == 0) {
                v181 = NativeSupport.raw(a1);
                // label LABEL_198:
                v188 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v181, Pl.class)) != 0) {
                        // goto LABEL_200;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                // goto LABEL_240;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_184:
            v181 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
            // goto LABEL_178;
            v62 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_184;
            }
            // goto LABEL_68;
        } else {
            v62 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_178:
            v175 = NativeSupport.exceptionOccurred();
            // goto LABEL_179;
        }
        // label LABEL_196:
        v175 = NativeSupport.raw(a1);
        // label LABEL_179:
        v178 = env;
        if (Pl.class == 0) {
            // label LABEL_313:
            NativeSupport.raw(a1);
            // goto LABEL_240;
        }
        if ((NativeSupport.raw(a1, v175, Pl.class)) == 0) {
            // goto LABEL_240;
        }
        // label LABEL_200:
        if (((int)(NativeSupport.raw(14087, v304))) != 0) {
            // goto LABEL_248;
        }
        if (Object.class == 0) {
            // goto LABEL_265;
        }
        if (lookup == 0) {
            // goto LABEL_265;
        }
        v190 = Object.lookup();
        // goto LABEL_265;
        v192 = env;
        if (Class.class == 0) {
            // goto LABEL_262;
        }
        v193 = NativeSupport.raw(a1, 3, Class.class, 0);
        v192 = env;
        // label LABEL_262:
        v231 = NativeSupport.raw(a1);
        // goto LABEL_266;
        NativeSupport.raw(a1, v193, 2, v196);
        if (methodType == 0) {
            // goto LABEL_265;
        }
        v200 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_265;
        }
        // goto LABEL_265;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_265;
        }
        v202 = env;
        if (self.findStatic == 0) {
            v231 = NativeSupport.raw(a1);
            // goto LABEL_266;
        }
        v299 = NativeSupport.raw(a1, aBxes);
        v190.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_265;
        }
        if (Pl.class == 0) {
            v176 = NativeSupport.exceptionOccurred();
            // goto LABEL_240;
        }
        v208 = env;
        if (Class.class == 0) {
            // goto LABEL_244;
        }
        v209 = NativeSupport.raw(a1, 3, Class.class, 0, v299, v200, MethodHandles.Lookup.class);
        v208 = env;
        if (Object.class == 0) {
            // goto LABEL_244;
        }
        NativeSupport.raw(a1, v209, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_228;
        }
        v214 = env;
        if (Long.TYPE == 0) {
            v227 = NativeSupport.raw(a1);
            // goto LABEL_245;
        }
        v216 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v209[1] = v216;
        v209[2] = Long.TYPE;
        // label LABEL_228:
        // label LABEL_245:
        if ((v227 instanceof Pl) == 0) {
            Throw(v227);
            return;
        }
        // goto LABEL_269;
        v208 = env;
        if (Object.class == 0) {
            // label LABEL_244:
            v227 = NativeSupport.raw(a1);
            // goto LABEL_245;
        }
        v221 = NativeSupport.raw(a1, 3, Object.class, 0, v209);
        v221[0] = v190;
        v221[1] = "a";
        v221[2] = v219;
        if (InternalUtil.class == 0) {
            // goto LABEL_228;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_228;
        }
        v304 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_228;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_228;
        }
        v304 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_228;
        }
        v234 = NewGlobalRef(v304);
        v304 = sub_46EF4360ED20(a1, 14087, v234);
        // label LABEL_248:
        v192 = env;
        if (Object.class == 0) {
            // goto LABEL_262;
        }
        v236 = NativeSupport.raw(a1, 3, Object.class, 0);
        v236[0] = v227;
        if (Long.class == 0) {
            // goto LABEL_265;
        }
        if (Long.class == 0) {
            // goto LABEL_265;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_265;
        }
        v242 = Long.valueOf();
        v236[1] = v242;
        if (NativeSupport.hasException()) {
            // goto LABEL_265;
        }
        v243 = Long.valueOf();
        v236[2] = v243;
        if (NativeSupport.hasException()) {
            // goto LABEL_265;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_265;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_265;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_265;
        }
        v247 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_265;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_265;
        }
        if (v247 != 0) {
            Throw();
            // label LABEL_265:
            v231 = NativeSupport.exceptionOccurred();
            // goto LABEL_266;
        }
        v249 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_265;
        v231 = NativeSupport.raw(a1);
        // label LABEL_266:
        v178 = env;
        if (Pl.class == 0) {
            // goto LABEL_313;
        }
        if ((NativeSupport.raw(a1, v231, Pl.class)) == 0) {
            // goto LABEL_240;
        }
        // label LABEL_268:
        // label LABEL_269:
        if (((int)(NativeSupport.raw(14089, v304))) == 0) {
            v252 = Object.lookup();
            return;
            v254 = new Class[3];
            v254[0] = MethodHandles.Lookup.class;
            v254[1] = String.class;
            v254[2] = MethodType.class;
            v261 = MethodType.methodType();
            return;
            v252.findStatic();
            return;
            v266 = new Class[3];
            v266[0] = Object.class;
            v266[1] = Long.TYPE;
            v266[2] = Long.TYPE;
            v275 = MethodType.methodType();
            v277 = new Object[3];
            v277[0] = v252;
            v277[1] = "a";
            v277[2] = v275;
            v304 = InternalUtil.invokeMethodHandle();
            v304 = InternalUtil.spreadOf();
            v283 = NewGlobalRef(v304);
            v304 = sub_46EF4360ED20(a1, 14089, v283);
        }
        v285 = new Object[3];
        v285[0] = v231;
        v290 = Long.valueOf();
        v285[1] = v290;
        v291 = Long.valueOf();
        v285[2] = v291;
        v295 = InternalUtil.invokeSpread();
        if (v295 != 0) {
            Throw();
            return;
        }
        // goto LABEL_309;
    }

    // native EA: 0x46ef4180ca00  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean H(Object[] arg0) {
            byte v11;
            long v15;
            long v22;
            long v24;
            long v29;
            long v30;
            long v34;
            long v37;
            long v42;
            long v43;
            long v47;
            long v49;
            long v54;
            long v55;
            long v59;
            long v64;
            long v65;
            long v66;
            long v68;
            long v71;
            long v72;
            long v78;
            long v79;
            long v83;
            long v86;
            long v88;
            long v95;
            long v103;
            long v109;
            long v112;
            long v114;
            long v120;
            long v122;
            long v124;
            long v130;
            long v135;
            long v138;
            long v146;
            long v148;
            long v152;
            long v154;
            long v156;
            long v162;
            long v167;
            long v170;
            long v178;
            long v180;
            long v184;
            byte v185;
            long v187;
            long v188;
            long v192;
            long v193;
            long v199;
            long v200;
            long v205;
            long v212;
            long v214;
            long v220;
            long v221;
            long v226;
            long v228;
            long v231;
            long v233;
            long v239;
            long v241;
            long v243;
            long v248;
            long v249;
            long v251;
            long v253;
            long v260;
            long v265;
            long v274;
            long v276;
            long v282;
            long v283;
            long v290;
            long v292;
            long v295;
            long v303;
            long v308;
            long v309;
            Object[] v310 = new Object[7];
            long v311;

        if (arg0 == 0) {
            // goto LABEL_72;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_73;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // label LABEL_77:
            // label LABEL_73:
            // goto LABEL_74;
        }
        if (arg0[1] == 0) {
            // goto LABEL_72;
        }
        v15 = arg0[1].longValue();
        if (arg0 == 0) {
            // label LABEL_72:
            // goto LABEL_73;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof wX) == 0) {
            // goto LABEL_77;
        }
        v22 = uS.b ^ v15;
        if (((int)(NativeSupport.raw(14092, v308))) == 0) {
            v86 = Object.lookup();
            return false;
            v88 = new Class[3];
            v88[0] = MethodHandles.Lookup.class;
            v88[1] = String.class;
            v88[2] = MethodType.class;
            v95 = MethodType.methodType();
            v86.findStatic();
            v103 = new Class[2];
            v109 = GetStaticObjectField(Long.class);
            v103[0] = v109;
            v103[1] = Long.TYPE;
            v112 = MethodType.methodType();
            v114 = new Object[3];
            v114[0] = v86;
            v114[1] = "a";
            v114[2] = v112;
            v308 = InternalUtil.invokeMethodHandle();
            v308 = InternalUtil.spreadOf();
            v120 = NewGlobalRef(v308);
            v308 = sub_46EF4360ED20(a1, 14092, v120);
        }
        v24 = new Object[2];
        v29 = Long.valueOf();
        v24[0] = v29;
        v30 = Long.valueOf();
        v24[1] = v30;
        v34 = InternalUtil.invokeSpread();
        v309 = (int)(v34.booleanValue());
        if (((int)(NativeSupport.raw(14093, v308))) == 0) {
            v122 = Object.lookup();
            return false;
            v124 = new Class[3];
            v124[0] = MethodHandles.Lookup.class;
            v124[1] = String.class;
            v124[2] = MethodType.class;
            v130 = MethodType.methodType();
            return false;
            v122.findStatic();
            return false;
            v135 = new Class[3];
            v138 = env;
            NativeSupport.raw(a1, v135, 0, Object.class);
            v135[1] = Long.TYPE;
            v135[2] = Long.TYPE;
            v146 = MethodType.methodType();
            v148 = new Object[3];
            v148[0] = v122;
            v148[1] = "a";
            v148[2] = v146;
            v308 = InternalUtil.invokeMethodHandle();
            v308 = InternalUtil.spreadOf();
            v152 = NewGlobalRef(v308);
            v308 = sub_46EF4360ED20(a1, 14093, v152);
        }
        v37 = new Object[3];
        v37[0] = arg0[0];
        v42 = Long.valueOf();
        v37[1] = v42;
        v43 = Long.valueOf();
        v37[2] = v43;
        v47 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(14095, v308))) == 0) {
            v154 = Object.lookup();
            return false;
            v156 = new Class[3];
            v156[0] = MethodHandles.Lookup.class;
            v156[1] = String.class;
            v156[2] = MethodType.class;
            v162 = MethodType.methodType();
            return false;
            v154.findStatic();
            return false;
            v167 = new Class[3];
            v170 = env;
            NativeSupport.raw(a1, v167, 0, Object.class);
            v167[1] = Long.TYPE;
            v167[2] = Long.TYPE;
            v178 = MethodType.methodType();
            v180 = new Object[3];
            v180[0] = v154;
            v180[1] = "\u00c5";
            v180[2] = v178;
            v308 = InternalUtil.invokeMethodHandle();
            v308 = InternalUtil.spreadOf();
            v184 = NewGlobalRef(v308);
            v308 = sub_46EF4360ED20(a1, 14095, v184);
        }
        v49 = new Object[3];
        v49[0] = v47;
        v54 = Long.valueOf();
        v49[1] = v54;
        v55 = Long.valueOf();
        v49[2] = v55;
        v59 = InternalUtil.invokeSpread();
        if (v59 == 0) {
            return false;
        }
        if (lk.class == 0) {
            // goto LABEL_55;
        }
        if (lk.class == 0) {
            // goto LABEL_55;
        }
        v64 = env;
        if (lk.L == 0) {
            // label LABEL_257:
            v65 = NativeSupport.raw(a1);
            // goto LABEL_56;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_55;
        }
        if (Object.class == 0) {
            // goto LABEL_55;
        }
        // goto LABEL_55;
        v311 = 4;
        if (0 == 0) {
            // goto LABEL_255;
        }
        0[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_55;
        }
        v192 = NativeSupport.raw(a1, lk.class, lk.L);
        v193 = NativeSupport.raw(a1, lk.class, lk.L);
        if ((NativeSupport.raw(a1, lk.class, lk.L)) == 0) {
            // goto LABEL_255;
        }
        v193[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // label LABEL_55:
            v65 = NativeSupport.exceptionOccurred();
            // goto LABEL_56;
        }
        if (v59 == 0) {
            // label LABEL_255:
            v64 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_55;
            // goto LABEL_257;
        }
        v59[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_55;
        }
        if (Long.class == 0) {
            // goto LABEL_55;
        }
        if (Long.class == 0) {
            // goto LABEL_55;
        }
        v199 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_55;
        }
        v200 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] v22 ^ 0x61CDAD4FCC90[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_55;
        }
        if (arg0[0] != 0) {
            arg0[0][0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_55;
            }
            if (uS.class == 0) {
                // goto LABEL_55;
            }
            if (self.m == 0) {
                // goto LABEL_55;
            }
            v309 = self.m(arg0[0]);
            return false;
            // goto LABEL_55;
        }
        // goto LABEL_255;
        v65 = NativeSupport.raw(a1);
        // label LABEL_56:
        v68 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_161;
        }
        if ((NativeSupport.raw(a1, v65, Pl.class)) == 0) {
            v185 = v65 instanceof Pl;
            // goto LABEL_215;
        }
        if (((int)(NativeSupport.raw(14097, v308))) != 0) {
            // label LABEL_59:
            v71 = env;
            v72 = NativeSupport.raw(a1, 3, Object.class, 0, v49);
            v72[0] = v65;
            v78 = Long.valueOf();
            v72[1] = v78;
            v79 = Long.valueOf();
            v72[2] = v79;
            v83 = InternalUtil.invokeSpread();
            if (v83 != 0) {
                Throw();
            } else {
                v292 = env;
                if (NullPointerException.class == 0) {
                    v188 = NativeSupport.raw(a1);
                    // goto LABEL_213;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_166;
            // label LABEL_212:
            v188 = NativeSupport.raw(a1);
            // goto LABEL_213;
        }
        v187 = Object.lookup();
        v71 = env;
        if (Class.class == 0) {
            // goto LABEL_212;
        }
        v205 = NativeSupport.raw(a1, 3, Class.class, 0);
        v71 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_212;
        }
        NativeSupport.raw(a1, v205, 0, MethodHandles.Lookup.class);
        v71 = env;
        if (String.class == 0) {
            // goto LABEL_212;
        }
        NativeSupport.raw(a1, v205, 1, String.class);
        v71 = env;
        if (MethodType.class == 0) {
            // goto LABEL_212;
        }
        NativeSupport.raw(a1, v205, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_166;
        }
        v212 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_166;
        }
        // goto LABEL_166;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_166;
        }
        v214 = env;
        if (self.findStatic == 0) {
            v188 = NativeSupport.raw(a1);
            // goto LABEL_213;
        }
        v303 = NativeSupport.raw(a1, aBxes);
        v187.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_166;
        }
        v220 = env;
        v221 = NativeSupport.raw(a1, 3, Class.class, 0, v303, v212, MethodHandles.Lookup.class);
        v220 = env;
        NativeSupport.raw(a1, v221, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_211;
        }
        v226 = env;
        if (Long.TYPE == 0) {
            v239 = NativeSupport.raw(a1);
            // goto LABEL_271;
        }
        v228 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v221[1] = v228;
        v221[2] = Long.TYPE;
        // label LABEL_211:
        // label LABEL_271:
        if ((v239 instanceof Pl) == 0) {
            v283 = env;
            // goto LABEL_254;
        }
        // goto LABEL_217;
        v220 = env;
        v233 = NativeSupport.raw(a1, 3, Object.class, 0, v221);
        v233[0] = v187;
        v233[1] = "a";
        v233[2] = v231;
        v308 = InternalUtil.invokeMethodHandle();
        v308 = InternalUtil.spreadOf();
        v295 = NewGlobalRef(v308);
        v308 = sub_46EF4360ED20(a1, 14097, v295);
        // goto LABEL_59;
        // goto LABEL_211;
        v239 = NativeSupport.raw(a1);
        // goto LABEL_271;
        v66 = NativeSupport.exceptionOccurred();
        // label LABEL_161:
        // label LABEL_253:
        v283 = env;
        // label LABEL_254:
        NativeSupport.raw(a1, v66);
        return false;
        // label LABEL_166:
        v188 = NativeSupport.exceptionOccurred();
        // label LABEL_213:
        v241 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_253;
        }
        v185 = NativeSupport.raw(a1, v188, Pl.class);
        // label LABEL_215:
        if (v185 == 0) {
            // goto LABEL_253;
        }
        // label LABEL_217:
        if (((int)(NativeSupport.raw(14099, v308))) == 0) {
            v251 = Object.lookup();
            return false;
            v253 = new Class[3];
            v253[0] = MethodHandles.Lookup.class;
            v253[1] = String.class;
            v253[2] = MethodType.class;
            v260 = MethodType.methodType();
            return false;
            v251.findStatic();
            return false;
            v265 = new Class[3];
            v265[0] = Object.class;
            v265[1] = Long.TYPE;
            v265[2] = Long.TYPE;
            v274 = MethodType.methodType();
            v276 = new Object[3];
            v276[0] = v251;
            v276[1] = "a";
            v276[2] = v274;
            v308 = InternalUtil.invokeMethodHandle();
            v308 = InternalUtil.spreadOf();
            v282 = NewGlobalRef(v308);
            v308 = sub_46EF4360ED20(a1, 14099, v282);
        }
        v243 = new Object[3];
        v243[0] = v188;
        v248 = Long.valueOf();
        v243[1] = v248;
        v249 = Long.valueOf();
        v243[2] = v249;
        v290 = InternalUtil.invokeSpread();
        if (v290 != 0) {
            v283 = env;
            // goto LABEL_254;
        }
        // label LABEL_74:
    }

    // native EA: 0x46ef4180ff40  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean l(Object[] arg0) {
            byte v12;
            long v19;
            long v21;
            long v26;
            long v27;
            long v31;
            long v34;
            long v39;
            long v40;
            long v44;
            long v46;
            long v51;
            long v52;
            long v56;
            long v58;
            long v63;
            long v64;
            long v67;
            long v69;
            long v76;
            long v84;
            long v90;
            long v93;
            long v95;
            long v101;
            long v103;
            long v105;
            long v111;
            long v116;
            long v122;
            long v125;
            long v127;
            long v131;
            long v133;
            long v135;
            long v141;
            long v146;
            long v149;
            long v157;
            long v159;
            long v163;
            long v165;
            long v167;
            long v173;
            long v178;
            long v187;
            long v189;
            long v193;
            long v197;
            long v201;
            long v203;
            long v210;
            long v215;
            long v225;
            long v227;
            long v233;
            long v235;
            long v240;
            long v241;
            long v245;
            int v252;
            long v255;
            long v257;
            long v258;
            long v265;
            long v267;
            long v273;
            long v275;
            long v276;
            long v281;
            long v284;
            long v286;
            long v292;
            long v294;
            long v295;
            long v301;
            long v302;
            long v306;
            long v308;
            long v309;
            long v311;
            long v313;
            long v315;
            long v316;
            long v319;
            long v323;
            long v325;
            long v331;
            long v332;
            long v337;
            long v339;
            long v342;
            long v344;
            long v350;
            long v351;
            long v356;
            int v362;
            int v363;
            long v371;
            int v373;
            int v374;
            int v375;
            long v379;
            int v381;
            long v384;
            long v387;
            long v390;
            long v392;
            long v393;
            long v396;
            long v400;
            long v402;
            long v408;
            long v409;
            long v414;
            long v416;
            long v419;
            long v421;
            long v427;
            long v431;
            long v433;
            long v434;
            long v437;
            long v441;
            long v443;
            long v449;
            long v450;
            long v455;
            long v457;
            long v460;
            long v462;
            long v468;
            long v469;
            long v471;
            long v472;
            long v478;
            long v479;
            long v481;
            long v483;
            long v484;
            long v486;
            long v487;
            long v491;
            long v493;
            long v500;
            long v505;
            long v514;
            long v516;
            long v522;
            long v524;
            long v529;
            long v530;
            long v534;
            long v535;
            long v537;
            long v539;
            long v545;
            long v546;
            long v550;
            long v551;
            long v554;
            long v556;
            long v562;
            long v563;
            long v567;
            long v568;
            long v571;
            byte v575;
            long v577;
            long v578;
            long v582;
            long v586;
            long v588;
            long v595;
            long v600;
            long v609;
            long v611;
            long v617;
            long v619;
            long v624;
            long v625;
            long v629;
            long v639;
            long v641;
            long v643;
            long v650;
            long v651;
            long v652;
            long v654;
            long v655;
            long v658;

        v651.m512i_i64[0] = arg0;
        v651.m512i_i64[1] = arg0;
        v651.m512i_i32[4] = 0;
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_58;
        }
        v651.m512i_i64[1] = arg0[0];
        if ((arg0[0] instanceof wX) == 0) {
            // label LABEL_8:
            // goto LABEL_58;
        }
        v651.m512i_i64[1] = arg0;
        v651.m512i_i32[4] = 1;
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        v651.m512i_i64[1] = arg0[1];
        v12 = arg0[1] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_8;
        }
        if (v651.m512i_i64[1] == 0) {
            // goto LABEL_57;
        }
        v651.m512i_i64[1] = v651.m512i_i64[1].longValue();
        v651.m512i_i64[0] = uS.b;
        v19 = v651.m512i_i64[0] ^ v651.m512i_i64[1];
        v651.m512i_i64[2] = 0x5199612305E3;
        v651.m512i_i64[0] = 0x749CCD3AED19E74C;
        v651.m512i_i64[1] = v19;
        if (((int)(NativeSupport.raw(14101, v650))) == 0) {
            v67 = Object.lookup();
            return false;
            v69 = new Class[3];
            v69[0] = MethodHandles.Lookup.class;
            v69[1] = String.class;
            v69[2] = MethodType.class;
            v76 = MethodType.methodType();
            v67.findStatic();
            v84 = new Class[2];
            v90 = GetStaticObjectField(Long.class);
            v84[0] = v90;
            v84[1] = Long.TYPE;
            v93 = MethodType.methodType();
            v95 = new Object[3];
            v95[0] = v67;
            v95[1] = "a";
            v95[2] = v93;
            v650 = InternalUtil.invokeMethodHandle();
            v650 = InternalUtil.spreadOf();
            v101 = NewGlobalRef(v650);
            v650 = sub_46EF4360ED20(a1, 14101, v101);
        }
        v21 = new Object[2];
        v26 = Long.valueOf();
        v21[0] = v26;
        v27 = Long.valueOf();
        v21[1] = v27;
        v31 = InternalUtil.invokeSpread();
        v651.m512i_i32[0] = (int)(v31.booleanValue());
        v651.m512i_i64[1] = 0x749436F30AD15BE7;
        v651.m512i_i64[2] = v19;
        if (((int)(NativeSupport.raw(14102, v650))) == 0) {
            v103 = Object.lookup();
            return false;
            v105 = new Class[3];
            v105[0] = MethodHandles.Lookup.class;
            v105[1] = String.class;
            v105[2] = MethodType.class;
            v111 = MethodType.methodType();
            return false;
            v655 = v103.findStatic();
            return false;
            v116 = new Class[2];
            v122 = GetStaticObjectField(Long.class);
            v116[0] = v122;
            v116[1] = Long.TYPE;
            v125 = MethodType.methodType();
            v127 = new Object[3];
            v127[0] = v103;
            v127[1] = "A";
            v127[2] = v125;
            v650 = InternalUtil.invokeMethodHandle();
            v650 = InternalUtil.spreadOf();
            v131 = NewGlobalRef(v650);
            v650 = sub_46EF4360ED20(a1, 14102, v131);
        }
        v34 = new Object[2];
        v39 = Long.valueOf();
        v34[0] = v39;
        v40 = Long.valueOf();
        v34[1] = v40;
        v44 = InternalUtil.invokeSpread();
        v651.m512i_i64[1] = v44;
        v651.m512i_i64[2] = 0x7498530E6B6C7BCE;
        v651.m512i_i64[3] = v19;
        if (((int)(NativeSupport.raw(14104, v650))) == 0) {
            v133 = Object.lookup();
            return false;
            v135 = new Class[3];
            v135[0] = MethodHandles.Lookup.class;
            v135[1] = String.class;
            v135[2] = MethodType.class;
            v141 = MethodType.methodType();
            return false;
            v133.findStatic();
            return false;
            v146 = new Class[3];
            v149 = env;
            NativeSupport.raw(a1, v146, 0, Object.class);
            v146[1] = Long.TYPE;
            v146[2] = Long.TYPE;
            v157 = MethodType.methodType();
            v159 = new Object[3];
            v159[0] = v133;
            v159[1] = "\u00c5";
            v159[2] = v157;
            v650 = InternalUtil.invokeMethodHandle();
            v650 = InternalUtil.spreadOf();
            v163 = NewGlobalRef(v650);
            v650 = sub_46EF4360ED20(a1, 14104, v163);
        }
        v46 = new Object[3];
        v46[0] = v651.m512i_i64[1];
        v51 = Long.valueOf();
        v46[1] = v51;
        v52 = Long.valueOf();
        v46[2] = v52;
        v56 = InternalUtil.invokeSpread();
        v651.m512i_i64[1] = v56;
        v651.m512i_i64[2] = 0x749238F0A71E01DA;
        v651.m512i_i64[3] = v19;
        if (((int)(NativeSupport.raw(14106, v650))) == 0) {
            v165 = Object.lookup();
            return false;
            v167 = new Class[3];
            v167[0] = MethodHandles.Lookup.class;
            v167[1] = String.class;
            v167[2] = MethodType.class;
            v173 = MethodType.methodType();
            return false;
            v655 = v165.findStatic();
            return false;
            v178 = new Class[3];
            v178[0] = Object.class;
            v178[1] = Long.TYPE;
            v178[2] = Long.TYPE;
            v187 = MethodType.methodType();
            v189 = new Object[3];
            v189[0] = v165;
            v189[1] = "a";
            v189[2] = v187;
            v650 = InternalUtil.invokeMethodHandle();
            v650 = InternalUtil.spreadOf();
            v193 = NewGlobalRef(v650);
            v650 = sub_46EF4360ED20(a1, 14106, v193);
        }
        v58 = new Object[3];
        v58[0] = v651.m512i_i64[1];
        v63 = Long.valueOf();
        v58[1] = v63;
        v64 = Long.valueOf();
        v58[2] = v64;
        v197 = InternalUtil.invokeSpread();
        v651.m512i_i64[1] = v197;
        v651.m512i_i64[2] = arg0;
        v651.m512i_i32[6] = 2;
        if ((v651.m512i_i32[6] >= arg0.length) || (v651.m512i_i32[6] < 0)) {
            // goto LABEL_610;
        }
        v651.m512i_i64[2] = arg0[length];
        if ((v651.m512i_i64[2] instanceof CNH) == 0) {
            // goto LABEL_309;
        }
        v651.m512i_i64[3] = 0x7497B6CD491D10F6;
        v651.m512i_i64[4] = v19;
        if (((int)(NativeSupport.raw(14107, v650))) == 0) {
            v201 = Object.lookup();
            return false;
            v203 = new Class[3];
            v203[0] = MethodHandles.Lookup.class;
            v203[1] = String.class;
            v203[2] = MethodType.class;
            v210 = MethodType.methodType();
            return false;
            v654 = v201.findStatic();
            return false;
            v215 = new Class[4];
            v215[0] = Object.class;
            v215[1] = Object.class;
            v215[2] = Long.TYPE;
            v215[3] = Long.TYPE;
            v225 = MethodType.methodType();
            v227 = new Object[3];
            v227[0] = v201;
            v227[1] = "\u00c5";
            v227[2] = v225;
            v650 = InternalUtil.invokeMethodHandle();
            v650 = InternalUtil.spreadOf();
            v233 = NewGlobalRef(v650);
            v650 = sub_46EF4360ED20(a1, 14107, v233);
        }
        v235 = new Object[4];
        v235[0] = v651.m512i_i64[1];
        v235[1] = v651.m512i_i64[2];
        v240 = Long.valueOf();
        v235[2] = v240;
        v241 = Long.valueOf();
        v235[3] = v241;
        v245 = InternalUtil.invokeSpread();
        v651.m512i_i64[1] = v245;
        if ((v651.m512i_i64[1] instanceof C01) == 0) {
            // label LABEL_309:
            // goto LABEL_610;
        }
        v655 = v651.m512i_i32[0];
        v651.m512i_i64[0] = self;
        v651.m512i_i64[1] = arg0[0];
        v651.m512i_i64[2] = v19 ^ 0x4E94D807C803;
        v651.m512i_i32[6] = 2;
        v651.m512i_i64[3] = new Object[v651.m512i_u32[6]];
        if (v651.m512i_i64[3] == 0) {
            return false;
        }
        *(v651.m512i_u64[3]) = *(v651.m512i_u64[2]);
        v651.m512i_i64[2] = v651.m512i_i64[4];
        *(v651.m512i_u64[4]) = *(v651.m512i_u64[3]);
        v651.m512i_i64[3] = v651.m512i_i64[5];
        v651.m512i_i64[4] = Long.valueOf(v651.m512i_u64[4]);
        v651.m512i_i32[10] = 1;
        v651.m512i_i64[4] = v651.m512i_i64[5];
        v651.m512i_i64[5] = v651.m512i_i64[4];
        v651.m512i_i64[3][0] = /*value unresolved*/ null;
        *(v651.m512i_u64[2]) = *(v651.m512i_u64[1]);
        v252 = *(v651.m512i_u64[2]);
        v651.m512i_i64[1] = v651.m512i_i64[3];
        v651.m512i_i64[2] = v651.m512i_i64[3];
        v651.m512i_i32[8] = 0;
        v651.m512i_i64[3] = v651.m512i_i64[4];
        v651.m512i_i64[4] = v252;
        if (v651.m512i_i64[1] == 0) {
            // goto LABEL_609;
        }
        *((v252) + 1)[0] = /*value unresolved*/ null;
        if (v651.m512i_i64[0] == 0) {
            // label LABEL_609:
            // label LABEL_610:
            // label LABEL_59:
            return false;
        }
        v651.m512i_i64[0] = v651.m512i_i64[0].Y(v651.m512i_u64[1]);
        v651.m512i_i64[0] = v651.m512i_i64[1];
        if ((((int)v655) != 0) && (v651.m512i_i64[1] == 0)) {
            return false;
        }
        v651.m512i_i64[1] = 0x749DA9671A05585A;
        v651.m512i_i64[2] = v19;
        if (((int)(NativeSupport.raw(14110, v650))) != 0) {
            // goto LABEL_261;
        }
        if (Object.class == 0) {
            // goto LABEL_274;
        }
        if (lookup == 0) {
            // goto LABEL_274;
        }
        v255 = Object.lookup();
        // goto LABEL_274;
        v257 = env;
        if (Class.class == 0) {
            // goto LABEL_306;
        }
        v258 = NativeSupport.raw(a1, 3, Class.class, 0);
        v257 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_306;
        }
        NativeSupport.raw(a1, v258, 0, MethodHandles.Lookup.class);
        v257 = env;
        if (String.class == 0) {
            // goto LABEL_306;
        }
        NativeSupport.raw(a1, v258, 1, String.class);
        v257 = env;
        if (MethodType.class == 0) {
            // goto LABEL_306;
        }
        NativeSupport.raw(a1, v258, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_274;
        }
        v265 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_274;
        }
        // goto LABEL_274;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_274;
        }
        v267 = env;
        if (self.findStatic == 0) {
            v308 = NativeSupport.raw(a1);
            // label LABEL_275:
            v311 = env;
            if (Pl.class == 0) {
                // label LABEL_562:
                NativeSupport.raw(a1);
                // goto LABEL_563;
            }
            if ((NativeSupport.raw(a1, v308, Pl.class)) != 0) {
                // goto LABEL_277;
            }
            // label LABEL_563:
            v535 = env;
            // goto LABEL_564;
        }
        NativeSupport.raw(a1, aBxes);
        v658 = v255.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_274;
        }
        if (Boolean.class == 0) {
            // goto LABEL_274;
        }
        v273 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_310;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v257 = env;
        // label LABEL_306:
        v308 = NativeSupport.raw(a1);
        // goto LABEL_275;
        NativeSupport.raw(a1, v275, 0, v276);
        if (Long.class == 0) {
            // label LABEL_274:
            v308 = NativeSupport.exceptionOccurred();
            // goto LABEL_275;
        }
        v273 = env;
        if (Long.TYPE == 0) {
            // label LABEL_310:
            v308 = NativeSupport.raw(a1);
            // goto LABEL_275;
        }
        v281 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v275[1] = v281;
        v275[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_274;
        }
        v284 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_274;
        }
        v257 = env;
        if (Object.class == 0) {
            // goto LABEL_306;
        }
        v286 = NativeSupport.raw(a1, 3, Object.class, 0, v275, v265);
        v286[0] = v255;
        v286[1] = "\u00c5";
        v286[2] = v284;
        if (InternalUtil.class == 0) {
            // goto LABEL_274;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_274;
        }
        v650 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_274;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_274;
        }
        v650 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_274;
        }
        v292 = NewGlobalRef(v650);
        v650 = sub_46EF4360ED20(a1, 14110, v292);
        // label LABEL_261:
        v294 = env;
        v295 = NativeSupport.raw(a1, 3, Object.class, 0);
        v295[0] = v651.m512i_i64[0];
        if (Long.class == 0) {
            // goto LABEL_274;
        }
        if (Long.class == 0) {
            // goto LABEL_274;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_274;
        }
        v301 = Long.valueOf();
        v295[1] = v301;
        if (NativeSupport.hasException()) {
            // goto LABEL_274;
        }
        v302 = Long.valueOf();
        v295[2] = v302;
        if (NativeSupport.hasException()) {
            // goto LABEL_274;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_274;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_274;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_274;
        }
        v306 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_274;
        }
        if (Boolean.class == 0) {
            // goto LABEL_274;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_274;
        }
        v651.m512i_i32[0] = (int)(v306.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_274;
        }
        if (((int)v655) == 0) {
            return false;
        }
        if (v651.m512i_i32[0] != 0) {
            return false;
        }
        if (v651.m512i_i64[0] == 0) {
            return false;
        }
        v651.m512i_i64[0] = arg0[0];
        v651.m512i_i64[1] = v651.m512i_i64[0];
        v651.m512i_i64[2] = v19 ^ 0x27825BE4234;
        v651.m512i_i32[6] = 3;
        v651.m512i_i64[3] = new Object[v651.m512i_u32[6]];
        if (v651.m512i_i64[3] == 0) {
            return false;
        }
        *(v651.m512i_u64[3]) = *(v651.m512i_u64[2]);
        v651.m512i_i64[2] = v651.m512i_i64[4];
        *(v651.m512i_u64[4]) = *(v651.m512i_u64[3]);
        v651.m512i_i64[3] = v651.m512i_i64[5];
        v651.m512i_i64[4] = Long.valueOf(v651.m512i_u64[4]);
        v651.m512i_i32[10] = 2;
        v651.m512i_i64[4] = v651.m512i_i64[5];
        v651.m512i_i64[5] = v651.m512i_i64[4];
        v651.m512i_i64[3][0] = /*value unresolved*/ null;
        *(v651.m512i_u64[2]) = *(v651.m512i_u64[1]);
        v362 = *(v651.m512i_u64[2]);
        v651.m512i_i64[1] = v651.m512i_i64[3];
        v651.m512i_i64[2] = v651.m512i_i64[3];
        v651.m512i_i32[8] = 1;
        v651.m512i_i64[3] = v651.m512i_i64[4];
        v651.m512i_i64[4] = v362;
        if (v651.m512i_i64[1] == 0) {
            // goto LABEL_493;
        }
        *((v362) + 1)[0] = /*value unresolved*/ null;
        *(v651.m512i_u64[1]) = *v651.m512i_i8;
        v363 = *(v651.m512i_u64[1]);
        v651.m512i_i64[0] = v651.m512i_i64[2];
        v651.m512i_i64[1] = v651.m512i_i64[2];
        v651.m512i_i32[6] = 0;
        v651.m512i_i64[2] = v651.m512i_i64[3];
        v651.m512i_i64[3] = v363;
        if (v651.m512i_i64[0] == 0) {
            // label LABEL_493:
            // goto LABEL_59;
        }
        *((v363) + 1)[0] = /*value unresolved*/ null;
        v651.m512i_i64[0] = uS.g(v651);
        if (v651.m512i_i64[0] == 0) {
            return false;
        }
        v651.m512i_i64[0] = self;
        v651.m512i_i64[1] = arg0[0];
        v651.m512i_i64[2] = v19 ^ 0x5199612305E3;
        v651.m512i_i64[3] = v651.m512i_i64[0];
        if (lk.class == 0) {
            // goto LABEL_359;
        }
        if (lk.class == 0) {
            // goto LABEL_359;
        }
        v371 = env;
        if (lk.h == 0) {
            // goto LABEL_360;
        }
        v651.m512i_i64[4] = NativeSupport.raw(a1, lk.class, lk.h);
        if (NativeSupport.hasException()) {
            // goto LABEL_359;
        }
        v651.m512i_i64[5] = v651.m512i_i64[1];
        v651.m512i_i32[12] = 5;
        if (Object.class == 0) {
            // goto LABEL_359;
        }
        v651.m512i_i64[6] = new Object[v651.m512i_u32[12]];
        if (v651.m512i_i64[6] == 0) {
            // goto LABEL_359;
        }
        *(v651.m512i_u64[6]) = *(v651.m512i_u64[5]);
        v373 = *(v651.m512i_u64[6]);
        v651.m512i_i64[5] = v651.m512i_i64[7];
        v651.m512i_i64[6] = v651.m512i_i64[7];
        v652 = 4;
        v651.m512i_i64[7] = v652;
        if (v651.m512i_i64[5] != 0) {
            *((v373) + 1)[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_359;
            }
            *(v651.m512i_u64[5]) = *(v651.m512i_u64[4]);
            v374 = *(v651.m512i_u64[5]);
            v651.m512i_i64[4] = v651.m512i_i64[6];
            v651.m512i_i64[5] = v651.m512i_i64[6];
            v651.m512i_i32[14] = 3;
            v651.m512i_i64[6] = v651.m512i_i64[7];
            v651.m512i_i64[7] = v374;
            if (v651.m512i_i64[4] == 0) {
                // goto LABEL_357;
            }
            *((v374) + 1)[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // label LABEL_359:
                v384 = NativeSupport.exceptionOccurred();
                // goto LABEL_361;
            }
            *(v651.m512i_u64[4]) = *(v651.m512i_u64[3]);
            v375 = *(v651.m512i_u64[4]);
            v651.m512i_i64[3] = v651.m512i_i64[5];
            v651.m512i_i64[4] = v651.m512i_i64[5];
            v651.m512i_i32[12] = 2;
            v651.m512i_i64[5] = v651.m512i_i64[6];
            v651.m512i_i64[6] = v375;
            if (v651.m512i_i64[3] != 0) {
                *((v375) + 1)[0] = /*value unresolved*/ null;
                *(v651.m512i_u64[3]) = *(v651.m512i_u64[2]);
                v651.m512i_i64[2] = v651.m512i_i64[4];
                *(v651.m512i_u64[4]) = *(v651.m512i_u64[3]);
                v651.m512i_i64[3] = v651.m512i_i64[5];
                if (Long.class == 0) {
                    // goto LABEL_447;
                }
                if (Long.class == 0) {
                    // goto LABEL_447;
                }
                v379 = env;
                if (Long.valueOf == 0) {
                    v484 = NativeSupport.raw(a1);
                    // goto LABEL_541;
                }
                v651.m512i_i64[4] = NativeSupport.raw(a1, Long.class, Long.valueOf, v651.m512i_u64[4]);
                if (NativeSupport.hasException()) {
                    // goto LABEL_447;
                }
                v651.m512i_i32[10] = 1;
                v651.m512i_i64[4] = v651.m512i_i64[5];
                v651.m512i_i64[5] = v651.m512i_i64[4];
                v651.m512i_i64[3][0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_447;
                }
                *(v651.m512i_u64[2]) = *(v651.m512i_u64[1]);
                v381 = *(v651.m512i_u64[2]);
                v651.m512i_i64[1] = v651.m512i_i64[3];
                v651.m512i_i64[2] = v651.m512i_i64[3];
                v651.m512i_i32[8] = 0;
                v651.m512i_i64[3] = v651.m512i_i64[4];
                v651.m512i_i64[4] = v381;
                if (v651.m512i_i64[1] != 0) {
                    *((v381) + 1)[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_447;
                    }
                    if (uS.class == 0) {
                        // goto LABEL_447;
                    }
                    if (self.m == 0) {
                        // goto LABEL_447;
                    }
                    if (v651.m512i_i64[0] != 0) {
                        v651.m512i_i32[0] = v651.m512i_i64[0].m(v651.m512i_u64[1]);
                        return false;
                        // goto LABEL_447;
                    }
                }
                v486 = env;
                if (NullPointerException.class == 0) {
                    v484 = NativeSupport.raw(a1);
                    // label LABEL_541:
                    v387 = env;
                    if ((NativeSupport.raw(a1, v484, Pl.class)) == 0) {
                        v575 = v484 instanceof Pl;
                        // label LABEL_560:
                        if (v575 == 0) {
                            // goto LABEL_563;
                        }
                        // label LABEL_393:
                        v651.m512i_i64[0] = v484;
                        // label LABEL_453:
                        v651.m512i_i64[1] = 0x74AD13C192876AC2;
                        v651.m512i_i64[2] = v19;
                        if (((int)(NativeSupport.raw(14119, v650))) == 0) {
                            v491 = Object.lookup();
                            return false;
                            v493 = new Class[3];
                            v493[0] = MethodHandles.Lookup.class;
                            v493[1] = String.class;
                            v493[2] = MethodType.class;
                            v500 = MethodType.methodType();
                            return false;
                            v491.findStatic();
                            return false;
                            v505 = new Class[3];
                            v505[0] = Object.class;
                            v505[1] = Long.TYPE;
                            v505[2] = Long.TYPE;
                            v514 = MethodType.methodType();
                            v516 = new Object[3];
                            v516[0] = v491;
                            v516[1] = "a";
                            v516[2] = v514;
                            v650 = InternalUtil.invokeMethodHandle();
                            v650 = InternalUtil.spreadOf();
                            v522 = NewGlobalRef(v650);
                            v650 = sub_46EF4360ED20(a1, 14119, v522);
                        }
                        v524 = new Object[3];
                        v524[0] = v651.m512i_i64[0];
                        v529 = Long.valueOf();
                        v524[1] = v529;
                        v530 = Long.valueOf();
                        v524[2] = v530;
                        v534 = InternalUtil.invokeSpread();
                        v651.m512i_i64[0] = v534;
                        if (v651.m512i_i64[0] != 0) {
                            v535 = env;
                            // label LABEL_564:
                            NativeSupport.raw(a1);
                            return false;
                        }
                        // goto LABEL_493;
                    }
                    // label LABEL_363:
                    v651.m512i_i64[0] = v484;
                    v651.m512i_i64[1] = 0x74AD13C192876AC2;
                    v651.m512i_i64[2] = v19;
                    if (((int)(NativeSupport.raw(14118, v650))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_550;
                        }
                        if (lookup == 0) {
                            // goto LABEL_550;
                        }
                        v390 = Object.lookup();
                        // goto LABEL_550;
                        v392 = env;
                        if (Class.class == 0) {
                            // goto LABEL_547;
                        }
                        v393 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v392 = env;
                        // label LABEL_547:
                        v487 = NativeSupport.raw(a1);
                        // goto LABEL_558;
                        NativeSupport.raw(a1, v393, 2, v396);
                        if (methodType == 0) {
                            // goto LABEL_550;
                        }
                        v400 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_550;
                        }
                        // goto LABEL_550;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_550;
                        }
                        v402 = env;
                        if (self.findStatic == 0) {
                            v487 = NativeSupport.raw(a1);
                            // label LABEL_558:
                            v311 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_562;
                            }
                            v575 = NativeSupport.raw(a1, v487, Pl.class);
                            // goto LABEL_560;
                        }
                        v641 = NativeSupport.raw(a1, aBxes);
                        v390.findStatic();
                        if (NativeSupport.hasException()) {
                            // label LABEL_550:
                            v487 = NativeSupport.exceptionOccurred();
                            // goto LABEL_558;
                        }
                        if (Pl.class == 0) {
                            // label LABEL_449:
                            NativeSupport.exceptionOccurred();
                            // label LABEL_545:
                            // goto LABEL_563;
                        }
                        v408 = env;
                        if (Class.class == 0) {
                            // goto LABEL_394;
                        }
                        v409 = NativeSupport.raw(a1, 3, Class.class, 0, v641, v400, MethodHandles.Lookup.class);
                        v408 = env;
                        if (Object.class == 0) {
                            // goto LABEL_394;
                        }
                        NativeSupport.raw(a1, v409, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_391;
                        }
                        v414 = env;
                        if (Long.TYPE == 0) {
                            v427 = NativeSupport.raw(a1);
                            // goto LABEL_451;
                        }
                        v416 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v409[1] = v416;
                        v409[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_391;
                        }
                        v419 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_391;
                        }
                        v408 = env;
                        if (Object.class == 0) {
                            // label LABEL_394:
                            v427 = NativeSupport.raw(a1);
                            // goto LABEL_451;
                        }
                        v421 = NativeSupport.raw(a1, 3, Object.class, 0, v409);
                        v421[0] = v390;
                        v421[1] = "a";
                        v421[2] = v419;
                        // label LABEL_391:
                        v427 = NativeSupport.exceptionOccurred();
                        // label LABEL_451:
                        if ((v427 instanceof Pl) == 0) {
                            // label LABEL_546:
                            v535 = env;
                            // goto LABEL_564;
                        }
                        v651.m512i_i64[0] = v427;
                        // goto LABEL_453;
                        v537 = NewGlobalRef(v650);
                        v650 = sub_46EF4360ED20(a1, 14118, v537);
                    }
                    v392 = env;
                    v539 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v539[0] = v651.m512i_i64[0];
                    v545 = Long.valueOf();
                    v539[1] = v545;
                    v546 = Long.valueOf();
                    v539[2] = v546;
                    v550 = InternalUtil.invokeSpread();
                    v651.m512i_i64[0] = v550;
                    if (v651.m512i_i64[0] != 0) {
                        Throw();
                    } else {
                        v577 = env;
                        if (NullPointerException.class == 0) {
                            v487 = NativeSupport.raw(a1);
                            // goto LABEL_558;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_550;
                    // goto LABEL_547;
                    // goto LABEL_544;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_447:
                v484 = NativeSupport.exceptionOccurred();
                // goto LABEL_541;
                // goto LABEL_359;
            }
        }
        // label LABEL_357:
        v371 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_359;
        // label LABEL_360:
        v384 = NativeSupport.raw(a1);
        // label LABEL_361:
        v387 = env;
        if ((NativeSupport.raw(a1, v384, Pl.class)) == 0) {
            if ((v384 instanceof Pl) == 0) {
                // goto LABEL_563;
            }
            // goto LABEL_393;
        }
        // goto LABEL_363;
        // label LABEL_544:
        NativeSupport.raw(a1);
        // goto LABEL_545;
        v309 = NativeSupport.raw(a1);
        v356 = env;
        if (Pl.class == 0) {
            // goto LABEL_612;
        }
        if ((NativeSupport.raw(a1, v309, Pl.class)) == 0) {
            // goto LABEL_613;
        }
        // label LABEL_277:
        v651.m512i_i64[0] = v309;
        v651.m512i_i64[1] = 0x74AD13C192876AC2;
        v651.m512i_i64[2] = v19;
        if (((int)(NativeSupport.raw(14111, v650))) != 0) {
            // goto LABEL_429;
        }
        if (Object.class == 0) {
            // goto LABEL_536;
        }
        if (lookup == 0) {
            // goto LABEL_536;
        }
        v313 = Object.lookup();
        // goto LABEL_536;
        v315 = env;
        if (Class.class == 0) {
            // goto LABEL_307;
        }
        v316 = NativeSupport.raw(a1, 3, Class.class, 0);
        v315 = env;
        // label LABEL_307:
        v351 = NativeSupport.raw(a1);
        // goto LABEL_537;
        NativeSupport.raw(a1, v316, 2, v319);
        if (methodType == 0) {
            // goto LABEL_536;
        }
        v323 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_536;
        }
        // goto LABEL_536;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_536;
        }
        v325 = env;
        if (self.findStatic == 0) {
            v351 = NativeSupport.raw(a1);
            // goto LABEL_537;
        }
        v639 = NativeSupport.raw(a1, aBxes);
        v313.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_536;
        }
        if (Pl.class == 0) {
            // goto LABEL_449;
        }
        v331 = env;
        if (Class.class == 0) {
            // goto LABEL_308;
        }
        v332 = NativeSupport.raw(a1, 3, Class.class, 0, v639, v323, MethodHandles.Lookup.class);
        v331 = env;
        if (Object.class == 0) {
            // goto LABEL_308;
        }
        NativeSupport.raw(a1, v332, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_305:
            v350 = NativeSupport.exceptionOccurred();
            // goto LABEL_397;
        }
        v337 = env;
        if (Long.TYPE == 0) {
            v350 = NativeSupport.raw(a1);
            // label LABEL_397:
            if ((v350 instanceof Pl) != 0) {
                v651.m512i_i64[0] = v350;
                // goto LABEL_399;
            }
            // goto LABEL_546;
        }
        v339 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v332[1] = v339;
        v332[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_305;
        }
        v342 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_305;
        }
        v331 = env;
        if (Object.class == 0) {
            // label LABEL_308:
            v350 = NativeSupport.raw(a1);
            // goto LABEL_397;
        }
        v344 = NativeSupport.raw(a1, 3, Object.class, 0, v332);
        v344[0] = v313;
        v344[1] = "a";
        v344[2] = v342;
        if (InternalUtil.class == 0) {
            // goto LABEL_305;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_305;
        }
        v650 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_305;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_305;
        }
        v650 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_305;
        }
        v469 = NewGlobalRef(v650);
        v650 = sub_46EF4360ED20(a1, 14111, v469);
        // label LABEL_429:
        v471 = env;
        if (Object.class == 0) {
            v568 = NativeSupport.raw(a1);
            // goto LABEL_531;
        }
        v472 = NativeSupport.raw(a1, 3, Object.class, 0);
        v472[0] = v651.m512i_i64[0];
        if (Long.class == 0) {
            // goto LABEL_530;
        }
        if (Long.class == 0) {
            // goto LABEL_530;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_530;
        }
        v478 = Long.valueOf();
        v472[1] = v478;
        if (NativeSupport.hasException()) {
            // goto LABEL_536;
        }
        v479 = Long.valueOf();
        v472[2] = v479;
        if (NativeSupport.hasException()) {
            // goto LABEL_536;
        }
        // label LABEL_530:
        v568 = NativeSupport.exceptionOccurred();
        // label LABEL_531:
        v356 = env;
        if ((NativeSupport.raw(a1, v568, Pl.class)) == 0) {
            // goto LABEL_613;
        }
        // goto LABEL_539;
        // label LABEL_612:
        NativeSupport.raw(a1);
        // goto LABEL_613;
        v483 = v481.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_536;
        }
        v651.m512i_i64[0] = v483;
        if (NativeSupport.hasException()) {
            // goto LABEL_536;
        }
        if (v651.m512i_i64[0] != 0) {
            Throw();
            // label LABEL_536:
            v351 = NativeSupport.exceptionOccurred();
            // goto LABEL_537;
        }
        v571 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_536;
        v351 = NativeSupport.raw(a1);
        // label LABEL_537:
        v311 = env;
        if (Pl.class == 0) {
            // goto LABEL_562;
        }
        if ((NativeSupport.raw(a1, v351, Pl.class)) == 0) {
            // goto LABEL_563;
        }
        // label LABEL_539:
        v651.m512i_i64[0] = v351;
        // label LABEL_399:
        v651.m512i_i64[1] = 0x74AD13C192876AC2;
        v651.m512i_i64[2] = v19;
        if (((int)(NativeSupport.raw(14114, v650))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_555;
            }
            if (lookup == 0) {
                // goto LABEL_555;
            }
            v431 = Object.lookup();
            // goto LABEL_555;
            v433 = env;
            if (Class.class == 0) {
                // goto LABEL_552;
            }
            v434 = NativeSupport.raw(a1, 3, Class.class, 0);
            v433 = env;
            // label LABEL_552:
            v551 = NativeSupport.raw(a1);
            // goto LABEL_566;
            NativeSupport.raw(a1, v434, 2, v437);
            if (methodType == 0) {
                // goto LABEL_555;
            }
            v441 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_555;
            }
            // goto LABEL_555;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_555;
            }
            v443 = env;
            if (self.findStatic == 0) {
                v551 = NativeSupport.raw(a1);
                // goto LABEL_566;
            }
            v643 = NativeSupport.raw(a1, aBxes);
            v431.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_555;
            }
            if (Pl.class == 0) {
                v309 = NativeSupport.exceptionOccurred();
                // label LABEL_613:
                v578 = env;
                // goto LABEL_614;
            }
            v449 = env;
            if (Class.class == 0) {
                // goto LABEL_512;
            }
            v450 = NativeSupport.raw(a1, 3, Class.class, 0, v643, v441, MethodHandles.Lookup.class);
            v449 = env;
            if (Object.class == 0) {
                // goto LABEL_512;
            }
            NativeSupport.raw(a1, v450, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_427;
            }
            v455 = env;
            if (Long.TYPE == 0) {
                v468 = NativeSupport.raw(a1);
                // goto LABEL_513;
            }
            v457 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v450[1] = v457;
            v450[2] = Long.TYPE;
            // label LABEL_427:
            // label LABEL_513:
            if ((v468 instanceof Pl) == 0) {
                v578 = env;
                // label LABEL_614:
                NativeSupport.raw(a1, v468);
                return false;
            }
            v651.m512i_i64[0] = v468;
            // goto LABEL_569;
            v449 = env;
            if (Object.class == 0) {
                // label LABEL_512:
                v468 = NativeSupport.raw(a1);
                // goto LABEL_513;
            }
            v462 = NativeSupport.raw(a1, 3, Object.class, 0, v450);
            v462[0] = v431;
            v462[1] = "a";
            v462[2] = v460;
            if (InternalUtil.class == 0) {
                // goto LABEL_427;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_427;
            }
            v650 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_427;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_427;
            }
            v650 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_427;
            }
            v554 = NewGlobalRef(v650);
            v650 = sub_46EF4360ED20(a1, 14114, v554);
        }
        v433 = env;
        if (Object.class == 0) {
            // goto LABEL_552;
        }
        v556 = NativeSupport.raw(a1, 3, Object.class, 0);
        v556[0] = v651.m512i_i64[0];
        if (Long.class == 0) {
            // goto LABEL_555;
        }
        if (Long.class == 0) {
            // goto LABEL_555;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_555;
        }
        v562 = Long.valueOf();
        v556[1] = v562;
        if (NativeSupport.hasException()) {
            // goto LABEL_555;
        }
        v563 = Long.valueOf();
        v556[2] = v563;
        if (NativeSupport.hasException()) {
            // goto LABEL_555;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_555;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_555;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_555;
        }
        v567 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_555;
        }
        v651.m512i_i64[0] = v567;
        if (NativeSupport.hasException()) {
            // goto LABEL_555;
        }
        if (v651.m512i_i64[0] != 0) {
            Throw();
            // label LABEL_555:
            v551 = NativeSupport.exceptionOccurred();
            // goto LABEL_566;
        }
        v582 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_555;
        v551 = NativeSupport.raw(a1);
        // label LABEL_566:
        v356 = env;
        if (Pl.class == 0) {
            // goto LABEL_612;
        }
        if ((NativeSupport.raw(a1, v551, Pl.class)) == 0) {
            // goto LABEL_613;
        }
        v651.m512i_i64[0] = v551;
        // label LABEL_569:
        v651.m512i_i64[1] = 0x74AD13C192876AC2;
        v651.m512i_i64[2] = v19;
        if (((int)(NativeSupport.raw(14115, v650))) == 0) {
            v586 = Object.lookup();
            return false;
            v588 = new Class[3];
            v588[0] = MethodHandles.Lookup.class;
            v588[1] = String.class;
            v588[2] = MethodType.class;
            v595 = MethodType.methodType();
            return false;
            v586.findStatic();
            return false;
            v600 = new Class[3];
            v600[0] = Object.class;
            v600[1] = Long.TYPE;
            v600[2] = Long.TYPE;
            v609 = MethodType.methodType();
            v611 = new Object[3];
            v611[0] = v586;
            v611[1] = "a";
            v611[2] = v609;
            v650 = InternalUtil.invokeMethodHandle();
            v650 = InternalUtil.spreadOf();
            v617 = NewGlobalRef(v650);
            v650 = sub_46EF4360ED20(a1, 14115, v617);
        }
        v619 = new Object[3];
        v619[0] = v651.m512i_i64[0];
        v624 = Long.valueOf();
        v619[1] = v624;
        v625 = Long.valueOf();
        v619[2] = v625;
        v629 = InternalUtil.invokeSpread();
        v651.m512i_i64[0] = v629;
        if (v651.m512i_i64[0] != 0) {
            v578 = env;
            // goto LABEL_614;
        }
        // goto LABEL_609;
    }

    // native EA: 0x46ef41817460  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean B(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallObjectMethodA x8, CallStaticObjectMethodA x5, ExceptionCheck x237, ExceptionClear x2, ExceptionOccurred x4, GetArrayLength x2, GetObjectArrayElement x2, GetStaticLongField x1, GetStaticObjectField x60, IsInstanceOf x4, NewGlobalRef x20, NewObjectArray x92, NewStringUTF x43, SetObjectArrayElement x270, Throw x1, ThrowNew x1
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef41824490  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean V(Object[] arg0) {
            byte v7;
            long v19;
            long v21;
            long v26;
            long v27;
            long v31;
            long v34;
            long v39;
            long v40;
            long v44;
            long v46;
            long v51;
            long v52;
            long v56;
            long v58;
            long v63;
            long v64;
            long v68;
            long v70;
            long v72;
            long v79;
            long v87;
            long v102;
            long v104;
            long v108;
            long v110;
            long v114;
            long v119;
            long v120;
            long v125;
            long v127;
            long v128;
            long v135;
            long v137;
            long v141;
            long v145;
            long v147;
            long v150;
            long v152;
            long v158;
            long v160;
            long v161;
            long v167;
            long v168;
            long v172;
            long v174;
            long v176;
            long v183;
            long v188;
            long v194;
            long v197;
            long v199;
            long v205;
            long v207;
            long v213;
            long v214;
            long v218;
            long v220;
            long v222;
            long v229;
            long v237;
            long v243;
            long v246;
            long v248;
            long v254;
            long v256;
            long v262;
            long v263;
            long v267;
            long v269;
            long v274;
            long v276;
            long v283;
            long v291;
            long v299;
            long v301;
            long v307;
            long v309;
            long v311;
            long v318;
            long v323;
            long v329;
            long v332;
            long v334;
            long v338;
            long v340;
            long v342;
            long v349;
            long v354;
            long v360;
            long v363;
            long v365;
            long v369;
            long v371;
            long v373;
            long v380;
            long v385;
            long v393;
            long v395;
            long v399;
            long v400;
            long v402;
            long v404;
            long v406;
            long v407;
            long v410;
            long v414;
            long v416;
            long v422;
            long v423;
            long v428;
            long v430;
            long v433;
            long v435;
            long v441;
            long v442;
            long v444;
            long v445;
            long v449;
            long v451;
            long v452;
            long v455;
            long v459;
            long v461;
            long v467;
            long v468;
            long v473;
            long v475;
            long v478;
            long v480;
            long v486;
            long v487;
            long v489;
            long v495;
            long v496;
            long v500;
            long v507;
            long v508;
            long v514;
            long v515;
            long v522;
            long v524;
            long v531;
            long v535;
            long v543;
            long v545;
            long v551;
            long v553;
            long v558;
            long v559;
            long v563;
            long v571;
            long v573;
            long v575;
            long v581;
            long v582;
            long v586;
            long v588;
            long v589;
            long v591;
            long v593;
            long v594;
            long v596;
            long v599;
            long v605;
            long v607;
            long v608;
            long v611;
            long v615;
            long v617;
            long v623;
            long v624;
            long v629;
            long v631;
            long v634;
            long v636;
            long v642;
            long v643;
            long v646;
            long v648;
            long v649;
            long v652;
            long v656;
            long v658;
            long v664;
            long v665;
            long v670;
            long v672;
            long v675;
            long v677;
            long v683;
            long v684;
            long v686;
            long v692;
            long v693;
            long v697;
            long v698;
            long v700;
            long v702;
            long v708;
            long v709;
            long v713;
            long v715;
            long v716;
            long v720;
            long v724;
            long v726;
            long v733;
            long v738;
            long v747;
            long v749;
            long v755;
            long v757;
            long v762;
            long v763;
            long v767;
            long v773;
            long v775;
            long v780;
            long v782;
            long v785;
            long v787;
            long v794;
            Object[] v795 = new Object[5];
            long v796;
            long v800;
            long v801;

        if (arg0 == 0) {
            // goto LABEL_725;
        }
        if (arg0.length <= 0) {
            // goto LABEL_231;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_233:
            // goto LABEL_726;
        }
        if (arg0[0] == 0) {
            // goto LABEL_725;
        }
        if (arg0 == 0) {
            // goto LABEL_725;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_231;
        }
        if ((arg0[1] instanceof lz) == 0) {
            // label LABEL_234:
            // goto LABEL_233;
        }
        if (arg0 == 0) {
            // goto LABEL_725;
        }
        if ((((int)2) >= arg0.length) || (((int)2) < 0)) {
            // label LABEL_231:
            // goto LABEL_726;
        }
        if ((arg0[2] instanceof C01) == 0) {
            // goto LABEL_234;
        }
        v801 = *(arg0 + 1);
        v19 = uS.b ^ (*(arg0 + 1));
        if (((int)(NativeSupport.raw(14152, v794))) == 0) {
            v274 = Object.lookup();
            return false;
            v276 = new Class[3];
            v276[0] = MethodHandles.Lookup.class;
            v276[1] = String.class;
            v276[2] = MethodType.class;
            v283 = MethodType.methodType();
            v274.findStatic();
            v291 = new Class[2];
            v291[0] = Long.TYPE;
            v291[1] = Long.TYPE;
            v299 = MethodType.methodType();
            v301 = new Object[3];
            v301[0] = v274;
            v301[1] = "a";
            v301[2] = v299;
            v794 = InternalUtil.invokeMethodHandle();
            v794 = InternalUtil.spreadOf();
            v307 = NewGlobalRef(v794);
            v794 = sub_46EF4360ED20(a1, 14152, v307);
        }
        v21 = new Object[2];
        v26 = Long.valueOf();
        v21[0] = v26;
        v27 = Long.valueOf();
        v21[1] = v27;
        v31 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(14154, v794))) == 0) {
            v309 = Object.lookup();
            return false;
            v311 = new Class[3];
            v311[0] = MethodHandles.Lookup.class;
            v311[1] = String.class;
            v311[2] = MethodType.class;
            v318 = MethodType.methodType();
            return false;
            v309.findStatic();
            return false;
            v323 = new Class[2];
            v329 = GetStaticObjectField(Long.class);
            v323[0] = v329;
            v323[1] = Long.TYPE;
            v332 = MethodType.methodType();
            v334 = new Object[3];
            v334[0] = v309;
            v334[1] = "a";
            v334[2] = v332;
            v794 = InternalUtil.invokeMethodHandle();
            v794 = InternalUtil.spreadOf();
            v338 = NewGlobalRef(v794);
            v794 = sub_46EF4360ED20(a1, 14154, v338);
        }
        v34 = new Object[2];
        v39 = Long.valueOf();
        v34[0] = v39;
        v40 = Long.valueOf();
        v34[1] = v40;
        v44 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(14155, v794))) == 0) {
            v340 = Object.lookup();
            return false;
            v342 = new Class[3];
            v342[0] = MethodHandles.Lookup.class;
            v342[1] = String.class;
            v342[2] = MethodType.class;
            v349 = MethodType.methodType();
            return false;
            v340.findStatic();
            return false;
            v354 = new Class[2];
            v360 = GetStaticObjectField(Long.class);
            v354[0] = v360;
            v354[1] = Long.TYPE;
            v363 = MethodType.methodType();
            v365 = new Object[3];
            v365[0] = v340;
            v365[1] = "A";
            v365[2] = v363;
            v794 = InternalUtil.invokeMethodHandle();
            v794 = InternalUtil.spreadOf();
            v369 = NewGlobalRef(v794);
            v794 = sub_46EF4360ED20(a1, 14155, v369);
        }
        v46 = new Object[2];
        v51 = Long.valueOf();
        v46[0] = v51;
        v52 = Long.valueOf();
        v46[1] = v52;
        v56 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(14156, v794))) == 0) {
            v371 = Object.lookup();
            return false;
            v373 = new Class[3];
            v373[0] = MethodHandles.Lookup.class;
            v373[1] = String.class;
            v373[2] = MethodType.class;
            v380 = MethodType.methodType();
            return false;
            v800 = v371.findStatic();
            return false;
            v385 = new Class[2];
            v385[0] = Long.TYPE;
            v385[1] = Long.TYPE;
            v393 = MethodType.methodType();
            v395 = new Object[3];
            v395[0] = v371;
            v395[1] = "A";
            v395[2] = v393;
            v794 = InternalUtil.invokeMethodHandle();
            v794 = InternalUtil.spreadOf();
            v399 = NewGlobalRef(v794);
            v794 = sub_46EF4360ED20(a1, 14156, v399);
        }
        v58 = new Object[2];
        v63 = Long.valueOf();
        v58[0] = v63;
        v64 = Long.valueOf();
        v58[1] = v64;
        v68 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(14157, v794))) == 0) {
            v70 = Object.lookup();
            return false;
            v72 = new Class[3];
            v72[0] = MethodHandles.Lookup.class;
            v72[1] = String.class;
            v72[2] = MethodType.class;
            v79 = MethodType.methodType();
            return false;
            v800 = v70.findStatic();
            v87 = new Class[7];
            v87[0] = Object.class;
            v87[1] = Object.class;
            v87[2] = Object.class;
            v87[3] = Boolean.TYPE;
            v87[4] = Object.class;
            v87[5] = Long.TYPE;
            v87[6] = Long.TYPE;
            v102 = MethodType.methodType();
            v104 = new Object[3];
            v104[0] = v70;
            v104[1] = "\u00c5";
            v104[2] = v102;
            v794 = InternalUtil.invokeMethodHandle();
            v794 = InternalUtil.spreadOf();
            v108 = NewGlobalRef(v794);
            v794 = sub_46EF4360ED20(a1, 14157, v108);
        }
        v110 = new Object[7];
        v110[0] = v44;
        v110[1] = self;
        v110[2] = v56;
        v114 = Boolean.valueOf();
        v110[3] = v114;
        v110[4] = v68;
        v119 = Long.valueOf();
        v110[5] = v119;
        v120 = Long.valueOf();
        v110[6] = v120;
        InternalUtil.invokeSpread();
        v800 = (int)(v31.booleanValue());
        if (((int)(NativeSupport.raw(14158, v794))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_230;
            }
            if (lookup == 0) {
                // goto LABEL_230;
            }
            v125 = Object.lookup();
            // goto LABEL_230;
            v127 = env;
            if (Class.class == 0) {
                // goto LABEL_340;
            }
            v128 = NativeSupport.raw(a1, 3, Class.class, 0);
            v127 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_340;
            }
            NativeSupport.raw(a1, v128, 0, MethodHandles.Lookup.class);
            v127 = env;
            if (String.class == 0) {
                // goto LABEL_340;
            }
            NativeSupport.raw(a1, v128, 1, String.class);
            v127 = env;
            if (MethodType.class == 0) {
                // goto LABEL_340;
            }
            NativeSupport.raw(a1, v128, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_230;
            }
            v135 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_230;
            }
            // goto LABEL_230;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_230;
            }
            v137 = env;
            if (self.findStatic == 0) {
                // goto LABEL_372;
            }
            v773 = NativeSupport.raw(a1, aBxes);
            v125.findStatic();
            // goto LABEL_230;
            v127 = env;
            if (Class.class == 0) {
                // goto LABEL_340;
            }
            v141 = NativeSupport.raw(a1, 2, Class.class, 0, v773, v135, MethodHandles.Lookup.class);
            if (Long.class == 0) {
                // goto LABEL_230;
            }
            v145 = env;
            if (Long.TYPE == 0) {
                // label LABEL_373:
                v269 = NativeSupport.raw(a1);
                // label LABEL_341:
                v402 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v269, Pl.class)) != 0) {
                        // goto LABEL_343;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                // label LABEL_600:
                Throw(v269);
                return false;
            }
            v147 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v141[0] = v147;
            v141[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_230;
            }
            v150 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_230;
            }
            v127 = env;
            if (Object.class == 0) {
                // goto LABEL_340;
            }
            v152 = NativeSupport.raw(a1, 3, Object.class, 0, v141);
            v152[0] = v125;
            v152[1] = "A";
            v152[2] = v150;
            if (InternalUtil.class == 0) {
                // goto LABEL_230;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_230;
            }
            v794 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_230;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_230;
            }
            v794 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_230;
            }
            v158 = NewGlobalRef(v794);
            v794 = sub_46EF4360ED20(a1, 14158, v158);
        }
        v160 = env;
        if (Object.class == 0) {
            v442 = NativeSupport.raw(a1);
            // label LABEL_378:
            v444 = env;
            if (Pl.class == 0) {
                // goto LABEL_729;
            }
            if ((NativeSupport.raw(a1, v442, Pl.class)) == 0) {
                // goto LABEL_730;
            }
            // label LABEL_343:
            if (((int)(NativeSupport.raw(14163, v794))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_538;
                }
                if (lookup == 0) {
                    // goto LABEL_538;
                }
                v404 = Object.lookup();
                // goto LABEL_538;
                v406 = env;
                if (Class.class == 0) {
                    // goto LABEL_431;
                }
                v407 = NativeSupport.raw(a1, 3, Class.class, 0);
                v406 = env;
                // label LABEL_431:
                v445 = NativeSupport.raw(a1);
                // goto LABEL_551;
                NativeSupport.raw(a1, v407, 2, v410);
                if (methodType == 0) {
                    // goto LABEL_538;
                }
                v414 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_538;
                }
                // goto LABEL_538;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_538;
                }
                v416 = env;
                if (self.findStatic == 0) {
                    v445 = NativeSupport.raw(a1);
                    // label LABEL_551:
                    v444 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_729;
                    }
                    if ((NativeSupport.raw(a1, v445, Pl.class)) == 0) {
                        // goto LABEL_730;
                    }
                    // goto LABEL_557;
                }
                v780 = NativeSupport.raw(a1, aBxes);
                v404.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_538:
                    v445 = NativeSupport.exceptionOccurred();
                    // goto LABEL_551;
                }
                if (Pl.class == 0) {
                    // goto LABEL_650;
                }
                v422 = env;
                if (Class.class == 0) {
                    // goto LABEL_374;
                }
                v423 = NativeSupport.raw(a1, 3, Class.class, 0, v780, v414, MethodHandles.Lookup.class);
                v422 = env;
                if (Object.class == 0) {
                    // goto LABEL_374;
                }
                NativeSupport.raw(a1, v423, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_371;
                }
                v428 = env;
                if (Long.TYPE == 0) {
                    v441 = NativeSupport.raw(a1);
                    // goto LABEL_386;
                }
                v430 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v423[1] = v430;
                v423[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_371;
                }
                v433 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_371;
                }
                v422 = env;
                if (Object.class == 0) {
                    // label LABEL_374:
                    v441 = NativeSupport.raw(a1);
                    // goto LABEL_386;
                }
                v435 = NativeSupport.raw(a1, 3, Object.class, 0, v423);
                v435[0] = v404;
                v435[1] = "a";
                v435[2] = v433;
                // label LABEL_371:
                v441 = NativeSupport.exceptionOccurred();
                // label LABEL_386:
                if ((v441 instanceof Pl) == 0) {
                    // goto LABEL_673;
                }
                // label LABEL_388:
                if (((int)(NativeSupport.raw(14168, v794))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_549;
                    }
                    if (lookup == 0) {
                        // goto LABEL_549;
                    }
                    v449 = Object.lookup();
                    // goto LABEL_549;
                    v451 = env;
                    if (Class.class == 0) {
                        // goto LABEL_535;
                    }
                    v452 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v451 = env;
                    // label LABEL_535:
                    v571 = NativeSupport.raw(a1);
                    // goto LABEL_564;
                    NativeSupport.raw(a1, v452, 2, v455);
                    if (methodType == 0) {
                        // goto LABEL_549;
                    }
                    v459 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_549;
                    }
                    // goto LABEL_549;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_549;
                    }
                    v461 = env;
                    if (self.findStatic == 0) {
                        v571 = NativeSupport.raw(a1);
                        // label LABEL_564:
                        v444 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_729;
                        }
                        if ((NativeSupport.raw(a1, v571, Pl.class)) == 0) {
                            // goto LABEL_730;
                        }
                        // goto LABEL_568;
                    }
                    v782 = NativeSupport.raw(a1, aBxes);
                    v449.findStatic();
                    if (NativeSupport.hasException()) {
                        // label LABEL_549:
                        v571 = NativeSupport.exceptionOccurred();
                        // goto LABEL_564;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_650;
                    }
                    v467 = env;
                    if (Class.class == 0) {
                        // goto LABEL_518;
                    }
                    v468 = NativeSupport.raw(a1, 3, Class.class, 0, v782, v459, MethodHandles.Lookup.class);
                    v467 = env;
                    if (Object.class == 0) {
                        // goto LABEL_518;
                    }
                    NativeSupport.raw(a1, v468, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_416;
                    }
                    v473 = env;
                    if (Long.TYPE == 0) {
                        v486 = NativeSupport.raw(a1);
                        // goto LABEL_519;
                    }
                    v475 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v468[1] = v475;
                    v468[2] = Long.TYPE;
                    // label LABEL_416:
                    // label LABEL_519:
                    if ((v486 instanceof Pl) == 0) {
                        // goto LABEL_673;
                    }
                    // label LABEL_569:
                    if (((int)(NativeSupport.raw(14171, v794))) != 0) {
                        // goto LABEL_635;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_672;
                    }
                    if (lookup == 0) {
                        // goto LABEL_672;
                    }
                    v605 = Object.lookup();
                    // goto LABEL_672;
                    v607 = env;
                    if (Class.class == 0) {
                        // goto LABEL_648;
                    }
                    v608 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v607 = env;
                    // label LABEL_648:
                    v643 = NativeSupport.raw(a1);
                    // goto LABEL_678;
                    NativeSupport.raw(a1, v608, 2, v611);
                    if (methodType == 0) {
                        // goto LABEL_672;
                    }
                    v615 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_672;
                    }
                    // goto LABEL_672;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_672;
                    }
                    v617 = env;
                    if (self.findStatic == 0) {
                        v643 = NativeSupport.raw(a1);
                        // label LABEL_678:
                        v444 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_729;
                        }
                        if ((NativeSupport.raw(a1, v643, Pl.class)) == 0) {
                            // goto LABEL_730;
                        }
                        // goto LABEL_680;
                    }
                    v785 = NativeSupport.raw(a1, aBxes);
                    v605.findStatic();
                    if (NativeSupport.hasException()) {
                        // label LABEL_672:
                        v643 = NativeSupport.exceptionOccurred();
                        // goto LABEL_678;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_650;
                    }
                    v623 = env;
                    v624 = NativeSupport.raw(a1, 3, Class.class, 0, v785, v615, MethodHandles.Lookup.class);
                    v623 = env;
                    NativeSupport.raw(a1, v624, 0, Object.class);
                    if (Long.class == 0) {
                        // label LABEL_597:
                        v642 = NativeSupport.exceptionOccurred();
                        // goto LABEL_603;
                    }
                    v629 = env;
                    if (Long.TYPE == 0) {
                        v642 = NativeSupport.raw(a1);
                        // label LABEL_603:
                        if ((v642 instanceof Pl) != 0) {
                            // goto LABEL_605;
                        }
                        // label LABEL_673:
                        v716 = env;
                        // label LABEL_731:
                        NativeSupport.raw(a1, v642);
                        return false;
                    }
                    v631 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v624[1] = v631;
                    v624[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_597;
                    }
                    v634 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_597;
                    }
                    v623 = env;
                    v636 = NativeSupport.raw(a1, 3, Object.class, 0, v624);
                    v636[0] = v605;
                    v636[1] = "a";
                    v636[2] = v634;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_597;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_597;
                    }
                    v794 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_597;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_597;
                    }
                    v794 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_597;
                    }
                    v684 = NewGlobalRef(v794);
                    v794 = sub_46EF4360ED20(a1, 14171, v684);
                    // label LABEL_635:
                    v607 = env;
                    v686 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v686[0] = v642;
                    v692 = Long.valueOf();
                    v686[1] = v692;
                    v693 = Long.valueOf();
                    v686[2] = v693;
                    v697 = InternalUtil.invokeSpread();
                    if (v697 != 0) {
                        Throw();
                    } else {
                        v715 = env;
                        if (NullPointerException.class == 0) {
                            v643 = NativeSupport.raw(a1);
                            // goto LABEL_678;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_672;
                    // goto LABEL_648;
                    v642 = NativeSupport.raw(a1);
                    // goto LABEL_603;
                    v467 = env;
                    if (Object.class == 0) {
                        // label LABEL_518:
                        v486 = NativeSupport.raw(a1);
                        // goto LABEL_519;
                    }
                    v480 = NativeSupport.raw(a1, 3, Object.class, 0, v468);
                    v480[0] = v449;
                    v480[1] = "a";
                    v480[2] = v478;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_416;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_416;
                    }
                    v794 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_416;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_416;
                    }
                    v794 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_416;
                    }
                    v573 = NewGlobalRef(v794);
                    v794 = sub_46EF4360ED20(a1, 14168, v573);
                }
                v451 = env;
                v575 = NativeSupport.raw(a1, 3, Object.class, 0);
                v575[0] = v697;
                v581 = Long.valueOf();
                v575[1] = v581;
                v582 = Long.valueOf();
                v575[2] = v582;
                v586 = InternalUtil.invokeSpread();
                if (v586 != 0) {
                    Throw();
                } else {
                    v596 = env;
                    if (NullPointerException.class == 0) {
                        v571 = NativeSupport.raw(a1);
                        // goto LABEL_564;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_549;
                // goto LABEL_535;
                v487 = NewGlobalRef(v794);
                v794 = sub_46EF4360ED20(a1, 14163, v487);
            }
            v406 = env;
            v489 = NativeSupport.raw(a1, 3, Object.class, 0);
            v489[0] = v586;
            v495 = Long.valueOf();
            v489[1] = v495;
            v496 = Long.valueOf();
            v489[2] = v496;
            v500 = InternalUtil.invokeSpread();
            if (v500 != 0) {
                Throw();
            } else {
                v588 = env;
                if (NullPointerException.class == 0) {
                    v445 = NativeSupport.raw(a1);
                    // goto LABEL_551;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_538;
            // goto LABEL_431;
        }
        v161 = NativeSupport.raw(a1, 2, Object.class, 0, v110);
        if (Long.class == 0) {
            // goto LABEL_377;
        }
        if (Long.class == 0) {
            // goto LABEL_377;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_377;
        }
        v167 = Long.valueOf();
        v161[0] = v167;
        if (NativeSupport.hasException()) {
            // goto LABEL_230;
        }
        v168 = Long.valueOf();
        v161[1] = v168;
        if (NativeSupport.hasException()) {
            // goto LABEL_230;
        }
        // label LABEL_377:
        v442 = NativeSupport.exceptionOccurred();
        // goto LABEL_378;
        if (Long.invokeSpread == 0) {
            // goto LABEL_230;
        }
        v172 = Long.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_230;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_230;
        }
        if (((int)(NativeSupport.raw(14160, v794))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_230;
            }
            if (lookup == 0) {
                // goto LABEL_230;
            }
            v174 = Object.lookup();
            // goto LABEL_230;
            v127 = env;
            if (Class.class == 0) {
                // goto LABEL_340;
            }
            v176 = NativeSupport.raw(a1, 3, Class.class, 0);
            v127 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_340;
            }
            NativeSupport.raw(a1, v176, 0, MethodHandles.Lookup.class);
            v127 = env;
            if (String.class == 0) {
                // goto LABEL_340;
            }
            NativeSupport.raw(a1, v176, 1, String.class);
            v127 = env;
            if (MethodType.class == 0) {
                // goto LABEL_340;
            }
            NativeSupport.raw(a1, v176, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_230;
            }
            v183 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_230;
            }
            // goto LABEL_230;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_230;
            }
            v137 = env;
            if (self.findStatic == 0) {
                // goto LABEL_372;
            }
            v775 = NativeSupport.raw(a1, aBxes);
            v174.findStatic();
            // goto LABEL_230;
            v127 = env;
            if (Class.class == 0) {
                // goto LABEL_340;
            }
            v188 = NativeSupport.raw(a1, 3, Class.class, 0, v775, v183, MethodHandles.Lookup.class);
            v127 = env;
            if (Object.class == 0) {
                // goto LABEL_340;
            }
            NativeSupport.raw(a1, v188, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_230;
            }
            v145 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_373;
            }
            v194 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v188[1] = v194;
            v188[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_230;
            }
            v197 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_230;
            }
            v127 = env;
            if (Object.class == 0) {
                // goto LABEL_340;
            }
            v199 = NativeSupport.raw(a1, 3, Object.class, 0, v188);
            v199[0] = v174;
            v199[1] = "\u00c5";
            v199[2] = v197;
            if (InternalUtil.class == 0) {
                // goto LABEL_230;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_230;
            }
            v794 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_230;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_230;
            }
            v794 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_230;
            }
            v205 = NewGlobalRef(v794);
            v794 = sub_46EF4360ED20(a1, 14160, v205);
        }
        v127 = env;
        if (Object.class == 0) {
            // label LABEL_340:
            v269 = NativeSupport.raw(a1);
            // goto LABEL_341;
        }
        v207 = NativeSupport.raw(a1, 3, Object.class, 0, v161);
        v207[0] = v172;
        if (Long.class == 0) {
            // goto LABEL_230;
        }
        if (Long.class == 0) {
            // goto LABEL_230;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_230;
        }
        v213 = Long.valueOf();
        v207[1] = v213;
        if (NativeSupport.hasException()) {
            // goto LABEL_230;
        }
        v214 = Long.valueOf();
        v207[2] = v214;
        if (NativeSupport.hasException()) {
            // goto LABEL_230;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_230;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_230;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_230;
        }
        v218 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_230;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_230;
        }
        if (((int)(NativeSupport.raw(14162, v794))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_230;
            }
            if (lookup == 0) {
                // goto LABEL_230;
            }
            v220 = Object.lookup();
            // goto LABEL_230;
            v127 = env;
            if (Class.class == 0) {
                // goto LABEL_340;
            }
            v222 = NativeSupport.raw(a1, 3, Class.class, 0);
            v127 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_340;
            }
            NativeSupport.raw(a1, v222, 0, MethodHandles.Lookup.class);
            v127 = env;
            if (String.class == 0) {
                // goto LABEL_340;
            }
            NativeSupport.raw(a1, v222, 1, String.class);
            v127 = env;
            if (MethodType.class == 0) {
                // goto LABEL_340;
            }
            NativeSupport.raw(a1, v222, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_230;
            }
            v229 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_230;
            }
            // goto LABEL_230;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_230;
            }
            v137 = env;
            NativeSupport.raw(a1, aBxes);
            v220.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_230;
            }
            if (Boolean.class == 0) {
                // goto LABEL_230;
            }
            v145 = env;
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v127 = env;
            if (Class.class == 0) {
                // goto LABEL_340;
            }
            v237 = NativeSupport.raw(a1, 3, Class.class, 0);
            v127 = env;
            if (Object.class == 0) {
                // goto LABEL_340;
            }
            NativeSupport.raw(a1, v237, 0, Object.class);
            v145 = env;
            v243 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v237[1] = v243;
            v237[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_230;
            }
            v246 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_230;
            }
            v127 = env;
            if (Object.class == 0) {
                // goto LABEL_340;
            }
            v248 = NativeSupport.raw(a1, 3, Object.class, 0, v237, v229);
            v248[0] = v220;
            v248[1] = "\u00c5";
            v248[2] = v246;
            if (InternalUtil.class == 0) {
                // goto LABEL_230;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_230;
            }
            v794 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_230;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_230;
            }
            v794 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_230;
            }
            v254 = NewGlobalRef(v794);
            v794 = sub_46EF4360ED20(a1, 14162, v254);
            // goto LABEL_217;
            // goto LABEL_373;
            // label LABEL_230:
            v269 = NativeSupport.exceptionOccurred();
            // goto LABEL_341;
            // goto LABEL_373;
            // label LABEL_372:
            v269 = NativeSupport.raw(a1);
            // goto LABEL_341;
        }
        // label LABEL_217:
        v127 = env;
        if (Object.class == 0) {
            // goto LABEL_340;
        }
        v256 = NativeSupport.raw(a1, 3, Object.class, 0, v207);
        v256[0] = v218;
        if (Long.class == 0) {
            // goto LABEL_230;
        }
        if (Long.class == 0) {
            // goto LABEL_230;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_230;
        }
        v262 = Long.valueOf();
        v256[1] = v262;
        if (NativeSupport.hasException()) {
            // goto LABEL_230;
        }
        v263 = Long.valueOf();
        v256[2] = v263;
        if (NativeSupport.hasException()) {
            // goto LABEL_230;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_230;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_230;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_230;
        }
        v267 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_230;
        }
        if (Boolean.class == 0) {
            // goto LABEL_230;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_230;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_230;
        }
        if ((((int)v800) == 0) || (((int)((int)(v267.booleanValue()))) != 0)) {
            return false;
        }
        if (Object.class == 0) {
            // goto LABEL_542;
        }
        // goto LABEL_542;
        v796 = 1;
        if (arg0[2] == 0) {
            // goto LABEL_540;
        }
        arg0[2][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_542;
        }
        if (Long.class == 0) {
            // goto LABEL_542;
        }
        if (Long.class == 0) {
            // goto LABEL_542;
        }
        v507 = env;
        if (Long.valueOf == 0) {
            v589 = NativeSupport.raw(a1);
            // goto LABEL_555;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_542;
        }
        v508 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] v19 ^ 0x5D339F9834C2[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_542;
        }
        if (uS.class == 0) {
            // goto LABEL_542;
        }
        if (self.w == 0) {
            // goto LABEL_542;
        }
        if (self == 0) {
            // label LABEL_540:
            v591 = env;
            if (NullPointerException.class == 0) {
                v589 = NativeSupport.raw(a1);
                // label LABEL_555:
                v599 = env;
                if ((NativeSupport.raw(a1, v589, Pl.class)) != 0) {
                    // label LABEL_557:
                    // goto LABEL_388;
                }
                if ((v589 instanceof Pl) != 0) {
                    // label LABEL_568:
                    // goto LABEL_569;
                }
                // goto LABEL_600;
                // label LABEL_599:
                NativeSupport.raw(a1);
                // goto LABEL_600;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_542:
            v589 = NativeSupport.exceptionOccurred();
            // goto LABEL_555;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_542;
        }
        // [invalid target] if (((int)(v589.w(v19 ^ 0x5D339F9834C2))) == 0) {
            return false;
        }
        if (Object.class == 0) {
            // goto LABEL_545;
        }
        // goto LABEL_545;
        if (Long.class == 0) {
            // goto LABEL_545;
        }
        if (Long.class == 0) {
            // goto LABEL_545;
        }
        v514 = env;
        if (Long.valueOf == 0) {
            // label LABEL_546:
            v594 = NativeSupport.raw(a1);
            // goto LABEL_559;
        }
        if ((NativeSupport.hasException()) || (, v515 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3), , , v19 ^ 0x449D52CE4DFA[0] = /*value unresolved*/ null, NativeSupport.hasException())) {
            // label LABEL_545:
            // goto LABEL_559;
        }
        if (v801 != 0) {
            v801[0] = /*value unresolved*/ null;
            v514 = env;
            if (((int)(NativeSupport.raw(a1, uS.class, uS.d, stack))) == 0) {
                return false;
            }
            if (((int)(NativeSupport.raw(14179, v794))) == 0) {
                v522 = Object.lookup();
                return false;
                v524 = new Class[3];
                v524[0] = MethodHandles.Lookup.class;
                v524[1] = String.class;
                v524[2] = MethodType.class;
                v531 = MethodType.methodType();
                return false;
                v522.findStatic();
                return false;
                v535 = new Class[2];
                v535[0] = Long.TYPE;
                v535[1] = Long.TYPE;
                v543 = MethodType.methodType();
                v545 = new Object[3];
                v545[0] = v522;
                v545[1] = "a";
                v545[2] = v543;
                v794 = InternalUtil.invokeMethodHandle();
                v794 = InternalUtil.spreadOf();
                v551 = NewGlobalRef(v794);
                v794 = sub_46EF4360ED20(a1, 14179, v551);
            }
            v553 = new Object[2];
            v558 = Long.valueOf();
            v553[0] = v558;
            v559 = Long.valueOf();
            v553[1] = v559;
            v563 = InternalUtil.invokeSpread();
            if ((Lf.S()) != 0) {
                if ((Lf.S().O(v801)) != 0) {
                    if ((Lf.S().O(v801).K(1)) != 0) {
                        if (v563 != 0) {
                            return false;
                        }
                    }
                }
            }
            // label LABEL_725:
            // label LABEL_726:
            return false;
            // goto LABEL_545;
            // goto LABEL_546;
            // goto LABEL_545;
        }
        v593 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_545;
        v594 = NativeSupport.raw(a1);
        // label LABEL_559:
        v599 = env;
        if (Pl.class == 0) {
            // goto LABEL_599;
        }
        if ((NativeSupport.raw(a1, v594, Pl.class)) == 0) {
            if ((v594 instanceof Pl) != 0) {
                // label LABEL_684:
                // goto LABEL_685;
            }
            // goto LABEL_600;
        }
        // label LABEL_680:
        // label LABEL_605:
        if (((int)(NativeSupport.raw(14174, v794))) != 0) {
            // goto LABEL_656;
        }
        if (Object.class == 0) {
            // goto LABEL_676;
        }
        if (lookup == 0) {
            // goto LABEL_676;
        }
        v646 = Object.lookup();
        // goto LABEL_676;
        v648 = env;
        if (Class.class == 0) {
            // goto LABEL_669;
        }
        v649 = NativeSupport.raw(a1, 3, Class.class, 0);
        v648 = env;
        // label LABEL_669:
        v698 = NativeSupport.raw(a1);
        // goto LABEL_682;
        NativeSupport.raw(a1, v649, 2, v652);
        if (methodType == 0) {
            // goto LABEL_676;
        }
        v656 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_676;
        }
        // goto LABEL_676;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_676;
        }
        v658 = env;
        if (self.findStatic == 0) {
            v698 = NativeSupport.raw(a1);
            // goto LABEL_682;
        }
        v787 = NativeSupport.raw(a1, aBxes);
        v646.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_676;
        }
        if (Pl.class == 0) {
            // label LABEL_650:
            v400 = NativeSupport.exceptionOccurred();
            // goto LABEL_730;
        }
        v664 = env;
        v665 = NativeSupport.raw(a1, 3, Class.class, 0, v787, v656, MethodHandles.Lookup.class);
        v664 = env;
        NativeSupport.raw(a1, v665, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_633:
            v683 = NativeSupport.exceptionOccurred();
            // goto LABEL_653;
        }
        v670 = env;
        if (Long.TYPE == 0) {
            v683 = NativeSupport.raw(a1);
            // goto LABEL_653;
        }
        v672 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v665[1] = v672;
        v665[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_633;
        }
        v675 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_633;
        }
        v664 = env;
        v677 = NativeSupport.raw(a1, 3, Object.class, 0, v665);
        v677[0] = v646;
        v677[1] = "a";
        v677[2] = v675;
        if (InternalUtil.class == 0) {
            // goto LABEL_633;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_633;
        }
        v794 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_633;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_633;
        }
        v794 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_633;
        }
        v700 = NewGlobalRef(v794);
        v794 = sub_46EF4360ED20(a1, 14174, v700);
        // label LABEL_656:
        v648 = env;
        v702 = NativeSupport.raw(a1, 3, Object.class, 0);
        v702[0] = v594;
        v708 = Long.valueOf();
        v702[1] = v708;
        v709 = Long.valueOf();
        v702[2] = v709;
        v713 = InternalUtil.invokeSpread();
        if (v713 != 0) {
            Throw();
        } else {
            v720 = env;
            if (NullPointerException.class == 0) {
                v698 = NativeSupport.raw(a1);
                // label LABEL_682:
                v444 = env;
                if ((NativeSupport.raw(a1, v698, Pl.class)) != 0) {
                    // goto LABEL_684;
                }
                // label LABEL_730:
                v716 = env;
                // goto LABEL_731;
                // label LABEL_729:
                NativeSupport.raw(a1);
                // goto LABEL_730;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // label LABEL_676:
        v698 = NativeSupport.exceptionOccurred();
        // goto LABEL_682;
        // goto LABEL_669;
        v683 = NativeSupport.raw(a1);
        // label LABEL_653:
        if ((v683 instanceof Pl) == 0) {
            // goto LABEL_673;
        }
        // label LABEL_685:
        if (((int)(NativeSupport.raw(14177, v794))) == 0) {
            v724 = Object.lookup();
            return false;
            v726 = new Class[3];
            v726[0] = MethodHandles.Lookup.class;
            v726[1] = String.class;
            v726[2] = MethodType.class;
            v733 = MethodType.methodType();
            return false;
            v724.findStatic();
            return false;
            v738 = new Class[3];
            v738[0] = Object.class;
            v738[1] = Long.TYPE;
            v738[2] = Long.TYPE;
            v747 = MethodType.methodType();
            v749 = new Object[3];
            v749[0] = v724;
            v749[1] = "a";
            v749[2] = v747;
            v794 = InternalUtil.invokeMethodHandle();
            v794 = InternalUtil.spreadOf();
            v755 = NewGlobalRef(v794);
            v794 = sub_46EF4360ED20(a1, 14177, v755);
        }
        v757 = new Object[3];
        v757[0] = v683;
        v762 = Long.valueOf();
        v757[1] = v762;
        v763 = Long.valueOf();
        v757[2] = v763;
        v767 = InternalUtil.invokeSpread();
        if (v767 != 0) {
            v716 = env;
            // goto LABEL_731;
        }
        // goto LABEL_725;
    }

    // native EA: 0x46ef4182d1c0  (([Ljava/lang/Object;)La/lz;)
    // lift confidence: low
    private static lz g(Object[] arg0) {
            byte v10;
            long v17;
            long v19;
            long v24;
            long v25;
            long v29;
            long v32;
            long v37;
            long v38;
            long v42;
            long v44;
            long v49;
            long v50;
            long v54;
            byte v59;
            long v71;
            long v73;
            long v80;
            long v85;
            long v94;
            long v96;
            long v102;
            long v104;
            long v109;
            long v110;
            long v113;
            long v115;
            long v117;
            long v124;
            long v129;
            long v138;
            long v140;
            long v144;
            long v146;
            long v151;
            long v152;
            long v156;
            long v158;
            long v160;
            long v161;
            long v168;
            long v170;
            long v174;
            long v179;
            long v181;
            long v184;
            long v186;
            long v192;
            long v194;
            long v195;
            long v201;
            long v202;
            long v206;
            long v213;
            long v224;
            long v227;
            long v231;
            long v236;
            long v242;
            long v244;
            long v246;
            long v254;
            long v260;
            long v264;
            long v267;
            long v271;
            long v277;
            long v279;
            long v283;
            long v287;
            long v289;
            long v291;
            long v294;
            long v298;
            long v303;
            long v310;
            long v313;
            long v315;
            long v321;
            long v323;
            long v329;
            long v330;
            long v334;
            long v336;
            long v338;
            long v345;
            long v350;
            long v359;
            long v361;
            long v367;
            long v369;
            long v374;
            long v375;
            long v379;
            int v381;
            long v386;
            long v388;
            long v395;
            long v403;
            long v409;
            long v412;
            long v414;
            long v420;
            long v422;
            long v424;
            long v431;
            long v437;
            long v443;
            long v446;
            long v448;
            long v452;
            long v454;
            long v456;
            long v462;
            long v467;
            long v470;
            long v478;
            long v480;
            long v484;
            long v485;
            long v486;
            long v490;
            long v491;
            long v493;
            long v495;
            long v497;
            long v504;
            long v509;
            long v518;
            long v520;
            long v526;
            long v528;
            long v533;
            long v534;
            long v538;
            long v545;
            long v547;
            long v550;
            long v559;
            long v562;
            long v563;
            long v564;
            long v565;
            long v566;
            long v568;
            long v572;
            long v576;
            long v577;
            long v578;
            long v579;

        v565 = 2;
        if (arg0 == 0) {
            // label LABEL_478:
            // label LABEL_479:
            // goto LABEL_481;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_479;
        }
        if (Long.class == 0) {
            // goto LABEL_481;
        }
        v10 = arg0[2] instanceof Long;
        if (v10 == 0) {
            // goto LABEL_336;
        }
        if (Long.class == 0) {
            // goto LABEL_481;
        }
        if (self.longValue == 0) {
            // goto LABEL_481;
        }
        if (arg0[2] == 0) {
            // goto LABEL_478;
        }
        v564 = arg0[2].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_481;
        }
        if (uS.class == 0) {
            // goto LABEL_481;
        }
        if (uS.b == 0) {
            // goto LABEL_481;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_481;
        }
        v17 = uS.b ^ v564;
        if (((int)(NativeSupport.raw(14164, v562))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_481;
            }
            if (lookup == 0) {
                // goto LABEL_481;
            }
            v386 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_481;
            }
            // goto LABEL_481;
            if (Class.class == 0) {
                // goto LABEL_481;
            }
            v388 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_481;
            }
            v388[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_481;
            }
            v388[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_481;
            }
            v388[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_481;
            }
            v395 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_481;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_481;
            }
            if (self.findStatic == 0) {
                // goto LABEL_481;
            }
            v386.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_481;
            }
            if (Boolean.class == 0) {
                // goto LABEL_481;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_481;
            }
            if (Class.class == 0) {
                // goto LABEL_481;
            }
            v403 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_481;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_481;
            }
            v409 = GetStaticObjectField(Long.class);
            v403[0] = v409;
            v403[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_481;
            }
            v412 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_481;
            }
            if (Object.class == 0) {
                // goto LABEL_481;
            }
            v414 = new Object[3];
            v414[0] = v386;
            v414[1] = "a";
            v414[2] = v412;
            if (InternalUtil.class == 0) {
                // goto LABEL_481;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_481;
            }
            v562 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_481;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_481;
            }
            v562 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_481;
            }
            v420 = NewGlobalRef(v562);
            v562 = sub_46EF4360ED20(a1, 14164, v420);
        }
        if (Object.class == 0) {
            // goto LABEL_481;
        }
        v19 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_481;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_481;
        }
        v24 = Long.valueOf();
        v19[0] = v24;
        if (NativeSupport.hasException()) {
            // goto LABEL_481;
        }
        v25 = Long.valueOf();
        v19[1] = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_481;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_481;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_481;
        }
        v29 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_481;
        }
        if (Boolean.class == 0) {
            // goto LABEL_481;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_481;
        }
        v563 = (int)(v29.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_481;
        }
        if (((int)(NativeSupport.raw(14165, v562))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_481;
            }
            if (lookup == 0) {
                // goto LABEL_481;
            }
            v422 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_481;
            }
            // goto LABEL_481;
            if (Class.class == 0) {
                // goto LABEL_481;
            }
            v424 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_481;
            }
            v424[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_481;
            }
            v424[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_481;
            }
            v424[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_481;
            }
            v431 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_481;
            }
            if (uS.class == 0) {
                // goto LABEL_481;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_481;
            }
            if (self.findStatic == 0) {
                // goto LABEL_481;
            }
            v568 = v422.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_481;
            }
            // goto LABEL_481;
            if (Class.class == 0) {
                // goto LABEL_481;
            }
            v437 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_481;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_481;
            }
            v443 = GetStaticObjectField(Long.class);
            v437[0] = v443;
            v437[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_481;
            }
            v446 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_481;
            }
            if (Object.class == 0) {
                // goto LABEL_481;
            }
            v448 = new Object[3];
            v448[0] = v422;
            v448[1] = "A";
            v448[2] = v446;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_481;
            }
            v562 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_481;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_481;
            }
            v562 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_481;
            }
            v452 = NewGlobalRef(v562);
            v562 = sub_46EF4360ED20(a1, 14165, v452);
        }
        if (Object.class == 0) {
            // goto LABEL_481;
        }
        v32 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_481;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_481;
        }
        v37 = Long.valueOf();
        v32[0] = v37;
        if (NativeSupport.hasException()) {
            // goto LABEL_481;
        }
        v38 = Long.valueOf();
        v32[1] = v38;
        if (NativeSupport.hasException()) {
            // goto LABEL_481;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_481;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_481;
        }
        v42 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_481;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_481;
        }
        if (((int)(NativeSupport.raw(14166, v562))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_481;
            }
            if (lookup == 0) {
                // goto LABEL_481;
            }
            v454 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_481;
            }
            // goto LABEL_481;
            if (Class.class == 0) {
                // goto LABEL_481;
            }
            v456 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_481;
            }
            v456[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_481;
            }
            v456[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_481;
            }
            v456[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_481;
            }
            v462 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_481;
            }
            // goto LABEL_481;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_481;
            }
            if (self.findStatic == 0) {
                // goto LABEL_481;
            }
            v454.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_481;
            }
            // goto LABEL_481;
            if (Class.class == 0) {
                // goto LABEL_481;
            }
            v467 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_481;
            }
            v470 = env;
            NativeSupport.raw(a1, v467, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_481;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_481;
            }
            v467[1] = Long.TYPE;
            v467[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_481;
            }
            v478 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_481;
            }
            if (Object.class == 0) {
                // goto LABEL_481;
            }
            v480 = new Object[3];
            v480[0] = v454;
            v480[1] = "\u00c5";
            v480[2] = v478;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_481;
            }
            v562 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_481;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_481;
            }
            v562 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_481;
            }
            v484 = NewGlobalRef(v562);
            v562 = sub_46EF4360ED20(a1, 14166, v484);
        }
        if (Object.class == 0) {
            // goto LABEL_481;
        }
        v44 = new Object[3];
        v44[0] = v42;
        if (Long.class == 0) {
            // goto LABEL_481;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_481;
        }
        v49 = Long.valueOf();
        v44[1] = v49;
        if (NativeSupport.hasException()) {
            // goto LABEL_481;
        }
        v50 = Long.valueOf();
        v44[2] = v50;
        if (NativeSupport.hasException()) {
            // goto LABEL_481;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_481;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_481;
        }
        v54 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_481;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_481;
        }
        v566 = 0;
        if ((((int)v566) >= arg0.length) || (((int)v566) < 0)) {
            // goto LABEL_3;
        }
        v565 = arg0[v566];
        if (wX.class == 0) {
            // goto LABEL_481;
        }
        if ((v565 instanceof wX) == 0) {
            // label LABEL_418:
            // goto LABEL_337;
        }
        if ((1 >= arg0.length) || (1 < 0)) {
            // goto LABEL_3;
        }
        if (i9.class == 0) {
            // goto LABEL_481;
        }
        v59 = arg0[1] instanceof i9;
        if (v59 == 0) {
            // label LABEL_336:
            // label LABEL_337:
            // goto LABEL_479;
        }
        if (fZ.class == 0) {
            // goto LABEL_481;
        }
        if (fZ.r == 0) {
            // goto LABEL_481;
        }
        v564 = fZ.r(v54);
        if (NativeSupport.hasException()) {
            // goto LABEL_481;
        }
        if (List.class == 0) {
            // goto LABEL_481;
        }
        if (self.iterator == 0) {
            // goto LABEL_481;
        }
        if (v564 == 0) {
            // goto LABEL_478;
        }
        v564 = v564.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_481;
        }
        v572 = v563;
        if (Iterator.class == 0) {
            // goto LABEL_481;
        }
        v579 = v17 ^ 0x550424A91BE3;
        while (1) {
            if (self.hasNext == 0) {
                // goto LABEL_481;
            }
            if (v564 == 0) {
                // goto LABEL_478;
            }
            v563 = (int)(v564.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_481;
            }
            if (((int)v563) == 0) {
                if (0 == 0) {
                    return null;
                }
                v486 = env;
                // label LABEL_486:
                NativeSupport.raw(a1, 0);
                return null;
            }
            if (self.next == 0) {
                // goto LABEL_481;
            }
            if (v564 == 0) {
                // goto LABEL_478;
            }
            v563 = v564.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_481;
            }
            if (GJ.class == 0) {
                // goto LABEL_481;
            }
            if ((v563 instanceof GJ) == 0) {
                // goto LABEL_418;
            }
            if (((int)(NativeSupport.raw(14167, v562))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_481;
                }
                if (lookup == 0) {
                    // goto LABEL_481;
                }
                v71 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_481;
                }
                // goto LABEL_481;
                if (Class.class == 0) {
                    // goto LABEL_481;
                }
                v73 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_481;
                }
                v73[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_481;
                }
                v73[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_481;
                }
                v73[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_481;
                }
                v80 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_481;
                }
                // goto LABEL_481;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_481;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_481;
                }
                v71.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_481;
                }
                // goto LABEL_481;
                if (Class.class == 0) {
                    // goto LABEL_481;
                }
                v85 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_481;
                }
                v85[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_481;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_481;
                }
                v85[1] = Long.TYPE;
                v85[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_481;
                }
                v94 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_481;
                }
                if (Object.class == 0) {
                    // goto LABEL_481;
                }
                v96 = new Object[3];
                v96[0] = v71;
                v96[1] = "\u00c5";
                v96[2] = v94;
                if (InternalUtil.class == 0) {
                    // goto LABEL_481;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_481;
                }
                v562 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_481;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_481;
                }
                v562 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_481;
                }
                v102 = NewGlobalRef(v562);
                v562 = sub_46EF4360ED20(a1, 14167, v102);
            }
            if (Object.class == 0) {
                // goto LABEL_481;
            }
            v104 = new Object[3];
            v104[0] = v563;
            if (Long.class == 0) {
                // goto LABEL_481;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_481;
            }
            v109 = Long.valueOf();
            v104[1] = v109;
            if (NativeSupport.hasException()) {
                // goto LABEL_481;
            }
            v110 = Long.valueOf();
            v104[2] = v110;
            if (NativeSupport.hasException()) {
                // goto LABEL_481;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_481;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_481;
            }
            v113 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_481;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_481;
            }
            if (((int)(NativeSupport.raw(14169, v562))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_481;
                }
                if (lookup == 0) {
                    // goto LABEL_481;
                }
                v115 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_481;
                }
                // goto LABEL_481;
                if (Class.class == 0) {
                    // goto LABEL_481;
                }
                v117 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_481;
                }
                v117[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_481;
                }
                v117[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_481;
                }
                v117[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_481;
                }
                v124 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_481;
                }
                // goto LABEL_481;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_481;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_481;
                }
                v115.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_481;
                }
                // goto LABEL_481;
                if (Class.class == 0) {
                    // goto LABEL_481;
                }
                v129 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_481;
                }
                v129[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_481;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_481;
                }
                v129[1] = Long.TYPE;
                v129[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_481;
                }
                v138 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_481;
                }
                if (Object.class == 0) {
                    // goto LABEL_481;
                }
                v140 = new Object[3];
                v140[0] = v115;
                v140[1] = "a";
                v140[2] = v138;
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_481;
                }
                v562 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_481;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_481;
                }
                v562 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_481;
                }
                v144 = NewGlobalRef(v562);
                v562 = sub_46EF4360ED20(a1, 14169, v144);
            }
            if (Object.class == 0) {
                // goto LABEL_481;
            }
            v146 = new Object[3];
            v146[0] = v113;
            if (Long.class == 0) {
                // goto LABEL_481;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_481;
            }
            v151 = Long.valueOf();
            v146[1] = v151;
            if (NativeSupport.hasException()) {
                // goto LABEL_481;
            }
            v152 = Long.valueOf();
            v146[2] = v152;
            if (NativeSupport.hasException()) {
                // goto LABEL_481;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_481;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_481;
            }
            v156 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_481;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_481;
            }
            if (v17 >= 2) {
                if (((int)(NativeSupport.raw(14170, v562))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_422;
                    }
                    if (lookup == 0) {
                        // goto LABEL_422;
                    }
                    v158 = Object.lookup();
                    // goto LABEL_422;
                    v160 = env;
                    if (Class.class == 0) {
                        // goto LABEL_421;
                    }
                    v161 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v160 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_421;
                    }
                    NativeSupport.raw(a1, v161, 0, MethodHandles.Lookup.class);
                    v160 = env;
                    if (String.class == 0) {
                        // goto LABEL_421;
                    }
                    NativeSupport.raw(a1, v161, 1, String.class);
                    v160 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_421;
                    }
                    NativeSupport.raw(a1, v161, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_422;
                    }
                    v168 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_422;
                    }
                    // goto LABEL_422;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_422;
                    }
                    v170 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_426;
                    }
                    v545 = NativeSupport.raw(a1, aBxes);
                    v158.findStatic();
                    // goto LABEL_422;
                    v160 = env;
                    if (Class.class == 0) {
                        // goto LABEL_421;
                    }
                    v174 = NativeSupport.raw(a1, 3, Class.class, 0, v545, v168);
                    v160 = env;
                    if (Object.class == 0) {
                        // goto LABEL_421;
                    }
                    NativeSupport.raw(a1, v174, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_422;
                    }
                    v179 = env;
                    if (Long.TYPE == 0) {
                        // label LABEL_420:
                        v485 = NativeSupport.raw(a1);
                        // goto LABEL_427;
                    }
                    v181 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v174[1] = v181;
                    v174[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_422;
                    }
                    v184 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_422;
                    }
                    v160 = env;
                    if (Object.class == 0) {
                        // goto LABEL_421;
                    }
                    v186 = NativeSupport.raw(a1, 3, Object.class, 0, v174);
                    v186[0] = v158;
                    v186[1] = "\u00c5";
                    v186[2] = v184;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_422;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_422;
                    }
                    v562 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_422;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_422;
                    }
                    v562 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_422;
                    }
                    v192 = NewGlobalRef(v562);
                    v562 = sub_46EF4360ED20(a1, 14170, v192);
                }
                v194 = env;
                if (Object.class == 0) {
                    // goto LABEL_433;
                }
                v195 = NativeSupport.raw(a1, 3, Object.class, 0, v146);
                v195[0] = v563;
                if (Long.class == 0) {
                    // goto LABEL_434;
                }
                if (Long.class == 0) {
                    // goto LABEL_434;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_434;
                }
                v201 = Long.valueOf();
                v195[1] = v201;
                if (NativeSupport.hasException()) {
                    // goto LABEL_422;
                }
                v202 = Long.valueOf();
                v195[2] = v202;
                if (NativeSupport.hasException()) {
                    // goto LABEL_422;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_434;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_434;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_434;
                }
                v206 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_422;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_422;
                }
                if (v206 != 0) {
                    break;
                }
            }
            // label LABEL_291:
            if (((int)(NativeSupport.raw(14176, v562))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_481;
                }
                if (lookup == 0) {
                    // goto LABEL_481;
                }
                v336 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_481;
                }
                // goto LABEL_481;
                if (Class.class == 0) {
                    // goto LABEL_481;
                }
                v338 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_481;
                }
                v338[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_481;
                }
                v338[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_481;
                }
                v338[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_481;
                }
                v345 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_481;
                }
                // goto LABEL_481;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_481;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_481;
                }
                v336.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_481;
                }
                // goto LABEL_481;
                if (Class.class == 0) {
                    // goto LABEL_481;
                }
                v350 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_481;
                }
                v350[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_481;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_481;
                }
                v350[1] = Long.TYPE;
                v350[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_481;
                }
                v359 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_481;
                }
                if (Object.class == 0) {
                    // goto LABEL_481;
                }
                v361 = new Object[3];
                v361[0] = v336;
                v361[1] = "\u00c5";
                v361[2] = v359;
                if (InternalUtil.class == 0) {
                    // goto LABEL_481;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_481;
                }
                v562 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_481;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_481;
                }
                v562 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_481;
                }
                v367 = NewGlobalRef(v562);
                v562 = sub_46EF4360ED20(a1, 14176, v367);
            }
            if (Object.class == 0) {
                // goto LABEL_481;
            }
            v369 = new Object[3];
            v369[0] = v156;
            if (Long.class == 0) {
                // goto LABEL_481;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_481;
            }
            v374 = Long.valueOf();
            v369[1] = v374;
            if (NativeSupport.hasException()) {
                // goto LABEL_481;
            }
            v375 = Long.valueOf();
            v369[2] = v375;
            if (NativeSupport.hasException()) {
                // goto LABEL_481;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_481;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_481;
            }
            v379 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_481;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_481;
            }
            v564 = v572;
            if ((((int)v572) != 0) || (v379 != 0)) {
                if (0 == 0) {
                    return null;
                }
                v486 = env;
                // goto LABEL_486;
            }
            v563 = 0;
            if (0 >= 0xFF) {
            } else {
                v381 = 0 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_481;
            }
        }
        if (((int)(NativeSupport.raw(14172, v562))) != 0) {
            // label LABEL_241:
            v194 = env;
            if (Object.class == 0) {
                // goto LABEL_433;
            }
            v279 = NativeSupport.raw(a1, 2, Object.class, 0, v195);
            if (Long.class == 0) {
                // goto LABEL_434;
            }
            if (Long.class == 0) {
                // goto LABEL_434;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_434;
            }
            v283 = Long.valueOf();
            v279[0] = v283;
            if (NativeSupport.hasException()) {
                // goto LABEL_422;
            }
            v279[1] = v563;
            if (InternalUtil.class == 0) {
                // goto LABEL_434;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_434;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_434;
            }
            v287 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_422;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_422;
            }
            if (((int)(NativeSupport.raw(14173, v562))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_434;
                }
                if (lookup == 0) {
                    // goto LABEL_434;
                }
                v289 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_422;
                }
                // goto LABEL_434;
                v194 = env;
                if (Class.class == 0) {
                    // goto LABEL_433;
                }
                v291 = NativeSupport.raw(a1, 3, Class.class, 0);
                v194 = env;
                // label LABEL_433:
                v491 = NativeSupport.raw(a1);
                // goto LABEL_435;
                NativeSupport.raw(a1, v291, 2, v294);
                if (methodType == 0) {
                    // goto LABEL_434;
                }
                v298 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_422;
                }
                // goto LABEL_434;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_434;
                }
                v170 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_426;
                }
                v550 = NativeSupport.raw(a1, aBxes);
                v289.findStatic();
                // goto LABEL_422;
                v160 = env;
                if (Class.class == 0) {
                    // goto LABEL_421;
                }
                v303 = NativeSupport.raw(a1, 4, Class.class, 0, v550, v298);
                v160 = env;
                if (Object.class == 0) {
                    // goto LABEL_421;
                }
                NativeSupport.raw(a1, v303, 0, Object.class);
                v303[1] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_422;
                }
                v179 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_420;
                }
                v310 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v303[2] = v310;
                v303[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_422;
                }
                v313 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_422;
                }
                v160 = env;
                if (Object.class == 0) {
                    // goto LABEL_421;
                }
                v315 = NativeSupport.raw(a1, 3, Object.class, 0, v303);
                v315[0] = v289;
                v315[1] = "\u00c5";
                v315[2] = v313;
                if (InternalUtil.class == 0) {
                    // goto LABEL_422;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_422;
                }
                v562 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_422;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_422;
                }
                v562 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_422;
                }
                v321 = NewGlobalRef(v562);
                v562 = sub_46EF4360ED20(a1, 14173, v321);
            }
            v194 = env;
            if (Object.class == 0) {
                // goto LABEL_433;
            }
            v323 = NativeSupport.raw(a1, 4, Object.class, 0, v279);
            v323[0] = v156;
            v323[1] = v287;
            v329 = Long.valueOf();
            v323[2] = v329;
            v330 = Long.valueOf();
            v323[3] = v330;
            v334 = InternalUtil.invokeSpread();
            // goto LABEL_291;
            // label LABEL_434:
            v491 = NativeSupport.exceptionOccurred();
            // label LABEL_435:
            v493 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v491, Pl.class)) != 0) {
                    // goto LABEL_437;
                }
            } else {
                NativeSupport.raw(a1);
            }
            Throw(v491);
            if (0 != 0) {
                // goto LABEL_482;
            }
            return null;
        }
        if (Object.class == 0) {
            // goto LABEL_422;
        }
        if (lookup == 0) {
            // goto LABEL_422;
        }
        v577 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_422;
        }
        if (Boolean.class == 0) {
            // goto LABEL_422;
        }
        v179 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_420;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v160 = env;
        if (Class.class == 0) {
            // goto LABEL_421;
        }
        v213 = NativeSupport.raw(a1, 1, Class.class, 0);
        v160 = env;
        if (Object.class == 0) {
            // goto LABEL_421;
        }
        NativeSupport.raw(a1, v213, 0, Object.class);
        if (MethodType.class == 0) {
            // goto LABEL_422;
        }
        if (MethodType.methodType == 0) {
            // goto LABEL_422;
        }
        v578 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_422;
        }
        if (uS.class == 0) {
            // goto LABEL_422;
        }
        if (MethodHandleNatives.class == 0) {
            // goto LABEL_422;
        }
        v224 = env;
        if (MethodHandleNatives.linkMethodHandleConstant == 0) {
            // goto LABEL_423;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v160 = env;
        if (Class.class == 0) {
            // label LABEL_421:
            v485 = NativeSupport.raw(a1);
            // goto LABEL_427;
        }
        v227 = NativeSupport.raw(a1, 3, Class.class, 0);
        if (Long.class == 0) {
            // goto LABEL_422;
        }
        v179 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_420;
        }
        v231 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v227[0] = v231;
        v160 = env;
        if (GJ.class == 0) {
            // goto LABEL_421;
        }
        NativeSupport.raw(a1, v227, 1, GJ.class);
        v160 = env;
        if (iq.class == 0) {
            // goto LABEL_421;
        }
        NativeSupport.raw(a1, v227, 2, iq.class);
        if (MethodType.class == 0) {
            // goto LABEL_422;
        }
        v236 = MethodType.methodType();
        v170 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_426:
            v485 = NativeSupport.raw(a1);
            // goto LABEL_427;
        }
        v559 = NativeSupport.raw(a1, "lambda$visibleClick$0");
        v576 = MethodHandleNatives.linkMethodHandleConstant();
        if (NativeSupport.hasException()) {
            // goto LABEL_422;
        }
        if (Boolean.class == 0) {
            // goto LABEL_422;
        }
        v179 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_420;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v160 = env;
        if (Class.class == 0) {
            // goto LABEL_421;
        }
        v242 = NativeSupport.raw(a1, 1, Class.class, 0);
        v242[0] = iq.class;
        v244 = MethodType.methodType();
        v160 = env;
        if (Class.class == 0) {
            // goto LABEL_421;
        }
        v246 = NativeSupport.raw(a1, 6, Class.class, 0, v242, uS.class, v559, v236);
        v160 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_421;
        }
        NativeSupport.raw(a1, v246, 0, MethodHandles.Lookup.class);
        v160 = env;
        if (String.class == 0) {
            // goto LABEL_421;
        }
        NativeSupport.raw(a1, v246, 1, String.class);
        v160 = env;
        if (MethodType.class == 0) {
            // goto LABEL_421;
        }
        NativeSupport.raw(a1, v246, 2, MethodType.class);
        v246[3] = MethodType.class;
        v160 = env;
        if (MethodHandle.class == 0) {
            // goto LABEL_421;
        }
        NativeSupport.raw(a1, v246, 4, MethodHandle.class);
        v160 = env;
        if (MethodType.class == 0) {
            // goto LABEL_421;
        }
        NativeSupport.raw(a1, v246, 5, MethodType.class);
        v254 = MethodType.methodType();
        v170 = env;
        if (self.findStatic == 0) {
            // goto LABEL_426;
        }
        v547 = NativeSupport.raw(a1, "metafactory");
        v577.findStatic();
        v160 = env;
        if (Class.class == 0) {
            // goto LABEL_421;
        }
        v260 = NativeSupport.raw(a1, 2, Class.class, 0, v547, v254);
        v179 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_420;
        }
        v264 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v260[0] = v264;
        v160 = env;
        if (GJ.class == 0) {
            // goto LABEL_421;
        }
        NativeSupport.raw(a1, v260, 1, GJ.class);
        v267 = MethodType.methodType();
        v160 = env;
        if (Object.class == 0) {
            // goto LABEL_421;
        }
        v271 = NativeSupport.raw(a1, 6, Object.class, 0, v260);
        v271[0] = v577;
        v271[1] = "test";
        v271[2] = v267;
        v271[3] = v578;
        v271[4] = v576;
        v271[5] = v244;
        v562 = InternalUtil.invokeMethodHandle();
        v562 = InternalUtil.spreadOf();
        v277 = NewGlobalRef(v562);
        v562 = sub_46EF4360ED20(a1, 14172, v277);
        // goto LABEL_241;
        // label LABEL_422:
        v224 = env;
        // label LABEL_423:
        v485 = NativeSupport.raw(a1);
        // label LABEL_427:
        v490 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v485, Pl.class)) == 0) {
                // goto LABEL_431;
            }
            // label LABEL_437:
            if (((int)(NativeSupport.raw(14175, v562))) != 0) {
                // label LABEL_466:
                if (Object.class == 0) {
                    // goto LABEL_481;
                }
                v528 = new Object[3];
                v528[0] = v485;
                if (Long.class == 0) {
                    // goto LABEL_481;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_481;
                }
                v533 = Long.valueOf();
                v528[1] = v533;
                if (NativeSupport.hasException()) {
                    // goto LABEL_481;
                }
                v534 = Long.valueOf();
                v528[2] = v534;
                if (NativeSupport.hasException()) {
                    // goto LABEL_481;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_481;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_481;
                }
                v538 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_481;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_481;
                }
                if (v538 == 0) {
                    // goto LABEL_478;
                }
                Throw();
                if (0 != 0) {
                    // goto LABEL_482;
                }
            } else {
                v495 = Object.lookup();
                v497 = new Class[3];
                v497[0] = MethodHandles.Lookup.class;
                v497[1] = String.class;
                v497[2] = MethodType.class;
                v504 = MethodType.methodType();
                v495.findStatic();
                v509 = new Class[3];
                v509[0] = Object.class;
                v509[1] = Long.TYPE;
                v509[2] = Long.TYPE;
                v518 = MethodType.methodType();
                v520 = new Object[3];
                v520[0] = v495;
                v520[1] = "a";
                v520[2] = v518;
                v562 = InternalUtil.invokeMethodHandle();
                v562 = InternalUtil.spreadOf();
                v526 = NewGlobalRef(v562);
                v562 = sub_46EF4360ED20(a1, 14175, v526);
                // goto LABEL_466;
                // label LABEL_481:
                if (0 != 0) {
                    // label LABEL_482:
                    PopLocalFrame(0);
                }
            }
        } else {
            NativeSupport.raw(a1);
            // label LABEL_431:
            Throw(v485);
            if (0 != 0) {
                // goto LABEL_482;
            }
        }
    }

    // native EA: 0x46ef41833760  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean m(Object[] arg0) {
            byte v18;
            long v25;
            long v26;
            long v30;
            long v35;
            long v36;
            long v40;
            long v42;
            long v47;
            long v48;
            long v52;
            long v54;
            long v59;
            long v60;
            long v64;
            long v68;
            long v74;
            long v78;
            long v81;
            long v90;
            long v92;
            long v96;
            long v98;
            long v103;
            long v104;
            long v108;
            long v113;
            long v118;
            long v124;
            long v135;
            long v140;
            long v142;
            long v148;
            long v150;
            long v154;
            long v158;
            long v161;
            long v167;
            long v176;
            long v184;
            long v190;
            long v193;
            long v201;
            long v208;
            long v216;
            long v219;
            long v223;
            long v225;
            long v229;
            long v233;
            long v237;
            int v241;
            long v245;
            long v264;
            long v277;
            long v282;
            long v284;
            long v286;
            long v294;
            long v300;
            long v314;
            long v318;
            long v324;
            long v326;
            long v331;
            long v332;
            long v335;
            long v354;
            long v362;
            long v367;
            long v369;
            long v371;
            long v379;
            long v385;
            long v394;
            long v398;
            long v402;
            long v404;
            long v408;
            long v412;
            long v418;
            long v420;
            long v423;
            long v428;
            long v434;
            long v440;
            long v443;
            long v445;
            long v451;
            long v454;
            long v457;
            long v462;
            long v465;
            long v468;
            long v476;
            long v478;
            long v482;
            long v485;
            long v488;
            long v493;
            long v496;
            long v503;
            long v505;
            long v509;
            long v534;
            long v535;
            long v536;
            long v537;
            long v538;
            long v539;
            long v540;
            long v541;
            long v543;
            long v546;
            long v547;
            long v548;
            long v549;
            long v550;

        v541 = 0;
        if (arg0 == 0) {
            // goto LABEL_380;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_383;
        }
        if ((arg0[0] instanceof wX) == 0) {
            // goto LABEL_381;
        }
        v541 = 4;
        if (arg0.length <= 4) {
            // goto LABEL_6;
        }
        if ((arg0[4] instanceof C01) == 0) {
            // goto LABEL_381;
        }
        v541 = 2;
        if (arg0.length <= 2) {
            // goto LABEL_6;
        }
        if ((arg0[2] instanceof lz) == 0) {
            // goto LABEL_381;
        }
        v541 = 3;
        if (arg0.length <= 3) {
            // goto LABEL_6;
        }
        if ((arg0[3] instanceof lk) == 0) {
            // label LABEL_381:
            // label LABEL_382:
            // label LABEL_383:
            // goto LABEL_384;
        }
        v541 = 1;
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        v18 = arg0[1] instanceof Long;
        if (v18 == 0) {
            // goto LABEL_382;
        }
        if (arg0[1] == 0) {
            // goto LABEL_380;
        }
        v540 = arg0[1].longValue();
        v25 = uS.b ^ v540;
        v539 = (int)(((int)(v25 >>> 32)) >>> 32);
        v538 = v25 ^ 0x38A64374E878;
        v540 = v25 ^ 0x38A64374E878;
        v539 = 1;
        v26 = new boolean[1];
        if (v26 == 0) {
            return false;
        }
        v541 = 0;
        if ((((int)v541) >= v26.length) || (((int)v541) < 0)) {
            // goto LABEL_6;
        }
        NativeSupport.setByteArrayRegion(v26, (int)v541, 1, &0);
        if (((int)(NativeSupport.raw(14180, v534))) == 0) {
            v418 = Object.lookup();
            return false;
            v420 = new Class[3];
            v423 = env;
            NativeSupport.raw(a1, v420, 0, MethodHandles.Lookup.class);
            v420[1] = String.class;
            v420[2] = MethodType.class;
            v428 = MethodType.methodType();
            v535 = v418.findStatic();
            return false;
            v434 = new Class[2];
            v440 = GetStaticObjectField(Long.class);
            v434[0] = v440;
            v434[1] = Long.TYPE;
            v443 = MethodType.methodType();
            v445 = new Object[3];
            v445[0] = v418;
            v445[1] = "a";
            v445[2] = v443;
            v534 = InternalUtil.invokeMethodHandle();
            v534 = InternalUtil.spreadOf();
            v451 = NewGlobalRef(v534);
            v534 = sub_46EF4360ED20(a1, 14180, v451);
        }
        v30 = new Object[2];
        v35 = Long.valueOf();
        v30[0] = v35;
        v36 = Long.valueOf();
        v30[1] = v36;
        v40 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(14181, v534))) == 0) {
            v536 = Object.lookup();
            return false;
            v454 = new Class[3];
            v457 = env;
            NativeSupport.raw(a1, v454, 0, MethodHandles.Lookup.class);
            v454[1] = String.class;
            v454[2] = MethodType.class;
            v462 = MethodType.methodType();
            return false;
            v537 = v536.findStatic();
            return false;
            v465 = new Class[3];
            v468 = env;
            NativeSupport.raw(a1, v465, 0, Object.class);
            v465[1] = Long.TYPE;
            v465[2] = Long.TYPE;
            v476 = MethodType.methodType();
            v478 = new Object[3];
            v478[0] = v536;
            v478[1] = "a";
            v478[2] = v476;
            v534 = InternalUtil.invokeMethodHandle();
            v534 = InternalUtil.spreadOf();
            v482 = NewGlobalRef(v534);
            v534 = sub_46EF4360ED20(a1, 14181, v482);
        }
        v42 = new Object[3];
        v42[0] = self;
        v47 = Long.valueOf();
        v42[1] = v47;
        v48 = Long.valueOf();
        v42[2] = v48;
        v52 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(14182, v534))) == 0) {
            v536 = Object.lookup();
            return false;
            v485 = new Class[3];
            v488 = env;
            NativeSupport.raw(a1, v485, 0, MethodHandles.Lookup.class);
            v485[1] = String.class;
            v485[2] = MethodType.class;
            v493 = MethodType.methodType();
            return false;
            v537 = v536.findStatic();
            v496 = new Class[2];
            v496[0] = Long.TYPE;
            v496[1] = Long.TYPE;
            v503 = MethodType.methodType();
            v505 = new Object[3];
            v505[0] = v536;
            v505[1] = "A";
            v505[2] = v503;
            v534 = InternalUtil.invokeMethodHandle();
            v534 = InternalUtil.spreadOf();
            v509 = NewGlobalRef(v534);
            v534 = sub_46EF4360ED20(a1, 14182, v509);
        }
        v54 = new Object[2];
        v59 = Long.valueOf();
        v54[0] = v59;
        v60 = Long.valueOf();
        v54[1] = v60;
        v64 = InternalUtil.invokeSpread();
        if (v52 == 0) {
            // goto LABEL_380;
        }
        v540 = v52.c(v64);
        if (((int)(NativeSupport.raw(14183, v534))) == 0) {
            v536 = Object.lookup();
            v68 = new Class[3];
            v68[0] = MethodHandles.Lookup.class;
            v68[1] = String.class;
            v68[2] = MethodType.class;
            v74 = MethodType.methodType();
            v535 = v536.findStatic();
            v78 = new Class[3];
            v81 = env;
            NativeSupport.raw(a1, v78, 0, Object.class);
            v78[1] = Long.TYPE;
            v78[2] = Long.TYPE;
            v90 = MethodType.methodType();
            v92 = new Object[3];
            v92[0] = v536;
            v92[1] = "\u00c5";
            v92[2] = v90;
            v534 = InternalUtil.invokeMethodHandle();
            v534 = InternalUtil.spreadOf();
            v96 = NewGlobalRef(v534);
            v534 = sub_46EF4360ED20(a1, 14183, v96);
        }
        v98 = new Object[3];
        v98[0] = arg0[2];
        v103 = Long.valueOf();
        v98[1] = v103;
        v104 = Long.valueOf();
        v98[2] = v104;
        v108 = InternalUtil.invokeSpread();
        return false;
        if ((*((v108) + 1)) == 0) {
            // goto LABEL_467;
        }
        *((v108) + 1)[0] = /*value unresolved*/ null;
        v113 = Long.valueOf(v108);
        v108[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_467;
        }
        v541 = self.P(v108);
        if (v540 == 0) {
            // goto LABEL_467;
        }
        v540 = v540.A(v541);
        if (((int)(NativeSupport.raw(14184, v534))) == 0) {
            v536 = Object.lookup();
            return false;
            v118 = new Class[3];
            v118[0] = MethodHandles.Lookup.class;
            v118[1] = String.class;
            v118[2] = MethodType.class;
            v124 = MethodType.methodType();
            v536 = v536.findStatic();
            v135 = new Class[2];
            v135[0] = Integer.TYPE;
            v135[1] = Long.TYPE;
            v140 = MethodType.methodType();
            v142 = new Object[3];
            v142[0] = v536;
            v142[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
            v142[2] = v140;
            v534 = InternalUtil.invokeMethodHandle();
            v534 = InternalUtil.spreadOf();
            v148 = NewGlobalRef(v534);
            v534 = sub_46EF4360ED20(a1, 14184, v148);
        }
        v150 = new Object[2];
        v154 = Integer.valueOf();
        v150[0] = v154;
        v158 = Long.valueOf();
        v150[1] = v158;
        v161 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(14185, v534))) == 0) {
            v546 = Object.lookup();
            v167 = env;
            NativeSupport.raw(a1, Boolean.class);
            new Class[0];
            v537 = MethodType.methodType();
            v176 = new Class[3];
            v176[0] = wX.class;
            v176[1] = Long.TYPE;
            v176[2] = lk.class;
            v184 = MethodType.methodType();
            v535 = MethodHandleNatives.linkMethodHandleConstant();
            v190 = new Class[0];
            v548 = MethodType.methodType();
            return false;
            v193 = new Class[6];
            v193[0] = MethodHandles.Lookup.class;
            v193[1] = String.class;
            v193[2] = MethodType.class;
            v193[3] = MethodType.class;
            v193[4] = MethodHandle.class;
            v193[5] = MethodType.class;
            v201 = MethodType.methodType();
            v546 = v546.findStatic();
            return false;
            v208 = new Class[4];
            v208[0] = uS.class;
            v208[1] = wX.class;
            v208[2] = Long.TYPE;
            v208[3] = lk.class;
            v216 = MethodType.methodType();
            v219 = new Object[6];
            v219[0] = v546;
            v219[1] = "getAsBoolean";
            v219[2] = v216;
            v219[3] = v537;
            v219[4] = v535;
            v219[5] = v548;
            v534 = InternalUtil.invokeMethodHandle();
            v534 = InternalUtil.spreadOf();
            v223 = NewGlobalRef(v534);
            v534 = sub_46EF4360ED20(a1, 14185, v223);
        }
        v225 = new Object[4];
        v225[0] = self;
        v225[1] = arg0[0];
        v229 = Long.valueOf();
        v225[2] = v229;
        v225[3] = arg0[3];
        v233 = InternalUtil.invokeSpread();
        v543 = 2;
        if (v233 == 0) {
            // goto LABEL_467;
        }
        v233[0] = /*value unresolved*/ null;
        v237 = v161.intValue();
        v241 = v161.intValue();
        if ((v161.intValue()) == 0) {
            // goto LABEL_467;
        }
        v241[0] = /*value unresolved*/ null;
        v245 = Long.valueOf(v25 ^ 0x77688C294D8E);
        // [invalid target] v25 ^ 0x77688C294D8E[0] = /*value unresolved*/ null;
        v541 = self.T(v25 ^ 0x77688C294D8E);
        if (v540 == 0) {
            // goto LABEL_380;
        }
        v540 = v540.V(v541);
        v543 = v25 ^ 0xE0EA8E77;
        if (((int)(NativeSupport.raw(14186, v534))) == 0) {
            v535 = Object.lookup();
            new Class[0];
            v536 = MethodType.methodType();
            v264 = new Class[7];
            v264[0] = boolean[].class;
            v264[1] = wX.class;
            v264[2] = Integer.TYPE;
            v264[3] = lz.class;
            v264[4] = lk.class;
            v264[5] = Integer.TYPE;
            v264[6] = C01.class;
            v277 = MethodType.methodType();
            v537 = MethodHandleNatives.linkMethodHandleConstant();
            v282 = new Class[0];
            v284 = MethodType.methodType();
            return false;
            v286 = new Class[6];
            v286[0] = MethodHandles.Lookup.class;
            v286[1] = String.class;
            v286[2] = MethodType.class;
            v286[3] = MethodType.class;
            v286[4] = MethodHandle.class;
            v286[5] = MethodType.class;
            v294 = MethodType.methodType();
            return false;
            v535 = v535.findStatic();
            return false;
            v300 = new Class[8];
            v300[0] = uS.class;
            v300[1] = boolean[].class;
            v300[2] = wX.class;
            v300[3] = Integer.TYPE;
            v300[4] = lz.class;
            v300[5] = lk.class;
            v300[6] = Integer.TYPE;
            v300[7] = C01.class;
            v314 = MethodType.methodType();
            v318 = new Object[6];
            v318[0] = v535;
            v318[1] = "getAsBoolean";
            v318[2] = v314;
            v318[3] = v536;
            v318[4] = v537;
            v318[5] = v284;
            v534 = InternalUtil.invokeMethodHandle();
            v534 = InternalUtil.spreadOf();
            v324 = NewGlobalRef(v534);
            v534 = sub_46EF4360ED20(a1, 14186, v324);
        }
        v326 = new Object[8];
        v326[0] = self;
        v326[1] = v26;
        v326[2] = arg0[0];
        v331 = Integer.valueOf();
        v326[3] = v331;
        v326[4] = arg0[2];
        v326[5] = arg0[3];
        v332 = Integer.valueOf();
        v326[6] = v332;
        v326[7] = arg0[4];
        v335 = InternalUtil.invokeSpread();
        if (v540 == 0) {
            // goto LABEL_380;
        }
        v540 = v540.F(v335);
        if (((int)(NativeSupport.raw(14187, v534))) == 0) {
            v547 = Object.lookup();
            new Class[0];
            v549 = MethodType.methodType();
            v354 = new Class[3];
            v354[0] = wX.class;
            v354[1] = boolean[].class;
            v354[2] = Long.TYPE;
            v362 = MethodType.methodType();
            v550 = MethodHandleNatives.linkMethodHandleConstant();
            v367 = new Class[0];
            v369 = MethodType.methodType();
            return false;
            v371 = new Class[6];
            v371[0] = MethodHandles.Lookup.class;
            v371[1] = String.class;
            v371[2] = MethodType.class;
            v371[3] = MethodType.class;
            v371[4] = MethodHandle.class;
            v371[5] = MethodType.class;
            v379 = MethodType.methodType();
            return false;
            v547.findStatic();
            return false;
            v385 = new Class[4];
            v385[0] = uS.class;
            v385[1] = wX.class;
            v385[2] = boolean[].class;
            v385[3] = Long.TYPE;
            v394 = MethodType.methodType();
            v398 = new Object[6];
            v398[0] = v547;
            v398[1] = "run";
            v398[2] = v394;
            v398[3] = v549;
            v398[4] = v550;
            v398[5] = v369;
            v534 = InternalUtil.invokeMethodHandle();
            v534 = InternalUtil.spreadOf();
            v402 = NewGlobalRef(v534);
            v534 = sub_46EF4360ED20(a1, 14187, v402);
        }
        v404 = new Object[4];
        v404[0] = self;
        v404[1] = arg0[0];
        v404[2] = v26;
        v408 = Long.valueOf();
        v404[3] = v408;
        v412 = InternalUtil.invokeSpread();
        if (v540 == 0) {
            // goto LABEL_380;
        }
        v540 = v540.X(v412);
        if (v540 == 0) {
            // label LABEL_380:
            // goto LABEL_383;
        }
        v540 = v540.n();
        if (v40 != 0) {
            v539 = v40.b(v540);
            return false;
        }
        // goto LABEL_380;
    }

    // native EA: 0x46ef4183a0f0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean W(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x3, CallObjectMethodA x3, CallStaticBooleanMethodA x1, CallStaticObjectMethodA x4, CallVoidMethodA x1, ExceptionCheck x271, ExceptionClear x37, ExceptionOccurred x91, GetArrayLength x5, GetObjectArrayElement x5, GetObjectField x2, GetStaticLongField x1, GetStaticObjectField x54, IsInstanceOf x43, IsSameObject x1, NewGlobalRef x24, NewObjectArray x100, NewStringUTF x48, SetObject
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef41849aa0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean p(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallObjectMethodA x8, CallStaticBooleanMethodA x1, CallStaticObjectMethodA x4, ExceptionCheck x274, ExceptionClear x166, ExceptionOccurred x180, GetArrayLength x2, GetObjectArrayElement x2, GetStaticLongField x1, GetStaticObjectField x66, IsInstanceOf x165, NewGlobalRef x24, NewObjectArray x107, NewStringUTF x51, SetObjectArrayElement x313, Throw x5, ThrowNew x4
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef4185cb70  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean D(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x2, CallObjectMethodA x2, CallStaticBooleanMethodA x2, CallStaticObjectMethodA x2, ExceptionCheck x274, ExceptionClear x180, ExceptionOccurred x222, GetArrayLength x4, GetObjectArrayElement x4, GetStaticLongField x1, GetStaticObjectField x56, IsInstanceOf x183, NewGlobalRef x26, NewObjectArray x104, NewStringUTF x52, SetObjectArrayElement x300, Throw x9, ThrowNew x13
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef41870360  (([Ljava/lang/Object;)La/tY;)
    // lift confidence: low
    private tY P(Object[] arg0) {
            byte v8;
            long v15;
            long v20;
            long v31;
            long v36;
            long v37;
            long v41;
            byte v44;
            long v54;
            long v56;
            long v63;
            long v68;
            long v71;
            long v79;
            long v81;
            long v87;
            long v91;
            long v92;
            long v93;
            long v94;
            long v96;

        v93 = 0;
        if (arg0 == 0) {
            // goto LABEL_61;
        }
        if (arg0.length <= 0) {
            // goto LABEL_62;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_63:
            // label LABEL_64:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_61;
        }
        v92 = arg0[0].longValue();
        v15 = uS.b ^ v92;
        v92 = 2;
        v20 = new CEb[2];
        if (v20 == 0) {
            return null;
        }
        v94 = 0;
        v20[(int)v94] = CEb.W;
        v94 = 1;
        v20[(int)v94] = CEb.y;
        v91 = tY.A(&CEb.x);
        v92 = 2;
        if (v91 == 0) {
            // goto LABEL_61;
        }
        v91 = v91.f(v92);
        v92 = 4;
        if (v91 == 0) {
            // label LABEL_61:
            // goto LABEL_64;
        }
        v91 = v91.J(v92);
        if (self == 0) {
        }
        if (((int)(NativeSupport.raw(14239, v96))) == 0) {
            v54 = Object.lookup();
            return null;
            v56 = new Class[3];
            v56[0] = MethodHandles.Lookup.class;
            v56[1] = String.class;
            v56[2] = MethodType.class;
            v63 = MethodType.methodType();
            return null;
            v54.findStatic();
            return null;
            v68 = new Class[3];
            v71 = env;
            NativeSupport.raw(a1, v68, 0, Object.class);
            v68[1] = Long.TYPE;
            v68[2] = Long.TYPE;
            v79 = MethodType.methodType();
            v81 = new Object[3];
            v81[0] = v54;
            v81[1] = "\u00c5";
            v81[2] = v79;
            v96 = InternalUtil.invokeMethodHandle();
            v96 = InternalUtil.spreadOf();
            v87 = NewGlobalRef(v96);
            v96 = sub_46EF4360ED20(a1, 14239, v87);
        }
        v31 = new Object[3];
        v31[0] = self.c;
        v36 = Long.valueOf();
        v31[1] = v36;
        v37 = Long.valueOf();
        v31[2] = v37;
        v41 = InternalUtil.invokeSpread();
        v94 = 1;
        if ((((int)v94) >= arg0.length) || (((int)v94) < 0)) {
            // label LABEL_62:
            // goto LABEL_64;
        }
        v93 = arg0[v94];
        v44 = v93 instanceof mz;
        if (v44 == 0) {
            // goto LABEL_63;
        }
        if (v41 == 0) {
            // goto LABEL_61;
        }
        v92 = v41.Q(v93);
        if (v91 == 0) {
            // goto LABEL_61;
        }
        v91 = v91.u(v92);
        if (v91 != 0) {
            v91 = v91.Y();
            return null;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef41871540  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean z(Object[] arg0) {
            byte v13;
            long v24;
            long v26;
            long v31;
            long v32;
            long v36;
            long v42;
            boolean v47;
            long v49;
            long v50;
            long v56;
            long v57;
            long v61;
            long v63;
            long v65;
            long v68;
            long v74;
            long v80;
            long v86;
            long v89;
            long v91;
            long v97;
            long v99;
            long v100;
            long v106;
            long v107;
            long v111;
            long v113;
            long v119;
            long v120;
            long v124;
            long v126;
            long v128;
            long v131;
            long v134;
            long v136;
            long v140;
            long v146;
            long v148;
            long v151;
            long v153;
            long v159;
            long v161;
            long v167;
            long v168;
            long v172;
            long v174;
            long v175;
            long v177;
            long v178;
            long v180;
            long v187;
            long v189;
            long v193;
            long v199;
            long v202;
            long v205;
            long v207;
            long v213;
            long v216;
            long v218;
            long v220;
            long v227;
            long v232;
            long v241;
            long v243;
            long v249;
            long v253;
            long v260;
            long v266;
            long v270;
            long v273;
            long v275;
            long v281;
            long v283;
            long v285;
            long v291;
            long v296;
            long v302;
            long v305;
            long v307;
            long v313;
            long v317;
            long v322;
            long v323;
            long v327;
            long v328;
            long v332;
            long v334;
            long v341;
            long v346;
            long v355;
            long v357;
            long v363;
            long v366;
            long v367;
            long v369;
            long v370;
            long v374;
            long v375;
            long v376;
            long v378;

        if (arg0 == 0) {
            // goto LABEL_288;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_289;
        }
        if ((arg0[0] instanceof wX) == 0) {
            // goto LABEL_59;
        }
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        v13 = arg0[1] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_60;
        }
        if (arg0[1] == 0) {
            // goto LABEL_288;
        }
        v376 = arg0[1].longValue();
        if ((((int)2) >= arg0.length) || (((int)2) < 0)) {
            // goto LABEL_6;
        }
        if ((arg0[2] instanceof lk) == 0) {
            // label LABEL_59:
            // label LABEL_60:
            // goto LABEL_289;
        }
        v24 = uS.b ^ v376;
        if (((int)(NativeSupport.raw(14240, v374))) == 0) {
            v63 = Object.lookup();
            return false;
            v65 = new Class[3];
            v68 = env;
            NativeSupport.raw(a1, v65, 0, MethodHandles.Lookup.class);
            v65[1] = String.class;
            v65[2] = MethodType.class;
            v74 = MethodType.methodType();
            v63.findStatic();
            v80 = new Class[2];
            v86 = GetStaticObjectField(Long.class);
            v80[0] = v86;
            v80[1] = Long.TYPE;
            v89 = MethodType.methodType();
            v91 = new Object[3];
            v91[0] = v63;
            v91[1] = "a";
            v91[2] = v89;
            v374 = InternalUtil.invokeMethodHandle();
            v374 = InternalUtil.spreadOf();
            v97 = NewGlobalRef(v374);
            v374 = sub_46EF4360ED20(a1, 14240, v97);
        }
        v26 = new Object[2];
        v31 = Long.valueOf();
        v26[0] = v31;
        v32 = Long.valueOf();
        v26[1] = v32;
        v36 = InternalUtil.invokeSpread();
        v375 = (int)(v36.booleanValue());
        return false;
        v42 = Long.valueOf(v24 ^ 0x73B1CB42F947);
        // [invalid target] v24 ^ 0x73B1CB42F947[0] = /*value unresolved*/ null;
        if (arg0[0] == 0) {
            // goto LABEL_288;
        }
        arg0[0][0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_288;
        }
        v376 = self.Y(arg0[0]);
        v47 = ((int)v375) == 0;
        if (!v47) {
            // label LABEL_46:
            if (((int)(NativeSupport.raw(14246, v374))) != 0) {
                // goto LABEL_47;
            }
            // label LABEL_158:
            v175 = NativeSupport.exceptionOccurred();
            // goto LABEL_189;
            v49 = env;
            v180 = NativeSupport.raw(a1, 3, Class.class, 0);
            v49 = env;
            NativeSupport.raw(a1, v180, 0, MethodHandles.Lookup.class);
            v49 = env;
            NativeSupport.raw(a1, v180, 1, String.class);
            v49 = env;
            NativeSupport.raw(a1, v180, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_158;
            }
            v187 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_158;
            }
            // goto LABEL_158;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_158;
            }
            v189 = env;
            if (self.findStatic != 0) {
                v367 = NativeSupport.raw(a1, aBxes);
                v174.findStatic();
                // goto LABEL_158;
                v49 = env;
                if (Class.class == 0) {
                    // goto LABEL_188;
                }
                v193 = NativeSupport.raw(a1, 4, Class.class, 0, v367, v187, MethodHandles.Lookup.class);
                v49 = env;
                if (Object.class == 0) {
                    // goto LABEL_188;
                }
                NativeSupport.raw(a1, v193, 0, Object.class);
                v193[1] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_158;
                }
                v199 = env;
                v202 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v193[2] = v202;
                v193[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_158;
                }
                v205 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_158;
                }
                v49 = env;
                v207 = NativeSupport.raw(a1, 3, Object.class, 0, v193);
                v207[0] = v174;
                v207[1] = "a";
                v207[2] = v205;
                v374 = InternalUtil.invokeMethodHandle();
                v374 = InternalUtil.spreadOf();
                v213 = NewGlobalRef(v374);
                v374 = sub_46EF4360ED20(a1, 14246, v213);
                // label LABEL_47:
                v49 = env;
                v50 = NativeSupport.raw(a1, 4, Object.class, 0, v363);
                v50[0] = v376;
                v50[1] = v376;
                v56 = Long.valueOf();
                v50[2] = v56;
                v57 = Long.valueOf();
                v50[3] = v57;
                v61 = InternalUtil.invokeSpread();
                v61 == arg0[2];
                return false;
                // goto LABEL_158;
                // goto LABEL_188;
                // goto LABEL_158;
                // goto LABEL_188;
                v175 = NativeSupport.raw(a1);
            } else {
                v175 = NativeSupport.raw(a1);
            }
            // label LABEL_189:
            v216 = env;
            if ((NativeSupport.raw(a1, v175, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(14247, v374))) == 0) {
                    v218 = Object.lookup();
                    return false;
                    v220 = new Class[3];
                    v220[0] = MethodHandles.Lookup.class;
                    v220[1] = String.class;
                    v220[2] = MethodType.class;
                    v227 = MethodType.methodType();
                    return false;
                    v218.findStatic();
                    return false;
                    v232 = new Class[3];
                    v232[0] = Object.class;
                    v232[1] = Long.TYPE;
                    v232[2] = Long.TYPE;
                    v241 = MethodType.methodType();
                    v243 = new Object[3];
                    v243[0] = v218;
                    v243[1] = "a";
                    v243[2] = v241;
                    v374 = InternalUtil.invokeMethodHandle();
                    v374 = InternalUtil.spreadOf();
                    v249 = NewGlobalRef(v374);
                    // label LABEL_323:
                    v374 = sub_46EF4360ED20(a1, 14247, v249);
                    // goto LABEL_277;
                }
                // goto LABEL_277;
            }
            // label LABEL_293:
            v328 = env;
            // goto LABEL_294;
            // label LABEL_292:
            NativeSupport.raw(a1);
            // goto LABEL_293;
            // label LABEL_188:
            v175 = NativeSupport.raw(a1);
            // goto LABEL_189;
        }
        if (0x45E92EE481C25B86 == 0) {
            return false;
        }
        if (((int)(NativeSupport.raw(14242, v374))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_162;
            }
            if (lookup == 0) {
                // goto LABEL_162;
            }
            v177 = Object.lookup();
            // goto LABEL_162;
            v99 = env;
            if (Class.class == 0) {
                // goto LABEL_273;
            }
            v253 = NativeSupport.raw(a1, 3, Class.class, 0);
            v99 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_273;
            }
            NativeSupport.raw(a1, v253, 0, MethodHandles.Lookup.class);
            v99 = env;
            if (String.class == 0) {
                // goto LABEL_273;
            }
            NativeSupport.raw(a1, v253, 1, String.class);
            v99 = env;
            if (MethodType.class == 0) {
                // goto LABEL_273;
            }
            NativeSupport.raw(a1, v253, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_162;
            }
            v260 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_162;
            }
            if (uS.class == 0) {
                // goto LABEL_162;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_162;
            }
            v136 = env;
            if (self.findStatic == 0) {
                // goto LABEL_324;
            }
            v369 = NativeSupport.raw(a1, aBxes);
            v378 = v177.findStatic();
            // goto LABEL_162;
            v99 = env;
            if (Class.class == 0) {
                // goto LABEL_273;
            }
            v266 = NativeSupport.raw(a1, 2, Class.class, 0, v369, v260, MethodHandles.Lookup.class, v374);
            if (Long.class == 0) {
                // goto LABEL_162;
            }
            v146 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_325;
            }
            v270 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v266[0] = v270;
            v266[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_162;
            }
            v273 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_162;
            }
            v99 = env;
            if (Object.class == 0) {
                // goto LABEL_273;
            }
            v275 = NativeSupport.raw(a1, 3, Object.class, 0, v266);
            v275[0] = v177;
            v275[1] = "A";
            v275[2] = v273;
            if (InternalUtil.class == 0) {
                // goto LABEL_162;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_162;
            }
            v374 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_162;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_162;
            }
            v374 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_162;
            }
            v281 = NewGlobalRef(v374);
            v374 = sub_46EF4360ED20(a1, 14242, v281);
        }
        v99 = env;
        if (Object.class == 0) {
            // goto LABEL_273;
        }
        v100 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_162;
        }
        if (Long.class == 0) {
            // goto LABEL_162;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_162;
        }
        v106 = Long.valueOf();
        v100[0] = v106;
        if (NativeSupport.hasException()) {
            // goto LABEL_162;
        }
        v107 = Long.valueOf();
        v100[1] = v107;
        if (NativeSupport.hasException()) {
            // goto LABEL_162;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_162;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_162;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_162;
        }
        v111 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_162;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_162;
        }
        if (((int)(NativeSupport.raw(14243, v374))) != 0) {
            // goto LABEL_103;
        }
        if (Object.class == 0) {
            // goto LABEL_162;
        }
        if (lookup == 0) {
            // goto LABEL_162;
        }
        v283 = Object.lookup();
        // goto LABEL_162;
        v99 = env;
        if (Class.class == 0) {
            // goto LABEL_273;
        }
        v285 = NativeSupport.raw(a1, 3, Class.class, 0);
        v99 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_273;
        }
        NativeSupport.raw(a1, v285, 0, MethodHandles.Lookup.class);
        v99 = env;
        if (String.class == 0) {
            // goto LABEL_273;
        }
        NativeSupport.raw(a1, v285, 1, String.class);
        v99 = env;
        if (MethodType.class == 0) {
            // goto LABEL_273;
        }
        NativeSupport.raw(a1, v285, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_162;
        }
        v291 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_162;
        }
        // goto LABEL_162;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_162;
        }
        v136 = env;
        if (self.findStatic == 0) {
            // goto LABEL_324;
        }
        v370 = NativeSupport.raw(a1, aBxes);
        v378 = v283.findStatic();
        // goto LABEL_162;
        v99 = env;
        if (Class.class == 0) {
            // goto LABEL_273;
        }
        v296 = NativeSupport.raw(a1, 3, Class.class, 0, v370, v291, MethodHandles.Lookup.class);
        v99 = env;
        if (Object.class == 0) {
            // goto LABEL_273;
        }
        NativeSupport.raw(a1, v296, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_162;
        }
        v146 = env;
        v302 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v296[1] = v302;
        v296[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_162;
        }
        v305 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_162;
        }
        v99 = env;
        if (Object.class == 0) {
            // goto LABEL_273;
        }
        v307 = NativeSupport.raw(a1, 3, Object.class, 0, v296);
        v307[0] = v283;
        v307[1] = "\u00c5";
        v307[2] = v305;
        if (InternalUtil.class == 0) {
            // goto LABEL_162;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_162;
        }
        v374 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_162;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_162;
        }
        v374 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_162;
        }
        v313 = NewGlobalRef(v374);
        v374 = sub_46EF4360ED20(a1, 14243, v313);
        // label LABEL_103:
        v99 = env;
        if (Object.class == 0) {
            // goto LABEL_273;
        }
        v113 = NativeSupport.raw(a1, 3, Object.class, 0, v100);
        v113[0] = v111;
        if (Long.class == 0) {
            // goto LABEL_162;
        }
        if (Long.class == 0) {
            // goto LABEL_162;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_162;
        }
        v119 = Long.valueOf();
        v113[1] = v119;
        if (NativeSupport.hasException()) {
            // goto LABEL_162;
        }
        v120 = Long.valueOf();
        v113[2] = v120;
        if (NativeSupport.hasException()) {
            // goto LABEL_162;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_162;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_162;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_162;
        }
        v124 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_162;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_162;
        }
        if (((int)(NativeSupport.raw(14244, v374))) != 0) {
            // goto LABEL_143;
        }
        // label LABEL_162:
        v178 = NativeSupport.exceptionOccurred();
        // goto LABEL_274;
        v99 = env;
        if (Class.class == 0) {
            // goto LABEL_273;
        }
        v128 = NativeSupport.raw(a1, 3, Class.class, 0);
        v99 = env;
        // label LABEL_273:
        v178 = NativeSupport.raw(a1);
        // goto LABEL_274;
        NativeSupport.raw(a1, v128, 2, v131);
        if (methodType == 0) {
            // goto LABEL_162;
        }
        v134 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_162;
        }
        // goto LABEL_162;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_162;
        }
        v136 = env;
        v366 = NativeSupport.raw(a1, aBxes);
        v378 = v126.findStatic();
        // goto LABEL_162;
        v99 = env;
        if (Class.class == 0) {
            // goto LABEL_273;
        }
        v140 = NativeSupport.raw(a1, 4, Class.class, 0, v366, v134, MethodHandles.Lookup.class);
        v99 = env;
        if (Object.class == 0) {
            // goto LABEL_273;
        }
        NativeSupport.raw(a1, v140, 0, Object.class);
        v140[1] = Object.class;
        if (Long.class == 0) {
            // goto LABEL_162;
        }
        v146 = env;
        v148 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v140[2] = v148;
        v140[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_162;
        }
        v151 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_162;
        }
        v99 = env;
        v153 = NativeSupport.raw(a1, 3, Object.class, 0, v140);
        v153[0] = v126;
        v153[1] = "\u00c5";
        v153[2] = v151;
        v374 = InternalUtil.invokeMethodHandle();
        v374 = InternalUtil.spreadOf();
        v159 = NewGlobalRef(v374);
        v374 = sub_46EF4360ED20(a1, 14244, v159);
        // label LABEL_143:
        v99 = env;
        v161 = NativeSupport.raw(a1, 4, Object.class, 0, v113);
        v161[0] = v124;
        v161[1] = arg0[0];
        v167 = Long.valueOf();
        v161[2] = v167;
        v168 = Long.valueOf();
        v161[3] = v168;
        v172 = InternalUtil.invokeSpread();
        // goto LABEL_46;
        // goto LABEL_162;
        // goto LABEL_273;
        // goto LABEL_162;
        // goto LABEL_273;
        // goto LABEL_325;
        // label LABEL_324:
        v178 = NativeSupport.raw(a1);
        // goto LABEL_274;
        // label LABEL_325:
        v178 = NativeSupport.raw(a1);
        // label LABEL_274:
        v216 = env;
        if (Pl.class == 0) {
            // goto LABEL_292;
        }
        if ((NativeSupport.raw(a1, v178, Pl.class)) == 0) {
            // goto LABEL_293;
        }
        if (((int)(NativeSupport.raw(14245, v374))) == 0) {
            v332 = Object.lookup();
            return false;
            v334 = new Class[3];
            v334[0] = MethodHandles.Lookup.class;
            v334[1] = String.class;
            v334[2] = MethodType.class;
            v341 = MethodType.methodType();
            return false;
            v332.findStatic();
            return false;
            v346 = new Class[3];
            v346[0] = Object.class;
            v346[1] = Long.TYPE;
            v346[2] = Long.TYPE;
            v355 = MethodType.methodType();
            v357 = new Object[3];
            v357[0] = v332;
            v357[1] = "a";
            v357[2] = v355;
            v374 = InternalUtil.invokeMethodHandle();
            v374 = InternalUtil.spreadOf();
            v249 = NewGlobalRef(v374);
            // goto LABEL_323;
        }
        // label LABEL_277:
        v317 = new Object[3];
        v317[0] = v178;
        v322 = Long.valueOf();
        v317[1] = v322;
        v323 = Long.valueOf();
        v317[2] = v323;
        v327 = InternalUtil.invokeSpread();
        if (v327 != 0) {
            v328 = env;
            // label LABEL_294:
            NativeSupport.raw(a1);
            return false;
        }
        // goto LABEL_288;
    }

    // native EA: 0x46ef41875810  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void f(Object[] arg0) {
            byte v12;
            long v20;
            long v24;
            long v29;
            long v30;
            long v34;
            long v36;
            long v41;
            long v42;
            long v46;
            long v48;
            long v53;
            long v54;
            long v58;
            long v62;
            long v63;
            int v66;
            long v70;
            long v72;
            long v79;
            long v87;
            long v92;
            long v94;
            long v100;
            long v102;
            long v106;
            long v110;
            long v113;
            long v131;
            long v137;
            long v138;
            long v143;
            long v146;
            long v154;
            long v159;
            long v165;
            long v169;
            long v173;
            long v175;
            long v179;
            long v183;
            long v187;
            long v191;
            int v194;
            long v213;
            long v219;
            long v224;
            long v227;
            long v235;
            long v240;
            long v246;
            long v251;
            long v257;
            long v259;
            long v263;
            long v266;
            long v285;
            long v293;
            long v298;
            long v301;
            long v309;
            long v314;
            long v323;
            long v328;
            long v332;
            long v334;
            long v338;
            long v342;
            long v352;
            long v354;
            long v361;
            long v366;
            long v372;
            long v375;
            long v377;
            long v383;
            long v385;
            long v387;
            long v393;
            long v398;
            long v401;
            long v409;
            long v411;
            long v415;
            long v417;
            long v419;
            long v426;
            long v432;
            long v438;
            long v441;
            long v443;
            long v447;
            long v467;
            long v468;
            long v469;
            long v470;
            long v471;
            long v472;
            long v474;
            long v476;
            long v477;
            long v478;
            long v479;
            long v480;
            long v481;
            long v482;

        v472 = 1;
        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_5;
        }
        if ((arg0[1] instanceof C0K) == 0) {
            // label LABEL_332:
            // label LABEL_5:
            return;
        }
        v472 = 0;
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v12 = arg0[0] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_332;
        }
        if (arg0[0] == 0) {
            // goto LABEL_334;
        }
        v471 = arg0[0].longValue();
        v476 = uS.b ^ v471;
        self.k = arg0[1];
        v470 = 1;
        v20 = new boolean[1];
        if (v20 != 0) {
            v472 = 0;
            if ((((int)v472) >= v20.length) || (((int)v472) < 0)) {
                // label LABEL_335:
                return;
            }
            NativeSupport.setByteArrayRegion(v20, (int)v472, 1, &0);
            if (((int)(NativeSupport.raw(14248, v467))) == 0) {
                v352 = Object.lookup();
                return;
                v354 = new Class[3];
                v354[0] = MethodHandles.Lookup.class;
                v354[1] = String.class;
                v354[2] = MethodType.class;
                v361 = MethodType.methodType();
                return;
                v468 = v352.findStatic();
                return;
                v366 = new Class[2];
                v372 = GetStaticObjectField(Long.class);
                v366[0] = v372;
                v366[1] = Long.TYPE;
                v375 = MethodType.methodType();
                v377 = new Object[3];
                v377[0] = v352;
                v377[1] = "a";
                v377[2] = v375;
                v467 = InternalUtil.invokeMethodHandle();
                v467 = InternalUtil.spreadOf();
                v383 = NewGlobalRef(v467);
                v467 = sub_46EF4360ED20(a1, 14248, v383);
            }
            v24 = new Object[2];
            v29 = Long.valueOf();
            v24[0] = v29;
            v30 = Long.valueOf();
            v24[1] = v30;
            v34 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(14249, v467))) == 0) {
                v385 = Object.lookup();
                return;
                v387 = new Class[3];
                v387[0] = MethodHandles.Lookup.class;
                v387[1] = String.class;
                v387[2] = MethodType.class;
                v393 = MethodType.methodType();
                return;
                v385.findStatic();
                return;
                v398 = new Class[3];
                v401 = env;
                NativeSupport.raw(a1, v398, 0, Object.class);
                v398[1] = Long.TYPE;
                v398[2] = Long.TYPE;
                v409 = MethodType.methodType();
                v411 = new Object[3];
                v411[0] = v385;
                v411[1] = "a";
                v411[2] = v409;
                v467 = InternalUtil.invokeMethodHandle();
                v467 = InternalUtil.spreadOf();
                v415 = NewGlobalRef(v467);
                v467 = sub_46EF4360ED20(a1, 14249, v415);
            }
            v36 = new Object[3];
            v36[0] = self;
            v41 = Long.valueOf();
            v36[1] = v41;
            v42 = Long.valueOf();
            v36[2] = v42;
            v46 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(14250, v467))) == 0) {
                v417 = Object.lookup();
                return;
                v419 = new Class[3];
                v419[0] = MethodHandles.Lookup.class;
                v419[1] = String.class;
                v419[2] = MethodType.class;
                v426 = MethodType.methodType();
                v468 = v417.findStatic();
                return;
                v432 = new Class[2];
                v438 = GetStaticObjectField(Long.class);
                v432[0] = v438;
                v432[1] = Long.TYPE;
                v441 = MethodType.methodType();
                v443 = new Object[3];
                v443[0] = v417;
                v443[1] = "A";
                v443[2] = v441;
                v467 = InternalUtil.invokeMethodHandle();
                v467 = InternalUtil.spreadOf();
                v447 = NewGlobalRef(v467);
                v467 = sub_46EF4360ED20(a1, 14250, v447);
            }
            v48 = new Object[2];
            v53 = Long.valueOf();
            v48[0] = v53;
            v54 = Long.valueOf();
            v48[1] = v54;
            v58 = InternalUtil.invokeSpread();
            if (v46 != 0) {
                v471 = v46.c(v58);
                if (arg0[1] != 0) {
                    return;
                    v62 = arg0[1].h();
                    v63 = arg0[1].h();
                    if ((arg0[1].h()) != 0) {
                        v63[0] = /*value unresolved*/ null;
                        v66 = arg0[1].h();
                        v66[0] = /*value unresolved*/ null;
                        v472 = self.P(arg0[1].h());
                        if (v471 != 0) {
                            v471 = v471.A(v472);
                            if (((int)(NativeSupport.raw(14251, v467))) == 0) {
                                v70 = Object.lookup();
                                return;
                                v72 = new Class[3];
                                v72[0] = MethodHandles.Lookup.class;
                                v72[1] = String.class;
                                v72[2] = MethodType.class;
                                v79 = MethodType.methodType();
                                return;
                                v469 = v70.findStatic();
                                v87 = new Class[2];
                                v87[0] = Integer.TYPE;
                                v87[1] = Long.TYPE;
                                v92 = MethodType.methodType();
                                v94 = new Object[3];
                                v94[0] = v70;
                                v94[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                                v94[2] = v92;
                                v467 = InternalUtil.invokeMethodHandle();
                                v467 = InternalUtil.spreadOf();
                                v100 = NewGlobalRef(v467);
                                v467 = sub_46EF4360ED20(a1, 14251, v100);
                            }
                            v102 = new Object[2];
                            v106 = Integer.valueOf();
                            v102[0] = v106;
                            v110 = Long.valueOf();
                            v102[1] = v110;
                            v113 = InternalUtil.invokeSpread();
                            if (((int)(NativeSupport.raw(14252, v467))) == 0) {
                                v478 = Object.lookup();
                                new Class[0];
                                v479 = MethodType.methodType();
                                v131 = new Class[1];
                                v131[0] = Long.TYPE;
                                v137 = MethodType.methodType();
                                v138 = MethodHandleNatives.linkMethodHandleConstant();
                                v143 = new Class[0];
                                v482 = MethodType.methodType();
                                return;
                                v146 = new Class[6];
                                v146[0] = MethodHandles.Lookup.class;
                                v146[1] = String.class;
                                v146[2] = MethodType.class;
                                v146[3] = MethodType.class;
                                v146[4] = MethodHandle.class;
                                v146[5] = MethodType.class;
                                v154 = MethodType.methodType();
                                return;
                                v478 = v478.findStatic();
                                return;
                                v159 = new Class[2];
                                v159[0] = uS.class;
                                v159[1] = Long.TYPE;
                                v165 = MethodType.methodType();
                                v169 = new Object[6];
                                v169[0] = v478;
                                v169[1] = "getAsBoolean";
                                v169[2] = v165;
                                v169[3] = v479;
                                v169[4] = v138;
                                v169[5] = v482;
                                v467 = InternalUtil.invokeMethodHandle();
                                v467 = InternalUtil.spreadOf();
                                v173 = NewGlobalRef(v467);
                                v467 = sub_46EF4360ED20(a1, 14252, v173);
                            }
                            v175 = new Object[2];
                            v175[0] = self;
                            v179 = Long.valueOf();
                            v175[1] = v179;
                            v183 = InternalUtil.invokeSpread();
                            return;
                            v474 = 2;
                            if (v183 != 0) {
                                v183[0] = /*value unresolved*/ null;
                                v187 = v113.intValue();
                                v191 = Integer.valueOf(v187);
                                if ((v113.intValue()) != 0) {
                                    v113.intValue()[0] = /*value unresolved*/ null;
                                    v194 = v476 ^ 0x5611B421754B;
                                    v194[0] = /*value unresolved*/ null;
                                    v472 = self.T(v476 ^ 0x5611B421754B);
                                    if (v471 != 0) {
                                        v471 = v471.V(v472);
                                        if (((int)(NativeSupport.raw(14253, v467))) == 0) {
                                            v478 = Object.lookup();
                                            new Class[0];
                                            v479 = MethodType.methodType();
                                            v213 = new Class[3];
                                            v213[0] = boolean[].class;
                                            v213[1] = C0K.class;
                                            v213[2] = Long.TYPE;
                                            v219 = MethodType.methodType();
                                            v482 = MethodHandleNatives.linkMethodHandleConstant();
                                            v224 = new Class[0];
                                            v481 = MethodType.methodType();
                                            return;
                                            v227 = new Class[6];
                                            v227[0] = MethodHandles.Lookup.class;
                                            v227[1] = String.class;
                                            v227[2] = MethodType.class;
                                            v227[3] = MethodType.class;
                                            v227[4] = MethodHandle.class;
                                            v227[5] = MethodType.class;
                                            v235 = MethodType.methodType();
                                            return;
                                            v478.findStatic();
                                            return;
                                            v240 = new Class[4];
                                            v240[0] = uS.class;
                                            v240[1] = boolean[].class;
                                            v240[2] = C0K.class;
                                            v240[3] = Long.TYPE;
                                            v246 = MethodType.methodType();
                                            v251 = new Object[6];
                                            v251[0] = v478;
                                            v251[1] = "getAsBoolean";
                                            v251[2] = v246;
                                            v251[3] = v479;
                                            v251[4] = v482;
                                            v251[5] = v481;
                                            v467 = InternalUtil.invokeMethodHandle();
                                            v467 = InternalUtil.spreadOf();
                                            v257 = NewGlobalRef(v467);
                                            v467 = sub_46EF4360ED20(a1, 14253, v257);
                                        }
                                        v259 = new Object[4];
                                        v259[0] = self;
                                        v259[1] = v20;
                                        v259[2] = arg0[1];
                                        v263 = Long.valueOf();
                                        v259[3] = v263;
                                        v266 = InternalUtil.invokeSpread();
                                        if (v471 != 0) {
                                            v471 = v471.F(v266);
                                            if (((int)(NativeSupport.raw(14254, v467))) == 0) {
                                                v476 = Object.lookup();
                                                new Class[0];
                                                v477 = MethodType.methodType();
                                                v285 = new Class[3];
                                                v285[0] = C0K.class;
                                                v285[1] = boolean[].class;
                                                v285[2] = Long.TYPE;
                                                v293 = MethodType.methodType();
                                                v480 = MethodHandleNatives.linkMethodHandleConstant();
                                                v298 = new Class[0];
                                                v469 = MethodType.methodType();
                                                return;
                                                v301 = new Class[6];
                                                v301[0] = MethodHandles.Lookup.class;
                                                v301[1] = String.class;
                                                v301[2] = MethodType.class;
                                                v301[3] = MethodType.class;
                                                v301[4] = MethodHandle.class;
                                                v301[5] = MethodType.class;
                                                v309 = MethodType.methodType();
                                                return;
                                                v476 = v476.findStatic();
                                                return;
                                                v314 = new Class[4];
                                                v314[0] = uS.class;
                                                v314[1] = C0K.class;
                                                v314[2] = boolean[].class;
                                                v314[3] = Long.TYPE;
                                                v323 = MethodType.methodType();
                                                v328 = new Object[6];
                                                v328[0] = v476;
                                                v328[1] = "run";
                                                v328[2] = v323;
                                                v328[3] = v477;
                                                v328[4] = v480;
                                                v328[5] = v469;
                                                v467 = InternalUtil.invokeMethodHandle();
                                                v467 = InternalUtil.spreadOf();
                                                v332 = NewGlobalRef(v467);
                                                v467 = sub_46EF4360ED20(a1, 14254, v332);
                                            }
                                            v334 = new Object[4];
                                            v334[0] = self;
                                            v334[1] = arg0[1];
                                            v334[2] = v20;
                                            v338 = Long.valueOf();
                                            v334[3] = v338;
                                            v342 = InternalUtil.invokeSpread();
                                            if (v471 != 0) {
                                                v471 = v471.X(v342);
                                                if (v471 != 0) {
                                                    v471 = v471.n();
                                                    if (v34 != 0) {
                                                        v470 = v34.b(v471);
                                                        return;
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
            }
            // label LABEL_334:
            // goto LABEL_335;
        }
    }

    // native EA: 0x46ef4187b3a0  ((J)Z)
    // lift confidence: low
    private boolean f(long arg0) {
            long v11;
            long v16;
            long v17;
            long v18;
            long v22;
            byte v24;
            long v26;
            long v27;
            long v29;
            long v30;
            long v32;
            long v35;
            long v36;
            long v40;
            long v42;
            long v43;
            long v45;
            long v48;
            long v56;
            long v63;
            long v69;
            long v72;
            long v74;
            long v80;
            long v82;
            long v83;
            long v84;
            long v85;
            long v87;
            long v89;
            long v91;
            long v92;
            long v98;
            long v99;
            long v103;
            long v105;
            long v106;
            long v108;
            long v131;
            long v133;
            long v136;
            long v137;
            long v140;
            long v144;
            long v146;
            long v151;
            long v152;
            long v157;
            long v159;
            long v163;
            long v164;
            long v165;
            long v167;
            long v169;
            long v253;
            long v254;
            long v261;
            long v265;
            long v268;
            long v272;
            long v275;
            long v278;
            long v280;
            long v286;
            long v288;
            long v289;
            long v295;
            long v296;
            long v300;
            long v302;
            long v303;
            long v305;
            long v311;
            long v313;
            long v314;
            long v320;
            long v321;
            long v325;
            long v327;
            long v329;
            long v331;
            long v336;
            long v339;
            long v344;
            long v350;
            long v353;
            long v354;
            long v360;
            long v364;
            long v367;
            long v372;
            long v373;
            long v377;
            long v379;
            long v385;
            long v387;
            long v388;
            long v394;
            long v396;
            long v398;
            long v403;
            long v405;
            long v409;
            long v411;
            long v417;
            long v428;
            long v433;
            long v434;
            long v439;
            long v441;
            long v443;
            long v446;
            long v452;
            long v453;
            long v462;
            long v464;
            long v470;
            long v472;
            long v479;
            long v486;
            long v489;
            long v491;
            long v497;
            long v501;
            long v507;
            long v508;
            long v512;
            long v514;
            long v517;
            long v519;
            long v522;
            long v527;
            long v533;
            long v541;
            long v543;
            long v549;
            long v601;
            long v609;
            long v611;
            long v613;
            long v617;
            long v621;
            long v623;
            long v628;
            long v631;
            long v637;
            long v639;
            long v641;
            long v652;
            long v653;
            long v654;
            long v655;

        if (((int)(NativeSupport.raw(14255, v652))) == 0) {
            v45 = Object.lookup();
            v48 = new Class[3];
            v48[0] = MethodHandles.Lookup.class;
            v48[1] = String.class;
            v48[2] = MethodType.class;
            v56 = MethodType.methodType();
            v45.findStatic();
            v63 = new Class[2];
            v69 = GetStaticObjectField(Long.class);
            v63[0] = v69;
            v63[1] = Long.TYPE;
            v72 = MethodType.methodType();
            v74 = new Object[3];
            v74[0] = v45;
            v74[1] = "a";
            v74[2] = v72;
            v652 = InternalUtil.invokeMethodHandle();
            v652 = InternalUtil.spreadOf();
            v80 = NewGlobalRef(v652);
            v652 = sub_46EF4360ED20(a1, 14255, v80);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = arg0 ^ uS.b;
        v18 = Long.valueOf();
        v11[1] = v18;
        v22 = InternalUtil.invokeSpread();
        v24 = v22.booleanValue();
        if (self == 0) {
            v82 = env;
            if (NullPointerException.class == 0) {
                v83 = NativeSupport.raw(a1);
                // goto LABEL_70;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_63:
                v83 = NativeSupport.exceptionOccurred();
                // label LABEL_70:
                v89 = env;
                if (Pl.class == 0) {
                    // goto LABEL_284;
                }
                if ((NativeSupport.raw(a1, v83, Pl.class)) == 0) {
                    // goto LABEL_285;
                }
                // goto LABEL_72;
            }
        }
        if (uS.class != 0) {
            v26 = env;
            v27 = NativeSupport.raw(a1, self, self.k);
            if (v27 == 0) {
                return false;
            }
            if (((int)(NativeSupport.raw(14256, v652))) != 0) {
                // label LABEL_23:
                v29 = env;
                if (Object.class == 0) {
                    v165 = NativeSupport.raw(a1);
                    // goto LABEL_139;
                }
                v30 = NativeSupport.raw(a1, 2, Object.class, 0);
                // label LABEL_136:
                v165 = NativeSupport.exceptionOccurred();
                // label LABEL_139:
                v167 = env;
                if (Pl.class == 0) {
                    // goto LABEL_301;
                }
                if ((NativeSupport.raw(a1, v165, Pl.class)) == 0) {
                    v169 = env;
                    // goto LABEL_142;
                }
                // label LABEL_72:
                if (((int)(NativeSupport.raw(14257, v652))) != 0) {
                    // goto LABEL_73;
                }
                if (Object.class == 0) {
                    // goto LABEL_87;
                }
                if (lookup == 0) {
                    // goto LABEL_87;
                }
                v108 = Object.lookup();
                // goto LABEL_87;
                v136 = env;
                if (Class.class == 0) {
                    // goto LABEL_137;
                }
                v137 = NativeSupport.raw(a1, 3, Class.class, 0);
                v136 = env;
                // label LABEL_137:
                v106 = NativeSupport.raw(a1);
                // goto LABEL_88;
                NativeSupport.raw(a1, v137, 2, v140);
                if (methodType == 0) {
                    // goto LABEL_87;
                }
                v144 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_87;
                }
                // goto LABEL_87;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_87;
                }
                v146 = env;
                if (self.findStatic == 0) {
                    v106 = NativeSupport.raw(a1);
                    // goto LABEL_88;
                }
                v631 = NativeSupport.raw(a1, aBxes);
                v108.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_87;
                }
                if (Pl.class == 0) {
                    // goto LABEL_257;
                }
                v151 = env;
                v152 = NativeSupport.raw(a1, 3, Class.class, 0, v631, v144);
                v151 = env;
                NativeSupport.raw(a1, v152, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_135;
                }
                v157 = env;
                if (Long.TYPE == 0) {
                    v164 = NativeSupport.raw(a1);
                    // goto LABEL_311;
                }
                v159 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v152[1] = v159;
                v152[2] = Long.TYPE;
                // label LABEL_135:
                // label LABEL_311:
                v169 = env;
                // label LABEL_142:
                if ((NativeSupport.raw(a1, v164, Pl.class)) == 0) {
                    // goto LABEL_513;
                }
                // goto LABEL_90;
                v151 = env;
                v344 = NativeSupport.raw(a1, 3, Object.class, 0, v152);
                v344[0] = v108;
                v344[1] = "a";
                v344[2] = v163;
                v652 = InternalUtil.invokeMethodHandle();
                v652 = InternalUtil.spreadOf();
                v350 = NewGlobalRef(v652);
                v652 = sub_46EF4360ED20(a1, 14257, v350);
                // label LABEL_73:
                v91 = env;
                v92 = NativeSupport.raw(a1, 3, Object.class, 0);
                v92[0] = v164;
                v98 = Long.valueOf();
                v92[1] = v98;
                v99 = Long.valueOf();
                v92[2] = v99;
                v103 = InternalUtil.invokeSpread();
                v105 = env;
                if (NativeSupport.hasException()) {
                    v106 = NativeSupport.raw(a1);
                    // label LABEL_88:
                    v87 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_512;
                    }
                    if ((NativeSupport.raw(a1, v106, Pl.class)) == 0) {
                        // goto LABEL_513;
                    }
                    // goto LABEL_90;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    if (v103 != 0) {
                        Throw(v103);
                    } else {
                        v305 = env;
                        if (NullPointerException.class == 0) {
                            v106 = NativeSupport.raw(a1);
                            // goto LABEL_88;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                }
                // label LABEL_87:
                v106 = NativeSupport.exceptionOccurred();
                // goto LABEL_88;
                v85 = NativeSupport.raw(a1);
                v89 = env;
                if ((NativeSupport.raw(a1, v85, Pl.class)) != 0) {
                    // goto LABEL_90;
                }
                // label LABEL_285:
                Throw(v85);
                return false;
                // label LABEL_284:
                NativeSupport.raw(a1);
                // goto LABEL_285;
                // goto LABEL_135;
                v164 = NativeSupport.raw(a1);
                // goto LABEL_311;
                v35 = v32.method();
                v30[0] = v35;
                v36 = InternalUtil.class.method();
                v30[1] = v36;
                v40 = InternalUtil.invokeSpread();
                v42 = env;
                if (NativeSupport.hasException()) {
                    v43 = NativeSupport.raw(a1);
                    // goto LABEL_113;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    if ((v17 <= 0) || (v24 != 0)) {
                        // goto LABEL_264;
                    }
                    if (((int)(NativeSupport.raw(14258, v652))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_289;
                        }
                        if (lookup == 0) {
                            // goto LABEL_289;
                        }
                        v653 = Object.lookup();
                        // goto LABEL_289;
                        v387 = env;
                        if (Class.class == 0) {
                            // goto LABEL_374;
                        }
                        v388 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v387 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_374;
                        }
                        NativeSupport.raw(a1, v388, 0, MethodHandles.Lookup.class);
                        v387 = env;
                        if (String.class == 0) {
                            // goto LABEL_374;
                        }
                        NativeSupport.raw(a1, v388, 1, String.class);
                        v387 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_374;
                        }
                        NativeSupport.raw(a1, v388, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_289;
                        }
                        v394 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_289;
                        }
                        // goto LABEL_289;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_289;
                        }
                        v396 = env;
                        if (self.findStatic == 0) {
                            v303 = NativeSupport.raw(a1);
                            // goto LABEL_290;
                        }
                        v641 = NativeSupport.raw(a1, aBxes);
                        v655 = v653.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_289;
                        }
                        if (CE2.class == 0) {
                            // goto LABEL_289;
                        }
                        v387 = env;
                        if (Class.class == 0) {
                            // goto LABEL_374;
                        }
                        v398 = NativeSupport.raw(a1, 3, Class.class, 0, v641, v394);
                        v387 = env;
                        if (Object.class == 0) {
                            // goto LABEL_374;
                        }
                        NativeSupport.raw(a1, v398, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_289;
                        }
                        v403 = env;
                        if (Long.TYPE == 0) {
                            v303 = NativeSupport.raw(a1);
                            // goto LABEL_290;
                        }
                        v405 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v398[1] = v405;
                        v398[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_289;
                        }
                        v409 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_289;
                        }
                        v387 = env;
                        if (Object.class == 0) {
                            // label LABEL_374:
                            v303 = NativeSupport.raw(a1);
                            // goto LABEL_290;
                        }
                        v411 = NativeSupport.raw(a1, 3, Object.class, 0, v398);
                        v411[0] = v653;
                        v411[1] = "\u00c5";
                        v411[2] = v409;
                        // label LABEL_289:
                        v303 = NativeSupport.exceptionOccurred();
                        // goto LABEL_290;
                        v417 = NewGlobalRef(v652);
                        v652 = sub_46EF4360ED20(a1, 14258, v417);
                    }
                    v288 = env;
                    if (Object.class != 0) {
                        v289 = NativeSupport.raw(a1, 3, Object.class, 0, v30);
                        v289[0] = v40;
                        v295 = Long.valueOf();
                        v289[1] = v295;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_289;
                        }
                        v296 = Long.valueOf();
                        v289[2] = v296;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_289;
                        }
                        v300 = InternalUtil.invokeSpread();
                        v302 = env;
                        if ((NativeSupport.raw(a1)) == 0) {
                            if (v300 == 0) {
                                return false;
                            }
                            if (((int)(NativeSupport.raw(14261, v652))) == 0) {
                                v517 = Object.lookup();
                                return false;
                                v519 = new Class[3];
                                v522 = env;
                                NativeSupport.raw(a1, v519, 0, MethodHandles.Lookup.class);
                                v519[1] = String.class;
                                v519[2] = MethodType.class;
                                v527 = MethodType.methodType();
                                v654 = v517.findStatic();
                                v533 = new Class[2];
                                v533[0] = Long.TYPE;
                                v533[1] = Long.TYPE;
                                v541 = MethodType.methodType();
                                v543 = new Object[3];
                                v543[0] = v517;
                                v543[1] = "A";
                                v543[2] = v541;
                                v652 = InternalUtil.invokeMethodHandle();
                                v652 = InternalUtil.spreadOf();
                                v549 = NewGlobalRef(v652);
                                v652 = sub_46EF4360ED20(a1, 14261, v549);
                            }
                            v428 = new Object[2];
                            v433 = Long.valueOf();
                            v428[0] = v433;
                            v434 = Long.valueOf();
                            v428[1] = v434;
                            v311 = InternalUtil.invokeSpread();
                            // label LABEL_264:
                            if (((int)(NativeSupport.raw(14262, v652))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_280;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_280;
                                }
                                v331 = Object.lookup();
                                // goto LABEL_280;
                                v353 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_573;
                                }
                                v354 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v353 = env;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_573;
                                }
                                NativeSupport.raw(a1, v354, 0, MethodHandles.Lookup.class);
                                v353 = env;
                                if (String.class == 0) {
                                    // goto LABEL_573;
                                }
                                NativeSupport.raw(a1, v354, 1, String.class);
                                v353 = env;
                                if (MethodType.class == 0) {
                                    // goto LABEL_573;
                                }
                                NativeSupport.raw(a1, v354, 2, MethodType.class);
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_280;
                                }
                                v360 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_280;
                                }
                                if (uS.class == 0) {
                                    // goto LABEL_280;
                                }
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_280;
                                }
                                v364 = env;
                                if (self.findStatic == 0) {
                                    // goto LABEL_574;
                                }
                                v639 = NativeSupport.raw(a1, aBxes);
                                v331.findStatic();
                                // goto LABEL_280;
                                v353 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_573;
                                }
                                v367 = NativeSupport.raw(a1, 3, Class.class, 0, v639, v360);
                                v353 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_573;
                                }
                                NativeSupport.raw(a1, v367, 0, Object.class);
                                if (Long.class == 0) {
                                    // goto LABEL_280;
                                }
                                v372 = env;
                                if (Long.TYPE == 0) {
                                    // goto LABEL_575;
                                }
                                v373 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                v367[1] = v373;
                                v367[2] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_280;
                                }
                                v377 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_280;
                                }
                                v353 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_573;
                                }
                                v379 = NativeSupport.raw(a1, 3, Object.class, 0, v367);
                                v379[0] = v331;
                                v379[1] = "\u00c5";
                                v379[2] = v377;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_280;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_280;
                                }
                                v652 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_280;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_280;
                                }
                                v652 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_280;
                                }
                                v385 = NewGlobalRef(v652);
                                v652 = sub_46EF4360ED20(a1, 14262, v385);
                            }
                            v313 = env;
                            if (Object.class == 0) {
                                // goto LABEL_461;
                            }
                            v314 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v314[0] = v311;
                            if (Long.class == 0) {
                                // goto LABEL_496;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_496;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_496;
                            }
                            v320 = Long.valueOf();
                            v314[1] = v320;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_280;
                            }
                            v321 = Long.valueOf();
                            v314[2] = v321;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_280;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_496;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_496;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_496;
                            }
                            v325 = InternalUtil.invokeSpread();
                            v327 = env;
                            if ((NativeSupport.raw(a1)) != 0) {
                                // goto LABEL_280;
                            }
                            if (self == 0) {
                                v439 = env;
                                if (NullPointerException.class == 0) {
                                    // goto LABEL_544;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_280;
                                }
                            }
                            if (uS.class == 0) {
                                // goto LABEL_496;
                            }
                            v439 = env;
                            if (self.k == 0) {
                                // label LABEL_544:
                                v514 = NativeSupport.raw(a1);
                                // goto LABEL_497;
                            }
                            v441 = NativeSupport.raw(a1, self, self.k);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_280;
                            }
                            if (C0K.class == 0) {
                                // goto LABEL_496;
                            }
                            if (self.FP == 0) {
                                // goto LABEL_496;
                            }
                            if (v441 == 0) {
                                // label LABEL_494:
                                v439 = env;
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // goto LABEL_496;
                                // goto LABEL_544;
                            }
                            v443 = v441.FP();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_280;
                            }
                            if (((int)(NativeSupport.raw(14263, v652))) != 0) {
                                // label LABEL_398:
                                v313 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_461;
                                }
                                v446 = NativeSupport.raw(a1, 4, Object.class, 0);
                                v446[0] = v325;
                                v446[1] = v443;
                                if (Long.class == 0) {
                                    // goto LABEL_496;
                                }
                                if (Long.class == 0) {
                                    // goto LABEL_496;
                                }
                                if (Long.valueOf == 0) {
                                    // goto LABEL_496;
                                }
                                v452 = Long.valueOf();
                                v446[2] = v452;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_280;
                                }
                                v453 = Long.valueOf();
                                v446[3] = v453;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_280;
                                }
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_496;
                                }
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_496;
                                }
                                if (InternalUtil.invokeSpread == 0) {
                                    // goto LABEL_496;
                                }
                                v653 = InternalUtil.invokeSpread();
                                v327 = env;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_275;
                                }
                                if ((NativeSupport.raw(a1)) != 0) {
                                    // goto LABEL_280;
                                }
                                if (self == 0) {
                                    v439 = env;
                                    if (NullPointerException.class == 0) {
                                        // goto LABEL_544;
                                    }
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_280;
                                    }
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_280;
                                }
                                if (C0K.class == 0) {
                                    // goto LABEL_496;
                                }
                                if (self.uR == 0) {
                                    // goto LABEL_496;
                                }
                                if (self.k != 0) {
                                    v654 = self.k.uR();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_280;
                                    }
                                    if (((int)(NativeSupport.raw(14264, v652))) != 0) {
                                        // goto LABEL_447;
                                    }
                                    v462 = Object.lookup();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_280;
                                    }
                                    v313 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_461;
                                    }
                                    v464 = NativeSupport.raw(a1, 3, Class.class, 0);
                                    v313 = env;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_461;
                                    }
                                    NativeSupport.raw(a1, v464, 0, MethodHandles.Lookup.class);
                                    v313 = env;
                                    if (String.class == 0) {
                                        // goto LABEL_461;
                                    }
                                    NativeSupport.raw(a1, v464, 1, String.class);
                                    v313 = env;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_461;
                                    }
                                    NativeSupport.raw(a1, v464, 2, MethodType.class);
                                    v470 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_280;
                                    }
                                    v472 = env;
                                    if (self.findStatic == 0) {
                                        v514 = NativeSupport.raw(a1);
                                        // goto LABEL_497;
                                    }
                                    NativeSupport.raw(a1, aBxes);
                                    v655 = v462.findStatic();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_280;
                                    }
                                    if (Boolean.class == 0) {
                                        // goto LABEL_280;
                                    }
                                    v372 = env;
                                    NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                                    v353 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_573;
                                    }
                                    v479 = NativeSupport.raw(a1, 4, Class.class, 0);
                                    v353 = env;
                                    if (Object.class == 0) {
                                        // goto LABEL_573;
                                    }
                                    NativeSupport.raw(a1, v479, 0, Object.class);
                                    v479[1] = Object.class;
                                    if (Long.class == 0) {
                                        // goto LABEL_280;
                                    }
                                    v372 = env;
                                    v486 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                    v479[2] = v486;
                                    v479[3] = Long.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_280;
                                    }
                                    v489 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_280;
                                    }
                                    v353 = env;
                                    v491 = NativeSupport.raw(a1, 3, Object.class, 0, v479, v470);
                                    v491[0] = v462;
                                    v491[1] = "a";
                                    v491[2] = v489;
                                    v652 = InternalUtil.invokeMethodHandle();
                                    v652 = InternalUtil.spreadOf();
                                    v497 = NewGlobalRef(v652);
                                    v652 = sub_46EF4360ED20(a1, 14264, v497);
                                    // label LABEL_447:
                                    v313 = env;
                                    v501 = NativeSupport.raw(a1, 4, Object.class, 0);
                                    v501[0] = v653;
                                    v501[1] = v654;
                                    v507 = Long.valueOf();
                                    v501[2] = v507;
                                    v508 = Long.valueOf();
                                    v501[3] = v508;
                                    v512 = InternalUtil.invokeSpread();
                                    v512.booleanValue();
                                    return false;
                                    // goto LABEL_496;
                                    // label LABEL_461:
                                    v514 = NativeSupport.raw(a1);
                                    // label LABEL_497:
                                    v87 = env;
                                    if (Pl.class == 0) {
                                        // goto LABEL_512;
                                    }
                                    if ((NativeSupport.raw(a1, v514, Pl.class)) == 0) {
                                        // goto LABEL_513;
                                    }
                                    // goto LABEL_499;
                                    // label LABEL_280:
                                    v329 = NativeSupport.exceptionOccurred();
                                    // goto LABEL_281;
                                    // label LABEL_573:
                                    v329 = NativeSupport.raw(a1);
                                    // goto LABEL_281;
                                    // label LABEL_575:
                                    v329 = NativeSupport.raw(a1);
                                    // goto LABEL_281;
                                    // label LABEL_496:
                                    v514 = NativeSupport.exceptionOccurred();
                                    // goto LABEL_497;
                                }
                                // goto LABEL_494;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_280;
                            }
                            if (lookup == 0) {
                                // goto LABEL_280;
                            }
                            v653 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_280;
                            }
                            if (CallSite.class == 0) {
                                // goto LABEL_280;
                            }
                            v353 = env;
                            if (Class.class == 0) {
                                // goto LABEL_573;
                            }
                            v601 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v353 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_573;
                            }
                            NativeSupport.raw(a1, v601, 0, MethodHandles.Lookup.class);
                            v353 = env;
                            if (String.class == 0) {
                                // goto LABEL_573;
                            }
                            NativeSupport.raw(a1, v601, 1, String.class);
                            v353 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_573;
                            }
                            NativeSupport.raw(a1, v601, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_280;
                            }
                            v654 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_280;
                            }
                            if (uS.class == 0) {
                                // goto LABEL_280;
                            }
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_280;
                            }
                            v364 = env;
                            v609 = NativeSupport.raw(a1, aBxes);
                            v654 = v653.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_280;
                            }
                            if (i9.class == 0) {
                                // goto LABEL_280;
                            }
                            v353 = env;
                            if (Class.class == 0) {
                                // goto LABEL_573;
                            }
                            v611 = NativeSupport.raw(a1, 4, Class.class, 0, v609, v654);
                            v353 = env;
                            if (Object.class == 0) {
                                // goto LABEL_573;
                            }
                            NativeSupport.raw(a1, v611, 0, Object.class);
                            v613 = env;
                            NativeSupport.raw(a1, v611, 1, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_280;
                            }
                            v372 = env;
                            if (Long.TYPE == 0) {
                                // goto LABEL_575;
                            }
                            v617 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v611[2] = v617;
                            v611[3] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_280;
                            }
                            v621 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_280;
                            }
                            v353 = env;
                            if (Object.class == 0) {
                                // goto LABEL_573;
                            }
                            v623 = NativeSupport.raw(a1, 3, Object.class, 0, v611);
                            v623[0] = v653;
                            v623[1] = "\u00c5";
                            v623[2] = v621;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_280;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_280;
                            }
                            v652 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_280;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_280;
                            }
                            v652 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_280;
                            }
                            v628 = NewGlobalRef(v652);
                            v652 = sub_46EF4360ED20(a1, 14263, v628);
                            // goto LABEL_398;
                            // label LABEL_574:
                            v329 = NativeSupport.raw(a1);
                            // goto LABEL_281;
                        }
                        // goto LABEL_289;
                        v336 = NativeSupport.exceptionOccurred();
                    } else {
                        v336 = NativeSupport.raw(a1);
                    }
                    v167 = env;
                    if ((NativeSupport.raw(a1, v336, Pl.class)) == 0) {
                        v339 = env;
                        // goto LABEL_372;
                    }
                    // goto LABEL_90;
                    // label LABEL_301:
                    NativeSupport.raw(a1);
                    // goto LABEL_513;
                }
                // goto LABEL_112;
                // goto LABEL_136;
                // label LABEL_112:
                v43 = NativeSupport.exceptionOccurred();
                // goto LABEL_113;
            }
            if (Object.class == 0) {
                // goto LABEL_112;
            }
            if (lookup == 0) {
                // goto LABEL_112;
            }
            v131 = Object.lookup();
            // goto LABEL_112;
            v253 = env;
            if (Class.class == 0) {
                // goto LABEL_231;
            }
            v254 = NativeSupport.raw(a1, 3, Class.class, 0);
            v253 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_231;
            }
            NativeSupport.raw(a1, v254, 0, MethodHandles.Lookup.class);
            v253 = env;
            if (String.class == 0) {
                // goto LABEL_231;
            }
            NativeSupport.raw(a1, v254, 1, String.class);
            v253 = env;
            if (MethodType.class == 0) {
                // goto LABEL_231;
            }
            NativeSupport.raw(a1, v254, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_112;
            }
            v261 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_112;
            }
            if (uS.class == 0) {
                // goto LABEL_112;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_112;
            }
            v265 = env;
            if (self.findStatic != 0) {
                v637 = NativeSupport.raw(a1, aBxes);
                v653 = v131.findStatic();
                // goto LABEL_112;
                v253 = env;
                if (Class.class == 0) {
                    // label LABEL_231:
                    v43 = NativeSupport.raw(a1);
                    // goto LABEL_113;
                }
                v268 = NativeSupport.raw(a1, 2, Class.class, 0, v637, v261);
                if (Long.class == 0) {
                    // goto LABEL_112;
                }
                v272 = env;
                v275 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v268[0] = v275;
                v268[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_112;
                }
                v278 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_112;
                }
                v253 = env;
                v280 = NativeSupport.raw(a1, 3, Object.class, 0, v268);
                v280[0] = v131;
                v280[1] = "A";
                v280[2] = v278;
                if (InternalUtil.class == 0) {
                    // goto LABEL_112;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_112;
                }
                v652 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_112;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_112;
                }
                v652 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_112;
                }
                v286 = NewGlobalRef(v652);
                v652 = sub_46EF4360ED20(a1, 14256, v286);
                // goto LABEL_23;
                // goto LABEL_231;
                v43 = NativeSupport.raw(a1);
            } else {
                v43 = NativeSupport.raw(a1);
            }
            // label LABEL_113:
            v133 = env;
            if ((NativeSupport.raw(a1, v43, Pl.class)) == 0) {
                if ((v43 instanceof Pl) == 0) {
                    // goto LABEL_285;
                }
                // goto LABEL_90;
            }
            // goto LABEL_72;
            // label LABEL_294:
            NativeSupport.raw(a1);
            // goto LABEL_285;
            // goto LABEL_63;
            v84 = NativeSupport.raw(a1);
        } else {
            v84 = NativeSupport.exceptionOccurred();
        }
        v87 = env;
        if (Pl.class == 0) {
            // goto LABEL_512;
        }
        if ((NativeSupport.raw(a1, v84, Pl.class)) == 0) {
            // goto LABEL_513;
        }
        // goto LABEL_72;
    }

    // native EA: 0x46ef41881ff0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean q(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallBooleanMethodA x3, CallNonvirtualVoidMethodA x1, CallObjectMethodA x1, CallStaticBooleanMethodA x1, CallStaticObjectMethodA x2, CallVoidMethodA x1, ExceptionCheck x262, ExceptionClear x12, ExceptionOccurred x30, GetArrayLength x2, GetObjectArrayElement x2, GetObjectField x3, GetStaticLongField x1, GetStaticObjectField x50, IsInstanceOf x11, NewGlobalRef x23, NewObjectArray x94,
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef4188fee0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean d(Object[] arg0) {
            byte v10;
            long v13;
            long v18;
            long v20;
            long v25;
            long v26;
            long v30;
            long v32;
            long v37;
            long v38;
            long v42;
            long v44;
            long v49;
            long v50;
            long v54;
            long v56;
            long v58;
            long v63;
            long v64;
            long v67;
            long v69;
            long v72;
            long v78;
            long v81;
            long v87;
            long v90;
            long v92;
            long v98;
            long v101;
            long v104;
            long v109;
            long v112;
            long v115;
            long v123;
            long v125;
            long v129;
            long v131;
            long v133;
            long v136;
            long v141;
            long v147;
            long v153;
            long v156;
            long v158;
            long v162;
            long v165;
            long v168;
            long v173;
            long v177;
            long v180;
            long v189;
            long v191;
            long v195;
            long v199;
            byte v202;
            long v219;
            long v220;
            long v221;
            long v222;
            long v225;
            long v227;
            long v228;

        v227 = 1;
        if (arg0 == 0) {
            // goto LABEL_54;
        }
        if (arg0.length <= 1) {
            // goto LABEL_55;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // label LABEL_55:
            // goto LABEL_56;
        }
        if (arg0[1] == 0) {
            // goto LABEL_54;
        }
        v13 = arg0[1].longValue();
        v18 = v13 ^ uS.b;
        if (((int)(NativeSupport.raw(14286, v219))) == 0) {
            v67 = Object.lookup();
            return false;
            v69 = new Class[3];
            v72 = env;
            NativeSupport.raw(a1, v69, 0, MethodHandles.Lookup.class);
            v69[1] = String.class;
            v69[2] = MethodType.class;
            v78 = MethodType.methodType();
            v220 = v67.findStatic();
            return false;
            v81 = new Class[2];
            v87 = GetStaticObjectField(Long.class);
            v81[0] = v87;
            v81[1] = Long.TYPE;
            v90 = MethodType.methodType();
            v92 = new Object[3];
            v92[0] = v67;
            v92[1] = "A";
            v92[2] = v90;
            v219 = InternalUtil.invokeMethodHandle();
            v219 = InternalUtil.spreadOf();
            v98 = NewGlobalRef(v219);
            v219 = sub_46EF4360ED20(a1, 14286, v98);
        }
        v20 = new Object[2];
        v25 = Long.valueOf();
        v20[0] = v25;
        v26 = Long.valueOf();
        v20[1] = v26;
        v30 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(14289, v219))) == 0) {
            v220 = Object.lookup();
            return false;
            v101 = new Class[3];
            v104 = env;
            NativeSupport.raw(a1, v101, 0, MethodHandles.Lookup.class);
            v101[1] = String.class;
            v101[2] = MethodType.class;
            v109 = MethodType.methodType();
            return false;
            v222 = v220.findStatic();
            return false;
            v112 = new Class[3];
            v115 = env;
            NativeSupport.raw(a1, v112, 0, Object.class);
            v112[1] = Long.TYPE;
            v112[2] = Long.TYPE;
            v123 = MethodType.methodType();
            v125 = new Object[3];
            v125[0] = v220;
            v125[1] = "\u00c5";
            v125[2] = v123;
            v219 = InternalUtil.invokeMethodHandle();
            v219 = InternalUtil.spreadOf();
            v129 = NewGlobalRef(v219);
            v219 = sub_46EF4360ED20(a1, 14289, v129);
        }
        v32 = new Object[3];
        v32[0] = v30;
        v37 = Long.valueOf();
        v32[1] = v37;
        v38 = Long.valueOf();
        v32[2] = v38;
        v42 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(14292, v219))) == 0) {
            v131 = Object.lookup();
            return false;
            v133 = new Class[3];
            v136 = env;
            NativeSupport.raw(a1, v133, 0, MethodHandles.Lookup.class);
            v133[1] = String.class;
            v133[2] = MethodType.class;
            v141 = MethodType.methodType();
            v221 = v131.findStatic();
            return false;
            v147 = new Class[2];
            v153 = GetStaticObjectField(Long.class);
            v147[0] = v153;
            v147[1] = Long.TYPE;
            v156 = MethodType.methodType();
            v158 = new Object[3];
            v158[0] = v131;
            v158[1] = "a";
            v158[2] = v156;
            v219 = InternalUtil.invokeMethodHandle();
            v219 = InternalUtil.spreadOf();
            v162 = NewGlobalRef(v219);
            v219 = sub_46EF4360ED20(a1, 14292, v162);
        }
        v44 = new Object[2];
        v49 = Long.valueOf();
        v44[0] = v49;
        v50 = Long.valueOf();
        v44[1] = v50;
        v54 = InternalUtil.invokeSpread();
        if (v54 == 0) {
            // label LABEL_54:
            // goto LABEL_55;
        }
        v56 = v54.R();
        if (((int)(NativeSupport.raw(14294, v219))) == 0) {
            v220 = Object.lookup();
            return false;
            v165 = new Class[3];
            v168 = env;
            NativeSupport.raw(a1, v165, 0, MethodHandles.Lookup.class);
            v165[1] = String.class;
            v165[2] = MethodType.class;
            v173 = MethodType.methodType();
            v222 = v220.findStatic();
            v177 = new Class[3];
            v180 = env;
            NativeSupport.raw(a1, v177, 0, Object.class);
            v177[1] = Long.TYPE;
            v177[2] = Long.TYPE;
            v189 = MethodType.methodType();
            v191 = new Object[3];
            v191[0] = v220;
            v191[1] = "\u00c5";
            v191[2] = v189;
            v219 = InternalUtil.invokeMethodHandle();
            v219 = InternalUtil.spreadOf();
            v195 = NewGlobalRef(v219);
            v219 = sub_46EF4360ED20(a1, 14294, v195);
        }
        v58 = new Object[3];
        v58[0] = v56;
        v63 = Long.valueOf();
        v58[1] = v63;
        v64 = Long.valueOf();
        v58[2] = v64;
        v199 = InternalUtil.invokeSpread();
        v228 = 0;
        if (arg0.length <= 0) {
            // goto LABEL_177;
        }
        v202 = arg0[0] instanceof lz;
        if (v202 == 0) {
            // label LABEL_177:
            // label LABEL_56:
            return false;
        }
        v225 = CNQ.F(v42);
    }

    // native EA: 0x46ef41892420  (([Ljava/lang/Object;)Ljava/util/function/BooleanSupplier;)
    // lift confidence: low
    private BooleanSupplier T(Object[] arg0) {
            byte v11;
            byte v18;
            long v24;
            long v29;
            long v30;
            long v34;
            long v37;
            long v42;
            long v43;
            long v47;
            long v49;
            long v50;
            long v55;
            long v56;
            long v60;
            long v70;
            long v77;
            long v92;
            long v99;
            long v102;
            long v110;
            long v117;
            long v132;
            long v135;
            long v141;
            long v143;
            long v149;
            long v150;
            long v154;
            long v161;
            long v164;
            long v169;
            long v173;
            long v179;
            long v182;
            long v184;
            long v190;
            long v193;
            long v196;
            long v201;
            long v204;
            long v207;
            long v215;
            long v217;
            long v221;
            long v224;
            long v227;
            long v232;
            long v238;
            long v241;
            long v249;
            long v251;
            long v255;
            long v270;
            long v271;
            long v272;
            long v273;
            long v274;
            long v275;
            long v276;
            long v279;
            long v280;

        if (arg0 == 0) {
            // label LABEL_134:
            // goto LABEL_135;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_135;
        }
        v11 = arg0[1] instanceof Integer;
        if (v11 == 0) {
            // goto LABEL_138;
        }
        if (arg0[1] == 0) {
            // goto LABEL_134;
        }
        arg0[1].intValue();
        if (arg0.length <= 2) {
            // goto LABEL_3;
        }
        if ((arg0[2] instanceof BooleanSupplier) == 0) {
            // goto LABEL_139;
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v18 = arg0[0] instanceof Long;
        if (v18 == 0) {
            // label LABEL_138:
            // label LABEL_139:
            // label LABEL_135:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_134;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(14301, v271))) == 0) {
            v272 = Object.lookup();
            return null;
            v161 = new Class[3];
            v164 = env;
            NativeSupport.raw(a1, v161, 0, MethodHandles.Lookup.class);
            v161[1] = String.class;
            v161[2] = MethodType.class;
            v169 = MethodType.methodType();
            v272 = v272.findStatic();
            return null;
            v173 = new Class[2];
            v179 = GetStaticObjectField(Long.class);
            v173[0] = v179;
            v173[1] = Long.TYPE;
            v182 = MethodType.methodType();
            v184 = new Object[3];
            v184[0] = v272;
            v184[1] = "A";
            v184[2] = v182;
            v271 = InternalUtil.invokeMethodHandle();
            v271 = InternalUtil.spreadOf();
            v190 = NewGlobalRef(v271);
            v271 = sub_46EF4360ED20(a1, 14301, v190);
        }
        v24 = new Object[2];
        v29 = Long.valueOf();
        v24[0] = v29;
        v30 = Long.valueOf();
        v24[1] = v30;
        v34 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(14303, v271))) == 0) {
            v275 = Object.lookup();
            v193 = new Class[3];
            v196 = env;
            NativeSupport.raw(a1, v193, 0, MethodHandles.Lookup.class);
            v193[1] = String.class;
            v193[2] = MethodType.class;
            v201 = MethodType.methodType();
            v270 = v275.findStatic();
            v204 = new Class[3];
            v207 = env;
            NativeSupport.raw(a1, v204, 0, Object.class);
            v204[1] = Long.TYPE;
            v204[2] = Long.TYPE;
            v215 = MethodType.methodType();
            v217 = new Object[3];
            v217[0] = v275;
            v217[1] = "\u00c5";
            v217[2] = v215;
            v271 = InternalUtil.invokeMethodHandle();
            v271 = InternalUtil.spreadOf();
            v221 = NewGlobalRef(v271);
            v271 = sub_46EF4360ED20(a1, 14303, v221);
        }
        v37 = new Object[3];
        v37[0] = v34;
        v42 = Long.valueOf();
        v37[1] = v42;
        v43 = Long.valueOf();
        v37[2] = v43;
        v47 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(14304, v271))) == 0) {
            v275 = Object.lookup();
            v224 = new Class[3];
            v227 = env;
            NativeSupport.raw(a1, v224, 0, MethodHandles.Lookup.class);
            v224[1] = String.class;
            v224[2] = MethodType.class;
            v232 = MethodType.methodType();
            v270 = v275.findStatic();
            v238 = new Class[3];
            v241 = env;
            NativeSupport.raw(a1, v238, 0, Object.class);
            v238[1] = Long.TYPE;
            v238[2] = Long.TYPE;
            v249 = MethodType.methodType();
            v251 = new Object[3];
            v251[0] = v275;
            v251[1] = "\u00c5";
            v251[2] = v249;
            v271 = InternalUtil.invokeMethodHandle();
            v271 = InternalUtil.spreadOf();
            v255 = NewGlobalRef(v271);
            v271 = sub_46EF4360ED20(a1, 14304, v255);
        }
        v49 = new Object[3];
        v50 = env;
        NativeSupport.raw(a1, v49, 0, v47);
        v55 = Long.valueOf();
        v49[1] = v55;
        v56 = Long.valueOf();
        v49[2] = v56;
        v60 = InternalUtil.invokeSpread();
        v60.intValue();
        v273 = self.S;
        if (((int)(NativeSupport.raw(14306, v271))) == 0) {
            v274 = Object.lookup();
            v70 = env;
            v270 = NativeSupport.raw(a1, Boolean.class);
            new Class[0];
            v276 = MethodType.methodType();
            v77 = new Class[6];
            v77[0] = CEs.class;
            v77[1] = Integer.TYPE;
            v77[2] = tt.class;
            v77[3] = Integer.TYPE;
            v77[4] = Long.TYPE;
            v77[5] = BooleanSupplier.class;
            v92 = MethodType.methodType();
            v280 = MethodHandleNatives.linkMethodHandleConstant();
            v99 = new Class[0];
            v279 = MethodType.methodType();
            return null;
            v102 = new Class[6];
            v102[0] = MethodHandles.Lookup.class;
            v102[1] = String.class;
            v102[2] = MethodType.class;
            v102[3] = MethodType.class;
            v102[4] = MethodHandle.class;
            v102[5] = MethodType.class;
            v110 = MethodType.methodType();
            v274 = v274.findStatic();
            v117 = new Class[6];
            v117[0] = CEs.class;
            v117[1] = Integer.TYPE;
            v117[2] = tt.class;
            v117[3] = Integer.TYPE;
            v117[4] = Long.TYPE;
            v117[5] = BooleanSupplier.class;
            v132 = MethodType.methodType();
            v135 = new Object[6];
            v135[0] = v274;
            v135[1] = "getAsBoolean";
            v135[2] = v132;
            v135[3] = v276;
            v135[4] = v280;
            v135[5] = v279;
            v271 = InternalUtil.invokeMethodHandle();
            v271 = InternalUtil.spreadOf();
            v141 = NewGlobalRef(v271);
            v271 = sub_46EF4360ED20(a1, 14306, v141);
        }
        v143 = new Object[6];
        v143[0] = v47;
        v149 = Integer.valueOf();
        v143[1] = v149;
        v143[2] = self.r;
        v150 = Integer.valueOf();
        v143[3] = v150;
        v154 = Long.valueOf();
        v143[4] = v154;
        v143[5] = arg0[2];
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef418954c0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean w(Object[] arg0) {
            byte v8;
            long v19;
            long v21;
            long v26;
            long v27;
            long v31;
            long v35;
            long v36;
            long v42;
            long v43;
            long v45;
            long v47;
            long v49;
            long v54;
            long v55;
            long v60;
            long v62;
            long v69;
            long v76;
            long v84;
            long v86;
            long v92;
            long v94;
            long v95;
            long v98;
            long v99;
            long v101;
            long v103;
            long v104;
            long v110;
            long v111;
            long v115;
            long v117;
            long v118;
            long v120;
            long v121;
            long v128;
            long v132;
            long v135;
            long v139;
            long v142;
            long v145;
            long v147;
            long v153;
            long v155;
            long v158;
            long v162;
            long v164;
            long v170;
            long v171;
            long v176;
            long v178;
            long v181;
            long v182;
            long v185;
            long v186;
            long v192;
            long v193;
            long v197;
            long v199;
            long v200;
            long v202;
            long v205;
            long v209;
            long v211;
            long v217;
            long v218;
            long v223;
            long v225;
            long v228;
            long v229;
            long v232;
            long v233;
            long v239;
            long v240;
            long v244;
            long v246;
            long v247;
            long v249;
            long v256;
            long v258;
            long v264;
            long v265;
            long v270;
            long v272;
            long v275;
            long v276;
            long v279;
            long v284;
            long v285;
            long v289;
            long v290;
            long v294;
            long v296;
            long v303;
            long v308;
            long v317;
            long v319;
            long v325;
            long v327;
            long v329;
            long v332;
            long v334;
            long v341;
            long v349;
            long v358;
            long v360;
            long v366;
            long v368;
            long v370;
            long v372;
            long v373;
            long v375;
            long v378;
            long v379;
            long v385;
            long v386;
            long v390;
            long v393;
            long v395;
            long v396;
            long v402;
            long v404;
            long v408;
            long v412;
            long v414;
            long v417;
            long v419;
            long v425;
            long v427;
            long v428;
            long v434;
            long v435;
            long v439;
            long v440;
            long v442;
            long v444;
            long v446;
            long v447;
            long v453;
            long v455;
            long v461;
            long v463;
            long v464;
            long v470;
            long v473;
            long v475;
            long v481;
            long v485;
            long v494;
            long v500;
            long v504;
            long v510;
            long v514;
            long v520;
            long v525;
            long v530;
            long v532;
            long v533;
            long v536;
            long v539;
            long v541;
            long v547;
            long v549;
            long v555;
            long v558;
            long v560;
            long v566;
            long v568;
            long v574;
            long v575;
            long v579;
            long v582;
            long v584;
            long v590;
            long v595;
            long v603;
            long v605;
            long v611;
            long v613;
            long v618;
            long v619;
            long v623;
            long v625;
            long v629;
            long v630;
            long v632;
            long v634;
            long v637;
            long v644;
            long v645;
            long v646;
            long v647;
            long v650;
            long v652;
            long v653;

        v647 = 0;
        if (arg0 == 0) {
            // goto LABEL_253;
        }
        if (arg0.length <= 0) {
            // label LABEL_49:
            // goto LABEL_254;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_51:
            // goto LABEL_254;
        }
        if (arg0[0] == 0) {
            // goto LABEL_253;
        }
        v646 = arg0[0].longValue();
        v647 = 1;
        if ((((int)v647) >= arg0.length) || (((int)v647) < 0)) {
            // goto LABEL_49;
        }
        v646 = arg0[v647];
        if ((v646 instanceof C01) == 0) {
            // goto LABEL_51;
        }
        v19 = uS.b ^ v646;
        if (((int)(NativeSupport.raw(14312, v644))) == 0) {
            v60 = Object.lookup();
            return false;
            v62 = new Class[3];
            v62[0] = MethodHandles.Lookup.class;
            v62[1] = String.class;
            v62[2] = MethodType.class;
            v69 = MethodType.methodType();
            v60.findStatic();
            v76 = new Class[2];
            v76[0] = Long.TYPE;
            v76[1] = Long.TYPE;
            v84 = MethodType.methodType();
            v86 = new Object[3];
            v86[0] = v60;
            v86[1] = "a";
            v86[2] = v84;
            v644 = InternalUtil.invokeMethodHandle();
            v644 = InternalUtil.spreadOf();
            v92 = NewGlobalRef(v644);
            v644 = sub_46EF4360ED20(a1, 14312, v92);
        }
        v21 = new Object[2];
        v26 = Long.valueOf();
        v21[0] = v26;
        v27 = Long.valueOf();
        v21[1] = v27;
        v31 = InternalUtil.invokeSpread();
        v645 = (int)(v31.booleanValue());
        if (((int)(NativeSupport.raw(14314, v644))) != 0) {
            // goto LABEL_30;
        }
        if (Object.class == 0) {
            // goto LABEL_83;
        }
        if (lookup == 0) {
            // goto LABEL_83;
        }
        v94 = Object.lookup();
        // goto LABEL_83;
        v120 = env;
        if (Class.class == 0) {
            // goto LABEL_135;
        }
        v121 = NativeSupport.raw(a1, 3, Class.class, 0);
        v120 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_135;
        }
        NativeSupport.raw(a1, v121, 0, MethodHandles.Lookup.class);
        v120 = env;
        if (String.class == 0) {
            // goto LABEL_135;
        }
        NativeSupport.raw(a1, v121, 1, String.class);
        v120 = env;
        if (MethodType.class == 0) {
            // goto LABEL_135;
        }
        NativeSupport.raw(a1, v121, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_83;
        }
        v128 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        if (uS.class == 0) {
            // goto LABEL_83;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_83;
        }
        v132 = env;
        if (self.findStatic == 0) {
            v95 = NativeSupport.raw(a1);
            // goto LABEL_84;
        }
        v629 = NativeSupport.raw(a1, aBxes);
        v650 = v94.findStatic();
        // goto LABEL_83;
        v120 = env;
        if (Class.class == 0) {
            // label LABEL_135:
            v95 = NativeSupport.raw(a1);
            // goto LABEL_84;
        }
        v135 = NativeSupport.raw(a1, 2, Class.class, 0, v629, v128, MethodHandles.Lookup.class, v644);
        if (Long.class == 0) {
            // label LABEL_83:
            v95 = NativeSupport.exceptionOccurred();
            // goto LABEL_84;
        }
        v139 = env;
        if (Long.TYPE == 0) {
            v95 = NativeSupport.raw(a1);
            // label LABEL_84:
            v98 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v95, Pl.class)) != 0) {
                    // goto LABEL_93;
                }
            } else {
                NativeSupport.raw(a1);
            }
            // label LABEL_89:
            Throw(v95);
            return false;
        }
        v142 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v135[0] = v142;
        v135[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_83;
        }
        v145 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        v120 = env;
        if (Object.class == 0) {
            // goto LABEL_135;
        }
        v147 = NativeSupport.raw(a1, 3, Object.class, 0, v135);
        v147[0] = v94;
        v147[1] = "a";
        v147[2] = v145;
        if (InternalUtil.class == 0) {
            // goto LABEL_83;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_83;
        }
        v644 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_83;
        }
        v644 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        v153 = NewGlobalRef(v644);
        v644 = sub_46EF4360ED20(a1, 14314, v153);
        // label LABEL_30:
        v35 = env;
        if (Object.class == 0) {
            v99 = NativeSupport.raw(a1);
            // goto LABEL_91;
        }
        v36 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_87;
        }
        if (Long.class == 0) {
            // goto LABEL_87;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_87;
        }
        v42 = Long.valueOf();
        v36[0] = v42;
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        v43 = Long.valueOf();
        v36[1] = v43;
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        // label LABEL_87:
        v99 = NativeSupport.exceptionOccurred();
        // label LABEL_91:
        v101 = env;
        if (Pl.class == 0) {
            // goto LABEL_257;
        }
        if ((NativeSupport.raw(a1, v99, Pl.class)) == 0) {
            // goto LABEL_258;
        }
        // goto LABEL_93;
        v47 = v45.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        v646 = v645;
        if (v645 == 0) {
            if (v47 != 0) {
                v645 = v47.r();
                if (NativeSupport.hasException()) {
                    // label LABEL_293:
                    v327 = NativeSupport.exceptionOccurred();
                    // goto LABEL_294;
                }
                if (((int)(NativeSupport.raw(14321, v644))) != 0) {
                    // goto LABEL_345;
                }
                if (Object.class == 0) {
                    // goto LABEL_293;
                }
                if (lookup == 0) {
                    // goto LABEL_293;
                }
                v444 = Object.lookup();
                // goto LABEL_293;
                v446 = env;
                if (Class.class == 0) {
                    // goto LABEL_477;
                }
                v447 = NativeSupport.raw(a1, 3, Class.class, 0);
                v446 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_477;
                }
                NativeSupport.raw(a1, v447, 0, MethodHandles.Lookup.class);
                v446 = env;
                if (String.class == 0) {
                    // goto LABEL_477;
                }
                NativeSupport.raw(a1, v447, 1, String.class);
                v446 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_477;
                }
                NativeSupport.raw(a1, v447, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_293;
                }
                v453 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_293;
                }
                // goto LABEL_293;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_293;
                }
                v455 = env;
                if (self.findStatic != 0) {
                    NativeSupport.raw(a1, aBxes);
                    v652 = v444.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_293;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_293;
                    }
                    v461 = env;
                    v653 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                    v446 = env;
                    // label LABEL_477:
                    v327 = NativeSupport.raw(a1);
                    // goto LABEL_294;
                    NativeSupport.raw(a1, v463, 0, v464);
                    if (Long.class == 0) {
                        // goto LABEL_293;
                    }
                    v461 = env;
                    v470 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v463[1] = v470;
                    v463[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_293;
                    }
                    v473 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_293;
                    }
                    v446 = env;
                    v475 = NativeSupport.raw(a1, 3, Object.class, 0, v463, v453);
                    v475[0] = v444;
                    v475[1] = "\u00c5";
                    v475[2] = v473;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_293;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_293;
                    }
                    v644 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_293;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_293;
                    }
                    v644 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_293;
                    }
                    v481 = NewGlobalRef(v644);
                    v644 = sub_46EF4360ED20(a1, 14321, v481);
                    // label LABEL_345:
                    v378 = env;
                    v379 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v379[0] = v646;
                    v385 = Long.valueOf();
                    v379[1] = v385;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_293;
                    }
                    v386 = Long.valueOf();
                    v379[2] = v386;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_293;
                    }
                    v390 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_293;
                    }
                    v646 = v390.intValue();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_293;
                    }
                    if (((int)v645) != ((int)v646)) {
                        // label LABEL_556:
                        if (((int)(NativeSupport.raw(14362, v644))) == 0) {
                            v582 = Object.lookup();
                            return false;
                            v584 = new Class[3];
                            v584[0] = MethodHandles.Lookup.class;
                            v584[1] = String.class;
                            v584[2] = MethodType.class;
                            v590 = MethodType.methodType();
                            return false;
                            v650 = v582.findStatic();
                            return false;
                            v595 = new Class[2];
                            v595[0] = Long.TYPE;
                            v595[1] = Long.TYPE;
                            v603 = MethodType.methodType();
                            v605 = new Object[3];
                            v605[0] = v582;
                            v605[1] = "a";
                            v605[2] = v603;
                            v644 = InternalUtil.invokeMethodHandle();
                            v644 = InternalUtil.spreadOf();
                            v611 = NewGlobalRef(v644);
                            v644 = sub_46EF4360ED20(a1, 14362, v611);
                        }
                        v613 = new Object[2];
                        v618 = Long.valueOf();
                        v613[0] = v618;
                        v619 = Long.valueOf();
                        v613[1] = v619;
                        v623 = InternalUtil.invokeSpread();
                        // goto LABEL_42;
                    }
                    if (((int)(NativeSupport.raw(14336, v644))) != 0) {
                        // goto LABEL_387;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_398;
                    }
                    if (lookup == 0) {
                        // goto LABEL_398;
                    }
                    v393 = Object.lookup();
                    // goto LABEL_398;
                    v395 = env;
                    if (Class.class == 0) {
                        // goto LABEL_489;
                    }
                    v396 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v395 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_489;
                    }
                    NativeSupport.raw(a1, v396, 0, MethodHandles.Lookup.class);
                    v395 = env;
                    if (String.class == 0) {
                        // goto LABEL_489;
                    }
                    NativeSupport.raw(a1, v396, 1, String.class);
                    v395 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_489;
                    }
                    NativeSupport.raw(a1, v396, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_398;
                    }
                    v402 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_398;
                    }
                    // goto LABEL_398;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_398;
                    }
                    v404 = env;
                    if (self.findStatic != 0) {
                        v637 = NativeSupport.raw(a1, aBxes);
                        v650 = v393.findStatic();
                        // goto LABEL_398;
                        v395 = env;
                        if (Class.class == 0) {
                            // label LABEL_489:
                            v440 = NativeSupport.raw(a1);
                            // goto LABEL_490;
                        }
                        v408 = NativeSupport.raw(a1, 2, Class.class, 0, v637, v402, MethodHandles.Lookup.class);
                        if (Long.class == 0) {
                            // label LABEL_398:
                            v440 = NativeSupport.exceptionOccurred();
                            // goto LABEL_490;
                        }
                        v412 = env;
                        v414 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v408[0] = v414;
                        v408[1] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_398;
                        }
                        v417 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_398;
                        }
                        v395 = env;
                        v419 = NativeSupport.raw(a1, 3, Object.class, 0, v408);
                        v419[0] = v393;
                        v419[1] = "a";
                        v419[2] = v417;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_398;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_398;
                        }
                        v644 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_398;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_398;
                        }
                        v644 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_398;
                        }
                        v425 = NewGlobalRef(v644);
                        v644 = sub_46EF4360ED20(a1, 14336, v425);
                        // label LABEL_387:
                        v427 = env;
                        if (Object.class != 0) {
                            v428 = NativeSupport.raw(a1, 2, Object.class, 0);
                            if (Long.valueOf == 0) {
                                // goto LABEL_398;
                            }
                            v434 = Long.valueOf();
                            v428[0] = v434;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_398;
                            }
                            v435 = Long.valueOf();
                            v428[1] = v435;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_398;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_398;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_398;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_398;
                            }
                            v439 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_398;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_398;
                            }
                            v646 = 0;
                            if (jE.class == 0) {
                                // goto LABEL_596;
                            }
                            if (self.j == 0) {
                                // goto LABEL_596;
                            }
                            if (v439 != 0) {
                                v645 = v439.j();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_596;
                                }
                                if (((int)(NativeSupport.raw(14348, v644))) != 0) {
                                    // goto LABEL_542;
                                }
                                // label LABEL_596:
                                v625 = NativeSupport.exceptionOccurred();
                                // goto LABEL_600;
                                v532 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_598;
                                }
                                v533 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v532 = env;
                                // label LABEL_598:
                                v625 = NativeSupport.raw(a1);
                                // goto LABEL_600;
                                NativeSupport.raw(a1, v533, 2, v536);
                                if (methodType == 0) {
                                    // goto LABEL_596;
                                }
                                v539 = Object.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_596;
                                }
                                // goto LABEL_596;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_596;
                                }
                                v541 = env;
                                if (self.findStatic == 0) {
                                    v625 = NativeSupport.raw(a1);
                                    // goto LABEL_600;
                                }
                                NativeSupport.raw(a1, aBxes);
                                v650 = v530.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_596;
                                }
                                if (Integer.class == 0) {
                                    // goto LABEL_596;
                                }
                                v547 = env;
                                NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                                v532 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_598;
                                }
                                v549 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v532 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_598;
                                }
                                NativeSupport.raw(a1, v549, 0, Object.class);
                                if (Long.class == 0) {
                                    // goto LABEL_596;
                                }
                                v547 = env;
                                v555 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                v549[1] = v555;
                                v549[2] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_596;
                                }
                                v558 = Object.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_596;
                                }
                                v532 = env;
                                v560 = NativeSupport.raw(a1, 3, Object.class, 0, v549, v539);
                                v560[0] = v530;
                                v560[1] = "\u00c5";
                                v560[2] = v558;
                                v644 = InternalUtil.invokeMethodHandle();
                                v644 = InternalUtil.spreadOf();
                                v566 = NewGlobalRef(v644);
                                v644 = sub_46EF4360ED20(a1, 14348, v566);
                                // label LABEL_542:
                                v532 = env;
                                v568 = NativeSupport.raw(a1, 3, Object.class, 0);
                                v568[0] = v646;
                                v574 = Long.valueOf();
                                v568[1] = v574;
                                v575 = Long.valueOf();
                                v568[2] = v575;
                                v579 = InternalUtil.invokeSpread();
                                v646 = v579.intValue();
                                if (((int)v645) == ((int)v646)) {
                                    return false;
                                }
                                // goto LABEL_556;
                                // goto LABEL_596;
                                // goto LABEL_598;
                                // goto LABEL_596;
                                // goto LABEL_598;
                            } else {
                                v547 = env;
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // goto LABEL_596;
                            }
                            v625 = NativeSupport.raw(a1);
                            // label LABEL_600:
                            v329 = env;
                            if ((NativeSupport.raw(a1, v625, Pl.class)) == 0) {
                                if ((v625 instanceof Pl) == 0) {
                                    // goto LABEL_89;
                                }
                                // goto LABEL_240;
                            }
                            // goto LABEL_199;
                            // goto LABEL_604;
                            v525 = NativeSupport.exceptionOccurred();
                        } else {
                            v525 = NativeSupport.raw(a1);
                        }
                        v375 = env;
                        if ((NativeSupport.raw(a1, v525, Pl.class)) == 0) {
                            if ((v525 instanceof Pl) == 0) {
                                // goto LABEL_258;
                            }
                            // goto LABEL_199;
                        }
                        // goto LABEL_158;
                        // label LABEL_506:
                        NativeSupport.raw(a1);
                        // goto LABEL_507;
                        // goto LABEL_489;
                        v440 = NativeSupport.raw(a1);
                    } else {
                        v440 = NativeSupport.raw(a1);
                    }
                    // label LABEL_490:
                    v329 = env;
                    if ((NativeSupport.raw(a1, v440, Pl.class)) == 0) {
                        if ((v440 instanceof Pl) == 0) {
                            // goto LABEL_89;
                        }
                        // label LABEL_199:
                        // goto LABEL_200;
                    }
                    // label LABEL_158:
                    // goto LABEL_159;
                    // label LABEL_604:
                    NativeSupport.raw(a1);
                    // goto LABEL_89;
                    // goto LABEL_336;
                    v373 = NativeSupport.raw(a1);
                    // label LABEL_337:
                    v375 = env;
                    if ((NativeSupport.raw(a1, v373, Pl.class)) == 0) {
                        if ((v373 instanceof Pl) == 0) {
                            // goto LABEL_258;
                        }
                        // goto LABEL_158;
                    }
                    // goto LABEL_93;
                    // goto LABEL_506;
                    // goto LABEL_477;
                    v327 = NativeSupport.raw(a1);
                } else {
                    v327 = NativeSupport.raw(a1);
                }
                // label LABEL_294:
                v329 = env;
                if ((NativeSupport.raw(a1, v327, Pl.class)) == 0) {
                    if ((v327 instanceof Pl) == 0) {
                        // goto LABEL_89;
                    }
                    // goto LABEL_158;
                }
                // label LABEL_93:
                if (((int)(NativeSupport.raw(14328, v644))) != 0) {
                    // goto LABEL_94;
                }
                // label LABEL_110:
                v118 = NativeSupport.exceptionOccurred();
                // label LABEL_156:
                v101 = env;
                if (Pl.class == 0) {
                    // goto LABEL_257;
                }
                if ((NativeSupport.raw(a1, v118, Pl.class)) == 0) {
                    // goto LABEL_258;
                }
                // goto LABEL_158;
                v103 = env;
                if (Class.class == 0) {
                    // goto LABEL_155;
                }
                v155 = NativeSupport.raw(a1, 3, Class.class, 0);
                v103 = env;
                // label LABEL_155:
                v118 = NativeSupport.raw(a1);
                // goto LABEL_156;
                NativeSupport.raw(a1, v155, 2, v158);
                if (methodType == 0) {
                    // goto LABEL_110;
                }
                v162 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_110;
                }
                // goto LABEL_110;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_110;
                }
                v164 = env;
                if (self.findStatic == 0) {
                    v118 = NativeSupport.raw(a1);
                    // goto LABEL_156;
                }
                v630 = NativeSupport.raw(a1, aBxes);
                v117.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_110;
                }
                if (Pl.class == 0) {
                    // goto LABEL_331;
                }
                v170 = env;
                v171 = NativeSupport.raw(a1, 3, Class.class, 0, v630, v162, MethodHandles.Lookup.class);
                v170 = env;
                NativeSupport.raw(a1, v171, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_154;
                }
                v176 = env;
                if (Long.TYPE == 0) {
                    v182 = NativeSupport.raw(a1);
                    // goto LABEL_463;
                }
                v178 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v171[1] = v178;
                v171[2] = Long.TYPE;
                // label LABEL_154:
                // label LABEL_463:
                if ((v182 instanceof Pl) == 0) {
                    // goto LABEL_488;
                }
                // label LABEL_159:
                if (((int)(NativeSupport.raw(14345, v644))) != 0) {
                    // goto LABEL_160;
                }
                // label LABEL_176:
                v200 = NativeSupport.exceptionOccurred();
                // label LABEL_197:
                v101 = env;
                if (Pl.class == 0) {
                    // goto LABEL_257;
                }
                if ((NativeSupport.raw(a1, v200, Pl.class)) == 0) {
                    // goto LABEL_258;
                }
                // goto LABEL_199;
                v185 = env;
                if (Class.class == 0) {
                    // goto LABEL_196;
                }
                v202 = NativeSupport.raw(a1, 3, Class.class, 0);
                v185 = env;
                // label LABEL_196:
                v200 = NativeSupport.raw(a1);
                // goto LABEL_197;
                NativeSupport.raw(a1, v202, 2, v205);
                if (methodType == 0) {
                    // goto LABEL_176;
                }
                v209 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_176;
                }
                // goto LABEL_176;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_176;
                }
                v211 = env;
                if (self.findStatic == 0) {
                    v200 = NativeSupport.raw(a1);
                    // goto LABEL_197;
                }
                v632 = NativeSupport.raw(a1, aBxes);
                v199.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_176;
                }
                v217 = env;
                v218 = NativeSupport.raw(a1, 3, Class.class, 0, v632, v209, MethodHandles.Lookup.class);
                v217 = env;
                NativeSupport.raw(a1, v218, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_195;
                }
                v223 = env;
                if (Long.TYPE == 0) {
                    v229 = NativeSupport.raw(a1);
                    // goto LABEL_474;
                }
                v225 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v218[1] = v225;
                v218[2] = Long.TYPE;
                // label LABEL_195:
                // label LABEL_474:
                if ((v229 instanceof Pl) == 0) {
                    // goto LABEL_488;
                }
                // label LABEL_200:
                if (((int)(NativeSupport.raw(14351, v644))) != 0) {
                    // goto LABEL_201;
                }
                if (Object.class == 0) {
                    // goto LABEL_217;
                }
                if (lookup == 0) {
                    // goto LABEL_217;
                }
                v246 = Object.lookup();
                // goto LABEL_217;
                v232 = env;
                if (Class.class == 0) {
                    // goto LABEL_237;
                }
                v249 = NativeSupport.raw(a1, 3, Class.class, 0);
                v232 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_237;
                }
                NativeSupport.raw(a1, v249, 0, MethodHandles.Lookup.class);
                v232 = env;
                if (String.class == 0) {
                    // goto LABEL_237;
                }
                NativeSupport.raw(a1, v249, 1, String.class);
                v232 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_237;
                }
                NativeSupport.raw(a1, v249, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_217;
                }
                v256 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_217;
                }
                // goto LABEL_217;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_217;
                }
                v258 = env;
                if (self.findStatic == 0) {
                    v247 = NativeSupport.raw(a1);
                    // goto LABEL_238;
                }
                v634 = NativeSupport.raw(a1, aBxes);
                v246.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_217;
                }
                v264 = env;
                v265 = NativeSupport.raw(a1, 3, Class.class, 0, v634, v256, MethodHandles.Lookup.class);
                v264 = env;
                NativeSupport.raw(a1, v265, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_236:
                    v276 = NativeSupport.exceptionOccurred();
                    // goto LABEL_486;
                }
                v270 = env;
                if (Long.TYPE == 0) {
                    v276 = NativeSupport.raw(a1);
                    // goto LABEL_486;
                }
                v272 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v265[1] = v272;
                v265[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_236;
                }
                v275 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_236;
                }
                v264 = env;
                v514 = NativeSupport.raw(a1, 3, Object.class, 0, v265);
                v514[0] = v246;
                v514[1] = "a";
                v514[2] = v275;
                v644 = InternalUtil.invokeMethodHandle();
                v644 = InternalUtil.spreadOf();
                v520 = NewGlobalRef(v644);
                v644 = sub_46EF4360ED20(a1, 14351, v520);
                // label LABEL_201:
                v232 = env;
                v233 = NativeSupport.raw(a1, 3, Object.class, 0);
                v233[0] = v229;
                if (Long.class == 0) {
                    // goto LABEL_217;
                }
                if (Long.class == 0) {
                    // goto LABEL_217;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_217;
                }
                v239 = Long.valueOf();
                v233[1] = v239;
                if (NativeSupport.hasException()) {
                    // goto LABEL_217;
                }
                v240 = Long.valueOf();
                v233[2] = v240;
                if (NativeSupport.hasException()) {
                    // goto LABEL_217;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_217;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_217;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_217;
                }
                v244 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_217;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_217;
                }
                if (v244 != 0) {
                    Throw();
                    // label LABEL_217:
                    v247 = NativeSupport.exceptionOccurred();
                    // goto LABEL_238;
                }
                v442 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_217;
                v247 = NativeSupport.raw(a1);
                // label LABEL_238:
                v101 = env;
                if ((NativeSupport.raw(a1, v247, Pl.class)) != 0) {
                    // label LABEL_240:
                    // goto LABEL_241;
                }
                // label LABEL_258:
                v290 = env;
                // goto LABEL_259;
                // label LABEL_257:
                NativeSupport.raw(a1);
                // goto LABEL_258;
                // label LABEL_237:
                v247 = NativeSupport.raw(a1);
                // goto LABEL_238;
                // goto LABEL_236;
                v276 = NativeSupport.raw(a1);
                // label LABEL_486:
                if ((v276 instanceof Pl) != 0) {
                    // label LABEL_241:
                    if (((int)(NativeSupport.raw(14358, v644))) == 0) {
                        v294 = Object.lookup();
                        return false;
                        v296 = new Class[3];
                        v296[0] = MethodHandles.Lookup.class;
                        v296[1] = String.class;
                        v296[2] = MethodType.class;
                        v303 = MethodType.methodType();
                        return false;
                        v294.findStatic();
                        return false;
                        v308 = new Class[3];
                        v308[0] = Object.class;
                        v308[1] = Long.TYPE;
                        v308[2] = Long.TYPE;
                        v317 = MethodType.methodType();
                        v319 = new Object[3];
                        v319[0] = v294;
                        v319[1] = "a";
                        v319[2] = v317;
                        v644 = InternalUtil.invokeMethodHandle();
                        v644 = InternalUtil.spreadOf();
                        v325 = NewGlobalRef(v644);
                        v644 = sub_46EF4360ED20(a1, 14358, v325);
                    }
                    v279 = new Object[3];
                    v279[0] = v276;
                    v284 = Long.valueOf();
                    v279[1] = v284;
                    v285 = Long.valueOf();
                    v279[2] = v285;
                    v289 = InternalUtil.invokeSpread();
                    if (v289 != 0) {
                        v290 = env;
                        // label LABEL_259:
                        NativeSupport.raw(a1);
                        return false;
                    }
                    // goto LABEL_253;
                }
                // label LABEL_488:
                v290 = env;
                // goto LABEL_259;
                // goto LABEL_331;
                v217 = env;
                v504 = NativeSupport.raw(a1, 3, Object.class, 0, v218);
                v504[0] = v199;
                v504[1] = "a";
                v504[2] = v228;
                v644 = InternalUtil.invokeMethodHandle();
                v644 = InternalUtil.spreadOf();
                v510 = NewGlobalRef(v644);
                v644 = sub_46EF4360ED20(a1, 14345, v510);
                // label LABEL_160:
                v185 = env;
                v186 = NativeSupport.raw(a1, 3, Object.class, 0);
                v186[0] = v289;
                v192 = Long.valueOf();
                v186[1] = v192;
                v193 = Long.valueOf();
                v186[2] = v193;
                v197 = InternalUtil.invokeSpread();
                if (v197 != 0) {
                    Throw();
                } else {
                    v370 = env;
                    if (NullPointerException.class == 0) {
                        v200 = NativeSupport.raw(a1);
                        // goto LABEL_197;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_176;
                // goto LABEL_196;
                // goto LABEL_195;
                v229 = NativeSupport.raw(a1);
                // goto LABEL_474;
                // label LABEL_331:
                NativeSupport.exceptionOccurred();
                // label LABEL_507:
                // goto LABEL_258;
                v170 = env;
                v494 = NativeSupport.raw(a1, 3, Object.class, 0, v171);
                v494[0] = v117;
                v494[1] = "a";
                v494[2] = v181;
                v644 = InternalUtil.invokeMethodHandle();
                v644 = InternalUtil.spreadOf();
                v500 = NewGlobalRef(v644);
                v644 = sub_46EF4360ED20(a1, 14328, v500);
                // label LABEL_94:
                v103 = env;
                v104 = NativeSupport.raw(a1, 3, Object.class, 0);
                v104[0] = v197;
                v110 = Long.valueOf();
                v104[1] = v110;
                v111 = Long.valueOf();
                v104[2] = v111;
                v115 = InternalUtil.invokeSpread();
                if (v115 != 0) {
                    Throw();
                } else {
                    v368 = env;
                    if (NullPointerException.class == 0) {
                        v118 = NativeSupport.raw(a1);
                        // goto LABEL_156;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_110;
                // goto LABEL_155;
                // goto LABEL_154;
                v182 = NativeSupport.raw(a1);
                // goto LABEL_463;
                // goto LABEL_604;
            }
            v372 = env;
            if (NullPointerException.class == 0) {
                v373 = NativeSupport.raw(a1);
                // goto LABEL_337;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_336:
            v373 = NativeSupport.exceptionOccurred();
            // goto LABEL_337;
        }
        // label LABEL_42:
        if (((int)(NativeSupport.raw(14365, v644))) == 0) {
            v332 = Object.lookup();
            return false;
            v334 = new Class[3];
            v334[0] = MethodHandles.Lookup.class;
            v334[1] = String.class;
            v334[2] = MethodType.class;
            v341 = MethodType.methodType();
            return false;
            v332.findStatic();
            v349 = new Class[3];
            v349[0] = Object.class;
            v349[1] = Long.TYPE;
            v349[2] = Long.TYPE;
            v358 = MethodType.methodType();
            v360 = new Object[3];
            v360[0] = v332;
            v360[1] = "\u00c5";
            v360[2] = v358;
            v644 = InternalUtil.invokeMethodHandle();
            v644 = InternalUtil.spreadOf();
            v366 = NewGlobalRef(v644);
            v644 = sub_46EF4360ED20(a1, 14365, v366);
        }
        v49 = new Object[3];
        v49[0] = v646;
        v54 = Long.valueOf();
        v49[1] = v54;
        v55 = Long.valueOf();
        v49[2] = v55;
        v485 = InternalUtil.invokeSpread();
        v647 = v485.intValue();
        v646 = CFG.Q(self);
        v647 = 0;
        if (v646 == 0) {
            // goto LABEL_495;
        }
        v646 = v646.w(v647);
        if (v646 == 0) {
            // goto LABEL_495;
        }
        v646 = v646.d();
        if (v115 != 0) {
            v645 = v115.W(v646);
            return false;
        }
        // label LABEL_495:
        // label LABEL_255:
    }

    // native EA: 0x46ef4189c4e0  ((ICS)V)
    // lift confidence: medium
    private void z(int arg0, char arg1, short arg2) {
            long v9;
            long v14;
            long v15;
            long v19;
            long v21;
            long v26;
            long v27;
            long v31;
            long v34;
            long v40;
            long v41;
            long v47;
            long v49;
            long v52;
            long v57;
            long v63;
            long v69;
            long v72;
            long v74;
            long v80;
            long v82;
            long v84;
            long v87;
            long v92;
            long v98;
            long v104;
            long v107;
            long v109;
            long v113;
            long v116;
            long v119;
            long v124;
            long v130;
            long v133;
            long v142;
            long v144;
            long v148;
            long v156;
            long v157;
            long v158;
            long v159;

        self.k = 0;
        if (((int)(NativeSupport.raw(14308, v156))) == 0) {
            v47 = Object.lookup();
            return;
            v49 = new Class[3];
            v52 = env;
            NativeSupport.raw(a1, v49, 0, MethodHandles.Lookup.class);
            v49[1] = String.class;
            v49[2] = MethodType.class;
            v57 = MethodType.methodType();
            v157 = v47.findStatic();
            return;
            v63 = new Class[2];
            v69 = GetStaticObjectField(Long.class);
            v63[0] = v69;
            v63[1] = Long.TYPE;
            v72 = MethodType.methodType();
            v74 = new Object[3];
            v74[0] = v47;
            v74[1] = "a";
            v74[2] = v72;
            v156 = InternalUtil.invokeMethodHandle();
            v156 = InternalUtil.spreadOf();
            v80 = NewGlobalRef(v156);
            v156 = sub_46EF4360ED20(a1, 14308, v80);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(14310, v156))) == 0) {
            v82 = Object.lookup();
            return;
            v84 = new Class[3];
            v87 = env;
            NativeSupport.raw(a1, v84, 0, MethodHandles.Lookup.class);
            v84[1] = String.class;
            v84[2] = MethodType.class;
            v92 = MethodType.methodType();
            v157 = v82.findStatic();
            return;
            v98 = new Class[2];
            v104 = GetStaticObjectField(Long.class);
            v98[0] = v104;
            v98[1] = Long.TYPE;
            v107 = MethodType.methodType();
            v109 = new Object[3];
            v109[0] = v82;
            v109[1] = "A";
            v109[2] = v107;
            v156 = InternalUtil.invokeMethodHandle();
            v156 = InternalUtil.spreadOf();
            v113 = NewGlobalRef(v156);
            v156 = sub_46EF4360ED20(a1, 14310, v113);
        }
        v21 = new Object[2];
        v26 = Long.valueOf();
        v21[0] = v26;
        v27 = Long.valueOf();
        v21[1] = v27;
        v31 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(14311, v156))) == 0) {
            v158 = Object.lookup();
            return;
            v116 = new Class[3];
            v119 = env;
            NativeSupport.raw(a1, v116, 0, MethodHandles.Lookup.class);
            v116[1] = String.class;
            v116[2] = MethodType.class;
            v124 = MethodType.methodType();
            return;
            v159 = v158.findStatic();
            v130 = new Class[5];
            v130[0] = Object.class;
            v130[1] = Object.class;
            v133 = env;
            NativeSupport.raw(a1, v130, 2, Object.class);
            v130[3] = Long.TYPE;
            v130[4] = Long.TYPE;
            v142 = MethodType.methodType();
            v144 = new Object[3];
            v144[0] = v158;
            v144[1] = "\u00c5";
            v144[2] = v142;
            v156 = InternalUtil.invokeMethodHandle();
            v156 = InternalUtil.spreadOf();
            v148 = NewGlobalRef(v156);
            v156 = sub_46EF4360ED20(a1, 14311, v148);
        }
        v34 = new Object[5];
        v34[0] = v19;
        v34[1] = self;
        v34[2] = v31;
        v40 = Long.valueOf();
        v34[3] = v40;
        v41 = Long.valueOf();
        v34[4] = v41;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef4189df80  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void V(Object[] arg0) {
            byte v12;
            byte v19;
            long v28;
            long v29;
            long v35;
            long v36;
            long v40;
            long v42;
            long v48;
            long v49;
            long v53;
            long v56;
            long v57;
            long v63;
            long v64;
            long v68;
            long v70;
            long v72;
            long v73;
            long v79;
            long v81;
            long v85;
            long v90;
            long v92;
            long v95;
            long v97;
            long v103;
            long v105;
            long v111;
            long v112;
            long v116;
            long v118;
            long v120;
            long v126;
            long v128;
            long v132;
            long v133;
            long v134;
            long v139;
            long v141;
            long v144;
            long v146;
            long v152;
            long v154;
            long v160;
            long v161;
            long v165;
            long v170;
            long v179;
            long v180;
            long v181;
            long v183;
            long v185;
            long v186;
            long v192;
            long v193;
            long v197;
            long v199;
            long v200;
            long v203;
            long v208;
            long v209;
            long v213;
            long v216;
            long v218;
            long v225;
            long v230;
            long v239;
            long v241;
            long v247;
            long v250;
            long v257;
            long v259;
            long v265;
            long v266;
            long v271;
            long v273;
            long v276;
            long v277;
            long v279;
            long v280;
            long v282;
            long v284;
            long v286;
            long v289;
            long v290;
            long v297;
            long v301;
            long v304;
            long v308;
            long v311;
            long v314;
            long v316;
            long v322;
            long v324;
            long v326;
            long v328;
            long v334;
            long v339;
            long v344;
            long v348;
            long v350;
            long v356;
            long v358;
            long v364;
            long v368;
            long v371;
            long v373;
            long v379;
            long v384;
            long v389;
            long v392;
            long v394;
            long v400;
            long v401;
            long v405;
            long v407;
            long v410;
            long v412;
            long v413;
            long v415;
            long v417;
            long v419;
            long v420;
            long v421;
            Object[] v422 = new Object[5];
            long v423;
            long v425;

        v420 = 0;
        if (arg0 == 0) {
            // goto LABEL_10;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_10;
        }
        if ((arg0[0] instanceof wX) == 0) {
            // label LABEL_9:
            // label LABEL_10:
            return;
        }
        v420 = 1;
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        v12 = arg0[1] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_9;
        }
        if (arg0[1] != 0) {
            v419 = arg0[1].longValue();
            v420 = 2;
            if ((((int)v420) >= arg0.length) || ((v420 & 0x80000000) != 0)) {
                // goto LABEL_216;
            }
            v419 = arg0[v420];
            v19 = v419 instanceof Boolean;
            if (v19 == 0) {
                // goto LABEL_216;
            }
            if (v419 != 0) {
                v419 = (int)(v419.booleanValue());
                v425 = uS.b ^ v419;
                v419 = (int)((((uS.b ^ v419) ^ 0x60BF789D254C) >> 32) >>> 32);
                v419 = (v425 ^ 0x60BF789D254C) >> 32;
                v420 = (((int)v425) ^ 0x789D254C) >> 16;
                v421 = (__int16)(v425 ^ 0x254C);
                if (self != 0) {
                    self.z(v419);
                    if (v419 != 0) {
                        return;
                    }
                    if (((int)(NativeSupport.raw(14316, v417))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_273;
                        }
                        if (lookup == 0) {
                            // goto LABEL_273;
                        }
                        v279 = Object.lookup();
                        // goto LABEL_273;
                        v289 = env;
                        if (Class.class == 0) {
                            // goto LABEL_344;
                        }
                        v290 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v289 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_344;
                        }
                        NativeSupport.raw(a1, v290, 0, MethodHandles.Lookup.class);
                        v289 = env;
                        if (String.class == 0) {
                            // goto LABEL_344;
                        }
                        NativeSupport.raw(a1, v290, 1, String.class);
                        v289 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_344;
                        }
                        NativeSupport.raw(a1, v290, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_273;
                        }
                        v297 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_273;
                        }
                        if (uS.class == 0) {
                            // goto LABEL_273;
                        }
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_273;
                        }
                        v301 = env;
                        if (self.findStatic == 0) {
                            // goto LABEL_345;
                        }
                        v412 = NativeSupport.raw(a1, aBxes);
                        v423 = v279.findStatic();
                        // goto LABEL_273;
                        v289 = env;
                        if (Class.class == 0) {
                            // goto LABEL_344;
                        }
                        v304 = NativeSupport.raw(a1, 2, Class.class, 0, v412, v297, MethodHandles.Lookup.class);
                        if (Long.class == 0) {
                            // goto LABEL_273;
                        }
                        v308 = env;
                        if (Long.TYPE == 0) {
                            // label LABEL_358:
                            v280 = NativeSupport.raw(a1);
                            // label LABEL_274:
                            v282 = env;
                            if (Pl.class == 0) {
                                NativeSupport.raw(a1);
                                // goto LABEL_404;
                            }
                            if ((NativeSupport.raw(a1, v280, Pl.class)) == 0) {
                                if ((v280 instanceof Pl) == 0) {
                                    // goto LABEL_404;
                                }
                                // goto LABEL_277;
                            }
                            // goto LABEL_182;
                        }
                        v311 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v304[0] = v311;
                        v304[1] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_273;
                        }
                        v314 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_273;
                        }
                        v289 = env;
                        if (Object.class == 0) {
                            // label LABEL_344:
                            v280 = NativeSupport.raw(a1);
                            // goto LABEL_274;
                        }
                        v316 = NativeSupport.raw(a1, 3, Object.class, 0, v304);
                        v316[0] = v279;
                        v316[1] = "A";
                        v316[2] = v314;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_273;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_273;
                        }
                        v417 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_273;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_273;
                        }
                        v417 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_273;
                        }
                        v322 = NewGlobalRef(v417);
                        v417 = sub_46EF4360ED20(a1, 14316, v322);
                    }
                    v28 = env;
                    if (Object.class == 0) {
                        // goto LABEL_281;
                    }
                    v29 = NativeSupport.raw(a1, 2, Object.class, 0);
                    if (Long.class == 0) {
                        // goto LABEL_279;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_279;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_279;
                    }
                    v35 = Long.valueOf();
                    v29[0] = v35;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_273;
                    }
                    v36 = Long.valueOf();
                    v29[1] = v36;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_273;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_279;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_279;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_279;
                    }
                    v40 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_273;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_273;
                    }
                    if (((int)(NativeSupport.raw(14318, v417))) != 0) {
                        // label LABEL_48:
                        v28 = env;
                        v42 = NativeSupport.raw(a1, 3, Object.class, 0, v29);
                        v42[0] = v40;
                        v48 = Long.valueOf();
                        v42[1] = v48;
                        v49 = Long.valueOf();
                        v42[2] = v49;
                        v53 = InternalUtil.invokeSpread();
                        if (v53 == 0) {
                            return;
                        }
                        if (self == 0) {
                            v324 = env;
                            if (NullPointerException.class == 0) {
                                // label LABEL_365:
                                v200 = NativeSupport.raw(a1);
                                // label LABEL_200:
                                v183 = env;
                                if ((NativeSupport.raw(a1, v200, Pl.class)) != 0) {
                                    // label LABEL_202:
                                    // label LABEL_203:
                                    if (((int)(NativeSupport.raw(14329, v417))) == 0) {
                                        v216 = Object.lookup();
                                        return;
                                        v218 = new Class[3];
                                        v218[0] = MethodHandles.Lookup.class;
                                        v218[1] = String.class;
                                        v218[2] = MethodType.class;
                                        v225 = MethodType.methodType();
                                        return;
                                        v216.findStatic();
                                        return;
                                        v230 = new Class[3];
                                        v230[0] = Object.class;
                                        v230[1] = Long.TYPE;
                                        v230[2] = Long.TYPE;
                                        v239 = MethodType.methodType();
                                        v241 = new Object[3];
                                        v241[0] = v216;
                                        v241[1] = "a";
                                        v241[2] = v239;
                                        v417 = InternalUtil.invokeMethodHandle();
                                        v417 = InternalUtil.spreadOf();
                                        v247 = NewGlobalRef(v417);
                                        v417 = sub_46EF4360ED20(a1, 14329, v247);
                                    }
                                    v203 = new Object[3];
                                    v203[0] = v200;
                                    v208 = Long.valueOf();
                                    v203[1] = v208;
                                    v209 = Long.valueOf();
                                    v203[2] = v209;
                                    v213 = InternalUtil.invokeSpread();
                                    if (v213 != 0) {
                                        Throw();
                                        return;
                                    }
                                    // goto LABEL_215;
                                }
                                // label LABEL_404:
                                Throw(v200);
                                return;
                                // goto LABEL_403;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_361;
                            }
                        }
                        if (uS.class == 0) {
                            // goto LABEL_199;
                        }
                        if (self.U == 0) {
                            // goto LABEL_199;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_361;
                        }
                        if (((int)(NativeSupport.raw(14322, v417))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_361;
                            }
                            if (lookup == 0) {
                                // goto LABEL_361;
                            }
                            v371 = Object.lookup();
                            // goto LABEL_361;
                            v72 = env;
                            if (Class.class == 0) {
                                // goto LABEL_393;
                            }
                            v373 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v72 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_393;
                            }
                            NativeSupport.raw(a1, v373, 0, MethodHandles.Lookup.class);
                            v72 = env;
                            if (String.class == 0) {
                                // goto LABEL_393;
                            }
                            NativeSupport.raw(a1, v373, 1, String.class);
                            v72 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_393;
                            }
                            NativeSupport.raw(a1, v373, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_361;
                            }
                            v379 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_361;
                            }
                            // goto LABEL_361;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_361;
                            }
                            v81 = env;
                            if (self.findStatic == 0) {
                                // goto LABEL_396;
                            }
                            v415 = NativeSupport.raw(a1, aBxes);
                            v423 = v371.findStatic();
                            // goto LABEL_361;
                            v72 = env;
                            if (Class.class == 0) {
                                // goto LABEL_393;
                            }
                            v384 = NativeSupport.raw(a1, 2, Class.class, 0, v415, v379, MethodHandles.Lookup.class);
                            if (Long.class == 0) {
                                // goto LABEL_361;
                            }
                            v90 = env;
                            if (Long.TYPE == 0) {
                                // goto LABEL_397;
                            }
                            v389 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v384[0] = v389;
                            v384[1] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_361;
                            }
                            v392 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_361;
                            }
                            v72 = env;
                            if (Object.class == 0) {
                                // goto LABEL_393;
                            }
                            v394 = NativeSupport.raw(a1, 3, Object.class, 0, v384);
                            v394[0] = v371;
                            v394[1] = "A";
                            v394[2] = v392;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_361;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_361;
                            }
                            v417 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_361;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_361;
                            }
                            v417 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_361;
                            }
                            v400 = NewGlobalRef(v417);
                            v417 = sub_46EF4360ED20(a1, 14322, v400);
                        }
                        v56 = env;
                        if (Object.class == 0) {
                            // goto LABEL_278;
                        }
                        v57 = NativeSupport.raw(a1, 2, Object.class, 0);
                        if (Long.class == 0) {
                            // goto LABEL_199;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_199;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_199;
                        }
                        v63 = Long.valueOf();
                        v57[0] = v63;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_361;
                        }
                        v64 = Long.valueOf();
                        v57[1] = v64;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_361;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_199;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_199;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_199;
                        }
                        v68 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_361;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_361;
                        }
                        if (((int)(NativeSupport.raw(14324, v417))) != 0) {
                            // goto LABEL_105;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_361;
                        }
                        if (lookup == 0) {
                            // goto LABEL_361;
                        }
                        v70 = Object.lookup();
                        // goto LABEL_361;
                        v72 = env;
                        if (Class.class == 0) {
                            // goto LABEL_393;
                        }
                        v73 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v72 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_393;
                        }
                        NativeSupport.raw(a1, v73, 0, MethodHandles.Lookup.class);
                        v72 = env;
                        if (String.class == 0) {
                            // goto LABEL_393;
                        }
                        NativeSupport.raw(a1, v73, 1, String.class);
                        v72 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_393;
                        }
                        NativeSupport.raw(a1, v73, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_361;
                        }
                        v79 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_361;
                        }
                        // goto LABEL_361;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_361;
                        }
                        v81 = env;
                        v405 = NativeSupport.raw(a1, aBxes);
                        v423 = v70.findStatic();
                        // goto LABEL_361;
                        v72 = env;
                        if (Class.class == 0) {
                            // goto LABEL_393;
                        }
                        v85 = NativeSupport.raw(a1, 3, Class.class, 0, v405, v79, MethodHandles.Lookup.class);
                        v72 = env;
                        if (Object.class == 0) {
                            // goto LABEL_393;
                        }
                        NativeSupport.raw(a1, v85, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_361;
                        }
                        v90 = env;
                        v92 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v85[1] = v92;
                        v85[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_361;
                        }
                        v95 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_361;
                        }
                        v72 = env;
                        if (Object.class == 0) {
                            // goto LABEL_393;
                        }
                        v97 = NativeSupport.raw(a1, 3, Object.class, 0, v85);
                        v97[0] = v70;
                        v97[1] = "\u00c5";
                        v97[2] = v95;
                        // label LABEL_361:
                        v368 = NativeSupport.exceptionOccurred();
                        // label LABEL_362:
                        v183 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_403;
                        }
                        if ((NativeSupport.raw(a1, v368, Pl.class)) == 0) {
                            // goto LABEL_404;
                        }
                        // label LABEL_277:
                        // goto LABEL_203;
                        v103 = NewGlobalRef(v417);
                        v417 = sub_46EF4360ED20(a1, 14324, v103);
                        // label LABEL_105:
                        v56 = env;
                        if (Object.class == 0) {
                            // goto LABEL_278;
                        }
                        v105 = NativeSupport.raw(a1, 3, Object.class, 0, v57);
                        v105[0] = v68;
                        if (Long.class == 0) {
                            // goto LABEL_199;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_199;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_199;
                        }
                        v111 = Long.valueOf();
                        v105[1] = v111;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_361;
                        }
                        v112 = Long.valueOf();
                        v105[2] = v112;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_361;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_199;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_199;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_199;
                        }
                        v116 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_361;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_361;
                        }
                        if (((int)(NativeSupport.raw(14325, v417))) != 0) {
                            // label LABEL_145:
                            v56 = env;
                            v154 = NativeSupport.raw(a1, 4, Object.class, 0, v105);
                            v154[0] = v116;
                            v154[1] = arg0[0];
                            if (Long.class == 0) {
                                // goto LABEL_199;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_199;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_199;
                            }
                            v160 = Long.valueOf();
                            v154[2] = v160;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_199;
                            }
                            v161 = Long.valueOf();
                            v154[3] = v161;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_199;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_199;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_199;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_199;
                            }
                            v165 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_199;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_199;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_199;
                            }
                            // goto LABEL_199;
                            if (Long.class == 0) {
                                // goto LABEL_199;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_199;
                            }
                            v56 = env;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_199;
                            }
                            v170 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] v425 ^ 0x19FDA5F6597A[0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_199;
                            }
                            if (arg0[0] != 0) {
                                arg0[0][0] = /*value unresolved*/ null;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_199;
                                }
                                if (uS.class == 0) {
                                    // goto LABEL_199;
                                }
                                if (self.Y == 0) {
                                    // goto LABEL_199;
                                }
                                v421 = self.Y(arg0[0]);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_199;
                                }
                                if (pH.class == 0) {
                                    // goto LABEL_199;
                                }
                                if (self.y == 0) {
                                    // goto LABEL_199;
                                }
                                if (v368 != 0) {
                                    v368.y(arg0[0]);
                                    return;
                                    // goto LABEL_199;
                                }
                            }
                            // label LABEL_313:
                            v324 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_199;
                            // goto LABEL_365;
                            // label LABEL_278:
                            v200 = NativeSupport.raw(a1);
                            // goto LABEL_200;
                        }
                        if (lookup == 0) {
                            // goto LABEL_361;
                        }
                        v118 = Object.lookup();
                        // goto LABEL_361;
                        v72 = env;
                        if (Class.class == 0) {
                            // goto LABEL_393;
                        }
                        v120 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v72 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_393;
                        }
                        NativeSupport.raw(a1, v120, 0, MethodHandles.Lookup.class);
                        v72 = env;
                        if (String.class == 0) {
                            // goto LABEL_393;
                        }
                        NativeSupport.raw(a1, v120, 1, String.class);
                        v72 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_393;
                        }
                        NativeSupport.raw(a1, v120, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_361;
                        }
                        v126 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_361;
                        }
                        // goto LABEL_361;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_361;
                        }
                        v128 = env;
                        if (self.findStatic == 0) {
                            v401 = NativeSupport.raw(a1);
                            // goto LABEL_400;
                        }
                        v407 = NativeSupport.raw(a1, aBxes);
                        v423 = v118.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_361;
                        }
                        v132 = env;
                        v401 = NativeSupport.raw(a1);
                        // goto LABEL_400;
                        NativeSupport.raw(a1, v133, 0, v134);
                        v133[1] = v134;
                        v139 = env;
                        v141 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v133[2] = v141;
                        v133[3] = Long.TYPE;
                        v144 = MethodType.methodType();
                        v72 = env;
                        v146 = NativeSupport.raw(a1, 3, Object.class, 0, v133);
                        v146[0] = v118;
                        v146[1] = "\u00c5";
                        v146[2] = v144;
                        v417 = InternalUtil.invokeMethodHandle();
                        v417 = InternalUtil.spreadOf();
                        v152 = NewGlobalRef(v417);
                        v417 = sub_46EF4360ED20(a1, 14325, v152);
                        // goto LABEL_145;
                        // goto LABEL_361;
                        // label LABEL_393:
                        v368 = NativeSupport.raw(a1);
                        // goto LABEL_362;
                        // goto LABEL_361;
                        v401 = NativeSupport.raw(a1);
                        // label LABEL_400:
                        v183 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_403;
                        }
                        if ((NativeSupport.raw(a1, v401, Pl.class)) == 0) {
                            // goto LABEL_404;
                        }
                        // goto LABEL_277;
                        v401 = NativeSupport.exceptionOccurred();
                        // goto LABEL_400;
                        // label LABEL_199:
                        v200 = NativeSupport.exceptionOccurred();
                        // goto LABEL_200;
                        // label LABEL_397:
                        v368 = NativeSupport.raw(a1);
                        // goto LABEL_362;
                        // label LABEL_396:
                        v368 = NativeSupport.raw(a1);
                        // goto LABEL_362;
                        // goto LABEL_273;
                        // goto LABEL_279;
                        // label LABEL_273:
                        v280 = NativeSupport.exceptionOccurred();
                        // goto LABEL_274;
                        // label LABEL_279:
                        v284 = NativeSupport.exceptionOccurred();
                        // label LABEL_282:
                        v286 = env;
                        if (Pl.class == 0) {
                            NativeSupport.raw(a1);
                            // goto LABEL_287;
                        }
                        if ((NativeSupport.raw(a1, v284, Pl.class)) == 0) {
                            if ((v284 instanceof Pl) != 0) {
                                // goto LABEL_202;
                            }
                            // goto LABEL_404;
                        }
                        // label LABEL_182:
                        if (((int)(NativeSupport.raw(14319, v417))) != 0) {
                            // label LABEL_183:
                            v185 = env;
                            if (Object.class == 0) {
                                v181 = NativeSupport.raw(a1);
                                v183 = env;
                                if ((NativeSupport.raw(a1, v181, Pl.class)) != 0) {
                                    // goto LABEL_202;
                                }
                                // goto LABEL_404;
                                // label LABEL_403:
                                NativeSupport.raw(a1);
                                // goto LABEL_404;
                            }
                            v186 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v186[0] = v284;
                            if (Long.class == 0) {
                                // goto LABEL_199;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_199;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_199;
                            }
                            v192 = Long.valueOf();
                            v186[1] = v192;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_199;
                            }
                            v193 = Long.valueOf();
                            v186[2] = v193;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_199;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_199;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_199;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_199;
                            }
                            v197 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_199;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_199;
                            }
                            if (v197 == 0) {
                                // goto LABEL_313;
                            }
                            Throw();
                            // goto LABEL_199;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_199;
                        }
                        if (lookup == 0) {
                            // goto LABEL_199;
                        }
                        v199 = Object.lookup();
                        // goto LABEL_199;
                        v56 = env;
                        if (Class.class == 0) {
                            // goto LABEL_278;
                        }
                        v250 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v56 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_278;
                        }
                        NativeSupport.raw(a1, v250, 0, MethodHandles.Lookup.class);
                        v56 = env;
                        if (String.class == 0) {
                            // goto LABEL_278;
                        }
                        NativeSupport.raw(a1, v250, 1, String.class);
                        v56 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_278;
                        }
                        NativeSupport.raw(a1, v250, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_199;
                        }
                        v257 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_199;
                        }
                        // goto LABEL_199;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_199;
                        }
                        v259 = env;
                        if (self.findStatic == 0) {
                            v200 = NativeSupport.raw(a1);
                            // goto LABEL_200;
                        }
                        v410 = NativeSupport.raw(a1, aBxes);
                        v199.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_199;
                        }
                        v265 = env;
                        v266 = NativeSupport.raw(a1, 3, Class.class, 0, v410, v257, MethodHandles.Lookup.class);
                        v265 = env;
                        NativeSupport.raw(a1, v266, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_269;
                        }
                        v271 = env;
                        if (Long.TYPE == 0) {
                            v277 = NativeSupport.raw(a1);
                            // goto LABEL_355;
                        }
                        v273 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v266[1] = v273;
                        v266[2] = Long.TYPE;
                        // label LABEL_269:
                        // label LABEL_355:
                        if ((v277 instanceof Pl) == 0) {
                            Throw(v277);
                            return;
                        }
                        // goto LABEL_203;
                        v265 = env;
                        v358 = NativeSupport.raw(a1, 3, Object.class, 0, v266);
                        v358[0] = v199;
                        v358[1] = "a";
                        v358[2] = v276;
                        v417 = InternalUtil.invokeMethodHandle();
                        v417 = InternalUtil.spreadOf();
                        v364 = NewGlobalRef(v417);
                        v417 = sub_46EF4360ED20(a1, 14319, v364);
                        // goto LABEL_183;
                        // goto LABEL_269;
                        v277 = NativeSupport.raw(a1);
                        // goto LABEL_355;
                        v181 = NativeSupport.exceptionOccurred();
                        // label LABEL_287:
                        // goto LABEL_404;
                        // label LABEL_281:
                        v284 = NativeSupport.raw(a1);
                        // goto LABEL_282;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_273;
                    }
                    if (lookup == 0) {
                        // goto LABEL_273;
                    }
                    v326 = Object.lookup();
                    // goto LABEL_273;
                    v289 = env;
                    if (Class.class == 0) {
                        // goto LABEL_344;
                    }
                    v328 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v289 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_344;
                    }
                    NativeSupport.raw(a1, v328, 0, MethodHandles.Lookup.class);
                    v289 = env;
                    if (String.class == 0) {
                        // goto LABEL_344;
                    }
                    NativeSupport.raw(a1, v328, 1, String.class);
                    v289 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_344;
                    }
                    NativeSupport.raw(a1, v328, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_273;
                    }
                    v334 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_273;
                    }
                    // goto LABEL_273;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_273;
                    }
                    v301 = env;
                    v413 = NativeSupport.raw(a1, aBxes);
                    v326.findStatic();
                    // goto LABEL_273;
                    v289 = env;
                    v339 = NativeSupport.raw(a1, 3, Class.class, 0, v413, v334, MethodHandles.Lookup.class, v417);
                    v289 = env;
                    NativeSupport.raw(a1, v339, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_273;
                    }
                    v308 = env;
                    v344 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v339[1] = v344;
                    v339[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_273;
                    }
                    v348 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_273;
                    }
                    v289 = env;
                    v350 = NativeSupport.raw(a1, 3, Object.class, 0, v339);
                    v350[0] = v326;
                    v350[1] = "\u00c5";
                    v350[2] = v348;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_273;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_273;
                    }
                    v417 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_273;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_273;
                    }
                    v417 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_273;
                    }
                    v356 = NewGlobalRef(v417);
                    v417 = sub_46EF4360ED20(a1, 14318, v356);
                    // goto LABEL_48;
                    // goto LABEL_344;
                    // goto LABEL_358;
                    // goto LABEL_344;
                    // label LABEL_345:
                    v280 = NativeSupport.raw(a1);
                    // goto LABEL_274;
                } else {
                    v179 = env;
                    if (NullPointerException.class == 0) {
                        v180 = NativeSupport.raw(a1);
                        // goto LABEL_180;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                v180 = NativeSupport.exceptionOccurred();
                // label LABEL_180:
                v183 = env;
                if (Pl.class == 0) {
                    // goto LABEL_403;
                }
                if ((NativeSupport.raw(a1, v180, Pl.class)) == 0) {
                    // goto LABEL_404;
                }
                // goto LABEL_182;
            }
        }
        // label LABEL_215:
        // label LABEL_216:
    }

    // native EA: 0x46ef418a2b30  (([Ljava/lang/Object;)La/i9;)
    // lift confidence: low
    private i9 Y(Object[] arg0) {
            byte v11;
            long v18;
            long v23;
            long v24;
            long v28;
            byte v30;
            long v32;
            long v33;
            long v40;
            long v46;
            long v47;
            long v52;
            long v54;
            long v57;
            long v62;
            long v69;
            long v75;
            long v78;
            long v80;
            long v86;
            long v88;
            long v91;
            long v94;
            long v95;
            long v101;
            long v102;
            long v106;
            long v108;
            long v109;
            long v111;
            byte v115;
            long v117;
            long v119;
            long v122;
            long v126;
            long v128;
            long v133;
            long v134;
            long v139;
            long v141;
            long v145;
            long v146;
            long v148;
            long v150;
            long v156;
            long v157;
            long v161;
            long v162;
            long v167;
            long v169;
            long v176;
            long v181;
            long v184;
            long v192;
            long v194;
            long v200;
            long v202;
            long v204;
            long v210;
            long v215;
            long v218;
            long v224;
            long v228;
            long v230;
            long v236;
            long v238;
            long v240;
            long v246;
            long v249;
            long v257;
            long v259;

        if (arg0 == 0) {
            // goto LABEL_141;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_142;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // label LABEL_49:
            // goto LABEL_142;
        }
        if (arg0[1] == 0) {
            // goto LABEL_141;
        }
        arg0[1].longValue();
        if (((int)(NativeSupport.raw(14332, v257))) == 0) {
            v52 = Object.lookup();
            return null;
            v54 = new Class[3];
            v57 = env;
            NativeSupport.raw(a1, v54, 0, MethodHandles.Lookup.class);
            v54[1] = String.class;
            v54[2] = MethodType.class;
            v62 = MethodType.methodType();
            v52.findStatic();
            v69 = new Class[2];
            v75 = GetStaticObjectField(Long.class);
            v69[0] = v75;
            v69[1] = Long.TYPE;
            v78 = MethodType.methodType();
            v80 = new Object[3];
            v80[0] = v52;
            v80[1] = "a";
            v80[2] = v78;
            v257 = InternalUtil.invokeMethodHandle();
            v257 = InternalUtil.spreadOf();
            v86 = NewGlobalRef(v257);
            v257 = sub_46EF4360ED20(a1, 14332, v86);
        }
        v18 = new Object[2];
        v23 = Long.valueOf();
        v18[0] = v23;
        v24 = Long.valueOf();
        v18[1] = v24;
        v28 = InternalUtil.invokeSpread();
        v30 = v28.booleanValue();
        if (v30 != 0) {
            // goto LABEL_27;
            v32 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_80;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_27:
            v32 = env;
            v33 = NativeSupport.raw(a1, self, self.r);
            if (v33 == 0) {
                return null;
            }
            // goto LABEL_31;
            // goto LABEL_79;
            // label LABEL_80:
            v88 = NativeSupport.raw(a1);
            // label LABEL_81:
            v91 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_174;
            }
            if ((NativeSupport.raw(a1, v88, Pl.class)) == 0) {
                v111 = env;
                // label LABEL_100:
                v115 = NativeSupport.raw(a1, v88, Pl.class);
                // label LABEL_128:
                if (v115 != 0) {
                    if (((int)(NativeSupport.raw(14337, v257))) == 0) {
                        v167 = Object.lookup();
                        return null;
                        v169 = new Class[3];
                        v169[0] = MethodHandles.Lookup.class;
                        v169[1] = String.class;
                        v169[2] = MethodType.class;
                        v176 = MethodType.methodType();
                        return null;
                        v167.findStatic();
                        return null;
                        v181 = new Class[3];
                        v184 = env;
                        NativeSupport.raw(a1, v181, 0, Object.class);
                        v181[1] = Long.TYPE;
                        v181[2] = Long.TYPE;
                        v192 = MethodType.methodType();
                        v194 = new Object[3];
                        v194[0] = v167;
                        v194[1] = "a";
                        v194[2] = v192;
                        v257 = InternalUtil.invokeMethodHandle();
                        v257 = InternalUtil.spreadOf();
                        v200 = NewGlobalRef(v257);
                        v257 = sub_46EF4360ED20(a1, 14337, v200);
                    }
                    v150 = new Object[3];
                    v150[0] = v88;
                    v156 = Long.valueOf();
                    v150[1] = v156;
                    v157 = Long.valueOf();
                    v150[2] = v157;
                    v161 = InternalUtil.invokeSpread();
                    if (v161 != 0) {
                        // goto LABEL_140;
                    }
                    // label LABEL_141:
                    // label LABEL_142:
                    return null;
                }
                // label LABEL_174:
                v162 = env;
                // goto LABEL_175;
            }
            if (((int)(NativeSupport.raw(14334, v257))) != 0) {
                // goto LABEL_84;
            }
            if (Object.class == 0) {
                // goto LABEL_104;
            }
            if (lookup == 0) {
                // goto LABEL_104;
            }
            v117 = Object.lookup();
            // goto LABEL_104;
            v94 = env;
            if (Class.class == 0) {
                // goto LABEL_125;
            }
            v119 = NativeSupport.raw(a1, 3, Class.class, 0);
            v94 = env;
            // label LABEL_125:
            v109 = NativeSupport.raw(a1);
            // goto LABEL_126;
            NativeSupport.raw(a1, v119, 2, v122);
            if (methodType == 0) {
                // goto LABEL_104;
            }
            v126 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_104;
            }
            // goto LABEL_104;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_104;
            }
            v128 = env;
            if (self.findStatic == 0) {
                v109 = NativeSupport.raw(a1);
                // goto LABEL_126;
            }
            v249 = NativeSupport.raw(a1, aBxes);
            v117.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_104;
            }
            if (Pl.class == 0) {
                v161 = NativeSupport.exceptionOccurred();
                // label LABEL_140:
                v162 = env;
                // label LABEL_175:
                NativeSupport.raw(a1, v161);
                return null;
            }
            v133 = env;
            v134 = NativeSupport.raw(a1, 3, Class.class, 0, v249, v126, MethodHandles.Lookup.class, v257);
            v133 = env;
            NativeSupport.raw(a1, v134, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_124;
            }
            v139 = env;
            if (Long.TYPE == 0) {
                v146 = NativeSupport.raw(a1);
                // goto LABEL_222;
            }
            v141 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v134[1] = v141;
            v134[2] = Long.TYPE;
            // label LABEL_124:
            // label LABEL_222:
            v111 = env;
            // goto LABEL_100;
            v133 = env;
            v240 = NativeSupport.raw(a1, 3, Object.class, 0, v134);
            v240[0] = v117;
            v240[1] = "a";
            v240[2] = v145;
            v257 = InternalUtil.invokeMethodHandle();
            v257 = InternalUtil.spreadOf();
            v246 = NewGlobalRef(v257);
            v257 = sub_46EF4360ED20(a1, 14334, v246);
            // label LABEL_84:
            v94 = env;
            v95 = NativeSupport.raw(a1, 3, Object.class, 0);
            v95[0] = v146;
            v101 = Long.valueOf();
            v95[1] = v101;
            v102 = Long.valueOf();
            v95[2] = v102;
            v106 = InternalUtil.invokeSpread();
            v108 = env;
            if (NativeSupport.hasException()) {
                v109 = NativeSupport.raw(a1);
                // label LABEL_126:
                v148 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_174;
                }
                v115 = NativeSupport.raw(a1, v109, Pl.class);
                // goto LABEL_128;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v106 != 0) {
                    Throw(v106);
                } else {
                    v238 = env;
                    if (NullPointerException.class == 0) {
                        v109 = NativeSupport.raw(a1);
                        // goto LABEL_126;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            // label LABEL_104:
            v109 = NativeSupport.exceptionOccurred();
            // goto LABEL_126;
            // goto LABEL_125;
            // goto LABEL_124;
            v146 = NativeSupport.raw(a1);
            // goto LABEL_222;
            // label LABEL_79:
            v88 = NativeSupport.exceptionOccurred();
            // goto LABEL_81;
        }
        // label LABEL_31:
        if (self == 0) {
        }
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof wX) == 0) {
            // goto LABEL_49;
        }
        if (((int)(NativeSupport.raw(14339, v257))) == 0) {
            v202 = Object.lookup();
            return null;
            v204 = new Class[3];
            v204[0] = MethodHandles.Lookup.class;
            v204[1] = String.class;
            v204[2] = MethodType.class;
            v210 = MethodType.methodType();
            return null;
            v259 = v202.findStatic();
            return null;
            v215 = new Class[4];
            v215[0] = Object.class;
            v218 = env;
            NativeSupport.raw(a1, v215, 1, Object.class);
            v224 = GetStaticObjectField(Long.class);
            v215[2] = v224;
            v215[3] = Long.TYPE;
            v228 = MethodType.methodType();
            v230 = new Object[3];
            v230[0] = v202;
            v230[1] = "\u00c5";
            v230[2] = v228;
            v257 = InternalUtil.invokeMethodHandle();
            v257 = InternalUtil.spreadOf();
            v236 = NewGlobalRef(v257);
            v257 = sub_46EF4360ED20(a1, 14339, v236);
        }
        v40 = new Object[4];
        v40[0] = self.r;
        v40[1] = arg0[0];
        v46 = Long.valueOf();
        v40[2] = v46;
        v47 = Long.valueOf();
        v40[3] = v47;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef418a5480  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean R(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallObjectMethodA x11, CallStaticObjectMethodA x3, ExceptionCheck x260, ExceptionClear x2, ExceptionOccurred x4, GetArrayLength x2, GetObjectArrayElement x2, GetObjectField x1, GetStaticLongField x1, GetStaticObjectField x62, IsInstanceOf x3, NewGlobalRef x22, NewObjectArray x99, NewStringUTF x47, SetObjectArrayElement x294, Throw x1, ThrowNew x2
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef418b35e0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void w(Object[] arg0) {
            byte v13;
            long v20;
            long v29;
            long v41;
            long v42;
            long v43;

        v42 = 0;
        if (arg0 == 0) {
            // goto LABEL_10;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_10;
        }
        if ((arg0[0] instanceof wX) == 0) {
            // label LABEL_9:
            // label LABEL_10:
            return;
        }
        v42 = 1;
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        v13 = arg0[1] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_9;
        }
        if (arg0[1] == 0) {
            // goto LABEL_48;
        }
        v41 = arg0[1].longValue();
        v20 = uS.b ^ v41;
        v41 = (int)(((v20 ^ 0xDFC14E8E0AB) >> 32) >>> 32);
        v41 = (int)(v41 >>> 32);
        v42 = (((int)v20) ^ 0x14E8E0AB) >> 16;
        v43 = (__int16)(v20 ^ 0xE0AB);
        if (self == 0) {
            // goto LABEL_48;
        }
        self.z(v41);
        v43 = 2;
        if ((((int)v43) >= arg0.length) || (((int)v43) < 0)) {
        } else {
            v42 = arg0[v43];
            if ((v42 instanceof i9) != 0) {
                return;
                v29 = Long.valueOf(v20 ^ 0x74BEC9839C9D);
        // [invalid target] v20 ^ 0x74BEC9839C9D[0] = /*value unresolved*/ null;
                if (arg0[0] != 0) {
                    arg0[0][0] = /*value unresolved*/ null;
                    v43 = self.Y(arg0[0]);
                    if (self.U != 0) {
                        self.U.y(arg0[0]);
                        return;
                    }
                }
                // label LABEL_48:
                // goto LABEL_49;
            }
        }
        // label LABEL_49:
    }

    // native EA: 0x46ef418b3e40  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean M(Object[] arg0) {
            byte v7;
            long v20;
            long v22;
            long v27;
            long v28;
            long v32;
            long v35;
            long v40;
            long v41;
            long v45;
            long v47;
            long v52;
            long v53;
            long v57;
            long v59;
            long v64;
            long v65;
            long v70;
            long v72;
            long v79;
            long v87;
            long v95;
            long v97;
            long v103;
            long v105;
            long v107;
            long v114;
            long v119;
            long v125;
            long v128;
            long v130;
            long v134;
            long v136;
            long v138;
            long v145;
            long v150;
            long v153;
            long v161;
            long v163;
            long v167;
            long v169;
            long v171;
            long v177;
            long v182;
            long v192;
            long v194;
            long v198;
            long v201;
            long v203;
            long v205;
            long v212;
            long v217;
            long v225;
            long v227;
            long v231;
            long v233;
            long v238;
            long v239;
            long v242;
            long v244;
            long v246;
            long v253;
            long v258;
            long v267;
            long v269;
            long v273;
            long v275;
            long v280;
            long v281;
            long v285;
            int v289;
            long v291;
            long v292;
            long v302;
            long v303;
            long v309;
            long v310;
            long v317;
            long v319;
            long v326;
            long v330;
            long v338;
            long v340;
            long v346;
            long v348;
            long v353;
            long v354;
            long v358;
            long v360;
            long v362;
            long v369;
            long v373;
            long v382;
            long v384;
            long v388;
            long v390;
            long v395;
            long v396;
            long v400;
            long v408;
            long v410;
            long v417;
            long v425;
            long v434;
            long v436;
            long v442;
            long v444;
            long v449;
            long v450;
            long v456;
            long v457;
            long v460;
            long v463;
            long v465;
            long v466;
            long v469;
            long v473;
            long v475;
            long v481;
            long v482;
            long v487;
            long v489;
            long v492;
            long v494;
            long v500;
            long v501;
            long v505;
            long v507;
            long v514;
            long v516;
            long v522;
            long v523;
            long v528;
            long v530;
            long v533;
            long v535;
            long v541;
            long v542;
            long v544;
            long v550;
            long v551;
            long v555;
            long v556;
            long v560;
            long v562;
            long v569;
            long v574;
            long v583;
            long v585;
            long v591;
            long v593;
            long v598;
            long v599;
            long v603;
            long v604;
            long v606;
            long v608;
            long v614;
            long v615;
            long v619;
            long v621;
            long v623;
            long v625;
            long v641;
            long v643;
            long v649;
            Object[] v650 = new Object[5];
            long v651;
            long v652;
            long v654;
            long v655;

        if (arg0 == 0) {
            // goto LABEL_415;
        }
        if (arg0.length <= 0) {
            // goto LABEL_61;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_63:
            // goto LABEL_416;
        }
        if (arg0[0] == 0) {
            // goto LABEL_415;
        }
        if (arg0 == 0) {
            // goto LABEL_415;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // label LABEL_61:
            // goto LABEL_416;
        }
        if ((arg0[1] instanceof wX) == 0) {
            // label LABEL_64:
            // goto LABEL_63;
        }
        if ((((int)2) >= arg0.length) || (((int)2) < 0)) {
            // goto LABEL_61;
        }
        if ((arg0[2] instanceof lz) == 0) {
            // goto LABEL_64;
        }
        v20 = uS.b ^ (*(arg0 + 1));
        if (((int)(NativeSupport.raw(14352, v649))) == 0) {
            v70 = Object.lookup();
            return false;
            v72 = new Class[3];
            v72[0] = MethodHandles.Lookup.class;
            v72[1] = String.class;
            v72[2] = MethodType.class;
            v79 = MethodType.methodType();
            v70.findStatic();
            v87 = new Class[2];
            v87[0] = Long.TYPE;
            v87[1] = Long.TYPE;
            v95 = MethodType.methodType();
            v97 = new Object[3];
            v97[0] = v70;
            v97[1] = "a";
            v97[2] = v95;
            v649 = InternalUtil.invokeMethodHandle();
            v649 = InternalUtil.spreadOf();
            v103 = NewGlobalRef(v649);
            v649 = sub_46EF4360ED20(a1, 14352, v103);
        }
        v22 = new Object[2];
        v27 = Long.valueOf();
        v22[0] = v27;
        v28 = Long.valueOf();
        v22[1] = v28;
        v32 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(14354, v649))) == 0) {
            v105 = Object.lookup();
            return false;
            v107 = new Class[3];
            v107[0] = MethodHandles.Lookup.class;
            v107[1] = String.class;
            v107[2] = MethodType.class;
            v114 = MethodType.methodType();
            return false;
            v652 = v105.findStatic();
            return false;
            v119 = new Class[2];
            v125 = GetStaticObjectField(Long.class);
            v119[0] = v125;
            v119[1] = Long.TYPE;
            v128 = MethodType.methodType();
            v130 = new Object[3];
            v130[0] = v105;
            v130[1] = "A";
            v130[2] = v128;
            v649 = InternalUtil.invokeMethodHandle();
            v649 = InternalUtil.spreadOf();
            v134 = NewGlobalRef(v649);
            v649 = sub_46EF4360ED20(a1, 14354, v134);
        }
        v35 = new Object[2];
        v40 = Long.valueOf();
        v35[0] = v40;
        v41 = Long.valueOf();
        v35[1] = v41;
        v45 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(14357, v649))) == 0) {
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
            v153 = env;
            NativeSupport.raw(a1, v150, 0, Object.class);
            v150[1] = Long.TYPE;
            v150[2] = Long.TYPE;
            v161 = MethodType.methodType();
            v163 = new Object[3];
            v163[0] = v136;
            v163[1] = "\u00c5";
            v163[2] = v161;
            v649 = InternalUtil.invokeMethodHandle();
            v649 = InternalUtil.spreadOf();
            v167 = NewGlobalRef(v649);
            v649 = sub_46EF4360ED20(a1, 14357, v167);
        }
        v47 = new Object[3];
        v47[0] = v45;
        v52 = Long.valueOf();
        v47[1] = v52;
        v53 = Long.valueOf();
        v47[2] = v53;
        v57 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(14360, v649))) == 0) {
            v169 = Object.lookup();
            return false;
            v171 = new Class[3];
            v171[0] = MethodHandles.Lookup.class;
            v171[1] = String.class;
            v171[2] = MethodType.class;
            v177 = MethodType.methodType();
            return false;
            v652 = v169.findStatic();
            return false;
            v182 = new Class[4];
            v182[0] = Object.class;
            v182[1] = Object.class;
            v182[2] = Long.TYPE;
            v182[3] = Long.TYPE;
            v192 = MethodType.methodType();
            v194 = new Object[3];
            v194[0] = v169;
            v194[1] = "\u00c5";
            v194[2] = v192;
            v649 = InternalUtil.invokeMethodHandle();
            v649 = InternalUtil.spreadOf();
            v198 = NewGlobalRef(v649);
            v649 = sub_46EF4360ED20(a1, 14360, v198);
        }
        v59 = new Object[4];
        v59[0] = v57;
        v59[1] = *(arg0 + 1);
        v64 = Long.valueOf();
        v59[2] = v64;
        v65 = Long.valueOf();
        v59[3] = v65;
        v201 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(14364, v649))) == 0) {
            v203 = Object.lookup();
            return false;
            v205 = new Class[3];
            v205[0] = MethodHandles.Lookup.class;
            v205[1] = String.class;
            v205[2] = MethodType.class;
            v212 = MethodType.methodType();
            return false;
            v654 = v203.findStatic();
            return false;
            v217 = new Class[2];
            v217[0] = Long.TYPE;
            v217[1] = Long.TYPE;
            v225 = MethodType.methodType();
            v227 = new Object[3];
            v227[0] = v203;
            v227[1] = "A";
            v227[2] = v225;
            v649 = InternalUtil.invokeMethodHandle();
            v649 = InternalUtil.spreadOf();
            v231 = NewGlobalRef(v649);
            v649 = sub_46EF4360ED20(a1, 14364, v231);
        }
        v233 = new Object[2];
        v238 = Long.valueOf();
        v233[0] = v238;
        v239 = Long.valueOf();
        v233[1] = v239;
        v242 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(14367, v649))) == 0) {
            v244 = Object.lookup();
            return false;
            v246 = new Class[3];
            v246[0] = MethodHandles.Lookup.class;
            v246[1] = String.class;
            v246[2] = MethodType.class;
            v253 = MethodType.methodType();
            return false;
            v654 = v244.findStatic();
            return false;
            v258 = new Class[3];
            v258[0] = Object.class;
            v258[1] = Long.TYPE;
            v258[2] = Long.TYPE;
            v267 = MethodType.methodType();
            v269 = new Object[3];
            v269[0] = v244;
            v269[1] = "\u00c5";
            v269[2] = v267;
            v649 = InternalUtil.invokeMethodHandle();
            v649 = InternalUtil.spreadOf();
            v273 = NewGlobalRef(v649);
            v649 = sub_46EF4360ED20(a1, 14367, v273);
        }
        v275 = new Object[3];
        v275[0] = v242;
        v280 = Long.valueOf();
        v275[1] = v280;
        v281 = Long.valueOf();
        v275[2] = v281;
        v285 = InternalUtil.invokeSpread();
        v289 = gk.n(v201, v285);
        if (((int)((int)(v32.booleanValue()))) == 0) {
            return false;
        }
        if (v289 >= 0) {
            v291 = env;
            if (C01.class == 0) {
                v457 = NativeSupport.raw(a1);
                // goto LABEL_422;
            }
            v292 = NativeSupport.raw(a1, C01.class);
            if (v292 == 0) {
                // goto LABEL_421;
            }
            if (C01.class == 0) {
                // goto LABEL_421;
            }
            if (C01.class == 0) {
                // goto LABEL_421;
            }
            if (self. >= init>) {
                // goto LABEL_421;
            }
            if (v292 != 0) {
                super.<init>(v289);
                if (NativeSupport.hasException()) {
                    // goto LABEL_421;
                }
                if (Object.class == 0) {
                    // goto LABEL_421;
                }
                // goto LABEL_421;
                v651 = 1;
                if (v292 != 0) {
                    v292[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_421;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_421;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_421;
                    }
                    v302 = env;
                    if (Long.valueOf == 0) {
                        v457 = NativeSupport.raw(a1);
                        // goto LABEL_422;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_421;
                    }
                    v303 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
                    v292[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_421;
                    }
                    if (uS.class == 0) {
                        // goto LABEL_421;
                    }
                    if (self.w == 0) {
                        // goto LABEL_421;
                    }
                    if (((int)(self.w(v292))) == 0) {
                        return false;
                    }
                    // goto LABEL_275;
                    // goto LABEL_421;
                }
            }
            v456 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_421:
            v457 = NativeSupport.exceptionOccurred();
            // goto LABEL_422;
            v457 = NativeSupport.raw(a1);
            // label LABEL_422:
            v460 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // label LABEL_512:
                // goto LABEL_587;
            }
            if ((NativeSupport.raw(a1, v457, Pl.class)) == 0) {
                if ((v457 instanceof Pl) == 0) {
                    // goto LABEL_587;
                }
                // label LABEL_576:
                // goto LABEL_465;
            }
            if (((int)(NativeSupport.raw(14374, v649))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_573;
                }
                if (lookup == 0) {
                    // goto LABEL_573;
                }
                v463 = Object.lookup();
                // goto LABEL_573;
                v465 = env;
                if (Class.class == 0) {
                    // goto LABEL_509;
                }
                v466 = NativeSupport.raw(a1, 3, Class.class, 0);
                v465 = env;
                // label LABEL_509:
                v501 = NativeSupport.raw(a1);
                // goto LABEL_574;
                NativeSupport.raw(a1, v466, 2, v469);
                if (methodType == 0) {
                    // goto LABEL_573;
                }
                v473 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_573;
                }
                // goto LABEL_573;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_573;
                }
                v475 = env;
                if (self.findStatic == 0) {
                    v501 = NativeSupport.raw(a1);
                    // label LABEL_574:
                    v623 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_586;
                    }
                    if ((NativeSupport.raw(a1, v501, Pl.class)) == 0) {
                        // goto LABEL_587;
                    }
                    // goto LABEL_576;
                }
                v641 = NativeSupport.raw(a1, aBxes);
                v463.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_573:
                    v501 = NativeSupport.exceptionOccurred();
                    // goto LABEL_574;
                }
                if (Pl.class == 0) {
                    // goto LABEL_511;
                }
                v481 = env;
                if (Class.class == 0) {
                    // goto LABEL_457;
                }
                v482 = NativeSupport.raw(a1, 3, Class.class, 0, v641, v473, MethodHandles.Lookup.class);
                v481 = env;
                if (Object.class == 0) {
                    // goto LABEL_457;
                }
                NativeSupport.raw(a1, v482, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_453;
                }
                v487 = env;
                if (Long.TYPE == 0) {
                    v500 = NativeSupport.raw(a1);
                    // goto LABEL_463;
                }
                v489 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v482[1] = v489;
                v482[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_453;
                }
                v492 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_453;
                }
                v481 = env;
                if (Object.class == 0) {
                    // label LABEL_457:
                    v500 = NativeSupport.raw(a1);
                    // goto LABEL_463;
                }
                v494 = NativeSupport.raw(a1, 3, Object.class, 0, v482);
                v494[0] = v463;
                v494[1] = "a";
                v494[2] = v492;
                // label LABEL_453:
                v500 = NativeSupport.exceptionOccurred();
                // label LABEL_463:
                if ((v500 instanceof Pl) == 0) {
                    // goto LABEL_577;
                }
                // label LABEL_465:
                if (((int)(NativeSupport.raw(14377, v649))) != 0) {
                    // goto LABEL_557;
                }
                if (Object.class == 0) {
                    // goto LABEL_582;
                }
                if (lookup == 0) {
                    // goto LABEL_582;
                }
                v505 = Object.lookup();
                // goto LABEL_582;
                v309 = env;
                if (Class.class == 0) {
                    // goto LABEL_570;
                }
                v507 = NativeSupport.raw(a1, 3, Class.class, 0);
                v309 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_570;
                }
                NativeSupport.raw(a1, v507, 0, MethodHandles.Lookup.class);
                v309 = env;
                if (String.class == 0) {
                    // goto LABEL_570;
                }
                NativeSupport.raw(a1, v507, 1, String.class);
                v309 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_570;
                }
                NativeSupport.raw(a1, v507, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_582;
                }
                v514 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_582;
                }
                // goto LABEL_582;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_582;
                }
                v516 = env;
                if (self.findStatic == 0) {
                    v556 = NativeSupport.raw(a1);
                    // goto LABEL_583;
                }
                v643 = NativeSupport.raw(a1, aBxes);
                v505.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_582;
                }
                v522 = env;
                v523 = NativeSupport.raw(a1, 3, Class.class, 0, v643, v514, MethodHandles.Lookup.class);
                v522 = env;
                NativeSupport.raw(a1, v523, 0, Object.class);
                if (Long.class == 0) {
                    // label LABEL_493:
                    v541 = NativeSupport.exceptionOccurred();
                    // goto LABEL_514;
                }
                v528 = env;
                if (Long.TYPE == 0) {
                    v541 = NativeSupport.raw(a1);
                    // label LABEL_514:
                    if ((v541 instanceof Pl) != 0) {
                        // label LABEL_516:
                        if (((int)(NativeSupport.raw(14381, v649))) == 0) {
                            v560 = Object.lookup();
                            return false;
                            v562 = new Class[3];
                            v562[0] = MethodHandles.Lookup.class;
                            v562[1] = String.class;
                            v562[2] = MethodType.class;
                            v569 = MethodType.methodType();
                            return false;
                            v560.findStatic();
                            return false;
                            v574 = new Class[3];
                            v574[0] = Object.class;
                            v574[1] = Long.TYPE;
                            v574[2] = Long.TYPE;
                            v583 = MethodType.methodType();
                            v585 = new Object[3];
                            v585[0] = v560;
                            v585[1] = "a";
                            v585[2] = v583;
                            v649 = InternalUtil.invokeMethodHandle();
                            v649 = InternalUtil.spreadOf();
                            v591 = NewGlobalRef(v649);
                            v649 = sub_46EF4360ED20(a1, 14381, v591);
                        }
                        v593 = new Object[3];
                        v593[0] = v541;
                        v598 = Long.valueOf();
                        v593[1] = v598;
                        v599 = Long.valueOf();
                        v593[2] = v599;
                        v603 = InternalUtil.invokeSpread();
                        if (v603 == 0) {
                            // label LABEL_417:
                            return false;
                        }
                        v604 = env;
                        // label LABEL_588:
                        NativeSupport.raw(a1);
                        return false;
                    }
                    // label LABEL_577:
                    v604 = env;
                    // goto LABEL_588;
                }
                v530 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v523[1] = v530;
                v523[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_493;
                }
                v533 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_493;
                }
                v522 = env;
                v535 = NativeSupport.raw(a1, 3, Object.class, 0, v523);
                v535[0] = v505;
                v535[1] = "a";
                v535[2] = v533;
                if (InternalUtil.class == 0) {
                    // goto LABEL_493;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_493;
                }
                v649 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_493;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_493;
                }
                v649 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_493;
                }
                v606 = NewGlobalRef(v649);
                v649 = sub_46EF4360ED20(a1, 14377, v606);
                // label LABEL_557:
                v309 = env;
                if (Object.class == 0) {
                    // goto LABEL_570;
                }
                v608 = NativeSupport.raw(a1, 3, Object.class, 0);
                v608[0] = v603;
                if (Long.class == 0) {
                    // goto LABEL_582;
                }
                if (Long.class == 0) {
                    // goto LABEL_582;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_582;
                }
                v614 = Long.valueOf();
                v608[1] = v614;
                if (NativeSupport.hasException()) {
                    // goto LABEL_582;
                }
                v615 = Long.valueOf();
                v608[2] = v615;
                if (NativeSupport.hasException()) {
                    // goto LABEL_582;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_582;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_582;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_582;
                }
                v619 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_582;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_582;
                }
                if (v619 != 0) {
                    Throw();
                    // goto LABEL_582;
                }
                // goto LABEL_580;
                v541 = NativeSupport.raw(a1);
                // goto LABEL_514;
                // label LABEL_511:
                NativeSupport.exceptionOccurred();
                // goto LABEL_512;
                v542 = NewGlobalRef(v649);
                v649 = sub_46EF4360ED20(a1, 14374, v542);
            }
            v465 = env;
            v544 = NativeSupport.raw(a1, 3, Object.class, 0);
            v544[0] = v619;
            v550 = Long.valueOf();
            v544[1] = v550;
            v551 = Long.valueOf();
            v544[2] = v551;
            v555 = InternalUtil.invokeSpread();
            if (v555 != 0) {
                Throw();
            } else {
                v621 = env;
                if (NullPointerException.class == 0) {
                    v501 = NativeSupport.raw(a1);
                    // goto LABEL_574;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_573;
            // goto LABEL_509;
        }
        // label LABEL_275:
        if (Object.class == 0) {
            // goto LABEL_582;
        }
        // goto LABEL_582;
        if (Long.class == 0) {
            // goto LABEL_582;
        }
        if (Long.class == 0) {
            // goto LABEL_582;
        }
        v309 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_570;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_582;
        }
        v310 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
        // [invalid target] v20 ^ 0x6F15009C6B9D[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_582;
        }
        if (arg0[2] == 0) {
            // label LABEL_580:
            v625 = env;
            if (NullPointerException.class == 0) {
                v556 = NativeSupport.raw(a1);
                // label LABEL_583:
                v623 = env;
                if ((NativeSupport.raw(a1, v556, Pl.class)) != 0) {
                    // goto LABEL_516;
                }
                // label LABEL_587:
                v604 = env;
                // goto LABEL_588;
                // label LABEL_586:
                NativeSupport.raw(a1);
                // goto LABEL_587;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_582:
            v556 = NativeSupport.exceptionOccurred();
            // goto LABEL_583;
        }
        arg0[2][0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_582;
        }
        if (uS.class == 0) {
            // goto LABEL_582;
        }
        if (uS.class == 0) {
            // goto LABEL_582;
        }
        v309 = env;
        if (uS.d == 0) {
            // label LABEL_570:
            v556 = NativeSupport.raw(a1);
            // goto LABEL_583;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_582;
        }
        if (((int)(NativeSupport.raw(a1, uS.class, uS.d, stack))) == 0) {
            return false;
        }
        if (((int)(NativeSupport.raw(14386, v649))) == 0) {
            v317 = Object.lookup();
            return false;
            v319 = new Class[3];
            v319[0] = MethodHandles.Lookup.class;
            v319[1] = String.class;
            v319[2] = MethodType.class;
            v326 = MethodType.methodType();
            return false;
            v652 = v317.findStatic();
            return false;
            v330 = new Class[2];
            v330[0] = Long.TYPE;
            v330[1] = Long.TYPE;
            v338 = MethodType.methodType();
            v340 = new Object[3];
            v340[0] = v317;
            v340[1] = "a";
            v340[2] = v338;
            v649 = InternalUtil.invokeMethodHandle();
            v649 = InternalUtil.spreadOf();
            v346 = NewGlobalRef(v649);
            v649 = sub_46EF4360ED20(a1, 14386, v346);
        }
        v348 = new Object[2];
        v353 = Long.valueOf();
        v348[0] = v353;
        v354 = Long.valueOf();
        v348[1] = v354;
        v358 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(14387, v649))) == 0) {
            v360 = Object.lookup();
            return false;
            v362 = new Class[3];
            v362[0] = MethodHandles.Lookup.class;
            v362[1] = String.class;
            v362[2] = MethodType.class;
            v369 = MethodType.methodType();
            return false;
            v655 = v360.findStatic();
            return false;
            v373 = new Class[3];
            v373[0] = Object.class;
            v373[1] = Long.TYPE;
            v373[2] = Long.TYPE;
            v382 = MethodType.methodType();
            v384 = new Object[3];
            v384[0] = v360;
            v384[1] = "\u00c5";
            v384[2] = v382;
            v649 = InternalUtil.invokeMethodHandle();
            v649 = InternalUtil.spreadOf();
            v388 = NewGlobalRef(v649);
            v649 = sub_46EF4360ED20(a1, 14387, v388);
        }
        v390 = new Object[3];
        v390[0] = arg0[2];
        v395 = Long.valueOf();
        v390[1] = v395;
        v396 = Long.valueOf();
        v390[2] = v396;
        v400 = InternalUtil.invokeSpread();
        if (v358 == 0) {
            // goto LABEL_415;
        }
        if (((int)(NativeSupport.raw(14390, v649))) == 0) {
            v408 = Object.lookup();
            return false;
            v410 = new Class[3];
            v410[0] = MethodHandles.Lookup.class;
            v410[1] = String.class;
            v410[2] = MethodType.class;
            v417 = MethodType.methodType();
            return false;
            v408.findStatic();
            v425 = new Class[3];
            v425[0] = Object.class;
            v425[1] = Long.TYPE;
            v425[2] = Long.TYPE;
            v434 = MethodType.methodType();
            v436 = new Object[3];
            v436[0] = v408;
            v436[1] = "\u00c5";
            v436[2] = v434;
            v649 = InternalUtil.invokeMethodHandle();
            v649 = InternalUtil.spreadOf();
            v442 = NewGlobalRef(v649);
            v649 = sub_46EF4360ED20(a1, 14390, v442);
        }
        v444 = new Object[3];
        v444[0] = self.o;
        v449 = Long.valueOf();
        v444[1] = v449;
        v450 = Long.valueOf();
        v444[2] = v450;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef418bb460  (()La/Aj;)
    // lift confidence: high
    public Aj A() {
            return self.J;
    }

    // native EA: 0x46ef418bb560  (()La/bZ;)
    // lift confidence: high
    public bZ m() {
            return self.G;
    }

    // native EA: 0x46ef418bb660  (()La/ri;)
    // lift confidence: high
    public ri z() {
            return self.d;
    }

    // native EA: 0x46ef418bb760  (()La/ri;)
    // lift confidence: high
    public ri V() {
            return self.a;
    }

    // native EA: 0x46ef418bb860  (()La/bN;)
    // lift confidence: high
    public bN f() {
            return self.v;
    }

    // native EA: 0x46ef418bb960  (()La/AV;)
    // lift confidence: high
    public AV l() {
            return self.c;
    }

    // native EA: 0x46ef418bba60  (()La/aZ;)
    // lift confidence: high
    public aZ S() {
            return self.o;
    }

    // native EA: 0x46ef418bbb60  (()La/NL;)
    // lift confidence: high
    public NL Q() {
            return self.z;
    }

    // native EA: 0x46ef418bbc60  (()La/ov;)
    // lift confidence: high
    public ov y() {
            return self.j;
    }

    // native EA: 0x46ef418bbd60  (()La/t4;)
    // lift confidence: high
    public t4 I() {
            return self.u;
    }

    // native EA: 0x46ef418bbe60  (()La/C0h;)
    // lift confidence: high
    public C0h b() {
            return self.q;
    }

    // native EA: 0x46ef418bbf60  (()La/OC;)
    // lift confidence: high
    public OC K() {
            return self.s;
    }

    // native EA: 0x46ef418bc060  (()La/lb;)
    // lift confidence: high
    public lb E() {
            return self.w;
    }

    // native EA: 0x46ef418bc160  (()La/pH;)
    // lift confidence: high
    public pH M() {
            return self.U;
    }

    // native EA: 0x46ef418bc260  (()La/C0K;)
    // lift confidence: high
    public C0K R() {
            return self.k;
    }

    // native EA: 0x46ef418bc360  (()La/tt;)
    // lift confidence: high
    public tt p() {
            return self.r;
    }

    // native EA: 0x46ef418bc460  (()I)
    // lift confidence: high
    public int s() {
            return self.S;
    }

    // native EA: 0x46ef418bc560  ((La/wX;JLa/i9;)V)
    // lift confidence: low
    private void lambda$mine$2(wX arg0, long arg1, i9 arg2) {
            long v18;
            long v26;

        v26 = 2;
        if (arg2 == 0) {
            // goto LABEL_19;
        }
        arg2[0] = /*value unresolved*/ null;
        v18 = Long.valueOf((arg1 ^ uS.b) ^ 0x5EA9F4B91743);
        // [invalid target] (arg1 ^ uS.b) ^ 0x5EA9F4B91743[0] = /*value unresolved*/ null;
        arg0[0] = /*value unresolved*/ null;
        self.w(arg0);
        return;
        // goto LABEL_19;
    }

    // native EA: 0x46ef418bc900  ((ILa/wX;La/lz;I)Z)
    // lift confidence: low
    private boolean lambda$mine$1(int arg0, wX arg1, lz arg2, int arg3) {
            long v12;
            long v14;
            long v19;
            long v20;
            long v24;
            long v35;
            long v36;
            long v39;
            long v42;
            long v50;
            long v58;
            long v64;
            long v67;
            long v69;
            long v75;
            long v77;
            long v78;
            long v81;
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
            long v115;
            long v116;
            long v121;
            long v123;
            long v126;
            long v127;
            long v129;
            long v131;
            long v137;
            long v138;
            long v142;
            long v144;
            long v145;
            long v151;
            long v152;
            long v156;
            long v158;
            long v160;
            long v167;
            long v169;
            long v173;
            long v179;
            long v181;
            long v184;
            long v186;
            long v192;
            long v194;
            long v200;
            long v201;
            long v205;
            long v207;
            long v209;
            long v212;
            long v216;
            long v224;
            long v230;
            long v233;
            long v235;
            long v241;
            long v243;
            long v249;
            long v250;
            long v254;
            long v259;
            long v264;
            long v265;
            long v269;
            long v270;
            long v273;
            long v275;
            long v282;
            long v287;
            long v296;
            long v298;
            long v304;
            long v307;
            long v308;
            long v312;
            long v318;
            long v322;
            long v329;
            long v334;
            long v339;
            long v342;
            long v344;
            long v350;
            long v352;
            long v354;
            long v361;
            long v366;
            long v372;
            long v375;
            long v377;
            long v383;
            long v384;
            long v388;
            long v391;
            long v392;
            long v396;
            long v397;
            Object[] v398 = new Object[5];
            long v399;
            long v401;

        v397 = arg3 | (((long)arg0) << 32);
        v12 = v397 ^ uS.b;
        if (((int)(NativeSupport.raw(14380, v396))) == 0) {
            v39 = Object.lookup();
            v42 = new Class[3];
            v42[0] = MethodHandles.Lookup.class;
            v42[1] = String.class;
            v42[2] = MethodType.class;
            v50 = MethodType.methodType();
            v39.findStatic();
            v58 = new Class[2];
            v64 = GetStaticObjectField(Long.class);
            v58[0] = v64;
            v58[1] = Long.TYPE;
            v67 = MethodType.methodType();
            v69 = new Object[3];
            v69[0] = v39;
            v69[1] = "a";
            v69[2] = v67;
            v396 = InternalUtil.invokeMethodHandle();
            v396 = InternalUtil.spreadOf();
            v75 = NewGlobalRef(v396);
            v396 = sub_46EF4360ED20(a1, 14380, v75);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        v397 = (int)(v24.booleanValue());
        if (Object.class == 0) {
            // goto LABEL_63;
        }
        // goto LABEL_63;
        v399 = 2;
        arg2[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // label LABEL_63:
            v78 = NativeSupport.exceptionOccurred();
            // goto LABEL_64;
        }
        arg1[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_63;
        }
        if (Long.class == 0) {
            // goto LABEL_63;
        }
        if (Long.class == 0) {
            // goto LABEL_63;
        }
        v35 = env;
        if (Long.valueOf == 0) {
            v78 = NativeSupport.raw(a1);
            // goto LABEL_64;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_63;
        }
        v36 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] v12 ^ 0x3D5AC3B694F0[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_63;
        }
        if (uS.class == 0) {
            // goto LABEL_63;
        }
        if (self.M == 0) {
            // goto LABEL_63;
        }
        v397 = self.M(v12 ^ 0x3D5AC3B694F0);
        if ((v397 != 0) || (((int)v397) == 0)) {
            return false;
        }
        if (((int)(NativeSupport.raw(14389, v396))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_268;
            }
            if (lookup == 0) {
                // goto LABEL_268;
            }
            v307 = Object.lookup();
            // goto LABEL_268;
            v144 = env;
            if (Class.class == 0) {
                // goto LABEL_339;
            }
            v322 = NativeSupport.raw(a1, 3, Class.class, 0);
            v144 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_339;
            }
            NativeSupport.raw(a1, v322, 0, MethodHandles.Lookup.class);
            v144 = env;
            if (String.class == 0) {
                // goto LABEL_339;
            }
            NativeSupport.raw(a1, v322, 1, String.class);
            v144 = env;
            if (MethodType.class == 0) {
                // goto LABEL_339;
            }
            NativeSupport.raw(a1, v322, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_268;
            }
            v329 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            // goto LABEL_268;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_268;
            }
            v169 = env;
            if (self.findStatic == 0) {
                // goto LABEL_340;
            }
            v391 = NativeSupport.raw(a1, aBxes);
            v401 = v307.findStatic();
            // goto LABEL_268;
            v144 = env;
            if (Class.class == 0) {
                // goto LABEL_339;
            }
            v334 = NativeSupport.raw(a1, 2, Class.class, 0, v391, v329, MethodHandles.Lookup.class, v396);
            if (Long.class == 0) {
                // goto LABEL_268;
            }
            v179 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_341;
            }
            v339 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v334[0] = v339;
            v334[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_268;
            }
            v342 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            v144 = env;
            if (Object.class == 0) {
                // goto LABEL_339;
            }
            v344 = NativeSupport.raw(a1, 3, Object.class, 0, v334);
            v344[0] = v307;
            v344[1] = "A";
            v344[2] = v342;
            if (InternalUtil.class == 0) {
                // goto LABEL_268;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_268;
            }
            v396 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_268;
            }
            v396 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            v350 = NewGlobalRef(v396);
            v396 = sub_46EF4360ED20(a1, 14389, v350);
        }
        v83 = env;
        v131 = NativeSupport.raw(a1, 2, Object.class, 0);
        v137 = Long.valueOf();
        v131[0] = v137;
        if (NativeSupport.hasException()) {
            // goto LABEL_268;
        }
        v138 = Long.valueOf();
        v131[1] = v138;
        if (NativeSupport.hasException()) {
            // goto LABEL_268;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_268;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_268;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_268;
        }
        v142 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_268;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_268;
        }
        if (((int)(NativeSupport.raw(14392, v396))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_268;
            }
            if (lookup == 0) {
                // goto LABEL_268;
            }
            v352 = Object.lookup();
            // goto LABEL_268;
            v144 = env;
            if (Class.class == 0) {
                // goto LABEL_339;
            }
            v354 = NativeSupport.raw(a1, 3, Class.class, 0);
            v144 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_339;
            }
            NativeSupport.raw(a1, v354, 0, MethodHandles.Lookup.class);
            v144 = env;
            if (String.class == 0) {
                // goto LABEL_339;
            }
            NativeSupport.raw(a1, v354, 1, String.class);
            v144 = env;
            if (MethodType.class == 0) {
                // goto LABEL_339;
            }
            NativeSupport.raw(a1, v354, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_268;
            }
            v361 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            // goto LABEL_268;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_268;
            }
            v169 = env;
            if (self.findStatic == 0) {
                // goto LABEL_340;
            }
            v392 = NativeSupport.raw(a1, aBxes);
            v401 = v352.findStatic();
            // goto LABEL_268;
            v144 = env;
            if (Class.class == 0) {
                // goto LABEL_339;
            }
            v366 = NativeSupport.raw(a1, 3, Class.class, 0, v392, v361, MethodHandles.Lookup.class);
            v144 = env;
            if (Object.class == 0) {
                // goto LABEL_339;
            }
            NativeSupport.raw(a1, v366, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_268;
            }
            v179 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_341;
            }
            v372 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v366[1] = v372;
            v366[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_268;
            }
            v375 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            v144 = env;
            if (Object.class == 0) {
                // goto LABEL_339;
            }
            v377 = NativeSupport.raw(a1, 3, Object.class, 0, v366);
            v377[0] = v352;
            v377[1] = "\u00c5";
            v377[2] = v375;
            if (InternalUtil.class == 0) {
                // goto LABEL_268;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_268;
            }
            v396 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_268;
            }
            v396 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_268;
            }
            v383 = NewGlobalRef(v396);
            v396 = sub_46EF4360ED20(a1, 14392, v383);
        }
        v144 = env;
        if (Object.class == 0) {
            // goto LABEL_339;
        }
        v145 = NativeSupport.raw(a1, 3, Object.class, 0, v131);
        v145[0] = v142;
        if (Long.class == 0) {
            // goto LABEL_268;
        }
        if (Long.class == 0) {
            // goto LABEL_268;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_268;
        }
        v151 = Long.valueOf();
        v145[1] = v151;
        if (NativeSupport.hasException()) {
            // goto LABEL_268;
        }
        v152 = Long.valueOf();
        v145[2] = v152;
        if (NativeSupport.hasException()) {
            // goto LABEL_268;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_268;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_268;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_268;
        }
        v156 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_268;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_268;
        }
        if (((int)(NativeSupport.raw(14394, v396))) != 0) {
            // goto LABEL_162;
        }
        if (Object.class == 0) {
            // goto LABEL_268;
        }
        if (lookup == 0) {
            // goto LABEL_268;
        }
        v158 = Object.lookup();
        // goto LABEL_268;
        v144 = env;
        if (Class.class == 0) {
            // goto LABEL_339;
        }
        v160 = NativeSupport.raw(a1, 3, Class.class, 0);
        v144 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_339;
        }
        NativeSupport.raw(a1, v160, 0, MethodHandles.Lookup.class);
        v144 = env;
        if (String.class == 0) {
            // goto LABEL_339;
        }
        NativeSupport.raw(a1, v160, 1, String.class);
        v144 = env;
        if (MethodType.class == 0) {
            // goto LABEL_339;
        }
        NativeSupport.raw(a1, v160, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_268;
        }
        v167 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_268;
        }
        // goto LABEL_268;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_268;
        }
        v169 = env;
        if (self.findStatic == 0) {
            // goto LABEL_340;
        }
        v388 = NativeSupport.raw(a1, aBxes);
        v158.findStatic();
        // goto LABEL_268;
        v144 = env;
        if (Class.class == 0) {
            // goto LABEL_339;
        }
        v173 = NativeSupport.raw(a1, 4, Class.class, 0, v388, v167, MethodHandles.Lookup.class);
        v144 = env;
        if (Object.class == 0) {
            // goto LABEL_339;
        }
        NativeSupport.raw(a1, v173, 0, Object.class);
        v173[1] = Object.class;
        if (Long.class == 0) {
            // goto LABEL_268;
        }
        v179 = env;
        v181 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v173[2] = v181;
        v173[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_268;
        }
        v184 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_268;
        }
        v144 = env;
        if (Object.class == 0) {
            // goto LABEL_339;
        }
        v186 = NativeSupport.raw(a1, 3, Object.class, 0, v173);
        v186[0] = v158;
        v186[1] = "\u00c5";
        v186[2] = v184;
        if (InternalUtil.class == 0) {
            // goto LABEL_268;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_268;
        }
        v396 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_268;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_268;
        }
        v396 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_268;
        }
        v192 = NewGlobalRef(v396);
        v396 = sub_46EF4360ED20(a1, 14394, v192);
        // label LABEL_162:
        v144 = env;
        if (Object.class == 0) {
            // goto LABEL_339;
        }
        v194 = NativeSupport.raw(a1, 4, Object.class, 0, v145);
        v194[0] = v156;
        v194[1] = arg1;
        if (Long.class == 0) {
            // goto LABEL_268;
        }
        if (Long.class == 0) {
            // goto LABEL_268;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_268;
        }
        v200 = Long.valueOf();
        v194[2] = v200;
        if (NativeSupport.hasException()) {
            // goto LABEL_268;
        }
        v201 = Long.valueOf();
        v194[3] = v201;
        if (NativeSupport.hasException()) {
            // goto LABEL_268;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_268;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_268;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_268;
        }
        v205 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_268;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_268;
        }
        if (((int)(NativeSupport.raw(14398, v396))) != 0) {
            // goto LABEL_203;
        }
        // label LABEL_268:
        v308 = NativeSupport.exceptionOccurred();
        // goto LABEL_269;
        v144 = env;
        if (Class.class == 0) {
            // goto LABEL_339;
        }
        v209 = NativeSupport.raw(a1, 3, Class.class, 0);
        v144 = env;
        // label LABEL_339:
        v308 = NativeSupport.raw(a1);
        // goto LABEL_269;
        NativeSupport.raw(a1, v209, 2, v212);
        if (methodType == 0) {
            // goto LABEL_268;
        }
        v216 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_268;
        }
        // goto LABEL_268;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_268;
        }
        v169 = env;
        NativeSupport.raw(a1, aBxes);
        v207.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_268;
        }
        if (Boolean.class == 0) {
            // goto LABEL_268;
        }
        v179 = env;
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v144 = env;
        if (Class.class == 0) {
            // goto LABEL_339;
        }
        v224 = NativeSupport.raw(a1, 3, Class.class, 0);
        v144 = env;
        if (Object.class == 0) {
            // goto LABEL_339;
        }
        NativeSupport.raw(a1, v224, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_268;
        }
        v179 = env;
        v230 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v224[1] = v230;
        v224[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_268;
        }
        v233 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_268;
        }
        v144 = env;
        v235 = NativeSupport.raw(a1, 3, Object.class, 0, v224, v216);
        v235[0] = v207;
        v235[1] = "\u00c5";
        v235[2] = v233;
        v396 = InternalUtil.invokeMethodHandle();
        v396 = InternalUtil.spreadOf();
        v241 = NewGlobalRef(v396);
        v396 = sub_46EF4360ED20(a1, 14398, v241);
        // label LABEL_203:
        v144 = env;
        v243 = NativeSupport.raw(a1, 3, Object.class, 0, v194);
        v243[0] = v205;
        v249 = Long.valueOf();
        v243[1] = v249;
        v250 = Long.valueOf();
        v243[2] = v250;
        v254 = InternalUtil.invokeSpread();
        v397 = (int)(v254.booleanValue());
        return false;
        // goto LABEL_268;
        // goto LABEL_339;
        // goto LABEL_268;
        // goto LABEL_339;
        // goto LABEL_341;
        // label LABEL_340:
        v308 = NativeSupport.raw(a1);
        // goto LABEL_269;
        // label LABEL_341:
        v308 = NativeSupport.raw(a1);
        // label LABEL_269:
        v81 = env;
        if ((NativeSupport.raw(a1, v308, Pl.class)) != 0) {
            // goto LABEL_221;
        }
        // goto LABEL_273;
        // goto LABEL_272;
        // goto LABEL_83;
        // goto LABEL_217;
        // goto LABEL_63;
        v77 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_63;
        v78 = NativeSupport.raw(a1);
        // label LABEL_64:
        v81 = env;
        if (Pl.class == 0) {
            // goto LABEL_272;
        }
        if ((NativeSupport.raw(a1, v78, Pl.class)) == 0) {
            // goto LABEL_273;
        }
        if (((int)(NativeSupport.raw(14385, v396))) != 0) {
            // label LABEL_67:
            v83 = env;
            v84 = NativeSupport.raw(a1, 3, Object.class, 0);
            v84[0] = v78;
            v90 = Long.valueOf();
            v84[1] = v90;
            v91 = Long.valueOf();
            v84[2] = v91;
            v95 = InternalUtil.invokeSpread();
            if (v95 != 0) {
                Throw();
            } else {
                v129 = env;
                if (NullPointerException.class == 0) {
                    v98 = NativeSupport.raw(a1);
                    // label LABEL_218:
                    v81 = env;
                    if ((NativeSupport.raw(a1, v98, Pl.class)) != 0) {
                        // label LABEL_221:
                        if (((int)(NativeSupport.raw(14400, v396))) == 0) {
                            v273 = Object.lookup();
                            return false;
                            v275 = new Class[3];
                            v275[0] = MethodHandles.Lookup.class;
                            v275[1] = String.class;
                            v275[2] = MethodType.class;
                            v282 = MethodType.methodType();
                            return false;
                            v273.findStatic();
                            return false;
                            v287 = new Class[3];
                            v287[0] = Object.class;
                            v287[1] = Long.TYPE;
                            v287[2] = Long.TYPE;
                            v296 = MethodType.methodType();
                            v298 = new Object[3];
                            v298[0] = v273;
                            v298[1] = "a";
                            v298[2] = v296;
                            v396 = InternalUtil.invokeMethodHandle();
                            v396 = InternalUtil.spreadOf();
                            v304 = NewGlobalRef(v396);
                            v396 = sub_46EF4360ED20(a1, 14400, v304);
                        }
                        v259 = new Object[3];
                        v259[0] = v98;
                        v264 = Long.valueOf();
                        v259[1] = v264;
                        v265 = Long.valueOf();
                        v259[2] = v265;
                        v269 = InternalUtil.invokeSpread();
                        if (v269 == 0) {
                            return false;
                        }
                        v270 = env;
                        // label LABEL_274:
                        NativeSupport.raw(a1);
                        return false;
                    }
                    // label LABEL_273:
                    v270 = env;
                    // goto LABEL_274;
                    // label LABEL_272:
                    NativeSupport.raw(a1);
                    // goto LABEL_273;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // label LABEL_83:
            v98 = NativeSupport.exceptionOccurred();
            // goto LABEL_218;
            // label LABEL_217:
            v98 = NativeSupport.raw(a1);
            // goto LABEL_218;
        }
        if (Object.class == 0) {
            // goto LABEL_83;
        }
        if (lookup == 0) {
            // goto LABEL_83;
        }
        v97 = Object.lookup();
        // goto LABEL_83;
        v83 = env;
        if (Class.class == 0) {
            // goto LABEL_217;
        }
        v100 = NativeSupport.raw(a1, 3, Class.class, 0);
        v83 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_217;
        }
        NativeSupport.raw(a1, v100, 0, MethodHandles.Lookup.class);
        v83 = env;
        if (String.class == 0) {
            // goto LABEL_217;
        }
        NativeSupport.raw(a1, v100, 1, String.class);
        v83 = env;
        if (MethodType.class == 0) {
            // goto LABEL_217;
        }
        NativeSupport.raw(a1, v100, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_83;
        }
        v107 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        // goto LABEL_83;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_83;
        }
        v109 = env;
        if (self.findStatic == 0) {
            v98 = NativeSupport.raw(a1);
            // goto LABEL_218;
        }
        v384 = NativeSupport.raw(a1, aBxes);
        v97.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_83;
        }
        if (Pl.class == 0) {
            NativeSupport.exceptionOccurred();
            // goto LABEL_273;
        }
        v115 = env;
        v116 = NativeSupport.raw(a1, 3, Class.class, 0, v384, v107, MethodHandles.Lookup.class, v396);
        v115 = env;
        NativeSupport.raw(a1, v116, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_103;
        }
        v121 = env;
        if (Long.TYPE == 0) {
            v127 = NativeSupport.raw(a1);
            // goto LABEL_284;
        }
        v123 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v116[1] = v123;
        v116[2] = Long.TYPE;
        // label LABEL_103:
        // label LABEL_284:
        if ((v127 instanceof Pl) == 0) {
            v270 = env;
            // goto LABEL_274;
        }
        // goto LABEL_221;
        v115 = env;
        v312 = NativeSupport.raw(a1, 3, Object.class, 0, v116);
        v312[0] = v97;
        v312[1] = "a";
        v312[2] = v126;
        v396 = InternalUtil.invokeMethodHandle();
        v396 = InternalUtil.spreadOf();
        v318 = NewGlobalRef(v396);
        v396 = sub_46EF4360ED20(a1, 14385, v318);
        // goto LABEL_67;
        // goto LABEL_103;
        v127 = NativeSupport.raw(a1);
        // goto LABEL_284;
    }

    // native EA: 0x46ef418c0e00  ((La/wX;J)Z)
    // lift confidence: low
    private static boolean lambda$mine$0(wX arg0, long arg1) {
            long v9;
            long v14;
            long v15;
            long v19;
            long v22;
            long v23;
            long v29;
            long v30;
            long v34;
            long v36;
            long v38;
            long v40;
            long v43;
            long v51;
            long v58;
            long v64;
            long v67;
            long v69;
            long v75;
            long v77;
            long v80;
            long v81;
            long v83;
            long v85;
            long v91;
            long v92;
            long v96;
            long v97;
            long v101;
            long v103;
            long v110;
            long v115;
            long v118;
            long v126;
            long v128;
            long v134;
            long v136;
            long v137;
            long v144;
            long v148;
            long v151;
            long v155;
            long v158;
            long v161;
            long v163;
            long v169;
            long v172;
            long v178;
            long v179;
            long v183;
            long v187;
            long v193;
            long v194;
            long v198;
            long v202;
            long v208;
            long v209;
            long v213;
            long v216;
            long v218;
            long v224;
            long v230;
            long v235;
            long v239;
            long v241;
            long v247;
            long v250;
            long v252;
            long v258;
            long v264;
            long v267;
            long v272;
            long v276;
            long v278;
            long v284;
            long v286;
            long v288;
            long v294;
            long v302;
            long v308;
            long v311;
            long v313;
            long v319;
            long v324;
            long v327;
            long v329;
            long v334;
            long v335;
            long v336;

        if (((int)(NativeSupport.raw(14382, v334))) == 0) {
            v40 = Object.lookup();
            v43 = new Class[3];
            v43[0] = MethodHandles.Lookup.class;
            v43[1] = String.class;
            v43[2] = MethodType.class;
            v51 = MethodType.methodType();
            v40.findStatic();
            v58 = new Class[2];
            v64 = GetStaticObjectField(Long.class);
            v58[0] = v64;
            v58[1] = Long.TYPE;
            v67 = MethodType.methodType();
            v69 = new Object[3];
            v69[0] = v40;
            v69[1] = "a";
            v69[2] = v67;
            v334 = InternalUtil.invokeMethodHandle();
            v334 = InternalUtil.spreadOf();
            v75 = NewGlobalRef(v334);
            v334 = sub_46EF4360ED20(a1, 14382, v75);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        v19.booleanValue();
        if (((int)(NativeSupport.raw(14384, v334))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_59;
            }
            if (lookup == 0) {
                // goto LABEL_59;
            }
            v77 = Object.lookup();
            // goto LABEL_59;
            v136 = env;
            if (Class.class == 0) {
                // goto LABEL_263;
            }
            v137 = NativeSupport.raw(a1, 3, Class.class, 0);
            v136 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_263;
            }
            NativeSupport.raw(a1, v137, 0, MethodHandles.Lookup.class);
            v136 = env;
            if (String.class == 0) {
                // goto LABEL_263;
            }
            NativeSupport.raw(a1, v137, 1, String.class);
            v136 = env;
            if (MethodType.class == 0) {
                // goto LABEL_263;
            }
            NativeSupport.raw(a1, v137, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_59;
            }
            v144 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            if (uS.class == 0) {
                // goto LABEL_59;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_59;
            }
            v148 = env;
            if (self.findStatic == 0) {
                // goto LABEL_264;
            }
            v324 = NativeSupport.raw(a1, aBxes);
            v335 = v77.findStatic();
            // goto LABEL_59;
            v136 = env;
            if (Class.class == 0) {
                // goto LABEL_263;
            }
            v151 = NativeSupport.raw(a1, 2, Class.class, 0, v324, v144);
            if (Long.class == 0) {
                // goto LABEL_59;
            }
            v155 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_265;
            }
            v158 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v151[0] = v158;
            v151[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_59;
            }
            v161 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            v136 = env;
            if (Object.class == 0) {
                // goto LABEL_263;
            }
            v163 = NativeSupport.raw(a1, 3, Object.class, 0, v151);
            v163[0] = v77;
            v163[1] = "A";
            v163[2] = v161;
            if (InternalUtil.class == 0) {
                // goto LABEL_59;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_59;
            }
            v334 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_59;
            }
            v334 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            v169 = NewGlobalRef(v334);
            v334 = sub_46EF4360ED20(a1, 14384, v169);
        }
        v22 = env;
        if (Object.class != 0) {
            v23 = NativeSupport.raw(a1, 2, Object.class, 0);
            v29 = Long.valueOf();
            v23[0] = v29;
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            v30 = Long.valueOf();
            v23[1] = v30;
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_59;
            }
            v34 = InternalUtil.invokeSpread();
            v36 = env;
            if (NativeSupport.hasException()) {
                // label LABEL_28:
                v38 = NativeSupport.raw(a1);
                // label LABEL_60:
                v80 = env;
                if ((NativeSupport.raw(a1, v38, Pl.class)) == 0) {
                    // goto LABEL_65;
                }
                // goto LABEL_69;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_59;
            }
            if (((int)(NativeSupport.raw(14388, v334))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_59;
                }
                if (lookup == 0) {
                    // goto LABEL_59;
                }
                v216 = Object.lookup();
                // goto LABEL_59;
                v136 = env;
                if (Class.class == 0) {
                    // goto LABEL_263;
                }
                v218 = NativeSupport.raw(a1, 3, Class.class, 0);
                v136 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_263;
                }
                NativeSupport.raw(a1, v218, 0, MethodHandles.Lookup.class);
                v136 = env;
                if (String.class == 0) {
                    // goto LABEL_263;
                }
                NativeSupport.raw(a1, v218, 1, String.class);
                v136 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_263;
                }
                NativeSupport.raw(a1, v218, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_59;
                }
                v224 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_59;
                }
                if (uS.class == 0) {
                    // goto LABEL_59;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_59;
                }
                v148 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_264;
                }
                v327 = NativeSupport.raw(a1, aBxes);
                v216.findStatic();
                // goto LABEL_59;
                v136 = env;
                if (Class.class == 0) {
                    // goto LABEL_263;
                }
                v230 = NativeSupport.raw(a1, 3, Class.class, 0, v327, v224);
                v136 = env;
                if (Object.class == 0) {
                    // goto LABEL_263;
                }
                NativeSupport.raw(a1, v230, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_59;
                }
                v155 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_265;
                }
                v235 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v230[1] = v235;
                v230[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_59;
                }
                v239 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_59;
                }
                v136 = env;
                if (Object.class == 0) {
                    // goto LABEL_263;
                }
                v241 = NativeSupport.raw(a1, 3, Object.class, 0, v230);
                v241[0] = v216;
                v241[1] = "\u00c5";
                v241[2] = v239;
                if (InternalUtil.class == 0) {
                    // goto LABEL_59;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_59;
                }
                v334 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_59;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_59;
                }
                v334 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_59;
                }
                v247 = NewGlobalRef(v334);
                v334 = sub_46EF4360ED20(a1, 14388, v247);
            }
            v136 = env;
            if (Object.class == 0) {
                // goto LABEL_263;
            }
            v172 = NativeSupport.raw(a1, 3, Object.class, 0, v23);
            v172[0] = v34;
            if (Long.class == 0) {
                // goto LABEL_59;
            }
            if (Long.class == 0) {
                // goto LABEL_59;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_59;
            }
            v178 = Long.valueOf();
            v172[1] = v178;
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            v179 = Long.valueOf();
            v172[2] = v179;
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_59;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_59;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_59;
            }
            v183 = InternalUtil.invokeSpread();
            v36 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_28;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_59;
            }
            if (((int)(NativeSupport.raw(14391, v334))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_59;
                }
                if (lookup == 0) {
                    // goto LABEL_59;
                }
                v250 = Object.lookup();
                // goto LABEL_59;
                v136 = env;
                if (Class.class == 0) {
                    // goto LABEL_263;
                }
                v252 = NativeSupport.raw(a1, 3, Class.class, 0);
                v136 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_263;
                }
                NativeSupport.raw(a1, v252, 0, MethodHandles.Lookup.class);
                v136 = env;
                if (String.class == 0) {
                    // goto LABEL_263;
                }
                NativeSupport.raw(a1, v252, 1, String.class);
                v136 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_263;
                }
                NativeSupport.raw(a1, v252, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_59;
                }
                v258 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_59;
                }
                if (uS.class == 0) {
                    // goto LABEL_59;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_59;
                }
                v148 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_264;
                }
                v329 = NativeSupport.raw(a1, aBxes);
                v336 = v250.findStatic();
                // goto LABEL_59;
                v136 = env;
                if (Class.class == 0) {
                    // goto LABEL_263;
                }
                v264 = NativeSupport.raw(a1, 4, Class.class, 0, v329, v258);
                v136 = env;
                if (Object.class == 0) {
                    // goto LABEL_263;
                }
                NativeSupport.raw(a1, v264, 0, Object.class);
                v267 = env;
                NativeSupport.raw(a1, v264, 1, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_59;
                }
                v155 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_265;
                }
                v272 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v264[2] = v272;
                v264[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_59;
                }
                v276 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_59;
                }
                v136 = env;
                if (Object.class == 0) {
                    // goto LABEL_263;
                }
                v278 = NativeSupport.raw(a1, 3, Object.class, 0, v264);
                v278[0] = v250;
                v278[1] = "\u00c5";
                v278[2] = v276;
                if (InternalUtil.class == 0) {
                    // goto LABEL_59;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_59;
                }
                v334 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_59;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_59;
                }
                v334 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_59;
                }
                v284 = NewGlobalRef(v334);
                v334 = sub_46EF4360ED20(a1, 14391, v284);
            }
            v136 = env;
            if (Object.class == 0) {
                // goto LABEL_263;
            }
            v187 = NativeSupport.raw(a1, 4, Object.class, 0, v172);
            v187[0] = v183;
            v187[1] = arg0;
            if (Long.class == 0) {
                // goto LABEL_59;
            }
            if (Long.class == 0) {
                // goto LABEL_59;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_59;
            }
            v193 = Long.valueOf();
            v187[2] = v193;
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            v194 = Long.valueOf();
            v187[3] = v194;
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_59;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_59;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_59;
            }
            v198 = InternalUtil.invokeSpread();
            v36 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_28;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_59;
            }
            if (((int)(NativeSupport.raw(14393, v334))) != 0) {
                // goto LABEL_162;
            }
            if (Object.class == 0) {
                // goto LABEL_59;
            }
            if (lookup == 0) {
                // goto LABEL_59;
            }
            v286 = Object.lookup();
            // goto LABEL_59;
            v136 = env;
            if (Class.class == 0) {
                // goto LABEL_263;
            }
            v288 = NativeSupport.raw(a1, 3, Class.class, 0);
            v136 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_263;
            }
            NativeSupport.raw(a1, v288, 0, MethodHandles.Lookup.class);
            v136 = env;
            if (String.class == 0) {
                // goto LABEL_263;
            }
            NativeSupport.raw(a1, v288, 1, String.class);
            v136 = env;
            if (MethodType.class == 0) {
                // goto LABEL_263;
            }
            NativeSupport.raw(a1, v288, 2, MethodType.class);
            // label LABEL_59:
            v38 = NativeSupport.exceptionOccurred();
            // goto LABEL_60;
            v148 = env;
            NativeSupport.raw(a1, aBxes);
            v335 = v286.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            if (Boolean.class == 0) {
                // goto LABEL_59;
            }
            v155 = env;
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v136 = env;
            if (Class.class == 0) {
                // goto LABEL_263;
            }
            v302 = NativeSupport.raw(a1, 3, Class.class, 0);
            v136 = env;
            if (Object.class == 0) {
                // goto LABEL_263;
            }
            NativeSupport.raw(a1, v302, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_59;
            }
            v155 = env;
            v308 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v302[1] = v308;
            v302[2] = Long.TYPE;
            v311 = MethodType.class.method();
            v136 = env;
            if (Object.class == 0) {
                // goto LABEL_263;
            }
            v313 = NativeSupport.raw(a1, 3, Object.class, 0, v302, v294);
            v313[0] = v286;
            v313[1] = "\u00c5";
            v313[2] = v311;
            v334 = InternalUtil.invokeMethodHandle();
            v334 = InternalUtil.spreadOf();
            v319 = NewGlobalRef(v334);
            v334 = sub_46EF4360ED20(a1, 14393, v319);
            // label LABEL_162:
            v136 = env;
            v202 = NativeSupport.raw(a1, 3, Object.class, 0, v187);
            v202[0] = v198;
            v208 = Long.valueOf();
            v202[1] = v208;
            v209 = Long.valueOf();
            v202[2] = v209;
            v213 = InternalUtil.invokeSpread();
            v213.booleanValue();
            return false;
            // goto LABEL_59;
            // label LABEL_263:
            v38 = NativeSupport.raw(a1);
            // goto LABEL_60;
            // goto LABEL_59;
            // label LABEL_265:
            v38 = NativeSupport.raw(a1);
            // goto LABEL_60;
            // label LABEL_264:
            v38 = NativeSupport.raw(a1);
            // goto LABEL_60;
            v81 = NativeSupport.exceptionOccurred();
        } else {
            v81 = NativeSupport.raw(a1);
        }
        v83 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v81, Pl.class)) != 0) {
                // label LABEL_69:
                if (((int)(NativeSupport.raw(14397, v334))) == 0) {
                    v101 = Object.lookup();
                    return false;
                    v103 = new Class[3];
                    v103[0] = MethodHandles.Lookup.class;
                    v103[1] = String.class;
                    v103[2] = MethodType.class;
                    v110 = MethodType.methodType();
                    return false;
                    v101.findStatic();
                    return false;
                    v115 = new Class[3];
                    v118 = env;
                    NativeSupport.raw(a1, v115, 0, Object.class);
                    v115[1] = Long.TYPE;
                    v115[2] = Long.TYPE;
                    v126 = MethodType.methodType();
                    v128 = new Object[3];
                    v128[0] = v101;
                    v128[1] = "a";
                    v128[2] = v126;
                    v334 = InternalUtil.invokeMethodHandle();
                    v334 = InternalUtil.spreadOf();
                    v134 = NewGlobalRef(v334);
                    v334 = sub_46EF4360ED20(a1, 14397, v134);
                }
                v85 = new Object[3];
                v85[0] = v81;
                v91 = Long.valueOf();
                v85[1] = v91;
                v92 = Long.valueOf();
                v85[2] = v92;
                v96 = InternalUtil.invokeSpread();
                if (v96 == 0) {
                    return false;
                }
                v97 = env;
                // label LABEL_111:
                NativeSupport.raw(a1, v96);
                return false;
            }
        } else {
            NativeSupport.raw(a1);
        }
        v97 = env;
        // goto LABEL_111;
    }

    // native EA: 0x46ef418c4510  ((La/CEs;ILa/tt;IJLjava/util/function/BooleanSupplier;)Z)
    // lift confidence: low
    private static boolean lambda$within$0(CEs arg0, int arg1, tt arg2, int arg3, long arg4, BooleanSupplier arg5) {
            long v16;
            long v21;
            long v22;
            long v23;
            long v27;
            byte v29;
            long v31;
            long v32;
            long v38;
            long v39;
            long v43;
            long v45;
            long v47;
            long v49;
            long v52;
            long v60;
            long v67;
            long v73;
            long v76;
            long v78;
            long v84;
            long v86;
            long v87;
            long v89;
            long v91;
            long v92;
            long v98;
            long v102;
            long v105;
            long v109;
            long v112;
            long v115;
            long v117;
            long v123;
            long v126;
            long v132;
            long v133;
            long v137;
            long v139;
            long v141;
            long v143;
            long v144;
            long v150;
            long v151;
            long v155;
            long v157;
            long v158;
            long v160;
            long v162;
            long v169;
            long v171;
            long v176;
            long v177;
            long v182;
            long v184;
            long v188;
            long v189;
            long v203;
            long v204;
            long v208;
            long v210;
            long v217;
            long v222;
            long v225;
            long v233;
            long v235;
            long v241;
            long v246;
            long v252;
            long v255;
            long v261;
            long v265;
            long v267;
            long v273;
            long v275;
            long v278;
            long v284;
            long v287;
            long v288;
            long v294;
            long v295;
            long v297;
            long v299;
            int v301;
            long v303;
            long v305;
            long v306;
            long v312;
            long v314;
            long v318;
            long v322;
            long v324;
            long v327;
            long v329;
            long v335;
            long v337;
            long v343;
            long v344;
            long v348;
            long v350;
            long v351;
            long v353;
            long v354;
            long v356;
            long v359;
            long v360;
            long v366;
            long v367;
            long v371;
            long v373;
            long v374;
            long v376;
            long v379;
            long v380;
            long v386;
            long v387;
            long v391;
            long v393;
            long v394;
            long v396;
            long v397;
            byte v399;
            long v401;
            long v402;
            long v408;
            long v412;
            long v417;
            long v419;
            long v424;
            long v428;
            long v430;
            long v436;
            long v439;
            long v440;
            long v443;
            long v447;
            long v449;
            long v454;
            long v455;
            long v460;
            long v462;
            long v466;
            long v468;
            long v474;
            long v476;
            long v479;
            long v483;
            long v485;
            long v490;
            long v491;
            long v492;
            long v496;
            long v498;
            long v501;
            long v503;
            long v504;
            long v510;
            long v512;
            long v515;
            long v550;
            int v552;
            long v555;
            long v556;
            long v558;
            long v562;
            long v565;
            long v566;
            long v569;
            long v571;
            long v572;
            long v578;
            long v580;
            long v585;
            long v589;
            long v591;
            long v594;
            long v596;
            long v597;
            long v603;
            long v607;
            long v609;
            long v616;
            long v623;
            long v624;
            long v629;
            long v631;
            long v634;
            long v636;
            long v642;
            long v643;
            long v645;
            long v647;
            long v653;
            long v654;
            long v658;
            long v660;
            int v663;
            byte v666;
            long v667;
            long v669;
            long v674;
            long v675;
            long v679;
            long v682;
            long v683;
            long v686;
            long v688;
            long v695;
            long v700;
            long v709;
            long v711;
            long v717;
            long v719;
            long v724;
            long v725;
            long v727;
            long v730;
            long v732;
            long v739;
            long v744;
            long v753;
            long v755;
            long v761;
            long v763;
            long v768;
            long v769;
            long v775;
            long v777;
            long v781;
            long v783;
            long v786;
            long v788;
            long v791;
            long v792;
            long v797;
            long v798;
            long v799;
            long v800;

        if (((int)(NativeSupport.raw(14395, v797))) == 0) {
            v49 = Object.lookup();
            v52 = new Class[3];
            v52[0] = MethodHandles.Lookup.class;
            v52[1] = String.class;
            v52[2] = MethodType.class;
            v60 = MethodType.methodType();
            v49.findStatic();
            v67 = new Class[2];
            v73 = GetStaticObjectField(Long.class);
            v67[0] = v73;
            v67[1] = Long.TYPE;
            v76 = MethodType.methodType();
            v78 = new Object[3];
            v78[0] = v49;
            v78[1] = "a";
            v78[2] = v76;
            v797 = InternalUtil.invokeMethodHandle();
            v797 = InternalUtil.spreadOf();
            v84 = NewGlobalRef(v797);
            v797 = sub_46EF4360ED20(a1, 14395, v84);
        }
        v16 = new Object[2];
        v21 = Long.valueOf();
        v16[0] = v21;
        v22 = arg4 ^ uS.b;
        v23 = Long.valueOf();
        v16[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v29 = v27.booleanValue();
        if (((int)(NativeSupport.raw(14396, v797))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_59;
            }
            if (lookup == 0) {
                // goto LABEL_59;
            }
            v86 = Object.lookup();
            // goto LABEL_59;
            v91 = env;
            if (Class.class == 0) {
                // goto LABEL_217;
            }
            v92 = NativeSupport.raw(a1, 3, Class.class, 0);
            v91 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_217;
            }
            NativeSupport.raw(a1, v92, 0, MethodHandles.Lookup.class);
            v91 = env;
            if (String.class == 0) {
                // goto LABEL_217;
            }
            NativeSupport.raw(a1, v92, 1, String.class);
            v91 = env;
            if (MethodType.class == 0) {
                // goto LABEL_217;
            }
            NativeSupport.raw(a1, v92, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_59;
            }
            v98 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            if (uS.class == 0) {
                // goto LABEL_59;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_59;
            }
            v102 = env;
            if (self.findStatic == 0) {
                // goto LABEL_218;
            }
            v775 = NativeSupport.raw(a1, aBxes);
            v799 = v86.findStatic();
            // goto LABEL_59;
            v91 = env;
            if (Class.class == 0) {
                // goto LABEL_217;
            }
            v105 = NativeSupport.raw(a1, 2, Class.class, 0, v775, v98, MethodHandles.Lookup.class, v797);
            if (Long.class == 0) {
                // goto LABEL_59;
            }
            v109 = env;
            if (Long.TYPE == 0) {
                // label LABEL_225:
                v47 = NativeSupport.raw(a1);
                // label LABEL_60:
                v89 = env;
                if ((NativeSupport.raw(a1, v47, Pl.class)) == 0) {
                    // goto LABEL_586;
                }
                // goto LABEL_107;
                // label LABEL_585:
                NativeSupport.raw(a1);
                // label LABEL_586:
                Throw(v47);
                return false;
            }
            v112 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v105[0] = v112;
            v105[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_59;
            }
            v115 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            v91 = env;
            if (Object.class == 0) {
                // label LABEL_217:
                v47 = NativeSupport.raw(a1);
                // goto LABEL_60;
            }
            v117 = NativeSupport.raw(a1, 3, Object.class, 0, v105);
            v117[0] = v86;
            v117[1] = "A";
            v117[2] = v115;
            if (InternalUtil.class == 0) {
                // goto LABEL_59;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_59;
            }
            v797 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_59;
            }
            v797 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            v123 = NewGlobalRef(v797);
            v797 = sub_46EF4360ED20(a1, 14396, v123);
        }
        v31 = env;
        if (Object.class == 0) {
            // goto LABEL_104;
        }
        v32 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_103;
        }
        if (Long.class == 0) {
            // goto LABEL_103;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_103;
        }
        v38 = Long.valueOf();
        v32[0] = v38;
        if (NativeSupport.hasException()) {
            // goto LABEL_59;
        }
        v39 = Long.valueOf();
        v32[1] = v39;
        if (NativeSupport.hasException()) {
            // goto LABEL_59;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_103;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_103;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_103;
        }
        v43 = InternalUtil.invokeSpread();
        v45 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_28:
            v47 = NativeSupport.raw(a1);
            // goto LABEL_60;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_59;
        }
        if (((int)(NativeSupport.raw(14399, v797))) != 0) {
            // label LABEL_89:
            v31 = env;
            v126 = NativeSupport.raw(a1, 3, Object.class, 0, v32);
            v126[0] = v43;
            v132 = Long.valueOf();
            v126[1] = v132;
            v133 = Long.valueOf();
            v126[2] = v133;
            v137 = InternalUtil.invokeSpread();
            v45 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_28;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                if (v29 != 0) {
                    if (v137 != arg0) {
                        return false;
                    }
        }
                if (((int)(NativeSupport.raw(14408, v797))) != 0) {
                    // goto LABEL_239;
                }
                if (Object.class == 0) {
                    // goto LABEL_298;
                }
                if (lookup == 0) {
                    // goto LABEL_298;
                }
                v353 = Object.lookup();
                // goto LABEL_298;
                v401 = env;
                v402 = NativeSupport.raw(a1, 3, Class.class, 0);
                v401 = env;
                NativeSupport.raw(a1, v402, 0, MethodHandles.Lookup.class);
                v401 = env;
                NativeSupport.raw(a1, v402, 1, String.class);
                v401 = env;
                NativeSupport.raw(a1, v402, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_298;
                }
                v408 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_298;
                }
                if (uS.class == 0) {
                    // goto LABEL_298;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_298;
                }
                v412 = env;
                if (self.findStatic == 0) {
                    v354 = NativeSupport.raw(a1);
                    // goto LABEL_299;
                }
                NativeSupport.raw(a1, aBxes);
                v353.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_298;
                }
                if (Integer.class == 0) {
                    // goto LABEL_298;
                }
                v417 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_436;
                }
                v799 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v401 = env;
                if (Class.class == 0) {
                    // goto LABEL_373;
                }
                v419 = NativeSupport.raw(a1, 3, Class.class, 0);
                v401 = env;
                if (Object.class == 0) {
                    // goto LABEL_373;
                }
                NativeSupport.raw(a1, v419, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_298;
                }
                v417 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_436:
                    v354 = NativeSupport.raw(a1);
                    // goto LABEL_299;
                }
                v424 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v419[1] = v424;
                v419[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_298;
                }
                v428 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_298;
                }
                v401 = env;
                v430 = NativeSupport.raw(a1, 3, Object.class, 0, v419, v408);
                v430[0] = v353;
                v430[1] = "\u00c5";
                v430[2] = v428;
                if (InternalUtil.class == 0) {
                    // goto LABEL_298;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_298;
                }
                v797 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_298;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_298;
                }
                v797 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_298;
                }
                v436 = NewGlobalRef(v797);
                v797 = sub_46EF4360ED20(a1, 14408, v436);
                // label LABEL_239:
                v287 = env;
                if (Object.class == 0) {
                    v356 = NativeSupport.raw(a1);
                    // goto LABEL_304;
                }
                v288 = NativeSupport.raw(a1, 3, Object.class, 0, v126);
                v288[0] = v137;
                if (Long.class == 0) {
                    // goto LABEL_302;
                }
                if (Long.class == 0) {
                    // goto LABEL_302;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_302;
                }
                v294 = Long.valueOf();
                v288[1] = v294;
                if (NativeSupport.hasException()) {
                    // goto LABEL_298;
                }
                v295 = Long.valueOf();
                v288[2] = v295;
                if (NativeSupport.hasException()) {
                    // goto LABEL_298;
                }
                // label LABEL_302:
                v356 = NativeSupport.exceptionOccurred();
                // label LABEL_304:
                v141 = env;
                if (Pl.class == 0) {
                    // goto LABEL_721;
                }
                if ((NativeSupport.raw(a1, v356, Pl.class)) == 0) {
                    // goto LABEL_722;
                }
                // goto LABEL_306;
                v299 = v297.method();
                v301 = v299.intValue();
                if (v301 >= arg1) {
                    return false;
                }
                if ((v22 > 0x6A0984A10F2A9B) || (v29 == 0)) {
                    if (v29 == 0) {
                        // goto LABEL_485;
                    }
                    // goto LABEL_484;
                }
                if (((int)(NativeSupport.raw(14417, v797))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_507;
                    }
                    if (lookup == 0) {
                        // goto LABEL_507;
                    }
                    v303 = Object.lookup();
                    // goto LABEL_507;
                    v305 = env;
                    if (Class.class == 0) {
                        // goto LABEL_477;
                    }
                    v306 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v305 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_477;
                    }
                    NativeSupport.raw(a1, v306, 0, MethodHandles.Lookup.class);
                    v305 = env;
                    if (String.class == 0) {
                        // goto LABEL_477;
                    }
                    NativeSupport.raw(a1, v306, 1, String.class);
                    v305 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_477;
                    }
                    NativeSupport.raw(a1, v306, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_507;
                    }
                    v312 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_507;
                    }
                    // goto LABEL_507;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_507;
                    }
                    v314 = env;
                    if (self.findStatic == 0) {
                        v351 = NativeSupport.raw(a1);
                        // goto LABEL_543;
                    }
                    v783 = NativeSupport.raw(a1, aBxes);
                    v798 = v303.findStatic();
                    // goto LABEL_507;
                    v305 = env;
                    if (Class.class == 0) {
                        // goto LABEL_477;
                    }
                    v318 = NativeSupport.raw(a1, 2, Class.class, 0, v783, v312, MethodHandles.Lookup.class);
                    if (Long.class == 0) {
                        // goto LABEL_507;
                    }
                    v322 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_542;
                    }
                    v324 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v318[0] = v324;
                    v318[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_507;
                    }
                    v327 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_507;
                    }
                    v305 = env;
                    if (Object.class == 0) {
                        // label LABEL_477:
                        v351 = NativeSupport.raw(a1);
                        // goto LABEL_543;
                    }
                    v329 = NativeSupport.raw(a1, 3, Object.class, 0, v318);
                    v329[0] = v303;
                    v329[1] = "a";
                    v329[2] = v327;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_507;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_507;
                    }
                    v797 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_507;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_507;
                    }
                    v797 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_507;
                    }
                    v335 = NewGlobalRef(v797);
                    v797 = sub_46EF4360ED20(a1, 14417, v335);
                }
                v305 = env;
                v337 = NativeSupport.raw(a1, 2, Object.class, 0);
                if (Long.class == 0) {
                    // goto LABEL_507;
                }
                if (Long.class == 0) {
                    // goto LABEL_507;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_507;
                }
                v343 = Long.valueOf();
                v337[0] = v343;
                if (NativeSupport.hasException()) {
                    // goto LABEL_507;
                }
                v344 = Long.valueOf();
                v337[1] = v344;
                if (NativeSupport.hasException()) {
                    // goto LABEL_507;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_507;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_507;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_507;
                }
                v348 = InternalUtil.invokeSpread();
                v350 = env;
                if ((NativeSupport.raw(a1)) != 0) {
                    // goto LABEL_507;
                }
                if (po.class == 0) {
                    // goto LABEL_507;
                }
                if (self.j == 0) {
                    // goto LABEL_507;
                }
                if (v348 != 0) {
                    v550 = v348.j();
                    // label LABEL_484:
                    if (v550 != arg2) {
                        return false;
                    }
                    // label LABEL_485:
                    v552 = arg2.E();
                    if (NativeSupport.hasException()) {
                        v87 = NativeSupport.exceptionOccurred();
                        v89 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_585;
                        }
                        if ((NativeSupport.raw(a1, v87, Pl.class)) == 0) {
                            // goto LABEL_586;
                        }
                        // goto LABEL_549;
                    }
                    if ((v22 > 0) && (v29 != 0)) {
                        if (v552 != arg3) {
                            return false;
                        }
                        if (((int)(NativeSupport.raw(14429, v797))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_675;
                            }
                            if (lookup == 0) {
                                // goto LABEL_675;
                            }
                            v569 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_541;
                            }
                            // goto LABEL_675;
                            v571 = env;
                            if (Class.class == 0) {
                                // goto LABEL_627;
                            }
                            v572 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v571 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_627;
                            }
                            NativeSupport.raw(a1, v572, 0, MethodHandles.Lookup.class);
                            v571 = env;
                            if (String.class == 0) {
                                // goto LABEL_627;
                            }
                            NativeSupport.raw(a1, v572, 1, String.class);
                            v571 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_627;
                            }
                            NativeSupport.raw(a1, v572, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_675;
                            }
                            v578 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_541;
                            }
                            // goto LABEL_675;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_675;
                            }
                            v580 = env;
                            if (self.findStatic == 0) {
                                // goto LABEL_579;
                            }
                            v791 = NativeSupport.raw(a1, aBxes);
                            v798 = v569.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_541;
                            }
                            // goto LABEL_675;
                            v571 = env;
                            if (Class.class == 0) {
                                // goto LABEL_627;
                            }
                            v585 = NativeSupport.raw(a1, 2, Class.class, 0, v791, v578, MethodHandles.Lookup.class);
                            if (Long.class == 0) {
                                // goto LABEL_541;
                            }
                            v589 = env;
                            if (Long.TYPE == 0) {
                                v603 = NativeSupport.raw(a1);
                                // goto LABEL_582;
                            }
                            v591 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v585[0] = v591;
                            v585[1] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_541;
                            }
                            v594 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_541;
                            }
                            v596 = env;
                            if (Object.class == 0) {
                                v603 = NativeSupport.raw(a1);
                                // goto LABEL_582;
                            }
                            v597 = NativeSupport.raw(a1, 3, Object.class, 0, v585);
                            v597[0] = v569;
                            v597[1] = "a";
                            v597[2] = v594;
                            // label LABEL_541:
                            v603 = NativeSupport.exceptionOccurred();
                            // label LABEL_582:
                            v89 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_585;
                            }
                            if ((NativeSupport.raw(a1, v603, Pl.class)) == 0) {
                                // goto LABEL_586;
                            }
                            // goto LABEL_680;
                            v645 = NewGlobalRef(v797);
                            v797 = sub_46EF4360ED20(a1, 14429, v645);
                        }
                        v571 = env;
                        if (Object.class == 0) {
                            // goto LABEL_627;
                        }
                        v647 = NativeSupport.raw(a1, 2, Object.class, 0);
                        if (Long.class == 0) {
                            // goto LABEL_675;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_675;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_675;
                        }
                        v653 = Long.valueOf();
                        v647[0] = v653;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_675;
                        }
                        v654 = Long.valueOf();
                        v647[1] = v654;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_675;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_675;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_675;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_675;
                        }
                        v658 = InternalUtil.invokeSpread();
                        v660 = env;
                        if (NativeSupport.hasException()) {
                            // label LABEL_626:
                            v643 = NativeSupport.raw(a1);
                            // goto LABEL_677;
                        }
                        if ((NativeSupport.raw(a1)) != 0) {
                            // goto LABEL_675;
                        }
                        if (po.class == 0) {
                            // goto LABEL_675;
                        }
                        if (self.M == 0) {
                            // goto LABEL_675;
                        }
                        if (v658 == 0) {
                            // goto LABEL_673;
                        }
                        v663 = v658.M();
                        if (NativeSupport.hasException()) {
                            // label LABEL_675:
                            v643 = NativeSupport.exceptionOccurred();
                            // goto LABEL_677;
                        }
                    }
                    if (((v22 < 2) || (v29 == 0)) || (v663 != 0)) {
                        return false;
                    }
                    if (arg5 != 0) {
                        arg5.getAsBoolean();
                        return false;
                    } else {
                        v682 = env;
                        if (NullPointerException.class == 0) {
                            v683 = NativeSupport.raw(a1);
                            // goto LABEL_636;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    v683 = NativeSupport.exceptionOccurred();
                    // label LABEL_636:
                    v141 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_721;
                    }
                    if ((NativeSupport.raw(a1, v683, Pl.class)) == 0) {
                        // goto LABEL_722;
                    }
                    if (((int)(NativeSupport.raw(14433, v797))) == 0) {
                        v686 = Object.lookup();
                        return false;
                        v688 = new Class[3];
                        v688[0] = MethodHandles.Lookup.class;
                        v688[1] = String.class;
                        v688[2] = MethodType.class;
                        v695 = MethodType.methodType();
                        return false;
                        v799 = v686.findStatic();
                        return false;
                        v700 = new Class[3];
                        v700[0] = Object.class;
                        v700[1] = Long.TYPE;
                        v700[2] = Long.TYPE;
                        v709 = MethodType.methodType();
                        v711 = new Object[3];
                        v711[0] = v686;
                        v711[1] = "a";
                        v711[2] = v709;
                        v797 = InternalUtil.invokeMethodHandle();
                        v797 = InternalUtil.spreadOf();
                        v717 = NewGlobalRef(v797);
                        v797 = sub_46EF4360ED20(a1, 14433, v717);
                    }
                    v719 = new Object[3];
                    v719[0] = v683;
                    v724 = Long.valueOf();
                    v719[1] = v724;
                    v725 = Long.valueOf();
                    v719[2] = v725;
                    // label LABEL_714:
                    v203 = InternalUtil.invokeSpread();
                    if (v203 != 0) {
                        // goto LABEL_156;
                    }
                    // goto LABEL_223;
                    v565 = env;
                    if (NullPointerException.class == 0) {
                        v566 = NativeSupport.raw(a1);
                        // goto LABEL_547;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    v566 = NativeSupport.exceptionOccurred();
                    // label LABEL_547:
                    v141 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_721;
                    }
                    if ((NativeSupport.raw(a1, v566, Pl.class)) == 0) {
                        // goto LABEL_722;
                    }
                    // label LABEL_549:
                    if (((int)(NativeSupport.raw(14428, v797))) != 0) {
                        // goto LABEL_616;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_675;
                    }
                    if (lookup == 0) {
                        // goto LABEL_675;
                    }
                    v607 = Object.lookup();
                    // goto LABEL_675;
                    v571 = env;
                    if (Class.class == 0) {
                        // goto LABEL_627;
                    }
                    v609 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v571 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_627;
                    }
                    NativeSupport.raw(a1, v609, 0, MethodHandles.Lookup.class);
                    v571 = env;
                    if (String.class == 0) {
                        // goto LABEL_627;
                    }
                    NativeSupport.raw(a1, v609, 1, String.class);
                    v571 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_627;
                    }
                    NativeSupport.raw(a1, v609, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_675;
                    }
                    v616 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_675;
                    }
                    // goto LABEL_675;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_675;
                    }
                    v580 = env;
                    v792 = NativeSupport.raw(a1, aBxes);
                    v799 = v607.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_675;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_578;
                    }
                    v623 = env;
                    v624 = NativeSupport.raw(a1, 3, Class.class, 0, v792, v616, MethodHandles.Lookup.class);
                    v623 = env;
                    NativeSupport.raw(a1, v624, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_577;
                    }
                    v629 = env;
                    if (Long.TYPE == 0) {
                        v642 = NativeSupport.raw(a1);
                        // goto LABEL_614;
                    }
                    v631 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v624[1] = v631;
                    v624[2] = Long.TYPE;
                    // label LABEL_577:
                    v642 = NativeSupport.exceptionOccurred();
                    // label LABEL_614:
                    v666 = v642 instanceof Pl;
                    // label LABEL_679:
                    if (v666 == 0) {
                        // goto LABEL_722;
                    }
                    // label LABEL_680:
                    if (((int)(NativeSupport.raw(14431, v797))) == 0) {
                        v730 = Object.lookup();
                        return false;
                        v732 = new Class[3];
                        v732[0] = MethodHandles.Lookup.class;
                        v732[1] = String.class;
                        v732[2] = MethodType.class;
                        v739 = MethodType.methodType();
                        return false;
                        v799 = v730.findStatic();
                        return false;
                        v744 = new Class[3];
                        v744[0] = Object.class;
                        v744[1] = Long.TYPE;
                        v744[2] = Long.TYPE;
                        v753 = MethodType.methodType();
                        v755 = new Object[3];
                        v755[0] = v730;
                        v755[1] = "a";
                        v755[2] = v753;
                        v797 = InternalUtil.invokeMethodHandle();
                        v797 = InternalUtil.spreadOf();
                        v761 = NewGlobalRef(v797);
                        v797 = sub_46EF4360ED20(a1, 14431, v761);
                    }
                    v763 = new Object[3];
                    v763[0] = v642;
                    v768 = Long.valueOf();
                    v763[1] = v768;
                    v769 = Long.valueOf();
                    v763[2] = v769;
                    // goto LABEL_714;
                    v623 = env;
                    v636 = NativeSupport.raw(a1, 3, Object.class, 0, v624);
                    v636[0] = v607;
                    v636[1] = "a";
                    v636[2] = v634;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_577;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_577;
                    }
                    v797 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_577;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_577;
                    }
                    v797 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_577;
                    }
                    v667 = NewGlobalRef(v797);
                    v797 = sub_46EF4360ED20(a1, 14428, v667);
                    // label LABEL_616:
                    v571 = env;
                    v669 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v669[0] = v642;
                    v674 = Long.valueOf();
                    v669[1] = v674;
                    v675 = Long.valueOf();
                    v669[2] = v675;
                    v679 = InternalUtil.invokeSpread();
                    v660 = env;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_626;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        if (v679 != 0) {
                            Throw(v679);
                            // goto LABEL_675;
                        }
                        // label LABEL_673:
                        v727 = env;
                        if (NullPointerException.class == 0) {
                            v643 = NativeSupport.raw(a1);
                            // goto LABEL_677;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_675;
                    }
                    // goto LABEL_675;
                    // label LABEL_627:
                    v643 = NativeSupport.raw(a1);
                    // goto LABEL_677;
                    v642 = NativeSupport.raw(a1);
                    // goto LABEL_614;
                    // label LABEL_579:
                    v643 = NativeSupport.raw(a1);
                    // label LABEL_677:
                    v141 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_721;
                    }
                    v666 = NativeSupport.raw(a1, v643, Pl.class);
                    // goto LABEL_679;
                    // label LABEL_507:
                    v351 = NativeSupport.exceptionOccurred();
                    // goto LABEL_543;
                }
                v322 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_507;
                // label LABEL_542:
                v351 = NativeSupport.raw(a1);
                // goto LABEL_543;
                // goto LABEL_477;
                // goto LABEL_298;
                // goto LABEL_302;
                // label LABEL_298:
                v354 = NativeSupport.exceptionOccurred();
                // label LABEL_299:
                v89 = env;
                if (Pl.class == 0) {
                    // goto LABEL_585;
                }
                if ((NativeSupport.raw(a1, v354, Pl.class)) == 0) {
                    // goto LABEL_586;
                }
                // label LABEL_306:
                if (((int)(NativeSupport.raw(14410, v797))) != 0) {
                    // goto LABEL_307;
                }
                if (Object.class == 0) {
                    // goto LABEL_321;
                }
                if (lookup == 0) {
                    // goto LABEL_321;
                }
                v376 = Object.lookup();
                // goto LABEL_321;
                v439 = env;
                if (Class.class == 0) {
                    // goto LABEL_399;
                }
                v440 = NativeSupport.raw(a1, 3, Class.class, 0);
                v439 = env;
                // label LABEL_399:
                v374 = NativeSupport.raw(a1);
                // goto LABEL_322;
                NativeSupport.raw(a1, v440, 2, v443);
                if (methodType == 0) {
                    // goto LABEL_321;
                }
                v447 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_321;
                }
                // goto LABEL_321;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_321;
                }
                v449 = env;
                if (self.findStatic == 0) {
                    v374 = NativeSupport.raw(a1);
                    // goto LABEL_322;
                }
                v786 = NativeSupport.raw(a1, aBxes);
                v376.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_321;
                }
                if (Pl.class == 0) {
                    // goto LABEL_578;
                }
                v454 = env;
                v455 = NativeSupport.raw(a1, 3, Class.class, 0, v786, v447, MethodHandles.Lookup.class);
                v454 = env;
                NativeSupport.raw(a1, v455, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_398;
                }
                v460 = env;
                if (Long.TYPE == 0) {
                    v474 = NativeSupport.raw(a1);
                    // label LABEL_493:
                    if ((v474 instanceof Pl) == 0) {
                        // goto LABEL_722;
                    }
                    // goto LABEL_324;
                }
                v462 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v455[1] = v462;
                v455[2] = Long.TYPE;
                // label LABEL_398:
                // goto LABEL_493;
                v454 = env;
                v468 = NativeSupport.raw(a1, 3, Object.class, 0, v455);
                v468[0] = v376;
                v468[1] = "a";
                v468[2] = v466;
                v797 = InternalUtil.invokeMethodHandle();
                v797 = InternalUtil.spreadOf();
                v555 = NewGlobalRef(v797);
                v797 = sub_46EF4360ED20(a1, 14410, v555);
                // label LABEL_307:
                v359 = env;
                if (Object.class == 0) {
                    v87 = NativeSupport.raw(a1);
                    v141 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_721;
                    }
                    if ((NativeSupport.raw(a1, v87, Pl.class)) == 0) {
                        // goto LABEL_722;
                    }
                    // goto LABEL_324;
                }
                v360 = NativeSupport.raw(a1, 3, Object.class, 0);
                v360[0] = v87;
                v366 = Long.valueOf();
                v360[1] = v366;
                v367 = Long.valueOf();
                v360[2] = v367;
                v371 = InternalUtil.invokeSpread();
                v373 = env;
                if (NativeSupport.hasException()) {
                    v374 = NativeSupport.raw(a1);
                    // label LABEL_322:
                    v141 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_721;
                    }
                    if ((NativeSupport.raw(a1, v374, Pl.class)) == 0) {
                        // goto LABEL_722;
                    }
                    // label LABEL_324:
                    if (((int)(NativeSupport.raw(14414, v797))) != 0) {
                        // goto LABEL_325;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_443;
                    }
                    if (lookup == 0) {
                        // goto LABEL_443;
                    }
                    v396 = Object.lookup();
                    // goto LABEL_443;
                    v379 = env;
                    if (Class.class == 0) {
                        // goto LABEL_425;
                    }
                    v476 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v379 = env;
                    // label LABEL_425:
                    v394 = NativeSupport.raw(a1);
                    // goto LABEL_444;
                    NativeSupport.raw(a1, v476, 2, v479);
                    v483 = Object.methodType();
                    v485 = env;
                    if (self.findStatic == 0) {
                        v397 = NativeSupport.raw(a1);
                        // goto LABEL_340;
                    }
                    v788 = NativeSupport.raw(a1, aBxes);
                    v799 = v396.findStatic();
                    if (Pl.class == 0) {
                        // goto LABEL_578;
                    }
                    v490 = env;
                    NativeSupport.raw(a1, v491, 0, v492);
                    if (Long.class != 0) {
                        v496 = env;
                        v498 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v491[1] = v498;
                        v491[2] = Long.TYPE;
                        v501 = Object.methodType();
                        v503 = env;
                        if (Object.class == 0) {
                            v510 = NativeSupport.raw(a1);
                            // goto LABEL_501;
                        }
                        v504 = NativeSupport.raw(a1, 3, Object.class, 0, v491);
                        v504[0] = v396;
                        v504[1] = "a";
                        v504[2] = v501;
                        v797 = InternalUtil.invokeMethodHandle();
                        v797 = InternalUtil.spreadOf();
                        v562 = NewGlobalRef(v797);
                        v797 = sub_46EF4360ED20(a1, 14414, v562);
                        // label LABEL_325:
                        v379 = env;
                        v380 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v380[0] = v374;
                        v386 = Long.valueOf();
                        v380[1] = v386;
                        v387 = Long.valueOf();
                        v380[2] = v387;
                        v391 = InternalUtil.invokeSpread();
                        v393 = env;
                        if (NativeSupport.hasException()) {
                            v394 = NativeSupport.raw(a1);
                            // label LABEL_444:
                            v141 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_721;
                            }
                            if ((NativeSupport.raw(a1, v394, Pl.class)) == 0) {
                                // goto LABEL_722;
                            }
                            // goto LABEL_446;
                        }
                        if ((NativeSupport.raw(a1)) == 0) {
                            if (v391 != 0) {
                                Throw(v391);
                            } else {
                                v515 = env;
                                if (NullPointerException.class == 0) {
                                    v394 = NativeSupport.raw(a1);
                                    // goto LABEL_444;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            }
                        }
                        // label LABEL_443:
                        v394 = NativeSupport.exceptionOccurred();
                        // goto LABEL_444;
                        // goto LABEL_425;
                        v510 = NativeSupport.exceptionOccurred();
                        // label LABEL_501:
                        v558 = env;
                        // goto LABEL_502;
                        v556 = NativeSupport.raw(a1);
                    } else {
                        v556 = NativeSupport.exceptionOccurred();
                    }
                    v558 = env;
                    // label LABEL_502:
                    v399 = NativeSupport.raw(a1, v556, Pl.class);
                    // label LABEL_342:
                    if (v399 == 0) {
                        // goto LABEL_722;
                    }
                    // goto LABEL_446;
                    v397 = NativeSupport.exceptionOccurred();
                    // label LABEL_340:
                    v141 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_721;
                    }
                    v399 = NativeSupport.raw(a1, v397, Pl.class);
                    // goto LABEL_342;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    if (v371 != 0) {
                        Throw(v371);
                    } else {
                        v512 = env;
                        if (NullPointerException.class == 0) {
                            v374 = NativeSupport.raw(a1);
                            // goto LABEL_322;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                }
                // label LABEL_321:
                v374 = NativeSupport.exceptionOccurred();
                // goto LABEL_322;
                // goto LABEL_398;
                v474 = NativeSupport.raw(a1);
                // goto LABEL_493;
                // label LABEL_373:
                v354 = NativeSupport.raw(a1);
                // goto LABEL_299;
            }
            // goto LABEL_59;
            // goto LABEL_103;
            // label LABEL_59:
            v47 = NativeSupport.exceptionOccurred();
            // goto LABEL_60;
            // label LABEL_103:
            v139 = NativeSupport.exceptionOccurred();
            // label LABEL_105:
            v141 = env;
            if (Pl.class == 0) {
                // goto LABEL_721;
            }
            if ((NativeSupport.raw(a1, v139, Pl.class)) == 0) {
                // goto LABEL_722;
            }
            // label LABEL_107:
            if (((int)(NativeSupport.raw(14402, v797))) != 0) {
                // goto LABEL_108;
            }
            if (Object.class == 0) {
                // goto LABEL_122;
            }
            if (lookup == 0) {
                // goto LABEL_122;
            }
            v160 = Object.lookup();
            // goto LABEL_122;
            v143 = env;
            if (Class.class == 0) {
                // goto LABEL_142;
            }
            v162 = NativeSupport.raw(a1, 3, Class.class, 0);
            v143 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_142;
            }
            NativeSupport.raw(a1, v162, 0, MethodHandles.Lookup.class);
            v143 = env;
            if (String.class == 0) {
                // goto LABEL_142;
            }
            NativeSupport.raw(a1, v162, 1, String.class);
            v143 = env;
            if (MethodType.class == 0) {
                // goto LABEL_142;
            }
            NativeSupport.raw(a1, v162, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_122;
            }
            v169 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_122;
            }
            // goto LABEL_122;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_122;
            }
            v171 = env;
            if (self.findStatic == 0) {
                v158 = NativeSupport.raw(a1);
                // goto LABEL_143;
            }
            v777 = NativeSupport.raw(a1, aBxes);
            v160.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_122:
                v158 = NativeSupport.exceptionOccurred();
                // goto LABEL_143;
            }
            v176 = env;
            v177 = NativeSupport.raw(a1, 3, Class.class, 0, v777, v169, MethodHandles.Lookup.class);
            v176 = env;
            NativeSupport.raw(a1, v177, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_141:
                v189 = NativeSupport.exceptionOccurred();
                // goto LABEL_235;
            }
            v182 = env;
            if (Long.TYPE == 0) {
                v189 = NativeSupport.raw(a1);
                // goto LABEL_235;
            }
            v184 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v177[1] = v184;
            v177[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_141;
            }
            v188 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_141;
            }
            v176 = env;
            v278 = NativeSupport.raw(a1, 3, Object.class, 0, v177);
            v278[0] = v160;
            v278[1] = "a";
            v278[2] = v188;
            v797 = InternalUtil.invokeMethodHandle();
            v797 = InternalUtil.spreadOf();
            v284 = NewGlobalRef(v797);
            v797 = sub_46EF4360ED20(a1, 14402, v284);
            // label LABEL_108:
            v143 = env;
            v144 = NativeSupport.raw(a1, 3, Object.class, 0);
            v144[0] = v139;
            if (Long.class == 0) {
                // goto LABEL_122;
            }
            if (Long.class == 0) {
                // goto LABEL_122;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_122;
            }
            v150 = Long.valueOf();
            v144[1] = v150;
            if (NativeSupport.hasException()) {
                // goto LABEL_122;
            }
            v151 = Long.valueOf();
            v144[2] = v151;
            if (NativeSupport.hasException()) {
                // goto LABEL_122;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_122;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_122;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_122;
            }
            v155 = InternalUtil.invokeSpread();
            v157 = env;
            if (NativeSupport.hasException()) {
                v158 = NativeSupport.raw(a1);
                // goto LABEL_143;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_122;
            }
            if (v155 != 0) {
                Throw(v155);
                // goto LABEL_122;
            }
            v275 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_122;
            v158 = NativeSupport.raw(a1);
            // label LABEL_143:
            v141 = env;
            if ((NativeSupport.raw(a1, v158, Pl.class)) != 0) {
                // label LABEL_145:
                if (((int)(NativeSupport.raw(14406, v797))) != 0) {
                    // goto LABEL_146;
                }
                v208 = Object.lookup();
                return false;
                v210 = new Class[3];
                v210[0] = MethodHandles.Lookup.class;
                v210[1] = String.class;
                v210[2] = MethodType.class;
                v217 = MethodType.methodType();
                return false;
                v208.findStatic();
                return false;
                v222 = new Class[3];
                v225 = env;
                NativeSupport.raw(a1, v222, 0, Object.class);
                v222[1] = Long.TYPE;
                v222[2] = Long.TYPE;
                v233 = MethodType.methodType();
                v235 = new Object[3];
                v235[0] = v208;
                v235[1] = "a";
                v235[2] = v233;
                v797 = InternalUtil.invokeMethodHandle();
                v797 = InternalUtil.spreadOf();
                v241 = NewGlobalRef(v797);
                // goto LABEL_185;
            }
            // label LABEL_722:
            v204 = env;
            // goto LABEL_723;
            // label LABEL_721:
            NativeSupport.raw(a1);
            // goto LABEL_722;
            // label LABEL_142:
            v158 = NativeSupport.raw(a1);
            // goto LABEL_143;
            // goto LABEL_141;
            v189 = NativeSupport.raw(a1);
            // label LABEL_235:
            if ((v189 instanceof v222) != 0) {
                // goto LABEL_145;
            }
            // goto LABEL_722;
            // label LABEL_578:
            v203 = NativeSupport.exceptionOccurred();
            // label LABEL_156:
            v204 = env;
            // label LABEL_723:
            NativeSupport.raw(a1, v203);
            return false;
            // label LABEL_104:
            v139 = NativeSupport.raw(a1);
            // goto LABEL_105;
        }
        if (Object.class == 0) {
            // goto LABEL_59;
        }
        if (lookup == 0) {
            // goto LABEL_59;
        }
        v798 = Object.lookup();
        // goto LABEL_59;
        v91 = env;
        if (Class.class == 0) {
            // goto LABEL_217;
        }
        v246 = NativeSupport.raw(a1, 3, Class.class, 0);
        v91 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_217;
        }
        NativeSupport.raw(a1, v246, 0, MethodHandles.Lookup.class);
        v91 = env;
        if (String.class == 0) {
            // goto LABEL_217;
        }
        NativeSupport.raw(a1, v246, 1, String.class);
        v91 = env;
        if (MethodType.class == 0) {
            // goto LABEL_217;
        }
        NativeSupport.raw(a1, v246, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_59;
        }
        v252 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_59;
        }
        // goto LABEL_59;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_59;
        }
        v102 = env;
        v781 = NativeSupport.raw(a1, aBxes);
        v800 = v798.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_59;
        }
        if (z1.class == 0) {
            // goto LABEL_59;
        }
        v91 = env;
        v255 = NativeSupport.raw(a1, 3, Class.class, 0, v781, v252, MethodHandles.Lookup.class);
        v91 = env;
        NativeSupport.raw(a1, v255, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_59;
        }
        v109 = env;
        v261 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v255[1] = v261;
        v255[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_59;
        }
        v265 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_59;
        }
        v91 = env;
        v267 = NativeSupport.raw(a1, 3, Object.class, 0, v255);
        v267[0] = v798;
        v267[1] = "\u00c5";
        v267[2] = v265;
        if (InternalUtil.class == 0) {
            // goto LABEL_59;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_59;
        }
        v797 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_59;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_59;
        }
        v797 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_59;
        }
        v273 = NewGlobalRef(v797);
        v797 = sub_46EF4360ED20(a1, 14399, v273);
        // goto LABEL_89;
        // goto LABEL_217;
        // goto LABEL_225;
        // goto LABEL_217;
        // label LABEL_218:
        v47 = NativeSupport.raw(a1);
        // goto LABEL_60;
    }

    // native EA: 0x46ef418cc990  ((La/C0K;[ZJ)V)
    // lift confidence: low
    private void lambda$submit$1(C0K arg0, boolean[] arg1, long arg2) {
            String v14;
            long v16;
            int v20;
            long v24;
            long v25;
            long v26;
            long v35;

        if (arg0 == 0) {
            // goto LABEL_28;
        }
        if (arg1 == 0) {
            // goto LABEL_28;
        }
        if (arg1.length <= 0) {
            // label LABEL_29:
            return;
        }
        v14 = GetPrimitiveArrayCritical(arg1, 0);
        ReleasePrimitiveArrayCritical(arg1, v14, 2);
        v16 = *v14;
        v35 = 2;
        v20 = new Object[3];
        v35 = *((v20) + 1);
        // goto LABEL_28;
        v20[0] = /*value unresolved*/ null;
        v24 = Long.valueOf(*v14);
        *v14[0] = /*value unresolved*/ null;
        v25 = arg0.FP();
        v26 = arg0.FP();
        if ((arg0.FP()) == 0) {
            // label LABEL_28:
            // goto LABEL_29;
        }
        v26[0] = /*value unresolved*/ null;
        self.V(arg0.FP());
        return;
        // goto LABEL_28;
    }

    // native EA: 0x46ef418ccef0  (([ZLa/C0K;J)Z)
    // lift confidence: low
    private boolean lambda$submit$0(boolean[] arg0, C0K arg1, long arg2) {
            long v13;
            long v18;
            byte v28;

        v13 = arg2 ^ uS.b;
        v18 = Long.valueOf(v13 ^ 0x101BA89335DD);
        // [invalid target] v13 ^ 0x101BA89335DD[0] = /*value unresolved*/ null;
        if (arg1 == 0) {
            // goto LABEL_21;
        }
        arg1[0] = /*value unresolved*/ null;
        if ((((int)arg0) < arg0.length) && (((int)arg0) >= 0)) {
            v28 = self.q(arg1);
            NativeSupport.setByteArrayRegion(arg0, (int)arg0, 1, v28);
            return false;
        }
        // goto LABEL_22;
        // label LABEL_21:
        // label LABEL_22:
    }

    // native EA: 0x46ef418cd2f0  ((JLa/wX;La/zj;La/C01;S)Z)
    // lift confidence: low
    private boolean lambda$fill$1(long arg0, wX arg1, zj arg2, C01 arg3, short arg4) {
            long v22;
            long v26;
            long v28;

        v28 = 3;
        if (arg3 == 0) {
            // goto LABEL_21;
        }
        arg3[0] = /*value unresolved*/ null;
        if (arg2 == 0) {
            // goto LABEL_21;
        }
        arg2[0] = /*value unresolved*/ null;
        if (arg1 == 0) {
            // goto LABEL_21;
        }
        arg1[0] = /*value unresolved*/ null;
        v22 = Long.valueOf(((arg4 | ((long)(arg0 << 16))) ^ uS.b) ^ 0x976A15BDF19);
        // [invalid target] ((arg4 | ((long)(arg0 << 16))) ^ uS.b) ^ 0x976A15BDF19[0] = /*value unresolved*/ null;
        v26 = self.D(((arg4 | ((long)(arg0 << 16))) ^ uS.b) ^ 0x976A15BDF19);
        return false;
        // label LABEL_21:
    }

    // native EA: 0x46ef418cd720  ((JLa/wX;)Z)
    // lift confidence: medium
    private static boolean lambda$fill$0(long arg0, wX arg1) {
            long v10;
            long v15;
            long v16;
            long v20;
            long v23;
            long v28;
            long v29;
            long v33;
            long v36;
            long v42;
            long v43;
            long v47;
            long v50;
            long v55;
            long v56;
            long v60;
            long v63;
            long v66;
            long v74;
            long v78;
            long v84;
            long v87;
            long v89;
            long v95;
            long v97;
            long v99;
            long v102;
            long v107;
            long v113;
            long v116;
            long v124;
            long v126;
            long v130;
            long v132;
            long v134;
            long v137;
            long v142;
            long v148;
            long v151;
            long v160;
            long v162;
            long v166;
            long v168;
            long v170;
            long v176;
            long v184;
            long v191;
            long v194;
            long v196;
            long v200;
            long v212;
            long v214;

        if (((int)(NativeSupport.raw(14403, v212))) == 0) {
            v63 = Object.lookup();
            v66 = new Class[3];
            v66[0] = MethodHandles.Lookup.class;
            v66[1] = String.class;
            v66[2] = MethodType.class;
            v74 = MethodType.methodType();
            v214 = v63.findStatic();
            return false;
            v78 = new Class[2];
            v84 = GetStaticObjectField(Long.class);
            v78[0] = v84;
            v78[1] = Long.TYPE;
            v87 = MethodType.methodType();
            v89 = new Object[3];
            v89[0] = v63;
            v89[1] = "A";
            v89[2] = v87;
            v212 = InternalUtil.invokeMethodHandle();
            v212 = InternalUtil.spreadOf();
            v95 = NewGlobalRef(v212);
            v212 = sub_46EF4360ED20(a1, 14403, v95);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(14404, v212))) == 0) {
            v97 = Object.lookup();
            return false;
            v99 = new Class[3];
            v102 = env;
            NativeSupport.raw(a1, v99, 0, MethodHandles.Lookup.class);
            v99[1] = String.class;
            v99[2] = MethodType.class;
            v107 = MethodType.methodType();
            v97.findStatic();
            return false;
            v113 = new Class[3];
            v116 = env;
            NativeSupport.raw(a1, v113, 0, Object.class);
            v113[1] = Long.TYPE;
            v113[2] = Long.TYPE;
            v124 = MethodType.methodType();
            v126 = new Object[3];
            v126[0] = v97;
            v126[1] = "\u00c5";
            v126[2] = v124;
            v212 = InternalUtil.invokeMethodHandle();
            v212 = InternalUtil.spreadOf();
            v130 = NewGlobalRef(v212);
            v212 = sub_46EF4360ED20(a1, 14404, v130);
        }
        v23 = new Object[3];
        v23[0] = v20;
        v28 = Long.valueOf();
        v23[1] = v28;
        v29 = Long.valueOf();
        v23[2] = v29;
        v33 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(14405, v212))) == 0) {
            v132 = Object.lookup();
            return false;
            v134 = new Class[3];
            v137 = env;
            NativeSupport.raw(a1, v134, 0, MethodHandles.Lookup.class);
            v134[1] = String.class;
            v134[2] = MethodType.class;
            v142 = MethodType.methodType();
            v214 = v132.findStatic();
            return false;
            v148 = new Class[4];
            v148[0] = Object.class;
            v151 = env;
            NativeSupport.raw(a1, v148, 1, Object.class);
            v148[2] = Long.TYPE;
            v148[3] = Long.TYPE;
            v160 = MethodType.methodType();
            v162 = new Object[3];
            v162[0] = v132;
            v162[1] = "\u00c5";
            v162[2] = v160;
            v212 = InternalUtil.invokeMethodHandle();
            v212 = InternalUtil.spreadOf();
            v166 = NewGlobalRef(v212);
            v212 = sub_46EF4360ED20(a1, 14405, v166);
        }
        v36 = new Object[4];
        v36[0] = v33;
        v36[1] = arg1;
        v42 = Long.valueOf();
        v36[2] = v42;
        v43 = Long.valueOf();
        v36[3] = v43;
        v47 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(14407, v212))) == 0) {
            v168 = Object.lookup();
            return false;
            v170 = new Class[3];
            v170[0] = MethodHandles.Lookup.class;
            v170[1] = String.class;
            v170[2] = MethodType.class;
            v176 = MethodType.methodType();
            return false;
            v168.findStatic();
            v184 = new Class[3];
            v184[0] = Object.class;
            v191 = GetStaticObjectField(Long.class);
            v184[1] = v191;
            v184[2] = Long.TYPE;
            v194 = MethodType.methodType();
            v196 = new Object[3];
            v196[0] = v168;
            v196[1] = "a";
            v196[2] = v194;
            v212 = InternalUtil.invokeMethodHandle();
            v212 = InternalUtil.spreadOf();
            v200 = NewGlobalRef(v212);
            v212 = sub_46EF4360ED20(a1, 14407, v200);
        }
        v50 = new Object[3];
        v50[0] = v47;
        v55 = Long.valueOf();
        v50[1] = v55;
        v56 = Long.valueOf();
        v50[2] = v56;
        v60 = InternalUtil.invokeSpread();
        v60.booleanValue();
    }

    // native EA: 0x46ef418cf9a0  ((La/wX;[ZJ)V)
    // lift confidence: low
    private void lambda$click$2(wX arg0, boolean[] arg1, long arg2) {
            String v13;
            long v15;
            int v19;
            long v23;
            long v34;

        if (arg1.length <= 0) {
            // label LABEL_26:
            return;
        }
        v13 = GetPrimitiveArrayCritical(arg1, 0);
        ReleasePrimitiveArrayCritical(arg1, v13, 2);
        return;
        v15 = *v13;
        v34 = 2;
        v19 = new Object[3];
        v34 = *((v19) + 1);
        v19[0] = /*value unresolved*/ null;
        v23 = Long.valueOf(*v13);
        *v13[0] = /*value unresolved*/ null;
        arg0[0] = /*value unresolved*/ null;
        self.V(arg0);
        return;
        // goto LABEL_26;
    }

    // native EA: 0x46ef418cfe70  (([ZLa/wX;ILa/lz;La/lk;ILa/C01;)Z)
    // lift confidence: low
    private boolean lambda$click$1(boolean[] arg0, wX arg1, int arg2, lz arg3, lk arg4, int arg5, C01 arg6) {
            long v16;
            long v21;
            byte v35;

        v16 = ((arg5 | (((long)arg2) << 32)) ^ uS.b) ^ 0x4E40FA370CC5;
        v21 = Long.valueOf(v16);
        v16[0] = /*value unresolved*/ null;
        if (arg6 == 0) {
            // goto LABEL_27;
        }
        arg6[0] = /*value unresolved*/ null;
        if (arg4 == 0) {
            // goto LABEL_27;
        }
        arg4[0] = /*value unresolved*/ null;
        if (arg3 == 0) {
            // goto LABEL_27;
        }
        arg3[0] = /*value unresolved*/ null;
        if (arg1 == 0) {
            // goto LABEL_27;
        }
        arg1[0] = /*value unresolved*/ null;
        if ((((int)arg0) < arg0.length) && (((int)arg0) >= 0)) {
            v35 = self.W(arg1);
            NativeSupport.setByteArrayRegion(arg0, (int)arg0, 1, v35);
            return false;
        }
        // goto LABEL_28;
        // label LABEL_27:
        // label LABEL_28:
    }

    // native EA: 0x46ef418d0410  ((La/wX;JLa/lk;)Z)
    // lift confidence: low
    private boolean lambda$click$0(wX arg0, long arg1, lk arg2) {
            long v18;
            long v24;
            long v26;

        v26 = 2;
        if (arg2 == 0) {
            // goto LABEL_19;
        }
        arg2[0] = /*value unresolved*/ null;
        v18 = Long.valueOf((arg1 ^ uS.b) ^ 0x30DA1211FAD0);
        // [invalid target] (arg1 ^ uS.b) ^ 0x30DA1211FAD0[0] = /*value unresolved*/ null;
        arg0[0] = /*value unresolved*/ null;
        v24 = self.z(arg0);
        return false;
        // goto LABEL_19;
    }

    // native EA: 0x46ef418d07d0  ((JLa/GJ;La/iq;)Z)
    // lift confidence: low
    private static boolean lambda$visibleClick$0(long arg0, GJ arg1, iq arg2) {
            long v11;
            long v12;
            long v18;
            long v19;
            long v23;
            long v25;
            long v26;
            long v28;
            long v30;
            long v37;
            long v39;
            long v43;
            long v48;
            long v49;
            long v53;
            long v55;
            long v61;
            long v64;
            long v66;
            long v72;
            long v73;
            long v77;
            long v78;
            long v82;
            long v84;
            long v91;
            long v96;
            long v99;
            long v107;
            long v109;
            long v115;
            byte v116;
            long v118;
            long v123;

        if (((int)(NativeSupport.raw(14409, v123))) != 0) {
            // goto LABEL_5;
        }
        if (Object.class == 0) {
            // goto LABEL_19;
        }
        if (lookup == 0) {
            // goto LABEL_19;
        }
        v28 = Object.lookup();
        // goto LABEL_19;
        v11 = env;
        if (Class.class == 0) {
            // goto LABEL_45;
        }
        v30 = NativeSupport.raw(a1, 3, Class.class, 0);
        v11 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_45;
        }
        NativeSupport.raw(a1, v30, 0, MethodHandles.Lookup.class);
        v11 = env;
        if (String.class == 0) {
            // goto LABEL_45;
        }
        NativeSupport.raw(a1, v30, 1, String.class);
        v11 = env;
        if (MethodType.class == 0) {
            // goto LABEL_45;
        }
        NativeSupport.raw(a1, v30, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_19;
        }
        v37 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        // goto LABEL_19;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_19;
        }
        v39 = env;
        v118 = NativeSupport.raw(a1, aBxes);
        v28.findStatic();
        // goto LABEL_19;
        v11 = env;
        if (Class.class == 0) {
            // goto LABEL_45;
        }
        v43 = NativeSupport.raw(a1, 3, Class.class, 0, v118, v37);
        v11 = env;
        if (Object.class == 0) {
            // goto LABEL_45;
        }
        NativeSupport.raw(a1, v43, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_19;
        }
        v48 = env;
        if (Long.TYPE == 0) {
            // label LABEL_93:
            v26 = NativeSupport.raw(a1);
            // goto LABEL_46;
        }
        v49 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v43[1] = v49;
        v43[2] = Long.TYPE;
        // label LABEL_19:
        // goto LABEL_46;
        v11 = env;
        if (Object.class == 0) {
            // label LABEL_45:
            v26 = NativeSupport.raw(a1);
            // goto LABEL_46;
        }
        v55 = NativeSupport.raw(a1, 3, Object.class, 0, v43);
        v55[0] = v28;
        v55[1] = "\u00c5";
        v55[2] = v53;
        if (InternalUtil.class == 0) {
            // goto LABEL_19;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_19;
        }
        v123 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_19;
        }
        v123 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v61 = NewGlobalRef(v123);
        v123 = sub_46EF4360ED20(a1, 14409, v61);
        // label LABEL_5:
        v11 = env;
        v12 = NativeSupport.raw(a1, 3, Object.class, 0);
        v12[0] = arg1;
        v18 = Long.valueOf();
        v12[1] = v18;
        v19 = Long.valueOf();
        v12[2] = v19;
        v23 = InternalUtil.invokeSpread();
        v25 = env;
        if (NativeSupport.hasException()) {
            v26 = NativeSupport.raw(a1);
            // goto LABEL_46;
        }
        v116 = NativeSupport.raw(a1);
        v48 = env;
        if (v116 == 0) {
            NativeSupport.raw(a1, arg2, v23);
            return false;
        }
        // goto LABEL_93;
        // goto LABEL_19;
        // goto LABEL_45;
        v26 = NativeSupport.raw(a1);
        // label LABEL_46:
        v64 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_61;
        }
        if ((NativeSupport.raw(a1, v26, Pl.class)) == 0) {
            // label LABEL_61:
            v78 = env;
            // goto LABEL_62;
        }
        if (((int)(NativeSupport.raw(14411, v123))) == 0) {
            v82 = Object.lookup();
            return false;
            v84 = new Class[3];
            v84[0] = MethodHandles.Lookup.class;
            v84[1] = String.class;
            v84[2] = MethodType.class;
            v91 = MethodType.methodType();
            return false;
            v82.findStatic();
            return false;
            v96 = new Class[3];
            v99 = env;
            NativeSupport.raw(a1, v96, 0, Object.class);
            v96[1] = Long.TYPE;
            v96[2] = Long.TYPE;
            v107 = MethodType.methodType();
            v109 = new Object[3];
            v109[0] = v82;
            v109[1] = "a";
            v109[2] = v107;
            v123 = InternalUtil.invokeMethodHandle();
            v123 = InternalUtil.spreadOf();
            v115 = NewGlobalRef(v123);
            v123 = sub_46EF4360ED20(a1, 14411, v115);
        }
        v66 = new Object[3];
        v66[0] = v26;
        v72 = Long.valueOf();
        v66[1] = v72;
        v73 = Long.valueOf();
        v66[2] = v73;
        v77 = InternalUtil.invokeSpread();
        if (v77 != 0) {
            v78 = env;
            // label LABEL_62:
            NativeSupport.raw(a1, v77);
            return false;
        }
    }

    // native EA: 0x46ef418d1a90  ((ILa/lz;La/C01;IS)Z)
    // lift confidence: low
    private boolean lambda$pour$1(int arg0, lz arg1, C01 arg2, int arg3, short arg4) {
            long v21;
            long v25;
            long v27;

        v27 = 2;
        if (arg2 == 0) {
            // goto LABEL_19;
        }
        arg2[0] = /*value unresolved*/ null;
        if (arg1 == 0) {
            // goto LABEL_19;
        }
        arg1[0] = /*value unresolved*/ null;
        v21 = Long.valueOf((((arg4 | (((long)arg0) << 32)) | ((int)(arg3 << 16))) ^ uS.b) ^ 0x6592D4D6C8A5);
        // [invalid target] (((arg4 | (((long)arg0) << 32)) | ((int)(arg3 << 16))) ^ uS.b) ^ 0x6592D4D6C8A5[0] = /*value unresolved*/ null;
        v25 = self.V((((arg4 | (((long)arg0) << 32)) | ((int)(arg3 << 16))) ^ uS.b) ^ 0x6592D4D6C8A5);
        return false;
        // label LABEL_19:
    }

    // native EA: 0x46ef418d1e60  ((JLa/wX;)Z)
    // lift confidence: low
    private static boolean lambda$pour$0(long arg0, wX arg1) {
            long v10;
            long v15;
            long v16;
            long v20;
            long v23;
            long v24;
            long v30;
            long v31;
            long v35;
            long v37;
            long v39;
            long v41;
            long v44;
            long v52;
            long v59;
            long v65;
            long v68;
            long v70;
            long v76;
            long v78;
            long v81;
            long v82;
            long v84;
            long v86;
            long v92;
            long v93;
            long v97;
            long v98;
            long v102;
            long v104;
            long v111;
            long v116;
            long v119;
            long v127;
            long v129;
            long v135;
            long v137;
            long v138;
            long v145;
            long v149;
            long v152;
            long v156;
            long v159;
            long v162;
            long v164;
            long v170;
            long v173;
            long v179;
            long v180;
            long v184;
            long v188;
            long v194;
            long v195;
            long v199;
            long v203;
            long v209;
            long v210;
            long v214;
            long v217;
            long v219;
            long v225;
            long v231;
            long v236;
            long v240;
            long v242;
            long v248;
            long v251;
            long v253;
            long v259;
            long v265;
            long v268;
            long v273;
            long v277;
            long v279;
            long v285;
            long v287;
            long v289;
            long v295;
            long v303;
            long v309;
            long v312;
            long v314;
            long v320;
            long v325;
            long v328;
            long v330;
            long v335;
            long v336;
            long v337;

        if (((int)(NativeSupport.raw(14412, v335))) == 0) {
            v41 = Object.lookup();
            v44 = new Class[3];
            v44[0] = MethodHandles.Lookup.class;
            v44[1] = String.class;
            v44[2] = MethodType.class;
            v52 = MethodType.methodType();
            v41.findStatic();
            v59 = new Class[2];
            v65 = GetStaticObjectField(Long.class);
            v59[0] = v65;
            v59[1] = Long.TYPE;
            v68 = MethodType.methodType();
            v70 = new Object[3];
            v70[0] = v41;
            v70[1] = "a";
            v70[2] = v68;
            v335 = InternalUtil.invokeMethodHandle();
            v335 = InternalUtil.spreadOf();
            v76 = NewGlobalRef(v335);
            v335 = sub_46EF4360ED20(a1, 14412, v76);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v20.booleanValue();
        if (((int)(NativeSupport.raw(14413, v335))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_59;
            }
            if (lookup == 0) {
                // goto LABEL_59;
            }
            v78 = Object.lookup();
            // goto LABEL_59;
            v137 = env;
            if (Class.class == 0) {
                // goto LABEL_263;
            }
            v138 = NativeSupport.raw(a1, 3, Class.class, 0);
            v137 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_263;
            }
            NativeSupport.raw(a1, v138, 0, MethodHandles.Lookup.class);
            v137 = env;
            if (String.class == 0) {
                // goto LABEL_263;
            }
            NativeSupport.raw(a1, v138, 1, String.class);
            v137 = env;
            if (MethodType.class == 0) {
                // goto LABEL_263;
            }
            NativeSupport.raw(a1, v138, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_59;
            }
            v145 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            if (uS.class == 0) {
                // goto LABEL_59;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_59;
            }
            v149 = env;
            if (self.findStatic == 0) {
                // goto LABEL_264;
            }
            v325 = NativeSupport.raw(a1, aBxes);
            v336 = v78.findStatic();
            // goto LABEL_59;
            v137 = env;
            if (Class.class == 0) {
                // goto LABEL_263;
            }
            v152 = NativeSupport.raw(a1, 2, Class.class, 0, v325, v145);
            if (Long.class == 0) {
                // goto LABEL_59;
            }
            v156 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_265;
            }
            v159 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v152[0] = v159;
            v152[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_59;
            }
            v162 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            v137 = env;
            if (Object.class == 0) {
                // goto LABEL_263;
            }
            v164 = NativeSupport.raw(a1, 3, Object.class, 0, v152);
            v164[0] = v78;
            v164[1] = "A";
            v164[2] = v162;
            if (InternalUtil.class == 0) {
                // goto LABEL_59;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_59;
            }
            v335 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_59;
            }
            v335 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            v170 = NewGlobalRef(v335);
            v335 = sub_46EF4360ED20(a1, 14413, v170);
        }
        v23 = env;
        if (Object.class != 0) {
            v24 = NativeSupport.raw(a1, 2, Object.class, 0);
            v30 = Long.valueOf();
            v24[0] = v30;
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            v31 = Long.valueOf();
            v24[1] = v31;
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_59;
            }
            v35 = InternalUtil.invokeSpread();
            v37 = env;
            if (NativeSupport.hasException()) {
                // label LABEL_28:
                v39 = NativeSupport.raw(a1);
                // label LABEL_60:
                v81 = env;
                if ((NativeSupport.raw(a1, v39, Pl.class)) == 0) {
                    // goto LABEL_65;
                }
                // goto LABEL_69;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_59;
            }
            if (((int)(NativeSupport.raw(14418, v335))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_59;
                }
                if (lookup == 0) {
                    // goto LABEL_59;
                }
                v217 = Object.lookup();
                // goto LABEL_59;
                v137 = env;
                if (Class.class == 0) {
                    // goto LABEL_263;
                }
                v219 = NativeSupport.raw(a1, 3, Class.class, 0);
                v137 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_263;
                }
                NativeSupport.raw(a1, v219, 0, MethodHandles.Lookup.class);
                v137 = env;
                if (String.class == 0) {
                    // goto LABEL_263;
                }
                NativeSupport.raw(a1, v219, 1, String.class);
                v137 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_263;
                }
                NativeSupport.raw(a1, v219, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_59;
                }
                v225 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_59;
                }
                if (uS.class == 0) {
                    // goto LABEL_59;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_59;
                }
                v149 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_264;
                }
                v328 = NativeSupport.raw(a1, aBxes);
                v217.findStatic();
                // goto LABEL_59;
                v137 = env;
                if (Class.class == 0) {
                    // goto LABEL_263;
                }
                v231 = NativeSupport.raw(a1, 3, Class.class, 0, v328, v225);
                v137 = env;
                if (Object.class == 0) {
                    // goto LABEL_263;
                }
                NativeSupport.raw(a1, v231, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_59;
                }
                v156 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_265;
                }
                v236 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v231[1] = v236;
                v231[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_59;
                }
                v240 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_59;
                }
                v137 = env;
                if (Object.class == 0) {
                    // goto LABEL_263;
                }
                v242 = NativeSupport.raw(a1, 3, Object.class, 0, v231);
                v242[0] = v217;
                v242[1] = "\u00c5";
                v242[2] = v240;
                if (InternalUtil.class == 0) {
                    // goto LABEL_59;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_59;
                }
                v335 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_59;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_59;
                }
                v335 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_59;
                }
                v248 = NewGlobalRef(v335);
                v335 = sub_46EF4360ED20(a1, 14418, v248);
            }
            v137 = env;
            if (Object.class == 0) {
                // goto LABEL_263;
            }
            v173 = NativeSupport.raw(a1, 3, Object.class, 0, v24);
            v173[0] = v35;
            if (Long.class == 0) {
                // goto LABEL_59;
            }
            if (Long.class == 0) {
                // goto LABEL_59;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_59;
            }
            v179 = Long.valueOf();
            v173[1] = v179;
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            v180 = Long.valueOf();
            v173[2] = v180;
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_59;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_59;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_59;
            }
            v184 = InternalUtil.invokeSpread();
            v37 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_28;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_59;
            }
            if (((int)(NativeSupport.raw(14423, v335))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_59;
                }
                if (lookup == 0) {
                    // goto LABEL_59;
                }
                v251 = Object.lookup();
                // goto LABEL_59;
                v137 = env;
                if (Class.class == 0) {
                    // goto LABEL_263;
                }
                v253 = NativeSupport.raw(a1, 3, Class.class, 0);
                v137 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_263;
                }
                NativeSupport.raw(a1, v253, 0, MethodHandles.Lookup.class);
                v137 = env;
                if (String.class == 0) {
                    // goto LABEL_263;
                }
                NativeSupport.raw(a1, v253, 1, String.class);
                v137 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_263;
                }
                NativeSupport.raw(a1, v253, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_59;
                }
                v259 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_59;
                }
                if (uS.class == 0) {
                    // goto LABEL_59;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_59;
                }
                v149 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_264;
                }
                v330 = NativeSupport.raw(a1, aBxes);
                v337 = v251.findStatic();
                // goto LABEL_59;
                v137 = env;
                if (Class.class == 0) {
                    // goto LABEL_263;
                }
                v265 = NativeSupport.raw(a1, 4, Class.class, 0, v330, v259);
                v137 = env;
                if (Object.class == 0) {
                    // goto LABEL_263;
                }
                NativeSupport.raw(a1, v265, 0, Object.class);
                v268 = env;
                NativeSupport.raw(a1, v265, 1, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_59;
                }
                v156 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_265;
                }
                v273 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v265[2] = v273;
                v265[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_59;
                }
                v277 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_59;
                }
                v137 = env;
                if (Object.class == 0) {
                    // goto LABEL_263;
                }
                v279 = NativeSupport.raw(a1, 3, Object.class, 0, v265);
                v279[0] = v251;
                v279[1] = "\u00c5";
                v279[2] = v277;
                if (InternalUtil.class == 0) {
                    // goto LABEL_59;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_59;
                }
                v335 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_59;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_59;
                }
                v335 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_59;
                }
                v285 = NewGlobalRef(v335);
                v335 = sub_46EF4360ED20(a1, 14423, v285);
            }
            v137 = env;
            if (Object.class == 0) {
                // goto LABEL_263;
            }
            v188 = NativeSupport.raw(a1, 4, Object.class, 0, v173);
            v188[0] = v184;
            v188[1] = arg1;
            if (Long.class == 0) {
                // goto LABEL_59;
            }
            if (Long.class == 0) {
                // goto LABEL_59;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_59;
            }
            v194 = Long.valueOf();
            v188[2] = v194;
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            v195 = Long.valueOf();
            v188[3] = v195;
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_59;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_59;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_59;
            }
            v199 = InternalUtil.invokeSpread();
            v37 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_28;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_59;
            }
            if (((int)(NativeSupport.raw(14427, v335))) != 0) {
                // goto LABEL_162;
            }
            if (Object.class == 0) {
                // goto LABEL_59;
            }
            if (lookup == 0) {
                // goto LABEL_59;
            }
            v287 = Object.lookup();
            // goto LABEL_59;
            v137 = env;
            if (Class.class == 0) {
                // goto LABEL_263;
            }
            v289 = NativeSupport.raw(a1, 3, Class.class, 0);
            v137 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_263;
            }
            NativeSupport.raw(a1, v289, 0, MethodHandles.Lookup.class);
            v137 = env;
            if (String.class == 0) {
                // goto LABEL_263;
            }
            NativeSupport.raw(a1, v289, 1, String.class);
            v137 = env;
            if (MethodType.class == 0) {
                // goto LABEL_263;
            }
            NativeSupport.raw(a1, v289, 2, MethodType.class);
            // label LABEL_59:
            v39 = NativeSupport.exceptionOccurred();
            // goto LABEL_60;
            v149 = env;
            NativeSupport.raw(a1, aBxes);
            v336 = v287.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_59;
            }
            if (Boolean.class == 0) {
                // goto LABEL_59;
            }
            v156 = env;
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v137 = env;
            if (Class.class == 0) {
                // goto LABEL_263;
            }
            v303 = NativeSupport.raw(a1, 3, Class.class, 0);
            v137 = env;
            if (Object.class == 0) {
                // goto LABEL_263;
            }
            NativeSupport.raw(a1, v303, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_59;
            }
            v156 = env;
            v309 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v303[1] = v309;
            v303[2] = Long.TYPE;
            v312 = MethodType.class.method();
            v137 = env;
            if (Object.class == 0) {
                // goto LABEL_263;
            }
            v314 = NativeSupport.raw(a1, 3, Object.class, 0, v303, v295);
            v314[0] = v287;
            v314[1] = "a";
            v314[2] = v312;
            v335 = InternalUtil.invokeMethodHandle();
            v335 = InternalUtil.spreadOf();
            v320 = NewGlobalRef(v335);
            v335 = sub_46EF4360ED20(a1, 14427, v320);
            // label LABEL_162:
            v137 = env;
            v203 = NativeSupport.raw(a1, 3, Object.class, 0, v188);
            v203[0] = v199;
            v209 = Long.valueOf();
            v203[1] = v209;
            v210 = Long.valueOf();
            v203[2] = v210;
            v214 = InternalUtil.invokeSpread();
            v214.booleanValue();
            return false;
            // goto LABEL_59;
            // label LABEL_263:
            v39 = NativeSupport.raw(a1);
            // goto LABEL_60;
            // goto LABEL_59;
            // label LABEL_265:
            v39 = NativeSupport.raw(a1);
            // goto LABEL_60;
            // label LABEL_264:
            v39 = NativeSupport.raw(a1);
            // goto LABEL_60;
            v82 = NativeSupport.exceptionOccurred();
        } else {
            v82 = NativeSupport.raw(a1);
        }
        v84 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v82, Pl.class)) != 0) {
                // label LABEL_69:
                if (((int)(NativeSupport.raw(14430, v335))) == 0) {
                    v102 = Object.lookup();
                    return false;
                    v104 = new Class[3];
                    v104[0] = MethodHandles.Lookup.class;
                    v104[1] = String.class;
                    v104[2] = MethodType.class;
                    v111 = MethodType.methodType();
                    return false;
                    v102.findStatic();
                    return false;
                    v116 = new Class[3];
                    v119 = env;
                    NativeSupport.raw(a1, v116, 0, Object.class);
                    v116[1] = Long.TYPE;
                    v116[2] = Long.TYPE;
                    v127 = MethodType.methodType();
                    v129 = new Object[3];
                    v129[0] = v102;
                    v129[1] = "a";
                    v129[2] = v127;
                    v335 = InternalUtil.invokeMethodHandle();
                    v335 = InternalUtil.spreadOf();
                    v135 = NewGlobalRef(v335);
                    v335 = sub_46EF4360ED20(a1, 14430, v135);
                }
                v86 = new Object[3];
                v86[0] = v82;
                v92 = Long.valueOf();
                v86[1] = v92;
                v93 = Long.valueOf();
                v86[2] = v93;
                v97 = InternalUtil.invokeSpread();
                if (v97 == 0) {
                    return false;
                }
                v98 = env;
                // label LABEL_111:
                NativeSupport.raw(a1, v97);
                return false;
            }
        } else {
            NativeSupport.raw(a1);
        }
        v98 = env;
        // goto LABEL_111;
    }

    // native EA: 0x46ef418d5570  ((J)La/CEs;)
    // lift confidence: medium
    private static CEs lambda$new$3(long arg0) {
            long v6;
            long v11;
            long v12;
            long v16;
            long v19;
            long v24;
            long v25;
            long v30;
            long v32;
            long v39;
            long v44;
            long v50;
            long v53;
            long v55;
            long v61;
            long v63;
            long v65;
            long v71;
            long v76;
            long v79;
            long v87;
            long v89;
            long v93;
            long v99;
            long v100;

        if (((int)(NativeSupport.raw(14415, v99))) == 0) {
            v30 = Object.lookup();
            return null;
            v32 = new Class[3];
            v32[0] = MethodHandles.Lookup.class;
            v32[1] = String.class;
            v32[2] = MethodType.class;
            v39 = MethodType.methodType();
            v100 = v30.findStatic();
            return null;
            v44 = new Class[2];
            v50 = GetStaticObjectField(Long.class);
            v44[0] = v50;
            v44[1] = Long.TYPE;
            v53 = MethodType.methodType();
            v55 = new Object[3];
            v55[0] = v30;
            v55[1] = "A";
            v55[2] = v53;
            v99 = InternalUtil.invokeMethodHandle();
            v99 = InternalUtil.spreadOf();
            v61 = NewGlobalRef(v99);
            v99 = sub_46EF4360ED20(a1, 14415, v61);
        }
        v6 = new Object[2];
        v11 = Long.valueOf();
        v6[0] = v11;
        v12 = Long.valueOf();
        v6[1] = v12;
        v16 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(14416, v99))) == 0) {
            v63 = Object.lookup();
            return null;
            v65 = new Class[3];
            v65[0] = MethodHandles.Lookup.class;
            v65[1] = String.class;
            v65[2] = MethodType.class;
            v71 = MethodType.methodType();
            return null;
            v63.findStatic();
            return null;
            v76 = new Class[3];
            v79 = env;
            NativeSupport.raw(a1, v76, 0, Object.class);
            v76[1] = Long.TYPE;
            v76[2] = Long.TYPE;
            v87 = MethodType.methodType();
            v89 = new Object[3];
            v89[0] = v63;
            v89[1] = "\u00c5";
            v89[2] = v87;
            v99 = InternalUtil.invokeMethodHandle();
            v99 = InternalUtil.spreadOf();
            v93 = NewGlobalRef(v99);
            v99 = sub_46EF4360ED20(a1, 14416, v93);
        }
        v19 = new Object[3];
        v19[0] = v16;
        v24 = Long.valueOf();
        v19[1] = v24;
        v25 = Long.valueOf();
        v19[2] = v25;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef418d6660  ((ISC)La/C0i;)
    // lift confidence: medium
    private static C0i lambda$new$2(int arg0, short arg1, char arg2) {
            long v6;
            long v11;
            long v12;
            long v16;
            long v19;
            long v22;
            long v30;
            long v34;
            long v40;
            long v43;
            long v45;
            long v51;
            long v55;
            long v57;

        if (((int)(NativeSupport.raw(14419, v55))) == 0) {
            v19 = Object.lookup();
            v22 = new Class[3];
            v22[0] = MethodHandles.Lookup.class;
            v22[1] = String.class;
            v22[2] = MethodType.class;
            v30 = MethodType.methodType();
            v57 = v19.findStatic();
            return null;
            v34 = new Class[2];
            v40 = GetStaticObjectField(Long.class);
            v34[0] = v40;
            v34[1] = Long.TYPE;
            v43 = MethodType.methodType();
            v45 = new Object[3];
            v45[0] = v19;
            v45[1] = "a";
            v45[2] = v43;
            v55 = InternalUtil.invokeMethodHandle();
            v55 = InternalUtil.spreadOf();
            v51 = NewGlobalRef(v55);
            v55 = sub_46EF4360ED20(env, 14419, v51);
        }
        v6 = new Object[2];
        v11 = Long.valueOf();
        v6[0] = v11;
        v12 = Long.valueOf();
        v6[1] = v12;
        v16 = InternalUtil.invokeSpread();
        if (v16 != 0) {
            v16.q();
        }
    }

    // native EA: 0x46ef418d6ff0  ((J)La/CEs;)
    // lift confidence: medium
    private static CEs lambda$new$1(long arg0) {
            long v6;
            long v11;
            long v12;
            long v16;
            long v19;
            long v24;
            long v25;
            long v30;
            long v32;
            long v39;
            long v44;
            long v50;
            long v53;
            long v55;
            long v61;
            long v63;
            long v65;
            long v71;
            long v76;
            long v79;
            long v87;
            long v89;
            long v93;
            long v99;
            long v100;

        if (((int)(NativeSupport.raw(14421, v99))) == 0) {
            v30 = Object.lookup();
            return null;
            v32 = new Class[3];
            v32[0] = MethodHandles.Lookup.class;
            v32[1] = String.class;
            v32[2] = MethodType.class;
            v39 = MethodType.methodType();
            v100 = v30.findStatic();
            return null;
            v44 = new Class[2];
            v50 = GetStaticObjectField(Long.class);
            v44[0] = v50;
            v44[1] = Long.TYPE;
            v53 = MethodType.methodType();
            v55 = new Object[3];
            v55[0] = v30;
            v55[1] = "A";
            v55[2] = v53;
            v99 = InternalUtil.invokeMethodHandle();
            v99 = InternalUtil.spreadOf();
            v61 = NewGlobalRef(v99);
            v99 = sub_46EF4360ED20(a1, 14421, v61);
        }
        v6 = new Object[2];
        v11 = Long.valueOf();
        v6[0] = v11;
        v12 = Long.valueOf();
        v6[1] = v12;
        v16 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(14424, v99))) == 0) {
            v63 = Object.lookup();
            return null;
            v65 = new Class[3];
            v65[0] = MethodHandles.Lookup.class;
            v65[1] = String.class;
            v65[2] = MethodType.class;
            v71 = MethodType.methodType();
            return null;
            v63.findStatic();
            return null;
            v76 = new Class[3];
            v79 = env;
            NativeSupport.raw(a1, v76, 0, Object.class);
            v76[1] = Long.TYPE;
            v76[2] = Long.TYPE;
            v87 = MethodType.methodType();
            v89 = new Object[3];
            v89[0] = v63;
            v89[1] = "\u00c5";
            v89[2] = v87;
            v99 = InternalUtil.invokeMethodHandle();
            v99 = InternalUtil.spreadOf();
            v93 = NewGlobalRef(v99);
            v99 = sub_46EF4360ED20(a1, 14424, v93);
        }
        v19 = new Object[3];
        v19[0] = v16;
        v24 = Long.valueOf();
        v19[1] = v24;
        v25 = Long.valueOf();
        v19[2] = v25;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef418d80e0  ((J)V)
    // lift confidence: high
    private static void lambda$new$0(long arg0) {
            long v6;
            long v11;
            long v12;
            long v16;
            long v19;
            long v21;
            long v28;
            long v33;
            long v39;
            long v42;
            long v44;
            long v50;
            Object[] v54 = new Object[10];

        if (((int)(NativeSupport.raw(14425, stack))) == 0) {
            v19 = Object.lookup();
            return;
            v21 = new Class[3];
            v21[0] = MethodHandles.Lookup.class;
            v21[1] = String.class;
            v21[2] = MethodType.class;
            v28 = MethodType.methodType();
            return;
            v33 = new Class[2];
            v39 = GetStaticObjectField(Long.class);
            v33[0] = v39;
            v33[1] = Long.TYPE;
            v42 = MethodType.methodType();
            v44 = new Object[3];
            v44[0] = v19;
            v44[1] = "a";
            v44[2] = v42;
            v50 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v6 = new Object[2];
        v11 = Long.valueOf();
        v6[0] = v11;
        v12 = Long.valueOf();
        v6[1] = v12;
        v16 = InternalUtil.invokeSpread();
        if (v16 != 0) {
            v16.Z();
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef418d8a20  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef418d8a30  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef418d91c0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x6952;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (uS.h == 0) {
            // goto LABEL_206;
        }
        v158 = uS.h.get(v9);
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
        if (uS.g == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= uS.g.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(uS.g, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(uS.g, v40, 2);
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
        if (uS.n == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = uS.n.get(v158);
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
            if (((int)(NativeSupport.raw(14435, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 14435, v119);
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
            if (((int)(NativeSupport.raw(14439, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 14439, v125);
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
                        if (((int)(NativeSupport.raw(14443, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x530075002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 14443, v155);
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
            if (uS.class == 0) {
                // goto LABEL_185;
            }
            if (uS.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (uS.n == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, uS.class, uS.n);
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
        if (uS.h == 0) {
            // goto LABEL_206;
        }
        v158 = uS.h.putIfAbsent(v9);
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

    // native EA: 0x46ef418db4a0  ((IJIIJ)I)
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

    // native EA: 0x46ef418db570  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = uS.a(v73);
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

    // native EA: 0x46ef418dc170  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (uS.class == 0) {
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
        if (((int)(NativeSupport.raw(14436, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 14436, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(14437, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 14437, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(14438, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 14438, v86);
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

    // native EA: 0x46ef418dd3e0  ((JJ)I)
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
        if (uS.class == 0) {
            // goto LABEL_138;
        }
        if (uS.A == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (uS.A == 0) {
            // goto LABEL_135;
        }
        if (v6 >= uS.A.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (uS.A[0] != 0) {
            // goto LABEL_7;
        }
        if (uS.class == 0) {
            // goto LABEL_138;
        }
        if (uS.p == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (uS.p == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= uS.p.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((uS.p[0] != 0) && ((uS.p[0] instanceof String) != 0)) {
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
                    v62 = ((-56) + ((v5 >> 35) & 0x7F)) + ((((-56) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = uS.p[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (uS.p[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = uS.p[0].toCharArray();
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
                        if (uS.class == 0) {
                            break;
                        }
                        if (uS.A == 0) {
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
                        if (uS.A == 0) {
                            // goto LABEL_135;
                        }
                        uS.A[(int)v6] = v50;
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

    // native EA: 0x46ef418de2a0  (()V)
    // lift confidence: low
    private static void a() {
        // assembly fallback; JNI calls observed: ExceptionCheck x276, GetStaticObjectField x11, NewGlobalRef x130, NewString x130, SetObjectArrayElement x135, ThrowNew x6
        return;
    }

    // native EA: 0x46ef418eb240  ((JJ)Ljava/lang/Class;)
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

        v53 = uS.a(arg0);
        v54 = v53;
        if (uS.p == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= uS.p.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((uS.p[0] == 0) || (v15 = uS.p[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((uS.p[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (uS.class == 0) {
            // goto LABEL_41;
        }
        if (uS.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (uS.A == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, uS.class, uS.A);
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
        if (uS.class == 0) {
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
        if (uS.class == 0) {
            // goto LABEL_41;
        }
        if (uS.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, uS.class, uS.p);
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

    // native EA: 0x46ef418eba20  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef418ebea0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (uS.class == 0) {
            // goto LABEL_4;
        }
        if (uS.a == 0) {
            // goto LABEL_4;
        }
        v30 = uS.a(arg0);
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
                if (uS.class == 0) {
                    // goto LABEL_4;
                }
                if (uS.b == 0) {
                    // goto LABEL_4;
                }
                v30 = uS.b(v30);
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

    // native EA: 0x46ef418ec280  ((JJ)Ljava/lang/reflect/Field;)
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

        if (uS.class == 0) {
            // goto LABEL_4;
        }
        if (uS.a == 0) {
            // goto LABEL_4;
        }
        v150 = uS.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (uS.p == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (uS.p == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= uS.p.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (uS.p[0] != 0) {
            v16 = uS.p[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (uS.A == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (uS.A == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < uS.A.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (uS.A[0] != 0) {
                        v150 = uS.A[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (uS.A[0] != 0) {
                            v150 = uS.A[0].substring(v151);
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
                            if (uS.class == 0) {
                                // goto LABEL_4;
                            }
                            if (uS.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = uS.b(v150);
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
                            if (uS.A[0] != 0) {
                                v150 = uS.A[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (uS.A[0] != 0) {
                                    v150 = uS.A[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (uS.A[0] != 0) {
                                        v150 = uS.A[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = uS.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (uS.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = uS.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (uS.p == 0) {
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
                                                if (uS.p == 0) {
                                                    // goto LABEL_182;
                                                }
                                                uS.p[(int)v151] = v124;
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
                                                        if (uS.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (uS.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = uS.b(v150);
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
                                            if (uS.A[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = uS.A[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(14465, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 14465, v94);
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
                                                if (((int)(NativeSupport.raw(14469, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 14469, v148);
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
                                            if (uS.A[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = uS.A[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = uS.A[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (uS.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (uS.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = uS.b(&0x30D56AFAD11A7);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = uS.A[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (uS.class == 0) {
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
        v108 = uS.p[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (uS.p[0] == 0) {
            // goto LABEL_182;
        }
        v150 = uS.p[0].getKey();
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

    // native EA: 0x46ef418ee260  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef418ee9e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (uS.class == 0) {
            // goto LABEL_4;
        }
        if (uS.a == 0) {
            // goto LABEL_4;
        }
        v37 = uS.a(arg0);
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
                if (uS.class == 0) {
                    // goto LABEL_4;
                }
                if (uS.b == 0) {
                    // goto LABEL_4;
                }
                v37 = uS.b(v37);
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

    // native EA: 0x46ef418eee40  ((JJ)Ljava/lang/reflect/Method;)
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

        if (uS.class == 0) {
            // goto LABEL_4;
        }
        if (uS.a == 0) {
            // goto LABEL_4;
        }
        v315 = uS.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (uS.p == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (uS.p == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= uS.p.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((uS.p[0] == 0) || (v16 = uS.p[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = uS.p[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (uS.p[0] != 0) {
                v315 = uS.p[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.A == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.A == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.A.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.A[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.A[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.A[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.A[0].substring(v316);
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
        if (uS.class == 0) {
            // goto LABEL_4;
        }
        if (uS.b == 0) {
            // goto LABEL_4;
        }
        v315 = uS.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.A[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.A[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.A[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.A[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.A[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.A[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.A[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.A[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.A[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.A[0].substring(v316);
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
                if (uS.class == 0) {
                    // goto LABEL_4;
                }
                if (uS.b == 0) {
                    // goto LABEL_4;
                }
                v315 = uS.b(v315);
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
        if (uS.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (uS.a == 0) {
                // goto LABEL_4;
            }
            v315 = uS.a(&AbstractMap.SimpleImmutableEntry.A[0]);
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
            if (AbstractMap.SimpleImmutableEntry.A[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.A[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(14484, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 14484, v105);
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
            if (AbstractMap.SimpleImmutableEntry.A[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.A[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = uS.b(&0x30D56AFAD11A7);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.A[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.A[0].getInterfaces();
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
                            if (uS.class == 0) {
                                // goto LABEL_4;
                            }
                            if (uS.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = uS.b(v315);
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
                        if (uS.p == 0) {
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
                        if (uS.p == 0) {
                            // goto LABEL_289;
                        }
                        uS.p[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(14490, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 14490, v172);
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
                        if (((int)(NativeSupport.raw(14508, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 14508, v197);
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
                        if (uS.p[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = uS.p[0].getName();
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
                        if (uS.p[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = uS.p[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.A[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.A[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.A[0][0];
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
                                if (((int)(NativeSupport.raw(14515, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 14515, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.A[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.A[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.A[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.A[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.A[0].toString();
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
                        if (uS.class == 0) {
                            // goto LABEL_4;
                        }
                        if (uS.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = uS.b(&0x30D56AFAD11A7);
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
            if (uS.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.p == 0) {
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
        if (Class.p == 0) {
            // goto LABEL_289;
        }
        Class.p[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef418f2360  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 65)) > 0x2E) || (, !(_bittest64(&0x400000200081, (int)(v139 - 65))))) {
            if (uS.class == 0) {
                // goto LABEL_18;
            }
            if (uS.class == 0) {
                // goto LABEL_18;
            }
            v16 = env;
            if (uS.d == 0) {
                // goto LABEL_44;
            }
            v139 = NativeSupport.raw(a1, uS.class, uS.d, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_18:
                v25 = NativeSupport.exceptionOccurred();
                // goto LABEL_19;
            }
            v46 = env;
            if (uS.p == 0) {
                // label LABEL_218:
                v47 = NativeSupport.raw(a1);
                // label LABEL_219:
                v28 = env;
                if ((NativeSupport.raw(a1, v47, Exception.class)) != 0) {
                    // goto LABEL_23;
                }
                // goto LABEL_223;
                // goto LABEL_222;
            }
            v139 = NativeSupport.raw(a1, uS.class, uS.p);
            if (NativeSupport.hasException()) {
                // label LABEL_47:
                v47 = NativeSupport.exceptionOccurred();
                // goto LABEL_219;
            }
            v67 = env;
            if (uS.a == 0) {
                // goto LABEL_105;
            }
            v140 = NativeSupport.raw(a1, uS.class, uS.a, arg4);
            if (NativeSupport.hasException()) {
                // goto LABEL_47;
            }
            if (v139 == 0) {
                // goto LABEL_215;
            }
            if ((((int)v140) >= v139.length) || (((int)v140) < 0)) {
                // goto LABEL_216;
            }
            v139 = v139[v140];
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_47;
            }
            v71 = v139 instanceof AbstractMap.SimpleImmutableEntry;
            if (v71 != 0) {
                if (AbstractMap.SimpleImmutableEntry.class == 0) {
                    // goto LABEL_47;
                }
                if (self.getValue == 0) {
                    // goto LABEL_47;
                }
                if (v139 == 0) {
                    // goto LABEL_215;
                }
                v139 = v139.getValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_47;
                }
                if (Class.class == 0) {
                    // goto LABEL_47;
                }
                if ((v139 instanceof Class) != 0) {
                    if (Method.class == 0) {
                        // goto LABEL_47;
                    }
                    if (self.getName == 0) {
                        // goto LABEL_47;
                    }
                    if (v139 != 0) {
                        v139 = v139.getName();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_47;
                        }
                        if (self.getReturnType == 0) {
                            // goto LABEL_47;
                        }
                        if (v139 != 0) {
                            v139 = v139.getReturnType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_47;
                            }
                            if (self.getParameterTypes == 0) {
                                // goto LABEL_47;
                            }
                            if (v139 != 0) {
                                v140 = v139.getParameterTypes();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_47;
                                }
                                if (MethodType.class == 0) {
                                    // goto LABEL_47;
                                }
                                if (MethodType.class == 0) {
                                    // goto LABEL_47;
                                }
                                v67 = env;
                                v139 = NativeSupport.raw(a1, MethodType.class, MethodType.methodType, v139);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_47;
                                }
                                if (v139 == 97) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_47;
                                    }
                                } else {
                                    if (v139 == 197) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_47;
                                        }
                                    } else {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_47;
                                        }
                                    }
                                }
                                if (self.findSpecial == 0) {
                                    // goto LABEL_47;
                                }
                                v139 = arg0.findSpecial(v139);
                                // goto LABEL_175;
                                // goto LABEL_47;
                                // goto LABEL_215;
                                // label LABEL_105:
                                v47 = NativeSupport.raw(a1);
                                // goto LABEL_219;
                            }
                        }
                    }
                    // label LABEL_215:
                    // label LABEL_216:
                    v46 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_47;
                    // goto LABEL_218;
                }
        }
            // goto LABEL_216;
        }
        if (uS.class == 0) {
            // goto LABEL_18;
        }
        if (uS.class == 0) {
            // goto LABEL_18;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, uS.class, uS.c, arg4);
        v20 = env;
        if (uS.p == 0) {
            // label LABEL_196:
            v21 = NativeSupport.raw(a1);
            // label LABEL_197:
            v28 = env;
            if ((NativeSupport.raw(a1, v21, Exception.class)) != 0) {
                // goto LABEL_22;
            }
            // label LABEL_223:
            v106 = env;
            // label LABEL_224:
            NativeSupport.raw(a1, v21);
            return null;
            // goto LABEL_222;
        }
        v139 = NativeSupport.raw(a1, uS.class, uS.p);
        if (NativeSupport.hasException()) {
            // label LABEL_13:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_197;
        }
        v50 = env;
        if (uS.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_197;
        }
        v140 = NativeSupport.raw(a1, uS.class, uS.a, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_13;
        }
        if (v139 == 0) {
            // goto LABEL_193;
        }
        if ((((int)v140) >= v139.length) || (((int)v140) < 0)) {
            // goto LABEL_194;
        }
        v139 = v139[v140];
        if (AbstractMap.SimpleImmutableEntry.class == 0) {
            // goto LABEL_13;
        }
        v54 = v139 instanceof AbstractMap.SimpleImmutableEntry;
        if (v54 != 0) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_13;
            }
            if (self.getValue == 0) {
                // goto LABEL_13;
            }
            if (v139 == 0) {
                // label LABEL_193:
                // label LABEL_194:
                v20 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_13;
                // goto LABEL_196;
            }
            v139 = v139.getValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_13;
            }
            if (Class.class == 0) {
                // goto LABEL_13;
            }
            if ((v139 instanceof Class) != 0) {
                if (Field.class == 0) {
                    // goto LABEL_13;
                }
                if (self.getName == 0) {
                    // goto LABEL_13;
                }
                if (v139 != 0) {
                    v139 = v139.getName();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_13;
                    }
                    if (self.getType == 0) {
                        // goto LABEL_13;
                    }
                    if (v139 != 0) {
                        v139 = v139.getType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_13;
                        }
                        switch (v139) {
                            case 'A':
                                // [stmt char_literal] 'A'
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 'o':
                                // [stmt char_literal] 'o'
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 'H':
                                // [stmt char_literal] 'H'
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            default:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                        }
                        if (self.findStaticSetter == 0) {
                            // goto LABEL_13;
                        }
                        v139 = arg0.findStaticSetter(v139);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_13;
                        }
                        // label LABEL_175:
                        if (MethodType.class == 0) {
                            // goto LABEL_202;
                        }
                        if (self.parameterCount == 0) {
                            // goto LABEL_202;
                        }
                        if (arg3 != 0) {
                            v140 = arg3.parameterCount();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_202;
                            }
                            v140 = v140 - 2;
                            v141 = 2;
                            if (Class.class == 0) {
                                // goto LABEL_202;
                            }
                            v120 = new Class[(int)v141];
                            if (v120 == 0) {
                                // goto LABEL_202;
                            }
                            v143 = 0;
                            if (Long.class == 0) {
                                // goto LABEL_202;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_202;
                            }
                            v124 = env;
                            v144 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v120[(int)v143] = v144;
                            v143 = 1;
                            v120[(int)v143] = Long.TYPE;
                            v130 = env;
                            v139 = NativeSupport.raw(a1, Object.class, dropArguments, v139);
                            return null;
                            // goto LABEL_202;
                            v134 = NativeSupport.raw(a1);
                            // label LABEL_203:
                            v28 = env;
                            if ((NativeSupport.raw(a1, v134, Exception.class)) != 0) {
                                // goto LABEL_23;
                            }
                            // goto LABEL_223;
                            // label LABEL_222:
                            NativeSupport.raw(a1);
                            // goto LABEL_223;
                            // label LABEL_202:
                            v134 = NativeSupport.exceptionOccurred();
                            // goto LABEL_203;
                        } else {
                            v124 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_202;
                        }
                        v134 = NativeSupport.raw(a1);
                        // goto LABEL_203;
                    }
                }
                // goto LABEL_193;
            }
        }
        // goto LABEL_194;
        // goto LABEL_18;
        // label LABEL_44:
        v25 = NativeSupport.raw(a1);
        // label LABEL_19:
        v28 = env;
        if (Exception.class == 0) {
            // goto LABEL_222;
        }
        if ((NativeSupport.raw(a1, v25, Exception.class)) == 0) {
            // goto LABEL_223;
        }
        // label LABEL_22:
        // label LABEL_23:
        v35 = new StringBuilder();
        if (v35 == 0) {
            return null;
        }
        if (v35 == 0) {
            // goto LABEL_155;
        }
        super.<init>();
        v140 = sub_46EF4360F4C0(a1, v25);
        if (v140 == 0) {
            // goto LABEL_155;
        }
        v140 = v140.getName();
        if (v35 == 0) {
            // goto LABEL_155;
        }
        v139 = v35.append(v140);
        if (((int)(NativeSupport.raw(14512, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 14512, v93);
        }
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(14514, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 14514, v111);
                }
                // goto LABEL_128;
            }
        }
        if (v94 == 0) {
            // goto LABEL_155;
        }
        v140 = v94.toString();
        // label LABEL_128:
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v140);
        if (((int)(NativeSupport.raw(14517, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 14517, v114);
        }
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v96);
        if (v25 == 0) {
            // goto LABEL_155;
        }
        v140 = v25.toString();
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v140);
        v102 = new RuntimeException();
        if (v102 == 0) {
            return null;
        }
        if (v35 == 0) {
            // goto LABEL_155;
        }
        v141 = v35.toString();
        if (v102 != 0) {
            super.<init>(v141);
            v106 = env;
            // goto LABEL_224;
        }
        // goto LABEL_155;
    }

    // native EA: 0x46ef418f5320  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = uS.a(arg0);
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

    // native EA: 0x46ef418f4170  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (uS.class == 0) {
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
        if (uS.class == 0) {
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
        if (((int)(NativeSupport.raw(14520, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 14520, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(14522, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 14522, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(14523, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 14523, v79);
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
            super.<init>(v86, uS.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef418f59a0  (()V)
    // lift confidence: low
    private static void _f83691028582da6c4637ba92520cae1b() {
            long v23;
            long v24;
            long v29;
            long v33;
            int v38;
            long v41;
            long v43;
            long v44;
            long v46;
            int v48;
            int v51;
            long v58;
            long v63;
            long v64;
            int v75;
            long v76;
            long v78;
            long v79;
            long v81;
            long v88;
            long v93;
            long v94;
            long v96;
            long v101;
            long v102;
            long v104;
            long v108;
            long v112;
            int v113;
            int v114;
            long v119;
            int v122;
            long v130;
            long v135;
            long v137;
            long v138;
            long v140;
            long v150;
            long v151;
            long v153;
            long v157;
            long v159;
            long v161;
            long v163;
            long v165;
            long v167;
            long v169;
            long v171;
            long v173;
            int v174;
            int v183;
            int v189;
            int v191;
            int v193;
            long v195;
            int v196;
            long v198;
            int v199;
            long v201;
            int v202;
            long v204;
            int v205;
            int v207;
            int v211;
            long v212;
            int v213;
            long v214;
            int v215;
            long v216;
            int v217;
            long v218;
            int v219;
            long v220;
            int v221;
            long v222;
            int v223;
            long v224;
            int v225;
            long v226;
            int v232;
            long v237;
            long v243;
            long v245;
            long v248;
            long v249;
            long v251;
            long v254;
            long v256;
            long v258;
            long v260;
            long v262;
            long v264;
            long v266;
            long v268;
            int v273;
            int v277;
            long v286;
            long v292;
            long v294;
            long v301;
            long v310;
            long v317;
            long v319;
            long v325;
            long v327;
            long v331;
            long v335;
            long v339;
            long v345;
            long v347;
            long v354;
            long v363;
            long v370;
            long v372;
            long v378;
            long v380;
            long v384;
            long v388;
            long v392;
            long v398;
            long v400;
            long v407;
            long v416;
            long v423;
            long v425;
            long v431;
            long v433;
            long v437;
            long v441;
            long v445;
            long v455;
            long v456;
            long v457;
            long v458;
            long v461;
            long v463;
            long v464;
            long v477;
            long v478;
            long v481;
            long v482;
            long v483;
            long v484;
            long v485;
            long v486;
            long v487;
            long v488;
            long v489;
            long v490;
            int v536;
            int v539;
            Object[] v540 = new Object[2];
            Object[] v542 = new Object[2];
            Object[] v544 = new Object[2];
            Object[] v546 = new Object[2];
            Object[] v547 = new Object[4];
            Object[] v549 = new Object[4];
            Object[] v550 = new Object[6];
            Object[] v551 = new Object[65];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v455 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v455 == 0) {
            // goto LABEL_449;
        }
        v455 = v455.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.rB == 0) {
            // goto LABEL_4;
        }
        v455 = odd.rB(v455);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (uS.class == 0) {
            // goto LABEL_4;
        }
        if (uS.b == 0) {
            // goto LABEL_4;
        }
        uS.b = v455;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v455 = 130;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v455 = new Object[(int)v455];
        if (v455 == 0) {
            // goto LABEL_4;
        }
        if (uS.p == 0) {
            // goto LABEL_4;
        }
        uS.p = v455;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v455 = 130;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v455 = new String[(int)v455];
        if (v455 == 0) {
            // goto LABEL_4;
        }
        if (uS.A == 0) {
            // goto LABEL_4;
        }
        uS.A = v455;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (uS.a == 0) {
            // goto LABEL_4;
        }
        uS.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (uS.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v23 = uS.b ^ 0x1196ABCC5D5E;
        if (((int)(NativeSupport.raw(14557, v490))) != 0) {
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
            v490 = v41.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v43 = NewGlobalRef(v490);
            v24 = sub_46EF4360ED20(env, 14557, v43);
        }
        v455 = Cipher.getInstance(v24);
        v456 = (int)(((int)(v455 >>> 32)) >>> 32);
        v456 = 2;
        if (((int)(NativeSupport.raw(14559, v489))) != 0) {
        } else {
            __rdtsc();
            v44 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v489 = v44.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v46 = NewGlobalRef(v489);
            v29 = sub_46EF4360ED20(env, 14559, v46);
        }
        v457.m256i_i64[0] = v29;
        v457.m256i_i64[0] = SecretKeyFactory.getInstance(v457);
        v457.m256i_i32[2] = 8;
        v33 = new byte[8];
        v457.m256i_i64[1] = v33;
        if (v33 != 0) {
            v457.m256i_i64[2] = v33;
            v457.m256i_i32[6] = 0;
            v464 = HIBYTE(uS.b);
            v478 = SHIBYTE(uS.b);
            v458 = (int)(SHIBYTE(uS.b));
            if ((v457.m256i_i32[6] >= v33.length) || (v457.m256i_i32[6] < 0)) {
                // goto LABEL_305;
            }
            NativeSupport.setByteArrayRegion(v33, v457.m256i_u32[6], 1, v458);
            do {
                v457.m256i_i64[2] = v457.m256i_i64[1];
                v457.m256i_i32[6] = 1;
                v458 = (int)((byte)(((long)(v23 << 8)) >> 56));
                if (v457.m256i_i64[1] == 0) {
                    // goto LABEL_449;
                }
                v51 = v457.m256i_i64[1].length;
                if ((v457.m256i_i32[6] >= v51) || (v457.m256i_i32[6] < 0)) {
                    // goto LABEL_305;
                }
                NativeSupport.setByteArrayRegion(v457.m256i_i64[1], v457.m256i_u32[6], 1, v458);
                if (0 >= 0xFF) {
                    v539 = *v457.m256i_i8;
                    *v457.m256i_i8 = v539;
                } else {
                    v48 = 0 + 1;
                }
                v457.m256i_i32[4] = ++v38;
                v457.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v457.m256i_i64[2] = new DESKeySpec();
            if (v457.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v457.m256i_u64[2]) = *(v457.m256i_u64[1]);
            v457.m256i_i64[1] = v457.m256i_i64[3];
            v457.m256i_i64[2] = v457.m256i_i64[3];
            v457.m256i_i64[3] = v457.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v457.m256i_i64[2] == 0) {
                // goto LABEL_449;
            }
            super.<init>(v457.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v457.m256i_i64[0] == 0) {
                // goto LABEL_449;
            }
            v457.m256i_i64[0] = v457.m256i_i64[0].generateSecret(v457.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v58 = new IvParameterSpec();
            v457.m256i_i64[1] = v58;
            if (v58 == 0) {
                // goto LABEL_4;
            }
            v457.m256i_i64[2] = v58;
            v457.m256i_i32[6] = 8;
            v457.m256i_i64[3] = new byte[8];
            if (v457.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v457.m256i_i64[2] == 0) {
                // goto LABEL_449;
            }
            super.<init>(v457.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v455 == 0) {
                // goto LABEL_449;
            }
            v455.init(v456);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(14562, v488))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                v76 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v488 = v76.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v78 = NewGlobalRef(v488);
                v63 = sub_46EF4360ED20(env, 14562, v78);
            }
            v456 = -1;
            if (((int)(NativeSupport.raw(14563, v487))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v79 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v487 = v79.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v81 = NewGlobalRef(v487);
                v64 = sub_46EF4360ED20(env, 14563, v81);
            }
            v457.m256i_i64[0] = v64;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.getBytes == 0) {
                // goto LABEL_4;
            }
            if (v63 == 0) {
                // goto LABEL_449;
            }
            v456 = v63.getBytes(v457);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v457.m256i_i64[0] = v456;
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.doFinal == 0) {
                // goto LABEL_4;
            }
            if (v455 == 0) {
                // goto LABEL_449;
            }
            v456 = v455.doFinal(v457);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (uS.class == 0) {
                // goto LABEL_4;
            }
            if (uS.a == 0) {
                // goto LABEL_4;
            }
            v456 = uS.a(v456);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            if (v456 == 0) {
                // goto LABEL_449;
            }
            v456 = v456.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v48 == 255) {
            } else {
                v75 = v48 + 1;
            }
            v463 = v75;
            if (uS.class == 0) {
                // goto LABEL_4;
            }
            if (uS.f == 0) {
                // goto LABEL_4;
            }
            uS.f = v456;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (HashMap.class == 0) {
                // goto LABEL_4;
            }
            v88 = new HashMap();
            if (v88 == 0) {
                // goto LABEL_4;
            }
            v457.m256i_i32[0] = 13;
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v88 == 0) {
                // goto LABEL_449;
            }
            super.<init>(v457);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (uS.class == 0) {
                // goto LABEL_4;
            }
            if (uS.n == 0) {
                // goto LABEL_4;
            }
            uS.n = v88;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(14565, v486))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v94 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v486 = v94.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v96 = NewGlobalRef(v486);
                v93 = sub_46EF4360ED20(env, 14565, v96);
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (Cipher.getInstance == 0) {
                // goto LABEL_4;
            }
            v455 = Cipher.getInstance(v93);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v456 = (int)(((int)(v455 >>> 32)) >>> 32);
            v456 = 2;
            if (((int)(NativeSupport.raw(14567, v485))) != 0) {
            } else {
                __rdtsc();
                v102 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v485 = v102.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v104 = NewGlobalRef(v485);
                v101 = sub_46EF4360ED20(env, 14567, v104);
            }
            v457.m256i_i64[0] = v101;
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.getInstance == 0) {
                // goto LABEL_4;
            }
            v457.m256i_i64[0] = SecretKeyFactory.getInstance(v457);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v457.m256i_i32[2] = 8;
            v108 = new byte[8];
            v457.m256i_i64[1] = v108;
            if (v108 == 0) {
                // goto LABEL_4;
            }
            v457.m256i_i64[2] = v108;
            v457.m256i_i32[6] = 0;
            v458 = __PAIR64__((int)(v464 >>> 32), v478);
            if ((v457.m256i_i32[6] >= v108.length) || (v457.m256i_i32[6] < 0)) {
                // label LABEL_305:
                // goto LABEL_450;
            }
            NativeSupport.setByteArrayRegion(v108, v457.m256i_u32[6], 1, v458);
            do {
                v457.m256i_i64[2] = v457.m256i_i64[1];
                v478 = 1;
                v457.m256i_i32[6] = 1;
                v119 = ((long)(v23 << 8)) >> 56;
                v458 = (int)(((int)(v119 >>> 32)) >>> 32);
                v458 = (byte)v119;
                if (v457.m256i_i64[1] == 0) {
                    // goto LABEL_449;
                }
                v122 = v457.m256i_i64[1].length;
                if ((v457.m256i_i32[6] >= v122) || (v457.m256i_i32[6] < 0)) {
                    // goto LABEL_305;
                }
                NativeSupport.setByteArrayRegion(v457.m256i_i64[1], v457.m256i_u32[6], 1, v458);
                if (v463 >= 0xFF) {
                    v536 = *v457.m256i_i8;
                    *v457.m256i_i8 = v536;
                } else {
                    ++v114;
                }
                v113 = v478 + 1;
                v457.m256i_i32[4] = v478 + 1;
                v457.m256i_i32[6] = 8;
                v112 = 8 + 8;
                v464 = 0;
            } while (v112 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v457.m256i_i64[2] = new DESKeySpec();
            if (v457.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v457.m256i_u64[2]) = *(v457.m256i_u64[1]);
            v457.m256i_i64[1] = v457.m256i_i64[3];
            v457.m256i_i64[2] = v457.m256i_i64[3];
            v457.m256i_i64[3] = v457.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v457.m256i_i64[2] == 0) {
                // goto LABEL_449;
            }
            super.<init>(v457.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v457.m256i_i64[0] == 0) {
                // goto LABEL_449;
            }
            v457.m256i_i64[0] = v457.m256i_i64[0].generateSecret(v457.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v130 = new IvParameterSpec();
            v457.m256i_i64[1] = v130;
            if (v130 == 0) {
                // goto LABEL_4;
            }
            v457.m256i_i64[2] = v130;
            v457.m256i_i32[6] = 8;
            v457.m256i_i64[3] = new byte[8];
            if (v457.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v457.m256i_i64[2] == 0) {
                // goto LABEL_449;
            }
            super.<init>(v457.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v455 == 0) {
                // goto LABEL_449;
            }
            v455.init(v456);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v455 = 30;
            v135 = new long[30];
            if (v135 == 0) {
                // goto LABEL_4;
            }
            v455 = 0;
            if (((int)(NativeSupport.raw(14569, v484))) != 0) {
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
                v138 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v484 = v138.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v140 = NewGlobalRef(v484);
                v137 = sub_46EF4360ED20(env, 14569, v140);
            }
            v455 = sub_46EF4360F510(env, v137);
            v456 = 0;
            v457.m256i_i32[0] = 8;
            // label LABEL_178:
            v464 = v455;
            v463 = 8;
            if (v137 == 0) {
                // goto LABEL_449;
            }
            v455 = v137.substring(v456);
            if (((int)(NativeSupport.raw(14577, v483))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v151 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v483 = v151.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v153 = NewGlobalRef(v483);
                v150 = sub_46EF4360ED20(env, 14577, v153);
            }
            if (v455 != 0) {
                v455 = v455.getBytes(v150);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v456 = 0;
                v457.m256i_i64[0] = v455;
                v457.m256i_i32[2] = 0;
                if (v455 != 0) {
                    if ((v457.m256i_i32[2] < v455.length) && (v457.m256i_i32[2] >= 0)) {
                        v157 = GetPrimitiveArrayCritical(v455, 0);
                        v457.m256i_i32[0] = *(v157 + v457.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v455, v157, 2);
                        v457.m256i_i64[0] = ((long)v457.m256i_u32[0]) << 56;
                        v457.m256i_i64[1] = v455;
                        v457.m256i_i32[4] = 1;
                        if ((v457.m256i_i32[4] < v455.length) && (v457.m256i_i32[4] >= 0)) {
                            v159 = GetPrimitiveArrayCritical(v455, 0);
                            v457.m256i_i32[2] = *(v159 + v457.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v455, v159, 2);
                            v457.m256i_i64[2] = 2;
                            v457.m256i_i64[0] = ((long)v457.m256i_u8[8]) << 48;
                            v457.m256i_i64[1] = v455;
                            if ((v457.m256i_i32[4] < v455.length) && (v457.m256i_i32[4] >= 0)) {
                                v161 = GetPrimitiveArrayCritical(v455, 0);
                                v457.m256i_i32[2] = *(v161 + v457.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v455, v161, 2);
                                v457.m256i_i64[2] = 3;
                                v457.m256i_i64[0] = ((long)v457.m256i_u8[8]) << 40;
                                v457.m256i_i64[1] = v455;
                                if ((v457.m256i_i32[4] < v455.length) && (v457.m256i_i32[4] >= 0)) {
                                    v163 = GetPrimitiveArrayCritical(v455, 0);
                                    v457.m256i_i32[2] = *(v163 + v457.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v455, v163, 2);
                                    v457.m256i_i64[2] = 4;
                                    v457.m256i_i64[0] = ((long)v457.m256i_u8[8]) << 32;
                                    v457.m256i_i64[1] = v455;
                                    if ((v457.m256i_i32[4] < v455.length) && (v457.m256i_i32[4] >= 0)) {
                                        v165 = GetPrimitiveArrayCritical(v455, 0);
                                        v457.m256i_i32[2] = *(v165 + v457.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v455, v165, 2);
                                        v457.m256i_i64[2] = 5;
                                        v457.m256i_i64[0] = (int)(v457.m256i_i32[2] << 24);
                                        v457.m256i_i64[1] = v455;
                                        if ((v457.m256i_i32[4] < v455.length) && (v457.m256i_i32[4] >= 0)) {
                                            v167 = GetPrimitiveArrayCritical(v455, 0);
                                            v457.m256i_i32[2] = *(v167 + v457.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v455, v167, 2);
                                            v457.m256i_i64[2] = 6;
                                            v457.m256i_i64[0] = v457.m256i_u8[8] << 16;
                                            v457.m256i_i64[1] = v455;
                                            if ((v457.m256i_i32[4] < v455.length) && (v457.m256i_i32[4] >= 0)) {
                                                v169 = GetPrimitiveArrayCritical(v455, 0);
                                                v457.m256i_i32[2] = *(v169 + v457.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v455, v169, 2);
                                                v457.m256i_i64[2] = 7;
                                                v457.m256i_i64[0] = (int)(v457.m256i_i16[4] << 8);
                                                v457.m256i_i64[1] = v455;
                                                if ((v457.m256i_i32[4] < v455.length) && (v457.m256i_i32[4] >= 0)) {
                                                    v171 = GetPrimitiveArrayCritical(v455, 0);
                                                    v457.m256i_i32[2] = *(v171 + v457.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v455, v171, 2);
                                                    v457.m256i_i64[0] = v457.m256i_u8[8];
                                                    v457.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v457.m256i_u64[1]) = *v457.m256i_i8;
                                                    v457.m256i_i64[0] = v457.m256i_i64[2];
                                                    v457.m256i_i32[2] = 8;
                                                    v173 = new byte[8];
                                                    v457.m256i_i64[1] = v173;
                                                    if (v173 != 0) {
                                                        v174 = 0 + 1;
                                                        while (1) {
                                                            v478 = v463;
                                                            v464 = v464;
                                                            v457.m256i_i64[2] = v173;
                                                            v457.m256i_i32[6] = 0;
                                                            v458 = (int)(SHIBYTE(v457.m256i_i64[1]));
                                                            v189 = jni_558(env);
                                                            if (v457.m256i_i32[6] >= v189) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v457.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v173, v457.m256i_u32[6], 1, v458);
                                                            v457.m256i_i64[2] = v457.m256i_i64[1];
                                                            v457.m256i_i32[6] = 1;
                                                            v458 = (int)(SBYTE6(v457.m256i_i64[1]));
                                                            v191 = v457.m256i_i64[1].length;
                                                            if (v457.m256i_i32[6] >= v191) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v457.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v457.m256i_i64[1], v457.m256i_u32[6], 1, v458);
                                                            v457.m256i_i64[2] = v457.m256i_i64[1];
                                                            v457.m256i_i32[6] = 2;
                                                            v458 = (int)(SBYTE5(v457.m256i_i64[1]));
                                                            v193 = v457.m256i_i64[1].length;
                                                            if (v457.m256i_i32[6] >= v193) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v457.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v457.m256i_i64[1], v457.m256i_u32[6], 1, v458);
                                                            v457.m256i_i64[2] = v457.m256i_i64[1];
                                                            v457.m256i_i32[6] = 3;
                                                            v195 = (int)(v457.m256i_i64[1] >>> 32);
                                                            v195 = SBYTE4(v457.m256i_i64[1]);
                                                            v196 = v457.m256i_i64[1].length;
                                                            if (v457.m256i_i32[6] >= v196) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v457.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v457.m256i_i64[1], v457.m256i_u32[6], 1, v195);
                                                            v457.m256i_i64[2] = v457.m256i_i64[1];
                                                            v457.m256i_i32[6] = 4;
                                                            v198 = v457.m256i_i64[1] >> 24;
                                                            v198 = SBYTE3(v457.m256i_i64[1]);
                                                            v199 = v457.m256i_i64[1].length;
                                                            if (v457.m256i_i32[6] >= v199) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v457.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v457.m256i_i64[1], v457.m256i_u32[6], 1, v198);
                                                            v457.m256i_i64[2] = v457.m256i_i64[1];
                                                            v457.m256i_i32[6] = 5;
                                                            v201 = v457.m256i_i64[1] >> 16;
                                                            v201 = SBYTE2(v457.m256i_i64[1]);
                                                            v202 = v457.m256i_i64[1].length;
                                                            if (v457.m256i_i32[6] >= v202) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v457.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v457.m256i_i64[1], v457.m256i_u32[6], 1, v201);
                                                            v457.m256i_i64[2] = v457.m256i_i64[1];
                                                            v457.m256i_i32[6] = 6;
                                                            v204 = v457.m256i_i64[1] >> 8;
                                                            v204 = SBYTE1(v457.m256i_i64[1]);
                                                            v205 = v457.m256i_i64[1].length;
                                                            if (v457.m256i_i32[6] >= v205) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v457.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v457.m256i_i64[1], v457.m256i_u32[6], 1, v204);
                                                            v457.m256i_i64[2] = v457.m256i_i64[1];
                                                            v457.m256i_i32[6] = 7;
                                                            v458 = (int)(((int)(v457.m256i_i64[1] >>> 32)) >>> 32);
                                                            v458 = (byte)v457.m256i_i64[1];
                                                            v207 = v457.m256i_i64[1].length;
                                                            if ((v457.m256i_i32[6] >= v207) || (v457.m256i_i32[6] < 0)) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v457.m256i_i64[1], v457.m256i_u32[6], 1, v458);
                                                            v457.m256i_i64[1] = v455;
                                                            v457.m256i_i64[2] = v457.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v457.m256i_i64[1] == 0) {
                                                                // goto LABEL_449;
                                                            }
                                                            v457.m256i_i64[1] = v457.m256i_i64[1].doFinal(v457.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v457.m256i_i32[4] = 0;
                                                            if (v457.m256i_i64[1] == 0) {
                                                                // goto LABEL_449;
                                                            }
                                                            v211 = v457.m256i_i64[1].length;
                                                            if (v457.m256i_i32[4] >= v211) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v457.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v212 = GetPrimitiveArrayCritical(v457.m256i_i64[1], 0);
                                                            v457.m256i_i32[2] = *(v212 + v457.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v457.m256i_i64[1], v212, 2);
                                                            v457.m256i_i64[1] = ((long)v457.m256i_u32[2]) << 56;
                                                            v457.m256i_i64[2] = v457.m256i_i64[1];
                                                            v457.m256i_i32[6] = 1;
                                                            v213 = v457.m256i_i64[1].length;
                                                            if (v457.m256i_i32[6] >= v213) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v457.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v214 = GetPrimitiveArrayCritical(v457.m256i_i64[1], 0);
                                                            v457.m256i_i32[4] = *(v214 + v457.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v457.m256i_i64[1], v214, 2);
                                                            v457.m256i_i64[3] = 2;
                                                            v457.m256i_i64[1] = ((long)v457.m256i_u8[16]) << 48;
                                                            v457.m256i_i64[2] = v457.m256i_i64[1];
                                                            v215 = v457.m256i_i64[1].length;
                                                            if (v457.m256i_i32[6] >= v215) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v457.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v216 = GetPrimitiveArrayCritical(v457.m256i_i64[1], 0);
                                                            v457.m256i_i32[4] = *(v216 + v457.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v457.m256i_i64[1], v216, 2);
                                                            v457.m256i_i64[3] = 3;
                                                            v457.m256i_i64[1] = ((long)v457.m256i_u8[16]) << 40;
                                                            v457.m256i_i64[2] = v457.m256i_i64[1];
                                                            v217 = v457.m256i_i64[1].length;
                                                            if (v457.m256i_i32[6] >= v217) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v457.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v218 = GetPrimitiveArrayCritical(v457.m256i_i64[1], 0);
                                                            v457.m256i_i32[4] = *(v218 + v457.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v457.m256i_i64[1], v218, 2);
                                                            v457.m256i_i64[3] = 4;
                                                            v457.m256i_i64[1] = ((long)v457.m256i_u8[16]) << 32;
                                                            v457.m256i_i64[2] = v457.m256i_i64[1];
                                                            v219 = v457.m256i_i64[1].length;
                                                            if (v457.m256i_i32[6] >= v219) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v457.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v220 = GetPrimitiveArrayCritical(v457.m256i_i64[1], 0);
                                                            v457.m256i_i32[4] = *(v220 + v457.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v457.m256i_i64[1], v220, 2);
                                                            v457.m256i_i64[3] = 5;
                                                            v457.m256i_i64[1] = (int)(v457.m256i_i32[4] << 24);
                                                            v457.m256i_i64[2] = v457.m256i_i64[1];
                                                            v221 = v457.m256i_i64[1].length;
                                                            if (v457.m256i_i32[6] >= v221) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v457.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v222 = GetPrimitiveArrayCritical(v457.m256i_i64[1], 0);
                                                            v457.m256i_i32[4] = *(v222 + v457.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v457.m256i_i64[1], v222, 2);
                                                            v457.m256i_i64[3] = 6;
                                                            v457.m256i_i64[1] = v457.m256i_u8[16] << 16;
                                                            v457.m256i_i64[2] = v457.m256i_i64[1];
                                                            v223 = v457.m256i_i64[1].length;
                                                            if (v457.m256i_i32[6] >= v223) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v457.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v224 = GetPrimitiveArrayCritical(v457.m256i_i64[1], 0);
                                                            v457.m256i_i32[4] = *(v224 + v457.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v457.m256i_i64[1], v224, 2);
                                                            v457.m256i_i64[3] = 7;
                                                            v457.m256i_i64[1] = (int)(v457.m256i_i16[8] << 8);
                                                            v457.m256i_i64[2] = v457.m256i_i64[1];
                                                            v225 = v457.m256i_i64[1].length;
                                                            if ((v457.m256i_i32[6] >= v225) || (v457.m256i_i32[6] < 0)) {
                                                                // goto LABEL_305;
                                                            }
                                                            v226 = GetPrimitiveArrayCritical(v457.m256i_i64[1], 0);
                                                            v457.m256i_i32[4] = *(v226 + v457.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v457.m256i_i64[1], v226, 2);
                                                            v457.m256i_i64[3] = 255;
                                                            v457.m256i_i64[1] = v457.m256i_u8[16];
                                                            *(v457.m256i_u64[1]) = *v457.m256i_i8;
                                                            v457.m256i_i64[0] = v457.m256i_i64[2];
                                                            if (v464 >= 0xFF) {
                                                            } else {
                                                                v232 = v464 + 1;
                                                            }
                                                            if (v457.m256i_i32[2] != 0) {
                                                                if (v135 == 0) {
                                                                    // goto LABEL_449;
                                                                }
                                                                if ((((int)v456) >= v135.length) || (((int)v456) < 0)) {
                                                                    // goto LABEL_305;
                                                                }
                                                                SetLongArrayRegion(v135, (int)v456, 1, v457.m256i_i64[0]);
                                                                v455 = v478;
                                                                v456 = v464;
                                                                if (((int)v478) < ((int)v464)) {
                                                                    if (v232 == 255) {
                                                                    } else {
                                                                        v273 = v232 + 1;
                                                                    }
                                                                    v456 = v478;
                                                                    v277 = v478 + 8;
                                                                    v457.m256i_i32[0] = v478 + 8;
                                                                    // goto LABEL_178;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(14579, v482))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v243 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v482 = v243.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v245 = NewGlobalRef(v482);
                                                                    v237 = sub_46EF4360ED20(env, 14579, v245);
                                                                }
                                                                v455 = sub_46EF4360F510(env, v237);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v455 == 0) {
                                                                    // goto LABEL_449;
                                                                }
                                                                if ((((int)v237) >= v455.length) || (((int)v237) < 0)) {
                                                                    // goto LABEL_305;
                                                                }
                                                                SetLongArrayRegion(v135, (int)v237, 1, v457.m256i_i64[0]);
                                                                v455 = v478;
                                                                v456 = v464;
                                                                if (((int)v478) >= ((int)v464)) {
                                                                    uS.g = v135;
                                                                    v286 = new ConcurrentHashMap();
                                                                    if (v286 != 0) {
                                                                        if (v286 == 0) {
                                                                            // goto LABEL_449;
                                                                        }
                                                                        super.<init>();
                                                                        uS.h = v286;
                                                                        v455 = 26932;
                                                                        v457.m256i_i64[0] = 0x6DD19D3D96E91E1A;
                                                                        v456 = uS.b ^ 0x6DD18CAB3D254344;
                                                                        if (((int)(NativeSupport.raw(14584, v461))) == 0) {
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (lookup == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v292 = Object.lookup();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            // goto LABEL_4;
                                                                            if (Class.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v294 = new Class[3];
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v294[0] = MethodHandles.Lookup.class;
                                                                            if (String.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v294[1] = String.class;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v294[2] = MethodType.class;
                                                                            if (MethodType.methodType == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v301 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (self.findStatic == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v292.findStatic();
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
                                                                            v310 = new Class[2];
                                                                            v310[0] = Integer.TYPE;
                                                                            if (Long.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Long.TYPE == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v310[1] = Long.TYPE;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v317 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v319 = new Object[3];
                                                                            v319[0] = v292;
                                                                            v319[1] = "i";
                                                                            v319[2] = v317;
                                                                            if (InternalUtil.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v461 = InternalUtil.invokeMethodHandle();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.spreadOf == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v461 = InternalUtil.spreadOf();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v325 = NewGlobalRef(v461);
                                                                            v461 = sub_46EF4360ED20(env, 14584, v325);
                                                                        }
                                                                        v327 = new Object[2];
                                                                        v331 = Integer.valueOf();
                                                                        v327[0] = v331;
                                                                        v335 = Long.valueOf();
                                                                        v327[1] = v335;
                                                                        v339 = InternalUtil.invokeSpread();
                                                                        v455 = v339.intValue();
                                                                        uS.Z = (int)v455;
                                                                        v455 = 28396;
                                                                        v457.m256i_i64[0] = 0x534F178783B819C9;
                                                                        v456 = uS.b ^ 0x534F061128744497;
                                                                        if (((int)(NativeSupport.raw(14586, v461))) == 0) {
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (lookup == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v345 = Object.lookup();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            // goto LABEL_4;
                                                                            if (Class.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v347 = new Class[3];
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v347[0] = MethodHandles.Lookup.class;
                                                                            if (String.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v347[1] = String.class;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v347[2] = MethodType.class;
                                                                            if (MethodType.methodType == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v354 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (self.findStatic == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v345.findStatic();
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
                                                                            v363 = new Class[2];
                                                                            v363[0] = Integer.TYPE;
                                                                            if (Long.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Long.TYPE == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v363[1] = Long.TYPE;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v370 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v372 = new Object[3];
                                                                            v372[0] = v345;
                                                                            v372[1] = "i";
                                                                            v372[2] = v370;
                                                                            if (InternalUtil.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v461 = InternalUtil.invokeMethodHandle();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.spreadOf == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v461 = InternalUtil.spreadOf();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v378 = NewGlobalRef(v461);
                                                                            v461 = sub_46EF4360ED20(env, 14586, v378);
                                                                        }
                                                                        v380 = new Object[2];
                                                                        v384 = Integer.valueOf();
                                                                        v380[0] = v384;
                                                                        v388 = Long.valueOf();
                                                                        v380[1] = v388;
                                                                        v392 = InternalUtil.invokeSpread();
                                                                        v455 = v392.intValue();
                                                                        uS.O = (int)v455;
                                                                        v455 = 10157;
                                                                        v457.m256i_i64[0] = 0x2179B13C1B27508A;
                                                                        v456 = uS.b ^ 0x2179A0AAB0EB0DD4;
                                                                        if (((int)(NativeSupport.raw(14587, v461))) == 0) {
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (lookup == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v398 = Object.lookup();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            // goto LABEL_4;
                                                                            if (Class.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v400 = new Class[3];
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v400[0] = MethodHandles.Lookup.class;
                                                                            if (String.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v400[1] = String.class;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v400[2] = MethodType.class;
                                                                            if (MethodType.methodType == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v407 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (self.findStatic == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v398.findStatic();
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
                                                                            v416 = new Class[2];
                                                                            v416[0] = Integer.TYPE;
                                                                            if (Long.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Long.TYPE == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v416[1] = Long.TYPE;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v423 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v425 = new Object[3];
                                                                            v425[0] = v398;
                                                                            v425[1] = "i";
                                                                            v425[2] = v423;
                                                                            if (InternalUtil.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v461 = InternalUtil.invokeMethodHandle();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.spreadOf == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v461 = InternalUtil.spreadOf();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v431 = NewGlobalRef(v461);
                                                                            v461 = sub_46EF4360ED20(env, 14587, v431);
                                                                        }
                                                                        v433 = new Object[2];
                                                                        v437 = Integer.valueOf();
                                                                        v433[0] = v437;
                                                                        v441 = Long.valueOf();
                                                                        v433[1] = v441;
                                                                        v445 = InternalUtil.invokeSpread();
                                                                        v455 = v445.intValue();
                                                                        uS.l = (int)v455;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v232 == 255) {
                                                                    // goto LABEL_269;
                                                                }
                                                                ++v232;
                                                            }
                                                            // label LABEL_269:
                                                            v477 = 0;
                                                            v464 = v464;
                                                            v456 = v478;
                                                            v183 = v478 + 8;
                                                            v457.m256i_i32[0] = v478 + 8;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v137 == 0) {
                                                                // goto LABEL_449;
                                                            }
                                                            v455 = v137.substring(v456);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(14581, v481))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v249 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v481 = v249.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v251 = NewGlobalRef(v481);
                                                                v248 = sub_46EF4360ED20(env, 14581, v251);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v455 == 0) {
                                                                // goto LABEL_449;
                                                            }
                                                            v455 = v455.getBytes(v248);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v456 = v174;
                                                            v457.m256i_i64[0] = v455;
                                                            v457.m256i_i32[2] = 0;
                                                            if (v455 == 0) {
                                                                // goto LABEL_449;
                                                            }
                                                            if (v457.m256i_i32[2] >= v455.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v457.m256i_i32[2] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v254 = GetPrimitiveArrayCritical(v455, 0);
                                                            v457.m256i_i32[0] = *(v254 + v457.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v455, v254, 2);
                                                            v457.m256i_i64[0] = ((long)v457.m256i_u32[0]) << 56;
                                                            v457.m256i_i64[1] = v455;
                                                            v457.m256i_i32[4] = 1;
                                                            if (v457.m256i_i32[4] >= v455.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v457.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v256 = GetPrimitiveArrayCritical(v455, 0);
                                                            v457.m256i_i32[2] = *(v256 + v457.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v455, v256, 2);
                                                            v457.m256i_i64[2] = 2;
                                                            v457.m256i_i64[0] = ((long)v457.m256i_u8[8]) << 48;
                                                            v457.m256i_i64[1] = v455;
                                                            if (v457.m256i_i32[4] >= v455.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v457.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v258 = GetPrimitiveArrayCritical(v455, 0);
                                                            v457.m256i_i32[2] = *(v258 + v457.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v455, v258, 2);
                                                            v457.m256i_i64[2] = 3;
                                                            v457.m256i_i64[0] = ((long)v457.m256i_u8[8]) << 40;
                                                            v457.m256i_i64[1] = v455;
                                                            if (v457.m256i_i32[4] >= v455.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v457.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v260 = GetPrimitiveArrayCritical(v455, 0);
                                                            v457.m256i_i32[2] = *(v260 + v457.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v455, v260, 2);
                                                            v457.m256i_i64[2] = 4;
                                                            v457.m256i_i64[0] = ((long)v457.m256i_u8[8]) << 32;
                                                            v457.m256i_i64[1] = v455;
                                                            if (v457.m256i_i32[4] >= v455.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v457.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v262 = GetPrimitiveArrayCritical(v455, 0);
                                                            v457.m256i_i32[2] = *(v262 + v457.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v455, v262, 2);
                                                            v457.m256i_i64[2] = 5;
                                                            v457.m256i_i64[0] = (int)(v457.m256i_i32[2] << 24);
                                                            v457.m256i_i64[1] = v455;
                                                            if (v457.m256i_i32[4] >= v455.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v457.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v264 = GetPrimitiveArrayCritical(v455, 0);
                                                            v457.m256i_i32[2] = *(v264 + v457.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v455, v264, 2);
                                                            v457.m256i_i64[2] = 6;
                                                            v457.m256i_i64[0] = v457.m256i_u8[8] << 16;
                                                            v457.m256i_i64[1] = v455;
                                                            if (v457.m256i_i32[4] >= v455.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v457.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v266 = GetPrimitiveArrayCritical(v455, 0);
                                                            v457.m256i_i32[2] = *(v266 + v457.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v455, v266, 2);
                                                            v457.m256i_i64[2] = 7;
                                                            v457.m256i_i64[0] = (int)(v457.m256i_i16[4] << 8);
                                                            v457.m256i_i64[1] = v455;
                                                            if ((v457.m256i_i32[4] >= v455.length) || (v457.m256i_i32[4] < 0)) {
                                                                // goto LABEL_305;
                                                            }
                                                            v268 = GetPrimitiveArrayCritical(v455, 0);
                                                            v457.m256i_i32[2] = *(v268 + v457.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v455, v268, 2);
                                                            *v457.m256i_i8 = v457.m256i_u8[8] | ((int)v457.m256i_u64[0]);
                                                            *(v457.m256i_u64[1]) = *v457.m256i_i8;
                                                            v457.m256i_i64[0] = v457.m256i_i64[2];
                                                            v457.m256i_i32[2] = 8;
                                                            v457.m256i_i64[1] = new byte[8];
                                                            v174 = v174 + 1;
                                                            if (v457.m256i_i64[1] == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                        }
                                                    }
                                                    // goto LABEL_4;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_305;
                }
            }
            // label LABEL_449:
            // label LABEL_450:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
