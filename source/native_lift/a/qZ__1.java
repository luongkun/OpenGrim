package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/qZ
public class qZ extends OB {

    static int vM; // I
    static int vI; // I
    static int vg; // I
    private static float vO; // F
    private static _E vC; // La/_E;
    public Mk vY; // La/Mk;
    public Mk vi; // La/Mk;
    public Mo vy; // La/Mo;
    public fb vS; // La/fb;
    public fL vQ; // La/fL;
    public fL vJ; // La/fL;
    private float[] v8; // [F
    private float va; // F
    private float vF; // F
    private float v2; // F
    private float vX; // F
    private Sn v0; // La/Sn;
    private float vH; // F
    private float v9; // F
    private int v1; // I
    private float vN; // F
    private float v6; // F
    private static long ab; // J
    private static long[] bb; // [J
    private static ConcurrentMap db; // Ljava/util/concurrent/ConcurrentMap;
    private static Map eb; // Ljava/util/Map;
    private static Object[] gb; // [Ljava/lang/Object;
    private static String[] ib; // [Ljava/lang/String;

    public qZ() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3f92d430  ((FFFF)V)
    // lift confidence: low
    protected void I(float arg0, float arg1, float arg2, float arg3) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x2, CallStaticBooleanMethodA x2, CallStaticFloatMethodA x2, CallStaticObjectMethodA x16, CallStaticVoidMethodA x1, CallVoidMethodA x5, ExceptionCheck x520, ExceptionClear x47, ExceptionOccurred x91, GetFloatField x8, GetObjectField x3, GetStaticIntField x4, GetStaticLongField x1, GetStaticObjectField x123, IsInstanceOf x45, NewGlobalRef x42, NewObjectArray x176, NewStringUTF x84
        return;
    }

    // native EA: 0x46ef3f94a8d0  ((La/iF;)Z)
    // lift confidence: low
    public boolean Q(iF arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x1, CallObjectMethodA x1, CallStaticObjectMethodA x8, ExceptionCheck x210, ExceptionClear x15, ExceptionOccurred x34, GetFloatField x4, GetObjectField x2, GetStaticLongField x1, GetStaticObjectField x44, IsInstanceOf x15, NewGlobalRef x17, NewObjectArray x70, NewStringUTF x34, SetFloatField x2, SetObjectArrayElement x216, SetObjectField x1, Throw x4, ThrowNew x14
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef3f955c00  ((La/iF;)V)
    // lift confidence: low
    public void X(iF arg0) {
            long v6;
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v30;
            long v31;
            long v37;
            long v38;
            long v42;
            long v46;
            long v52;
            long v53;
            long v57;
            long v60;
            long v63;
            long v65;
            long v68;
            long v71;
            long v73;
            long v80;
            long v86;
            long v89;
            long v91;
            long v97;
            long v99;
            long v105;
            long v106;
            long v111;
            long v112;
            long v114;
            long v116;
            long v123;
            long v128;
            long v134;
            long v137;
            long v139;
            long v145;
            long v147;
            long v149;
            long v152;
            long v153;
            long v157;
            long v158;
            long v164;
            long v165;
            long v169;
            long v171;
            long v173;
            long v175;
            long v182;
            long v183;
            long v186;
            long v191;
            long v192;
            long v196;
            long v197;
            long v200;
            long v202;
            long v209;
            long v214;
            long v223;
            long v225;
            long v231;
            long v234;
            long v240;
            long v241;
            long v246;
            long v248;
            long v251;
            long v252;
            long v255;
            long v257;
            long v259;
            long v265;
            long v273;
            long v279;
            long v283;
            long v285;
            long v291;
            long v293;
            long v299;
            long v304;
            long v306;
            long v312;
            long v320;
            long v326;
            long v329;
            long v331;
            long v337;
            long v342;
            long v347;
            long v348;
            long v355;
            long v357;
            long v364;
            long v372;
            long v381;
            long v383;
            long v389;
            long v393;
            long v401;
            long v402;
            long v403;
            long v404;
            long v406;
            long v408;

        v9 = qZ.ab ^ 0x3CF9723FEB32;
        if (((int)(NativeSupport.raw(21863, v401))) == 0) {
            v114 = Object.lookup();
            return;
            v116 = new Class[3];
            v116[0] = MethodHandles.Lookup.class;
            v116[1] = String.class;
            v116[2] = MethodType.class;
            v123 = MethodType.methodType();
            v406 = v114.findStatic();
            return;
            v128 = new Class[2];
            v134 = GetStaticObjectField(Long.class);
            v128[0] = v134;
            v128[1] = Long.TYPE;
            v137 = MethodType.methodType();
            v139 = new Object[3];
            v139[0] = v114;
            v139[1] = "\u00dd";
            v139[2] = v137;
            v401 = InternalUtil.invokeMethodHandle();
            v401 = InternalUtil.spreadOf();
            v145 = NewGlobalRef(v401);
            v401 = sub_46EF4360ED20(a1, 21863, v145);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (self == 0) {
        }
        return;
        if (self.v0 == 0) {
            // goto LABEL_335;
        }
        v403 = 0;
        if (Object.class == 0) {
            v147 = NativeSupport.exceptionOccurred();
            v149 = env;
            if ((NativeSupport.raw(a1, v147, Pl.class)) == 0) {
                if ((v147 instanceof Pl) == 0) {
                    // goto LABEL_205;
                }
                // label LABEL_191:
                // goto LABEL_192;
            }
            // label LABEL_155:
            if (((int)(NativeSupport.raw(21870, v401))) != 0) {
                // goto LABEL_156;
            }
            if (Object.class == 0) {
                // goto LABEL_187;
            }
            if (lookup == 0) {
                // goto LABEL_187;
            }
            v171 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_174;
            }
            // goto LABEL_187;
            v157 = env;
            if (Class.class == 0) {
                // goto LABEL_188;
            }
            v175 = NativeSupport.raw(a1, 3, Class.class, 0);
            v157 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_188;
            }
            NativeSupport.raw(a1, v175, 0, MethodHandles.Lookup.class);
            v157 = env;
            if (String.class == 0) {
                // goto LABEL_188;
            }
            NativeSupport.raw(a1, v175, 1, String.class);
            v157 = env;
            if (MethodType.class == 0) {
                // goto LABEL_188;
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
            v234 = env;
            if (self.findStatic == 0) {
                v183 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v393 = NativeSupport.raw(a1, "d");
            v171.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_187;
            }
            v240 = env;
            v241 = NativeSupport.raw(a1, 3, Class.class, 0, v393, v182, MethodHandles.Lookup.class, v401);
            v240 = env;
            NativeSupport.raw(a1, v241, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_249;
            }
            v246 = env;
            if (Long.TYPE == 0) {
                v252 = NativeSupport.raw(a1);
                // goto LABEL_296;
            }
            v248 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v241[1] = v248;
            v241[2] = Long.TYPE;
            // label LABEL_249:
            // label LABEL_296:
            if ((v252 instanceof Pl) == 0) {
                v197 = env;
                // goto LABEL_206;
            }
            // label LABEL_192:
            if (((int)(NativeSupport.raw(21887, v401))) == 0) {
                v200 = Object.lookup();
                return;
                v202 = new Class[3];
                v202[0] = MethodHandles.Lookup.class;
                v202[1] = String.class;
                v202[2] = MethodType.class;
                v209 = MethodType.methodType();
                return;
                v200.findStatic();
                return;
                v214 = new Class[3];
                v214[0] = Object.class;
                v214[1] = Long.TYPE;
                v214[2] = Long.TYPE;
                v223 = MethodType.methodType();
                v225 = new Object[3];
                v225[0] = v200;
                v225[1] = "\u00dd";
                v225[2] = v223;
                v401 = InternalUtil.invokeMethodHandle();
                v401 = InternalUtil.spreadOf();
                v231 = NewGlobalRef(v401);
                v401 = sub_46EF4360ED20(a1, 21887, v231);
            }
            v186 = new Object[3];
            v186[0] = v252;
            v191 = Long.valueOf();
            v186[1] = v191;
            v192 = Long.valueOf();
            v186[2] = v192;
            v196 = InternalUtil.invokeSpread();
            if (v196 != 0) {
                v197 = env;
                // label LABEL_206:
                NativeSupport.raw(a1);
                return;
            }
            // label LABEL_354:
            return;
            v240 = env;
            v293 = NativeSupport.raw(a1, 3, Object.class, 0, v241);
            v293[0] = v171;
            v293[1] = "\u00dd";
            v293[2] = v251;
            v401 = InternalUtil.invokeMethodHandle();
            v401 = InternalUtil.spreadOf();
            v299 = NewGlobalRef(v401);
            v401 = sub_46EF4360ED20(a1, 21870, v299);
            // label LABEL_156:
            v157 = env;
            v158 = NativeSupport.raw(a1, 3, Object.class, 0);
            v158[0] = v196;
            if (Long.class == 0) {
                // goto LABEL_187;
            }
            if (Long.class == 0) {
                // goto LABEL_187;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_187;
            }
            v164 = Long.valueOf();
            v158[1] = v164;
            if (NativeSupport.hasException()) {
                // goto LABEL_187;
            }
            v165 = Long.valueOf();
            v158[2] = v165;
            if (NativeSupport.hasException()) {
                // goto LABEL_187;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_187;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_187;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_187;
            }
            v169 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_187;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_187;
            }
            if (v169 != 0) {
                Throw();
                // label LABEL_187:
                v183 = NativeSupport.exceptionOccurred();
                // goto LABEL_189;
            }
            v255 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_187;
            v183 = NativeSupport.raw(a1);
            // label LABEL_189:
            v173 = env;
            if (Pl.class == 0) {
                // label LABEL_204:
                NativeSupport.raw(a1);
                // goto LABEL_205;
            }
            if ((NativeSupport.raw(a1, v183, Pl.class)) != 0) {
                // goto LABEL_191;
            }
            // label LABEL_205:
            v197 = env;
            // goto LABEL_206;
            // label LABEL_188:
            v183 = NativeSupport.raw(a1);
            // goto LABEL_189;
            // goto LABEL_249;
            v252 = NativeSupport.raw(a1);
            // goto LABEL_296;
            NativeSupport.exceptionOccurred();
            // label LABEL_170:
            // goto LABEL_205;
            // label LABEL_169:
            NativeSupport.raw(a1);
            // goto LABEL_170;
        }
        v403 = new Object[0x33A1AD0B345F138F];
        if (v403 == 0) {
            // goto LABEL_152;
        }
        if (Sn.class == 0) {
            // goto LABEL_152;
        }
        if (self.r == 0) {
            // goto LABEL_152;
        }
        if (v169 == 0) {
            v152 = env;
            if (NullPointerException.class == 0) {
                v153 = NativeSupport.raw(a1);
                // label LABEL_153:
                v149 = env;
                if ((NativeSupport.raw(a1, v153, Pl.class)) == 0) {
                    if ((v153 instanceof Pl) != 0) {
                        // label LABEL_179:
                        // goto LABEL_192;
                    }
                    // goto LABEL_205;
                }
                // goto LABEL_155;
                // goto LABEL_169;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_152:
            v153 = NativeSupport.exceptionOccurred();
            // goto LABEL_153;
        }
        v402 = v153.r(v403);
        if (NativeSupport.hasException()) {
            // goto LABEL_152;
        }
        if (((int)v402) != 0) {
            v404 = 0;
            if (Object.class == 0) {
                // goto LABEL_174;
            }
            v404 = new Object[(int)v404];
            if (v404 == 0) {
                // goto LABEL_174;
            }
            if (Sn.class == 0) {
                // goto LABEL_174;
            }
            if (self.h == 0) {
                // goto LABEL_174;
            }
            if (self.v0 == 0) {
                v60 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_174;
                // goto LABEL_331;
            }
            v403 = self.v0.h(v404);
            if (NativeSupport.hasException()) {
                // goto LABEL_174;
            }
            if (self == 0) {
                v60 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_331;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_174;
                }
            }
            if (qZ.class == 0) {
                // goto LABEL_174;
            }
            if (self.v1 == 0) {
                // goto LABEL_174;
            }
            self.v1 = (int)v403;
            if (NativeSupport.hasException()) {
                // goto LABEL_174;
            }
            if (((int)(NativeSupport.raw(21875, v401))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_174;
                }
                if (lookup == 0) {
                    // goto LABEL_174;
                }
                v257 = Object.lookup();
                // goto LABEL_174;
                v30 = env;
                if (Class.class == 0) {
                    // goto LABEL_332;
                }
                v259 = NativeSupport.raw(a1, 3, Class.class, 0);
                v30 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_332;
                }
                NativeSupport.raw(a1, v259, 0, MethodHandles.Lookup.class);
                v30 = env;
                if (String.class == 0) {
                    // goto LABEL_332;
                }
                NativeSupport.raw(a1, v259, 1, String.class);
                v30 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_332;
                }
                NativeSupport.raw(a1, v259, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_174;
                }
                v265 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_174;
                }
                // goto LABEL_174;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_174;
                }
                v73 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_333;
                }
                NativeSupport.raw(a1, "d");
                v257.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_174;
                }
                if (Float.class == 0) {
                    // goto LABEL_174;
                }
                v60 = env;
                if (Float.TYPE == 0) {
                    // goto LABEL_331;
                }
                v408 = NativeSupport.raw(a1, Float.class, Float.TYPE);
                v30 = env;
                if (Class.class == 0) {
                    // goto LABEL_332;
                }
                v273 = NativeSupport.raw(a1, 3, Class.class, 0);
                v30 = env;
                if (Object.class == 0) {
                    // goto LABEL_332;
                }
                NativeSupport.raw(a1, v273, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_174;
                }
                v60 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_331;
                }
                v279 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v273[1] = v279;
                v273[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_174;
                }
                v283 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_174;
                }
                v30 = env;
                if (Object.class == 0) {
                    // goto LABEL_332;
                }
                v285 = NativeSupport.raw(a1, 3, Object.class, 0, v273, v265);
                v285[0] = v257;
                v285[1] = "\u00d9";
                v285[2] = v283;
                if (InternalUtil.class == 0) {
                    // goto LABEL_174;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_174;
                }
                v401 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_174;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_174;
                }
                v401 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_174;
                }
                v291 = NewGlobalRef(v401);
                v401 = sub_46EF4360ED20(a1, 21875, v291);
            }
            v30 = env;
            if (Object.class == 0) {
                // goto LABEL_332;
            }
            v31 = NativeSupport.raw(a1, 3, Object.class, 0);
            v31[0] = arg0;
            if (Long.class == 0) {
                // goto LABEL_174;
            }
            if (Long.class == 0) {
                // goto LABEL_174;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_174;
            }
            v37 = Long.valueOf();
            v31[1] = v37;
            if (NativeSupport.hasException()) {
                // goto LABEL_174;
            }
            v38 = Long.valueOf();
            v31[2] = v38;
            if (NativeSupport.hasException()) {
                // goto LABEL_174;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_174;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_174;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_174;
            }
            v42 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_174;
            }
            if (Float.class == 0) {
                // goto LABEL_174;
            }
            if (self.floatValue == 0) {
                // goto LABEL_174;
            }
            v403 = v42.floatValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_174;
            }
            if (self == 0) {
                v60 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_331;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_174;
                }
            }
            if (qZ.class == 0) {
                // goto LABEL_174;
            }
            if (self.vN == 0) {
                // goto LABEL_174;
            }
            self.vN = arg0;
            if (NativeSupport.hasException()) {
                // goto LABEL_174;
            }
            if (((int)(NativeSupport.raw(21882, v401))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_174;
                }
                if (lookup == 0) {
                    // goto LABEL_174;
                }
                v304 = Object.lookup();
                // goto LABEL_174;
                v30 = env;
                if (Class.class == 0) {
                    // goto LABEL_332;
                }
                v306 = NativeSupport.raw(a1, 3, Class.class, 0);
                v30 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_332;
                }
                NativeSupport.raw(a1, v306, 0, MethodHandles.Lookup.class);
                v30 = env;
                if (String.class == 0) {
                    // goto LABEL_332;
                }
                NativeSupport.raw(a1, v306, 1, String.class);
                v30 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_332;
                }
                NativeSupport.raw(a1, v306, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_174;
                }
                v312 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_174;
                }
                // goto LABEL_174;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_174;
                }
                v73 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_333;
                }
                NativeSupport.raw(a1, "d");
                v406 = v304.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_174;
                }
                if (Float.class == 0) {
                    // goto LABEL_174;
                }
                v60 = env;
                if (Float.TYPE == 0) {
                    // goto LABEL_331;
                }
                NativeSupport.raw(a1, Float.class, Float.TYPE);
                v30 = env;
                if (Class.class == 0) {
                    // goto LABEL_332;
                }
                v320 = NativeSupport.raw(a1, 3, Class.class, 0);
                v30 = env;
                if (Object.class == 0) {
                    // goto LABEL_332;
                }
                NativeSupport.raw(a1, v320, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_174;
                }
                v60 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_331;
                }
                v326 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v320[1] = v326;
                v320[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_174;
                }
                v329 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_174;
                }
                v30 = env;
                if (Object.class == 0) {
                    // goto LABEL_332;
                }
                v331 = NativeSupport.raw(a1, 3, Object.class, 0, v320, v312);
                v331[0] = v304;
                v331[1] = "\u00d9";
                v331[2] = v329;
                if (InternalUtil.class == 0) {
                    // goto LABEL_174;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_174;
                }
                v401 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_174;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_174;
                }
                v401 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_174;
                }
                v337 = NewGlobalRef(v401);
                v401 = sub_46EF4360ED20(a1, 21882, v337);
            }
            v30 = env;
            if (Object.class == 0) {
                // goto LABEL_332;
            }
            v46 = NativeSupport.raw(a1, 3, Object.class, 0);
            v46[0] = arg0;
            if (Long.class == 0) {
                // goto LABEL_174;
            }
            if (Long.class == 0) {
                // goto LABEL_174;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_174;
            }
            v52 = Long.valueOf();
            v46[1] = v52;
            if (NativeSupport.hasException()) {
                // goto LABEL_174;
            }
            v53 = Long.valueOf();
            v46[2] = v53;
            if (NativeSupport.hasException()) {
                // goto LABEL_174;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_174;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_174;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_174;
            }
            v57 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_174;
            }
            if (Float.class == 0) {
                // goto LABEL_174;
            }
            if (self.floatValue == 0) {
                // goto LABEL_174;
            }
            v403 = v57.floatValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_174;
            }
            if (self == 0) {
                v60 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_331;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_174;
                }
            }
            if (qZ.class == 0) {
                // goto LABEL_174;
            }
            if (self.v6 == 0) {
                // goto LABEL_174;
            }
            self.v6 = arg0;
            if (NativeSupport.hasException()) {
                // goto LABEL_174;
            }
            if (((int)(NativeSupport.raw(21884, v401))) != 0) {
                // goto LABEL_106;
            }
            // label LABEL_174:
            v112 = NativeSupport.exceptionOccurred();
            // goto LABEL_175;
            v30 = env;
            if (Class.class == 0) {
                // goto LABEL_332;
            }
            v65 = NativeSupport.raw(a1, 3, Class.class, 0);
            v30 = env;
            // label LABEL_332:
            v112 = NativeSupport.raw(a1);
            // goto LABEL_175;
            NativeSupport.raw(a1, v65, 2, v68);
            if (methodType == 0) {
                // goto LABEL_174;
            }
            v71 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_174;
            }
            // goto LABEL_174;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_174;
            }
            v73 = env;
            NativeSupport.raw(a1, "d");
            v406 = v63.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_174;
            }
            if (Void.class == 0) {
                // goto LABEL_174;
            }
            v60 = env;
            NativeSupport.raw(a1, Void.class, Void.TYPE);
            v30 = env;
            if (Class.class == 0) {
                // goto LABEL_332;
            }
            v80 = NativeSupport.raw(a1, 3, Class.class, 0);
            v30 = env;
            if (Object.class == 0) {
                // goto LABEL_332;
            }
            NativeSupport.raw(a1, v80, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_174;
            }
            v60 = env;
            v86 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v80[1] = v86;
            v80[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_174;
            }
            v89 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_174;
            }
            v30 = env;
            v91 = NativeSupport.raw(a1, 3, Object.class, 0, v80, v71);
            v91[0] = v63;
            v91[1] = "\u00d9";
            v91[2] = v89;
            v401 = InternalUtil.invokeMethodHandle();
            v401 = InternalUtil.spreadOf();
            v97 = NewGlobalRef(v401);
            v401 = sub_46EF4360ED20(a1, 21884, v97);
            // label LABEL_106:
            v30 = env;
            v99 = NativeSupport.raw(a1, 3, Object.class, 0);
            v99[0] = self;
            v105 = Long.valueOf();
            v99[1] = v105;
            v106 = Long.valueOf();
            v99[2] = v106;
            InternalUtil.invokeSpread();
            v111 = env;
            if (NativeSupport.hasException()) {
                v112 = NativeSupport.raw(a1);
                // goto LABEL_175;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                // goto LABEL_335;
            }
            // goto LABEL_174;
            // goto LABEL_332;
            // goto LABEL_174;
            // goto LABEL_332;
            // label LABEL_331:
            v112 = NativeSupport.raw(a1);
            // goto LABEL_175;
            // label LABEL_333:
            v112 = NativeSupport.raw(a1);
            // label LABEL_175:
            v173 = env;
            if ((NativeSupport.raw(a1, v112, Pl.class)) == 0) {
                // goto LABEL_205;
            }
            // goto LABEL_179;
            // goto LABEL_204;
        }
        // label LABEL_335:
        v403 = 0;
        v403 = new Object[(int)v403];
        if (v403 == 0) {
            return;
        }
        if (self == 0) {
            // goto LABEL_354;
        }
        self.I(v403);
        if (((int)(NativeSupport.raw(21890, v401))) == 0) {
            v355 = Object.lookup();
            return;
            v357 = new Class[3];
            v357[0] = MethodHandles.Lookup.class;
            v357[1] = String.class;
            v357[2] = MethodType.class;
            v364 = MethodType.methodType();
            return;
            v355.findStatic();
            v372 = new Class[3];
            v372[0] = Object.class;
            v372[1] = Long.TYPE;
            v372[2] = Long.TYPE;
            v381 = MethodType.methodType();
            v383 = new Object[3];
            v383[0] = v355;
            v383[1] = "\u00d9";
            v383[2] = v381;
            v401 = InternalUtil.invokeMethodHandle();
            v401 = InternalUtil.spreadOf();
            v389 = NewGlobalRef(v401);
            v401 = sub_46EF4360ED20(a1, 21890, v389);
        }
        v342 = new Object[3];
        v342[0] = self.vQ;
        v347 = Long.valueOf();
        v342[1] = v347;
        v348 = Long.valueOf();
        v342[2] = v348;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3f95a660  (()V)
    // lift confidence: medium
    public void g() {
            long v7;
            long v12;
            long v17;
            long v18;
            long v25;
            long v27;
            long v34;
            long v42;
            long v51;
            long v53;
            long v59;
            long v62;

        v7 = qZ.ab ^ 0x717820783AC5;
        if (self != 0) {
            self.I(new Object[(int)0x717800000000]);
            if (((int)(NativeSupport.raw(21896, v62))) == 0) {
                v25 = Object.lookup();
                return;
                v27 = new Class[3];
                v27[0] = MethodHandles.Lookup.class;
                v27[1] = String.class;
                v27[2] = MethodType.class;
                v34 = MethodType.methodType();
                return;
                v25.findStatic();
                v42 = new Class[3];
                v42[0] = Object.class;
                v42[1] = Long.TYPE;
                v42[2] = Long.TYPE;
                v51 = MethodType.methodType();
                v53 = new Object[3];
                v53[0] = v25;
                v53[1] = "\u00d9";
                v53[2] = v51;
                v62 = InternalUtil.invokeMethodHandle();
                v62 = InternalUtil.spreadOf();
                v59 = NewGlobalRef(v62);
                v62 = sub_46EF4360ED20(env, 21896, v59);
            }
            v12 = new Object[3];
            v12[0] = self.vJ;
            v17 = Long.valueOf();
            v12[1] = v17;
            v18 = Long.valueOf();
            v12[2] = v18;
            InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef3f95b190  (([Ljava/lang/Object;)La/Sn;)
    // lift confidence: low
     Sn o(Object[] arg0) {
            byte v11;
            long v15;
            byte v18;
            int v21;
            int v24;
            long v32;
            long v39;
            long v41;
            long v43;
            long v45;
            long v47;
            long v49;
            long v53;
            long v59;
            long v61;

        if (arg0 == 0) {
            // goto LABEL_65;
        }
        if (arg0.length <= 3) {
            // label LABEL_3:
            // goto LABEL_66;
        }
        v11 = arg0[3] instanceof Long;
        if (v11 == 0) {
            // goto LABEL_69;
        }
        if (arg0[3] == 0) {
            // goto LABEL_65;
        }
        v15 = arg0[3].longValue();
        if (arg0 == 0) {
            // goto LABEL_65;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_3;
        }
        v18 = arg0[1] instanceof Float;
        if (v18 == 0) {
            // label LABEL_69:
            // label LABEL_70:
            // label LABEL_66:
            return null;
        }
        if (arg0[1] == 0) {
            // goto LABEL_65;
        }
        v21 = arg0[1].floatValue();
        if (arg0 == 0) {
            // goto LABEL_65;
        }
        if ((((int)2) >= arg0.length) || (((int)2) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[2] instanceof Float) == 0) {
            // goto LABEL_71;
        }
        if (arg0[2] == 0) {
            // goto LABEL_65;
        }
        v24 = arg0[2].floatValue();
        if (arg0 == 0) {
            // goto LABEL_65;
        }
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[0] instanceof nB) == 0) {
            // label LABEL_71:
            // goto LABEL_70;
        }
        v32 = qZ.ab ^ v15;
        return null;
        v61 = 7;
        v39 = Float.valueOf(0);
        if (0 == 0) {
            // goto LABEL_65;
        }
        0[0] = /*value unresolved*/ null;
        v41 = Float.valueOf(0);
        if (0 == 0) {
            // goto LABEL_65;
        }
        0[0] = /*value unresolved*/ null;
        v43 = Float.valueOf(v24);
        if (v24 == 0) {
            // goto LABEL_65;
        }
        v24[0] = /*value unresolved*/ null;
        v45 = Float.valueOf(v21);
        if (v21 == 0) {
            // goto LABEL_65;
        }
        v21[0] = /*value unresolved*/ null;
        v47 = Float.valueOf(v24);
        if (v24 == 0) {
            // goto LABEL_65;
        }
        v24[0] = /*value unresolved*/ null;
        v49 = Float.valueOf(v21);
        if (v21 == 0) {
            // goto LABEL_65;
        }
        v21[0] = /*value unresolved*/ null;
        v53 = Long.valueOf(v32 ^ 0x734643549F07);
        // [invalid target] v32 ^ 0x734643549F07[0] = /*value unresolved*/ null;
        if (arg0[0] == 0) {
            // label LABEL_65:
            // goto LABEL_66;
        }
        arg0[0][0] = /*value unresolved*/ null;
        v59 = self.q(arg0[0]);
        // goto LABEL_65;
    }

    // native EA: 0x46ef3f95bdd0  (([Ljava/lang/Object;)La/Sn;)
    // lift confidence: low
     Sn q(Object[] arg0) {
        // assembly fallback; JNI calls observed: AllocObject x1, CallBooleanMethodA x4, CallIntMethodA x4, CallNonvirtualVoidMethodA x1, CallStaticObjectMethodA x12, ExceptionCheck x434, ExceptionClear x52, ExceptionOccurred x123, GetArrayLength x8, GetObjectArrayElement x8, GetObjectField x1, GetStaticIntField x3, GetStaticLongField x1, GetStaticObjectField x95, IsInstanceOf x61, NewGlobalRef x39, NewObjectArray x164, NewStringUTF x78, PopLocal
        // no recoverable value in 0-byte assembly body; defaulted
        return null;
    }

    // native EA: 0x46ef3f9762c0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean L(Object[] arg0) {
            byte v8;
            long v12;
            long v19;
            long v21;
            long v26;
            long v27;
            long v31;
            long v33;
            long v38;
            long v39;
            long v43;
            long v45;
            long v50;
            long v51;
            long v55;
            long v61;
            long v62;
            long v68;
            long v69;
            long v73;
            long v75;
            long v77;
            long v83;
            long v85;
            long v92;
            long v94;
            long v100;
            long v103;
            long v105;
            long v111;
            long v113;
            long v119;
            long v120;
            long v124;
            long v131;
            long v132;
            long v139;
            long v141;
            long v148;
            long v152;
            long v160;
            long v162;
            long v168;
            long v170;
            long v172;
            long v178;
            long v183;
            long v190;
            long v193;
            long v195;
            long v199;
            long v201;
            long v203;
            long v210;
            long v218;
            long v219;
            long v225;
            long v228;
            long v229;
            long v233;
            long v235;
            long v236;
            long v237;
            long v239;
            long v241;
            long v247;
            long v248;
            long v252;
            long v254;
            long v255;
            long v257;
            long v264;
            long v271;
            long v272;
            long v277;
            long v279;
            long v282;
            long v284;
            long v290;
            long v292;
            long v294;
            long v300;
            long v306;
            long v312;
            long v315;
            long v317;
            long v323;
            long v326;
            long v331;
            long v332;
            long v336;
            long v338;
            long v340;
            long v347;
            long v352;
            long v361;
            long v363;
            long v369;
            long v371;
            long v372;
            long v375;
            long v376;
            long v382;
            long v383;
            long v387;
            long v389;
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
            long v427;
            long v429;
            long v433;
            long v435;
            long v438;
            long v443;
            long v445;
            long v447;
            long v454;
            long v459;
            long v468;
            long v470;
            long v476;
            long v478;
            long v481;
            long v484;
            long v486;
            long v493;
            long v498;
            long v507;
            long v509;
            long v515;
            long v520;
            long v521;
            long v525;
            long v535;
            long v537;
            long v539;
            long v546;
            long v547;
            Object[] v548 = new Object[4];
            long v549;
            long v551;

        if (arg0.length <= 0) {
            // goto LABEL_130;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_132:
            // goto LABEL_486;
        }
        if (arg0[0] == 0) {
            // goto LABEL_485;
        }
        v12 = arg0[0].longValue();
        if (arg0 == 0) {
            // goto LABEL_485;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // label LABEL_130:
            // goto LABEL_486;
        }
        if ((arg0[1] instanceof qM) == 0) {
            // goto LABEL_133;
        }
        v19 = qZ.ab ^ v12;
        if (((int)(NativeSupport.raw(21908, v546))) == 0) {
            v139 = Object.lookup();
            return false;
            v141 = new Class[3];
            v141[0] = MethodHandles.Lookup.class;
            v141[1] = String.class;
            v141[2] = MethodType.class;
            v148 = MethodType.methodType();
            v551 = v139.findStatic();
            return false;
            v152 = new Class[2];
            v152[0] = Long.TYPE;
            v152[1] = Long.TYPE;
            v160 = MethodType.methodType();
            v162 = new Object[3];
            v162[0] = v139;
            v162[1] = "\u00dd";
            v162[2] = v160;
            v546 = InternalUtil.invokeMethodHandle();
            v546 = InternalUtil.spreadOf();
            v168 = NewGlobalRef(v546);
            v546 = sub_46EF4360ED20(a1, 21908, v168);
        }
        v21 = new Object[2];
        v26 = Long.valueOf();
        v21[0] = v26;
        v27 = Long.valueOf();
        v21[1] = v27;
        v31 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(21909, v546))) == 0) {
            v170 = Object.lookup();
            return false;
            v172 = new Class[3];
            v172[0] = MethodHandles.Lookup.class;
            v172[1] = String.class;
            v172[2] = MethodType.class;
            v178 = MethodType.methodType();
            return false;
            v170.findStatic();
            return false;
            v183 = new Class[3];
            v183[0] = Object.class;
            v190 = GetStaticObjectField(Long.class);
            v183[1] = v190;
            v183[2] = Long.TYPE;
            v193 = MethodType.methodType();
            v195 = new Object[3];
            v195[0] = v170;
            v195[1] = "\u00a4";
            v195[2] = v193;
            v546 = InternalUtil.invokeMethodHandle();
            v546 = InternalUtil.spreadOf();
            v199 = NewGlobalRef(v546);
            v546 = sub_46EF4360ED20(a1, 21909, v199);
        }
        v33 = new Object[3];
        v33[0] = arg0[1];
        v38 = Long.valueOf();
        v33[1] = v38;
        v39 = Long.valueOf();
        v33[2] = v39;
        v43 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(21910, v546))) == 0) {
            v201 = Object.lookup();
            return false;
            v203 = new Class[3];
            v203[0] = MethodHandles.Lookup.class;
            v203[1] = String.class;
            v203[2] = MethodType.class;
            v210 = MethodType.methodType();
            v201.findStatic();
            v218 = new Class[3];
            v219 = env;
            NativeSupport.raw(a1, v218, 0, Object.class);
            v225 = GetStaticObjectField(Long.class);
            v218[1] = v225;
            v218[2] = Long.TYPE;
            v228 = MethodType.methodType();
            v229 = new Object[3];
            v229[0] = v201;
            v229[1] = "\u00d9";
            v229[2] = v228;
            v546 = InternalUtil.invokeMethodHandle();
            v546 = InternalUtil.spreadOf();
            v233 = NewGlobalRef(v546);
            v546 = sub_46EF4360ED20(a1, 21910, v233);
        }
        v45 = new Object[3];
        v45[0] = v43;
        v50 = Long.valueOf();
        v45[1] = v50;
        v51 = Long.valueOf();
        v45[2] = v51;
        v55 = InternalUtil.invokeSpread();
        if ((v55 instanceof nB) == 0) {
            // label LABEL_133:
            // goto LABEL_132;
        }
        // goto LABEL_50;
        v235 = env;
        if (NullPointerException.class == 0) {
            v236 = NativeSupport.raw(a1);
            // goto LABEL_215;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_50:
        v547 = self.v1;
        if (v31 == 0) {
            // label LABEL_110:
            // goto LABEL_111;
            v371 = env;
            if (NullPointerException.class == 0) {
                v372 = NativeSupport.raw(a1);
                // label LABEL_335:
                v239 = env;
                if (Pl.class == 0) {
                    // goto LABEL_489;
                }
                if ((NativeSupport.raw(a1, v372, Pl.class)) == 0) {
                    // goto LABEL_490;
                }
                if (((int)(NativeSupport.raw(21921, v546))) != 0) {
                    // label LABEL_338:
                    v375 = env;
                    v376 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v376[0] = v372;
                    v382 = Long.valueOf();
                    v376[1] = v382;
                    v383 = Long.valueOf();
                    v376[2] = v383;
                    v387 = InternalUtil.invokeSpread();
                    if (v387 != 0) {
                        Throw();
                    } else {
                        v435 = env;
                        if (NullPointerException.class == 0) {
                            v426 = NativeSupport.raw(a1);
                            // goto LABEL_398;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_397;
                    // goto LABEL_380;
                }
                // label LABEL_397:
                v426 = NativeSupport.exceptionOccurred();
                // goto LABEL_398;
                v375 = env;
                if (Class.class == 0) {
                    // goto LABEL_380;
                }
                v391 = NativeSupport.raw(a1, 3, Class.class, 0);
                v375 = env;
                // label LABEL_380:
                v426 = NativeSupport.raw(a1);
                // label LABEL_398:
                v239 = env;
                if (Pl.class == 0) {
                    // goto LABEL_489;
                }
                if ((NativeSupport.raw(a1, v426, Pl.class)) == 0) {
                    // goto LABEL_490;
                }
                // label LABEL_401:
                if (((int)(NativeSupport.raw(21923, v546))) == 0) {
                    v445 = Object.lookup();
                    return false;
                    v447 = new Class[3];
                    v447[0] = MethodHandles.Lookup.class;
                    v447[1] = String.class;
                    v447[2] = MethodType.class;
                    v454 = MethodType.methodType();
                    return false;
                    v445.findStatic();
                    return false;
                    v459 = new Class[3];
                    v459[0] = Object.class;
                    v459[1] = Long.TYPE;
                    v459[2] = Long.TYPE;
                    v468 = MethodType.methodType();
                    v470 = new Object[3];
                    v470[0] = v445;
                    v470[1] = "\u00dd";
                    v470[2] = v468;
                    v546 = InternalUtil.invokeMethodHandle();
                    v546 = InternalUtil.spreadOf();
                    v476 = NewGlobalRef(v546);
                    v546 = sub_46EF4360ED20(a1, 21923, v476);
                }
                v438 = new Object[3];
                v438[0] = v426;
                v443 = Long.valueOf();
                v438[1] = v443;
                // goto LABEL_478;
                NativeSupport.raw(a1, v391, 2, v394);
                if (methodType == 0) {
                    // goto LABEL_397;
                }
                v398 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_397;
                }
                // goto LABEL_397;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_397;
                }
                v400 = env;
                if (self.findStatic == 0) {
                    v426 = NativeSupport.raw(a1);
                    // goto LABEL_398;
                }
                v539 = NativeSupport.raw(a1, "d");
                v549 = v389.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_397;
                }
                v406 = env;
                v407 = NativeSupport.raw(a1, 3, Class.class, 0, v539, v398, MethodHandles.Lookup.class);
                v406 = env;
                NativeSupport.raw(a1, v407, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_378;
                }
                v412 = env;
                if (Long.TYPE == 0) {
                    v425 = NativeSupport.raw(a1);
                    // goto LABEL_438;
                }
                v414 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v407[1] = v414;
                v407[2] = Long.TYPE;
                // label LABEL_378:
                // goto LABEL_438;
                v406 = env;
                v419 = NativeSupport.raw(a1, 3, Object.class, 0, v407);
                v419[0] = v389;
                v419[1] = "\u00dd";
                v419[2] = v417;
                v546 = InternalUtil.invokeMethodHandle();
                v546 = InternalUtil.spreadOf();
                v481 = NewGlobalRef(v546);
                v546 = sub_46EF4360ED20(a1, 21921, v481);
                // goto LABEL_338;
                // goto LABEL_378;
                v425 = NativeSupport.raw(a1);
                // label LABEL_438:
                if ((v425 instanceof Pl) != 0) {
                    // goto LABEL_401;
                }
                // label LABEL_440:
                v478 = env;
                // label LABEL_491:
                NativeSupport.raw(a1, v425);
                return false;
                // label LABEL_383:
                v237 = NativeSupport.exceptionOccurred();
                // goto LABEL_490;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_111:
            if (((int)v425) != ((int)0x4B64809422F46B4A.v1)) {
                return false;
            }
            if (((v19 >= 0) && (v31 != 0)) && (v55 == 0)) {
                return false;
            }
            v131 = env;
            if (Long.valueOf == 0) {
                v427 = NativeSupport.raw(a1);
                // goto LABEL_443;
            }
            v132 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] v19 ^ 0x13D41A0A27CB[0] = /*value unresolved*/ null;
            if (v55 != 0) {
                v547 = v55.O(v19 ^ 0x13D41A0A27CB);
                return false;
            } else {
                v429 = env;
                if (NullPointerException.class == 0) {
                    v427 = NativeSupport.raw(a1);
                    // label LABEL_443:
                    v239 = env;
                    if ((NativeSupport.raw(a1, v427, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(21924, v546))) == 0) {
                            v484 = Object.lookup();
                            return false;
                            v486 = new Class[3];
                            v486[0] = MethodHandles.Lookup.class;
                            v486[1] = String.class;
                            v486[2] = MethodType.class;
                            v493 = MethodType.methodType();
                            return false;
                            v484.findStatic();
                            return false;
                            v498 = new Class[3];
                            v498[0] = Object.class;
                            v498[1] = Long.TYPE;
                            v498[2] = Long.TYPE;
                            v507 = MethodType.methodType();
                            v509 = new Object[3];
                            v509[0] = v484;
                            v509[1] = "\u00dd";
                            v509[2] = v507;
                            v546 = InternalUtil.invokeMethodHandle();
                            v546 = InternalUtil.spreadOf();
                            v515 = NewGlobalRef(v546);
                            v546 = sub_46EF4360ED20(a1, 21924, v515);
                        }
                        v438 = new Object[3];
                        v438[0] = v427;
                        v520 = Long.valueOf();
                        v438[1] = v520;
                        // label LABEL_478:
                        v521 = Long.valueOf();
                        v438[2] = v521;
                        v525 = InternalUtil.invokeSpread();
                        // goto LABEL_483;
                        return false;
                    }
                    // label LABEL_490:
                    v478 = env;
                    // goto LABEL_491;
                    // label LABEL_489:
                    NativeSupport.raw(a1);
                    // goto LABEL_490;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            v427 = NativeSupport.exceptionOccurred();
            // goto LABEL_443;
            v372 = NativeSupport.exceptionOccurred();
            // goto LABEL_335;
        }
        if (((int)v525) == 0) {
            return false;
        }
        if (((int)(NativeSupport.raw(21915, v546))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_234;
            }
            if (lookup == 0) {
                // goto LABEL_234;
            }
            v292 = Object.lookup();
            // goto LABEL_234;
            v61 = env;
            if (Class.class == 0) {
                // goto LABEL_289;
            }
            v294 = NativeSupport.raw(a1, 3, Class.class, 0);
            v61 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_289;
            }
            NativeSupport.raw(a1, v294, 0, MethodHandles.Lookup.class);
            v61 = env;
            if (String.class == 0) {
                // goto LABEL_289;
            }
            NativeSupport.raw(a1, v294, 1, String.class);
            v61 = env;
            if (MethodType.class == 0) {
                // goto LABEL_289;
            }
            NativeSupport.raw(a1, v294, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_234;
            }
            v300 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_234;
            }
            // goto LABEL_234;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_234;
            }
            v85 = env;
            if (self.findStatic == 0) {
                // goto LABEL_382;
            }
            v537 = NativeSupport.raw(a1, "d");
            v549 = v292.findStatic();
            // goto LABEL_234;
            v61 = env;
            if (Class.class == 0) {
                // goto LABEL_289;
            }
            v306 = NativeSupport.raw(a1, 3, Class.class, 0, v537, v300, MethodHandles.Lookup.class);
            v61 = env;
            if (Object.class == 0) {
                // goto LABEL_289;
            }
            NativeSupport.raw(a1, v306, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_234;
            }
            v92 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_390;
            }
            v312 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v306[1] = v312;
            v306[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_234;
            }
            v315 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_234;
            }
            v61 = env;
            if (Object.class == 0) {
                // goto LABEL_289;
            }
            v317 = NativeSupport.raw(a1, 3, Object.class, 0, v306);
            v317[0] = v292;
            v317[1] = "\u00a4";
            v317[2] = v315;
            if (InternalUtil.class == 0) {
                // goto LABEL_234;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_234;
            }
            v546 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_234;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_234;
            }
            v546 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_234;
            }
            v323 = NewGlobalRef(v546);
            v546 = sub_46EF4360ED20(a1, 21915, v323);
        }
        v61 = env;
        if (Object.class == 0) {
            // goto LABEL_289;
        }
        v62 = NativeSupport.raw(a1, 3, Object.class, 0);
        v62[0] = arg0[1];
        if (Long.class == 0) {
            // goto LABEL_234;
        }
        if (Long.class == 0) {
            // goto LABEL_234;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_234;
        }
        v68 = Long.valueOf();
        v62[1] = v68;
        if (NativeSupport.hasException()) {
            // goto LABEL_234;
        }
        v69 = Long.valueOf();
        v62[2] = v69;
        if (NativeSupport.hasException()) {
            // goto LABEL_234;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_234;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_234;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_234;
        }
        v73 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_234;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_234;
        }
        if (((int)(NativeSupport.raw(21918, v546))) != 0) {
            // goto LABEL_97;
        }
        if (Object.class == 0) {
            // goto LABEL_234;
        }
        if (lookup == 0) {
            // goto LABEL_234;
        }
        v75 = Object.lookup();
        // goto LABEL_234;
        v61 = env;
        if (Class.class == 0) {
            // goto LABEL_289;
        }
        v77 = NativeSupport.raw(a1, 3, Class.class, 0);
        v61 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_289;
        }
        NativeSupport.raw(a1, v77, 0, MethodHandles.Lookup.class);
        v61 = env;
        if (String.class == 0) {
            // goto LABEL_289;
        }
        NativeSupport.raw(a1, v77, 1, String.class);
        v61 = env;
        if (MethodType.class == 0) {
            // goto LABEL_289;
        }
        NativeSupport.raw(a1, v77, 2, MethodType.class);
        // label LABEL_234:
        v255 = NativeSupport.exceptionOccurred();
        // label LABEL_290:
        v239 = env;
        if (Pl.class == 0) {
            // goto LABEL_489;
        }
        if ((NativeSupport.raw(a1, v255, Pl.class)) == 0) {
            // goto LABEL_490;
        }
        // goto LABEL_293;
        v85 = env;
        NativeSupport.raw(a1, "d");
        v549 = v75.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_234;
        }
        if (Integer.class == 0) {
            // goto LABEL_234;
        }
        v92 = env;
        NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v61 = env;
        if (Class.class == 0) {
            // goto LABEL_289;
        }
        v94 = NativeSupport.raw(a1, 3, Class.class, 0);
        v61 = env;
        if (Object.class == 0) {
            // goto LABEL_289;
        }
        NativeSupport.raw(a1, v94, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_234;
        }
        v92 = env;
        v100 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v94[1] = v100;
        v94[2] = Long.TYPE;
        v103 = MethodType.methodType();
        v61 = env;
        if (Object.class == 0) {
            // goto LABEL_289;
        }
        v105 = NativeSupport.raw(a1, 3, Object.class, 0, v94, v83);
        v105[0] = v75;
        v105[1] = "\u00d9";
        v105[2] = v103;
        v546 = InternalUtil.invokeMethodHandle();
        v546 = InternalUtil.spreadOf();
        v111 = NewGlobalRef(v546);
        v546 = sub_46EF4360ED20(a1, 21918, v111);
        // label LABEL_97:
        v61 = env;
        v113 = NativeSupport.raw(a1, 3, Object.class, 0, v62);
        v113[0] = v255;
        v119 = Long.valueOf();
        v113[1] = v119;
        v120 = Long.valueOf();
        v113[2] = v120;
        v124 = InternalUtil.invokeSpread();
        v547 = v124.intValue();
        // goto LABEL_110;
        // goto LABEL_234;
        // label LABEL_289:
        v255 = NativeSupport.raw(a1);
        // goto LABEL_290;
        // goto LABEL_234;
        // label LABEL_390:
        v255 = NativeSupport.raw(a1);
        // goto LABEL_290;
        // label LABEL_382:
        v255 = NativeSupport.raw(a1);
        // goto LABEL_290;
        v236 = NativeSupport.exceptionOccurred();
        // label LABEL_215:
        v239 = env;
        if (Pl.class == 0) {
            // goto LABEL_489;
        }
        if ((NativeSupport.raw(a1, v236, Pl.class)) == 0) {
            // goto LABEL_490;
        }
        if (((int)(NativeSupport.raw(21912, v546))) != 0) {
            // goto LABEL_218;
        }
        if (Object.class == 0) {
            // goto LABEL_234;
        }
        if (lookup == 0) {
            // goto LABEL_234;
        }
        v254 = Object.lookup();
        // goto LABEL_234;
        v61 = env;
        if (Class.class == 0) {
            // goto LABEL_289;
        }
        v257 = NativeSupport.raw(a1, 3, Class.class, 0);
        v61 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_289;
        }
        NativeSupport.raw(a1, v257, 0, MethodHandles.Lookup.class);
        v61 = env;
        if (String.class == 0) {
            // goto LABEL_289;
        }
        NativeSupport.raw(a1, v257, 1, String.class);
        v61 = env;
        if (MethodType.class == 0) {
            // goto LABEL_289;
        }
        NativeSupport.raw(a1, v257, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_234;
        }
        v264 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_234;
        }
        // goto LABEL_234;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_234;
        }
        v85 = env;
        if (self.findStatic == 0) {
            // goto LABEL_382;
        }
        v535 = NativeSupport.raw(a1, "d");
        v254.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_234;
        }
        if (Pl.class == 0) {
            // goto LABEL_383;
        }
        v271 = env;
        if (Class.class == 0) {
            // goto LABEL_381;
        }
        v272 = NativeSupport.raw(a1, 3, Class.class, 0, v535, v264, MethodHandles.Lookup.class);
        v271 = env;
        if (Object.class == 0) {
            // goto LABEL_381;
        }
        NativeSupport.raw(a1, v272, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_260;
        }
        v277 = env;
        if (Long.TYPE == 0) {
            v290 = NativeSupport.raw(a1);
            // goto LABEL_392;
        }
        v279 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v272[1] = v279;
        v272[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_260;
        }
        v282 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_260;
        }
        v271 = env;
        if (Object.class == 0) {
            // label LABEL_381:
            v290 = NativeSupport.raw(a1);
            // goto LABEL_392;
        }
        v284 = NativeSupport.raw(a1, 3, Object.class, 0, v272);
        v284[0] = v254;
        v284[1] = "\u00dd";
        v284[2] = v282;
        v546 = InternalUtil.invokeMethodHandle();
        v546 = InternalUtil.spreadOf();
        v433 = NewGlobalRef(v546);
        v546 = sub_46EF4360ED20(a1, 21912, v433);
        // label LABEL_218:
        v61 = env;
        if (Object.class == 0) {
            // goto LABEL_289;
        }
        v241 = NativeSupport.raw(a1, 3, Object.class, 0, v45);
        v241[0] = v236;
        if (Long.class == 0) {
            // goto LABEL_234;
        }
        if (Long.class == 0) {
            // goto LABEL_234;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_234;
        }
        v247 = Long.valueOf();
        v241[1] = v247;
        if (NativeSupport.hasException()) {
            // goto LABEL_234;
        }
        v248 = Long.valueOf();
        v241[2] = v248;
        if (NativeSupport.hasException()) {
            // goto LABEL_234;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_234;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_234;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_234;
        }
        v252 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_234;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_234;
        }
        if (v252 != 0) {
            Throw();
            // goto LABEL_234;
        }
        v92 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_234;
        // goto LABEL_390;
        // label LABEL_260:
        v290 = NativeSupport.exceptionOccurred();
        // label LABEL_392:
        if ((v290 instanceof Pl) == 0) {
            // goto LABEL_440;
        }
        // label LABEL_293:
        if (((int)(NativeSupport.raw(21920, v546))) == 0) {
            v338 = Object.lookup();
            return false;
            v340 = new Class[3];
            v340[0] = MethodHandles.Lookup.class;
            v340[1] = String.class;
            v340[2] = MethodType.class;
            v347 = MethodType.methodType();
            return false;
            v338.findStatic();
            return false;
            v352 = new Class[3];
            v352[0] = Object.class;
            v352[1] = Long.TYPE;
            v352[2] = Long.TYPE;
            v361 = MethodType.methodType();
            v363 = new Object[3];
            v363[0] = v338;
            v363[1] = "\u00dd";
            v363[2] = v361;
            v546 = InternalUtil.invokeMethodHandle();
            v546 = InternalUtil.spreadOf();
            v369 = NewGlobalRef(v546);
            v546 = sub_46EF4360ED20(a1, 21920, v369);
        }
        v326 = new Object[3];
        v326[0] = v290;
        v331 = Long.valueOf();
        v326[1] = v331;
        v332 = Long.valueOf();
        v326[2] = v332;
        v336 = InternalUtil.invokeSpread();
        // label LABEL_483:
        if (v336 != 0) {
            v478 = env;
            // goto LABEL_491;
        }
        // goto LABEL_485;
    }

    // native EA: 0x46ef3f97c3a0  (([Ljava/lang/Object;)V)
    // lift confidence: high
    private void I(Object[] arg0) {
            long v9;

        self.v0 = 0;
        self.vH = arg0;
        self.v9 = arg0;
    }

    // native EA: 0x46ef3f97c600  (([Ljava/lang/Object;)I)
    // lift confidence: low
    private int o(Object[] arg0) {
            byte v11;
            double v14;
            byte v18;
            long v20;
            byte v23;
            double v25;
            long v32;
            long v37;
            long v38;
            long v39;
            long v43;
            float v62;
            float v63;
            float v64;
            float v65;
            long v67;
            long v69;
            long v72;
            long v78;
            long v81;
            long v87;
            long v90;
            long v92;
            long v98;
            double v113;
            double v115;
            float v117;
            double v118;
            long v120;
            long v122;
            long v125;
            long v127;
            long v128;
            long v135;
            long v137;
            long v143;
            long v144;
            long v149;
            long v151;
            long v154;
            long v156;
            long v162;
            double v172;
            float v175;
            float v176;
            float v177;
            float v184;
            long v196;
            long v200;
            byte v202;
            long v203;
            long v205;
            long v210;
            long v211;
            long v215;
            long v217;
            long v221;
            long v223;
            long v225;
            long v227;
            long v228;
            long v231;
            long v235;
            long v237;
            long v243;
            long v244;
            long v249;
            long v251;
            long v254;
            long v256;
            long v262;
            long v263;
            long v264;
            byte v266;
            long v267;
            long v269;
            long v274;
            long v275;
            long v279;
            long v281;
            long v283;
            long v286;
            long v288;
            long v295;
            long v300;
            long v309;
            long v311;
            long v317;
            long v319;
            long v324;
            long v325;
            long v329;
            long v334;
            long v335;
            long v338;
            long v339;
            long v340;

        if (arg0 == 0) {
            // goto LABEL_343;
        }
        if (arg0.length <= 1) {
            // label LABEL_3:
            // goto LABEL_344;
        }
        v11 = arg0[1] instanceof Float;
        if (v11 == 0) {
            // goto LABEL_58;
        }
        if (arg0[1] == 0) {
            // goto LABEL_343;
        }
        v14 = arg0[1].floatValue();
        if (arg0.length <= 2) {
            // goto LABEL_3;
        }
        v18 = arg0[2] instanceof Long;
        if (v18 == 0) {
            // goto LABEL_58;
        }
        if (arg0[2] == 0) {
            // label LABEL_343:
            // label LABEL_344:
            return 0;
        }
        v20 = arg0[2].longValue();
        if (arg0.length <= 0) {
            // goto LABEL_3;
        }
        v23 = arg0[0] instanceof Float;
        if (v23 == 0) {
            // label LABEL_58:
            // goto LABEL_344;
        }
        if (arg0[0] == 0) {
            // goto LABEL_343;
        }
        v25 = arg0[0].floatValue();
        if (((int)(NativeSupport.raw(21927, v338))) == 0) {
            v67 = Object.lookup();
            return 0;
            v69 = new Class[3];
            v72 = env;
            NativeSupport.raw(a1, v69, 0, MethodHandles.Lookup.class);
            v69[1] = String.class;
            v69[2] = MethodType.class;
            v78 = MethodType.methodType();
            v339 = v67.findStatic();
            return 0;
            v81 = new Class[2];
            v87 = GetStaticObjectField(Long.class);
            v81[0] = v87;
            v81[1] = Long.TYPE;
            v90 = MethodType.methodType();
            v92 = new Object[3];
            v92[0] = v67;
            v92[1] = "\u00dd";
            v92[2] = v90;
            v338 = InternalUtil.invokeMethodHandle();
            v338 = InternalUtil.spreadOf();
            v98 = NewGlobalRef(v338);
            v338 = sub_46EF4360ED20(a1, 21927, v98);
        }
        v32 = new Object[2];
        v37 = Long.valueOf();
        v32[0] = v37;
        v38 = v20 ^ qZ.ab;
        v39 = Long.valueOf();
        v32[1] = v39;
        v43 = InternalUtil.invokeSpread();
        v62 = v25 - self.va;
        if (v43 == 0) {
            v65 = v25 - self.va;
            // label LABEL_104:
            if (self == 0) {
            }
            if (self == 0) {
            }
            if (self == 0) {
            }
            v113 = sub_46EF4360F760(a1);
            if ((v38 > 0) && (v43 != 0)) {
                v115 = double(a1);
                if ((NativeSupport.hasException()) || (v117 = ((float)(v14 - ((float)(self.vF + ((float)(self.vX * 0.5)))))) / v113, v118 = double(a1), , NativeSupport.hasException())) {
                    v122 = env;
                    if (Pl.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_348;
                    }
                    if ((NativeSupport.raw(a1, v120, Pl.class)) == 0) {
                        v196 = env;
                        // label LABEL_210:
                        v202 = NativeSupport.raw(a1, v120, Pl.class);
                        // label LABEL_245:
                        if (v202 == 0) {
                            // goto LABEL_348;
                        }
                        if (((int)(NativeSupport.raw(21980, v338))) != 0) {
                            // goto LABEL_281;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_298;
                        }
                        if (lookup == 0) {
                            // goto LABEL_298;
                        }
                        v225 = Object.lookup();
                        // goto LABEL_298;
                        v227 = env;
                        if (Class.class == 0) {
                            // goto LABEL_292;
                        }
                        v228 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v227 = env;
                        // label LABEL_292:
                        v263 = NativeSupport.raw(a1);
                        // goto LABEL_300;
                        NativeSupport.raw(a1, v228, 2, v231);
                        if (methodType == 0) {
                            // goto LABEL_298;
                        }
                        v235 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_298;
                        }
                        // goto LABEL_298;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_298;
                        }
                        v237 = env;
                        if (self.findStatic == 0) {
                            v263 = NativeSupport.raw(a1);
                            // goto LABEL_300;
                        }
                        v335 = NativeSupport.raw(a1, "d");
                        v340 = v225.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_298;
                        }
                        v243 = env;
                        v244 = NativeSupport.raw(a1, 3, Class.class, 0, v335, v235, MethodHandles.Lookup.class);
                        v243 = env;
                        NativeSupport.raw(a1, v244, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_274;
                        }
                        v249 = env;
                        if (Long.TYPE == 0) {
                            v262 = NativeSupport.raw(a1);
                            // goto LABEL_279;
                        }
                        v251 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v244[1] = v251;
                        v244[2] = Long.TYPE;
                        // label LABEL_274:
                        v262 = NativeSupport.exceptionOccurred();
                        // label LABEL_279:
                        v266 = v262 instanceof Pl;
                        // goto LABEL_302;
                        v243 = env;
                        v256 = NativeSupport.raw(a1, 3, Object.class, 0, v244);
                        v256[0] = v225;
                        v256[1] = "\u00dd";
                        v256[2] = v254;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_274;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_274;
                        }
                        v338 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_274;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_274;
                        }
                        v338 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_274;
                        }
                        v267 = NewGlobalRef(v338);
                        v338 = sub_46EF4360ED20(a1, 21980, v267);
                        // label LABEL_281:
                        v227 = env;
                        v269 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v269[0] = v120;
                        v274 = Long.valueOf();
                        v269[1] = v274;
                        v275 = Long.valueOf();
                        v269[2] = v275;
                        v279 = InternalUtil.invokeSpread();
                        v281 = env;
                        if (NativeSupport.hasException()) {
                            v263 = NativeSupport.raw(a1);
                            // goto LABEL_300;
                        }
                        if ((NativeSupport.raw(a1)) == 0) {
                            if (v279 != 0) {
                                Throw(v279);
                            } else {
                                v283 = env;
                                if (NullPointerException.class == 0) {
                                    v263 = NativeSupport.raw(a1);
                                    // label LABEL_300:
                                    v223 = env;
                                    v266 = NativeSupport.raw(a1, v263, Pl.class);
                                    // label LABEL_302:
                                    if (v266 != 0) {
                                        if (((int)(NativeSupport.raw(21981, v338))) == 0) {
                                            v286 = Object.lookup();
                                            return 0;
                                            v288 = new Class[3];
                                            v288[0] = MethodHandles.Lookup.class;
                                            v288[1] = String.class;
                                            v288[2] = MethodType.class;
                                            v295 = MethodType.methodType();
                                            return 0;
                                            v340 = v286.findStatic();
                                            return 0;
                                            v300 = new Class[3];
                                            v300[0] = Object.class;
                                            v300[1] = Long.TYPE;
                                            v300[2] = Long.TYPE;
                                            v309 = MethodType.methodType();
                                            v311 = new Object[3];
                                            v311[0] = v286;
                                            v311[1] = "\u00dd";
                                            v311[2] = v309;
                                            v338 = InternalUtil.invokeMethodHandle();
                                            v338 = InternalUtil.spreadOf();
                                            v317 = NewGlobalRef(v338);
                                            v338 = sub_46EF4360ED20(a1, 21981, v317);
                                        }
                                        v319 = new Object[3];
                                        v319[0] = v263;
                                        v324 = Long.valueOf();
                                        v319[1] = v324;
                                        v325 = Long.valueOf();
                                        v319[2] = v325;
                                        v264 = InternalUtil.invokeSpread();
                                        if (v264 != 0) {
                                            // goto LABEL_342;
                                        }
                                        // goto LABEL_343;
                                        return 0;
                                    }
                                    // label LABEL_348:
                                    v329 = env;
                                    // goto LABEL_349;
                                    // label LABEL_347:
                                    NativeSupport.raw(a1);
                                    // goto LABEL_348;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            }
                        }
                        // label LABEL_298:
                        v263 = NativeSupport.exceptionOccurred();
                        // goto LABEL_300;
                        // goto LABEL_292;
                        v262 = NativeSupport.raw(a1);
                        // goto LABEL_279;
                        // label LABEL_276:
                        v264 = NativeSupport.exceptionOccurred();
                        // label LABEL_342:
                        v329 = env;
                        // label LABEL_349:
                        NativeSupport.raw(a1, v264);
                        return 0;
                    }
                    if (((int)(NativeSupport.raw(21952, v338))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_241;
                        }
                        if (lookup == 0) {
                            // goto LABEL_241;
                        }
                        v125 = Object.lookup();
                        // goto LABEL_241;
                        v127 = env;
                        if (Class.class == 0) {
                            // goto LABEL_230;
                        }
                        v128 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v127 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_230;
                        }
                        NativeSupport.raw(a1, v128, 0, MethodHandles.Lookup.class);
                        v127 = env;
                        if (String.class == 0) {
                            // goto LABEL_230;
                        }
                        NativeSupport.raw(a1, v128, 1, String.class);
                        v127 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_230;
                        }
                        NativeSupport.raw(a1, v128, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_241;
                        }
                        v135 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_241;
                        }
                        // goto LABEL_241;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_241;
                        }
                        v137 = env;
                        if (self.findStatic == 0) {
                            v200 = NativeSupport.raw(a1);
                            // label LABEL_243:
                            v223 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_347;
                            }
                            v202 = NativeSupport.raw(a1, v200, Pl.class);
                            // goto LABEL_245;
                        }
                        v334 = NativeSupport.raw(a1, "d");
                        v340 = v125.findStatic();
                        if (NativeSupport.hasException()) {
                            // label LABEL_241:
                            v200 = NativeSupport.exceptionOccurred();
                            // goto LABEL_243;
                        }
                        if (Pl.class == 0) {
                            // goto LABEL_276;
                        }
                        v143 = env;
                        if (Class.class == 0) {
                            // goto LABEL_208;
                        }
                        v144 = NativeSupport.raw(a1, 3, Class.class, 0, v334, v135, MethodHandles.Lookup.class, v338);
                        v143 = env;
                        if (Object.class == 0) {
                            // goto LABEL_208;
                        }
                        NativeSupport.raw(a1, v144, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_150;
                        }
                        v149 = env;
                        if (Long.TYPE == 0) {
                            v162 = NativeSupport.raw(a1);
                            // goto LABEL_209;
                        }
                        v151 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v144[1] = v151;
                        v144[2] = Long.TYPE;
                        // label LABEL_150:
                        v162 = NativeSupport.exceptionOccurred();
                        // label LABEL_209:
                        v196 = env;
                        // goto LABEL_210;
                        v143 = env;
                        if (Object.class == 0) {
                            // label LABEL_208:
                            v162 = NativeSupport.raw(a1);
                            // goto LABEL_209;
                        }
                        v156 = NativeSupport.raw(a1, 3, Object.class, 0, v144);
                        v156[0] = v125;
                        v156[1] = "\u00dd";
                        v156[2] = v154;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_150;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_150;
                        }
                        v338 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_150;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_150;
                        }
                        v338 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_150;
                        }
                        v203 = NewGlobalRef(v338);
                        v338 = sub_46EF4360ED20(a1, 21952, v203);
                    }
                    v127 = env;
                    v205 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v205[0] = v263;
                    v210 = Long.valueOf();
                    v205[1] = v210;
                    v211 = Long.valueOf();
                    v205[2] = v211;
                    v215 = InternalUtil.invokeSpread();
                    v217 = env;
                    if (NativeSupport.hasException()) {
                        v200 = NativeSupport.raw(a1);
                        // goto LABEL_243;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        if (v215 != 0) {
                            Throw(v215);
                        } else {
                            v221 = env;
                            if (NullPointerException.class == 0) {
                                v200 = NativeSupport.raw(a1);
                                // goto LABEL_243;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                    }
                    // goto LABEL_241;
                    // label LABEL_230:
                    v200 = NativeSupport.raw(a1);
                    // goto LABEL_243;
                }
                if (v115 > v118) {
                    if (v65 >= 0.0) {
        }
                    // label LABEL_236:
                    return 0;
                }
        }
            if (v65 >= 0.0) {
                if (v43 == 0) {
                    return 0;
                }
            } else {
                if (v43 == 0) {
                    return 0;
                }
            }
            // goto LABEL_236;
        }
        if (v38 > 0x430ECE6A91A657A4) {
            v63 = v25 - self.va;
            v64 = 0.0;
            // label LABEL_57:
            v65 = v63 / v64;
            // goto LABEL_104;
        }
        v64 = 0.0;
        if (v62 < 0.0) {
            // goto LABEL_352;
        }
        v175 = self.va + self.v2;
        v176 = v175 - v25;
        if (v38 < 2) {
            v63 = v175 - v25;
            // goto LABEL_57;
        }
        if (((v176 < 0.0) || (((float)(v14 - self.vF)) < 0.0)) || ((v177 = ((float)(self.vF + self.vX)) - v14) < 0.0)) {
            // label LABEL_352:
            if (self == 0) {
            }
            if (self == 0) {
            }
            if (self == 0) {
            }
            v172 = sub_46EF4360F760(a1);
            v63 = v25 - ((float)(self.va + ((float)(self.v2 * 0.5))));
            // goto LABEL_57;
        }
        if (v62 > v176) {
            v62 = v175 - v25;
        }
        if (v62 > ((float)(v14 - self.vF))) {
            v184 = v14 - self.vF;
        }
        if (v184 > v177) {
        }
    }

    // native EA: 0x46ef3f97fda0  (([Ljava/lang/Object;)I)
    // lift confidence: low
    private int g(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x1, CallIntMethodA x1, CallStaticFloatMethodA x4, CallStaticObjectMethodA x22, ExceptionCheck x407, ExceptionClear x50, ExceptionOccurred x84, GetArrayLength x9, GetFloatField x5, GetObjectArrayElement x9, GetStaticLongField x1, GetStaticObjectField x86, IsInstanceOf x59, NewGlobalRef x33, NewObjectArray x138, NewStringUTF x66, PopLocalFrame x2, SetObjectArrayElement x405, Throw
        // no recoverable value in 0-byte assembly body; defaulted
        return 0;
    }

    // native EA: 0x46ef3f9977c0  (([Ljava/lang/Object;)F)
    // lift confidence: low
    private static float H(Object[] arg0) {
            byte v7;
            byte v15;
            byte v20;
            long v29;
            long v34;
            long v35;
            long v41;
            long v43;
            long v50;
            long v55;
            long v61;
            long v64;
            long v66;
            long v72;
            Object[] v75 = new Object[2];

        if (arg0 == 0) {
            // goto LABEL_45;
        }
        if (arg0.length <= 0) {
            // label LABEL_10:
            // goto LABEL_46;
        }
        v7 = arg0[0] instanceof Float;
        if (v7 == 0) {
            // goto LABEL_49;
        }
        if (arg0[0] == 0) {
            // goto LABEL_45;
        }
        arg0[0].floatValue();
        if (arg0.length <= 2) {
            // goto LABEL_10;
        }
        v15 = arg0[2] instanceof Long;
        if (v15 == 0) {
            // goto LABEL_49;
        }
        if (arg0[2] == 0) {
            // goto LABEL_45;
        }
        arg0[2].longValue();
        if (arg0.length <= 4) {
            // goto LABEL_10;
        }
        v20 = arg0[4] instanceof Float;
        if (v20 == 0) {
            // label LABEL_49:
            // label LABEL_50:
            // label LABEL_46:
            return 0.0f;
        }
        if (arg0[4] == 0) {
            // goto LABEL_45;
        }
        arg0[4].floatValue();
        if (arg0.length <= 1) {
            // goto LABEL_10;
        }
        if ((arg0[1] instanceof Float) == 0) {
            // goto LABEL_51;
        }
        if (arg0[1] == 0) {
            // label LABEL_45:
            // goto LABEL_46;
        }
        arg0[1].floatValue();
        if (arg0.length <= 3) {
            // goto LABEL_10;
        }
        if ((arg0[3] instanceof Float) == 0) {
            // label LABEL_51:
            // goto LABEL_50;
        }
        if (arg0[3] == 0) {
            // goto LABEL_45;
        }
        arg0[3].floatValue();
        if (((int)(NativeSupport.raw(21985, stack))) == 0) {
            v41 = Object.lookup();
            return 0.0f;
            v43 = new Class[3];
            v43[0] = MethodHandles.Lookup.class;
            v43[1] = String.class;
            v43[2] = MethodType.class;
            v50 = MethodType.methodType();
            return 0.0f;
            v55 = new Class[2];
            v61 = GetStaticObjectField(Long.class);
            v55[0] = v61;
            v55[1] = Long.TYPE;
            v64 = MethodType.methodType();
            v66 = new Object[3];
            v66[0] = v41;
            v66[1] = "\u00dd";
            v66[2] = v64;
            v72 = NewGlobalRef(InternalUtil.spreadOf());
        }
        v29 = new Object[2];
        v34 = Long.valueOf();
        v29[0] = v34;
        v35 = Long.valueOf();
        v29[1] = v35;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3f998540  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void g(Object[] arg0) {
        // assembly fallback; JNI calls observed: ExceptionCheck x242, ExceptionClear x35, ExceptionOccurred x69, GetArrayLength x6, GetFloatField x12, GetObjectArrayElement x2, GetObjectField x4, GetPrimitiveArrayCritical x2, GetStaticIntField x4, GetStaticLongField x1, GetStaticObjectField x61, IsInstanceOf x29, NewGlobalRef x20, NewObjectArray x79, NewStringUTF x40, ReleasePrimitiveArrayCritical x2, SetFloatArrayRegion x2, SetObjectArrayElemen
        return;
    }

    // native EA: 0x46ef3f9a5e30  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void t(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x2, CallStaticObjectMethodA x4, ExceptionCheck x254, ExceptionClear x16, ExceptionOccurred x26, GetArrayLength x4, GetFloatField x5, GetObjectArrayElement x2, GetObjectField x2, GetPrimitiveArrayCritical x2, GetStaticIntField x1, GetStaticLongField x1, GetStaticObjectField x64, IsInstanceOf x17, NewGlobalRef x22, NewObjectArray x89, NewStringUTF x44, PopLocalFrame x1, ReleasePri
        return;
    }

    // native EA: 0x46ef3f9b4d70  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void D(Object[] arg0) {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x3, CallStaticObjectMethodA x8, ExceptionCheck x266, ExceptionClear x29, ExceptionOccurred x51, GetArrayLength x4, GetFloatField x8, GetObjectArrayElement x2, GetObjectField x2, GetPrimitiveArrayCritical x2, GetStaticIntField x1, GetStaticLongField x1, GetStaticObjectField x60, IsInstanceOf x26, NewGlobalRef x21, NewObjectArray x87, NewStringUTF x42, PopLocalFrame x1, ReleasePri
        return;
    }

    // native EA: 0x46ef3f9c4520  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean u(Object[] arg0) {
            byte v11;
            int v14;
            byte v18;
            long v21;
            byte v24;
            int v26;
            long v34;
            long v36;
            long v41;
            long v42;
            long v46;
            long v56;
            long v57;
            long v60;
            long v62;
            long v63;
            long v69;
            long v70;
            long v74;
            long v77;
            long v80;
            long v85;
            long v89;
            long v95;
            long v98;
            long v100;
            long v106;
            long v107;
            long v109;
            long v112;
            long v113;
            long v119;
            long v120;
            long v124;
            long v126;
            long v127;
            long v129;
            long v130;
            long v131;
            long v135;
            long v140;
            long v142;
            long v149;
            long v151;
            long v155;
            long v160;
            long v162;
            long v165;
            long v167;
            long v173;
            long v175;
            long v181;
            long v182;
            long v186;
            long v188;
            long v190;
            long v197;
            long v205;
            long v211;
            long v214;
            long v216;
            long v222;
            long v224;
            long v230;
            long v231;
            long v235;
            long v238;
            long v241;
            long v245;
            long v247;
            long v253;
            long v254;
            long v259;
            long v261;
            long v265;
            long v267;
            long v273;
            long v276;
            long v278;
            long v285;
            long v290;
            long v299;
            long v301;
            long v307;
            long v311;
            long v318;
            long v325;
            long v326;
            long v331;
            long v333;
            long v336;
            long v338;
            long v344;
            long v348;
            long v353;
            long v354;
            long v358;
            long v359;
            long v363;
            long v365;
            long v372;
            long v377;
            long v386;
            long v388;
            long v395;
            long v397;
            long v401;
            long v404;
            long v407;
            long v409;
            long v412;
            long v417;
            long v418;
            Object[] v419 = new Object[5];
            long v420;
            long v421;

        if (arg0 == 0) {
            // goto LABEL_333;
        }
        if (arg0.length <= 2) {
            // label LABEL_3:
            // goto LABEL_334;
        }
        v11 = arg0[2] instanceof Integer;
        if (v11 == 0) {
            // goto LABEL_76;
        }
        if (arg0[2] == 0) {
            // goto LABEL_333;
        }
        v14 = arg0[2].intValue();
        if ((((int)0) >= arg0.length) || (((int)0) < 0)) {
            // goto LABEL_3;
        }
        v18 = arg0[0] instanceof Long;
        if (v18 == 0) {
            // label LABEL_76:
            // label LABEL_77:
            // goto LABEL_334;
        }
        if (arg0[0] == 0) {
            // goto LABEL_333;
        }
        v21 = arg0[0].longValue();
        if (arg0 == 0) {
            // goto LABEL_333;
        }
        if ((((int)3) >= arg0.length) || (((int)3) < 0)) {
            // goto LABEL_3;
        }
        v24 = arg0[3] instanceof Integer;
        if (v24 == 0) {
            // goto LABEL_76;
        }
        if (arg0[3] == 0) {
            // goto LABEL_333;
        }
        v26 = arg0[3].intValue();
        if (arg0 == 0) {
            // goto LABEL_333;
        }
        if ((((int)1) >= arg0.length) || (((int)1) < 0)) {
            // goto LABEL_3;
        }
        if ((arg0[1] instanceof OB) == 0) {
            // label LABEL_78:
            // goto LABEL_77;
        }
        v34 = qZ.ab ^ v21;
        if (((int)(NativeSupport.raw(22066, v417))) == 0) {
            v421 = Object.lookup();
            return false;
            v77 = new Class[3];
            v80 = env;
            NativeSupport.raw(a1, v77, 0, MethodHandles.Lookup.class);
            v77[1] = String.class;
            v77[2] = MethodType.class;
            v85 = MethodType.methodType();
            v421 = v421.findStatic();
            return false;
            v89 = new Class[2];
            v95 = GetStaticObjectField(Long.class);
            v89[0] = v95;
            v89[1] = Long.TYPE;
            v98 = MethodType.methodType();
            v100 = new Object[3];
            v100[0] = v421;
            v100[1] = "\u00dd";
            v100[2] = v98;
            v417 = InternalUtil.invokeMethodHandle();
            v417 = InternalUtil.spreadOf();
            v106 = NewGlobalRef(v417);
            v417 = sub_46EF4360ED20(a1, 22066, v106);
        }
        v36 = new Object[2];
        v41 = Long.valueOf();
        v36[0] = v41;
        v42 = Long.valueOf();
        v36[1] = v42;
        v46 = InternalUtil.invokeSpread();
        if (v46 == 0) {
            // label LABEL_51:
            if ((arg0[1] instanceof qM) != 0) {
                if (Object.class == 0) {
                    // goto LABEL_59;
                }
                // goto LABEL_59;
                if (Integer.class == 0) {
                    // goto LABEL_59;
                }
                if (Integer.class == 0) {
                    // goto LABEL_59;
                }
                v56 = env;
                if (NativeSupport.hasException()) {
                    // label LABEL_59:
                    v57 = NativeSupport.exceptionOccurred();
                    // goto LABEL_60;
                }
                v420 = 2;
                v131 = NativeSupport.raw(a1, Integer.class, Integer.valueOf, stack+4);
                if (v14 == 0) {
                    // label LABEL_369:
                    v395 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_59;
                    v57 = NativeSupport.raw(a1);
                    // label LABEL_60:
                    v60 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_337;
                    }
                    if ((NativeSupport.raw(a1, v57, Pl.class)) == 0) {
                        // goto LABEL_338;
                    }
                    if (((int)(NativeSupport.raw(22076, v417))) != 0) {
                        // label LABEL_63:
                        v62 = env;
                        v63 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v63[0] = v57;
                        if (Long.class == 0) {
                            // goto LABEL_132;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_132;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_132;
                        }
                        v69 = Long.valueOf();
                        v63[1] = v69;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_132;
                        }
                        v70 = Long.valueOf();
                        v63[2] = v70;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_132;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_132;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_132;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_132;
                        }
                        v74 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_132;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_132;
                        }
                        if (v74 != 0) {
                            Throw();
                            // label LABEL_132:
                            v130 = NativeSupport.exceptionOccurred();
                            // goto LABEL_318;
                        }
                        v160 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_132;
                        // goto LABEL_381;
                        // label LABEL_317:
                        v130 = NativeSupport.raw(a1);
                        // goto LABEL_318;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_132;
                    }
                    if (lookup == 0) {
                        // goto LABEL_132;
                    }
                    v129 = Object.lookup();
                    // goto LABEL_132;
                    v62 = env;
                    if (Class.class == 0) {
                        // goto LABEL_317;
                    }
                    v311 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v62 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_317;
                    }
                    NativeSupport.raw(a1, v311, 0, MethodHandles.Lookup.class);
                    v62 = env;
                    if (String.class == 0) {
                        // goto LABEL_317;
                    }
                    NativeSupport.raw(a1, v311, 1, String.class);
                    v62 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_317;
                    }
                    NativeSupport.raw(a1, v311, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_132;
                    }
                    v318 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_132;
                    }
                    // goto LABEL_132;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_132;
                    }
                    v151 = env;
                    v412 = NativeSupport.raw(a1, "d");
                    v129.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_132;
                    }
                    v325 = env;
                    v326 = NativeSupport.raw(a1, 3, Class.class, 0, v412, v318, MethodHandles.Lookup.class, v417);
                    v325 = env;
                    NativeSupport.raw(a1, v326, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_316;
                    }
                    v331 = env;
                    if (Long.TYPE == 0) {
                        v344 = NativeSupport.raw(a1);
                        // label LABEL_393:
                        if ((v344 instanceof Pl) != 0) {
                            // goto LABEL_321;
                        }
                        // label LABEL_395:
                        v359 = env;
                        // goto LABEL_339;
                    }
                    v333 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v326[1] = v333;
                    v326[2] = Long.TYPE;
                    // label LABEL_316:
                    // goto LABEL_393;
                    v325 = env;
                    v338 = NativeSupport.raw(a1, 3, Object.class, 0, v326);
                    v338[0] = v129;
                    v338[1] = "\u00dd";
                    v338[2] = v336;
                    v417 = InternalUtil.invokeMethodHandle();
                    v417 = InternalUtil.spreadOf();
                    v404 = NewGlobalRef(v417);
                    v417 = sub_46EF4360ED20(a1, 22076, v404);
                    // goto LABEL_63;
                    // goto LABEL_316;
                    v344 = NativeSupport.raw(a1);
                    // goto LABEL_393;
                    // goto LABEL_379;
                    // label LABEL_372:
                    v130 = NativeSupport.raw(a1);
                    // goto LABEL_318;
                }
                v14[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_59;
                }
                if (Long.class == 0) {
                    // goto LABEL_59;
                }
                if (Long.class == 0) {
                    // goto LABEL_59;
                }
                v56 = env;
                if (NativeSupport.hasException()) {
                    // goto LABEL_59;
                }
                v135 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
                v34[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_59;
                }
                if (0x81A0DE9EC845A18E != 0) {
                    0x81A0DE9EC845A18E[0] = /*value unresolved*/ null;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_59;
                    }
                    if (qZ.class == 0) {
                        // goto LABEL_59;
                    }
                    if (self.F == 0) {
                        // goto LABEL_59;
                    }
                    if (v344 != 0) {
                        v418 = v344.F(0x81A0DE9EC845A18E);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_59;
                        }
                        if (v34 <= 0) {
                            if (v46 == 0) {
                                return false;
                            }
                            // label LABEL_384:
                            if (((int)v418) == v26) {
                                v418 = 1;
                                return false;
                            }
                            // goto LABEL_386;
                        }
                        if (v46 == 0) {
                            return false;
                        }
                        if (((int)v418) == 0) {
                            // goto LABEL_386;
                        }
                        if (((int)(NativeSupport.raw(22080, v417))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_132;
                            }
                            if (lookup == 0) {
                                // goto LABEL_132;
                            }
                            v140 = Object.lookup();
                            // goto LABEL_132;
                            v62 = env;
                            if (Class.class == 0) {
                                // goto LABEL_317;
                            }
                            v142 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v62 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_317;
                            }
                            NativeSupport.raw(a1, v142, 0, MethodHandles.Lookup.class);
                            v62 = env;
                            if (String.class == 0) {
                                // goto LABEL_317;
                            }
                            NativeSupport.raw(a1, v142, 1, String.class);
                            v62 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_317;
                            }
                            NativeSupport.raw(a1, v142, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_132;
                            }
                            v149 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_132;
                            }
                            // goto LABEL_132;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_132;
                            }
                            v151 = env;
                            if (self.findStatic == 0) {
                                // goto LABEL_372;
                            }
                            v407 = NativeSupport.raw(a1, "d");
                            v421 = v140.findStatic();
                            // goto LABEL_132;
                            v62 = env;
                            if (Class.class == 0) {
                                // goto LABEL_317;
                            }
                            v155 = NativeSupport.raw(a1, 3, Class.class, 0, v407, v149, MethodHandles.Lookup.class, v417);
                            v62 = env;
                            if (Object.class == 0) {
                                // goto LABEL_317;
                            }
                            NativeSupport.raw(a1, v155, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_132;
                            }
                            v160 = env;
                            if (Long.TYPE == 0) {
                                // goto LABEL_381;
                            }
                            v162 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v155[1] = v162;
                            v155[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_132;
                            }
                            v165 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_132;
                            }
                            v62 = env;
                            if (Object.class == 0) {
                                // goto LABEL_317;
                            }
                            v167 = NativeSupport.raw(a1, 3, Object.class, 0, v155);
                            v167[0] = v140;
                            v167[1] = "\u00a4";
                            v167[2] = v165;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_132;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_132;
                            }
                            v417 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_132;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_132;
                            }
                            v417 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_132;
                            }
                            v173 = NewGlobalRef(v417);
                            v417 = sub_46EF4360ED20(a1, 22080, v173);
                        }
                        v62 = env;
                        if (Object.class == 0) {
                            // goto LABEL_317;
                        }
                        v175 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v175[0] = arg0[1];
                        if (Long.class == 0) {
                            // goto LABEL_132;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_132;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_132;
                        }
                        v181 = Long.valueOf();
                        v175[1] = v181;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_132;
                        }
                        v182 = Long.valueOf();
                        v175[2] = v182;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_132;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_132;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_132;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_132;
                        }
                        v186 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_132;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_132;
                        }
                        if (((int)(NativeSupport.raw(22086, v417))) != 0) {
                            // goto LABEL_219;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_132;
                        }
                        if (lookup == 0) {
                            // goto LABEL_132;
                        }
                        v188 = Object.lookup();
                        // goto LABEL_132;
                        v62 = env;
                        if (Class.class == 0) {
                            // goto LABEL_317;
                        }
                        v190 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v62 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_317;
                        }
                        NativeSupport.raw(a1, v190, 0, MethodHandles.Lookup.class);
                        v62 = env;
                        if (String.class == 0) {
                            // goto LABEL_317;
                        }
                        NativeSupport.raw(a1, v190, 1, String.class);
                        v62 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_317;
                        }
                        NativeSupport.raw(a1, v190, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_132;
                        }
                        v197 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_132;
                        }
                        // goto LABEL_132;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_132;
                        }
                        v151 = env;
                        if (self.findStatic == 0) {
                            // goto LABEL_372;
                        }
                        NativeSupport.raw(a1, "d");
                        v421 = v188.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_132;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_132;
                        }
                        v160 = env;
                        NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                        v62 = env;
                        if (Class.class == 0) {
                            // goto LABEL_317;
                        }
                        v205 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v62 = env;
                        if (Object.class == 0) {
                            // goto LABEL_317;
                        }
                        NativeSupport.raw(a1, v205, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_132;
                        }
                        v160 = env;
                        v211 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v205[1] = v211;
                        v205[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_132;
                        }
                        v214 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_132;
                        }
                        v62 = env;
                        if (Object.class == 0) {
                            // goto LABEL_317;
                        }
                        v216 = NativeSupport.raw(a1, 3, Object.class, 0, v205, v197);
                        v216[0] = v188;
                        v216[1] = "\u00d9";
                        v216[2] = v214;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_132;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_132;
                        }
                        v417 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_132;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_132;
                        }
                        v417 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_132;
                        }
                        v222 = NewGlobalRef(v417);
                        v417 = sub_46EF4360ED20(a1, 22086, v222);
                        // label LABEL_219:
                        v62 = env;
                        if (Object.class == 0) {
                            // goto LABEL_317;
                        }
                        v224 = NativeSupport.raw(a1, 3, Object.class, 0, v175);
                        v224[0] = v186;
                        if (Long.class == 0) {
                            // goto LABEL_132;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_132;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_132;
                        }
                        v230 = Long.valueOf();
                        v224[1] = v230;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_132;
                        }
                        v231 = Long.valueOf();
                        v224[2] = v231;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_132;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_132;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_132;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_132;
                        }
                        v235 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_132;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_132;
                        }
                        if (self.intValue == 0) {
                            // goto LABEL_132;
                        }
                        v418 = v235.intValue();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_132;
                        }
                        // goto LABEL_384;
                        // label LABEL_381:
                        v130 = NativeSupport.raw(a1);
                        // label LABEL_318:
                        v60 = env;
                        if ((NativeSupport.raw(a1, v130, Pl.class)) != 0) {
                            // label LABEL_321:
                            if (((int)(NativeSupport.raw(22091, v417))) != 0) {
                                // goto LABEL_322;
                            }
                            v363 = Object.lookup();
                            return false;
                            v365 = new Class[3];
                            v365[0] = MethodHandles.Lookup.class;
                            v365[1] = String.class;
                            v365[2] = MethodType.class;
                            v372 = MethodType.methodType();
                            return false;
                            v363.findStatic();
                            return false;
                            v377 = new Class[3];
                            v377[0] = Object.class;
                            v377[1] = Long.TYPE;
                            v377[2] = Long.TYPE;
                            v386 = MethodType.methodType();
                            v388 = new Object[3];
                            v388[0] = v363;
                            v388[1] = "\u00dd";
                            v388[2] = v386;
                            v417 = InternalUtil.invokeMethodHandle();
                            v417 = InternalUtil.spreadOf();
                            v307 = NewGlobalRef(v417);
                            // label LABEL_368:
                            v417 = sub_46EF4360ED20(a1, 22091, v307);
                            // goto LABEL_322;
                        }
                        // label LABEL_338:
                        v359 = env;
                        // goto LABEL_339;
                        // label LABEL_337:
                        NativeSupport.raw(a1);
                        // goto LABEL_338;
                    }
                }
                // goto LABEL_369;
                v57 = NativeSupport.raw(a1);
                // goto LABEL_60;
            }
            // goto LABEL_78;
        }
        if ((v130 == 0) || ((v130 instanceof qM) == 0)) {
            // label LABEL_386:
            v418 = 0;
            return false;
        }
        // goto LABEL_51;
        v107 = NativeSupport.exceptionOccurred();
        v109 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // label LABEL_122:
            // goto LABEL_338;
        }
        if ((NativeSupport.raw(a1, v107, Pl.class)) == 0) {
            if ((v107 instanceof Pl) == 0) {
                // goto LABEL_338;
            }
            // label LABEL_262:
            // goto LABEL_263;
        }
        if (((int)(NativeSupport.raw(22067, v417))) != 0) {
            // label LABEL_108:
            v112 = env;
            v113 = NativeSupport.raw(a1, 3, Object.class, 0, v36);
            v113[0] = v107;
            v119 = Long.valueOf();
            v113[1] = v119;
            v120 = Long.valueOf();
            v113[2] = v120;
            v124 = InternalUtil.invokeSpread();
            if (v124 != 0) {
                Throw();
            } else {
                v397 = env;
                if (NullPointerException.class == 0) {
                    v127 = NativeSupport.raw(a1);
                    // goto LABEL_260;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_128;
            // goto LABEL_259;
        }
        // label LABEL_128:
        v127 = NativeSupport.exceptionOccurred();
        // label LABEL_260:
        v60 = env;
        if (Pl.class == 0) {
            // goto LABEL_337;
        }
        if ((NativeSupport.raw(a1, v127, Pl.class)) == 0) {
            // goto LABEL_338;
        }
        // goto LABEL_262;
        v112 = env;
        if (Class.class == 0) {
            // goto LABEL_259;
        }
        v238 = NativeSupport.raw(a1, 3, Class.class, 0);
        v112 = env;
        // label LABEL_259:
        v127 = NativeSupport.raw(a1);
        // goto LABEL_260;
        NativeSupport.raw(a1, v238, 2, v241);
        if (methodType == 0) {
            // goto LABEL_128;
        }
        v245 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_128;
        }
        // goto LABEL_128;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_128;
        }
        v247 = env;
        if (self.findStatic == 0) {
            v127 = NativeSupport.raw(a1);
            // goto LABEL_260;
        }
        v409 = NativeSupport.raw(a1, "d");
        v126.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_128;
        }
        if (Pl.class == 0) {
            // label LABEL_379:
            NativeSupport.exceptionOccurred();
            // goto LABEL_122;
        }
        v253 = env;
        if (Class.class == 0) {
            // goto LABEL_378;
        }
        v254 = NativeSupport.raw(a1, 3, Class.class, 0, v409, v245, MethodHandles.Lookup.class, v417);
        v253 = env;
        if (Object.class == 0) {
            // goto LABEL_378;
        }
        NativeSupport.raw(a1, v254, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_258;
        }
        v259 = env;
        if (Long.TYPE == 0) {
            v273 = NativeSupport.raw(a1);
            // goto LABEL_389;
        }
        v261 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v254[1] = v261;
        v254[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_258;
        }
        v265 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_258;
        }
        v253 = env;
        if (Object.class == 0) {
            // label LABEL_378:
            v273 = NativeSupport.raw(a1);
            // goto LABEL_389;
        }
        v267 = NativeSupport.raw(a1, 3, Object.class, 0, v254);
        v267[0] = v126;
        v267[1] = "\u00dd";
        v267[2] = v265;
        v417 = InternalUtil.invokeMethodHandle();
        v417 = InternalUtil.spreadOf();
        v401 = NewGlobalRef(v417);
        v417 = sub_46EF4360ED20(a1, 22067, v401);
        // goto LABEL_108;
        // label LABEL_258:
        v273 = NativeSupport.exceptionOccurred();
        // label LABEL_389:
        if ((v273 instanceof Pl) == 0) {
            // goto LABEL_395;
        }
        // label LABEL_263:
        if (((int)(NativeSupport.raw(22073, v417))) == 0) {
            v276 = Object.lookup();
            return false;
            v278 = new Class[3];
            v278[0] = MethodHandles.Lookup.class;
            v278[1] = String.class;
            v278[2] = MethodType.class;
            v285 = MethodType.methodType();
            return false;
            v276.findStatic();
            return false;
            v290 = new Class[3];
            v290[0] = Object.class;
            v290[1] = Long.TYPE;
            v290[2] = Long.TYPE;
            v299 = MethodType.methodType();
            v301 = new Object[3];
            v301[0] = v276;
            v301[1] = "\u00dd";
            v301[2] = v299;
            v417 = InternalUtil.invokeMethodHandle();
            v417 = InternalUtil.spreadOf();
            v307 = NewGlobalRef(v417);
            // goto LABEL_368;
        }
        // label LABEL_322:
        v348 = new Object[3];
        v348[0] = v273;
        v353 = Long.valueOf();
        v348[1] = v353;
        v354 = Long.valueOf();
        v348[2] = v354;
        v358 = InternalUtil.invokeSpread();
        if (v358 != 0) {
            v359 = env;
            // label LABEL_339:
            NativeSupport.raw(a1);
            return false;
        }
        // goto LABEL_333;
    }

    // native EA: 0x46ef3f9c8e60  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean F(Object[] arg0) {
            byte v13;
            byte v20;
            long v25;
            long v27;
            long v32;
            long v33;
            long v37;
            long v39;
            long v40;
            long v46;
            long v47;
            long v51;
            long v53;
            long v59;
            long v60;
            long v64;
            int v67;
            long v71;
            long v75;
            long v77;
            long v78;
            long v85;
            long v87;
            long v91;
            long v96;
            long v98;
            long v101;
            long v103;
            long v109;
            long v111;
            long v117;
            long v118;
            long v122;
            long v124;
            long v126;
            long v129;
            long v133;
            long v141;
            long v147;
            long v150;
            long v152;
            long v158;
            long v160;
            long v166;
            long v167;
            long v171;
            long v173;
            long v175;
            long v177;
            long v180;
            long v186;
            long v189;
            long v195;
            long v198;
            long v200;
            long v206;
            long v208;
            long v209;
            long v211;
            long v217;
            long v219;
            long v223;
            long v228;
            long v229;
            long v233;
            long v235;
            long v241;
            long v243;
            long v245;
            long v251;
            long v259;
            long v266;
            long v269;
            long v271;
            long v277;
            long v280;
            long v282;
            long v288;
            long v289;
            long v293;
            long v295;
            long v296;
            long v298;
            long v305;
            long v307;
            long v313;
            long v314;
            long v319;
            long v321;
            long v324;
            long v325;
            long v329;
            long v334;
            long v335;
            long v339;
            long v340;
            long v344;
            long v346;
            long v353;
            long v358;
            long v367;
            long v369;
            long v375;
            long v379;
            long v381;
            long v387;
            long v393;
            long v395;
            long v402;
            long v407;
            long v416;
            long v418;
            long v426;
            long v429;
            long v431;
            long v438;
            long v439;
            long v440;
            long v441;
            long v442;
            long v443;
            long v445;
            long v446;

        v440.m256i_i64[0] = arg0;
        v440.m256i_i32[2] = 0;
        if (arg0 == 0) {
            // goto LABEL_306;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_307;
        }
        v440.m256i_i64[0] = arg0[0];
        if ((arg0[0] instanceof qM) == 0) {
            // label LABEL_8:
            // goto LABEL_307;
        }
        v440.m256i_i64[0] = arg0;
        v440.m256i_i32[2] = 1;
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        v440.m256i_i64[0] = arg0[1];
        v13 = arg0[1] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_165;
        }
        if (v440.m256i_i64[0] == 0) {
            // goto LABEL_306;
        }
        v440.m256i_i64[0] = v440.m256i_i64[0].longValue();
        v440.m256i_i64[0] = arg0;
        v440.m256i_i32[2] = 2;
        if ((v440.m256i_i32[2] >= arg0.length) || (v440.m256i_i32[2] < 0)) {
            // goto LABEL_6;
        }
        v440.m256i_i64[0] = arg0[length];
        v20 = v440.m256i_i64[0] instanceof Integer;
        if (v20 == 0) {
            // label LABEL_165:
            // goto LABEL_8;
        }
        if (v440.m256i_i64[0] == 0) {
            // goto LABEL_306;
        }
        v440.m256i_i32[0] = v440.m256i_i64[0].intValue();
        v25 = qZ.ab ^ v440.m256i_i64[0];
        v440.m256i_i64[1] = 0x4E47DECFA3C6;
        v440.m256i_i64[0] = v25;
        if (((int)(NativeSupport.raw(22103, v438))) == 0) {
            v175 = Object.lookup();
            return false;
            v177 = new Class[3];
            v180 = env;
            NativeSupport.raw(a1, v177, 0, MethodHandles.Lookup.class);
            v177[1] = String.class;
            v177[2] = MethodType.class;
            v186 = MethodType.methodType();
            v443 = v175.findStatic();
            return false;
            v189 = new Class[2];
            v195 = GetStaticObjectField(Long.class);
            v189[0] = v195;
            v189[1] = Long.TYPE;
            v198 = MethodType.methodType();
            v200 = new Object[3];
            v200[0] = v175;
            v200[1] = "\u00dd";
            v200[2] = v198;
            v438 = InternalUtil.invokeMethodHandle();
            v438 = InternalUtil.spreadOf();
            v206 = NewGlobalRef(v438);
            v438 = sub_46EF4360ED20(a1, 22103, v206);
        }
        v27 = new Object[2];
        v32 = Long.valueOf();
        v27[0] = v32;
        v33 = Long.valueOf();
        v27[1] = v33;
        v37 = InternalUtil.invokeSpread();
        v440.m256i_i64[0] = 0x30343C9FE9D5B4DA;
        v440.m256i_i64[1] = v25;
        if (((int)(NativeSupport.raw(22106, v438))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_195;
            }
            if (lookup == 0) {
                // goto LABEL_195;
            }
            v208 = Object.lookup();
            // goto LABEL_195;
            v39 = env;
            if (Class.class == 0) {
                // goto LABEL_250;
            }
            v211 = NativeSupport.raw(a1, 3, Class.class, 0);
            v39 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_250;
            }
            NativeSupport.raw(a1, v211, 0, MethodHandles.Lookup.class);
            v39 = env;
            if (String.class == 0) {
                // goto LABEL_250;
            }
            NativeSupport.raw(a1, v211, 1, String.class);
            v39 = env;
            if (MethodType.class == 0) {
                // goto LABEL_250;
            }
            NativeSupport.raw(a1, v211, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_195;
            }
            v217 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_195;
            }
            // goto LABEL_195;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_195;
            }
            v219 = env;
            if (self.findStatic == 0) {
                // goto LABEL_338;
            }
            v429 = NativeSupport.raw(a1, "d");
            v208.findStatic();
            // goto LABEL_195;
            v39 = env;
            if (Class.class == 0) {
                // goto LABEL_250;
            }
            v223 = NativeSupport.raw(a1, 3, Class.class, 0, v429, v217, MethodHandles.Lookup.class, v438);
            v39 = env;
            if (Object.class == 0) {
                // goto LABEL_250;
            }
            NativeSupport.raw(a1, v223, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_195;
            }
            v228 = env;
            if (Long.TYPE == 0) {
                // label LABEL_344:
                v209 = NativeSupport.raw(a1);
                // label LABEL_251:
                v280 = env;
                if (Pl.class == 0) {
                    // goto LABEL_392;
                }
                if ((NativeSupport.raw(a1, v209, Pl.class)) == 0) {
                    // goto LABEL_393;
                }
                v440.m256i_i64[0] = 0x3034A23FADDE101A;
                v440.m256i_i64[1] = v25;
                if (((int)(NativeSupport.raw(22113, v438))) != 0) {
                    // label LABEL_254:
                    v71 = env;
                    v282 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v282[0] = v209;
                    v288 = Long.valueOf();
                    v282[1] = v288;
                    v289 = Long.valueOf();
                    v282[2] = v289;
                    v293 = InternalUtil.invokeSpread();
                    if (v293 == 0) {
                        // goto LABEL_340;
                    }
                    Throw();
                    // goto LABEL_270;
                    // goto LABEL_290;
                }
                if (Object.class == 0) {
                    // goto LABEL_270;
                }
                if (lookup == 0) {
                    // goto LABEL_270;
                }
                v295 = Object.lookup();
                // goto LABEL_270;
                v71 = env;
                if (Class.class == 0) {
                    // goto LABEL_290;
                }
                v298 = NativeSupport.raw(a1, 3, Class.class, 0);
                v71 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_290;
                }
                NativeSupport.raw(a1, v298, 0, MethodHandles.Lookup.class);
                v71 = env;
                if (String.class == 0) {
                    // goto LABEL_290;
                }
                NativeSupport.raw(a1, v298, 1, String.class);
                v71 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_290;
                }
                NativeSupport.raw(a1, v298, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_270;
                }
                v305 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_270;
                }
                // goto LABEL_270;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_270;
                }
                v307 = env;
                if (self.findStatic == 0) {
                    v296 = NativeSupport.raw(a1);
                    // goto LABEL_291;
                }
                v431 = NativeSupport.raw(a1, "d");
                v295.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_270;
                }
                if (Pl.class == 0) {
                    NativeSupport.exceptionOccurred();
                    // goto LABEL_393;
                }
                v313 = env;
                v314 = NativeSupport.raw(a1, 3, Class.class, 0, v431, v305, MethodHandles.Lookup.class);
                v313 = env;
                NativeSupport.raw(a1, v314, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_289;
                }
                v319 = env;
                if (Long.TYPE == 0) {
                    v325 = NativeSupport.raw(a1);
                    // goto LABEL_354;
                }
                v321 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v314[1] = v321;
                v314[2] = Long.TYPE;
                // label LABEL_289:
                // label LABEL_354:
                if ((v325 instanceof Pl) == 0) {
                    v340 = env;
                    // goto LABEL_394;
                }
                // goto LABEL_294;
                v313 = env;
                v381 = NativeSupport.raw(a1, 3, Object.class, 0, v314);
                v381[0] = v295;
                v381[1] = "\u00dd";
                v381[2] = v324;
                v438 = InternalUtil.invokeMethodHandle();
                v438 = InternalUtil.spreadOf();
                v387 = NewGlobalRef(v438);
                v438 = sub_46EF4360ED20(a1, 22113, v387);
                // goto LABEL_254;
                // goto LABEL_289;
                v325 = NativeSupport.raw(a1);
                // goto LABEL_354;
            }
            v229 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v223[1] = v229;
            v223[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_195;
            }
            v233 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_195;
            }
            v39 = env;
            if (Object.class == 0) {
                // goto LABEL_250;
            }
            v235 = NativeSupport.raw(a1, 3, Object.class, 0, v223);
            v235[0] = v208;
            v235[1] = "\u00a4";
            v235[2] = v233;
            if (InternalUtil.class == 0) {
                // goto LABEL_195;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_195;
            }
            v438 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_195;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_195;
            }
            v438 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_195;
            }
            v241 = NewGlobalRef(v438);
            v438 = sub_46EF4360ED20(a1, 22106, v241);
        }
        v39 = env;
        if (Object.class == 0) {
            // label LABEL_250:
            v209 = NativeSupport.raw(a1);
            // goto LABEL_251;
        }
        v40 = NativeSupport.raw(a1, 3, Object.class, 0, v27);
        v40[0] = v325;
        if (Long.class == 0) {
            // goto LABEL_195;
        }
        if (Long.class == 0) {
            // goto LABEL_195;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_195;
        }
        v46 = Long.valueOf();
        v40[1] = v46;
        if (NativeSupport.hasException()) {
            // goto LABEL_195;
        }
        v47 = Long.valueOf();
        v40[2] = v47;
        if (NativeSupport.hasException()) {
            // goto LABEL_195;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_195;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_195;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_195;
        }
        v51 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_195;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_195;
        }
        v440.m256i_i64[0] = 0x30381361E8023F31;
        v440.m256i_i64[1] = v25;
        if (((int)(NativeSupport.raw(22110, v438))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_195;
            }
            if (lookup == 0) {
                // goto LABEL_195;
            }
            v243 = Object.lookup();
            // goto LABEL_195;
            v39 = env;
            if (Class.class == 0) {
                // goto LABEL_250;
            }
            v245 = NativeSupport.raw(a1, 3, Class.class, 0);
            v39 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_250;
            }
            NativeSupport.raw(a1, v245, 0, MethodHandles.Lookup.class);
            v39 = env;
            if (String.class == 0) {
                // goto LABEL_250;
            }
            NativeSupport.raw(a1, v245, 1, String.class);
            v39 = env;
            if (MethodType.class == 0) {
                // goto LABEL_250;
            }
            NativeSupport.raw(a1, v245, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_195;
            }
            v251 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_195;
            }
            // goto LABEL_195;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_195;
            }
            v219 = env;
            NativeSupport.raw(a1, "d");
            v445 = v243.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_195;
            }
            if (Boolean.class == 0) {
                // goto LABEL_195;
            }
            v228 = env;
            v446 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v39 = env;
            if (Class.class == 0) {
                // goto LABEL_250;
            }
            v259 = NativeSupport.raw(a1, 3, Class.class, 0);
            v39 = env;
            if (Object.class == 0) {
                // goto LABEL_250;
            }
            NativeSupport.raw(a1, v259, 0, Object.class);
            v228 = env;
            v266 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v259[1] = v266;
            v259[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_195;
            }
            v269 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_195;
            }
            v39 = env;
            if (Object.class == 0) {
                // goto LABEL_250;
            }
            v271 = NativeSupport.raw(a1, 3, Object.class, 0, v259, v251);
            v271[0] = v243;
            v271[1] = "\u00d9";
            v271[2] = v269;
            if (InternalUtil.class == 0) {
                // goto LABEL_195;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_195;
            }
            v438 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_195;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_195;
            }
            v438 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_195;
            }
            v277 = NewGlobalRef(v438);
            v438 = sub_46EF4360ED20(a1, 22110, v277);
            // goto LABEL_50;
            // goto LABEL_344;
            // label LABEL_195:
            v209 = NativeSupport.exceptionOccurred();
            // goto LABEL_251;
            // goto LABEL_344;
            // label LABEL_338:
            v209 = NativeSupport.raw(a1);
            // goto LABEL_251;
        }
        // label LABEL_50:
        v39 = env;
        if (Object.class == 0) {
            // goto LABEL_250;
        }
        v53 = NativeSupport.raw(a1, 3, Object.class, 0, v40);
        v53[0] = v51;
        if (Long.class == 0) {
            // goto LABEL_195;
        }
        if (Long.class == 0) {
            // goto LABEL_195;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_195;
        }
        v59 = Long.valueOf();
        v53[1] = v59;
        if (NativeSupport.hasException()) {
            // goto LABEL_195;
        }
        v60 = Long.valueOf();
        v53[2] = v60;
        if (NativeSupport.hasException()) {
            // goto LABEL_195;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_195;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_195;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_195;
        }
        v64 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_195;
        }
        if (Boolean.class == 0) {
            // goto LABEL_195;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_195;
        }
        v439 = (int)(v64.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_195;
        }
        if (v37 == 0) {
            // label LABEL_78:
            v440.m256i_i64[2] = v25;
            if (((v25 < 2) || (v37 == 0)) || (((int)v439) != 0)) {
                return false;
            }
            v440.m256i_i64[0] = 0x303CEC605A127AB2;
            v440.m256i_i64[1] = v25;
            if (((int)(NativeSupport.raw(22121, v438))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_164;
                }
                if (lookup == 0) {
                    // goto LABEL_164;
                }
                v75 = Object.lookup();
                // goto LABEL_164;
                v77 = env;
                if (Class.class == 0) {
                    // goto LABEL_357;
                }
                v78 = NativeSupport.raw(a1, 3, Class.class, 0);
                v77 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_357;
                }
                NativeSupport.raw(a1, v78, 0, MethodHandles.Lookup.class);
                v77 = env;
                if (String.class == 0) {
                    // goto LABEL_357;
                }
                NativeSupport.raw(a1, v78, 1, String.class);
                v77 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_357;
                }
                NativeSupport.raw(a1, v78, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_164;
                }
                v85 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_164;
                }
                // goto LABEL_164;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_164;
                }
                v87 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_358;
                }
                v426 = NativeSupport.raw(a1, "d");
                v442 = v75.findStatic();
                // goto LABEL_164;
                v77 = env;
                if (Class.class == 0) {
                    // goto LABEL_357;
                }
                v91 = NativeSupport.raw(a1, 3, Class.class, 0, v426, v85, MethodHandles.Lookup.class);
                v77 = env;
                if (Object.class == 0) {
                    // goto LABEL_357;
                }
                NativeSupport.raw(a1, v91, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_164;
                }
                v96 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_359:
                    v173 = NativeSupport.raw(a1);
                    // label LABEL_360:
                    v280 = env;
                    if ((NativeSupport.raw(a1, v173, Pl.class)) != 0) {
                        v440.m256i_i64[0] = 0x3034A23FADDE101A;
                        v440.m256i_i64[1] = v25;
                        if (((int)(NativeSupport.raw(22125, v438))) == 0) {
                            v393 = Object.lookup();
                            return false;
                            v395 = new Class[3];
                            v395[0] = MethodHandles.Lookup.class;
                            v395[1] = String.class;
                            v395[2] = MethodType.class;
                            v402 = MethodType.methodType();
                            return false;
                            v393.findStatic();
                            return false;
                            v407 = new Class[3];
                            v407[0] = Object.class;
                            v407[1] = Long.TYPE;
                            v407[2] = Long.TYPE;
                            v416 = MethodType.methodType();
                            v418 = new Object[3];
                            v418[0] = v393;
                            v418[1] = "\u00dd";
                            v418[2] = v416;
                            v438 = InternalUtil.invokeMethodHandle();
                            v438 = InternalUtil.spreadOf();
                            v375 = NewGlobalRef(v438);
                            // label LABEL_391:
                            v438 = sub_46EF4360ED20(a1, 22125, v375);
                            // goto LABEL_295;
                        }
                        // goto LABEL_295;
                    }
                    // label LABEL_393:
                    v340 = env;
                    // goto LABEL_394;
                    // label LABEL_392:
                    NativeSupport.raw(a1);
                    // goto LABEL_393;
                }
                v98 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v91[1] = v98;
                v91[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_164;
                }
                v101 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_164;
                }
                v77 = env;
                if (Object.class == 0) {
                    // goto LABEL_357;
                }
                v103 = NativeSupport.raw(a1, 3, Object.class, 0, v91);
                v103[0] = v75;
                v103[1] = "\u00a4";
                v103[2] = v101;
                if (InternalUtil.class == 0) {
                    // goto LABEL_164;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_164;
                }
                v438 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_164;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_164;
                }
                v438 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_164;
                }
                v109 = NewGlobalRef(v438);
                v438 = sub_46EF4360ED20(a1, 22121, v109);
            }
            v77 = env;
            if (Object.class == 0) {
                // goto LABEL_357;
            }
            v111 = NativeSupport.raw(a1, 3, Object.class, 0);
            v111[0] = v173;
            if (Long.class == 0) {
                // goto LABEL_164;
            }
            if (Long.class == 0) {
                // goto LABEL_164;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_164;
            }
            v117 = Long.valueOf();
            v111[1] = v117;
            if (NativeSupport.hasException()) {
                // goto LABEL_164;
            }
            v118 = Long.valueOf();
            v111[2] = v118;
            if (NativeSupport.hasException()) {
                // goto LABEL_164;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_164;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_164;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_164;
            }
            v122 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_164;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_164;
            }
            v440.m256i_i64[0] = 0x30366996C32258E7;
            v440.m256i_i64[1] = v25;
            if (((int)(NativeSupport.raw(22123, v438))) != 0) {
                // goto LABEL_151;
            }
            // label LABEL_164:
            v173 = NativeSupport.exceptionOccurred();
            // goto LABEL_360;
            v77 = env;
            if (Class.class == 0) {
                // goto LABEL_357;
            }
            v126 = NativeSupport.raw(a1, 3, Class.class, 0);
            v77 = env;
            // label LABEL_357:
            v173 = NativeSupport.raw(a1);
            // goto LABEL_360;
            NativeSupport.raw(a1, v126, 2, v129);
            if (methodType == 0) {
                // goto LABEL_164;
            }
            v133 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_164;
            }
            // goto LABEL_164;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_164;
            }
            v87 = env;
            NativeSupport.raw(a1, "d");
            v442 = v124.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_164;
            }
            if (Integer.class == 0) {
                // goto LABEL_164;
            }
            v96 = env;
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v77 = env;
            if (Class.class == 0) {
                // goto LABEL_357;
            }
            v141 = NativeSupport.raw(a1, 3, Class.class, 0);
            v77 = env;
            if (Object.class == 0) {
                // goto LABEL_357;
            }
            NativeSupport.raw(a1, v141, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_164;
            }
            v96 = env;
            v147 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v141[1] = v147;
            v141[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_164;
            }
            v150 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_164;
            }
            v77 = env;
            v152 = NativeSupport.raw(a1, 3, Object.class, 0, v141, v133);
            v152[0] = v124;
            v152[1] = "\u00d9";
            v152[2] = v150;
            v438 = InternalUtil.invokeMethodHandle();
            v438 = InternalUtil.spreadOf();
            v158 = NewGlobalRef(v438);
            v438 = sub_46EF4360ED20(a1, 22123, v158);
            // label LABEL_151:
            v77 = env;
            v160 = NativeSupport.raw(a1, 3, Object.class, 0, v111);
            v160[0] = v122;
            v166 = Long.valueOf();
            v160[1] = v166;
            v167 = Long.valueOf();
            v160[2] = v167;
            v171 = InternalUtil.invokeSpread();
            v439 = v171.intValue();
            return false;
            // goto LABEL_164;
            // goto LABEL_357;
            // goto LABEL_164;
            // goto LABEL_357;
            // goto LABEL_359;
            // label LABEL_358:
            v173 = NativeSupport.raw(a1);
            // goto LABEL_360;
        }
        if (((int)v439) != 0) {
            return false;
        }
        v440.m256i_i64[0] = v25 ^ 0x4E47DECFA3C6;
        v440.m256i_i64[1] = arg0[0];
        v440.m256i_i32[4] = 2;
        if (Object.class == 0) {
            // goto LABEL_270;
        }
        v440.m256i_i64[2] = new Object[v440.m256i_u32[4]];
        if (v440.m256i_i64[2] == 0) {
            // goto LABEL_270;
        }
        *(v440.m256i_u64[2]) = *(v440.m256i_u64[1]);
        v67 = *(v440.m256i_u64[2]);
        v440.m256i_i64[1] = v440.m256i_i64[3];
        v440.m256i_i64[2] = v440.m256i_i64[3];
        v441 = 1;
        v440.m256i_i64[3] = v441;
        if (v440.m256i_i64[1] == 0) {
            // goto LABEL_340;
        }
        *((v67) + 1)[0] = /*value unresolved*/ null;
        *(v440.m256i_u64[1]) = *v440.m256i_i8;
        v440.m256i_i64[0] = v440.m256i_i64[2];
        *(v440.m256i_u64[2]) = *(v440.m256i_u64[1]);
        v440.m256i_i64[1] = v440.m256i_i64[3];
        v71 = env;
        v440.m256i_i64[2] = NativeSupport.raw(a1, Long.class, Long.valueOf, v440.m256i_u64[2]);
        v440.m256i_i32[6] = 0;
        v440.m256i_i64[2] = v440.m256i_i64[3];
        v440.m256i_i64[3] = v440.m256i_i64[2];
        v440.m256i_i64[1][0] = /*value unresolved*/ null;
        v439 = self.L(v440);
        // goto LABEL_78;
        // goto LABEL_270;
        // label LABEL_340:
        v379 = env;
        if (NullPointerException.class == 0) {
            v296 = NativeSupport.raw(a1);
            // goto LABEL_291;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_270;
        // goto LABEL_270;
        // label LABEL_290:
        v296 = NativeSupport.raw(a1);
        // goto LABEL_291;
        // label LABEL_270:
        v296 = NativeSupport.exceptionOccurred();
        // label LABEL_291:
        v280 = env;
        if (Pl.class == 0) {
            // goto LABEL_392;
        }
        if ((NativeSupport.raw(a1, v296, Pl.class)) == 0) {
            // goto LABEL_393;
        }
        // label LABEL_294:
        v440.m256i_i64[0] = 0x3034A23FADDE101A;
        v440.m256i_i64[1] = v25;
        if (((int)(NativeSupport.raw(22118, v438))) == 0) {
            v344 = Object.lookup();
            return false;
            v346 = new Class[3];
            v346[0] = MethodHandles.Lookup.class;
            v346[1] = String.class;
            v346[2] = MethodType.class;
            v353 = MethodType.methodType();
            return false;
            v344.findStatic();
            return false;
            v358 = new Class[3];
            v358[0] = Object.class;
            v358[1] = Long.TYPE;
            v358[2] = Long.TYPE;
            v367 = MethodType.methodType();
            v369 = new Object[3];
            v369[0] = v344;
            v369[1] = "\u00dd";
            v369[2] = v367;
            v438 = InternalUtil.invokeMethodHandle();
            v438 = InternalUtil.spreadOf();
            v375 = NewGlobalRef(v438);
            // goto LABEL_391;
        }
        // label LABEL_295:
        v329 = new Object[3];
        v329[0] = v296;
        v334 = Long.valueOf();
        v329[1] = v334;
        v335 = Long.valueOf();
        v329[2] = v335;
        v339 = InternalUtil.invokeSpread();
        if (v339 != 0) {
            v340 = env;
            // label LABEL_394:
            NativeSupport.raw(a1);
            return false;
        }
        // goto LABEL_306;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3f9cdcd0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3f9cdce0  (([B)Ljava/lang/String;)
    // lift confidence: low
    private static String b(byte[] arg0) {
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

    // native EA: 0x46ef3f9ce470  ((IJ)I)
    // lift confidence: low
    private static int b(int arg0, long arg1) {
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x5339;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (qZ.db == 0) {
            // goto LABEL_206;
        }
        v158 = qZ.db.get(v9);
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
        if (qZ.bb == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= qZ.bb.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(qZ.bb, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(qZ.bb, v40, 2);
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
        if (qZ.eb == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = qZ.eb.get(v158);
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
            if (((int)(NativeSupport.raw(22127, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 22127, v119);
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
            if (((int)(NativeSupport.raw(22130, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 22130, v125);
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
                        if (((int)(NativeSupport.raw(22134, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x5A0071002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 22134, v155);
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
            if (qZ.class == 0) {
                // goto LABEL_185;
            }
            if (qZ.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (qZ.eb == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, qZ.class, qZ.eb);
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
        if (qZ.db == 0) {
            // goto LABEL_206;
        }
        v158 = qZ.db.putIfAbsent(v9);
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

    // native EA: 0x46ef3f9d0750  ((IJIIJ)I)
    // lift confidence: low
    private static int b(int arg0, long arg1, int arg2, int arg3, long arg4) {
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

    // native EA: 0x46ef3f9d0850  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
    // lift confidence: low
    private static int b(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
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
        v73 = qZ.b(v73);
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

    // native EA: 0x46ef3f9d1450  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (qZ.class == 0) {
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
        if (((int)(NativeSupport.raw(22135, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 22135, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(22136, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 22136, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(22138, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 22138, v86);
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

    // native EA: 0x46ef3f9d26c0  ((JJ)I)
    // lift confidence: low
    private static int e(long arg0, long arg1) {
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
        if (qZ.class == 0) {
            // goto LABEL_138;
        }
        if (qZ.ib == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (qZ.ib == 0) {
            // goto LABEL_135;
        }
        if (v6 >= qZ.ib.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (qZ.ib[0] != 0) {
            // goto LABEL_7;
        }
        if (qZ.class == 0) {
            // goto LABEL_138;
        }
        if (qZ.gb == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (qZ.gb == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= qZ.gb.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((qZ.gb[0] != 0) && ((qZ.gb[0] instanceof String) != 0)) {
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
                    v62 = ((-3) + ((v5 >> 35) & 0x7F)) + ((((-3) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = qZ.gb[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (qZ.gb[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = qZ.gb[0].toCharArray();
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
                        if (qZ.class == 0) {
                            break;
                        }
                        if (qZ.ib == 0) {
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
                        if (qZ.ib == 0) {
                            // goto LABEL_135;
                        }
                        qZ.ib[(int)v6] = v50;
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

    // native EA: 0x46ef3f9d3580  (()V)
    // lift confidence: low
    private static void c() {
            long v38;
            long v40;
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
            long v76;
            long v78;
            long v80;
            long v82;
            long v84;
            long v86;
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
            long v173;
            long v175;
            long v177;
            long v179;
            long v181;
            long v183;
            long v185;
            long v187;
            long v189;
            long v191;
            long v193;
            long v195;
            long v197;
            long v199;
            long v201;
            long v203;
            long v205;
            long v207;
            long v209;
            long v211;
            long v213;
            long v215;
            long v217;
            long v219;
            long v221;
            long v223;
            long v225;
            long v227;
            long v229;
            long v231;
            long v233;
            long v235;
            long v237;
            long v239;
            long v241;
            long v243;
            long v245;
            long v247;
            long v249;
            long v251;
            long v253;
            long v255;
            long v257;
            long v259;
            long v261;
            long v263;
            long v264;
            long v265;
            long v266;
            long v267;
            long v268;
            long v269;
            long v270;
            long v271;
            long v272;
            long v273;
            long v274;
            long v275;
            long v276;
            long v277;
            long v278;
            long v279;
            long v280;
            long v281;
            long v282;
            long v283;
            long v284;
            long v285;
            long v286;
            long v287;
            long v288;
            long v289;
            long v290;
            long v291;
            long v292;
            long v293;
            long v294;
            long v295;
            long v296;
            long v297;
            long v298;
            long v299;
            long v300;
            long v301;
            long v302;
            long v303;
            long v304;
            long v305;
            long v306;
            long v307;
            long v308;
            long v309;
            long v310;
            long v311;
            long v312;
            long v313;
            long v314;
            long v315;
            long v316;
            long v317;
            long v318;
            long v319;
            Object[] v320 = new Object[58];
            Object[] v335 = new Object[3];
            Object[] v338 = new Object[4];
            Object[] v341 = new Object[3];
            Object[] v343 = new Object[4];
            Object[] v345 = new Object[4];
            Object[] v347 = new Object[5];
            Object[] v350 = new Object[5];
            Object[] v353 = new Object[5];
            Object[] v356 = new Object[5];
            Object[] v359 = new Object[8];
            Object[] v362 = new Object[8];
            Object[] v365 = new Object[8];
            Object[] v368 = new Object[4];
            Object[] v369 = new Object[8];
            Object[] v371 = new Object[8];
            Object[] v373 = new Object[6];
            Object[] v374 = new Object[6];
            Object[] v375 = new Object[6];
            Object[] v376 = new Object[6];
            Object[] v377 = new Object[6];
            Object[] v378 = new Object[6];
            Object[] v379 = new Object[6];
            Object[] v380 = new Object[6];
            Object[] v381 = new Object[6];
            Object[] v382 = new Object[6];
            Object[] v383 = new Object[6];
            Object[] v384 = new Object[6];
            Object[] v385 = new Object[6];
            Object[] v386 = new Object[6];
            Object[] v387 = new Object[6];
            Object[] v388 = new Object[6];
            Object[] v389 = new Object[6];
            Object[] v390 = new Object[6];
            Object[] v391 = new Object[6];
            Object[] v392 = new Object[6];
            Object[] v393 = new Object[6];
            Object[] v394 = new Object[6];
            Object[] v395 = new Object[6];
            Object[] v396 = new Object[11];
            Object[] v398 = new Object[14];
            Object[] v399 = new Object[18];
            Object[] v400 = new Object[21];

        if (((int)(NativeSupport.raw(22137, v319))) != 0) {
            if (qZ.gb != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x26005F000E0056);
            v319 = v38.intern();
            v40 = NewGlobalRef(v319);
            v319 = sub_46EF4360ED20(env, 22137, v40);
            if (qZ.gb != 0) {
                // label LABEL_7:
                qZ.gb[0] = v319;
                if (((int)(NativeSupport.raw(22139, v318))) != 0) {
                } else {
                    __rdtsc();
                    v42 = NativeSupport.newString(&0x16000900180045);
                    v318 = v42.intern();
                    v44 = NewGlobalRef(v318);
                    v318 = sub_46EF4360ED20(env, 22139, v44);
                }
                qZ.gb[1] = v318;
                if (((int)(NativeSupport.raw(22140, v317))) != 0) {
                } else {
                    __rdtsc();
                    v45 = NativeSupport.newString(&0x18007A0039000F);
                    v317 = v45.intern();
                    v47 = NewGlobalRef(v317);
                    v317 = sub_46EF4360ED20(env, 22140, v47);
                }
                qZ.gb[2] = v317;
                if (((int)(NativeSupport.raw(22141, v316))) != 0) {
                } else {
                    __rdtsc();
                    v48 = NativeSupport.newString(stack);
                    v316 = v48.intern();
                    v50 = NewGlobalRef(v316);
                    v316 = sub_46EF4360ED20(env, 22141, v50);
                }
                qZ.gb[3] = v316;
                if (((int)(NativeSupport.raw(22142, v315))) != 0) {
                } else {
                    __rdtsc();
                    v51 = NativeSupport.newString(&0x22002900520044);
                    v315 = v51.intern();
                    v53 = NewGlobalRef(v315);
                    v315 = sub_46EF4360ED20(env, 22142, v53);
                }
                qZ.gb[4] = v315;
                qZ.gb[5] = Float.TYPE;
                if (((int)(NativeSupport.raw(22143, v314))) != 0) {
                    if (qZ.ib != 0) {
                        // goto LABEL_29;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v54 = NativeSupport.newString(stack);
                    v314 = v54.intern();
                    v56 = NewGlobalRef(v314);
                    v314 = sub_46EF4360ED20(env, 22143, v56);
                    if (qZ.ib != 0) {
                        // label LABEL_29:
                        qZ.ib[5] = v314;
                        qZ.gb[6] = Void.TYPE;
                        if (((int)(NativeSupport.raw(22144, v313))) != 0) {
                            if (qZ.ib != 0) {
                                // goto LABEL_39;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v57 = NativeSupport.newString(stack);
                            v313 = v57.intern();
                            v59 = NewGlobalRef(v313);
                            v313 = sub_46EF4360ED20(env, 22144, v59);
                            if (qZ.ib != 0) {
                                // label LABEL_39:
                                qZ.ib[6] = v313;
                                if (((int)(NativeSupport.raw(22145, v312))) != 0) {
                                } else {
                                    __rdtsc();
                                    v60 = NativeSupport.newString(&0x5C005600050028);
                                    v312 = v60.intern();
                                    v62 = NewGlobalRef(v312);
                                    v312 = sub_46EF4360ED20(env, 22145, v62);
                                }
                                qZ.gb[7] = v312;
                                qZ.gb[8] = Integer.TYPE;
                                if (((int)(NativeSupport.raw(22146, v311))) != 0) {
                                    if (qZ.ib != 0) {
                                        // label LABEL_52:
                                        qZ.ib[8] = v311;
                                        if (((int)(NativeSupport.raw(22147, v310))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v66 = NativeSupport.newString(&0x630050006C0046);
                                            v310 = v66.intern();
                                            v68 = NewGlobalRef(v310);
                                            v310 = sub_46EF4360ED20(env, 22147, v68);
                                        }
                                        qZ.gb[9] = v310;
                                        if (((int)(NativeSupport.raw(22148, v309))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v69 = NativeSupport.newString(&0x7D005800240016);
                                            v309 = v69.intern();
                                            v71 = NewGlobalRef(v309);
                                            v309 = sub_46EF4360ED20(env, 22148, v71);
                                        }
                                        qZ.gb[10] = v309;
                                        if (((int)(NativeSupport.raw(22149, v308))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v72 = NativeSupport.newString(&0x3E003C003A004E);
                                            v308 = v72.intern();
                                            v74 = NewGlobalRef(v308);
                                            v308 = sub_46EF4360ED20(env, 22149, v74);
                                        }
                                        qZ.gb[11] = v308;
                                        if (((int)(NativeSupport.raw(22150, v307))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v76 = NativeSupport.newString(&0x17001E004F0049);
                                            v307 = v76.intern();
                                            v78 = NewGlobalRef(v307);
                                            v307 = sub_46EF4360ED20(env, 22150, v78);
                                        }
                                        qZ.gb[12] = v307;
                                        if (((int)(NativeSupport.raw(22151, v306))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v80 = NativeSupport.newString(stack);
                                            v306 = v80.intern();
                                            v82 = NewGlobalRef(v306);
                                            v306 = sub_46EF4360ED20(env, 22151, v82);
                                        }
                                        qZ.gb[13] = v306;
                                        if (((int)(NativeSupport.raw(22152, v305))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v84 = NativeSupport.newString(&0x3300250010004A);
                                            v305 = v84.intern();
                                            v86 = NewGlobalRef(v305);
                                            v305 = sub_46EF4360ED20(env, 22152, v86);
                                        }
                                        qZ.gb[14] = v305;
                                        qZ.gb[15] = Boolean.TYPE;
                                        if (((int)(NativeSupport.raw(22153, v304))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v95 = NativeSupport.newString(stack);
                                            v304 = v95.intern();
                                            v97 = NewGlobalRef(v304);
                                            v304 = sub_46EF4360ED20(env, 22153, v97);
                                        }
                                        if (qZ.ib != 0) {
                                            qZ.ib[15] = v304;
                                            if (((int)(NativeSupport.raw(22154, v303))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v99 = NativeSupport.newString(&0x490050005A0057);
                                                v303 = v99.intern();
                                                v101 = NewGlobalRef(v303);
                                                v303 = sub_46EF4360ED20(env, 22154, v101);
                                            }
                                            qZ.gb[16] = v303;
                                            if (((int)(NativeSupport.raw(22155, v302))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v103 = NativeSupport.newString(&0x67001D006D006D);
                                                v302 = v103.intern();
                                                v105 = NewGlobalRef(v302);
                                                v302 = sub_46EF4360ED20(env, 22155, v105);
                                            }
                                            qZ.gb[17] = v302;
                                            if (((int)(NativeSupport.raw(22156, v301))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v107 = NativeSupport.newString(stack);
                                                v301 = v107.intern();
                                                v109 = NewGlobalRef(v301);
                                                v301 = sub_46EF4360ED20(env, 22156, v109);
                                            }
                                            qZ.gb[18] = v301;
                                            if (((int)(NativeSupport.raw(22157, v300))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v111 = NativeSupport.newString(&0x66007400620039);
                                                v300 = v111.intern();
                                                v113 = NewGlobalRef(v300);
                                                v300 = sub_46EF4360ED20(env, 22157, v113);
                                            }
                                            qZ.gb[19] = v300;
                                            if (((int)(NativeSupport.raw(22158, v299))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v115 = NativeSupport.newString(&0x56006D00370006);
                                                v299 = v115.intern();
                                                v117 = NewGlobalRef(v299);
                                                v299 = sub_46EF4360ED20(env, 22158, v117);
                                            }
                                            qZ.gb[20] = v299;
                                            if (((int)(NativeSupport.raw(22159, v298))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v119 = NativeSupport.newString(stack);
                                                v298 = v119.intern();
                                                v121 = NewGlobalRef(v298);
                                                v298 = sub_46EF4360ED20(env, 22159, v121);
                                            }
                                            qZ.gb[21] = v298;
                                            if (((int)(NativeSupport.raw(22160, v297))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v123 = NativeSupport.newString(stack);
                                                v297 = v123.intern();
                                                v125 = NewGlobalRef(v297);
                                                v297 = sub_46EF4360ED20(env, 22160, v125);
                                            }
                                            qZ.gb[22] = v297;
                                            if (((int)(NativeSupport.raw(22161, v296))) != 0) {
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
                                                v127 = NativeSupport.newString(stack);
                                                v296 = v127.intern();
                                                v129 = NewGlobalRef(v296);
                                                v296 = sub_46EF4360ED20(env, 22161, v129);
                                            }
                                            qZ.gb[23] = v296;
                                            if (((int)(NativeSupport.raw(22164, v295))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v131 = NativeSupport.newString(stack);
                                                v295 = v131.intern();
                                                v133 = NewGlobalRef(v295);
                                                v295 = sub_46EF4360ED20(env, 22164, v133);
                                            }
                                            qZ.gb[24] = v295;
                                            if (((int)(NativeSupport.raw(22167, v294))) != 0) {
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
                                                v135 = NativeSupport.newString(stack);
                                                v294 = v135.intern();
                                                v137 = NewGlobalRef(v294);
                                                v294 = sub_46EF4360ED20(env, 22167, v137);
                                            }
                                            qZ.gb[25] = v294;
                                            if (((int)(NativeSupport.raw(22169, v293))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v139 = NativeSupport.newString(stack);
                                                v293 = v139.intern();
                                                v141 = NewGlobalRef(v293);
                                                v293 = sub_46EF4360ED20(env, 22169, v141);
                                            }
                                            qZ.gb[26] = v293;
                                            if (((int)(NativeSupport.raw(22170, v292))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v143 = NativeSupport.newString(stack);
                                                v292 = v143.intern();
                                                v145 = NewGlobalRef(v292);
                                                v292 = sub_46EF4360ED20(env, 22170, v145);
                                            }
                                            qZ.gb[27] = v292;
                                            if (((int)(NativeSupport.raw(22171, v291))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v147 = NativeSupport.newString(stack);
                                                v291 = v147.intern();
                                                v149 = NewGlobalRef(v291);
                                                v291 = sub_46EF4360ED20(env, 22171, v149);
                                            }
                                            qZ.gb[28] = v291;
                                            if (((int)(NativeSupport.raw(22173, v290))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v151 = NativeSupport.newString(stack);
                                                v290 = v151.intern();
                                                v153 = NewGlobalRef(v290);
                                                v290 = sub_46EF4360ED20(env, 22173, v153);
                                            }
                                            qZ.gb[29] = v290;
                                            if (((int)(NativeSupport.raw(22174, v289))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v155 = NativeSupport.newString(stack);
                                                v289 = v155.intern();
                                                v157 = NewGlobalRef(v289);
                                                v289 = sub_46EF4360ED20(env, 22174, v157);
                                            }
                                            qZ.gb[30] = v289;
                                            if (((int)(NativeSupport.raw(22175, v288))) != 0) {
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
                                                v159 = NativeSupport.newString(stack);
                                                v288 = v159.intern();
                                                v161 = NewGlobalRef(v288);
                                                v288 = sub_46EF4360ED20(env, 22175, v161);
                                            }
                                            qZ.gb[31] = v288;
                                            if (((int)(NativeSupport.raw(22176, v287))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v163 = NativeSupport.newString(stack);
                                                v287 = v163.intern();
                                                v165 = NewGlobalRef(v287);
                                                v287 = sub_46EF4360ED20(env, 22176, v165);
                                            }
                                            qZ.gb[32] = v287;
                                            if (((int)(NativeSupport.raw(22177, v286))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v167 = NativeSupport.newString(stack);
                                                v286 = v167.intern();
                                                v169 = NewGlobalRef(v286);
                                                v286 = sub_46EF4360ED20(env, 22177, v169);
                                            }
                                            qZ.gb[33] = v286;
                                            if (((int)(NativeSupport.raw(22179, v285))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v171 = NativeSupport.newString(stack);
                                                v285 = v171.intern();
                                                v173 = NewGlobalRef(v285);
                                                v285 = sub_46EF4360ED20(env, 22179, v173);
                                            }
                                            qZ.gb[34] = v285;
                                            if (((int)(NativeSupport.raw(22182, v284))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v175 = NativeSupport.newString(stack);
                                                v284 = v175.intern();
                                                v177 = NewGlobalRef(v284);
                                                v284 = sub_46EF4360ED20(env, 22182, v177);
                                            }
                                            qZ.gb[35] = v284;
                                            if (((int)(NativeSupport.raw(22183, v283))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v179 = NativeSupport.newString(stack);
                                                v283 = v179.intern();
                                                v181 = NewGlobalRef(v283);
                                                v283 = sub_46EF4360ED20(env, 22183, v181);
                                            }
                                            qZ.gb[36] = v283;
                                            if (((int)(NativeSupport.raw(22184, v282))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v183 = NativeSupport.newString(stack);
                                                v282 = v183.intern();
                                                v185 = NewGlobalRef(v282);
                                                v282 = sub_46EF4360ED20(env, 22184, v185);
                                            }
                                            qZ.gb[37] = v282;
                                            if (((int)(NativeSupport.raw(22185, v281))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v187 = NativeSupport.newString(stack);
                                                v281 = v187.intern();
                                                v189 = NewGlobalRef(v281);
                                                v281 = sub_46EF4360ED20(env, 22185, v189);
                                            }
                                            qZ.gb[38] = v281;
                                            if (((int)(NativeSupport.raw(22186, v280))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v191 = NativeSupport.newString(stack);
                                                v280 = v191.intern();
                                                v193 = NewGlobalRef(v280);
                                                v280 = sub_46EF4360ED20(env, 22186, v193);
                                            }
                                            qZ.gb[39] = v280;
                                            if (((int)(NativeSupport.raw(22187, v279))) != 0) {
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
                                                v195 = NativeSupport.newString(stack);
                                                v279 = v195.intern();
                                                v197 = NewGlobalRef(v279);
                                                v279 = sub_46EF4360ED20(env, 22187, v197);
                                            }
                                            qZ.gb[40] = v279;
                                            if (((int)(NativeSupport.raw(22189, v278))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v199 = NativeSupport.newString(stack);
                                                v278 = v199.intern();
                                                v201 = NewGlobalRef(v278);
                                                v278 = sub_46EF4360ED20(env, 22189, v201);
                                            }
                                            qZ.gb[41] = v278;
                                            if (((int)(NativeSupport.raw(22191, v277))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v203 = NativeSupport.newString(stack);
                                                v277 = v203.intern();
                                                v205 = NewGlobalRef(v277);
                                                v277 = sub_46EF4360ED20(env, 22191, v205);
                                            }
                                            qZ.gb[42] = v277;
                                            if (((int)(NativeSupport.raw(22193, v276))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v207 = NativeSupport.newString(stack);
                                                v276 = v207.intern();
                                                v209 = NewGlobalRef(v276);
                                                v276 = sub_46EF4360ED20(env, 22193, v209);
                                            }
                                            qZ.gb[43] = v276;
                                            if (((int)(NativeSupport.raw(22194, v275))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v211 = NativeSupport.newString(stack);
                                                v275 = v211.intern();
                                                v213 = NewGlobalRef(v275);
                                                v275 = sub_46EF4360ED20(env, 22194, v213);
                                            }
                                            qZ.gb[44] = v275;
                                            if (((int)(NativeSupport.raw(22197, v274))) != 0) {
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
                                                v215 = NativeSupport.newString(stack);
                                                v274 = v215.intern();
                                                v217 = NewGlobalRef(v274);
                                                v274 = sub_46EF4360ED20(env, 22197, v217);
                                            }
                                            qZ.gb[45] = v274;
                                            if (((int)(NativeSupport.raw(22199, v273))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v219 = NativeSupport.newString(stack);
                                                v273 = v219.intern();
                                                v221 = NewGlobalRef(v273);
                                                v273 = sub_46EF4360ED20(env, 22199, v221);
                                            }
                                            qZ.gb[46] = v273;
                                            if (((int)(NativeSupport.raw(22201, v272))) != 0) {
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
                                                v223 = NativeSupport.newString(stack);
                                                v272 = v223.intern();
                                                v225 = NewGlobalRef(v272);
                                                v272 = sub_46EF4360ED20(env, 22201, v225);
                                            }
                                            qZ.gb[47] = v272;
                                            if (((int)(NativeSupport.raw(22204, v271))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v227 = NativeSupport.newString(stack);
                                                v271 = v227.intern();
                                                v229 = NewGlobalRef(v271);
                                                v271 = sub_46EF4360ED20(env, 22204, v229);
                                            }
                                            qZ.gb[48] = v271;
                                            if (((int)(NativeSupport.raw(22206, v270))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v231 = NativeSupport.newString(stack);
                                                v270 = v231.intern();
                                                v233 = NewGlobalRef(v270);
                                                v270 = sub_46EF4360ED20(env, 22206, v233);
                                            }
                                            qZ.gb[49] = v270;
                                            if (((int)(NativeSupport.raw(22207, v269))) != 0) {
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
                                                v235 = NativeSupport.newString(stack);
                                                v269 = v235.intern();
                                                v237 = NewGlobalRef(v269);
                                                v269 = sub_46EF4360ED20(env, 22207, v237);
                                            }
                                            qZ.gb[50] = v269;
                                            if (((int)(NativeSupport.raw(22208, v268))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v239 = NativeSupport.newString(stack);
                                                v268 = v239.intern();
                                                v241 = NewGlobalRef(v268);
                                                v268 = sub_46EF4360ED20(env, 22208, v241);
                                            }
                                            qZ.gb[51] = v268;
                                            if (((int)(NativeSupport.raw(22209, v267))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v243 = NativeSupport.newString(stack);
                                                v267 = v243.intern();
                                                v245 = NewGlobalRef(v267);
                                                v267 = sub_46EF4360ED20(env, 22209, v245);
                                            }
                                            qZ.gb[52] = v267;
                                            if (((int)(NativeSupport.raw(22210, v266))) != 0) {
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
                                                v247 = NativeSupport.newString(stack);
                                                v266 = v247.intern();
                                                v249 = NewGlobalRef(v266);
                                                v266 = sub_46EF4360ED20(env, 22210, v249);
                                            }
                                            qZ.gb[53] = v266;
                                            if (((int)(NativeSupport.raw(22212, v265))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v251 = NativeSupport.newString(stack);
                                                v265 = v251.intern();
                                                v253 = NewGlobalRef(v265);
                                                v265 = sub_46EF4360ED20(env, 22212, v253);
                                            }
                                            qZ.gb[54] = v265;
                                            if (((int)(NativeSupport.raw(22213, v264))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v255 = NativeSupport.newString(stack);
                                                v264 = v255.intern();
                                                v257 = NewGlobalRef(v264);
                                                v264 = sub_46EF4360ED20(env, 22213, v257);
                                            }
                                            qZ.gb[55] = v264;
                                            if (((int)(NativeSupport.raw(22215, v263))) != 0) {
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
                                                v259 = NativeSupport.newString(stack);
                                                v263 = v259.intern();
                                                v261 = NewGlobalRef(v263);
                                                v263 = sub_46EF4360ED20(env, 22215, v261);
                                            }
                                            qZ.gb[56] = v263;
                                            return;
                                        }
                                        // label LABEL_156:
                                        return;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v63 = NativeSupport.newString(stack);
                                    v311 = v63.intern();
                                    v65 = NewGlobalRef(v311);
                                    v311 = sub_46EF4360ED20(env, 22146, v65);
                                    if (qZ.ib != 0) {
                                        // goto LABEL_52;
                                    }
                                }
                                // goto LABEL_156;
                            }
                        }
                        // goto LABEL_156;
                    }
                }
                // goto LABEL_156;
            }
        }
        // goto LABEL_156;
    }

    // native EA: 0x46ef3f9d9780  ((JJ)Ljava/lang/Class;)
    // lift confidence: low
    private static Class f(long arg0, long arg1) {
            byte v15;
            long v19;
            long v25;
            long v38;
            long v41;
            long v45;
            long v49;
            long v53;
            long v54;

        v53 = qZ.e(arg0);
        v54 = v53;
        if (qZ.gb == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= qZ.gb.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((qZ.gb[0] == 0) || (v15 = qZ.gb[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((qZ.gb[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (qZ.class == 0) {
            // goto LABEL_41;
        }
        if (qZ.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (qZ.ib == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, qZ.class, qZ.ib);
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
        if (qZ.class == 0) {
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
        if (qZ.class == 0) {
            // goto LABEL_41;
        }
        if (qZ.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, qZ.class, qZ.gb);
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

    // native EA: 0x46ef3f9d9f60  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field c(Class arg0, String arg1, Class arg2) {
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

    // native EA: 0x46ef3f9da3e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field d(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (qZ.class == 0) {
            // goto LABEL_4;
        }
        if (qZ.c == 0) {
            // goto LABEL_4;
        }
        v30 = qZ.c(arg0);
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
                if (qZ.class == 0) {
                    // goto LABEL_4;
                }
                if (qZ.d == 0) {
                    // goto LABEL_4;
                }
                v30 = qZ.d(v30);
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

    // native EA: 0x46ef3f9da7c0  ((JJ)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field g(long arg0, long arg1) {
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

        if (qZ.class == 0) {
            // goto LABEL_4;
        }
        if (qZ.e == 0) {
            // goto LABEL_4;
        }
        v150 = qZ.e(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (qZ.gb == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (qZ.gb == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= qZ.gb.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (qZ.gb[0] != 0) {
            v16 = qZ.gb[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (qZ.ib == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (qZ.ib == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < qZ.ib.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (qZ.ib[0] != 0) {
                        v150 = qZ.ib[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (qZ.ib[0] != 0) {
                            v150 = qZ.ib[0].substring(v151);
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
                            if (qZ.class == 0) {
                                // goto LABEL_4;
                            }
                            if (qZ.f == 0) {
                                // goto LABEL_4;
                            }
                            v150 = qZ.f(v150);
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
                            if (qZ.ib[0] != 0) {
                                v150 = qZ.ib[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (qZ.ib[0] != 0) {
                                    v150 = qZ.ib[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (qZ.ib[0] != 0) {
                                        v150 = qZ.ib[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = qZ.f(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (qZ.c == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = qZ.c(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (qZ.gb == 0) {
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
                                                if (qZ.gb == 0) {
                                                    // goto LABEL_182;
                                                }
                                                qZ.gb[(int)v151] = v124;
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
                                                        if (qZ.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (qZ.d == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = qZ.d(v150);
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
                                            if (qZ.ib[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = qZ.ib[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(22163, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 22163, v94);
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
                                                if (((int)(NativeSupport.raw(22165, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 22165, v148);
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
                                            if (qZ.ib[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = qZ.ib[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = qZ.ib[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (qZ.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (qZ.f == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = qZ.f(&0x357386280EA04);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = qZ.ib[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (qZ.class == 0) {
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
        v108 = qZ.gb[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (qZ.gb[0] == 0) {
            // goto LABEL_182;
        }
        v150 = qZ.gb[0].getKey();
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

    // native EA: 0x46ef3f9dc7a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method c(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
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

    // native EA: 0x46ef3f9dcf20  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method d(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (qZ.class == 0) {
            // goto LABEL_4;
        }
        if (qZ.c == 0) {
            // goto LABEL_4;
        }
        v37 = qZ.c(arg0);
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
                if (qZ.class == 0) {
                    // goto LABEL_4;
                }
                if (qZ.d == 0) {
                    // goto LABEL_4;
                }
                v37 = qZ.d(v37);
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

    // native EA: 0x46ef3f9dd380  ((JJ)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method h(long arg0, long arg1) {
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

        if (qZ.class == 0) {
            // goto LABEL_4;
        }
        if (qZ.e == 0) {
            // goto LABEL_4;
        }
        v315 = qZ.e(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (qZ.gb == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (qZ.gb == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= qZ.gb.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((qZ.gb[0] == 0) || (v16 = qZ.gb[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = qZ.gb[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (qZ.gb[0] != 0) {
                v315 = qZ.gb[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.ib == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.ib == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.ib.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.ib[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.ib[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.ib[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.ib[0].substring(v316);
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
        if (qZ.class == 0) {
            // goto LABEL_4;
        }
        if (qZ.f == 0) {
            // goto LABEL_4;
        }
        v315 = qZ.f(v315);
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
        if (AbstractMap.SimpleImmutableEntry.ib[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.ib[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.ib[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.ib[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.ib[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.ib[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.ib[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.ib[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.ib[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.ib[0].substring(v316);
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
                if (qZ.class == 0) {
                    // goto LABEL_4;
                }
                if (qZ.f == 0) {
                    // goto LABEL_4;
                }
                v315 = qZ.f(v315);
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
        if (qZ.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (qZ.c == 0) {
                // goto LABEL_4;
            }
            v315 = qZ.c(&AbstractMap.SimpleImmutableEntry.ib[0]);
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
            if (AbstractMap.SimpleImmutableEntry.ib[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.ib[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(22162, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 22162, v105);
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
            if (AbstractMap.SimpleImmutableEntry.ib[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.ib[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = qZ.f(&0x357386280EA04);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.ib[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.ib[0].getInterfaces();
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
                            if (qZ.class == 0) {
                                // goto LABEL_4;
                            }
                            if (qZ.d == 0) {
                                // goto LABEL_4;
                            }
                            v315 = qZ.d(v315);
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
                        if (qZ.gb == 0) {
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
                        if (qZ.gb == 0) {
                            // goto LABEL_289;
                        }
                        qZ.gb[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(22166, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 22166, v172);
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
                        if (((int)(NativeSupport.raw(22168, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 22168, v197);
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
                        if (qZ.gb[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = qZ.gb[0].getName();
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
                        if (qZ.gb[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = qZ.gb[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.ib[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.ib[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.ib[0][0];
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
                                if (((int)(NativeSupport.raw(22172, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 22172, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.ib[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.ib[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.ib[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.ib[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.ib[0].toString();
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
                        if (qZ.class == 0) {
                            // goto LABEL_4;
                        }
                        if (qZ.f == 0) {
                            // goto LABEL_4;
                        }
                        v315 = qZ.f(&0x357386280EA04);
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
            if (qZ.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.gb == 0) {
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
        if (Class.gb == 0) {
            // goto LABEL_289;
        }
        Class.gb[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3f9e08a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
    // lift confidence: low
    private static MethodHandle b(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, long arg4, long arg5) {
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
        if (((int)v138) <= 205) {
            if ((((int)v138) != 102) && (((int)v138) != 164)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 254) || (((int)v138) == 206)) {
            // label LABEL_11:
            if (qZ.class == 0) {
                // goto LABEL_22;
            }
            if (qZ.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (qZ.g == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, qZ.class, qZ.g, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (qZ.gb == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, qZ.class, qZ.gb);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (qZ.e == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, qZ.class, qZ.e, arg4);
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
                        case 102:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 254:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 164:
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
        if (qZ.class == 0) {
            // goto LABEL_22;
        }
        if (qZ.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, qZ.class, qZ.h, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (qZ.gb == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, qZ.class, qZ.gb);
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
        if (qZ.e == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, qZ.class, qZ.e, arg4);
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
                                if (v138 == 221) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 217) {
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
        if (((int)(NativeSupport.raw(22188, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 22188, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(22190, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 22190, v110);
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
        if (((int)(NativeSupport.raw(22192, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 22192, v113);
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

    // native EA: 0x46ef3f9e26c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
    // lift confidence: low
    private static Object b(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, Object[] arg4) {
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
                            v42 = qZ.b(arg0);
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

    // native EA: 0x46ef3f9e2d40  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite d(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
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
        if (qZ.class == 0) {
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
        if (qZ.class == 0) {
            v30 = NativeSupport.raw(a1);
            // goto LABEL_20;
        }
        v81 = NativeSupport.raw(a1, aBxes);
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
        if (((int)(NativeSupport.raw(22178, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 22178, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(22180, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 22180, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(22181, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 22181, v79);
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
            super.<init>(v86, qZ.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3f9e3ef0  (()V)
    // lift confidence: low
    private static void _ca6560941e9996d13e8dba21ff685235() {
            long v14;
            long v23;
            long v28;
            long v32;
            int v37;
            long v40;
            long v42;
            long v43;
            long v45;
            int v47;
            int v50;
            long v57;
            long v62;
            long v63;
            long v76;
            long v78;
            long v79;
            long v81;
            int v82;
            long v85;
            long v90;
            long v91;
            long v93;
            long v98;
            long v99;
            long v101;
            long v105;
            long v109;
            int v110;
            long v117;
            int v120;
            int v121;
            long v130;
            long v135;
            long v137;
            long v138;
            long v140;
            long v152;
            long v153;
            long v155;
            long v159;
            long v161;
            long v163;
            long v165;
            long v167;
            long v169;
            long v171;
            long v173;
            long v175;
            int v190;
            int v192;
            int v194;
            long v196;
            int v197;
            long v199;
            int v200;
            long v202;
            int v203;
            long v205;
            int v206;
            int v208;
            int v212;
            long v213;
            int v214;
            long v215;
            int v216;
            long v217;
            int v218;
            long v219;
            int v220;
            long v221;
            int v222;
            long v223;
            int v224;
            long v225;
            int v226;
            long v227;
            int v228;
            long v238;
            long v244;
            long v246;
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
            int v276;
            long v285;
            long v291;
            long v293;
            long v300;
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
            long v364;
            long v371;
            long v373;
            long v379;
            long v381;
            long v385;
            long v389;
            long v393;
            long v399;
            long v401;
            long v408;
            long v417;
            long v424;
            long v426;
            long v432;
            long v434;
            long v438;
            long v442;
            long v446;
            long v452;
            long v464;
            long v465;
            long v466;
            long v467;
            long v470;
            long v471;
            long v473;
            long v474;
            long v487;
            long v488;
            int v490;
            long v491;
            long v492;
            long v493;
            long v494;
            long v495;
            long v496;
            long v497;
            long v498;
            long v499;
            long v500;
            int v552;
            int v555;
            Object[] v556 = new Object[2];
            Object[] v558 = new Object[2];
            Object[] v560 = new Object[2];
            Object[] v562 = new Object[4];
            Object[] v564 = new Object[4];
            Object[] v565 = new Object[4];
            Object[] v566 = new Object[6];
            Object[] v567 = new Object[45];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v464 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v464 == 0) {
            // goto LABEL_455;
        }
        v464 = v464.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.MI == 0) {
            // goto LABEL_4;
        }
        v464 = odd.MI(v464);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (qZ.class == 0) {
            // goto LABEL_4;
        }
        if (qZ.ab == 0) {
            // goto LABEL_4;
        }
        qZ.ab = v464;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = qZ.ab ^ 0x4CB6CB8E8DF;
        v464 = (int)(((qZ.ab ^ 0x4CB6CB8E8DF) >> 32) >>> 32);
        v464 = 57;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v464 = new Object[(int)v464];
        if (v464 == 0) {
            // goto LABEL_4;
        }
        if (qZ.gb == 0) {
            // goto LABEL_4;
        }
        qZ.gb = v464;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v464 = 57;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v464 = new String[(int)v464];
        if (v464 == 0) {
            // goto LABEL_4;
        }
        if (qZ.ib == 0) {
            // goto LABEL_4;
        }
        qZ.ib = v464;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (qZ.c == 0) {
            // goto LABEL_4;
        }
        qZ.c();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(22195, v500))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v40 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v500 = v40.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v42 = NewGlobalRef(v500);
            v23 = sub_46EF4360ED20(env, 22195, v42);
        }
        v464 = Cipher.getInstance(v23);
        v465 = (int)(((int)(v464 >>> 32)) >>> 32);
        v465 = 2;
        if (((int)(NativeSupport.raw(22196, v499))) != 0) {
        } else {
            __rdtsc();
            v43 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v499 = v43.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v45 = NewGlobalRef(v499);
            v28 = sub_46EF4360ED20(env, 22196, v45);
        }
        v466.m256i_i64[0] = v28;
        v466.m256i_i64[0] = SecretKeyFactory.getInstance(v466);
        v466.m256i_i32[2] = 8;
        v32 = new byte[8];
        v466.m256i_i64[1] = v32;
        if (v32 != 0) {
            v466.m256i_i64[2] = v32;
            v466.m256i_i32[6] = 0;
            v470 = HIBYTE(qZ.ab);
            v474 = SHIBYTE(qZ.ab);
            v467 = (int)(SHIBYTE(qZ.ab));
            if ((v466.m256i_i32[6] >= v32.length) || (v466.m256i_i32[6] < 0)) {
                // goto LABEL_301;
            }
            NativeSupport.setByteArrayRegion(v32, v466.m256i_u32[6], 1, v467);
            do {
                v466.m256i_i64[2] = v466.m256i_i64[1];
                v466.m256i_i32[6] = 1;
                v467 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v466.m256i_i64[1] == 0) {
                    // goto LABEL_455;
                }
                v50 = v466.m256i_i64[1].length;
                if ((v466.m256i_i32[6] >= v50) || (v466.m256i_i32[6] < 0)) {
                    // goto LABEL_301;
                }
                NativeSupport.setByteArrayRegion(v466.m256i_i64[1], v466.m256i_u32[6], 1, v467);
                if (0 < 0xFF) {
                    v47 = 0 + 1;
                } else {
                    v555 = *v466.m256i_i8;
                    *v466.m256i_i8 = v555;
                }
                v466.m256i_i32[4] = ++v37;
                v466.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v466.m256i_i64[2] = new DESKeySpec();
            if (v466.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v466.m256i_u64[2]) = *(v466.m256i_u64[1]);
            v466.m256i_i64[1] = v466.m256i_i64[3];
            v466.m256i_i64[2] = v466.m256i_i64[3];
            v466.m256i_i64[3] = v466.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v466.m256i_i64[2] == 0) {
                // goto LABEL_455;
            }
            super.<init>(v466.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v466.m256i_i64[0] == 0) {
                // goto LABEL_455;
            }
            v466.m256i_i64[0] = v466.m256i_i64[0].generateSecret(v466.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v57 = new IvParameterSpec();
            v466.m256i_i64[1] = v57;
            if (v57 == 0) {
                // goto LABEL_4;
            }
            v466.m256i_i64[2] = v57;
            v466.m256i_i32[6] = 8;
            v466.m256i_i64[3] = new byte[8];
            if (v466.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v466.m256i_i64[2] == 0) {
                // goto LABEL_455;
            }
            super.<init>(v466.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v464 == 0) {
                // goto LABEL_455;
            }
            v464.init(v465);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(22198, v498))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v76 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v498 = v76.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v78 = NewGlobalRef(v498);
                v62 = sub_46EF4360ED20(env, 22198, v78);
            }
            v465 = -1;
            if (((int)(NativeSupport.raw(22200, v497))) != 0) {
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
                v497 = v79.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v81 = NewGlobalRef(v497);
                v63 = sub_46EF4360ED20(env, 22200, v81);
            }
            v466.m256i_i64[0] = v63;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.getBytes == 0) {
                // goto LABEL_4;
            }
            if (v62 == 0) {
                // goto LABEL_455;
            }
            v465 = v62.getBytes(v466);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v466.m256i_i64[0] = v465;
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.doFinal == 0) {
                // goto LABEL_4;
            }
            if (v464 == 0) {
                // goto LABEL_455;
            }
            v465 = v464.doFinal(v466);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (qZ.class == 0) {
                // goto LABEL_4;
            }
            if (qZ.b == 0) {
                // goto LABEL_4;
            }
            v465 = qZ.b(v465);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            if (v465 == 0) {
                // goto LABEL_455;
            }
            v465 = v465.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (0 == 255) {
            } else {
                v82 = 0 + 1;
            }
            v473 = v82;
            if (HashMap.class == 0) {
                // goto LABEL_4;
            }
            v85 = new HashMap();
            if (v85 == 0) {
                // goto LABEL_4;
            }
            v466.m256i_i32[0] = 13;
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v85 == 0) {
                // goto LABEL_455;
            }
            super.<init>(v466);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (qZ.class == 0) {
                // goto LABEL_4;
            }
            if (qZ.eb == 0) {
                // goto LABEL_4;
            }
            qZ.eb = v85;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(22202, v496))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v91 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v496 = v91.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v93 = NewGlobalRef(v496);
                v90 = sub_46EF4360ED20(env, 22202, v93);
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (Cipher.getInstance == 0) {
                // goto LABEL_4;
            }
            v464 = Cipher.getInstance(v90);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v465 = (int)(((int)(v464 >>> 32)) >>> 32);
            v465 = 2;
            if (((int)(NativeSupport.raw(22203, v495))) != 0) {
            } else {
                __rdtsc();
                v99 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v495 = v99.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v101 = NewGlobalRef(v495);
                v98 = sub_46EF4360ED20(env, 22203, v101);
            }
            v466.m256i_i64[0] = v98;
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.getInstance == 0) {
                // goto LABEL_4;
            }
            v466.m256i_i64[0] = SecretKeyFactory.getInstance(v466);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v466.m256i_i32[2] = 8;
            v105 = new byte[8];
            v466.m256i_i64[1] = v105;
            if (v105 == 0) {
                // goto LABEL_4;
            }
            v466.m256i_i64[2] = v105;
            v466.m256i_i32[6] = 0;
            v467 = __PAIR64__((int)(v470 >>> 32), v474);
            if ((v466.m256i_i32[6] >= v105.length) || (v466.m256i_i32[6] < 0)) {
                // label LABEL_301:
                // goto LABEL_456;
            }
            NativeSupport.setByteArrayRegion(v105, v466.m256i_u32[6], 1, v467);
            do {
                v466.m256i_i64[2] = v466.m256i_i64[1];
                v488 = 1;
                v466.m256i_i32[6] = 1;
                v117 = ((long)(v14 << 8)) >> 56;
                v467 = (int)(((int)(v117 >>> 32)) >>> 32);
                v467 = (byte)v117;
                if (v466.m256i_i64[1] == 0) {
                    // goto LABEL_455;
                }
                v120 = v466.m256i_i64[1].length;
                if ((v466.m256i_i32[6] >= v120) || (v466.m256i_i32[6] < 0)) {
                    // goto LABEL_301;
                }
                NativeSupport.setByteArrayRegion(v466.m256i_i64[1], v466.m256i_u32[6], 1, v467);
                if (v473 >= 0xFF) {
                    v552 = *v466.m256i_i8;
                    *v466.m256i_i8 = v552;
                } else {
                    v121 = v473 + 1;
                }
                v110 = v488 + 1;
                v466.m256i_i32[4] = v488 + 1;
                v466.m256i_i32[6] = 8;
                v109 = 8 + 8;
                v474 = v121;
            } while (v109 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v466.m256i_i64[2] = new DESKeySpec();
            if (v466.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v466.m256i_u64[2]) = *(v466.m256i_u64[1]);
            v466.m256i_i64[1] = v466.m256i_i64[3];
            v466.m256i_i64[2] = v466.m256i_i64[3];
            v466.m256i_i64[3] = v466.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v466.m256i_i64[2] == 0) {
                // goto LABEL_455;
            }
            super.<init>(v466.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v466.m256i_i64[0] == 0) {
                // goto LABEL_455;
            }
            v466.m256i_i64[0] = v466.m256i_i64[0].generateSecret(v466.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v130 = new IvParameterSpec();
            v466.m256i_i64[1] = v130;
            if (v130 == 0) {
                // goto LABEL_4;
            }
            v466.m256i_i64[2] = v130;
            v466.m256i_i32[6] = 8;
            v466.m256i_i64[3] = new byte[8];
            if (v466.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v466.m256i_i64[2] == 0) {
                // goto LABEL_455;
            }
            super.<init>(v466.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v464 == 0) {
                // goto LABEL_455;
            }
            v464.init(v465);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v464 = 20;
            v135 = new long[20];
            if (v135 == 0) {
                // goto LABEL_4;
            }
            v464 = 0;
            if (((int)(NativeSupport.raw(22205, v494))) != 0) {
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
                v138 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v494 = v138.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v140 = NewGlobalRef(v494);
                v137 = sub_46EF4360ED20(env, 22205, v140);
            }
            v464 = sub_46EF4360F510(env, v137);
            v465 = 0;
            v466.m256i_i32[0] = 8;
            // label LABEL_174:
            v470 = v464;
            v473 = 8;
            if (v137 == 0) {
                // goto LABEL_455;
            }
            v464 = v137.substring(v465);
            if (((int)(NativeSupport.raw(22211, v493))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v153 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v493 = v153.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v155 = NewGlobalRef(v493);
                v152 = sub_46EF4360ED20(env, 22211, v155);
            }
            if (v464 != 0) {
                v464 = v464.getBytes(v152);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v465 = 0;
                v466.m256i_i64[0] = v464;
                v466.m256i_i32[2] = 0;
                if (v464 != 0) {
                    if ((v466.m256i_i32[2] < v464.length) && (v466.m256i_i32[2] >= 0)) {
                        v159 = GetPrimitiveArrayCritical(v464, 0);
                        v466.m256i_i32[0] = *(v159 + v466.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v464, v159, 2);
                        v466.m256i_i64[0] = ((long)v466.m256i_u32[0]) << 56;
                        v466.m256i_i64[1] = v464;
                        v466.m256i_i32[4] = 1;
                        if ((v466.m256i_i32[4] < v464.length) && (v466.m256i_i32[4] >= 0)) {
                            v161 = GetPrimitiveArrayCritical(v464, 0);
                            v466.m256i_i32[2] = *(v161 + v466.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v464, v161, 2);
                            v466.m256i_i64[2] = 2;
                            v466.m256i_i64[0] = ((long)v466.m256i_u8[8]) << 48;
                            v466.m256i_i64[1] = v464;
                            if ((v466.m256i_i32[4] < v464.length) && (v466.m256i_i32[4] >= 0)) {
                                v163 = GetPrimitiveArrayCritical(v464, 0);
                                v466.m256i_i32[2] = *(v163 + v466.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v464, v163, 2);
                                v466.m256i_i64[2] = 3;
                                v466.m256i_i64[0] = ((long)v466.m256i_u8[8]) << 40;
                                v466.m256i_i64[1] = v464;
                                if ((v466.m256i_i32[4] < v464.length) && (v466.m256i_i32[4] >= 0)) {
                                    v165 = GetPrimitiveArrayCritical(v464, 0);
                                    v466.m256i_i32[2] = *(v165 + v466.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v464, v165, 2);
                                    v466.m256i_i64[2] = 4;
                                    v466.m256i_i64[0] = ((long)v466.m256i_u8[8]) << 32;
                                    v466.m256i_i64[1] = v464;
                                    if ((v466.m256i_i32[4] < v464.length) && (v466.m256i_i32[4] >= 0)) {
                                        v167 = GetPrimitiveArrayCritical(v464, 0);
                                        v466.m256i_i32[2] = *(v167 + v466.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v464, v167, 2);
                                        v466.m256i_i64[2] = 5;
                                        v466.m256i_i64[0] = (int)(v466.m256i_i32[2] << 24);
                                        v466.m256i_i64[1] = v464;
                                        if ((v466.m256i_i32[4] < v464.length) && (v466.m256i_i32[4] >= 0)) {
                                            v169 = GetPrimitiveArrayCritical(v464, 0);
                                            v466.m256i_i32[2] = *(v169 + v466.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v464, v169, 2);
                                            v466.m256i_i64[2] = 6;
                                            v466.m256i_i64[0] = v466.m256i_u8[8] << 16;
                                            v466.m256i_i64[1] = v464;
                                            if ((v466.m256i_i32[4] < v464.length) && (v466.m256i_i32[4] >= 0)) {
                                                v171 = GetPrimitiveArrayCritical(v464, 0);
                                                v466.m256i_i32[2] = *(v171 + v466.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v464, v171, 2);
                                                v466.m256i_i64[2] = 7;
                                                v466.m256i_i64[0] = (int)(v466.m256i_i16[4] << 8);
                                                v466.m256i_i64[1] = v464;
                                                if ((v466.m256i_i32[4] < v464.length) && (v466.m256i_i32[4] >= 0)) {
                                                    v173 = GetPrimitiveArrayCritical(v464, 0);
                                                    v466.m256i_i32[2] = *(v173 + v466.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v464, v173, 2);
                                                    v466.m256i_i64[0] = v466.m256i_u8[8];
                                                    v466.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v466.m256i_u64[1]) = *v466.m256i_i8;
                                                    v466.m256i_i64[0] = v466.m256i_i64[2];
                                                    v466.m256i_i32[2] = 8;
                                                    v175 = new byte[8];
                                                    v466.m256i_i64[1] = v175;
                                                    if (v175 != 0) {
                                                        v490 = 0 + 1;
                                                        while (1) {
                                                            v488 = v473;
                                                            v474 = v470;
                                                            v466.m256i_i64[2] = v175;
                                                            v466.m256i_i32[6] = 0;
                                                            v467 = (int)(SHIBYTE(v466.m256i_i64[1]));
                                                            v190 = jni_558(env);
                                                            if (v466.m256i_i32[6] >= v190) {
                                                                // goto LABEL_301;
                                                            }
                                                            if (v466.m256i_i32[6] < 0) {
                                                                // goto LABEL_301;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v175, v466.m256i_u32[6], 1, v467);
                                                            v466.m256i_i64[2] = v466.m256i_i64[1];
                                                            v466.m256i_i32[6] = 1;
                                                            v467 = (int)(SBYTE6(v466.m256i_i64[1]));
                                                            v192 = v466.m256i_i64[1].length;
                                                            if (v466.m256i_i32[6] >= v192) {
                                                                // goto LABEL_301;
                                                            }
                                                            if (v466.m256i_i32[6] < 0) {
                                                                // goto LABEL_301;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v466.m256i_i64[1], v466.m256i_u32[6], 1, v467);
                                                            v466.m256i_i64[2] = v466.m256i_i64[1];
                                                            v466.m256i_i32[6] = 2;
                                                            v467 = (int)(SBYTE5(v466.m256i_i64[1]));
                                                            v194 = v466.m256i_i64[1].length;
                                                            if (v466.m256i_i32[6] >= v194) {
                                                                // goto LABEL_301;
                                                            }
                                                            if (v466.m256i_i32[6] < 0) {
                                                                // goto LABEL_301;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v466.m256i_i64[1], v466.m256i_u32[6], 1, v467);
                                                            v466.m256i_i64[2] = v466.m256i_i64[1];
                                                            v466.m256i_i32[6] = 3;
                                                            v196 = (int)(v466.m256i_i64[1] >>> 32);
                                                            v196 = SBYTE4(v466.m256i_i64[1]);
                                                            v197 = v466.m256i_i64[1].length;
                                                            if (v466.m256i_i32[6] >= v197) {
                                                                // goto LABEL_301;
                                                            }
                                                            if (v466.m256i_i32[6] < 0) {
                                                                // goto LABEL_301;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v466.m256i_i64[1], v466.m256i_u32[6], 1, v196);
                                                            v466.m256i_i64[2] = v466.m256i_i64[1];
                                                            v466.m256i_i32[6] = 4;
                                                            v199 = v466.m256i_i64[1] >> 24;
                                                            v199 = SBYTE3(v466.m256i_i64[1]);
                                                            v200 = v466.m256i_i64[1].length;
                                                            if (v466.m256i_i32[6] >= v200) {
                                                                // goto LABEL_301;
                                                            }
                                                            if (v466.m256i_i32[6] < 0) {
                                                                // goto LABEL_301;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v466.m256i_i64[1], v466.m256i_u32[6], 1, v199);
                                                            v466.m256i_i64[2] = v466.m256i_i64[1];
                                                            v466.m256i_i32[6] = 5;
                                                            v202 = v466.m256i_i64[1] >> 16;
                                                            v202 = SBYTE2(v466.m256i_i64[1]);
                                                            v203 = v466.m256i_i64[1].length;
                                                            if (v466.m256i_i32[6] >= v203) {
                                                                // goto LABEL_301;
                                                            }
                                                            if (v466.m256i_i32[6] < 0) {
                                                                // goto LABEL_301;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v466.m256i_i64[1], v466.m256i_u32[6], 1, v202);
                                                            v466.m256i_i64[2] = v466.m256i_i64[1];
                                                            v466.m256i_i32[6] = 6;
                                                            v205 = v466.m256i_i64[1] >> 8;
                                                            v205 = SBYTE1(v466.m256i_i64[1]);
                                                            v206 = v466.m256i_i64[1].length;
                                                            if (v466.m256i_i32[6] >= v206) {
                                                                // goto LABEL_301;
                                                            }
                                                            if (v466.m256i_i32[6] < 0) {
                                                                // goto LABEL_301;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v466.m256i_i64[1], v466.m256i_u32[6], 1, v205);
                                                            v466.m256i_i64[2] = v466.m256i_i64[1];
                                                            v466.m256i_i32[6] = 7;
                                                            v467 = (int)(((int)(v466.m256i_i64[1] >>> 32)) >>> 32);
                                                            v467 = (byte)v466.m256i_i64[1];
                                                            v208 = v466.m256i_i64[1].length;
                                                            if ((v466.m256i_i32[6] >= v208) || (v466.m256i_i32[6] < 0)) {
                                                                // goto LABEL_301;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v466.m256i_i64[1], v466.m256i_u32[6], 1, v467);
                                                            v466.m256i_i64[1] = v464;
                                                            v466.m256i_i64[2] = v466.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v466.m256i_i64[1] == 0) {
                                                                // goto LABEL_455;
                                                            }
                                                            v466.m256i_i64[1] = v466.m256i_i64[1].doFinal(v466.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v466.m256i_i32[4] = 0;
                                                            if (v466.m256i_i64[1] == 0) {
                                                                // goto LABEL_455;
                                                            }
                                                            v212 = v466.m256i_i64[1].length;
                                                            if (v466.m256i_i32[4] >= v212) {
                                                                // goto LABEL_301;
                                                            }
                                                            if (v466.m256i_i32[4] < 0) {
                                                                // goto LABEL_301;
                                                            }
                                                            v213 = GetPrimitiveArrayCritical(v466.m256i_i64[1], 0);
                                                            v466.m256i_i32[2] = *(v213 + v466.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v466.m256i_i64[1], v213, 2);
                                                            v466.m256i_i64[1] = ((long)v466.m256i_u32[2]) << 56;
                                                            v466.m256i_i64[2] = v466.m256i_i64[1];
                                                            v466.m256i_i32[6] = 1;
                                                            v214 = v466.m256i_i64[1].length;
                                                            if (v466.m256i_i32[6] >= v214) {
                                                                // goto LABEL_301;
                                                            }
                                                            if (v466.m256i_i32[6] < 0) {
                                                                // goto LABEL_301;
                                                            }
                                                            v215 = GetPrimitiveArrayCritical(v466.m256i_i64[1], 0);
                                                            v466.m256i_i32[4] = *(v215 + v466.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v466.m256i_i64[1], v215, 2);
                                                            v466.m256i_i64[3] = 2;
                                                            v466.m256i_i64[1] = ((long)v466.m256i_u8[16]) << 48;
                                                            v466.m256i_i64[2] = v466.m256i_i64[1];
                                                            v216 = v466.m256i_i64[1].length;
                                                            if (v466.m256i_i32[6] >= v216) {
                                                                // goto LABEL_301;
                                                            }
                                                            if (v466.m256i_i32[6] < 0) {
                                                                // goto LABEL_301;
                                                            }
                                                            v217 = GetPrimitiveArrayCritical(v466.m256i_i64[1], 0);
                                                            v466.m256i_i32[4] = *(v217 + v466.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v466.m256i_i64[1], v217, 2);
                                                            v466.m256i_i64[3] = 3;
                                                            v466.m256i_i64[1] = ((long)v466.m256i_u8[16]) << 40;
                                                            v466.m256i_i64[2] = v466.m256i_i64[1];
                                                            v218 = v466.m256i_i64[1].length;
                                                            if (v466.m256i_i32[6] >= v218) {
                                                                // goto LABEL_301;
                                                            }
                                                            if (v466.m256i_i32[6] < 0) {
                                                                // goto LABEL_301;
                                                            }
                                                            v219 = GetPrimitiveArrayCritical(v466.m256i_i64[1], 0);
                                                            v466.m256i_i32[4] = *(v219 + v466.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v466.m256i_i64[1], v219, 2);
                                                            v466.m256i_i64[3] = 4;
                                                            v466.m256i_i64[1] = ((long)v466.m256i_u8[16]) << 32;
                                                            v466.m256i_i64[2] = v466.m256i_i64[1];
                                                            v220 = v466.m256i_i64[1].length;
                                                            if (v466.m256i_i32[6] >= v220) {
                                                                // goto LABEL_301;
                                                            }
                                                            if (v466.m256i_i32[6] < 0) {
                                                                // goto LABEL_301;
                                                            }
                                                            v221 = GetPrimitiveArrayCritical(v466.m256i_i64[1], 0);
                                                            v466.m256i_i32[4] = *(v221 + v466.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v466.m256i_i64[1], v221, 2);
                                                            v466.m256i_i64[3] = 5;
                                                            v466.m256i_i64[1] = (int)(v466.m256i_i32[4] << 24);
                                                            v466.m256i_i64[2] = v466.m256i_i64[1];
                                                            v222 = v466.m256i_i64[1].length;
                                                            if (v466.m256i_i32[6] >= v222) {
                                                                // goto LABEL_301;
                                                            }
                                                            if (v466.m256i_i32[6] < 0) {
                                                                // goto LABEL_301;
                                                            }
                                                            v223 = GetPrimitiveArrayCritical(v466.m256i_i64[1], 0);
                                                            v466.m256i_i32[4] = *(v223 + v466.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v466.m256i_i64[1], v223, 2);
                                                            v466.m256i_i64[3] = 6;
                                                            v466.m256i_i64[1] = v466.m256i_u8[16] << 16;
                                                            v466.m256i_i64[2] = v466.m256i_i64[1];
                                                            v224 = v466.m256i_i64[1].length;
                                                            if (v466.m256i_i32[6] >= v224) {
                                                                // goto LABEL_301;
                                                            }
                                                            if (v466.m256i_i32[6] < 0) {
                                                                // goto LABEL_301;
                                                            }
                                                            v225 = GetPrimitiveArrayCritical(v466.m256i_i64[1], 0);
                                                            v466.m256i_i32[4] = *(v225 + v466.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v466.m256i_i64[1], v225, 2);
                                                            v466.m256i_i64[3] = 7;
                                                            v466.m256i_i64[1] = (int)(v466.m256i_i16[8] << 8);
                                                            v466.m256i_i64[2] = v466.m256i_i64[1];
                                                            v226 = v466.m256i_i64[1].length;
                                                            if ((v466.m256i_i32[6] >= v226) || (v466.m256i_i32[6] < 0)) {
                                                                // goto LABEL_301;
                                                            }
                                                            v227 = GetPrimitiveArrayCritical(v466.m256i_i64[1], 0);
                                                            v466.m256i_i32[4] = *(v227 + v466.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v466.m256i_i64[1], v227, 2);
                                                            v466.m256i_i64[3] = 255;
                                                            v466.m256i_i64[1] = v466.m256i_u8[16];
                                                            *(v466.m256i_u64[1]) = *v466.m256i_i8;
                                                            v466.m256i_i64[0] = v466.m256i_i64[2];
                                                            if (v474 >= 0xFF) {
                                                            } else {
                                                                v228 = v474 + 1;
                                                            }
                                                            if (v466.m256i_i32[2] != 0) {
                                                                if (v135 == 0) {
                                                                    // goto LABEL_455;
                                                                }
                                                                if ((((int)v465) >= v135.length) || (((int)v465) < 0)) {
                                                                    // goto LABEL_301;
                                                                }
                                                                SetLongArrayRegion(v135, (int)v465, 1, v466.m256i_i64[0]);
                                                                v464 = v488;
                                                                v465 = v474;
                                                                if (((int)v488) < ((int)v474)) {
                                                                    if (v228 == 255) {
                                                                    } else {
                                                                        v273 = v228 + 1;
                                                                    }
                                                                    v465 = v488;
                                                                    v276 = v488 + 8;
                                                                    v466.m256i_i32[0] = v488 + 8;
                                                                    // goto LABEL_174;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(22214, v492))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v244 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v492 = v244.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v246 = NewGlobalRef(v492);
                                                                    v238 = sub_46EF4360ED20(env, 22214, v246);
                                                                }
                                                                v464 = sub_46EF4360F510(env, v238);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v464 == 0) {
                                                                    // goto LABEL_455;
                                                                }
                                                                if ((((int)v238) >= v464.length) || (((int)v238) < 0)) {
                                                                    // goto LABEL_301;
                                                                }
                                                                SetLongArrayRegion(v135, (int)v238, 1, v466.m256i_i64[0]);
                                                                v464 = v488;
                                                                v465 = v474;
                                                                if (((int)v488) >= ((int)v474)) {
                                                                    qZ.bb = v135;
                                                                    v285 = new ConcurrentHashMap();
                                                                    if (v285 != 0) {
                                                                        if (v285 == 0) {
                                                                            // goto LABEL_455;
                                                                        }
                                                                        super.<init>();
                                                                        qZ.db = v285;
                                                                        v464 = 26673;
                                                                        v466.m256i_i64[0] = 0x389F2E2C3B818B50;
                                                                        v465 = qZ.ab ^ 0x389F2AE75739638F;
                                                                        if (((int)(NativeSupport.raw(22217, v471))) == 0) {
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (lookup == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v291 = Object.lookup();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            // goto LABEL_4;
                                                                            if (Class.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v293 = new Class[3];
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v293[0] = MethodHandles.Lookup.class;
                                                                            if (String.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v293[1] = String.class;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v293[2] = MethodType.class;
                                                                            if (MethodType.methodType == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v300 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (self.findStatic == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v291.findStatic();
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
                                                                            v319[0] = v291;
                                                                            v319[1] = "j";
                                                                            v319[2] = v317;
                                                                            if (InternalUtil.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v471 = InternalUtil.invokeMethodHandle();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.spreadOf == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v471 = InternalUtil.spreadOf();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v325 = NewGlobalRef(v471);
                                                                            v471 = sub_46EF4360ED20(env, 22217, v325);
                                                                        }
                                                                        v327 = new Object[2];
                                                                        v331 = Integer.valueOf();
                                                                        v327[0] = v331;
                                                                        v335 = Long.valueOf();
                                                                        v327[1] = v335;
                                                                        v339 = InternalUtil.invokeSpread();
                                                                        v464 = v339.intValue();
                                                                        qZ.vM = (int)v464;
                                                                        v464 = 18151;
                                                                        v466.m256i_i64[0] = 0x6ADBBAE8C728A597;
                                                                        v465 = qZ.ab ^ 0x6ADBBE23AB904D48;
                                                                        if (((int)(NativeSupport.raw(22218, v471))) == 0) {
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
                                                                            v364 = new Class[2];
                                                                            v364[0] = Integer.TYPE;
                                                                            if (Long.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Long.TYPE == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v364[1] = Long.TYPE;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v371 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v373 = new Object[3];
                                                                            v373[0] = v345;
                                                                            v373[1] = "j";
                                                                            v373[2] = v371;
                                                                            if (InternalUtil.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v471 = InternalUtil.invokeMethodHandle();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.spreadOf == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v471 = InternalUtil.spreadOf();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v379 = NewGlobalRef(v471);
                                                                            v471 = sub_46EF4360ED20(env, 22218, v379);
                                                                        }
                                                                        v381 = new Object[2];
                                                                        v385 = Integer.valueOf();
                                                                        v381[0] = v385;
                                                                        v389 = Long.valueOf();
                                                                        v381[1] = v389;
                                                                        v393 = InternalUtil.invokeSpread();
                                                                        v464 = v393.intValue();
                                                                        qZ.vg = (int)v464;
                                                                        v464 = 32022;
                                                                        v466.m256i_i64[0] = 0x33521DB7A3C69E6B;
                                                                        v465 = qZ.ab ^ 0x3352197CCF7E76B4;
                                                                        if (((int)(NativeSupport.raw(22219, v471))) == 0) {
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (lookup == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v399 = Object.lookup();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            // goto LABEL_4;
                                                                            if (Class.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v401 = new Class[3];
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v401[0] = MethodHandles.Lookup.class;
                                                                            if (String.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v401[1] = String.class;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v401[2] = MethodType.class;
                                                                            if (MethodType.methodType == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v408 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (MethodHandles.Lookup.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (self.findStatic == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v399.findStatic();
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
                                                                            v417 = new Class[2];
                                                                            v417[0] = Integer.TYPE;
                                                                            if (Long.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Long.TYPE == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v417[1] = Long.TYPE;
                                                                            if (MethodType.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v424 = MethodType.methodType();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (Object.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v426 = new Object[3];
                                                                            v426[0] = v399;
                                                                            v426[1] = "j";
                                                                            v426[2] = v424;
                                                                            if (InternalUtil.class == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v471 = InternalUtil.invokeMethodHandle();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            if (InternalUtil.spreadOf == 0) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v471 = InternalUtil.spreadOf();
                                                                            if (NativeSupport.hasException()) {
                                                                                // goto LABEL_4;
                                                                            }
                                                                            v432 = NewGlobalRef(v471);
                                                                            v471 = sub_46EF4360ED20(env, 22219, v432);
                                                                        }
                                                                        v434 = new Object[2];
                                                                        v438 = Integer.valueOf();
                                                                        v434[0] = v438;
                                                                        v442 = Long.valueOf();
                                                                        v434[1] = v442;
                                                                        v446 = InternalUtil.invokeSpread();
                                                                        v464 = v446.intValue();
                                                                        qZ.vI = (int)v464;
                                                                        v452 = new _E();
                                                                        if (v452 != 0) {
                                                                            v466.m256i_i64[0] = v135;
                                                                            v466.m256i_i64[1] = nB.class;
                                                                            if (v452 == 0) {
                                                                                // goto LABEL_455;
                                                                            }
                                                                            super.<init>(v466);
                                                                            qZ.vC = v452;
                                                                        }
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v228 == 255) {
                                                                    // goto LABEL_265;
                                                                }
                                                                ++v228;
                                                            }
                                                            // label LABEL_265:
                                                            v473 = 0;
                                                            v470 = v474;
                                                            v465 = v488;
                                                            v487 = v488 + 8;
                                                            v466.m256i_i32[0] = v488 + 8;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v238 == 0) {
                                                                // goto LABEL_455;
                                                            }
                                                            v464 = v238.substring(v465);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(22216, v491))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v249 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v491 = v249.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v251 = NewGlobalRef(v491);
                                                                v248 = sub_46EF4360ED20(env, 22216, v251);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v464 == 0) {
                                                                // goto LABEL_455;
                                                            }
                                                            v464 = v464.getBytes(v248);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v465 = v490;
                                                            v466.m256i_i64[0] = v464;
                                                            v466.m256i_i32[2] = 0;
                                                            if (v464 == 0) {
                                                                // goto LABEL_455;
                                                            }
                                                            if (v466.m256i_i32[2] >= v464.length) {
                                                                // goto LABEL_301;
                                                            }
                                                            if (v466.m256i_i32[2] < 0) {
                                                                // goto LABEL_301;
                                                            }
                                                            v254 = GetPrimitiveArrayCritical(v464, 0);
                                                            v466.m256i_i32[0] = *(v254 + v466.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v464, v254, 2);
                                                            v466.m256i_i64[0] = ((long)v466.m256i_u32[0]) << 56;
                                                            v466.m256i_i64[1] = v464;
                                                            v466.m256i_i32[4] = 1;
                                                            if (v466.m256i_i32[4] >= v464.length) {
                                                                // goto LABEL_301;
                                                            }
                                                            if (v466.m256i_i32[4] < 0) {
                                                                // goto LABEL_301;
                                                            }
                                                            v256 = GetPrimitiveArrayCritical(v464, 0);
                                                            v466.m256i_i32[2] = *(v256 + v466.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v464, v256, 2);
                                                            v466.m256i_i64[2] = 2;
                                                            v466.m256i_i64[0] = ((long)v466.m256i_u8[8]) << 48;
                                                            v466.m256i_i64[1] = v464;
                                                            if (v466.m256i_i32[4] >= v464.length) {
                                                                // goto LABEL_301;
                                                            }
                                                            if (v466.m256i_i32[4] < 0) {
                                                                // goto LABEL_301;
                                                            }
                                                            v258 = GetPrimitiveArrayCritical(v464, 0);
                                                            v466.m256i_i32[2] = *(v258 + v466.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v464, v258, 2);
                                                            v466.m256i_i64[2] = 3;
                                                            v466.m256i_i64[0] = ((long)v466.m256i_u8[8]) << 40;
                                                            v466.m256i_i64[1] = v464;
                                                            if (v466.m256i_i32[4] >= v464.length) {
                                                                // goto LABEL_301;
                                                            }
                                                            if (v466.m256i_i32[4] < 0) {
                                                                // goto LABEL_301;
                                                            }
                                                            v260 = GetPrimitiveArrayCritical(v464, 0);
                                                            v466.m256i_i32[2] = *(v260 + v466.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v464, v260, 2);
                                                            v466.m256i_i64[2] = 4;
                                                            v466.m256i_i64[0] = ((long)v466.m256i_u8[8]) << 32;
                                                            v466.m256i_i64[1] = v464;
                                                            if (v466.m256i_i32[4] >= v464.length) {
                                                                // goto LABEL_301;
                                                            }
                                                            if (v466.m256i_i32[4] < 0) {
                                                                // goto LABEL_301;
                                                            }
                                                            v262 = GetPrimitiveArrayCritical(v464, 0);
                                                            v466.m256i_i32[2] = *(v262 + v466.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v464, v262, 2);
                                                            v466.m256i_i64[2] = 5;
                                                            v466.m256i_i64[0] = (int)(v466.m256i_i32[2] << 24);
                                                            v466.m256i_i64[1] = v464;
                                                            if (v466.m256i_i32[4] >= v464.length) {
                                                                // goto LABEL_301;
                                                            }
                                                            if (v466.m256i_i32[4] < 0) {
                                                                // goto LABEL_301;
                                                            }
                                                            v264 = GetPrimitiveArrayCritical(v464, 0);
                                                            v466.m256i_i32[2] = *(v264 + v466.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v464, v264, 2);
                                                            v466.m256i_i64[2] = 6;
                                                            v466.m256i_i64[0] = v466.m256i_u8[8] << 16;
                                                            v466.m256i_i64[1] = v464;
                                                            if (v466.m256i_i32[4] >= v464.length) {
                                                                // goto LABEL_301;
                                                            }
                                                            if (v466.m256i_i32[4] < 0) {
                                                                // goto LABEL_301;
                                                            }
                                                            v266 = GetPrimitiveArrayCritical(v464, 0);
                                                            v466.m256i_i32[2] = *(v266 + v466.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v464, v266, 2);
                                                            v466.m256i_i64[2] = 7;
                                                            v466.m256i_i64[0] = (int)(v466.m256i_i16[4] << 8);
                                                            v466.m256i_i64[1] = v464;
                                                            if ((v466.m256i_i32[4] >= v464.length) || (v466.m256i_i32[4] < 0)) {
                                                                // goto LABEL_301;
                                                            }
                                                            v268 = GetPrimitiveArrayCritical(v464, 0);
                                                            v466.m256i_i32[2] = *(v268 + v466.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v464, v268, 2);
                                                            *v466.m256i_i8 = v466.m256i_u8[8] | ((int)v466.m256i_u64[0]);
                                                            *(v466.m256i_u64[1]) = *v466.m256i_i8;
                                                            v466.m256i_i64[0] = v466.m256i_i64[2];
                                                            v466.m256i_i32[2] = 8;
                                                            v466.m256i_i64[1] = new byte[8];
                                                            ++v490;
                                                            if (v466.m256i_i64[1] == 0) {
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
                    // goto LABEL_301;
                }
            }
            // label LABEL_455:
            // label LABEL_456:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
