package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Hd
public class Hd {

    private static int L; // I
    private static int K; // I
    private CQ E; // La/CQ;
    private Map v; // Ljava/util/Map;
    private static AY[] j; // [La/AY;
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static Object[] e; // [Ljava/lang/Object;
    private static String[] f; // [Ljava/lang/String;

    public Hd() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef39dc0830  ((La/M;La/DH;)La/DH;)
    // lift confidence: medium
    public DH b(M arg0, DH arg1) {
            long v14;
            long v18;
            long v29;
            long v34;
            long v36;
            long v47;
            long v52;
            long v54;
            long v56;
            long v59;
            long v67;
            long v74;
            long v78;
            long v81;
            long v87;
            long v89;
            long v94;
            long v97;
            long v99;
            long v101;
            long v104;

        v94 = Objects.requireNonNull(arg1);
        if (self.v == 0) {
            // goto LABEL_37;
        }
        v94 = self.v.entrySet();
        if (((int)(NativeSupport.raw(80951, v97))) == 0) {
            v29 = Object.lookup();
            v34 = env;
            NativeSupport.raw(a1, Boolean.class);
            v36 = new Class[1];
            v36[0] = Object.class;
            v104 = MethodType.methodType();
            v47 = new Class[3];
            v47[0] = M.class;
            v47[1] = DH.class;
            v52 = env;
            NativeSupport.raw(a1, v47, 2);
            v89 = (int)(((int)(v47 >>> 32)) >>> 32);
            v54 = MethodType.methodType();
            v89 = 6;
            v101 = MethodHandleNatives.linkMethodHandleConstant();
            v56 = new Class[1];
            v56[0] = Map.Entry.class;
            v99 = MethodType.methodType();
            return null;
            v59 = new Class[6];
            v59[0] = MethodHandles.Lookup.class;
            v59[1] = String.class;
            v59[2] = MethodType.class;
            v59[3] = MethodType.class;
            v59[4] = MethodHandle.class;
            v59[5] = MethodType.class;
            v67 = MethodType.methodType();
            v29.findStatic();
            return null;
            v74 = new Class[2];
            v74[0] = M.class;
            v74[1] = DH.class;
            v78 = MethodType.methodType();
            v81 = new Object[6];
            v81[0] = v29;
            v81[1] = "test";
            v81[2] = v78;
            v81[3] = v104;
            v81[4] = v101;
            v81[5] = v99;
            v97 = InternalUtil.invokeMethodHandle();
            v97 = InternalUtil.spreadOf();
            v87 = NewGlobalRef(v97);
            v97 = sub_46EF4360ED20(a1, 80951, v87);
        }
        v14 = new Object[2];
        v14[0] = arg0;
        v14[1] = arg1;
        v18 = InternalUtil.invokeSpread();
        if (v94 == 0) {
            // goto LABEL_37;
        }
        v94 = v94.removeIf(v18);
        if (self.E != 0) {
            v94 = self.E.e(arg0);
            if ((DH.class == 0) || ((v94 instanceof DH) != 0)) {
                return null;
            }
            // label LABEL_38:
            return null;
        }
        // label LABEL_37:
        // goto LABEL_38;
    }

    // native EA: 0x46ef39dc1a80  ((La/CEi;J)Z)
    // lift confidence: low
    public boolean b(CEi arg0, long arg1) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallNonvirtualVoidMethodA x1, CallObjectMethodA x2, ExceptionCheck x193, ExceptionClear x4, ExceptionOccurred x8, GetObjectField x2, GetStaticLongField x1, GetStaticObjectField x52, IsInstanceOf x4, NewGlobalRef x18, NewObjectArray x72, NewStringUTF x36, PopLocalFrame x3, SetObjectArrayElement x208, Throw x4, ThrowNew x4
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef39dccf00  (()V)
    // lift confidence: medium
    public void m() {
        if (self.E == 0) {
            // label LABEL_20:
            return;
        }
        self.E.R();
        if (self.v != 0) {
            self.v.clear();
            return;
        }
        // goto LABEL_20;
    }

    // native EA: 0x46ef39dcd250  ((Ljava/util/function/Consumer;)V)
    // lift confidence: low
    public void m(Consumer arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v32;
            long v34;
            long v40;
            long v45;
            long v54;
            long v56;
            long v62;
            long v64;
            long v69;
            long v70;
            long v74;
            long v87;
            long v90;
            long v92;
            long v93;
            long v96;
            long v99;
            long v101;
            long v105;
            long v110;
            long v112;
            long v115;
            long v117;
            long v123;
            long v125;
            long v131;
            long v132;
            long v136;
            int v139;
            int v153;
            long v159;
            long v161;
            long v168;
            long v172;
            long v180;
            long v182;
            long v188;
            long v190;
            int v192;
            long v199;
            long v202;
            long v206;
            long v208;
            long v213;
            long v214;
            long v218;
            long v219;
            long v222;
            long v224;
            long v231;
            long v236;
            long v245;
            long v247;
            long v253;
            long v261;
            long v263;
            long v270;
            long v275;
            long v284;
            long v286;
            long v292;
            long v294;
            long v299;
            long v300;
            long v304;
            long v309;
            long v310;
            long v314;
            long v319;
            long v320;
            long v324;
            long v326;
            long v328;
            long v335;
            long v340;
            long v349;
            long v351;
            long v357;
            long v360;
            long v367;
            long v368;
            long v369;
            long v376;
            long v380;

        if (Hd.class == 0) {
            // goto LABEL_4;
        }
        if (Hd.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v9 = Hd.a ^ 0x2D91646C6185;
        if (((int)(NativeSupport.raw(80960, v367))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v159 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v161 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v161[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v161[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v161[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v168 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v376 = v159.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v172 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v172[0] = Long.TYPE;
            v172[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v180 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v182 = new Object[3];
            v182[0] = v159;
            v182[1] = "\u00dd";
            v182[2] = v180;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v367 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v367 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v188 = NewGlobalRef(v367);
            v367 = sub_46EF4360ED20(a1, 80960, v188);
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
        if (self == 0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
        }
        if (Hd.class == 0) {
            // goto LABEL_4;
        }
        if (self.E == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CQ.class == 0) {
            // goto LABEL_4;
        }
        if (self.M == 0) {
            // goto LABEL_4;
        }
        if (self.E == 0) {
            // goto LABEL_268;
        }
        v369 = self.E.M();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Collection.class == 0) {
            // goto LABEL_4;
        }
        if (self.iterator == 0) {
            // goto LABEL_4;
        }
        if (v369 == 0) {
            // goto LABEL_268;
        }
        v369 = v369.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Iterator.class == 0) {
            // goto LABEL_4;
        }
        // label LABEL_31:
        if (self.hasNext == 0) {
            // goto LABEL_4;
        }
        if (v369 == 0) {
            // goto LABEL_268;
        }
        v368 = (int)(v369.hasNext());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)v368) == 0) {
            // goto LABEL_192;
        }
        if (self.next == 0) {
            // goto LABEL_4;
        }
        if (v369 == 0) {
            // goto LABEL_265;
        }
        v368 = v369.next();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (DH.class == 0) {
            // goto LABEL_4;
        }
        if ((v368 instanceof DH) == 0) {
            // label LABEL_317:
            // goto LABEL_266;
        }
        if (v21 == 0) {
            // goto LABEL_319;
        }
        if (((int)(NativeSupport.raw(80963, v367))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v32 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v34 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v34[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v34[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v34[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v40 = MethodType.methodType();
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
            v32.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v45 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v45[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v45[1] = Long.TYPE;
            v45[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v54 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v56 = new Object[3];
            v56[0] = v32;
            v56[1] = "\u00c0";
            v56[2] = v54;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v367 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v367 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v62 = NewGlobalRef(v367);
            v367 = sub_46EF4360ED20(a1, 80963, v62);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v64 = new Object[3];
        v64[0] = v368;
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v69 = Long.valueOf();
        v64[1] = v69;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v70 = Long.valueOf();
        v64[2] = v70;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v74 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (List.class == 0) {
            // goto LABEL_4;
        }
        if (self.iterator == 0) {
            // goto LABEL_4;
        }
        if (v74 == 0) {
            // label LABEL_265:
            // label LABEL_266:
            if (NullPointerException.class == 0) {
                // goto LABEL_4;
            }
            // label LABEL_267:
            // goto LABEL_4;
        }
        v368 = v74.iterator();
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
            if (v368 == 0) {
                // goto LABEL_265;
            }
            v368 = (int)(v368.hasNext());
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v368) == 0) {
                if (v21 == 0) {
                    // label LABEL_192:
                    if (self == 0) {
                        if (NullPointerException.class == 0) {
                            // goto LABEL_4;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                    }
                    if (Hd.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.v == 0) {
                        // goto LABEL_4;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Map.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.values == 0) {
                        // goto LABEL_4;
                    }
                    if (self.v != 0) {
                        v368 = self.v.values();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (Collection.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.iterator == 0) {
                            // goto LABEL_4;
                        }
                        if (v368 != 0) {
                            v368 = v368.iterator();
                            // goto LABEL_319;
                            // goto LABEL_4;
                        }
                    }
                    // label LABEL_268:
                    if (NullPointerException.class == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_267;
                }
                v153 = 0 + 1;
                if ((0 + 1) >= 0x100) {
        }
                if (Iterator.class == 0) {
                    // goto LABEL_4;
                }
                // goto LABEL_31;
            }
            if (self.next == 0) {
                // goto LABEL_4;
            }
            if (v368 == 0) {
                // goto LABEL_265;
            }
            v368 = v368.next();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v21 == 0) {
                while (1) {
                    if (CPf.class == 0) {
                        // goto LABEL_4;
                    }
                    if ((v368 instanceof CPf) == 0) {
                        // goto LABEL_317;
                    }
                    if (((int)(NativeSupport.raw(80973, v367))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        if (lookup == 0) {
                            // goto LABEL_4;
                        }
                        v261 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v263 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_4;
                        }
                        v263[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        v263[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v263[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_4;
                        }
                        v270 = MethodType.methodType();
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
                        v380 = v261.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v275 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v275[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_4;
                        }
                        v275[1] = Long.TYPE;
                        v275[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v284 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v286 = new Object[3];
                        v286[0] = v261;
                        v286[1] = "\u00c0";
                        v286[2] = v284;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_4;
                        }
                        v367 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_4;
                        }
                        v367 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v292 = NewGlobalRef(v367);
                        v367 = sub_46EF4360ED20(a1, 80973, v292);
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v294 = new Object[3];
                    v294[0] = v368;
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_4;
                    }
                    v299 = Long.valueOf();
                    v294[1] = v299;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v300 = Long.valueOf();
                    v294[2] = v300;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_4;
                    }
                    v304 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Consumer.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.accept == 0) {
                        // goto LABEL_4;
                    }
                    if (arg0 == 0) {
                        // goto LABEL_265;
                    }
                    arg0.accept(v304);
                    // goto LABEL_4;
                    v192 = 0 + 1;
                    if ((0 + 1) < 0x100) {
        }
                    // label LABEL_319:
                    if (Iterator.class == 0) {
                        // goto LABEL_330;
                    }
                    if (self.hasNext == 0) {
                        // goto LABEL_330;
                    }
                    if (v369 == 0) {
                        // goto LABEL_328;
                    }
                    v368 = (int)(v369.hasNext());
                    if (NativeSupport.hasException()) {
                        // goto LABEL_330;
                    }
                    if (((int)v368) == 0) {
                        // goto LABEL_4;
                    }
                    if (self.next == 0) {
                        // goto LABEL_330;
                    }
                    if (v369 == 0) {
                        // label LABEL_328:
                        v309 = env;
                        if (NullPointerException.class != 0) {
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // label LABEL_330:
                            v310 = NativeSupport.exceptionOccurred();
                        } else {
                            v310 = NativeSupport.raw(a1);
                        }
                        v202 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_345;
                        }
                        if ((NativeSupport.raw(a1, v310, Pl.class)) == 0) {
                            // goto LABEL_346;
                        }
                        if (((int)(NativeSupport.raw(80972, v367))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            if (lookup == 0) {
                                // goto LABEL_4;
                            }
                            v326 = Object.lookup();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (Class.class == 0) {
                                // goto LABEL_4;
                            }
                            v328 = new Class[3];
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_4;
                            }
                            v328[0] = MethodHandles.Lookup.class;
                            if (String.class == 0) {
                                // goto LABEL_4;
                            }
                            v328[1] = String.class;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v328[2] = MethodType.class;
                            if (MethodType.methodType == 0) {
                                // goto LABEL_4;
                            }
                            v335 = MethodType.methodType();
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
                            v326.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_4;
                            if (Class.class == 0) {
                                // goto LABEL_4;
                            }
                            v340 = new Class[3];
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v340[0] = Object.class;
                            if (Long.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Long.TYPE == 0) {
                                // goto LABEL_4;
                            }
                            v340[1] = Long.TYPE;
                            v340[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_4;
                            }
                            v349 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v351 = new Object[3];
                            v351[0] = v326;
                            v351[1] = "\u00dd";
                            v351[2] = v349;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_4;
                            }
                            v367 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_4;
                            }
                            v367 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v357 = NewGlobalRef(v367);
                            v367 = sub_46EF4360ED20(a1, 80972, v357);
                        }
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v314 = new Object[3];
                        v314[0] = v310;
                        if (Long.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_4;
                        }
                        v319 = Long.valueOf();
                        v314[1] = v319;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v320 = Long.valueOf();
                        v314[2] = v320;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_4;
                        }
                        v324 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (v324 != 0) {
                            // goto LABEL_230;
                        }
                        // goto LABEL_268;
                    }
                    v368 = v324.next();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_330;
                    }
                }
            }
            if (CEi.class == 0) {
                // goto LABEL_4;
            }
            if ((v368 instanceof CEi) == 0) {
                // goto LABEL_317;
            }
            if (self == 0) {
                v87 = env;
                if (NullPointerException.class == 0) {
                    v199 = NativeSupport.raw(a1);
                    // goto LABEL_207;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_216;
                }
            }
            if (Hd.class == 0) {
                break;
            }
            if (self.v == 0) {
                break;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_216;
            }
            if (((int)(NativeSupport.raw(80967, v367))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_216;
                }
                if (lookup == 0) {
                    // goto LABEL_216;
                }
                v90 = Object.lookup();
                // goto LABEL_216;
                v92 = env;
                if (Class.class == 0) {
                    // goto LABEL_190;
                }
                v93 = NativeSupport.raw(a1, 3, Class.class, 0);
                v92 = env;
                // label LABEL_190:
                v190 = NativeSupport.raw(a1);
                // goto LABEL_217;
                NativeSupport.raw(a1, v93, 2, v96);
                if (methodType == 0) {
                    // goto LABEL_216;
                }
                v99 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_216;
                }
                // goto LABEL_216;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_216;
                }
                v101 = env;
                if (self.findStatic == 0) {
                    v190 = NativeSupport.raw(a1);
                    // goto LABEL_217;
                }
                v360 = NativeSupport.raw(a1, aBxes);
                v90.findStatic();
                // goto LABEL_216;
                v92 = env;
                if (Class.class == 0) {
                    // goto LABEL_190;
                }
                v105 = NativeSupport.raw(a1, 3, Class.class, 0, v360, v99, MethodHandles.Lookup.class);
                v92 = env;
                if (Object.class == 0) {
                    // goto LABEL_190;
                }
                NativeSupport.raw(a1, v105, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_216;
                }
                v110 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_261;
                }
                v112 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v105[1] = v112;
                v105[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_216;
                }
                v115 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_216;
                }
                v92 = env;
                if (Object.class == 0) {
                    // goto LABEL_190;
                }
                v117 = NativeSupport.raw(a1, 3, Object.class, 0, v105);
                v117[0] = v90;
                v117[1] = "\u00c0";
                v117[2] = v115;
                if (InternalUtil.class == 0) {
                    // goto LABEL_216;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_216;
                }
                v367 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_216;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_216;
                }
                v367 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_216;
                }
                v123 = NewGlobalRef(v367);
                v367 = sub_46EF4360ED20(a1, 80967, v123);
            }
            v92 = env;
            if (Object.class == 0) {
                // goto LABEL_190;
            }
            v125 = NativeSupport.raw(a1, 3, Object.class, 0);
            v125[0] = v368;
            if (Long.class == 0) {
                // goto LABEL_216;
            }
            if (Long.class == 0) {
                // goto LABEL_216;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_216;
            }
            v131 = Long.valueOf();
            v125[1] = v131;
            if (NativeSupport.hasException()) {
                // goto LABEL_216;
            }
            v132 = Long.valueOf();
            v125[2] = v132;
            if (NativeSupport.hasException()) {
                // goto LABEL_216;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_216;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_216;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_216;
            }
            v136 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_216;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_216;
            }
            if (Map.class == 0) {
                // goto LABEL_216;
            }
            if (self.containsKey == 0) {
                // goto LABEL_216;
            }
            if (self.v == 0) {
                // goto LABEL_214;
            }
            v368 = self.v.containsKey(v136);
            if (NativeSupport.hasException()) {
                // goto LABEL_216;
            }
            if (((int)v368) == 0) {
                if (Consumer.class == 0) {
                    // goto LABEL_216;
                }
                if (self.accept == 0) {
                    // goto LABEL_216;
                }
                if (v368 == 0) {
                    // label LABEL_214:
                    v110 = env;
                    if (NullPointerException.class != 0) {
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // label LABEL_216:
                        v190 = NativeSupport.exceptionOccurred();
                    } else {
                        // label LABEL_261:
                        v190 = NativeSupport.raw(a1);
                    }
                    // label LABEL_217:
                    v206 = env;
                    if (Pl.class != 0) {
                        if ((NativeSupport.raw(a1, v190, Pl.class)) != 0) {
                            // label LABEL_219:
                            if (((int)(NativeSupport.raw(80969, v367))) != 0) {
                                // label LABEL_220:
                                v208 = new Object[3];
                                v208[0] = v190;
                                v213 = Long.valueOf();
                                v208[1] = v213;
                                v214 = Long.valueOf();
                                v208[2] = v214;
                                v218 = InternalUtil.invokeSpread();
                                if (v218 == 0) {
                                    // goto LABEL_265;
                                }
                                // label LABEL_230:
                                v219 = env;
                                // goto LABEL_347;
                            } else {
                                v222 = Object.lookup();
                                v224 = new Class[3];
                                v224[0] = MethodHandles.Lookup.class;
                                v224[1] = String.class;
                                v224[2] = MethodType.class;
                                v231 = MethodType.methodType();
                                v222.findStatic();
                                v236 = new Class[3];
                                v236[0] = Object.class;
                                v236[1] = Long.TYPE;
                                v236[2] = Long.TYPE;
                                v245 = MethodType.methodType();
                                v247 = new Object[3];
                                v247[0] = v222;
                                v247[1] = "\u00dd";
                                v247[2] = v245;
                                v367 = InternalUtil.invokeMethodHandle();
                                v367 = InternalUtil.spreadOf();
                                v253 = NewGlobalRef(v367);
                                v367 = sub_46EF4360ED20(a1, 80969, v253);
                                // goto LABEL_220;
                            }
                            // goto LABEL_4;
                        }
                    } else {
                        NativeSupport.raw(a1);
                    }
                    Throw(v190);
                    // goto LABEL_4;
                }
                v218.accept(&0x1A693537B54C158B);
                if (NativeSupport.hasException()) {
                    // goto LABEL_216;
                }
            }
            if (0 >= 0xFF) {
            } else {
                v139 = 0 + 1;
            }
            if (Iterator.class == 0) {
                // goto LABEL_4;
            }
        }
        v199 = NativeSupport.exceptionOccurred();
        // label LABEL_207:
        v202 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v199, Pl.class)) != 0) {
                // goto LABEL_219;
            }
        } else {
            // label LABEL_345:
            NativeSupport.raw(a1);
        }
        // label LABEL_346:
        v219 = env;
        // label LABEL_347:
        NativeSupport.raw(a1);
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef39dd1a30  ((La/M;La/DH;Ljava/util/Map$Entry;)Z)
    // lift confidence: low
    private static boolean lambda$put$0(M arg0, DH arg1, Map.Entry arg2) {
            long v12;
            long v17;
            long v18;
            long v22;
            long v24;
            long v25;
            long v26;
            long v28;
            long v30;
            long v33;
            long v41;
            long v45;
            long v51;
            long v54;
            long v56;
            long v62;
            long v67;
            long v68;
            long v70;
            long v72;
            long v73;
            long v79;
            long v80;
            long v84;
            long v86;
            long v87;
            long v89;
            byte v91;
            long v92;
            long v95;
            long v96;
            long v102;
            long v103;
            long v107;
            int v109;
            long v111;
            long v112;
            long v118;
            long v119;
            long v123;
            int v125;
            long v127;
            long v128;
            long v130;
            byte v132;
            long v135;
            long v136;
            long v142;
            long v143;
            long v147;
            long v149;
            long v150;
            long v152;
            long v154;
            long v155;
            long v158;
            long v162;
            long v164;
            long v169;
            long v170;
            long v175;
            long v177;
            long v181;
            long v182;
            long v185;
            long v186;
            long v192;
            long v194;
            long v198;
            long v200;
            long v201;
            long v205;
            long v209;
            long v211;
            long v216;
            long v218;
            long v225;
            long v227;
            long v232;
            long v233;
            long v238;
            long v240;
            long v244;
            long v245;
            long v248;
            long v254;
            long v255;
            long v259;
            long v262;
            long v264;
            long v271;
            long v276;
            long v279;
            long v287;
            long v289;
            long v295;
            long v299;
            long v300;
            long v304;
            int v305;
            long v307;
            long v308;
            long v314;
            long v315;
            long v316;
            long v318;
            long v320;
            long v326;
            long v329;
            long v332;
            long v338;
            long v342;
            long v344;
            long v351;
            long v356;
            long v359;
            long v367;
            long v369;
            long v376;
            long v382;
            long v384;
            long v388;
            long v390;
            long v396;
            long v400;
            long v402;
            long v408;
            long v412;
            long v413;
            long v419;
            long v421;
            long v425;
            long v427;
            long v433;
            long v437;
            long v439;
            long v445;
            long v449;
            int v451;
            long v453;
            long v455;
            long v457;
            long v458;
            long v464;
            long v465;
            long v469;
            long v472;
            long v474;
            long v477;
            long v480;
            long v482;
            long v490;
            long v496;
            long v498;
            long v504;
            long v506;
            long v512;
            long v513;
            long v517;
            long v522;
            long v524;
            long v525;
            long v531;
            long v532;
            long v536;
            int v538;
            long v542;
            long v549;
            long v554;
            long v556;
            long v561;
            long v565;
            long v567;
            long v572;
            long v576;
            long v582;
            long v593;
            long v599;
            long v601;
            long v607;
            long v610;
            long v616;
            long v617;
            long v622;
            long v624;
            long v630;
            long v635;
            long v644;
            long v646;
            long v652;
            long v654;
            long v655;
            long v657;
            long v660;
            long v677;
            long v678;
            long v679;
            long v680;
            long v681;
            long v682;

        if (((int)(NativeSupport.raw(80965, v677))) == 0) {
            v30 = Object.lookup();
            v33 = new Class[3];
            v33[0] = MethodHandles.Lookup.class;
            v33[1] = String.class;
            v33[2] = MethodType.class;
            v41 = MethodType.methodType();
            v679 = v30.findStatic();
            return false;
            v45 = new Class[2];
            v51 = GetStaticObjectField(Long.class);
            v45[0] = v51;
            v45[1] = Long.TYPE;
            v54 = MethodType.methodType();
            v56 = new Object[3];
            v56[0] = v30;
            v56[1] = "\u00dd";
            v56[2] = v54;
            v677 = InternalUtil.invokeMethodHandle();
            v677 = InternalUtil.spreadOf();
            v62 = NewGlobalRef(v677);
            v677 = sub_46EF4360ED20(a1, 80965, v62);
        }
        v12 = new Object[2];
        v17 = Long.valueOf();
        v12[0] = v17;
        v18 = Long.valueOf();
        v12[1] = v18;
        v22 = InternalUtil.invokeSpread();
        if (Map.Entry.class == 0) {
            // goto LABEL_52;
        }
        if (self.getKey == 0) {
            // goto LABEL_52;
        }
        if (arg2 != 0) {
            v24 = arg2.getKey();
            if (NativeSupport.hasException()) {
                // label LABEL_19:
                v25 = NativeSupport.exceptionOccurred();
                // goto LABEL_20;
            }
            v67 = env;
            if (wX.class == 0) {
                // goto LABEL_115;
            }
            if ((NativeSupport.raw(a1, v24, wX.class)) != 0) {
                if (((int)(NativeSupport.raw(80971, v677))) != 0) {
                    // label LABEL_79:
                    v95 = env;
                    if (Object.class == 0) {
                        v68 = NativeSupport.raw(a1);
                        // goto LABEL_53;
                    }
                    v96 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v96[0] = v24;
                    v102 = Long.valueOf();
                    v96[1] = v102;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_19;
                    }
                    v103 = Long.valueOf();
                    v96[2] = v103;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_19;
                    }
                    v107 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_19;
                    }
                    v109 = v107.intValue();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_19;
                    }
                    v678 = v109 >> 4;
                    if (v22 == 0) {
                        // goto LABEL_270;
                    }
                    if (((int)(NativeSupport.raw(80976, v677))) != 0) {
                        // label LABEL_94:
                        v111 = env;
                        v112 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v112[0] = arg0;
                        v118 = Long.valueOf();
                        v112[1] = v118;
                        v119 = Long.valueOf();
                        v112[2] = v119;
                        v123 = InternalUtil.invokeSpread();
                        v125 = v123.intValue();
                        if (((int)v678) != v125) {
                            return false;
                        }
                        if (Map.Entry.class == 0) {
                            v26 = NativeSupport.exceptionOccurred();
                            v130 = env;
                            if ((NativeSupport.raw(a1, v26, Pl.class)) == 0) {
                                if ((v26 instanceof Pl) == 0) {
                                    // goto LABEL_609;
                                }
                                // goto LABEL_207;
                            }
                            // goto LABEL_119;
                            // goto LABEL_476;
                        }
                        if (self.getKey == 0) {
                            // goto LABEL_111;
                        }
                        v127 = arg2.getKey();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_111;
                        }
                        v522 = env;
                        if ((NativeSupport.raw(a1, v127, wX.class)) != 0) {
                            if (((int)(NativeSupport.raw(80984, v677))) != 0) {
                                // goto LABEL_481;
                            }
                            // label LABEL_526:
                            v572 = NativeSupport.exceptionOccurred();
                            // goto LABEL_604;
                            v524 = env;
                            v542 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v524 = env;
                            NativeSupport.raw(a1, v542, 0, MethodHandles.Lookup.class);
                            v524 = env;
                            NativeSupport.raw(a1, v542, 1, String.class);
                            v524 = env;
                            NativeSupport.raw(a1, v542, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_526;
                            }
                            v679 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_526;
                            }
                            if (Hd.class == 0) {
                                // goto LABEL_526;
                            }
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_526;
                            }
                            v549 = env;
                            if (self.findStatic != 0) {
                                NativeSupport.raw(a1, aBxes);
                                v679 = v678.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_526;
                                }
                                if (Integer.class == 0) {
                                    // goto LABEL_526;
                                }
                                v554 = env;
                                v682 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                                v524 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_603;
                                }
                                v556 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v524 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_603;
                                }
                                NativeSupport.raw(a1, v556, 0, Object.class);
                                if (Long.class == 0) {
                                    // goto LABEL_526;
                                }
                                v554 = env;
                                v561 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                v556[1] = v561;
                                v556[2] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_526;
                                }
                                v565 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_526;
                                }
                                v524 = env;
                                v567 = NativeSupport.raw(a1, 3, Object.class, 0, v556, v679);
                                v567[0] = v678;
                                v567[1] = "\u00c0";
                                v567[2] = v565;
                                v677 = InternalUtil.invokeMethodHandle();
                                v677 = InternalUtil.spreadOf();
                                v654 = NewGlobalRef(v677);
                                v677 = sub_46EF4360ED20(a1, 80984, v654);
                                // label LABEL_481:
                                v524 = env;
                                v525 = NativeSupport.raw(a1, 3, Object.class, 0);
                                v525[0] = v127;
                                v531 = Long.valueOf();
                                v525[1] = v531;
                                v532 = Long.valueOf();
                                v525[2] = v532;
                                v536 = InternalUtil.invokeSpread();
                                v538 = v536.intValue();
                                v305 = v538 >> 4;
                                // label LABEL_270:
                                v678 = v305;
                                if (((int)(NativeSupport.raw(80988, v677))) != 0) {
                                    // label LABEL_271:
                                    v307 = env;
                                    if (Object.class != 0) {
                                        v308 = NativeSupport.raw(a1, 3, Object.class, 0);
                                        v308[0] = arg0;
                                        v314 = Long.valueOf();
                                        v308[1] = v314;
                                        v315 = Long.valueOf();
                                        v308[2] = v315;
                                        v449 = InternalUtil.invokeSpread();
                                        v451 = v449.intValue();
                                        if (v451 != ((int)v678)) {
                                            return false;
                                        }
                                        v453 = arg2.getValue();
                                        v455 = env;
                                        if (CPf.class == 0) {
                                            // goto LABEL_556;
                                        }
                                        if ((NativeSupport.raw(a1, v453, CPf.class)) == 0) {
                                            v455 = env;
                                            NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
                                            // goto LABEL_555;
                                            // goto LABEL_556;
                                        }
                                        if (((int)(NativeSupport.raw(80993, v677))) == 0) {
                                            if (Object.class == 0) {
                                                // goto LABEL_555;
                                            }
                                            if (lookup == 0) {
                                                // goto LABEL_555;
                                            }
                                            v678 = Object.lookup();
                                            // goto LABEL_555;
                                            v457 = env;
                                            if (Class.class == 0) {
                                                // goto LABEL_610;
                                            }
                                            v576 = NativeSupport.raw(a1, 3, Class.class, 0);
                                            v457 = env;
                                            if (MethodHandles.Lookup.class == 0) {
                                                // goto LABEL_610;
                                            }
                                            NativeSupport.raw(a1, v576, 0, MethodHandles.Lookup.class);
                                            v457 = env;
                                            if (String.class == 0) {
                                                // goto LABEL_610;
                                            }
                                            NativeSupport.raw(a1, v576, 1, String.class);
                                            v457 = env;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_610;
                                            }
                                            NativeSupport.raw(a1, v576, 2, MethodType.class);
                                            if (MethodType.methodType == 0) {
                                                // goto LABEL_555;
                                            }
                                            v582 = MethodType.methodType();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_555;
                                            }
                                            if (Hd.class == 0) {
                                                // goto LABEL_555;
                                            }
                                            if (MethodHandles.Lookup.class == 0) {
                                                // goto LABEL_555;
                                            }
                                            v482 = env;
                                            if (self.findStatic == 0) {
                                                // goto LABEL_611;
                                            }
                                            NativeSupport.raw(a1, aBxes);
                                            v678 = v678.findStatic();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_555;
                                            }
                                            if (Long.class == 0) {
                                                // goto LABEL_555;
                                            }
                                            v455 = env;
                                            if (Long.TYPE == 0) {
                                                // goto LABEL_556;
                                            }
                                            v681 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                            v457 = env;
                                            if (Class.class == 0) {
                                                // goto LABEL_610;
                                            }
                                            v593 = NativeSupport.raw(a1, 3, Class.class, 0);
                                            v457 = env;
                                            if (Object.class == 0) {
                                                // goto LABEL_610;
                                            }
                                            NativeSupport.raw(a1, v593, 0, Object.class);
                                            v593[1] = Long.TYPE;
                                            v593[2] = Long.TYPE;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_555;
                                            }
                                            v599 = MethodType.methodType();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_555;
                                            }
                                            v457 = env;
                                            if (Object.class == 0) {
                                                // goto LABEL_610;
                                            }
                                            v601 = NativeSupport.raw(a1, 3, Object.class, 0, v593, v582);
                                            v601[0] = v678;
                                            v601[1] = "\u00c0";
                                            v601[2] = v599;
                                            if (InternalUtil.class == 0) {
                                                // goto LABEL_555;
                                            }
                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                // goto LABEL_555;
                                            }
                                            v677 = InternalUtil.invokeMethodHandle();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_555;
                                            }
                                            if (InternalUtil.spreadOf == 0) {
                                                // goto LABEL_555;
                                            }
                                            v677 = InternalUtil.spreadOf();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_555;
                                            }
                                            v655 = NewGlobalRef(v677);
                                            v677 = sub_46EF4360ED20(a1, 80993, v655);
                                        }
                                        v457 = env;
                                        if (Object.class == 0) {
                                            // goto LABEL_610;
                                        }
                                        v458 = NativeSupport.raw(a1, 3, Object.class, 0);
                                        v458[0] = v453;
                                        if (Long.class == 0) {
                                            // goto LABEL_555;
                                        }
                                        if (Long.class == 0) {
                                            // goto LABEL_555;
                                        }
                                        if (Long.valueOf == 0) {
                                            // goto LABEL_555;
                                        }
                                        v464 = Long.valueOf();
                                        v458[1] = v464;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_555;
                                        }
                                        v465 = Long.valueOf();
                                        v458[2] = v465;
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
                                        v469 = InternalUtil.invokeSpread();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_555;
                                        }
                                        if (Long.class == 0) {
                                            // goto LABEL_555;
                                        }
                                        if (self.longValue == 0) {
                                            // goto LABEL_555;
                                        }
                                        v678 = v469.longValue();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_555;
                                        }
                                        if (((int)(NativeSupport.raw(80997, v677))) != 0) {
                                            // goto LABEL_455;
                                        }
                                        // label LABEL_555:
                                        v607 = NativeSupport.exceptionOccurred();
                                        // goto LABEL_557;
                                        v457 = env;
                                        if (Class.class == 0) {
                                            // goto LABEL_610;
                                        }
                                        v474 = NativeSupport.raw(a1, 3, Class.class, 0);
                                        v457 = env;
                                        // label LABEL_610:
                                        v607 = NativeSupport.raw(a1);
                                        // goto LABEL_557;
                                        NativeSupport.raw(a1, v474, 2, v477);
                                        if (methodType == 0) {
                                            // goto LABEL_555;
                                        }
                                        v480 = Object.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_555;
                                        }
                                        // goto LABEL_555;
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_555;
                                        }
                                        v482 = env;
                                        NativeSupport.raw(a1, aBxes);
                                        v679 = v472.findStatic();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_555;
                                        }
                                        if (Long.class == 0) {
                                            // goto LABEL_555;
                                        }
                                        v455 = env;
                                        NativeSupport.raw(a1, Long.class, Long.TYPE);
                                        v457 = env;
                                        v490 = NativeSupport.raw(a1, 3, Class.class, 0);
                                        v457 = env;
                                        NativeSupport.raw(a1, v490, 0, Object.class);
                                        v490[1] = Long.TYPE;
                                        v490[2] = Long.TYPE;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_555;
                                        }
                                        v496 = Object.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_555;
                                        }
                                        v457 = env;
                                        v498 = NativeSupport.raw(a1, 3, Object.class, 0, v490, v480);
                                        v498[0] = v472;
                                        v498[1] = "\u00c0";
                                        v498[2] = v496;
                                        v677 = InternalUtil.invokeMethodHandle();
                                        v677 = InternalUtil.spreadOf();
                                        v504 = NewGlobalRef(v677);
                                        v677 = sub_46EF4360ED20(a1, 80997, v504);
                                        // label LABEL_455:
                                        v457 = env;
                                        v506 = NativeSupport.raw(a1, 3, Object.class, 0);
                                        v506[0] = arg1;
                                        v512 = Long.valueOf();
                                        v506[1] = v512;
                                        v513 = Long.valueOf();
                                        v506[2] = v513;
                                        v517 = InternalUtil.invokeSpread();
                                        v517.longValue();
                                        return false;
                                        // goto LABEL_555;
                                        // goto LABEL_610;
                                        // goto LABEL_555;
                                        // goto LABEL_610;
                                        // label LABEL_556:
                                        v607 = NativeSupport.raw(a1);
                                        // goto LABEL_557;
                                        // label LABEL_611:
                                        v607 = NativeSupport.raw(a1);
                                        // label LABEL_557:
                                        v70 = env;
                                        if ((NativeSupport.raw(a1, v607, Pl.class)) != 0) {
                                            if (((int)(NativeSupport.raw(80999, v677))) == 0) {
                                                v622 = Object.lookup();
                                                return false;
                                                v624 = new Class[3];
                                                v624[0] = MethodHandles.Lookup.class;
                                                v624[1] = String.class;
                                                v624[2] = MethodType.class;
                                                v630 = MethodType.methodType();
                                                return false;
                                                v678 = v622.findStatic();
                                                return false;
                                                v635 = new Class[3];
                                                v635[0] = Object.class;
                                                v635[1] = Long.TYPE;
                                                v635[2] = Long.TYPE;
                                                v644 = MethodType.methodType();
                                                v646 = new Object[3];
                                                v646[0] = v622;
                                                v646[1] = "\u00dd";
                                                v646[2] = v644;
                                                v677 = InternalUtil.invokeMethodHandle();
                                                v677 = InternalUtil.spreadOf();
                                                v652 = NewGlobalRef(v677);
                                                v677 = sub_46EF4360ED20(a1, 80999, v652);
                                            }
                                            v610 = new Object[3];
                                            v610[0] = v607;
                                            v616 = Long.valueOf();
                                            v610[1] = v616;
                                            v617 = Long.valueOf();
                                            v610[2] = v617;
                                            v259 = InternalUtil.invokeSpread();
                                            if (v259 == 0) {
                                                // label LABEL_219:
                                                return false;
                                            }
                                            // label LABEL_262:
                                            v300 = env;
                                            // label LABEL_574:
                                            NativeSupport.raw(a1, v259);
                                            return false;
                                        }
                                        // goto LABEL_573;
                                        // label LABEL_572:
                                        NativeSupport.raw(a1);
                                        // goto LABEL_573;
                                        v316 = NativeSupport.exceptionOccurred();
                                    } else {
                                        v316 = NativeSupport.raw(a1);
                                    }
                                    v70 = env;
                                    if (Pl.class == 0) {
                                        // goto LABEL_572;
                                    }
                                    if ((NativeSupport.raw(a1, v316, Pl.class)) == 0) {
                                        // goto LABEL_573;
                                    }
                                    // label LABEL_313:
                                    if (((int)(NativeSupport.raw(80992, v677))) != 0) {
                                        // goto LABEL_208;
                                    }
                                    v342 = Object.lookup();
                                    return false;
                                    v344 = new Class[3];
                                    v344[0] = MethodHandles.Lookup.class;
                                    v344[1] = String.class;
                                    v344[2] = MethodType.class;
                                    v351 = MethodType.methodType();
                                    return false;
                                    v342.findStatic();
                                    return false;
                                    v356 = new Class[3];
                                    v359 = env;
                                    NativeSupport.raw(a1, v356, 0, Object.class);
                                    v356[1] = Long.TYPE;
                                    v356[2] = Long.TYPE;
                                    v367 = MethodType.methodType();
                                    v369 = new Object[3];
                                    v369[0] = v342;
                                    v369[1] = "\u00dd";
                                    v369[2] = v367;
                                    v677 = InternalUtil.invokeMethodHandle();
                                    v677 = InternalUtil.spreadOf();
                                    v295 = NewGlobalRef(v677);
                                    // goto LABEL_248;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_296;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_296;
                                }
                                v679 = Object.lookup();
                                // goto LABEL_296;
                                v412 = env;
                                v413 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v412 = env;
                                NativeSupport.raw(a1, v413, 0, MethodHandles.Lookup.class);
                                v412 = env;
                                NativeSupport.raw(a1, v413, 1, String.class);
                                v412 = env;
                                NativeSupport.raw(a1, v413, 2, MethodType.class);
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_296;
                                }
                                v419 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_296;
                                }
                                // goto LABEL_296;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_296;
                                }
                                v421 = env;
                                if (self.findStatic == 0) {
                                    v329 = NativeSupport.raw(a1);
                                    // goto LABEL_297;
                                }
                                NativeSupport.raw(a1, aBxes);
                                v681 = v679.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_296;
                                }
                                if (Integer.class == 0) {
                                    // goto LABEL_296;
                                }
                                v425 = env;
                                if (Integer.TYPE == 0) {
                                    // label LABEL_477:
                                    v329 = NativeSupport.raw(a1);
                                    // label LABEL_297:
                                    v28 = env;
                                    if ((NativeSupport.raw(a1, v329, Pl.class)) == 0) {
                                        // goto LABEL_609;
                                    }
                                    // goto LABEL_313;
                                    // label LABEL_608:
                                    NativeSupport.raw(a1);
                                    // goto LABEL_609;
                                }
                                v682 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                                v412 = env;
                                v427 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v412 = env;
                                NativeSupport.raw(a1, v427, 0, Object.class);
                                if (Long.class == 0) {
                                    // goto LABEL_296;
                                }
                                v425 = env;
                                v433 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                v427[1] = v433;
                                v427[2] = Long.TYPE;
                                v437 = MethodType.methodType();
                                v412 = env;
                                v439 = NativeSupport.raw(a1, 3, Object.class, 0, v427, v419);
                                v439[0] = v679;
                                v439[1] = "\u00c0";
                                v439[2] = v437;
                                v677 = InternalUtil.invokeMethodHandle();
                                v677 = InternalUtil.spreadOf();
                                v445 = NewGlobalRef(v677);
                                v677 = sub_46EF4360ED20(a1, 80988, v445);
                                // goto LABEL_271;
                                // goto LABEL_296;
                                // goto LABEL_399;
                                // label LABEL_296:
                                v329 = NativeSupport.exceptionOccurred();
                                // goto LABEL_297;
                                // goto LABEL_477;
                                // label LABEL_399:
                                v329 = NativeSupport.raw(a1);
                                // goto LABEL_297;
                                // goto LABEL_526;
                                // goto LABEL_603;
                                // goto LABEL_526;
                                // goto LABEL_603;
                                v572 = NativeSupport.raw(a1);
                            } else {
                                v572 = NativeSupport.raw(a1);
                            }
                            // label LABEL_604:
                            v28 = env;
                            v132 = NativeSupport.raw(a1, v572, Pl.class);
                            // goto LABEL_606;
                            // goto LABEL_608;
                            // label LABEL_603:
                            v572 = NativeSupport.raw(a1);
                            // goto LABEL_604;
                        }
                        v522 = env;
                        NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
                        // label LABEL_111:
                        v128 = NativeSupport.exceptionOccurred();
                        // goto LABEL_112;
                        v128 = NativeSupport.raw(a1);
                        // label LABEL_112:
                        v130 = env;
                        if ((NativeSupport.raw(a1, v128, Pl.class)) != 0) {
                            // goto LABEL_119;
                        }
                        v132 = v128 instanceof Pl;
                        // label LABEL_606:
                        if (v132 == 0) {
                            // goto LABEL_609;
                        }
                        // goto LABEL_207;
                        // label LABEL_476:
                        NativeSupport.raw(a1);
                        // label LABEL_609:
                        Throw(v128);
                        return false;
                        // goto LABEL_281;
                        // label LABEL_368:
                        v318 = NativeSupport.raw(a1);
                        // goto LABEL_369;
                    }
                    v679 = Object.lookup();
                    v111 = env;
                    if (Class.class == 0) {
                        // goto LABEL_368;
                    }
                    v376 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v111 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_368;
                    }
                    NativeSupport.raw(a1, v376, 0, MethodHandles.Lookup.class);
                    v111 = env;
                    if (String.class == 0) {
                        // goto LABEL_368;
                    }
                    NativeSupport.raw(a1, v376, 1, String.class);
                    v111 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_368;
                    }
                    NativeSupport.raw(a1, v376, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_281;
                    }
                    v382 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_281;
                    }
                    // goto LABEL_281;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_281;
                    }
                    v384 = env;
                    if (self.findStatic == 0) {
                        v318 = NativeSupport.raw(a1);
                        // goto LABEL_369;
                    }
                    NativeSupport.raw(a1, aBxes);
                    v681 = v679.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_281;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_281;
                    }
                    v388 = env;
                    if (Integer.TYPE == 0) {
                        // goto LABEL_471;
                    }
                    v682 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                    v111 = env;
                    if (Class.class == 0) {
                        // goto LABEL_368;
                    }
                    v390 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v111 = env;
                    if (Object.class == 0) {
                        // goto LABEL_368;
                    }
                    NativeSupport.raw(a1, v390, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_281;
                    }
                    v388 = env;
                    if (Long.TYPE == 0) {
                        // label LABEL_471:
                        v318 = NativeSupport.raw(a1);
                        // goto LABEL_369;
                    }
                    v396 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v390[1] = v396;
                    v390[2] = Long.TYPE;
                    v400 = MethodType.methodType();
                    v111 = env;
                    if (Object.class == 0) {
                        // goto LABEL_368;
                    }
                    v402 = NativeSupport.raw(a1, 3, Object.class, 0, v390, v382);
                    v402[0] = v679;
                    v402[1] = "\u00c0";
                    v402[2] = v400;
                    v677 = InternalUtil.invokeMethodHandle();
                    v677 = InternalUtil.spreadOf();
                    v408 = NewGlobalRef(v677);
                    v677 = sub_46EF4360ED20(a1, 80976, v408);
                    // goto LABEL_94;
                    // label LABEL_281:
                    v318 = NativeSupport.exceptionOccurred();
                    // label LABEL_369:
                    v130 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_476;
                    }
                    if ((NativeSupport.raw(a1, v318, Pl.class)) == 0) {
                        if ((v318 instanceof Pl) == 0) {
                            // goto LABEL_609;
                        }
                        // goto LABEL_119;
                    }
                    // label LABEL_55:
                    if (((int)(NativeSupport.raw(80979, v677))) != 0) {
                        // label LABEL_56:
                        v72 = env;
                        if (Object.class != 0) {
                            v73 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v73[0] = v318;
                            v79 = Long.valueOf();
                            v73[1] = v79;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_70;
                            }
                            v80 = Long.valueOf();
                            v73[2] = v80;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_70;
                            }
                            v84 = InternalUtil.invokeSpread();
                            v86 = env;
                            if (NativeSupport.hasException()) {
                                v87 = NativeSupport.raw(a1);
                                // label LABEL_71:
                                v70 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_572;
                                }
                                v91 = NativeSupport.raw(a1, v87, Pl.class);
                                // goto LABEL_73;
                            }
                            if ((NativeSupport.raw(a1)) == 0) {
                                if (v84 != 0) {
                                    Throw(v84);
                                } else {
                                    v299 = env;
                                    if (NullPointerException.class == 0) {
                                        v87 = NativeSupport.raw(a1);
                                        // goto LABEL_71;
                                    }
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                }
                            }
                            // label LABEL_70:
                            v87 = NativeSupport.exceptionOccurred();
                            // goto LABEL_71;
                            v92 = NativeSupport.exceptionOccurred();
                        } else {
                            v92 = NativeSupport.raw(a1);
                        }
                        v70 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_572;
                        }
                        if ((NativeSupport.raw(a1, v92, Pl.class)) == 0) {
                            // goto LABEL_573;
                        }
                        // label LABEL_119:
                        if (((int)(NativeSupport.raw(80982, v677))) != 0) {
                            // goto LABEL_120;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_134;
                        }
                        if (lookup == 0) {
                            // goto LABEL_134;
                        }
                        v152 = Object.lookup();
                        // goto LABEL_134;
                        v135 = env;
                        if (Class.class == 0) {
                            // goto LABEL_204;
                        }
                        v218 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v135 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_204;
                        }
                        NativeSupport.raw(a1, v218, 0, MethodHandles.Lookup.class);
                        v135 = env;
                        if (String.class == 0) {
                            // goto LABEL_204;
                        }
                        NativeSupport.raw(a1, v218, 1, String.class);
                        v135 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_204;
                        }
                        NativeSupport.raw(a1, v218, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_134;
                        }
                        v225 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_134;
                        }
                        // goto LABEL_134;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_134;
                        }
                        v227 = env;
                        if (self.findStatic == 0) {
                            v150 = NativeSupport.raw(a1);
                            // goto LABEL_205;
                        }
                        v660 = NativeSupport.raw(a1, aBxes);
                        v152.findStatic();
                        if (NativeSupport.hasException()) {
                            // label LABEL_134:
                            v150 = NativeSupport.exceptionOccurred();
                            // goto LABEL_205;
                        }
                        v232 = env;
                        v233 = NativeSupport.raw(a1, 3, Class.class, 0, v660, v225);
                        v232 = env;
                        NativeSupport.raw(a1, v233, 0, Object.class);
                        if (Long.class == 0) {
                            // label LABEL_203:
                            v245 = NativeSupport.exceptionOccurred();
                            // goto LABEL_308;
                        }
                        v238 = env;
                        if (Long.TYPE == 0) {
                            v245 = NativeSupport.raw(a1);
                            // goto LABEL_308;
                        }
                        v240 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v233[1] = v240;
                        v233[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_203;
                        }
                        v244 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_203;
                        }
                        v232 = env;
                        v332 = NativeSupport.raw(a1, 3, Object.class, 0, v233);
                        v332[0] = v152;
                        v332[1] = "\u00dd";
                        v332[2] = v244;
                        v677 = InternalUtil.invokeMethodHandle();
                        v677 = InternalUtil.spreadOf();
                        v338 = NewGlobalRef(v677);
                        v677 = sub_46EF4360ED20(a1, 80982, v338);
                        // label LABEL_120:
                        v135 = env;
                        v136 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v136[0] = v92;
                        if (Long.class == 0) {
                            // goto LABEL_134;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_134;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_134;
                        }
                        v142 = Long.valueOf();
                        v136[1] = v142;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_134;
                        }
                        v143 = Long.valueOf();
                        v136[2] = v143;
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
                        v147 = InternalUtil.invokeSpread();
                        v149 = env;
                        if (NativeSupport.hasException()) {
                            v150 = NativeSupport.raw(a1);
                            // goto LABEL_205;
                        }
                        if ((NativeSupport.raw(a1)) != 0) {
                            // goto LABEL_134;
                        }
                        if (v147 != 0) {
                            Throw(v147);
                            // goto LABEL_134;
                        }
                        v304 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_134;
                        v150 = NativeSupport.raw(a1);
                        // label LABEL_205:
                        v70 = env;
                        if ((NativeSupport.raw(a1, v150, Pl.class)) != 0) {
                            // label LABEL_207:
                            if (((int)(NativeSupport.raw(80987, v677))) != 0) {
                                // label LABEL_208:
                                v248 = new Object[3];
                                v248[0] = v150;
                                v254 = Long.valueOf();
                                v248[1] = v254;
                                v255 = Long.valueOf();
                                v248[2] = v255;
                                v259 = InternalUtil.invokeSpread();
                                if (v259 == 0) {
                                    // goto LABEL_219;
                                }
                                // goto LABEL_262;
                            }
                            v262 = Object.lookup();
                            return false;
                            v264 = new Class[3];
                            v264[0] = MethodHandles.Lookup.class;
                            v264[1] = String.class;
                            v264[2] = MethodType.class;
                            v271 = MethodType.methodType();
                            return false;
                            v262.findStatic();
                            return false;
                            v276 = new Class[3];
                            v279 = env;
                            NativeSupport.raw(a1, v276, 0, Object.class);
                            v276[1] = Long.TYPE;
                            v276[2] = Long.TYPE;
                            v287 = MethodType.methodType();
                            v289 = new Object[3];
                            v289[0] = v262;
                            v289[1] = "\u00dd";
                            v289[2] = v287;
                            v677 = InternalUtil.invokeMethodHandle();
                            v677 = InternalUtil.spreadOf();
                            v295 = NewGlobalRef(v677);
                            // label LABEL_248:
                            v677 = sub_46EF4360ED20(a1, 80987, v295);
                            // goto LABEL_208;
                        }
                        // label LABEL_573:
                        v300 = env;
                        // goto LABEL_574;
                        // goto LABEL_572;
                        // label LABEL_204:
                        v150 = NativeSupport.raw(a1);
                        // goto LABEL_205;
                        // goto LABEL_203;
                        v245 = NativeSupport.raw(a1);
                        // label LABEL_308:
                        if ((v245 instanceof v276) == 0) {
                            // goto LABEL_573;
                        }
                        // goto LABEL_207;
                        // label LABEL_261:
                        v259 = NativeSupport.exceptionOccurred();
                        // goto LABEL_262;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_70;
                    }
                    if (lookup == 0) {
                        // goto LABEL_70;
                    }
                    v89 = Object.lookup();
                    // goto LABEL_70;
                    v154 = env;
                    if (Class.class == 0) {
                        // goto LABEL_184;
                    }
                    v155 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v154 = env;
                    // label LABEL_184:
                    v87 = NativeSupport.raw(a1);
                    // goto LABEL_71;
                    NativeSupport.raw(a1, v155, 2, v158);
                    if (methodType == 0) {
                        // goto LABEL_70;
                    }
                    v162 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_70;
                    }
                    // goto LABEL_70;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_70;
                    }
                    v164 = env;
                    if (self.findStatic == 0) {
                        v87 = NativeSupport.raw(a1);
                        // goto LABEL_71;
                    }
                    v657 = NativeSupport.raw(a1, aBxes);
                    v89.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_70;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_261;
                    }
                    v169 = env;
                    v170 = NativeSupport.raw(a1, 3, Class.class, 0, v657, v162);
                    v169 = env;
                    NativeSupport.raw(a1, v170, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_153;
                    }
                    v175 = env;
                    if (Long.TYPE == 0) {
                        v182 = NativeSupport.raw(a1);
                        // goto LABEL_292;
                    }
                    v177 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v170[1] = v177;
                    v170[2] = Long.TYPE;
                    // label LABEL_153:
                    // label LABEL_292:
                    v91 = v182 instanceof Pl;
                    // label LABEL_73:
                    if (v91 == 0) {
                        // goto LABEL_573;
                    }
                    // goto LABEL_119;
                    v169 = env;
                    v320 = NativeSupport.raw(a1, 3, Object.class, 0, v170);
                    v320[0] = v89;
                    v320[1] = "\u00dd";
                    v320[2] = v181;
                    v677 = InternalUtil.invokeMethodHandle();
                    v677 = InternalUtil.spreadOf();
                    v326 = NewGlobalRef(v677);
                    v677 = sub_46EF4360ED20(a1, 80979, v326);
                    // goto LABEL_56;
                    // goto LABEL_153;
                    v182 = NativeSupport.raw(a1);
                    // goto LABEL_292;
                    // goto LABEL_52;
                }
                if (Object.class == 0) {
                    // goto LABEL_19;
                }
                if (lookup == 0) {
                    // goto LABEL_19;
                }
                v678 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_19;
                }
                if (CallSite.class == 0) {
                    // goto LABEL_19;
                }
                v185 = env;
                if (Class.class == 0) {
                    // goto LABEL_250;
                }
                v186 = NativeSupport.raw(a1, 3, Class.class, 0);
                v185 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_250;
                }
                NativeSupport.raw(a1, v186, 0, MethodHandles.Lookup.class);
                v185 = env;
                if (String.class == 0) {
                    // goto LABEL_250;
                }
                NativeSupport.raw(a1, v186, 1, String.class);
                v185 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_250;
                }
                NativeSupport.raw(a1, v186, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_19;
                }
                v192 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_19;
                }
                if (Hd.class == 0) {
                    // goto LABEL_19;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_19;
                }
                v194 = env;
                if (self.findStatic != 0) {
                    NativeSupport.raw(a1, aBxes);
                    v680 = v678.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_19;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_19;
                    }
                    v198 = env;
                    v681 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                    v185 = env;
                    // label LABEL_250:
                    v25 = NativeSupport.raw(a1);
                    // goto LABEL_20;
                    NativeSupport.raw(a1, v200, 0, v201);
                    if (Long.class == 0) {
                        // goto LABEL_19;
                    }
                    v198 = env;
                    v205 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v200[1] = v205;
                    v200[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_19;
                    }
                    v209 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_19;
                    }
                    v185 = env;
                    v211 = NativeSupport.raw(a1, 3, Object.class, 0, v200, v192);
                    v211[0] = v678;
                    v211[1] = "\u00c0";
                    v211[2] = v209;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_19;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_19;
                    }
                    v677 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_19;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_19;
                    }
                    v677 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_19;
                    }
                    v216 = NewGlobalRef(v677);
                    v677 = sub_46EF4360ED20(a1, 80971, v216);
                    // goto LABEL_79;
                    // goto LABEL_250;
                    v25 = NativeSupport.raw(a1);
                } else {
                    v25 = NativeSupport.raw(a1);
                }
                // label LABEL_20:
                v28 = env;
                if ((NativeSupport.raw(a1, v25, Pl.class)) == 0) {
                    // goto LABEL_609;
                }
                // goto LABEL_55;
                // goto LABEL_608;
            }
        }
        v67 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_52:
        v68 = NativeSupport.exceptionOccurred();
        // label LABEL_53:
        v70 = env;
        if (Pl.class == 0) {
            // goto LABEL_572;
        }
        if ((NativeSupport.raw(a1, v68, Pl.class)) == 0) {
            // goto LABEL_573;
        }
        // goto LABEL_55;
        // label LABEL_115:
        v68 = NativeSupport.raw(a1);
        // goto LABEL_53;
    }

    public static void l(AY[] arg0) {
        // non-native method; body present in original jar bytecode
    }

    public static AY[] K() {
        // non-native method; body present in original jar bytecode
        return null;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef39dd9010  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef39dd9020  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x26BD;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (Hd.c == 0) {
            // goto LABEL_206;
        }
        v158 = Hd.c.get(v9);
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
        if (Hd.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= Hd.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(Hd.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(Hd.b, v40, 2);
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
        if (Hd.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = Hd.d.get(v158);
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
            if (((int)(NativeSupport.raw(80986, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 80986, v119);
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
            if (((int)(NativeSupport.raw(80990, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 80990, v125);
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
                        if (((int)(NativeSupport.raw(80994, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x640048002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 80994, v155);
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
            if (Hd.class == 0) {
                // goto LABEL_185;
            }
            if (Hd.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (Hd.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, Hd.class, Hd.d);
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
        if (Hd.c == 0) {
            // goto LABEL_206;
        }
        v158 = Hd.c.putIfAbsent(v9);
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

    // native EA: 0x46ef39ddb460  ((IJIIJ)I)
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

    // native EA: 0x46ef39ddc7d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = Hd.a(v73);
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

    // native EA: 0x46ef39ddb560  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Hd.class == 0) {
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
        if (((int)(NativeSupport.raw(81002, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 81002, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(81003, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 81003, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(81004, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 81004, v86);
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

    // native EA: 0x46ef39ddd3d0  ((JJ)I)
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
        if (Hd.class == 0) {
            // goto LABEL_138;
        }
        if (Hd.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Hd.f == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Hd.f.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Hd.f[0] != 0) {
            // goto LABEL_7;
        }
        if (Hd.class == 0) {
            // goto LABEL_138;
        }
        if (Hd.e == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Hd.e == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Hd.e.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Hd.e[0] != 0) && ((Hd.e[0] instanceof String) != 0)) {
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
                    v62 = ((-28) + ((v5 >> 35) & 0x7F)) + ((((-28) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = Hd.e[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Hd.e[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Hd.e[0].toCharArray();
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
                        if (Hd.class == 0) {
                            break;
                        }
                        if (Hd.f == 0) {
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
                        if (Hd.f == 0) {
                            // goto LABEL_135;
                        }
                        Hd.f[(int)v6] = v50;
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

    // native EA: 0x46ef39dde290  (()V)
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
            long v91;
            long v93;
            long v95;
            long v97;
            long v99;
            long v101;
            long v103;
            long v105;
            long v107;
            long v109;
            long v111;
            long v113;
            long v115;
            long v117;
            long v119;
            long v121;
            long v123;
            long v125;
            long v127;
            long v129;
            long v131;
            long v133;
            long v135;
            long v137;
            long v139;
            long v141;
            long v143;
            long v145;
            long v147;
            long v149;
            long v151;
            long v153;
            long v155;
            long v157;
            long v159;
            long v161;
            long v163;
            long v165;
            long v167;
            long v169;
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
            Object[] v257 = new Object[3];
            Object[] v259 = new Object[3];
            Object[] v261 = new Object[3];
            Object[] v263 = new Object[4];
            Object[] v265 = new Object[4];
            Object[] v267 = new Object[6];
            Object[] v269 = new Object[6];
            Object[] v271 = new Object[6];
            Object[] v273 = new Object[6];
            Object[] v275 = new Object[6];
            Object[] v277 = new Object[8];
            Object[] v280 = new Object[8];
            Object[] v283 = new Object[8];
            Object[] v286 = new Object[8];
            Object[] v289 = new Object[4];
            Object[] v290 = new Object[6];
            Object[] v291 = new Object[6];
            Object[] v292 = new Object[6];
            Object[] v293 = new Object[6];
            Object[] v294 = new Object[6];
            Object[] v295 = new Object[6];
            Object[] v296 = new Object[11];
            Object[] v298 = new Object[15];

        if (((int)(NativeSupport.raw(81005, v204))) != 0) {
            if (Hd.e != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            __rdtsc();
            v43 = NativeSupport.newString(&0x470014002B001C);
            v204 = v43.intern();
            v45 = NewGlobalRef(v204);
            v204 = sub_46EF4360ED20(env, 81005, v45);
            if (Hd.e != 0) {
                // label LABEL_7:
                Hd.e[0] = v204;
                if (((int)(NativeSupport.raw(81006, v203))) != 0) {
                } else {
                    __rdtsc();
                    v47 = NativeSupport.newString(&0x28004200180047);
                    v203 = v47.intern();
                    v49 = NewGlobalRef(v203);
                    v203 = sub_46EF4360ED20(env, 81006, v49);
                }
                Hd.e[1] = v203;
                if (((int)(NativeSupport.raw(81007, v202))) != 0) {
                } else {
                    __rdtsc();
                    v50 = NativeSupport.newString(&0x50037001D0009);
                    v202 = v50.intern();
                    v52 = NewGlobalRef(v202);
                    v202 = sub_46EF4360ED20(env, 81007, v52);
                }
                Hd.e[2] = v202;
                if (((int)(NativeSupport.raw(81008, v201))) != 0) {
                } else {
                    __rdtsc();
                    v53 = NativeSupport.newString(&0x2F003A00420013);
                    v201 = v53.intern();
                    v55 = NewGlobalRef(v201);
                    v201 = sub_46EF4360ED20(env, 81008, v55);
                }
                Hd.e[3] = v201;
                if (((int)(NativeSupport.raw(81009, v200))) != 0) {
                } else {
                    __rdtsc();
                    v56 = NativeSupport.newString(&0x90067002F000D);
                    v200 = v56.intern();
                    v58 = NewGlobalRef(v200);
                    v200 = sub_46EF4360ED20(env, 81009, v58);
                }
                Hd.e[4] = v200;
                if (((int)(NativeSupport.raw(81010, v199))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v59 = NativeSupport.newString(stack);
                    v199 = v59.intern();
                    v61 = NewGlobalRef(v199);
                    v199 = sub_46EF4360ED20(env, 81010, v61);
                }
                Hd.e[5] = v199;
                if (((int)(NativeSupport.raw(81011, v198))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v62 = NativeSupport.newString(&0x2A006700700077);
                    v198 = v62.intern();
                    v64 = NewGlobalRef(v198);
                    v198 = sub_46EF4360ED20(env, 81011, v64);
                }
                Hd.e[6] = v198;
                if (((int)(NativeSupport.raw(81012, v197))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v65 = NativeSupport.newString(&0x78004F0059003C);
                    v197 = v65.intern();
                    v67 = NewGlobalRef(v197);
                    v197 = sub_46EF4360ED20(env, 81012, v67);
                }
                Hd.e[7] = v197;
                Hd.e[8] = Long.TYPE;
                if (((int)(NativeSupport.raw(81013, v196))) != 0) {
                    if (Hd.f != 0) {
                        // goto LABEL_38;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v68 = NativeSupport.newString(stack);
                    v196 = v68.intern();
                    v70 = NewGlobalRef(v196);
                    v196 = sub_46EF4360ED20(env, 81013, v70);
                    if (Hd.f != 0) {
                        // label LABEL_38:
                        Hd.f[8] = v196;
                        if (((int)(NativeSupport.raw(81014, v195))) != 0) {
                        } else {
                            __rdtsc();
                            v71 = NativeSupport.newString(&3801162);
                            v195 = v71.intern();
                            v73 = NewGlobalRef(v195);
                            v195 = sub_46EF4360ED20(env, 81014, v73);
                        }
                        Hd.e[9] = v195;
                        Hd.e[10] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(81015, v194))) != 0) {
                            if (Hd.f != 0) {
                                // label LABEL_51:
                                Hd.f[10] = v194;
                                if (((int)(NativeSupport.raw(81016, v193))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v77 = NativeSupport.newString(&0x50001B00560078);
                                    v193 = v77.intern();
                                    v79 = NewGlobalRef(v193);
                                    v193 = sub_46EF4360ED20(env, 81016, v79);
                                }
                                Hd.e[11] = v193;
                                Hd.e[12] = Void.TYPE;
                                if (((int)(NativeSupport.raw(81017, v192))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v39 = NativeSupport.newString(stack);
                                    v192 = v39.intern();
                                    v41 = NewGlobalRef(v192);
                                    v192 = sub_46EF4360ED20(env, 81017, v41);
                                }
                                if (Hd.f != 0) {
                                    Hd.f[12] = v192;
                                    if (((int)(NativeSupport.raw(81018, v191))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v80 = NativeSupport.newString(stack);
                                        v191 = v80.intern();
                                        v82 = NewGlobalRef(v191);
                                        v191 = sub_46EF4360ED20(env, 81018, v82);
                                    }
                                    Hd.e[13] = v191;
                                    Hd.e[14] = Boolean.TYPE;
                                    if (((int)(NativeSupport.raw(81019, v190))) == 0) {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v91 = NativeSupport.newString(stack);
                                        v190 = v91.intern();
                                        v93 = NewGlobalRef(v190);
                                        v190 = sub_46EF4360ED20(env, 81019, v93);
                                    }
                                    if (Hd.f != 0) {
                                        Hd.f[14] = v190;
                                        if (((int)(NativeSupport.raw(81020, v189))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v95 = NativeSupport.newString(&0x2C00520032001D);
                                            v189 = v95.intern();
                                            v97 = NewGlobalRef(v189);
                                            v189 = sub_46EF4360ED20(env, 81020, v97);
                                        }
                                        Hd.e[15] = v189;
                                        if (((int)(NativeSupport.raw(81021, v188))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v99 = NativeSupport.newString(&0x5D0029004C0074);
                                            v188 = v99.intern();
                                            v101 = NewGlobalRef(v188);
                                            v188 = sub_46EF4360ED20(env, 81021, v101);
                                        }
                                        Hd.e[16] = v188;
                                        if (((int)(NativeSupport.raw(81022, v187))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v103 = NativeSupport.newString(stack);
                                            v187 = v103.intern();
                                            v105 = NewGlobalRef(v187);
                                            v187 = sub_46EF4360ED20(env, 81022, v105);
                                        }
                                        Hd.e[17] = v187;
                                        if (((int)(NativeSupport.raw(81024, v186))) != 0) {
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
                                            v107 = NativeSupport.newString(stack);
                                            v186 = v107.intern();
                                            v109 = NewGlobalRef(v186);
                                            v186 = sub_46EF4360ED20(env, 81024, v109);
                                        }
                                        Hd.e[18] = v186;
                                        if (((int)(NativeSupport.raw(81025, v185))) != 0) {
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
                                            v111 = NativeSupport.newString(stack);
                                            v185 = v111.intern();
                                            v113 = NewGlobalRef(v185);
                                            v185 = sub_46EF4360ED20(env, 81025, v113);
                                        }
                                        Hd.e[19] = v185;
                                        if (((int)(NativeSupport.raw(81027, v184))) != 0) {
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
                                            v115 = NativeSupport.newString(stack);
                                            v184 = v115.intern();
                                            v117 = NewGlobalRef(v184);
                                            v184 = sub_46EF4360ED20(env, 81027, v117);
                                        }
                                        Hd.e[20] = v184;
                                        if (((int)(NativeSupport.raw(81028, v183))) != 0) {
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
                                            v119 = NativeSupport.newString(stack);
                                            v183 = v119.intern();
                                            v121 = NewGlobalRef(v183);
                                            v183 = sub_46EF4360ED20(env, 81028, v121);
                                        }
                                        Hd.e[21] = v183;
                                        if (((int)(NativeSupport.raw(81029, v182))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v123 = NativeSupport.newString(stack);
                                            v182 = v123.intern();
                                            v125 = NewGlobalRef(v182);
                                            v182 = sub_46EF4360ED20(env, 81029, v125);
                                        }
                                        Hd.e[22] = v182;
                                        if (((int)(NativeSupport.raw(81030, v181))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v127 = NativeSupport.newString(stack);
                                            v181 = v127.intern();
                                            v129 = NewGlobalRef(v181);
                                            v181 = sub_46EF4360ED20(env, 81030, v129);
                                        }
                                        Hd.e[23] = v181;
                                        if (((int)(NativeSupport.raw(81031, v180))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v131 = NativeSupport.newString(stack);
                                            v180 = v131.intern();
                                            v133 = NewGlobalRef(v180);
                                            v180 = sub_46EF4360ED20(env, 81031, v133);
                                        }
                                        Hd.e[24] = v180;
                                        if (((int)(NativeSupport.raw(81032, v179))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v135 = NativeSupport.newString(stack);
                                            v179 = v135.intern();
                                            v137 = NewGlobalRef(v179);
                                            v179 = sub_46EF4360ED20(env, 81032, v137);
                                        }
                                        Hd.e[25] = v179;
                                        if (((int)(NativeSupport.raw(81033, v178))) != 0) {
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
                                            v139 = NativeSupport.newString(stack);
                                            v178 = v139.intern();
                                            v141 = NewGlobalRef(v178);
                                            v178 = sub_46EF4360ED20(env, 81033, v141);
                                        }
                                        Hd.e[26] = v178;
                                        if (((int)(NativeSupport.raw(81035, v177))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v143 = NativeSupport.newString(stack);
                                            v177 = v143.intern();
                                            v145 = NewGlobalRef(v177);
                                            v177 = sub_46EF4360ED20(env, 81035, v145);
                                        }
                                        Hd.e[27] = v177;
                                        if (((int)(NativeSupport.raw(81037, v176))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v147 = NativeSupport.newString(stack);
                                            v176 = v147.intern();
                                            v149 = NewGlobalRef(v176);
                                            v176 = sub_46EF4360ED20(env, 81037, v149);
                                        }
                                        Hd.e[28] = v176;
                                        if (((int)(NativeSupport.raw(81039, v175))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v151 = NativeSupport.newString(stack);
                                            v175 = v151.intern();
                                            v153 = NewGlobalRef(v175);
                                            v175 = sub_46EF4360ED20(env, 81039, v153);
                                        }
                                        Hd.e[29] = v175;
                                        if (((int)(NativeSupport.raw(81040, v174))) != 0) {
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
                                            v155 = NativeSupport.newString(stack);
                                            v174 = v155.intern();
                                            v157 = NewGlobalRef(v174);
                                            v174 = sub_46EF4360ED20(env, 81040, v157);
                                        }
                                        Hd.e[30] = v174;
                                        if (((int)(NativeSupport.raw(81042, v173))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v159 = NativeSupport.newString(stack);
                                            v173 = v159.intern();
                                            v161 = NewGlobalRef(v173);
                                            v173 = sub_46EF4360ED20(env, 81042, v161);
                                        }
                                        Hd.e[31] = v173;
                                        if (((int)(NativeSupport.raw(81043, v172))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v163 = NativeSupport.newString(stack);
                                            v172 = v163.intern();
                                            v165 = NewGlobalRef(v172);
                                            v172 = sub_46EF4360ED20(env, 81043, v165);
                                        }
                                        Hd.e[32] = v172;
                                        if (((int)(NativeSupport.raw(81044, v171))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v167 = NativeSupport.newString(stack);
                                            v171 = v167.intern();
                                            v169 = NewGlobalRef(v171);
                                            v171 = sub_46EF4360ED20(env, 81044, v169);
                                        }
                                        Hd.e[33] = v171;
                                        return;
                                    }
        }
                                // label LABEL_149:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v74 = NativeSupport.newString(stack);
                            v194 = v74.intern();
                            v76 = NewGlobalRef(v194);
                            v194 = sub_46EF4360ED20(env, 81015, v76);
                            if (Hd.f != 0) {
                                // goto LABEL_51;
                            }
                        }
                        // goto LABEL_149;
                    }
                }
                // goto LABEL_149;
            }
        }
        // goto LABEL_149;
    }

    // native EA: 0x46ef39de1e50  ((JJ)Ljava/lang/Class;)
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

        v53 = Hd.a(arg0);
        v54 = v53;
        if (Hd.e == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= Hd.e.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((Hd.e[0] == 0) || (v15 = Hd.e[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((Hd.e[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (Hd.class == 0) {
            // goto LABEL_41;
        }
        if (Hd.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (Hd.f == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, Hd.class, Hd.f);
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
        if (Hd.class == 0) {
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
        if (Hd.class == 0) {
            // goto LABEL_41;
        }
        if (Hd.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, Hd.class, Hd.e);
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

    // native EA: 0x46ef39de2630  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef39de2ab0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (Hd.class == 0) {
            // goto LABEL_4;
        }
        if (Hd.a == 0) {
            // goto LABEL_4;
        }
        v30 = Hd.a(arg0);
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
                if (Hd.class == 0) {
                    // goto LABEL_4;
                }
                if (Hd.b == 0) {
                    // goto LABEL_4;
                }
                v30 = Hd.b(v30);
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

    // native EA: 0x46ef39de2e90  ((JJ)Ljava/lang/reflect/Field;)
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

        if (Hd.class == 0) {
            // goto LABEL_4;
        }
        if (Hd.a == 0) {
            // goto LABEL_4;
        }
        v150 = Hd.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Hd.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Hd.e == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Hd.e.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Hd.e[0] != 0) {
            v16 = Hd.e[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Hd.f == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Hd.f == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Hd.f.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Hd.f[0] != 0) {
                        v150 = Hd.f[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Hd.f[0] != 0) {
                            v150 = Hd.f[0].substring(v151);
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
                            if (Hd.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Hd.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Hd.b(v150);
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
                            if (Hd.f[0] != 0) {
                                v150 = Hd.f[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Hd.f[0] != 0) {
                                    v150 = Hd.f[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Hd.f[0] != 0) {
                                        v150 = Hd.f[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Hd.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Hd.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Hd.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Hd.e == 0) {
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
                                                if (Hd.e == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Hd.e[(int)v151] = v124;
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
                                                        if (Hd.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Hd.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Hd.b(v150);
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
                                            if (Hd.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Hd.f[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(81023, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 81023, v94);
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
                                                if (((int)(NativeSupport.raw(81026, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 81026, v148);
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
                                            if (Hd.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Hd.f[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Hd.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Hd.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Hd.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Hd.b(&0x34EE7E5A873BB);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Hd.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Hd.class == 0) {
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
        v108 = Hd.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (Hd.e[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Hd.e[0].getKey();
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

    // native EA: 0x46ef39de4e70  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef39de55f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (Hd.class == 0) {
            // goto LABEL_4;
        }
        if (Hd.a == 0) {
            // goto LABEL_4;
        }
        v37 = Hd.a(arg0);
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
                if (Hd.class == 0) {
                    // goto LABEL_4;
                }
                if (Hd.b == 0) {
                    // goto LABEL_4;
                }
                v37 = Hd.b(v37);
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

    // native EA: 0x46ef39de5a50  ((JJ)Ljava/lang/reflect/Method;)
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

        if (Hd.class == 0) {
            // goto LABEL_4;
        }
        if (Hd.a == 0) {
            // goto LABEL_4;
        }
        v315 = Hd.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Hd.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (Hd.e == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= Hd.e.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((Hd.e[0] == 0) || (v16 = Hd.e[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = Hd.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (Hd.e[0] != 0) {
                v315 = Hd.e[0].getKey();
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
        if (Hd.class == 0) {
            // goto LABEL_4;
        }
        if (Hd.b == 0) {
            // goto LABEL_4;
        }
        v315 = Hd.b(v315);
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
                if (Hd.class == 0) {
                    // goto LABEL_4;
                }
                if (Hd.b == 0) {
                    // goto LABEL_4;
                }
                v315 = Hd.b(v315);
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
        if (Hd.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (Hd.a == 0) {
                // goto LABEL_4;
            }
            v315 = Hd.a(&AbstractMap.SimpleImmutableEntry.f[0]);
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
            if (((int)(NativeSupport.raw(81034, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 81034, v105);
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
                v315 = Hd.b(&0x34EE7E5A873BB);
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
                            if (Hd.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Hd.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = Hd.b(v315);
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
                        if (Hd.e == 0) {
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
                        if (Hd.e == 0) {
                            // goto LABEL_289;
                        }
                        Hd.e[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(81036, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 81036, v172);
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
                        if (((int)(NativeSupport.raw(81038, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 81038, v197);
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
                        if (Hd.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Hd.e[0].getName();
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
                        if (Hd.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Hd.e[0].getName();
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
                                if (((int)(NativeSupport.raw(81041, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 81041, v223);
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
                        if (Hd.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Hd.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = Hd.b(&0x34EE7E5A873BB);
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
            if (Hd.class == 0) {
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

    // native EA: 0x46ef39de8f70  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 69)) > 0x20) || (, !(_bittest64(&0x110000001, (int)(v139 - 69))))) {
            if (((int)v139) != 200) {
                if (Hd.class == 0) {
                    // goto LABEL_19;
                }
                if (Hd.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (Hd.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, Hd.class, Hd.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (Hd.e == 0) {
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
                v139 = NativeSupport.raw(a1, Hd.class, Hd.e);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (Hd.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, Hd.class, Hd.a, arg4);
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
                                    if (v139 == 221) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 192) {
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
        if (Hd.class == 0) {
            // goto LABEL_19;
        }
        if (Hd.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, Hd.class, Hd.c, arg4);
        v20 = env;
        if (Hd.e == 0) {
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
        v139 = NativeSupport.raw(a1, Hd.class, Hd.e);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (Hd.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, Hd.class, Hd.a, arg4);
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
                            case 97:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 200:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 101:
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
        if (((int)(NativeSupport.raw(81045, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 81045, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(81046, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 81046, v111);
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
        if (((int)(NativeSupport.raw(81047, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 81047, v114);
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

    // native EA: 0x46ef39dead80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = Hd.a(arg0);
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

    // native EA: 0x46ef39deb400  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Hd.class == 0) {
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
        if (Hd.class == 0) {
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
        if (((int)(NativeSupport.raw(81049, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 81049, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(81050, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 81050, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(81051, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 81051, v79);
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
            super.<init>(v86, Hd.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef39dec5b0  (()V)
    // lift confidence: low
    private static void _57d9a4d22cc4051a49986a9687848463() {
            long v14;
            long v26;
            long v32;
            long v37;
            long v38;
            long v42;
            long v47;
            long v51;
            long v54;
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
            long v105;
            int v106;
            long v113;
            long v118;
            long v120;
            long v121;
            long v123;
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
            int v153;
            int v160;
            int v165;
            int v167;
            int v169;
            long v171;
            int v172;
            long v174;
            int v175;
            long v177;
            int v178;
            long v180;
            int v181;
            int v183;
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
            int v197;
            long v198;
            int v199;
            long v200;
            int v201;
            long v202;
            int v203;
            long v211;
            int v216;
            long v217;
            long v219;
            long v221;
            long v222;
            long v224;
            long v227;
            long v229;
            long v231;
            long v233;
            long v235;
            long v237;
            long v239;
            long v241;
            int v243;
            long v252;
            long v258;
            long v260;
            long v267;
            long v276;
            long v283;
            long v285;
            long v291;
            long v293;
            long v297;
            long v301;
            long v305;
            long v311;
            long v313;
            long v320;
            long v329;
            long v336;
            long v338;
            long v344;
            long v346;
            long v350;
            long v354;
            long v358;
            long v368;
            long v369;
            long v370;
            long v371;
            long v374;
            long v375;
            long v386;
            long v388;
            long v389;
            long v391;
            long v392;
            long v393;
            long v394;
            long v395;
            long v396;
            int v426;
            Object[] v427 = new Object[2];
            Object[] v429 = new Object[2];
            Object[] v431 = new Object[4];
            Object[] v433 = new Object[4];
            Object[] v434 = new Object[21];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v368 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v368 == 0) {
            // goto LABEL_361;
        }
        v368 = v368.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Wg == 0) {
            // goto LABEL_4;
        }
        v368 = odd.Wg(v368);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Hd.class == 0) {
            // goto LABEL_4;
        }
        if (Hd.a == 0) {
            // goto LABEL_4;
        }
        Hd.a = v368;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = Hd.a ^ 0x735C042ED175;
        v368 = (int)(((Hd.a ^ 0x735C042ED175) >> 32) >>> 32);
        v368 = 34;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v368 = new Object[(int)v368];
        if (v368 == 0) {
            // goto LABEL_4;
        }
        if (Hd.e == 0) {
            // goto LABEL_4;
        }
        Hd.e = v368;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v368 = 34;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v368 = new String[(int)v368];
        if (v368 == 0) {
            // goto LABEL_4;
        }
        if (Hd.f == 0) {
            // goto LABEL_4;
        }
        Hd.f = v368;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Hd.a == 0) {
            // goto LABEL_4;
        }
        Hd.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v368 = 2;
        if (AY.class == 0) {
            // goto LABEL_4;
        }
        v368 = new AY[(int)v368];
        if (v368 == 0) {
            // goto LABEL_4;
        }
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v26 = new HashMap();
        if (v26 == 0) {
            // goto LABEL_4;
        }
        v370.m256i_i64[0] = v26;
        v370.m256i_i32[2] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v370.m256i_i64[0] == 0) {
            // goto LABEL_361;
        }
        super.<init>(v370.m256i_u64[1]);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Hd.class == 0) {
            // goto LABEL_4;
        }
        if (Hd.d == 0) {
            // goto LABEL_4;
        }
        Hd.d = v26;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v370.m256i_i64[0] = v14;
        if (((int)(NativeSupport.raw(81054, v374))) == 0) {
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
            v88[1] = "\u00dd";
            v88[2] = v86;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v374 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v374 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v94 = NewGlobalRef(v374);
            v374 = sub_46EF4360ED20(a1, 81054, v94);
        }
        v32 = new Object[3];
        v32[0] = v368;
        v37 = Long.valueOf();
        v32[1] = v37;
        v38 = Long.valueOf();
        v32[2] = v38;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(81055, v396))) != 0) {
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
            v396 = v95.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v97 = NewGlobalRef(v396);
            v42 = sub_46EF4360ED20(a1, 81055, v97);
        }
        v368 = Cipher.getInstance(v42);
        v369 = (int)(((int)(v368 >>> 32)) >>> 32);
        v369 = 2;
        if (((int)(NativeSupport.raw(81056, v395))) != 0) {
        } else {
            __rdtsc();
            v98 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v395 = v98.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v100 = NewGlobalRef(v395);
            v47 = sub_46EF4360ED20(a1, 81056, v100);
        }
        v370.m256i_i64[0] = v47;
        v370.m256i_i64[0] = SecretKeyFactory.getInstance(v370);
        v370.m256i_i32[2] = 8;
        v51 = new byte[8];
        v370.m256i_i64[1] = v51;
        if (v51 != 0) {
            v370.m256i_i64[2] = v51;
            v370.m256i_i32[6] = 0;
            v371 = (int)(SHIBYTE(Hd.a));
            if ((v370.m256i_i32[6] >= v51.length) || (v370.m256i_i32[6] < 0)) {
                // label LABEL_261:
                // goto LABEL_362;
            }
            NativeSupport.setByteArrayRegion(v51, v370.m256i_u32[6], 1, v371);
            while (1) {
                v370.m256i_i64[2] = v370.m256i_i64[1];
                v370.m256i_i32[6] = 1;
                v105 = ((long)(v14 << 8)) >> 56;
                v371 = (int)(((int)(v105 >>> 32)) >>> 32);
                v371 = (byte)v105;
                if (v370.m256i_i64[1] == 0) {
                    break;
                }
                v106 = v370.m256i_i64[1].length;
                if ((v370.m256i_i32[6] >= v106) || (v370.m256i_i32[6] < 0)) {
                    // goto LABEL_261;
                }
                NativeSupport.setByteArrayRegion(v370.m256i_i64[1], v370.m256i_u32[6], 1, v371);
                if (0 >= 0xFF) {
                    v426 = *v370.m256i_i8;
                    *v370.m256i_i8 = v426;
                } else {
                    v102 = 0 + 1;
                }
                v370.m256i_i32[4] = ++v55;
                v370.m256i_i32[6] = 8;
                v54 = 8 + 8;
                if (8 == 56) {
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v370.m256i_i64[2] = new DESKeySpec();
                    if (v370.m256i_i64[2] == 0) {
                        // goto LABEL_4;
                    }
                    *(v370.m256i_u64[2]) = *(v370.m256i_u64[1]);
                    v370.m256i_i64[1] = v370.m256i_i64[3];
                    v370.m256i_i64[2] = v370.m256i_i64[3];
                    v370.m256i_i64[3] = v370.m256i_i64[2];
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v370.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v370.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.generateSecret == 0) {
                        // goto LABEL_4;
                    }
                    if (v370.m256i_i64[0] == 0) {
                        break;
                    }
                    v370.m256i_i64[0] = v370.m256i_i64[0].generateSecret(v370.m256i_u64[1]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v113 = new IvParameterSpec();
                    v370.m256i_i64[1] = v113;
                    if (v113 == 0) {
                        // goto LABEL_4;
                    }
                    v370.m256i_i64[2] = v113;
                    v370.m256i_i32[6] = 8;
                    v370.m256i_i64[3] = new byte[8];
                    if (v370.m256i_i64[3] == 0) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v370.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v370.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.init == 0) {
                        // goto LABEL_4;
                    }
                    if (v368 == 0) {
                        break;
                    }
                    v368.init(v369);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v368 = 8;
                    v118 = new long[8];
                    if (v118 == 0) {
                        // goto LABEL_4;
                    }
                    v368 = 0;
                    if (((int)(NativeSupport.raw(81057, v394))) != 0) {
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
                        v121 = NativeSupport.newString(stack);
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v394 = v121.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v123 = NewGlobalRef(v394);
                        v120 = sub_46EF4360ED20(a1, 81057, v123);
                    }
                    v368 = sub_46EF4360F510(a1, v120);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v369 = 0;
                    v370.m256i_i32[0] = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    // label LABEL_135:
                    v386 = v368;
                    v389 = 8;
                    if (self.substring == 0) {
                        // goto LABEL_4;
                    }
                    if (v120 == 0) {
                        break;
                    }
                    v368 = v120.substring(v369);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)(NativeSupport.raw(81058, v393))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v130 = NativeSupport.newString(stack);
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v393 = v130.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v132 = NewGlobalRef(v393);
                        v129 = sub_46EF4360ED20(a1, 81058, v132);
                    }
                    if (self.getBytes == 0) {
                        // goto LABEL_4;
                    }
                    if (v368 != 0) {
                        v368 = v368.getBytes(v129);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v369 = 0;
                        v370.m256i_i64[0] = v368;
                        v370.m256i_i32[2] = 0;
                        if (v368 != 0) {
                            if ((v370.m256i_i32[2] < v368.length) && (v370.m256i_i32[2] >= 0)) {
                                v136 = GetPrimitiveArrayCritical(v368, 0);
                                v370.m256i_i32[0] = *(v136 + v370.m256i_i32[2]);
                                ReleasePrimitiveArrayCritical(v368, v136, 2);
                                v370.m256i_i64[0] = ((long)v370.m256i_u32[0]) << 56;
                                v370.m256i_i64[1] = v368;
                                v370.m256i_i32[4] = 1;
                                if ((v370.m256i_i32[4] < v368.length) && (v370.m256i_i32[4] >= 0)) {
                                    v138 = GetPrimitiveArrayCritical(v368, 0);
                                    v370.m256i_i32[2] = *(v138 + v370.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v368, v138, 2);
                                    v370.m256i_i64[2] = 2;
                                    v370.m256i_i64[0] = ((long)v370.m256i_u8[8]) << 48;
                                    v370.m256i_i64[1] = v368;
                                    if ((v370.m256i_i32[4] < v368.length) && (v370.m256i_i32[4] >= 0)) {
                                        v140 = GetPrimitiveArrayCritical(v368, 0);
                                        v370.m256i_i32[2] = *(v140 + v370.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v368, v140, 2);
                                        v370.m256i_i64[2] = 3;
                                        v370.m256i_i64[0] = ((long)v370.m256i_u8[8]) << 40;
                                        v370.m256i_i64[1] = v368;
                                        if ((v370.m256i_i32[4] < v368.length) && (v370.m256i_i32[4] >= 0)) {
                                            v142 = GetPrimitiveArrayCritical(v368, 0);
                                            v370.m256i_i32[2] = *(v142 + v370.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v368, v142, 2);
                                            v370.m256i_i64[2] = 4;
                                            v370.m256i_i64[0] = ((long)v370.m256i_u8[8]) << 32;
                                            v370.m256i_i64[1] = v368;
                                            if ((v370.m256i_i32[4] < v368.length) && (v370.m256i_i32[4] >= 0)) {
                                                v144 = GetPrimitiveArrayCritical(v368, 0);
                                                v370.m256i_i32[2] = *(v144 + v370.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v368, v144, 2);
                                                v370.m256i_i64[2] = 5;
                                                v370.m256i_i64[0] = (int)(v370.m256i_i32[2] << 24);
                                                v370.m256i_i64[1] = v368;
                                                if ((v370.m256i_i32[4] < v368.length) && (v370.m256i_i32[4] >= 0)) {
                                                    v146 = GetPrimitiveArrayCritical(v368, 0);
                                                    v370.m256i_i32[2] = *(v146 + v370.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v368, v146, 2);
                                                    v370.m256i_i64[2] = 6;
                                                    v370.m256i_i64[0] = v370.m256i_u8[8] << 16;
                                                    v370.m256i_i64[1] = v368;
                                                    if ((v370.m256i_i32[4] < v368.length) && (v370.m256i_i32[4] >= 0)) {
                                                        v148 = GetPrimitiveArrayCritical(v368, 0);
                                                        v370.m256i_i32[2] = *(v148 + v370.m256i_i32[4]);
                                                        ReleasePrimitiveArrayCritical(v368, v148, 2);
                                                        v370.m256i_i64[2] = 7;
                                                        v370.m256i_i64[0] = (int)(v370.m256i_i16[4] << 8);
                                                        v370.m256i_i64[1] = v368;
                                                        if ((v370.m256i_i32[4] < v368.length) && (v370.m256i_i32[4] >= 0)) {
                                                            v150 = GetPrimitiveArrayCritical(v368, 0);
                                                            v370.m256i_i32[2] = *(v150 + v370.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v368, v150, 2);
                                                            v370.m256i_i64[0] = v370.m256i_u8[8];
                                                            v370.m256i_i64[1] = 0xFFFFFFFF;
                                                            *(v370.m256i_u64[1]) = *v370.m256i_i8;
                                                            v370.m256i_i64[0] = v370.m256i_i64[2];
                                                            v370.m256i_i32[2] = 8;
                                                            v152 = new byte[8];
                                                            v370.m256i_i64[1] = v152;
                                                            if (v152 == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v153 = 0 + 1;
                                                            while (1) {
                                                                v386 = v389;
                                                                v375 = v386;
                                                                v370.m256i_i64[2] = v152;
                                                                v370.m256i_i32[6] = 0;
                                                                v371 = (int)(SHIBYTE(v370.m256i_i64[1]));
                                                                v165 = jni_558(a1);
                                                                if (v370.m256i_i32[6] >= v165) {
                                                                    break;
                                                                }
                                                                if (v370.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v152, v370.m256i_u32[6], 1, v371);
                                                                v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                v370.m256i_i32[6] = 1;
                                                                v371 = (int)(SBYTE6(v370.m256i_i64[1]));
                                                                v167 = v370.m256i_i64[1].length;
                                                                if (v370.m256i_i32[6] >= v167) {
                                                                    break;
                                                                }
                                                                if (v370.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v370.m256i_i64[1], v370.m256i_u32[6], 1, v371);
                                                                v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                v370.m256i_i32[6] = 2;
                                                                v371 = (int)(SBYTE5(v370.m256i_i64[1]));
                                                                v169 = v370.m256i_i64[1].length;
                                                                if (v370.m256i_i32[6] >= v169) {
                                                                    break;
                                                                }
                                                                if (v370.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v370.m256i_i64[1], v370.m256i_u32[6], 1, v371);
                                                                v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                v370.m256i_i32[6] = 3;
                                                                v171 = (int)(v370.m256i_i64[1] >>> 32);
                                                                v171 = SBYTE4(v370.m256i_i64[1]);
                                                                v172 = v370.m256i_i64[1].length;
                                                                if (v370.m256i_i32[6] >= v172) {
                                                                    break;
                                                                }
                                                                if (v370.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v370.m256i_i64[1], v370.m256i_u32[6], 1, v171);
                                                                v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                v370.m256i_i32[6] = 4;
                                                                v174 = v370.m256i_i64[1] >> 24;
                                                                v174 = SBYTE3(v370.m256i_i64[1]);
                                                                v175 = v370.m256i_i64[1].length;
                                                                if (v370.m256i_i32[6] >= v175) {
                                                                    break;
                                                                }
                                                                if (v370.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v370.m256i_i64[1], v370.m256i_u32[6], 1, v174);
                                                                v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                v370.m256i_i32[6] = 5;
                                                                v177 = v370.m256i_i64[1] >> 16;
                                                                v177 = SBYTE2(v370.m256i_i64[1]);
                                                                v178 = v370.m256i_i64[1].length;
                                                                if (v370.m256i_i32[6] >= v178) {
                                                                    break;
                                                                }
                                                                if (v370.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v370.m256i_i64[1], v370.m256i_u32[6], 1, v177);
                                                                v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                v370.m256i_i32[6] = 6;
                                                                v180 = v370.m256i_i64[1] >> 8;
                                                                v180 = SBYTE1(v370.m256i_i64[1]);
                                                                v181 = v370.m256i_i64[1].length;
                                                                if (v370.m256i_i32[6] >= v181) {
                                                                    break;
                                                                }
                                                                if (v370.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v370.m256i_i64[1], v370.m256i_u32[6], 1, v180);
                                                                v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                v370.m256i_i32[6] = 7;
                                                                v371 = (int)(((int)(v370.m256i_i64[1] >>> 32)) >>> 32);
                                                                v371 = (byte)v370.m256i_i64[1];
                                                                v183 = v370.m256i_i64[1].length;
                                                                if ((v370.m256i_i32[6] >= v183) || (v370.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v370.m256i_i64[1], v370.m256i_u32[6], 1, v371);
                                                                v370.m256i_i64[1] = v368;
                                                                v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                if (Cipher.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.doFinal == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v370.m256i_i64[1] == 0) {
                                                                    // goto LABEL_361;
                                                                }
                                                                v370.m256i_i64[1] = v370.m256i_i64[1].doFinal(v370.m256i_u64[2]);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v370.m256i_i32[4] = 0;
                                                                if (v370.m256i_i64[1] == 0) {
                                                                    // goto LABEL_361;
                                                                }
                                                                v187 = v370.m256i_i64[1].length;
                                                                if (v370.m256i_i32[4] >= v187) {
                                                                    break;
                                                                }
                                                                if (v370.m256i_i32[4] < 0) {
                                                                    break;
                                                                }
                                                                v188 = GetPrimitiveArrayCritical(v370.m256i_i64[1], 0);
                                                                v370.m256i_i32[2] = *(v188 + v370.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v370.m256i_i64[1], v188, 2);
                                                                v370.m256i_i64[1] = ((long)v370.m256i_u32[2]) << 56;
                                                                v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                v370.m256i_i32[6] = 1;
                                                                v189 = v370.m256i_i64[1].length;
                                                                if (v370.m256i_i32[6] >= v189) {
                                                                    break;
                                                                }
                                                                if (v370.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v190 = GetPrimitiveArrayCritical(v370.m256i_i64[1], 0);
                                                                v370.m256i_i32[4] = *(v190 + v370.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v370.m256i_i64[1], v190, 2);
                                                                v370.m256i_i64[3] = 2;
                                                                v370.m256i_i64[1] = ((long)v370.m256i_u8[16]) << 48;
                                                                v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                v191 = v370.m256i_i64[1].length;
                                                                if (v370.m256i_i32[6] >= v191) {
                                                                    break;
                                                                }
                                                                if (v370.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v192 = GetPrimitiveArrayCritical(v370.m256i_i64[1], 0);
                                                                v370.m256i_i32[4] = *(v192 + v370.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v370.m256i_i64[1], v192, 2);
                                                                v370.m256i_i64[3] = 3;
                                                                v370.m256i_i64[1] = ((long)v370.m256i_u8[16]) << 40;
                                                                v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                v193 = v370.m256i_i64[1].length;
                                                                if (v370.m256i_i32[6] >= v193) {
                                                                    break;
                                                                }
                                                                if (v370.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v194 = GetPrimitiveArrayCritical(v370.m256i_i64[1], 0);
                                                                v370.m256i_i32[4] = *(v194 + v370.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v370.m256i_i64[1], v194, 2);
                                                                v370.m256i_i64[3] = 4;
                                                                v370.m256i_i64[1] = ((long)v370.m256i_u8[16]) << 32;
                                                                v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                v195 = v370.m256i_i64[1].length;
                                                                if (v370.m256i_i32[6] >= v195) {
                                                                    break;
                                                                }
                                                                if (v370.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v196 = GetPrimitiveArrayCritical(v370.m256i_i64[1], 0);
                                                                v370.m256i_i32[4] = *(v196 + v370.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v370.m256i_i64[1], v196, 2);
                                                                v370.m256i_i64[3] = 5;
                                                                v370.m256i_i64[1] = (int)(v370.m256i_i32[4] << 24);
                                                                v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                v197 = v370.m256i_i64[1].length;
                                                                if (v370.m256i_i32[6] >= v197) {
                                                                    break;
                                                                }
                                                                if (v370.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v198 = GetPrimitiveArrayCritical(v370.m256i_i64[1], 0);
                                                                v370.m256i_i32[4] = *(v198 + v370.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v370.m256i_i64[1], v198, 2);
                                                                v370.m256i_i64[3] = 6;
                                                                v370.m256i_i64[1] = v370.m256i_u8[16] << 16;
                                                                v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                v199 = v370.m256i_i64[1].length;
                                                                if (v370.m256i_i32[6] >= v199) {
                                                                    break;
                                                                }
                                                                if (v370.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v200 = GetPrimitiveArrayCritical(v370.m256i_i64[1], 0);
                                                                v370.m256i_i32[4] = *(v200 + v370.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v370.m256i_i64[1], v200, 2);
                                                                v370.m256i_i64[3] = 7;
                                                                v370.m256i_i64[1] = (int)(v370.m256i_i16[8] << 8);
                                                                v370.m256i_i64[2] = v370.m256i_i64[1];
                                                                v201 = v370.m256i_i64[1].length;
                                                                if ((v370.m256i_i32[6] >= v201) || (v370.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                v202 = GetPrimitiveArrayCritical(v370.m256i_i64[1], 0);
                                                                v370.m256i_i32[4] = *(v202 + v370.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v370.m256i_i64[1], v202, 2);
                                                                v370.m256i_i64[3] = 255;
                                                                v370.m256i_i64[1] = v370.m256i_u8[16];
                                                                *(v370.m256i_u64[1]) = *v370.m256i_i8;
                                                                v370.m256i_i64[0] = v370.m256i_i64[2];
                                                                if (v102 >= 0xFF) {
                                                                } else {
                                                                    v203 = v102 + 1;
                                                                }
                                                                v389 = v203;
                                                                if (v370.m256i_i32[2] != 0) {
                                                                    if (v118 == 0) {
                                                                        // goto LABEL_361;
                                                                    }
                                                                    if ((((int)v369) >= v118.length) || (((int)v369) < 0)) {
                                                                        // goto LABEL_261;
                                                                    }
                                                                    SetLongArrayRegion(v118, (int)v369, 1, v370.m256i_i64[0]);
                                                                    v368 = v386;
                                                                    v369 = v375;
                                                                    if (((int)v386) < ((int)v375)) {
                                                                        if (((int)v389) == 255) {
                                                                        } else {
                                                                            v102 = v389 + 1;
                                                                        }
                                                                        v369 = v386;
                                                                        v243 = v386 + 8;
                                                                        v370.m256i_i32[0] = v386 + 8;
                                                                        // goto LABEL_135;
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)(NativeSupport.raw(81059, v392))) != 0) {
                                                                    } else {
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        __rdtsc();
                                                                        v217 = NativeSupport.newString(stack);
                                                                        if (String.class == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        if (self.intern == 0) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v392 = v217.intern();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v219 = NewGlobalRef(v392);
                                                                        v211 = sub_46EF4360ED20(a1, 81059, v219);
                                                                    }
                                                                    v368 = sub_46EF4360F510(a1, v211);
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                } else {
                                                                    if (v368 == 0) {
                                                                        // goto LABEL_361;
                                                                    }
                                                                    if ((((int)v211) >= v368.length) || (((int)v211) < 0)) {
                                                                        // goto LABEL_261;
                                                                    }
                                                                    SetLongArrayRegion(v118, (int)v211, 1, v370.m256i_i64[0]);
                                                                    v368 = v386;
                                                                    v369 = v375;
                                                                    if (((int)v386) >= ((int)v375)) {
                                                                        Hd.b = v118;
                                                                        v252 = new ConcurrentHashMap();
                                                                        if (v252 != 0) {
                                                                            if (v252 == 0) {
                                                                                // goto LABEL_361;
                                                                            }
                                                                            super.<init>();
                                                                            Hd.c = v252;
                                                                            v368 = 19806;
                                                                            v370.m256i_i64[0] = 0x5D70EC3C56A2417D;
                                                                            v369 = Hd.a ^ 0x5D709F60528C9008;
                                                                            if (((int)(NativeSupport.raw(81061, v374))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v258 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v260 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v260[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v260[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v260[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v267 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.findStatic == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v258.findStatic();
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
                                                                                v276 = new Class[2];
                                                                                v276[0] = Integer.TYPE;
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v276[1] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v283 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v285 = new Object[3];
                                                                                v285[0] = v258;
                                                                                v285[1] = aBxes;
                                                                                v285[2] = v283;
                                                                                if (InternalUtil.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v374 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v374 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v291 = NewGlobalRef(v374);
                                                                                v374 = sub_46EF4360ED20(a1, 81061, v291);
                                                                            }
                                                                            v293 = new Object[2];
                                                                            v297 = Integer.valueOf();
                                                                            v293[0] = v297;
                                                                            v301 = Long.valueOf();
                                                                            v293[1] = v301;
                                                                            v305 = InternalUtil.invokeSpread();
                                                                            v368 = v305.intValue();
                                                                            Hd.L = (int)v368;
                                                                            v368 = 32559;
                                                                            v370.m256i_i64[0] = 0x6481B000E6D7F309;
                                                                            v369 = Hd.a ^ 0x6481C35CE2F9227C;
                                                                            if (((int)(NativeSupport.raw(81062, v374))) == 0) {
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (lookup == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v311 = Object.lookup();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v313 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v313[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v313[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v313[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v320 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.findStatic == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v311.findStatic();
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
                                                                                v329 = new Class[2];
                                                                                v329[0] = Integer.TYPE;
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v329[1] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v336 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v338 = new Object[3];
                                                                                v338[0] = v311;
                                                                                v338[1] = aBxes;
                                                                                v338[2] = v336;
                                                                                if (InternalUtil.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v374 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v374 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v344 = NewGlobalRef(v374);
                                                                                v374 = sub_46EF4360ED20(a1, 81062, v344);
                                                                            }
                                                                            v346 = new Object[2];
                                                                            v350 = Integer.valueOf();
                                                                            v346[0] = v350;
                                                                            v354 = Long.valueOf();
                                                                            v346[1] = v354;
                                                                            v358 = InternalUtil.invokeSpread();
                                                                            v368 = v358.intValue();
                                                                            Hd.K = (int)v368;
                                                                        }
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)v389) == 255) {
                                                                    } else {
                                                                        v216 = v389 + 1;
                                                                    }
                                                                }
                                                                v388 = v216;
                                                                v375 = v375;
                                                                v369 = v386;
                                                                v160 = v386 + 8;
                                                                v370.m256i_i32[0] = v386 + 8;
                                                                if (String.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.substring == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v120 == 0) {
                                                                    // goto LABEL_361;
                                                                }
                                                                v368 = v120.substring(v369);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(81060, v391))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v222 = NativeSupport.newString(stack);
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v391 = v222.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v224 = NewGlobalRef(v391);
                                                                    v221 = sub_46EF4360ED20(a1, 81060, v224);
                                                                }
                                                                if (self.getBytes == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v368 == 0) {
                                                                    // goto LABEL_361;
                                                                }
                                                                v368 = v368.getBytes(v221);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v369 = v153;
                                                                v370.m256i_i64[0] = v368;
                                                                v370.m256i_i32[2] = 0;
                                                                if (v368 == 0) {
                                                                    // goto LABEL_361;
                                                                }
                                                                if (v370.m256i_i32[2] >= v368.length) {
                                                                    // goto LABEL_261;
                                                                }
                                                                if (v370.m256i_i32[2] < 0) {
                                                                    // goto LABEL_261;
                                                                }
                                                                v227 = GetPrimitiveArrayCritical(v368, 0);
                                                                v370.m256i_i32[0] = *(v227 + v370.m256i_i32[2]);
                                                                ReleasePrimitiveArrayCritical(v368, v227, 2);
                                                                v370.m256i_i64[0] = ((long)v370.m256i_u32[0]) << 56;
                                                                v370.m256i_i64[1] = v368;
                                                                v370.m256i_i32[4] = 1;
                                                                if (v370.m256i_i32[4] >= v368.length) {
                                                                    // goto LABEL_261;
                                                                }
                                                                if (v370.m256i_i32[4] < 0) {
                                                                    // goto LABEL_261;
                                                                }
                                                                v229 = GetPrimitiveArrayCritical(v368, 0);
                                                                v370.m256i_i32[2] = *(v229 + v370.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v368, v229, 2);
                                                                v370.m256i_i64[2] = 2;
                                                                v370.m256i_i64[0] = ((long)v370.m256i_u8[8]) << 48;
                                                                v370.m256i_i64[1] = v368;
                                                                if (v370.m256i_i32[4] >= v368.length) {
                                                                    // goto LABEL_261;
                                                                }
                                                                if (v370.m256i_i32[4] < 0) {
                                                                    // goto LABEL_261;
                                                                }
                                                                v231 = GetPrimitiveArrayCritical(v368, 0);
                                                                v370.m256i_i32[2] = *(v231 + v370.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v368, v231, 2);
                                                                v370.m256i_i64[2] = 3;
                                                                v370.m256i_i64[0] = ((long)v370.m256i_u8[8]) << 40;
                                                                v370.m256i_i64[1] = v368;
                                                                if (v370.m256i_i32[4] >= v368.length) {
                                                                    // goto LABEL_261;
                                                                }
                                                                if (v370.m256i_i32[4] < 0) {
                                                                    // goto LABEL_261;
                                                                }
                                                                v233 = GetPrimitiveArrayCritical(v368, 0);
                                                                v370.m256i_i32[2] = *(v233 + v370.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v368, v233, 2);
                                                                v370.m256i_i64[2] = 4;
                                                                v370.m256i_i64[0] = ((long)v370.m256i_u8[8]) << 32;
                                                                v370.m256i_i64[1] = v368;
                                                                if (v370.m256i_i32[4] >= v368.length) {
                                                                    // goto LABEL_261;
                                                                }
                                                                if (v370.m256i_i32[4] < 0) {
                                                                    // goto LABEL_261;
                                                                }
                                                                v235 = GetPrimitiveArrayCritical(v368, 0);
                                                                v370.m256i_i32[2] = *(v235 + v370.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v368, v235, 2);
                                                                v370.m256i_i64[2] = 5;
                                                                v370.m256i_i64[0] = (int)(v370.m256i_i32[2] << 24);
                                                                v370.m256i_i64[1] = v368;
                                                                if (v370.m256i_i32[4] >= v368.length) {
                                                                    // goto LABEL_261;
                                                                }
                                                                if (v370.m256i_i32[4] < 0) {
                                                                    // goto LABEL_261;
                                                                }
                                                                v237 = GetPrimitiveArrayCritical(v368, 0);
                                                                v370.m256i_i32[2] = *(v237 + v370.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v368, v237, 2);
                                                                v370.m256i_i64[2] = 6;
                                                                v370.m256i_i64[0] = v370.m256i_u8[8] << 16;
                                                                v370.m256i_i64[1] = v368;
                                                                if (v370.m256i_i32[4] >= v368.length) {
                                                                    // goto LABEL_261;
                                                                }
                                                                if (v370.m256i_i32[4] < 0) {
                                                                    // goto LABEL_261;
                                                                }
                                                                v239 = GetPrimitiveArrayCritical(v368, 0);
                                                                v370.m256i_i32[2] = *(v239 + v370.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v368, v239, 2);
                                                                v370.m256i_i64[2] = 7;
                                                                v370.m256i_i64[0] = (int)(v370.m256i_i16[4] << 8);
                                                                v370.m256i_i64[1] = v368;
                                                                if ((v370.m256i_i32[4] >= v368.length) || (v370.m256i_i32[4] < 0)) {
                                                                    // goto LABEL_261;
                                                                }
                                                                v241 = GetPrimitiveArrayCritical(v368, 0);
                                                                v370.m256i_i32[2] = *(v241 + v370.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v368, v241, 2);
                                                                *v370.m256i_i8 = v370.m256i_u8[8] | ((int)v370.m256i_u64[0]);
                                                                *(v370.m256i_u64[1]) = *v370.m256i_i8;
                                                                v370.m256i_i64[0] = v370.m256i_i64[2];
                                                                v370.m256i_i32[2] = 8;
                                                                v370.m256i_i64[1] = new byte[8];
                                                                v153 = v153 + 1;
                                                                if (v370.m256i_i64[1] == 0) {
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
                            // goto LABEL_261;
                        }
                    }
                    break;
                }
            }
            // label LABEL_361:
            // label LABEL_362:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
