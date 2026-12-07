package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/IZ
public class IZ extends IF {

    private static vQ eU; // La/vQ;
    private Vs eN; // La/Vs;
    private Le e0; // La/Le;
    private f e7; // La/f;
    private boolean ex; // Z
    private float eE; // F
    private static long ab; // J
    private static Object[] db; // [Ljava/lang/Object;
    private static String[] eb; // [Ljava/lang/String;

    public IZ() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3b57b650  ((Z)V)
    // lift confidence: low
    protected void v(boolean arg0) {
        // assembly fallback; JNI calls observed: CallStaticObjectMethodA x3, CallVoidMethodA x3, ExceptionCheck x192, ExceptionClear x25, ExceptionOccurred x50, GetBooleanField x1, GetFloatField x1, GetObjectField x4, GetStaticLongField x1, GetStaticObjectField x38, IsInstanceOf x24, IsSameObject x1, NewGlobalRef x16, NewObjectArray x67, NewStringUTF x32, SetBooleanField x1, SetFloatField x1, SetObjectArrayElement x203, SetObjectField x2, Throw 
        return;
    }

    // native EA: 0x46ef3b5863b0  ((FFFF)V)
    // lift confidence: low
    protected void I(float arg0, float arg1, float arg2, float arg3) {
            long v21;

        // [invalid target] (int)(((IZ.ab ^ 0x21CA10E5D29) >> 32) >>> 32) = arg0;
        super.I((int)(((IZ.ab ^ 0x21CA10E5D29) >> 32) >>> 32), ((int)arg1) | 0x540200000000, arg2, arg3);
        v21 = Long.valueOf(IZ.ab ^ 0x21CA10E5D29);
        // [invalid target] IZ.ab ^ 0x21CA10E5D29[0] = /*value unresolved*/ null;
        self.J(IZ.ab ^ 0x21CA10E5D29);
        return;
        // goto LABEL_19;
    }

    // native EA: 0x46ef3b586790  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void J(Object[] arg0) {
            byte v8;
            long v11;
            long v18;
            long v23;
            long v24;
            long v25;
            long v29;
            int v31;
            long v33;
            long v35;
            long v42;
            long v50;
            long v59;
            long v61;
            long v67;
            long v69;
            long v74;
            long v75;
            long v79;
            int v81;
            long v83;
            long v85;
            long v92;
            long v97;
            long v110;
            long v112;
            long v116;
            long v118;
            long v122;
            long v127;
            long v128;
            long v132;
            long v136;
            long v138;
            long v145;
            long v150;
            long v159;
            long v161;
            long v167;
            long v169;
            long v174;
            long v175;
            long v179;
            long v181;
            long v183;
            long v189;
            long v197;
            long v210;
            long v212;
            long v216;
            long v218;
            long v222;
            long v227;
            long v228;
            int v232;
            long v238;
            long v240;
            long v243;
            long v248;
            long v254;
            long v260;
            long v263;
            long v265;
            long v271;
            long v272;
            long v274;
            long v276;
            long v282;
            long v283;
            long v287;
            long v290;
            long v292;
            long v299;
            long v304;
            long v307;
            long v315;
            long v317;
            long v323;
            long v336;
            long v338;
            long v339;
            long v341;
            long v345;

        if (arg0 == 0) {
            // goto LABEL_250;
        }
        if (arg0.length <= 0) {
            // goto LABEL_251;
        }
        if (Long.class == 0) {
            // goto LABEL_253;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_205;
        }
        if (Long.class == 0) {
            // goto LABEL_253;
        }
        if (self.longValue == 0) {
            // goto LABEL_253;
        }
        if (arg0[0] == 0) {
            // label LABEL_250:
            // goto LABEL_251;
        }
        v11 = arg0[0].longValue();
        if (((int)(NativeSupport.raw(80413, v336))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_253;
            }
            if (lookup == 0) {
                // goto LABEL_253;
            }
            v238 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_253;
            }
            // goto LABEL_253;
            if (Class.class == 0) {
                // goto LABEL_253;
            }
            v240 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_253;
            }
            v243 = env;
            NativeSupport.raw(a1, v240, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_253;
            }
            v240[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_253;
            }
            v240[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_253;
            }
            v248 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_253;
            }
            if (IZ.class == 0) {
                // goto LABEL_253;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_253;
            }
            if (self.findStatic == 0) {
                // goto LABEL_253;
            }
            v338 = v238.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_253;
            }
            // goto LABEL_253;
            if (Class.class == 0) {
                // goto LABEL_253;
            }
            v254 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_253;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_253;
            }
            v260 = GetStaticObjectField(Long.class);
            v254[0] = v260;
            v254[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_253;
            }
            v263 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_253;
            }
            if (Object.class == 0) {
                // goto LABEL_253;
            }
            v265 = new Object[3];
            v265[0] = v238;
            v265[1] = "r";
            v265[2] = v263;
            if (InternalUtil.class == 0) {
                // goto LABEL_253;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_253;
            }
            v336 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_253;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_253;
            }
            v336 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_253;
            }
            v271 = NewGlobalRef(v336);
            v336 = sub_46EF4360ED20(a1, 80413, v271);
        }
        v18 = new Object[2];
        v23 = Long.valueOf();
        v18[0] = v23;
        v24 = v11 ^ IZ.ab;
        v25 = Long.valueOf();
        v18[1] = v25;
        v29 = InternalUtil.invokeSpread();
        // label LABEL_26:
        while (1) {
            v338 = 0;
            if (((int)(NativeSupport.raw(80415, v336))) == 0) {
                if (Object.class == 0) {
                    break;
                }
                if (lookup == 0) {
                    break;
                }
                v33 = Object.lookup();
                if (NativeSupport.hasException()) {
                    break;
                }
                break;
                if (Class.class == 0) {
                    break;
                }
                v35 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    break;
                }
                v35[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    break;
                }
                v35[1] = String.class;
                if (MethodType.class == 0) {
                    break;
                }
                v35[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    break;
                }
                v42 = MethodType.methodType();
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
                v339 = v33.findStatic();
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
                v50 = new Class[3];
                if (Object.class == 0) {
                    break;
                }
                v50[0] = Object.class;
                if (Long.class == 0) {
                    break;
                }
                if (Long.TYPE == 0) {
                    break;
                }
                v50[1] = Long.TYPE;
                v50[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    break;
                }
                v59 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (Object.class == 0) {
                    break;
                }
                v61 = new Object[3];
                v61[0] = v33;
                v61[1] = "\u00d4";
                v61[2] = v59;
                if (InternalUtil.class == 0) {
                    break;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    break;
                }
                v336 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (InternalUtil.spreadOf == 0) {
                    break;
                }
                v336 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    break;
                }
                v67 = NewGlobalRef(v336);
                v336 = sub_46EF4360ED20(a1, 80415, v67);
            }
            if (Object.class == 0) {
                break;
            }
            v69 = new Object[3];
            v69[0] = self;
            if (Long.class == 0) {
                break;
            }
            if (Long.valueOf == 0) {
                break;
            }
            v74 = Long.valueOf();
            v69[1] = v74;
            if (NativeSupport.hasException()) {
                break;
            }
            v75 = Long.valueOf();
            v69[2] = v75;
            if (NativeSupport.hasException()) {
                break;
            }
            if (InternalUtil.class == 0) {
                break;
            }
            if (InternalUtil.invokeSpread == 0) {
                break;
            }
            v79 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                break;
            }
            if (Integer.class == 0) {
                break;
            }
            if (self.intValue == 0) {
                break;
            }
            v81 = v79.intValue();
            if ((NativeSupport.hasException()) || (((int)v338) >= v81)) {
                break;
            }
            if (((int)(NativeSupport.raw(80416, v336))) == 0) {
                if (Object.class == 0) {
                    break;
                }
                if (lookup == 0) {
                    break;
                }
                v83 = Object.lookup();
                if (NativeSupport.hasException()) {
                    break;
                }
                break;
                if (Class.class == 0) {
                    break;
                }
                v85 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    break;
                }
                v85[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    break;
                }
                v85[1] = String.class;
                if (MethodType.class == 0) {
                    break;
                }
                v85[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    break;
                }
                v92 = MethodType.methodType();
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
                v341 = v83.findStatic();
                if (NativeSupport.hasException()) {
                    break;
                }
                break;
                if (Class.class == 0) {
                    break;
                }
                v97 = new Class[4];
                if (Object.class == 0) {
                    break;
                }
                v97[0] = Object.class;
                if (Integer.class == 0) {
                    break;
                }
                if (Integer.TYPE == 0) {
                    break;
                }
                v97[1] = Integer.TYPE;
                if (Long.class == 0) {
                    break;
                }
                if (Long.TYPE == 0) {
                    break;
                }
                v97[2] = Long.TYPE;
                v97[3] = Long.TYPE;
                if (MethodType.class == 0) {
                    break;
                }
                v110 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (Object.class == 0) {
                    break;
                }
                v112 = new Object[3];
                v112[0] = v83;
                v112[1] = "\u00d4";
                v112[2] = v110;
                if (InternalUtil.invokeMethodHandle == 0) {
                    break;
                }
                v336 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    break;
                }
                if (InternalUtil.spreadOf == 0) {
                    break;
                }
                v336 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    break;
                }
                v116 = NewGlobalRef(v336);
                v336 = sub_46EF4360ED20(a1, 80416, v116);
            }
            if (Object.class == 0) {
                break;
            }
            v118 = new Object[4];
            v118[0] = self;
            if (Integer.class == 0) {
                break;
            }
            if (Integer.valueOf == 0) {
                break;
            }
            v122 = Integer.valueOf();
            v118[1] = v122;
            if (NativeSupport.hasException()) {
                break;
            }
            if (Long.class == 0) {
                break;
            }
            if (Long.valueOf == 0) {
                break;
            }
            v127 = Long.valueOf();
            v118[2] = v127;
            if (NativeSupport.hasException()) {
                break;
            }
            v128 = Long.valueOf();
            v118[3] = v128;
            if (NativeSupport.hasException()) {
                break;
            }
            if (InternalUtil.class == 0) {
                break;
            }
            if (InternalUtil.invokeSpread == 0) {
                break;
            }
            v132 = InternalUtil.invokeSpread();
            if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                break;
            }
            if ((v24 <= 0) || (v29 != 0)) {
                if (v29 != 0) {
                    break;
                }
            } else {
                if (q3.class == 0) {
                    v272 = NativeSupport.exceptionOccurred();
                    v274 = env;
                    if (Pl.class != 0) {
                        if ((NativeSupport.raw(a1, v272, Pl.class)) != 0) {
                            if (((int)(NativeSupport.raw(80417, v336))) == 0) {
                                if (Object.class == 0) {
                                    break;
                                }
                                if (lookup == 0) {
                                    break;
                                }
                                v290 = Object.lookup();
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                break;
                                if (Class.class == 0) {
                                    break;
                                }
                                v292 = new Class[3];
                                if (MethodHandles.Lookup.class == 0) {
                                    break;
                                }
                                v292[0] = MethodHandles.Lookup.class;
                                if (String.class == 0) {
                                    break;
                                }
                                v292[1] = String.class;
                                if (MethodType.class == 0) {
                                    break;
                                }
                                v292[2] = MethodType.class;
                                if (MethodType.methodType == 0) {
                                    break;
                                }
                                v299 = MethodType.methodType();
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
                                v290.findStatic();
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                break;
                                if (Class.class == 0) {
                                    break;
                                }
                                v304 = new Class[3];
                                if (Object.class == 0) {
                                    break;
                                }
                                v307 = env;
                                NativeSupport.raw(a1, v304, 0, Object.class);
                                if (Long.class == 0) {
                                    break;
                                }
                                if (Long.TYPE == 0) {
                                    break;
                                }
                                v304[1] = Long.TYPE;
                                v304[2] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    break;
                                }
                                v315 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                if (Object.class == 0) {
                                    break;
                                }
                                v317 = new Object[3];
                                v317[0] = v290;
                                v317[1] = "r";
                                v317[2] = v315;
                                if (InternalUtil.class == 0) {
                                    break;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    break;
                                }
                                v336 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    break;
                                }
                                v336 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v323 = NewGlobalRef(v336);
                                v336 = sub_46EF4360ED20(a1, 80417, v323);
                            }
                            v276 = new Object[3];
                            v276[0] = v272;
                            v282 = Long.valueOf();
                            v276[1] = v282;
                            v283 = Long.valueOf();
                            v276[2] = v283;
                            v287 = InternalUtil.invokeSpread();
                            if (v287 == 0) {
                                // goto LABEL_250;
                            }
                            Throw(v287);
                            break;
                        }
                    } else {
                        NativeSupport.raw(a1);
                    }
                    Throw(v272);
                    break;
                }
                if ((v132 != 0) && ((v132 instanceof q3) != 0)) {
                    if (q3.class == 0) {
                        break;
                    }
                    if ((v132 instanceof q3) == 0) {
                        // label LABEL_205:
                        // label LABEL_251:
                        break;
                    }
                    if (((int)(NativeSupport.raw(80420, v336))) == 0) {
                        if (Object.class == 0) {
                            break;
                        }
                        if (lookup == 0) {
                            break;
                        }
                        v136 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        break;
                        if (Class.class == 0) {
                            break;
                        }
                        v138 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            break;
                        }
                        v138[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            break;
                        }
                        v138[1] = String.class;
                        if (MethodType.class == 0) {
                            break;
                        }
                        v138[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            break;
                        }
                        v145 = MethodType.methodType();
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
                        v341 = v136.findStatic();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        break;
                        if (Class.class == 0) {
                            break;
                        }
                        v150 = new Class[3];
                        if (Object.class == 0) {
                            break;
                        }
                        v150[0] = Object.class;
                        if (Long.class == 0) {
                            break;
                        }
                        if (Long.TYPE == 0) {
                            break;
                        }
                        v150[1] = Long.TYPE;
                        v150[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            break;
                        }
                        v159 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (Object.class == 0) {
                            break;
                        }
                        v161 = new Object[3];
                        v161[0] = v136;
                        v161[1] = "\u00cf";
                        v161[2] = v159;
                        if (InternalUtil.class == 0) {
                            break;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            break;
                        }
                        v336 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            break;
                        }
                        v336 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        v167 = NewGlobalRef(v336);
                        v336 = sub_46EF4360ED20(a1, 80420, v167);
                    }
                    if (Object.class == 0) {
                        break;
                    }
                    v169 = new Object[3];
                    v169[0] = v132;
                    if (Long.class == 0) {
                        break;
                    }
                    if (Long.valueOf == 0) {
                        break;
                    }
                    v174 = Long.valueOf();
                    v169[1] = v174;
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    v175 = Long.valueOf();
                    v169[2] = v175;
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (InternalUtil.class == 0) {
                        break;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        break;
                    }
                    v179 = InternalUtil.invokeSpread();
                    if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                        break;
                    }
                    if (((int)(NativeSupport.raw(80422, v336))) == 0) {
                        if (Object.class == 0) {
                            break;
                        }
                        if (lookup == 0) {
                            break;
                        }
                        v181 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        break;
                        if (Class.class == 0) {
                            break;
                        }
                        v183 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            break;
                        }
                        v183[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            break;
                        }
                        v183[1] = String.class;
                        if (MethodType.class == 0) {
                            break;
                        }
                        v183[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            break;
                        }
                        v189 = MethodType.methodType();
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
                        v345 = v181.findStatic();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (Void.class == 0) {
                            break;
                        }
                        if (Void.TYPE == 0) {
                            break;
                        }
                        if (Class.class == 0) {
                            break;
                        }
                        v197 = new Class[4];
                        if (Object.class == 0) {
                            break;
                        }
                        v197[0] = Object.class;
                        if (Float.class == 0) {
                            break;
                        }
                        if (Float.TYPE == 0) {
                            break;
                        }
                        v197[1] = Float.TYPE;
                        if (Long.class == 0) {
                            break;
                        }
                        if (Long.TYPE == 0) {
                            break;
                        }
                        v197[2] = Long.TYPE;
                        v197[3] = Long.TYPE;
                        if (MethodType.class == 0) {
                            break;
                        }
                        v210 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (Object.class == 0) {
                            break;
                        }
                        v212 = new Object[3];
                        v212[0] = v181;
                        v212[1] = "\u00d4";
                        v212[2] = v210;
                        if (InternalUtil.invokeMethodHandle == 0) {
                            break;
                        }
                        v336 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            break;
                        }
                        v336 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        v216 = NewGlobalRef(v336);
                        v336 = sub_46EF4360ED20(a1, 80422, v216);
                    }
                    if (Object.class == 0) {
                        break;
                    }
                    v218 = new Object[4];
                    v218[0] = v179;
                    if (Float.class == 0) {
                        break;
                    }
                    if (Float.valueOf == 0) {
                        break;
                    }
                    v222 = Float.valueOf();
                    v218[1] = v222;
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (Long.class == 0) {
                        break;
                    }
                    if (Long.valueOf == 0) {
                        break;
                    }
                    v227 = Long.valueOf();
                    v218[2] = v227;
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    v228 = Long.valueOf();
                    v218[3] = v228;
                    if (NativeSupport.hasException()) {
                        break;
                    }
                    if (InternalUtil.class == 0) {
                        break;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        break;
                    }
                    InternalUtil.invokeSpread();
                    if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                        break;
                    }
                }
                v232 = Long.TYPE + 1;
            }
            v31 = 0 + 1;
            if (0 >= 0xFF) {
                // goto LABEL_26;
            }
        }
        // label LABEL_253:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3b58a310  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void L(Object[] arg0) {
            byte v8;
            long v15;
            long v20;
            long v21;
            long v25;
            long v31;
            long v33;
            long v36;
            long v42;
            long v45;
            long v51;
            long v54;
            long v56;
            long v62;
            long v64;
            long v65;
            long v67;
            long v68;
            long v70;
            long v72;
            long v78;
            long v79;
            long v84;
            long v89;
            long v90;
            long v91;
            long v93;
            long v96;
            long v102;
            long v103;
            long v107;
            long v109;
            long v110;
            long v115;
            long v117;
            long v119;
            long v123;
            long v130;
            long v132;
            long v137;
            long v138;
            long v143;
            long v145;
            long v149;
            long v150;
            long v154;
            long v156;
            long v159;
            long v162;
            long v170;
            long v176;
            long v180;
            long v182;
            long v188;
            long v190;
            long v192;
            long v198;
            long v199;
            long v203;
            long v206;
            long v208;
            long v215;
            long v220;
            long v223;
            long v231;
            long v233;
            long v239;
            long v241;
            long v243;
            long v249;
            long v253;
            long v260;
            long v261;
            long v262;

        if (arg0 != 0) {
            if (arg0.length <= 0) {
            } else {
                v8 = arg0[0] instanceof Long;
                if (v8 != 0) {
                    if (arg0[0] == 0) {
                        // label LABEL_189:
                        return;
                    }
                    arg0[0].longValue();
                    if (((int)(NativeSupport.raw(80418, v260))) == 0) {
                        v31 = Object.lookup();
                        return;
                        v33 = new Class[3];
                        v36 = env;
                        NativeSupport.raw(a1, v33, 0, MethodHandles.Lookup.class);
                        v33[1] = String.class;
                        v33[2] = MethodType.class;
                        v42 = MethodType.methodType();
                        v261 = v31.findStatic();
                        return;
                        v45 = new Class[2];
                        v51 = GetStaticObjectField(Long.class);
                        v45[0] = v51;
                        v45[1] = Long.TYPE;
                        v54 = MethodType.methodType();
                        v56 = new Object[3];
                        v56[0] = v31;
                        v56[1] = "r";
                        v56[2] = v54;
                        v260 = InternalUtil.invokeMethodHandle();
                        v260 = InternalUtil.spreadOf();
                        v62 = NewGlobalRef(v260);
                        v260 = sub_46EF4360ED20(a1, 80418, v62);
                    }
                    v15 = new Object[2];
                    v20 = Long.valueOf();
                    v15[0] = v20;
                    v21 = Long.valueOf();
                    v15[1] = v21;
                    v25 = InternalUtil.invokeSpread();
                    if (v25 != 0) {
                        // label LABEL_23:
                        self.e7 = 0;
                        return;
                    }
                    // goto LABEL_242;
                    v89 = env;
                    if (NullPointerException.class == 0) {
                        v91 = NativeSupport.raw(a1);
                        v117 = env;
                        if (Pl.class != 0) {
                            if ((NativeSupport.raw(a1, v91, Pl.class)) != 0) {
                                // goto LABEL_93;
                            }
                            if ((v91 instanceof Pl) != 0) {
                                // goto LABEL_177;
                            }
                        } else {
                            NativeSupport.raw(a1);
                        }
                        v119 = env;
                        // label LABEL_119:
                        NativeSupport.raw(a1, v91);
                        return;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_242:
                    v64 = env;
                    if (self.e0 == 0) {
                        v90 = NativeSupport.raw(a1);
                        // label LABEL_91:
                        v93 = env;
                        if (Pl.class == 0) {
                            NativeSupport.raw(a1);
                            // goto LABEL_193;
                        }
                        if ((NativeSupport.raw(a1, v90, Pl.class)) == 0) {
                            v110 = env;
                            // goto LABEL_107;
                        }
                        // label LABEL_93:
                        if (((int)(NativeSupport.raw(80421, v260))) != 0) {
                            // label LABEL_94:
                            v70 = env;
                            if (Object.class == 0) {
                                // goto LABEL_174;
                            }
                            v96 = NativeSupport.raw(a1, 3, Object.class, 0, v15);
                            v96[0] = v90;
                            if (Long.class == 0) {
                                // goto LABEL_112;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_112;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_112;
                            }
                            v102 = Long.valueOf();
                            v96[1] = v102;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_112;
                            }
                            v103 = Long.valueOf();
                            v96[2] = v103;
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
                            v107 = InternalUtil.invokeSpread();
                            v84 = env;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_104;
                            }
                            if ((NativeSupport.raw(a1)) != 0) {
                                // label LABEL_112:
                                v109 = NativeSupport.exceptionOccurred();
                                // goto LABEL_175;
                            }
                            if (v107 != 0) {
                                Throw(v107);
                                // goto LABEL_112;
                            }
                            v67 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_112;
                            // goto LABEL_228;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_112;
                        }
                        if (lookup == 0) {
                            // goto LABEL_112;
                        }
                        v115 = Object.lookup();
                        // goto LABEL_112;
                        v70 = env;
                        if (Class.class == 0) {
                            // goto LABEL_174;
                        }
                        v123 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v70 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_174;
                        }
                        NativeSupport.raw(a1, v123, 0, MethodHandles.Lookup.class);
                        v70 = env;
                        if (String.class == 0) {
                            // goto LABEL_174;
                        }
                        NativeSupport.raw(a1, v123, 1, String.class);
                        v70 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_174;
                        }
                        NativeSupport.raw(a1, v123, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_112;
                        }
                        v130 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_112;
                        }
                        // goto LABEL_112;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_112;
                        }
                        v132 = env;
                        if (self.findStatic == 0) {
                            // goto LABEL_225;
                        }
                        v253 = NativeSupport.raw(a1, aBxes);
                        v115.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_112;
                        }
                        if (Pl.class == 0) {
                            v241 = NativeSupport.exceptionOccurred();
                            Throw(v241);
                            return;
                        }
                        v137 = env;
                        v138 = NativeSupport.raw(a1, 3, Class.class, 0, v253, v130, MethodHandles.Lookup.class, v260);
                        v137 = env;
                        NativeSupport.raw(a1, v138, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_138;
                        }
                        v143 = env;
                        if (Long.TYPE == 0) {
                            v150 = NativeSupport.raw(a1);
                            // goto LABEL_239;
                        }
                        v145 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v138[1] = v145;
                        v138[2] = Long.TYPE;
                        // label LABEL_138:
                        // label LABEL_239:
                        v110 = env;
                        // label LABEL_107:
                        if ((NativeSupport.raw(a1, v150, Pl.class)) != 0) {
                            // goto LABEL_177;
                        }
                        // goto LABEL_193;
                        v137 = env;
                        v243 = NativeSupport.raw(a1, 3, Object.class, 0, v138);
                        v243[0] = v115;
                        v243[1] = "r";
                        v243[2] = v149;
                        v260 = InternalUtil.invokeMethodHandle();
                        v260 = InternalUtil.spreadOf();
                        v249 = NewGlobalRef(v260);
                        v260 = sub_46EF4360ED20(a1, 80421, v249);
                        // goto LABEL_94;
                        // goto LABEL_138;
                        v150 = NativeSupport.raw(a1);
                        // goto LABEL_239;
                    }
                    v65 = NativeSupport.raw(a1, self, self.e0);
                    if (v65 == 0) {
                        // goto LABEL_79;
                    }
                    if (self == 0) {
                        v67 = env;
                        if (NullPointerException.class == 0) {
                            // goto LABEL_228;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_112;
                        }
                    }
                    if (IZ.class == 0) {
                        // goto LABEL_112;
                    }
                    v67 = env;
                    v68 = NativeSupport.raw(a1, self, self.e0);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_112;
                    }
                    if (((int)(NativeSupport.raw(80423, v260))) != 0) {
                        // label LABEL_68:
                        v70 = env;
                        v72 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v72[0] = v68;
                        v78 = Long.valueOf();
                        v72[1] = v78;
                        v79 = Long.valueOf();
                        v72[2] = v79;
                        InternalUtil.invokeSpread();
                        v84 = env;
                        if ((NativeSupport.raw(a1)) == 0) {
                            // label LABEL_79:
                            if (self == 0) {
                            }
                            self.e0 = 0;
                            // goto LABEL_23;
                        }
                        // goto LABEL_112;
                        // label LABEL_104:
                        v109 = NativeSupport.raw(a1);
                        // goto LABEL_175;
                        // goto LABEL_112;
                        // goto LABEL_174;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_112;
                    }
                    if (lookup == 0) {
                        // goto LABEL_112;
                    }
                    v154 = Object.lookup();
                    // goto LABEL_112;
                    v70 = env;
                    if (Class.class == 0) {
                        // goto LABEL_174;
                    }
                    v156 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v70 = env;
                    // label LABEL_174:
                    v109 = NativeSupport.raw(a1);
                    // goto LABEL_175;
                    NativeSupport.raw(a1, v156, 2, v159);
                    if (methodType == 0) {
                        // goto LABEL_112;
                    }
                    v162 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_112;
                    }
                    // goto LABEL_112;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_112;
                    }
                    v132 = env;
                    NativeSupport.raw(a1, aBxes);
                    v154.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_112;
                    }
                    if (Void.class == 0) {
                        // goto LABEL_112;
                    }
                    v67 = env;
                    v262 = NativeSupport.raw(a1, Void.class, Void.TYPE);
                    v70 = env;
                    if (Class.class == 0) {
                        // goto LABEL_174;
                    }
                    v170 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v70 = env;
                    if (Object.class == 0) {
                        // goto LABEL_174;
                    }
                    NativeSupport.raw(a1, v170, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_112;
                    }
                    v67 = env;
                    v176 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v170[1] = v176;
                    v170[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_112;
                    }
                    v180 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_112;
                    }
                    v70 = env;
                    v182 = NativeSupport.raw(a1, 3, Object.class, 0, v170, v162);
                    v182[0] = v154;
                    v182[1] = "\u00d4";
                    v182[2] = v180;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_112;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_112;
                    }
                    v260 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_112;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_112;
                    }
                    v260 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_112;
                    }
                    v188 = NewGlobalRef(v260);
                    v260 = sub_46EF4360ED20(a1, 80423, v188);
                    // goto LABEL_68;
                    // goto LABEL_174;
                    // goto LABEL_228;
                    // label LABEL_225:
                    v109 = NativeSupport.raw(a1);
                    // goto LABEL_175;
                    // label LABEL_228:
                    v109 = NativeSupport.raw(a1);
                    // label LABEL_175:
                    v190 = env;
                    if (Pl.class != 0) {
                        if ((NativeSupport.raw(a1, v109, Pl.class)) != 0) {
                            // label LABEL_177:
                            if (((int)(NativeSupport.raw(80424, v260))) == 0) {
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
                                v223 = env;
                                NativeSupport.raw(a1, v220, 0, Object.class);
                                v220[1] = Long.TYPE;
                                v220[2] = Long.TYPE;
                                v231 = MethodType.methodType();
                                v233 = new Object[3];
                                v233[0] = v206;
                                v233[1] = "r";
                                v233[2] = v231;
                                v260 = InternalUtil.invokeMethodHandle();
                                v260 = InternalUtil.spreadOf();
                                v239 = NewGlobalRef(v260);
                                v260 = sub_46EF4360ED20(a1, 80424, v239);
                            }
                            v192 = new Object[3];
                            v192[0] = v109;
                            v198 = Long.valueOf();
                            v192[1] = v198;
                            v199 = Long.valueOf();
                            v192[2] = v199;
                            v203 = InternalUtil.invokeSpread();
                            if (v203 != 0) {
                                v119 = env;
                                // goto LABEL_119;
                            }
                            // goto LABEL_189;
                        }
                    } else {
                        NativeSupport.raw(a1);
                    }
                    // label LABEL_193:
                    Throw(v109);
                    return;
                    v90 = NativeSupport.exceptionOccurred();
                    // goto LABEL_91;
                }
            }
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3b58cdf0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3b58ce00  ((JJ)I)
    // lift confidence: low
    private static int i(long arg0, long arg1) {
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
        if (IZ.class == 0) {
            // goto LABEL_138;
        }
        if (IZ.eb == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (IZ.eb == 0) {
            // goto LABEL_135;
        }
        if (v6 >= IZ.eb.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (IZ.eb[0] != 0) {
            // goto LABEL_7;
        }
        if (IZ.class == 0) {
            // goto LABEL_138;
        }
        if (IZ.db == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (IZ.db == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= IZ.db.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((IZ.db[0] != 0) && ((IZ.db[0] instanceof String) != 0)) {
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
                    v62 = ((-42) + ((v5 >> 35) & 0x7F)) + ((((-42) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = IZ.db[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (IZ.db[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = IZ.db[0].toCharArray();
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
                        if (IZ.class == 0) {
                            break;
                        }
                        if (IZ.eb == 0) {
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
                        if (IZ.eb == 0) {
                            // goto LABEL_135;
                        }
                        IZ.eb[(int)v6] = v50;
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

    // native EA: 0x46ef3b58dcc0  (()V)
    // lift confidence: low
    private static void f() {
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
            long v174;
            long v176;
            long v178;
            long v180;
            long v182;
            long v184;
            long v186;
            long v188;
            long v190;
            long v192;
            long v194;
            long v196;
            long v198;
            long v200;
            long v202;
            long v203;
            long v204;
            long v205;
            long v206;
            long v207;
            long v208;
            long v209;
            long v210;
            long v211;
            long v212;
            long v213;
            long v214;
            long v215;
            long v216;
            long v217;
            long v218;
            long v219;
            long v220;
            long v221;
            long v222;
            long v223;
            long v224;
            long v225;
            long v226;
            long v227;
            long v228;
            long v229;
            long v230;
            long v231;
            long v232;
            long v233;
            long v234;
            long v235;
            long v236;
            long v237;
            long v238;
            long v239;
            long v240;
            long v241;
            Object[] v301 = new Object[3];
            Object[] v304 = new Object[3];
            Object[] v306 = new Object[3];
            Object[] v308 = new Object[4];
            Object[] v310 = new Object[4];
            Object[] v312 = new Object[5];
            Object[] v315 = new Object[5];
            Object[] v318 = new Object[5];
            Object[] v320 = new Object[5];
            Object[] v322 = new Object[5];
            Object[] v324 = new Object[5];
            Object[] v326 = new Object[8];
            Object[] v329 = new Object[8];
            Object[] v332 = new Object[8];
            Object[] v335 = new Object[4];
            Object[] v336 = new Object[8];
            Object[] v338 = new Object[6];
            Object[] v339 = new Object[6];
            Object[] v340 = new Object[6];
            Object[] v341 = new Object[6];
            Object[] v342 = new Object[16];
            Object[] v345 = new Object[11];
            Object[] v347 = new Object[11];

        if (((int)(NativeSupport.raw(80425, v241))) != 0) {
            if (IZ.db != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v43 = NativeSupport.newString(&6750326);
            v241 = v43.intern();
            v45 = NewGlobalRef(v241);
            v241 = sub_46EF4360ED20(env, 80425, v45);
            if (IZ.db != 0) {
                // label LABEL_7:
                IZ.db[0] = v241;
                if (((int)(NativeSupport.raw(80426, v240))) != 0) {
                } else {
                    __rdtsc();
                    v47 = NativeSupport.newString(&0x3F00020078006F);
                    v240 = v47.intern();
                    v49 = NewGlobalRef(v240);
                    v240 = sub_46EF4360ED20(env, 80426, v49);
                }
                IZ.db[1] = v240;
                if (((int)(NativeSupport.raw(80427, v239))) != 0) {
                } else {
                    __rdtsc();
                    v50 = NativeSupport.newString(&0x33006400400031);
                    v239 = v50.intern();
                    v52 = NewGlobalRef(v239);
                    v239 = sub_46EF4360ED20(env, 80427, v52);
                }
                IZ.db[2] = v239;
                if (((int)(NativeSupport.raw(80428, v238))) != 0) {
                } else {
                    __rdtsc();
                    v53 = NativeSupport.newString(&0x1D00290064000A);
                    v238 = v53.intern();
                    v55 = NewGlobalRef(v238);
                    v238 = sub_46EF4360ED20(env, 80428, v55);
                }
                IZ.db[3] = v238;
                if (((int)(NativeSupport.raw(80429, v237))) != 0) {
                } else {
                    __rdtsc();
                    v56 = NativeSupport.newString(&0x200069005B0077);
                    v237 = v56.intern();
                    v58 = NewGlobalRef(v237);
                    v237 = sub_46EF4360ED20(env, 80429, v58);
                }
                IZ.db[4] = v237;
                IZ.db[5] = Float.TYPE;
                if (((int)(NativeSupport.raw(80430, v236))) != 0) {
                    if (IZ.eb != 0) {
                        // goto LABEL_29;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v59 = NativeSupport.newString(stack);
                    v236 = v59.intern();
                    v61 = NewGlobalRef(v236);
                    v236 = sub_46EF4360ED20(env, 80430, v61);
                    if (IZ.eb != 0) {
                        // label LABEL_29:
                        IZ.eb[5] = v236;
                        if (((int)(NativeSupport.raw(80431, v235))) != 0) {
                        } else {
                            __rdtsc();
                            v62 = NativeSupport.newString(&0x51005000630021);
                            v235 = v62.intern();
                            v64 = NewGlobalRef(v235);
                            v235 = sub_46EF4360ED20(env, 80431, v64);
                        }
                        IZ.db[6] = v235;
                        if (((int)(NativeSupport.raw(80432, v234))) != 0) {
                        } else {
                            __rdtsc();
                            v65 = NativeSupport.newString(&0x69000A005C0079);
                            v234 = v65.intern();
                            v67 = NewGlobalRef(v234);
                            v234 = sub_46EF4360ED20(env, 80432, v67);
                        }
                        IZ.db[7] = v234;
                        IZ.db[8] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(80433, v233))) != 0) {
                            if (IZ.eb != 0) {
                                // label LABEL_45:
                                IZ.eb[8] = v233;
                                if (((int)(NativeSupport.raw(80435, v232))) != 0) {
                                } else {
                                    __rdtsc();
                                    v71 = NativeSupport.newString(&0x3B006E0005007B);
                                    v232 = v71.intern();
                                    v73 = NewGlobalRef(v232);
                                    v232 = sub_46EF4360ED20(env, 80435, v73);
                                }
                                IZ.db[9] = v232;
                                if (((int)(NativeSupport.raw(80436, v231))) != 0) {
                                } else {
                                    __rdtsc();
                                    v74 = NativeSupport.newString(&2949183);
                                    v231 = v74.intern();
                                    v76 = NewGlobalRef(v231);
                                    v231 = sub_46EF4360ED20(env, 80436, v76);
                                }
                                IZ.db[10] = v231;
                                if (((int)(NativeSupport.raw(80437, v230))) != 0) {
                                } else {
                                    __rdtsc();
                                    v77 = NativeSupport.newString(&0x32006700050073);
                                    v230 = v77.intern();
                                    v79 = NewGlobalRef(v230);
                                    v230 = sub_46EF4360ED20(env, 80437, v79);
                                }
                                IZ.db[11] = v230;
                                IZ.db[12] = Void.TYPE;
                                if (((int)(NativeSupport.raw(80438, v229))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v39 = NativeSupport.newString(stack);
                                    v229 = v39.intern();
                                    v41 = NewGlobalRef(v229);
                                    v229 = sub_46EF4360ED20(env, 80438, v41);
                                }
                                if (IZ.eb != 0) {
                                    IZ.eb[12] = v229;
                                    if (((int)(NativeSupport.raw(80439, v228))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v80 = NativeSupport.newString(&8126546);
                                        v228 = v80.intern();
                                        v82 = NewGlobalRef(v228);
                                        v228 = sub_46EF4360ED20(env, 80439, v82);
                                    }
                                    IZ.db[13] = v228;
                                    IZ.db[14] = Integer.TYPE;
                                    if (((int)(NativeSupport.raw(80440, v227))) == 0) {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v91 = NativeSupport.newString(stack);
                                        v227 = v91.intern();
                                        v93 = NewGlobalRef(v227);
                                        v227 = sub_46EF4360ED20(env, 80440, v93);
                                    }
                                    if (IZ.eb != 0) {
                                        IZ.eb[14] = v227;
                                        if (((int)(NativeSupport.raw(80442, v226))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v95 = NativeSupport.newString(&0x3B001C003A0077);
                                            v226 = v95.intern();
                                            v97 = NewGlobalRef(v226);
                                            v226 = sub_46EF4360ED20(env, 80442, v97);
                                        }
                                        IZ.db[15] = v226;
                                        if (((int)(NativeSupport.raw(80443, v225))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v99 = NativeSupport.newString(&0x2C0062004C0007);
                                            v225 = v99.intern();
                                            v101 = NewGlobalRef(v225);
                                            v225 = sub_46EF4360ED20(env, 80443, v101);
                                        }
                                        IZ.db[16] = v225;
                                        if (((int)(NativeSupport.raw(80444, v224))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v103 = NativeSupport.newString(&0x3E007D007E006F);
                                            v224 = v103.intern();
                                            v105 = NewGlobalRef(v224);
                                            v224 = sub_46EF4360ED20(env, 80444, v105);
                                        }
                                        IZ.db[17] = v224;
                                        if (((int)(NativeSupport.raw(80445, v223))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v107 = NativeSupport.newString(&0x6100210032000D);
                                            v223 = v107.intern();
                                            v109 = NewGlobalRef(v223);
                                            v223 = sub_46EF4360ED20(env, 80445, v109);
                                        }
                                        IZ.db[18] = v223;
                                        IZ.db[19] = Long.TYPE;
                                        if (((int)(NativeSupport.raw(80447, v222))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v118 = NativeSupport.newString(stack);
                                            v222 = v118.intern();
                                            v120 = NewGlobalRef(v222);
                                            v222 = sub_46EF4360ED20(env, 80447, v120);
                                        }
                                        if (IZ.eb != 0) {
                                            IZ.eb[19] = v222;
                                            if (((int)(NativeSupport.raw(80448, v221))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v122 = NativeSupport.newString(&0x6E005000210033);
                                                v221 = v122.intern();
                                                v124 = NewGlobalRef(v221);
                                                v221 = sub_46EF4360ED20(env, 80448, v124);
                                            }
                                            IZ.db[20] = v221;
                                            if (((int)(NativeSupport.raw(80449, v220))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v126 = NativeSupport.newString(&0x3F00570069004F);
                                                v220 = v126.intern();
                                                v128 = NewGlobalRef(v220);
                                                v220 = sub_46EF4360ED20(env, 80449, v128);
                                            }
                                            IZ.db[21] = v220;
                                            if (((int)(NativeSupport.raw(80451, v219))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v130 = NativeSupport.newString(stack);
                                                v219 = v130.intern();
                                                v132 = NewGlobalRef(v219);
                                                v219 = sub_46EF4360ED20(env, 80451, v132);
                                            }
                                            IZ.db[22] = v219;
                                            if (((int)(NativeSupport.raw(80453, v218))) != 0) {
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
                                                v134 = NativeSupport.newString(stack);
                                                v218 = v134.intern();
                                                v136 = NewGlobalRef(v218);
                                                v218 = sub_46EF4360ED20(env, 80453, v136);
                                            }
                                            IZ.db[23] = v218;
                                            if (((int)(NativeSupport.raw(80454, v217))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v138 = NativeSupport.newString(stack);
                                                v217 = v138.intern();
                                                v140 = NewGlobalRef(v217);
                                                v217 = sub_46EF4360ED20(env, 80454, v140);
                                            }
                                            IZ.db[24] = v217;
                                            if (((int)(NativeSupport.raw(80455, v216))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v142 = NativeSupport.newString(stack);
                                                v216 = v142.intern();
                                                v144 = NewGlobalRef(v216);
                                                v216 = sub_46EF4360ED20(env, 80455, v144);
                                            }
                                            IZ.db[25] = v216;
                                            if (((int)(NativeSupport.raw(80456, v215))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v146 = NativeSupport.newString(stack);
                                                v215 = v146.intern();
                                                v148 = NewGlobalRef(v215);
                                                v215 = sub_46EF4360ED20(env, 80456, v148);
                                            }
                                            IZ.db[26] = v215;
                                            if (((int)(NativeSupport.raw(80457, v214))) != 0) {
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
                                                v150 = NativeSupport.newString(stack);
                                                v214 = v150.intern();
                                                v152 = NewGlobalRef(v214);
                                                v214 = sub_46EF4360ED20(env, 80457, v152);
                                            }
                                            IZ.db[27] = v214;
                                            if (((int)(NativeSupport.raw(80459, v213))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v154 = NativeSupport.newString(stack);
                                                v213 = v154.intern();
                                                v156 = NewGlobalRef(v213);
                                                v213 = sub_46EF4360ED20(env, 80459, v156);
                                            }
                                            IZ.db[28] = v213;
                                            if (((int)(NativeSupport.raw(80460, v212))) != 0) {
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
                                                v158 = NativeSupport.newString(stack);
                                                v212 = v158.intern();
                                                v160 = NewGlobalRef(v212);
                                                v212 = sub_46EF4360ED20(env, 80460, v160);
                                            }
                                            IZ.db[29] = v212;
                                            if (((int)(NativeSupport.raw(80462, v211))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v162 = NativeSupport.newString(stack);
                                                v211 = v162.intern();
                                                v164 = NewGlobalRef(v211);
                                                v211 = sub_46EF4360ED20(env, 80462, v164);
                                            }
                                            IZ.db[30] = v211;
                                            if (((int)(NativeSupport.raw(80464, v210))) != 0) {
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
                                                v166 = NativeSupport.newString(stack);
                                                v210 = v166.intern();
                                                v168 = NewGlobalRef(v210);
                                                v210 = sub_46EF4360ED20(env, 80464, v168);
                                            }
                                            IZ.db[31] = v210;
                                            if (((int)(NativeSupport.raw(80466, v209))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v170 = NativeSupport.newString(stack);
                                                v209 = v170.intern();
                                                v172 = NewGlobalRef(v209);
                                                v209 = sub_46EF4360ED20(env, 80466, v172);
                                            }
                                            IZ.db[32] = v209;
                                            if (((int)(NativeSupport.raw(80467, v208))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v174 = NativeSupport.newString(stack);
                                                v208 = v174.intern();
                                                v176 = NewGlobalRef(v208);
                                                v208 = sub_46EF4360ED20(env, 80467, v176);
                                            }
                                            IZ.db[33] = v208;
                                            if (((int)(NativeSupport.raw(80468, v207))) != 0) {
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
                                                v178 = NativeSupport.newString(stack);
                                                v207 = v178.intern();
                                                v180 = NewGlobalRef(v207);
                                                v207 = sub_46EF4360ED20(env, 80468, v180);
                                            }
                                            IZ.db[34] = v207;
                                            if (((int)(NativeSupport.raw(80469, v206))) != 0) {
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
                                                v182 = NativeSupport.newString(stack);
                                                v206 = v182.intern();
                                                v184 = NewGlobalRef(v206);
                                                v206 = sub_46EF4360ED20(env, 80469, v184);
                                            }
                                            IZ.db[35] = v206;
                                            if (((int)(NativeSupport.raw(80470, v205))) != 0) {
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
                                                v186 = NativeSupport.newString(stack);
                                                v205 = v186.intern();
                                                v188 = NewGlobalRef(v205);
                                                v205 = sub_46EF4360ED20(env, 80470, v188);
                                            }
                                            IZ.db[36] = v205;
                                            if (((int)(NativeSupport.raw(80471, v204))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v190 = NativeSupport.newString(stack);
                                                v204 = v190.intern();
                                                v192 = NewGlobalRef(v204);
                                                v204 = sub_46EF4360ED20(env, 80471, v192);
                                            }
                                            IZ.db[37] = v204;
                                            if (((int)(NativeSupport.raw(80472, v203))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v194 = NativeSupport.newString(stack);
                                                v203 = v194.intern();
                                                v196 = NewGlobalRef(v203);
                                                v203 = sub_46EF4360ED20(env, 80472, v196);
                                            }
                                            IZ.db[38] = v203;
                                            if (((int)(NativeSupport.raw(80473, v202))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v198 = NativeSupport.newString(stack);
                                                v202 = v198.intern();
                                                v200 = NewGlobalRef(v202);
                                                v202 = sub_46EF4360ED20(env, 80473, v200);
                                            }
                                            IZ.db[39] = v202;
                                            return;
                                        }
        }
        }
                                // label LABEL_193:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v68 = NativeSupport.newString(stack);
                            v233 = v68.intern();
                            v70 = NewGlobalRef(v233);
                            v233 = sub_46EF4360ED20(env, 80433, v70);
                            if (IZ.eb != 0) {
                                // goto LABEL_45;
                            }
                        }
                        // goto LABEL_193;
                    }
                }
                // goto LABEL_193;
            }
        }
        // goto LABEL_193;
    }

    // native EA: 0x46ef3b592200  ((JJ)Ljava/lang/Class;)
    // lift confidence: low
    private static Class j(long arg0, long arg1) {
            byte v15;
            long v19;
            long v25;
            long v38;
            long v41;
            long v45;
            long v49;
            long v53;
            long v54;

        v53 = IZ.i(arg0);
        v54 = v53;
        if (IZ.db == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= IZ.db.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((IZ.db[0] == 0) || (v15 = IZ.db[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((IZ.db[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (IZ.class == 0) {
            // goto LABEL_41;
        }
        if (IZ.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (IZ.eb == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, IZ.class, IZ.eb);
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
        if (IZ.class == 0) {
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
        if (IZ.class == 0) {
            // goto LABEL_41;
        }
        if (IZ.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, IZ.class, IZ.db);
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

    // native EA: 0x46ef3b5929e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field e(Class arg0, String arg1, Class arg2) {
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

    // native EA: 0x46ef3b592e60  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field f(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (IZ.class == 0) {
            // goto LABEL_4;
        }
        if (IZ.e == 0) {
            // goto LABEL_4;
        }
        v30 = IZ.e(arg0);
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
                if (IZ.class == 0) {
                    // goto LABEL_4;
                }
                if (IZ.f == 0) {
                    // goto LABEL_4;
                }
                v30 = IZ.f(v30);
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

    // native EA: 0x46ef3b593240  ((JJ)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field k(long arg0, long arg1) {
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

        if (IZ.class == 0) {
            // goto LABEL_4;
        }
        if (IZ.i == 0) {
            // goto LABEL_4;
        }
        v150 = IZ.i(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (IZ.db == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (IZ.db == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= IZ.db.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (IZ.db[0] != 0) {
            v16 = IZ.db[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (IZ.eb == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (IZ.eb == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < IZ.eb.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (IZ.eb[0] != 0) {
                        v150 = IZ.eb[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (IZ.eb[0] != 0) {
                            v150 = IZ.eb[0].substring(v151);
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
                            if (IZ.class == 0) {
                                // goto LABEL_4;
                            }
                            if (IZ.j == 0) {
                                // goto LABEL_4;
                            }
                            v150 = IZ.j(v150);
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
                            if (IZ.eb[0] != 0) {
                                v150 = IZ.eb[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (IZ.eb[0] != 0) {
                                    v150 = IZ.eb[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (IZ.eb[0] != 0) {
                                        v150 = IZ.eb[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = IZ.j(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (IZ.e == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = IZ.e(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (IZ.db == 0) {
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
                                                if (IZ.db == 0) {
                                                    // goto LABEL_182;
                                                }
                                                IZ.db[(int)v151] = v124;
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
                                                        if (IZ.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (IZ.f == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = IZ.f(v150);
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
                                            if (IZ.eb[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = IZ.eb[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(80450, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 80450, v94);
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
                                                if (((int)(NativeSupport.raw(80452, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 80452, v148);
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
                                            if (IZ.eb[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = IZ.eb[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = IZ.eb[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (IZ.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (IZ.j == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = IZ.j(&0x58EFEA3FCC703);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = IZ.eb[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (IZ.class == 0) {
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
        v108 = IZ.db[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (IZ.db[0] == 0) {
            // goto LABEL_182;
        }
        v150 = IZ.db[0].getKey();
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

    // native EA: 0x46ef3b595250  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method e(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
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

    // native EA: 0x46ef3b5959d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method f(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (IZ.class == 0) {
            // goto LABEL_4;
        }
        if (IZ.e == 0) {
            // goto LABEL_4;
        }
        v37 = IZ.e(arg0);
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
                if (IZ.class == 0) {
                    // goto LABEL_4;
                }
                if (IZ.f == 0) {
                    // goto LABEL_4;
                }
                v37 = IZ.f(v37);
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

    // native EA: 0x46ef3b595e30  ((JJ)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method l(long arg0, long arg1) {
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

        if (IZ.class == 0) {
            // goto LABEL_4;
        }
        if (IZ.i == 0) {
            // goto LABEL_4;
        }
        v315 = IZ.i(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (IZ.db == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (IZ.db == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= IZ.db.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((IZ.db[0] == 0) || (v16 = IZ.db[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = IZ.db[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (IZ.db[0] != 0) {
                v315 = IZ.db[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.eb == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.eb == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.eb.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.eb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.eb[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.eb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.eb[0].substring(v316);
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
        if (IZ.class == 0) {
            // goto LABEL_4;
        }
        if (IZ.j == 0) {
            // goto LABEL_4;
        }
        v315 = IZ.j(v315);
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
        if (AbstractMap.SimpleImmutableEntry.eb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.eb[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.eb[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.eb[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.eb[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.eb[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.eb[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.eb[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.eb[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.eb[0].substring(v316);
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
                if (IZ.class == 0) {
                    // goto LABEL_4;
                }
                if (IZ.j == 0) {
                    // goto LABEL_4;
                }
                v315 = IZ.j(v315);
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
        if (IZ.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (IZ.e == 0) {
                // goto LABEL_4;
            }
            v315 = IZ.e(&AbstractMap.SimpleImmutableEntry.eb[0]);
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
            if (AbstractMap.SimpleImmutableEntry.eb[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.eb[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(80458, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 80458, v105);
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
            if (AbstractMap.SimpleImmutableEntry.eb[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.eb[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = IZ.j(&0x58EFEA3FCC703);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.eb[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.eb[0].getInterfaces();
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
                            if (IZ.class == 0) {
                                // goto LABEL_4;
                            }
                            if (IZ.f == 0) {
                                // goto LABEL_4;
                            }
                            v315 = IZ.f(v315);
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
                        if (IZ.db == 0) {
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
                        if (IZ.db == 0) {
                            // goto LABEL_289;
                        }
                        IZ.db[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(80461, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 80461, v172);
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
                        if (((int)(NativeSupport.raw(80463, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 80463, v197);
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
                        if (IZ.db[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = IZ.db[0].getName();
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
                        if (IZ.db[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = IZ.db[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.eb[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.eb[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.eb[0][0];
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
                                if (((int)(NativeSupport.raw(80465, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 80465, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.eb[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.eb[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.eb[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.eb[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.eb[0].toString();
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
                        if (IZ.class == 0) {
                            // goto LABEL_4;
                        }
                        if (IZ.j == 0) {
                            // goto LABEL_4;
                        }
                        v315 = IZ.j(&0x58EFEA3FCC703);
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
            if (IZ.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.db == 0) {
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
        if (Class.db == 0) {
            // goto LABEL_289;
        }
        Class.db[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3b599350  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
    // lift confidence: low
    private static MethodHandle c(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, long arg4, long arg5) {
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
        if (((int)v138) <= 206) {
            if ((((int)v138) != 84) && (((int)v138) != 170)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 242) || (((int)v138) == 207)) {
            // label LABEL_11:
            if (IZ.class == 0) {
                // goto LABEL_22;
            }
            if (IZ.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (IZ.k == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, IZ.class, IZ.k, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (IZ.db == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, IZ.class, IZ.db);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (IZ.i == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, IZ.class, IZ.i, arg4);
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
                        case 84:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 242:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 207:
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
        if (IZ.class == 0) {
            // goto LABEL_22;
        }
        if (IZ.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, IZ.class, IZ.l, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (IZ.db == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, IZ.class, IZ.db);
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
        if (IZ.i == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, IZ.class, IZ.i, arg4);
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
                                if (v138 == 114) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 212) {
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
        if (((int)(NativeSupport.raw(80474, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 80474, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(80475, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 80475, v110);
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
        if (((int)(NativeSupport.raw(80476, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 80476, v113);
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

    // native EA: 0x46ef3b59b170  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
    // lift confidence: low
    private static Object c(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, Object[] arg4) {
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
                            v42 = IZ.c(arg0);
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

    // native EA: 0x46ef3b59b7f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (IZ.class == 0) {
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
        if (IZ.class == 0) {
            v30 = NativeSupport.raw(a1);
            // goto LABEL_20;
        }
        v81 = NativeSupport.raw(a1, "c");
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
        if (((int)(NativeSupport.raw(80479, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 80479, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(80480, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 80480, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(80481, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 80481, v79);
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
            super.<init>(v86, IZ.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3b59c9a0  (()V)
    // lift confidence: low
    private static void _45e660f86b768c070f4d0e453df6fa59() {
            long v14;
            long v23;
            long v27;
            long v28;
            long v32;
            long v34;
            long v41;
            long v43;
            long v44;
            long v46;
            int v48;
            long v58;
            long v64;
            long v72;
            long v75;
            long v78;
            long v81;
            long v87;
            int v88;
            long v89;
            long v91;
            long v93;
            long v95;
            long v97;
            long v99;
            long v101;
            long v103;
            long v105;
            long v107;
            long v114;
            long v119;
            long v127;
            long v129;
            long v135;
            long v137;
            long v142;
            long v143;
            long v147;
            long v149;
            long v151;
            long v158;
            long v163;
            long v174;
            long v176;
            long v180;
            long v182;
            long v187;
            long v189;
            long v190;
            long v194;
            long v207;
            byte v215;
            byte v216;
            byte v217;
            long v220;
            long v222;
            long v223;
            long v224;
            long v230;
            int v231;
            Object[] v233 = new Object[4];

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
            // goto LABEL_195;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.uI == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (IZ.class == 0) {
            // goto LABEL_4;
        }
        if (IZ.ab == 0) {
            // goto LABEL_4;
        }
        IZ.ab = odd.uI(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = IZ.ab ^ 0x1A1B8C2C2D97;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (IZ.db == 0) {
            // goto LABEL_4;
        }
        IZ.db = new Object[(int)40];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (IZ.eb == 0) {
            // goto LABEL_4;
        }
        IZ.eb = new String[(int)40];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (IZ.f == 0) {
            // goto LABEL_4;
        }
        IZ.f();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(80477, v223))) != 0) {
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
            v223 = v41.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v43 = NewGlobalRef(v223);
            v23 = sub_46EF4360ED20(env, 80477, v43);
        }
        v27 = Cipher.getInstance(v23);
        if (((int)(NativeSupport.raw(80478, v222))) != 0) {
        } else {
            __rdtsc();
            v44 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v222 = v44.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v46 = NewGlobalRef(v222);
            v28 = sub_46EF4360ED20(env, 80478, v46);
        }
        v32 = new byte[8];
        if (v32 != 0) {
            v34 = HIBYTE(IZ.ab);
            v207 = (int)(((int)(v34 >>> 32)) >>> 32);
            v207 = (byte)v34;
            if ((((int)0) >= v32.length) || (((int)0) < 0)) {
                // label LABEL_198:
                // label LABEL_196:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v32, (int)0, 1, v207);
            while (1) {
                v207 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v32 == 0) {
                    break;
                }
                if ((((int)1) >= v32.length) || (((int)1) < 0)) {
                    // goto LABEL_198;
                }
                NativeSupport.setByteArrayRegion(v32, (int)1, 1, v207);
                if (0 < 0xFF) {
                    v48 = 0 + 1;
                } else {
                    v230 = Cipher.getInstance(v23);
                    v231 = SecretKeyFactory.getInstance(v28);
                    SecretKeyFactory.getInstance(v28) = v231;
                }
                if (8 == 64) {
                    if (v32 == 0) {
                        break;
                    }
                    super.<init>(v32);
                    if ((SecretKeyFactory.getInstance(v28)) == 0) {
                        break;
                    }
                    v58 = new IvParameterSpec();
                    if (v58 != 0) {
                        if (v58 == 0) {
                            break;
                        }
                        super.<init>(new byte[8]);
                        if (v230 == 0) {
                            break;
                        }
                        v230.init(2, SecretKeyFactory.getInstance(v28).generateSecret(v32), v58);
                        v64 = new byte[8];
                        if (v64 != 0) {
                            if (((int)0) >= v64.length) {
                                // goto LABEL_198;
                            }
                            if (((int)0) < 0) {
                                // goto LABEL_198;
                            }
                            v217 = (int)(SHIBYTE(0xDE8208763AD60B2E));
                            NativeSupport.setByteArrayRegion(v64, (int)0, 1, v217);
                            if (((int)1) >= v64.length) {
                                // goto LABEL_198;
                            }
                            if (((int)1) < 0) {
                                // goto LABEL_198;
                            }
                            v216 = (int)(SBYTE6(0xDE8208763AD60B2E));
                            NativeSupport.setByteArrayRegion(v64, (int)1, 1, v216);
                            if (((int)2) >= v64.length) {
                                // goto LABEL_198;
                            }
                            if (((int)2) < 0) {
                                // goto LABEL_198;
                            }
                            v215 = (int)(SBYTE5(0xDE8208763AD60B2E));
                            NativeSupport.setByteArrayRegion(v64, (int)2, 1, v215);
                            v72 = (int)(0xDE8208763AD60B2E >>> 32);
                            v72 = SBYTE4(0xDE8208763AD60B2E);
                            if (((int)3) >= v64.length) {
                                // goto LABEL_198;
                            }
                            if (((int)3) < 0) {
                                // goto LABEL_198;
                            }
                            NativeSupport.setByteArrayRegion(v64, (int)3, 1, v72);
                            v75 = 0xDE8208763AD60B2E >> 24;
                            v75 = SBYTE3(0xDE8208763AD60B2E);
                            if (((int)4) >= v64.length) {
                                // goto LABEL_198;
                            }
                            if (((int)4) < 0) {
                                // goto LABEL_198;
                            }
                            NativeSupport.setByteArrayRegion(v64, (int)4, 1, v75);
                            v78 = 0xDE8208763AD60B2E >> 16;
                            v78 = SBYTE2(0xDE8208763AD60B2E);
                            if (((int)5) >= v64.length) {
                                // goto LABEL_198;
                            }
                            if (((int)5) < 0) {
                                // goto LABEL_198;
                            }
                            NativeSupport.setByteArrayRegion(v64, (int)5, 1, v78);
                            v81 = 0xDE8208763AD60B2E >> 8;
                            v81 = SBYTE1(0xDE8208763AD60B2E);
                            if (((int)6) >= v64.length) {
                                // goto LABEL_198;
                            }
                            if (((int)6) < 0) {
                                // goto LABEL_198;
                            }
                            NativeSupport.setByteArrayRegion(v64, (int)6, 1, v81);
                            if ((((int)7) >= v64.length) || (((int)7) < 0)) {
                                // goto LABEL_198;
                            }
                            NativeSupport.setByteArrayRegion(v64, (int)7, 1, &0xDE8208763AD60B2E);
                            if (v27 == 0) {
                                break;
                            }
                            v87 = v27.doFinal(v64);
                            if ((v27.doFinal(v64)) == 0) {
                                break;
                            }
                            v88 = v27.doFinal(v64).length;
                            if (((int)0) >= v88) {
                                // goto LABEL_198;
                            }
                            if (((int)0) < 0) {
                                // goto LABEL_198;
                            }
                            v89 = GetPrimitiveArrayCritical(v87, 0);
                            ReleasePrimitiveArrayCritical(v87, v89, 2);
                            if (((int)1) >= v87.length) {
                                // goto LABEL_198;
                            }
                            if (((int)1) < 0) {
                                // goto LABEL_198;
                            }
                            v91 = GetPrimitiveArrayCritical(v87, 0);
                            ReleasePrimitiveArrayCritical(v87, v91, 2);
                            if (((int)2) >= v87.length) {
                                // goto LABEL_198;
                            }
                            if (((int)2) < 0) {
                                // goto LABEL_198;
                            }
                            v93 = GetPrimitiveArrayCritical(v87, 0);
                            ReleasePrimitiveArrayCritical(v87, v93, 2);
                            if (((int)3) >= v87.length) {
                                // goto LABEL_198;
                            }
                            if (((int)3) < 0) {
                                // goto LABEL_198;
                            }
                            v95 = GetPrimitiveArrayCritical(v87, 0);
                            ReleasePrimitiveArrayCritical(v87, v95, 2);
                            if (((int)4) >= v87.length) {
                                // goto LABEL_198;
                            }
                            if (((int)4) < 0) {
                                // goto LABEL_198;
                            }
                            v97 = GetPrimitiveArrayCritical(v87, 0);
                            ReleasePrimitiveArrayCritical(v87, v97, 2);
                            if (((int)5) >= v87.length) {
                                // goto LABEL_198;
                            }
                            if (((int)5) < 0) {
                                // goto LABEL_198;
                            }
                            v99 = GetPrimitiveArrayCritical(v87, 0);
                            ReleasePrimitiveArrayCritical(v87, v99, 2);
                            if (((int)6) >= v87.length) {
                                // goto LABEL_198;
                            }
                            if (((int)6) < 0) {
                                // goto LABEL_198;
                            }
                            v101 = GetPrimitiveArrayCritical(v87, 0);
                            ReleasePrimitiveArrayCritical(v87, v101, 2);
                            if ((((int)7) >= v87.length) || (((int)7) < 0)) {
                                // goto LABEL_198;
                            }
                            v103 = GetPrimitiveArrayCritical(v87, 0);
                            ReleasePrimitiveArrayCritical(v87, v103, 2);
                            if ((0 - 255) <= 0xFFFFFEFF) {
                            }
                            if (((int)(NativeSupport.raw(80482, v220))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_4;
                                }
                                v105 = Object.lookup();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v107 = new Class[3];
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_4;
                                }
                                v107[0] = MethodHandles.Lookup.class;
                                if (String.class == 0) {
                                    // goto LABEL_4;
                                }
                                v107[1] = String.class;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v107[2] = MethodType.class;
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_4;
                                }
                                v114 = MethodType.methodType();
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
                                v224 = v105.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v119 = new Class[2];
                                if (Long.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (Long.TYPE == 0) {
                                    // goto LABEL_4;
                                }
                                v119[0] = Long.TYPE;
                                v119[1] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v127 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                v129 = new Object[3];
                                v129[0] = v105;
                                v129[1] = "T";
                                v129[2] = v127;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_4;
                                }
                                v220 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_4;
                                }
                                v220 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v135 = NewGlobalRef(v220);
                                v220 = sub_46EF4360ED20(env, 80482, v135);
                            }
                            v137 = new Object[2];
                            v142 = Long.valueOf();
                            v137[0] = v142;
                            v143 = Long.valueOf();
                            v137[1] = v143;
                            v147 = InternalUtil.invokeSpread();
                            if (((int)(NativeSupport.raw(80483, v220))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_4;
                                }
                                v149 = Object.lookup();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v151 = new Class[3];
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_4;
                                }
                                v151[0] = MethodHandles.Lookup.class;
                                if (String.class == 0) {
                                    // goto LABEL_4;
                                }
                                v151[1] = String.class;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v151[2] = MethodType.class;
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_4;
                                }
                                v158 = MethodType.methodType();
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
                                v224 = v149.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v163 = new Class[4];
                                if (Long.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (Long.TYPE == 0) {
                                    // goto LABEL_4;
                                }
                                v163[0] = Long.TYPE;
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                v163[1] = Object.class;
                                v163[2] = Long.TYPE;
                                v163[3] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v174 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                v176 = new Object[3];
                                v176[0] = v149;
                                v176[1] = "r";
                                v176[2] = v174;
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_4;
                                }
                                v220 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_4;
                                }
                                v220 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v180 = NewGlobalRef(v220);
                                v220 = sub_46EF4360ED20(env, 80483, v180);
                            }
                            v182 = new Object[4];
                            v187 = Long.valueOf();
                            v182[0] = v187;
                            v182[1] = v147;
                            v189 = Long.valueOf();
                            v182[2] = v189;
                            v190 = Long.valueOf();
                            v182[3] = v190;
                            v194 = InternalUtil.invokeSpread();
                            IZ.eU = v194;
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_195:
            // goto LABEL_196;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
