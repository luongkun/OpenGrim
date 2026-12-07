package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/hF  (readable: FakeLag)
// module: Fake Lag
public class hF extends xC implements F5 {

    private bZ S; // La/bZ;
    private ri u; // La/ri;
    private ri A; // La/ri;
    private bJ q; // La/bJ;
    private bJ I; // La/bJ;
    private AQ r; // La/AQ;
    private bN G; // La/bN;
    private AQ c; // La/AQ;
    private AQ j; // La/AQ;
    private PW v; // La/PW;
    private aZ o; // La/aZ;
    private nI d; // La/nI;
    private mz M; // La/mz;
    private int f; // I
    private W5 Z; // La/W5;
    private boolean X; // Z
    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap g; // Ljava/util/concurrent/ConcurrentMap;
    private static Map h; // Ljava/util/Map;
    private static long[] k; // [J
    private static ConcurrentMap l; // Ljava/util/concurrent/ConcurrentMap;
    private static Map n; // Ljava/util/Map;
    private static Object[] p; // [Ljava/lang/Object;
    private static String[] s; // [Ljava/lang/String;

    public hF() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef39f019c0  (()V)
    // lift confidence: low
    public void R() {
        // assembly fallback; JNI calls observed: GetStaticLongField, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, ExceptionCheck, ExceptionOccurred, ExceptionClear, IsInstanceOf, ExceptionCheck, NewObjectArray, SetObjectArrayElement, SetObjectArrayElement, SetObjectArrayElement, ExceptionCheck, NewStringUTF
        return;
    }

    // native EA: 0x46ef39f13990  (()V)
    // lift confidence: low
    public void W() {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v26;
            long v28;
            long v31;
            long v33;
            long v40;
            long v48;
            long v54;
            long v57;
            long v59;
            long v65;
            long v67;
            long v70;
            long v71;
            long v77;
            long v78;
            long v82;
            long v88;
            long v89;
            long v97;
            long v101;
            long v102;
            long v108;
            long v109;
            long v113;
            byte v115;
            long v117;
            long v118;
            long v120;
            long v127;
            long v129;
            long v135;
            long v136;
            long v141;
            long v143;
            long v146;
            long v147;
            long v149;
            long v151;
            long v156;
            long v157;
            long v161;
            long v163;
            long v165;
            long v172;
            long v177;
            long v186;
            long v188;
            long v194;
            long v199;
            long v200;
            long v202;
            long v209;
            long v211;
            long v217;
            long v219;
            long v225;
            long v229;
            long v231;
            long v237;
            long v241;
            long v247;
            long v248;
            long v252;
            long v254;
            long v255;
            long v257;
            long v264;
            long v266;
            long v272;
            long v273;
            long v278;
            long v280;
            long v283;
            long v284;
            long v287;
            long v289;
            long v296;
            long v301;
            long v310;
            long v312;
            long v320;
            long v322;
            long v328;
            long v332;
            long v335;
            long v341;
            long v344;
            long v348;
            long v354;
            Object[] v355 = new Object[4];
            long v356;
            long v358;

        v8 = hF.a ^ 0x45E6B9F3C11A;
        if (((int)(NativeSupport.raw(45879, v356))) == 0) {
            v31 = Object.lookup();
            return;
            v33 = new Class[3];
            v33[0] = MethodHandles.Lookup.class;
            v33[1] = String.class;
            v33[2] = MethodType.class;
            v40 = MethodType.methodType();
            v31.findStatic();
            v48 = new Class[2];
            v54 = GetStaticObjectField(Long.class);
            v48[0] = v54;
            v48[1] = Long.TYPE;
            v57 = MethodType.methodType();
            v59 = new Object[3];
            v59[0] = v31;
            v59[1] = "A";
            v59[2] = v57;
            v356 = InternalUtil.invokeMethodHandle();
            v356 = InternalUtil.spreadOf();
            v65 = NewGlobalRef(v356);
            v356 = sub_46EF4360ED20(a1, 45879, v65);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v354 = v20.intValue();
        if (v354 == 0) {
            // goto LABEL_99;
        }
        if (xC.class == 0) {
            // goto LABEL_103;
        }
        if (xC.class == 0) {
            // goto LABEL_103;
        }
        if (self.W == 0) {
            // goto LABEL_103;
        }
        if (self == 0) {
            v67 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_103:
            v97 = NativeSupport.exceptionOccurred();
            // goto LABEL_104;
            // goto LABEL_196;
        }
        super.W();
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        // goto LABEL_57;
        v67 = env;
        if (NullPointerException.class == 0) {
            // label LABEL_196:
            v97 = NativeSupport.raw(a1);
            // label LABEL_104:
            v28 = env;
            if ((NativeSupport.raw(a1, v97, Pl.class)) == 0) {
                v115 = v97 instanceof Pl;
                // goto LABEL_150;
            }
            // label LABEL_106:
            if (((int)(NativeSupport.raw(45881, v356))) != 0) {
                // goto LABEL_107;
            }
            if (Object.class == 0) {
                // goto LABEL_127;
            }
            if (lookup == 0) {
                // goto LABEL_127;
            }
            v117 = Object.lookup();
            // goto LABEL_127;
            v101 = env;
            if (Class.class == 0) {
                // goto LABEL_147;
            }
            v120 = NativeSupport.raw(a1, 3, Class.class, 0);
            v101 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_147;
            }
            NativeSupport.raw(a1, v120, 0, MethodHandles.Lookup.class);
            v101 = env;
            if (String.class == 0) {
                // goto LABEL_147;
            }
            NativeSupport.raw(a1, v120, 1, String.class);
            v101 = env;
            if (MethodType.class == 0) {
                // goto LABEL_147;
            }
            NativeSupport.raw(a1, v120, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_127;
            }
            v127 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_127;
            }
            // goto LABEL_127;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_127;
            }
            v129 = env;
            if (self.findStatic == 0) {
                v118 = NativeSupport.raw(a1);
                // goto LABEL_148;
            }
            v344 = NativeSupport.raw(a1, "c");
            v117.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_127;
            }
            v135 = env;
            v136 = NativeSupport.raw(a1, 3, Class.class, 0, v344, v127);
            v135 = env;
            NativeSupport.raw(a1, v136, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_146:
                v147 = NativeSupport.exceptionOccurred();
                // goto LABEL_322;
            }
            v141 = env;
            if (Long.TYPE == 0) {
                v147 = NativeSupport.raw(a1);
                // goto LABEL_322;
            }
            v143 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v136[1] = v143;
            v136[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_146;
            }
            v146 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_146;
            }
            v135 = env;
            v322 = NativeSupport.raw(a1, 3, Object.class, 0, v136);
            v322[0] = v117;
            v322[1] = "A";
            v322[2] = v146;
            v356 = InternalUtil.invokeMethodHandle();
            v356 = InternalUtil.spreadOf();
            v328 = NewGlobalRef(v356);
            v356 = sub_46EF4360ED20(a1, 45881, v328);
            // label LABEL_107:
            v101 = env;
            v102 = NativeSupport.raw(a1, 3, Object.class, 0);
            v102[0] = v97;
            if (Long.class == 0) {
                // goto LABEL_127;
            }
            if (Long.class == 0) {
                // goto LABEL_127;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_127;
            }
            v108 = Long.valueOf();
            v102[1] = v108;
            if (NativeSupport.hasException()) {
                // goto LABEL_127;
            }
            v109 = Long.valueOf();
            v102[2] = v109;
            if (NativeSupport.hasException()) {
                // goto LABEL_127;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_127;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_127;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_127;
            }
            v113 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_127;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_127;
            }
            if (v113 != 0) {
                Throw();
                // label LABEL_127:
                v118 = NativeSupport.exceptionOccurred();
                // goto LABEL_148;
            }
            v320 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_127;
            v118 = NativeSupport.raw(a1);
            // label LABEL_148:
            v149 = env;
            v115 = NativeSupport.raw(a1, v118, Pl.class);
            // label LABEL_150:
            if (v115 != 0) {
                // label LABEL_151:
                // label LABEL_152:
                if (((int)(NativeSupport.raw(45883, v356))) != 0) {
                    // goto LABEL_153;
                }
                v163 = Object.lookup();
                return;
                v165 = new Class[3];
                v165[0] = MethodHandles.Lookup.class;
                v165[1] = String.class;
                v165[2] = MethodType.class;
                v172 = MethodType.methodType();
                return;
                v163.findStatic();
                return;
                v177 = new Class[3];
                v177[0] = Object.class;
                v177[1] = Long.TYPE;
                v177[2] = Long.TYPE;
                v186 = MethodType.methodType();
                v188 = new Object[3];
                v188[0] = v163;
                v188[1] = "A";
                v188[2] = v186;
                v356 = InternalUtil.invokeMethodHandle();
                v356 = InternalUtil.spreadOf();
                v194 = NewGlobalRef(v356);
                // goto LABEL_192;
            }
            // label LABEL_305:
            Throw(v118);
            return;
            // label LABEL_304:
            NativeSupport.raw(a1);
            // goto LABEL_305;
            // label LABEL_147:
            v118 = NativeSupport.raw(a1);
            // goto LABEL_148;
            // goto LABEL_146;
            v147 = NativeSupport.raw(a1);
            // label LABEL_322:
            if ((v147 instanceof Pl) != 0) {
                // goto LABEL_152;
            }
            // label LABEL_344:
            Throw(v147);
            return;
            // goto LABEL_311;
            // label LABEL_244:
            NativeSupport.raw(a1);
            // label LABEL_245:
            // goto LABEL_305;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        if (NativeSupport.hasException()) {
            // label LABEL_23:
            v26 = NativeSupport.exceptionOccurred();
            v28 = env;
            if ((NativeSupport.raw(a1, v26, Pl.class)) == 0) {
                if ((v26 instanceof Pl) == 0) {
                    // goto LABEL_305;
                }
                // goto LABEL_151;
            }
            // goto LABEL_106;
            // goto LABEL_244;
        }
        // label LABEL_57:
        if (hF.class == 0) {
            // goto LABEL_103;
        }
        if (self.d == 0) {
            // goto LABEL_103;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (v147.d == 0) {
            return;
        }
        if (((int)(NativeSupport.raw(45884, v356))) != 0) {
            // goto LABEL_62;
        }
        if (Object.class == 0) {
            // goto LABEL_200;
        }
        if (lookup == 0) {
            // goto LABEL_200;
        }
        v199 = Object.lookup();
        // goto LABEL_200;
        v70 = env;
        if (Class.class == 0) {
            // goto LABEL_227;
        }
        v202 = NativeSupport.raw(a1, 3, Class.class, 0);
        v70 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_227;
        }
        NativeSupport.raw(a1, v202, 0, MethodHandles.Lookup.class);
        v70 = env;
        if (String.class == 0) {
            // goto LABEL_227;
        }
        NativeSupport.raw(a1, v202, 1, String.class);
        v70 = env;
        if (MethodType.class == 0) {
            // goto LABEL_227;
        }
        NativeSupport.raw(a1, v202, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_200;
        }
        v209 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_200;
        }
        // goto LABEL_200;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_200;
        }
        v211 = env;
        if (self.findStatic == 0) {
            v200 = NativeSupport.raw(a1);
            // goto LABEL_228;
        }
        NativeSupport.raw(a1, "c");
        v199.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_200;
        }
        if (Boolean.class == 0) {
            // goto LABEL_200;
        }
        v217 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_328;
        }
        v358 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v70 = env;
        if (Class.class == 0) {
            // goto LABEL_227;
        }
        v219 = NativeSupport.raw(a1, 3, Class.class, 0);
        v70 = env;
        if (Object.class == 0) {
            // goto LABEL_227;
        }
        NativeSupport.raw(a1, v219, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_200:
            v200 = NativeSupport.exceptionOccurred();
            // goto LABEL_228;
        }
        v217 = env;
        if (Long.TYPE == 0) {
            // label LABEL_328:
            v200 = NativeSupport.raw(a1);
            // label LABEL_228:
            v28 = env;
            if (Pl.class == 0) {
                // goto LABEL_244;
            }
            if ((NativeSupport.raw(a1, v200, Pl.class)) == 0) {
                if ((v200 instanceof Pl) == 0) {
                    // goto LABEL_305;
                }
                // label LABEL_274:
                // goto LABEL_275;
            }
            if (((int)(NativeSupport.raw(45886, v356))) != 0) {
                // label LABEL_231:
                v88 = env;
                v241 = NativeSupport.raw(a1, 3, Object.class, 0);
                v241[0] = v200;
                v247 = Long.valueOf();
                v241[1] = v247;
                v248 = Long.valueOf();
                v241[2] = v248;
                v252 = InternalUtil.invokeSpread();
                if (v252 == 0) {
                    // goto LABEL_326;
                }
                Throw();
                // label LABEL_251:
                v255 = NativeSupport.exceptionOccurred();
                // label LABEL_272:
                v149 = env;
                if (Pl.class == 0) {
                    // goto LABEL_304;
                }
                if ((NativeSupport.raw(a1, v255, Pl.class)) == 0) {
                    // goto LABEL_305;
                }
                // goto LABEL_274;
                // label LABEL_271:
                v255 = NativeSupport.raw(a1);
                // goto LABEL_272;
            }
            if (Object.class == 0) {
                // goto LABEL_251;
            }
            if (lookup == 0) {
                // goto LABEL_251;
            }
            v254 = Object.lookup();
            // goto LABEL_251;
            v88 = env;
            if (Class.class == 0) {
                // goto LABEL_271;
            }
            v257 = NativeSupport.raw(a1, 3, Class.class, 0);
            v88 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_271;
            }
            NativeSupport.raw(a1, v257, 0, MethodHandles.Lookup.class);
            v88 = env;
            if (String.class == 0) {
                // goto LABEL_271;
            }
            NativeSupport.raw(a1, v257, 1, String.class);
            v88 = env;
            if (MethodType.class == 0) {
                // goto LABEL_271;
            }
            NativeSupport.raw(a1, v257, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_251;
            }
            v264 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_251;
            }
            // goto LABEL_251;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_251;
            }
            v266 = env;
            if (self.findStatic == 0) {
                v255 = NativeSupport.raw(a1);
                // goto LABEL_272;
            }
            v348 = NativeSupport.raw(a1, "c");
            v254.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_251;
            }
            if (Pl.class == 0) {
                // label LABEL_311:
                v26 = NativeSupport.exceptionOccurred();
                // goto LABEL_245;
            }
            v272 = env;
            v273 = NativeSupport.raw(a1, 3, Class.class, 0, v348, v264);
            v272 = env;
            NativeSupport.raw(a1, v273, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_270;
            }
            v278 = env;
            if (Long.TYPE == 0) {
                v284 = NativeSupport.raw(a1);
                // goto LABEL_342;
            }
            v280 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v273[1] = v280;
            v273[2] = Long.TYPE;
            // label LABEL_270:
            // label LABEL_342:
            if ((v284 instanceof Pl) == 0) {
                // goto LABEL_344;
            }
            // label LABEL_275:
            if (((int)(NativeSupport.raw(45887, v356))) != 0) {
                // label LABEL_153:
                v151 = new Object[3];
                v151[0] = v284;
                v156 = Long.valueOf();
                v151[1] = v156;
                v157 = Long.valueOf();
                v151[2] = v157;
                v161 = InternalUtil.invokeSpread();
                if (v161 != 0) {
                    Throw();
                    return;
                }
                // label LABEL_306:
                return;
            }
            v287 = Object.lookup();
            return;
            v289 = new Class[3];
            v289[0] = MethodHandles.Lookup.class;
            v289[1] = String.class;
            v289[2] = MethodType.class;
            v296 = MethodType.methodType();
            return;
            v287.findStatic();
            return;
            v301 = new Class[3];
            v301[0] = Object.class;
            v301[1] = Long.TYPE;
            v301[2] = Long.TYPE;
            v310 = MethodType.methodType();
            v312 = new Object[3];
            v312[0] = v287;
            v312[1] = "A";
            v312[2] = v310;
            v356 = InternalUtil.invokeMethodHandle();
            v356 = InternalUtil.spreadOf();
            v194 = NewGlobalRef(v356);
            // label LABEL_192:
            v356 = sub_46EF4360ED20(a1, 45887, v194);
            // goto LABEL_153;
            v272 = env;
            v335 = NativeSupport.raw(a1, 3, Object.class, 0, v273);
            v335[0] = v254;
            v335[1] = "A";
            v335[2] = v283;
            v356 = InternalUtil.invokeMethodHandle();
            v356 = InternalUtil.spreadOf();
            v341 = NewGlobalRef(v356);
            v356 = sub_46EF4360ED20(a1, 45886, v341);
            // goto LABEL_231;
            // goto LABEL_270;
            v284 = NativeSupport.raw(a1);
            // goto LABEL_342;
        }
        v225 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v219[1] = v225;
        v219[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_200;
        }
        v229 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_200;
        }
        v70 = env;
        if (Object.class == 0) {
            // goto LABEL_227;
        }
        v231 = NativeSupport.raw(a1, 3, Object.class, 0, v219, v209);
        v231[0] = v199;
        v231[1] = "\u00ef";
        v231[2] = v229;
        if (InternalUtil.class == 0) {
            // goto LABEL_200;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_200;
        }
        v356 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_200;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_200;
        }
        v356 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_200;
        }
        v237 = NewGlobalRef(v356);
        v356 = sub_46EF4360ED20(a1, 45884, v237);
        // label LABEL_62:
        v70 = env;
        if (Object.class == 0) {
            // label LABEL_227:
            v200 = NativeSupport.raw(a1);
            // goto LABEL_228;
        }
        v71 = NativeSupport.raw(a1, 3, Object.class, 0);
        v71[0] = v161;
        if (Long.class == 0) {
            // goto LABEL_200;
        }
        if (Long.class == 0) {
            // goto LABEL_200;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_200;
        }
        v77 = Long.valueOf();
        v71[1] = v77;
        if (NativeSupport.hasException()) {
            // goto LABEL_200;
        }
        v78 = Long.valueOf();
        v71[2] = v78;
        if (NativeSupport.hasException()) {
            // goto LABEL_200;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_200;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_200;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_200;
        }
        v82 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_200;
        }
        if (Boolean.class == 0) {
            // goto LABEL_200;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_200;
        }
        v354 = (int)(v82.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_200;
        }
        if (((int)v354) != 0) {
            if (Object.class == 0) {
                // goto LABEL_251;
            }
            // goto LABEL_251;
            if (Long.class == 0) {
                // goto LABEL_251;
            }
            if (Long.class == 0) {
                // goto LABEL_251;
            }
            v88 = env;
            v89 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] hF.a ^ 0x3C50EBA94842[0] = /*value unresolved*/ null;
            self.k(hF.a ^ 0x3C50EBA94842);
            // goto LABEL_87;
            // goto LABEL_251;
            // label LABEL_326:
            v332 = env;
            if (NullPointerException.class == 0) {
                v255 = NativeSupport.raw(a1);
                // goto LABEL_272;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_251;
            // goto LABEL_251;
            // goto LABEL_271;
        }
        // label LABEL_87:
        if (self == 0) {
        }
        if (self.d == 0) {
            // goto LABEL_306;
        }
        self.d.A(K3.F);
        // label LABEL_99:
        self.d = 0;
    }

    // native EA: 0x46ef39f17aa0  ((La/Yr;)V)
    // lift confidence: low
    public void n(Yr arg0) {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            int v22;
            long v25;
            long v27;
            long v30;
            long v35;
            long v42;
            long v48;
            long v51;
            long v53;
            long v59;
            long v61;
            long v62;
            long v64;
            long v65;
            long v68;
            long v71;
            long v74;
            long v75;
            long v81;
            long v82;
            long v86;
            long v88;
            long v89;
            long v90;
            long v96;
            long v98;
            long v104;
            long v106;
            long v111;
            long v112;
            long v117;
            long v119;
            long v123;
            long v124;
            long v141;
            long v178;
            long v184;
            long v186;
            long v193;
            long v195;

        v8 = hF.a ^ 0x5FFD74FD5B1D;
        if (((int)(NativeSupport.raw(45888, v193))) == 0) {
            v25 = Object.lookup();
            return;
            v27 = new Class[3];
            v30 = env;
            NativeSupport.raw(a1, v27, 0, MethodHandles.Lookup.class);
            v27[1] = String.class;
            v27[2] = MethodType.class;
            v35 = MethodType.methodType();
            v25.findStatic();
            v42 = new Class[2];
            v48 = GetStaticObjectField(Long.class);
            v42[0] = v48;
            v42[1] = Long.TYPE;
            v51 = MethodType.methodType();
            v53 = new Object[3];
            v53[0] = v25;
            v53[1] = "A";
            v53[2] = v51;
            v193 = InternalUtil.invokeMethodHandle();
            v193 = InternalUtil.spreadOf();
            v59 = NewGlobalRef(v193);
            v193 = sub_46EF4360ED20(a1, 45888, v59);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v22 = v20.intValue();
        v195 = v22;
        if (v22 != 0) {
            // goto LABEL_18;
        }
        // goto LABEL_50;
        v61 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_66;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_50:
        v61 = env;
        v62 = NativeSupport.raw(a1, self, self.d);
        if (v62 == 0) {
            // label LABEL_62:
            // label LABEL_18:
            v195 = 0;
            self.m(v195);
            return;
            // goto LABEL_134;
        }
        // goto LABEL_55;
        v64 = env;
        if (NullPointerException.class == 0) {
            // goto LABEL_118;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_55:
        v64 = env;
        v65 = NativeSupport.raw(a1, self, self.d);
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        if (nI.class == 0) {
            // goto LABEL_89;
        }
        if (self.j == 0) {
            // goto LABEL_89;
        }
        if (v65 != 0) {
            v65.j();
            // goto LABEL_62;
            // goto LABEL_89;
        }
        // label LABEL_116:
        v64 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_89;
        // label LABEL_118:
        v89 = NativeSupport.raw(a1);
        // goto LABEL_119;
        // label LABEL_89:
        v89 = NativeSupport.exceptionOccurred();
        // goto LABEL_119;
        // goto LABEL_65;
        // label LABEL_66:
        v68 = NativeSupport.raw(a1);
        // label LABEL_67:
        v71 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_82;
        }
        if ((NativeSupport.raw(a1, v68, Pl.class)) == 0) {
            v90 = env;
            // goto LABEL_84;
        }
        if (((int)(NativeSupport.raw(45891, v193))) != 0) {
            // goto LABEL_70;
        }
        if (Object.class == 0) {
            // goto LABEL_89;
        }
        if (lookup == 0) {
            // goto LABEL_89;
        }
        v96 = Object.lookup();
        // goto LABEL_89;
        v74 = env;
        if (Class.class == 0) {
            // goto LABEL_109;
        }
        v98 = NativeSupport.raw(a1, 3, Class.class, 0);
        v74 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_109;
        }
        NativeSupport.raw(a1, v98, 0, MethodHandles.Lookup.class);
        v74 = env;
        if (String.class == 0) {
            // goto LABEL_109;
        }
        NativeSupport.raw(a1, v98, 1, String.class);
        v74 = env;
        if (MethodType.class == 0) {
            // goto LABEL_109;
        }
        NativeSupport.raw(a1, v98, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_89;
        }
        v104 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        // goto LABEL_89;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_89;
        }
        v106 = env;
        v186 = NativeSupport.raw(a1, "c");
        v96.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        if (Pl.class == 0) {
            v141 = NativeSupport.exceptionOccurred();
            // goto LABEL_133;
        }
        v111 = env;
        v112 = NativeSupport.raw(a1, 3, Class.class, 0, v186, v104);
        v111 = env;
        NativeSupport.raw(a1, v112, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_108;
        }
        v117 = env;
        if (Long.TYPE == 0) {
            v124 = NativeSupport.raw(a1);
            // goto LABEL_177;
        }
        v119 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v112[1] = v119;
        v112[2] = Long.TYPE;
        // label LABEL_108:
        // label LABEL_177:
        v90 = env;
        // label LABEL_84:
        if ((NativeSupport.raw(a1, v124, Pl.class)) != 0) {
            // goto LABEL_122;
        }
        // label LABEL_82:
        Throw(v124);
        return;
        v111 = env;
        v178 = NativeSupport.raw(a1, 3, Object.class, 0, v112);
        v178[0] = v96;
        v178[1] = "A";
        v178[2] = v123;
        v193 = InternalUtil.invokeMethodHandle();
        v193 = InternalUtil.spreadOf();
        v184 = NewGlobalRef(v193);
        v193 = sub_46EF4360ED20(a1, 45891, v184);
        // label LABEL_70:
        v74 = env;
        v75 = NativeSupport.raw(a1, 3, Object.class, 0);
        v75[0] = v124;
        if (Long.class == 0) {
            // goto LABEL_89;
        }
        if (Long.class == 0) {
            // goto LABEL_89;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_89;
        }
        v81 = Long.valueOf();
        v75[1] = v81;
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        v82 = Long.valueOf();
        v75[2] = v82;
        if (NativeSupport.hasException()) {
            // goto LABEL_89;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_89;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_89;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_89;
        }
        v86 = InternalUtil.invokeSpread();
        v88 = env;
        if (NativeSupport.hasException()) {
            v89 = NativeSupport.raw(a1);
            // goto LABEL_119;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_89;
        }
        if (v86 == 0) {
            // goto LABEL_116;
        }
        Throw(v86);
        // goto LABEL_89;
        // label LABEL_109:
        v89 = NativeSupport.raw(a1);
        // goto LABEL_119;
        // goto LABEL_108;
        v124 = NativeSupport.raw(a1);
        // goto LABEL_177;
        // label LABEL_65:
        v68 = NativeSupport.exceptionOccurred();
        // goto LABEL_67;
    }

    // native EA: 0x46ef39f19b00  ((La/Jb;)V)
    // lift confidence: low
    public void Z(Jb arg0) {
            long v8;
            long v13;
            long v14;
            long v18;
            int v20;
            long v22;
            long v26;
            long v30;
            long v34;
            int v36;
            long v39;
            long v41;
            long v48;
            long v56;
            long v62;
            long v65;
            long v67;
            long v73;
            long v75;
            long v76;
            long v82;
            long v83;
            long v85;
            long v87;
            byte v89;
            long v91;
            long v92;
            long v94;
            long v96;
            long v102;
            long v103;
            long v107;
            byte v109;
            long v111;
            long v113;
            long v120;
            long v129;
            long v136;
            long v138;
            long v144;
            long v146;
            long v147;
            long v148;
            long v150;
            long v154;
            byte v158;
            long v162;
            long v163;
            long v169;
            long v170;
            long v174;
            long v176;
            long v177;
            long v179;
            long v181;
            long v182;
            long v188;
            long v190;
            long v196;
            long v198;
            long v199;
            long v204;
            long v208;
            long v210;
            long v216;
            long v218;
            long v221;
            long v225;
            long v227;
            long v232;
            long v233;
            long v238;
            long v240;
            long v244;
            long v245;
            long v247;
            long v249;
            long v255;
            long v256;
            long v260;
            long v262;
            long v264;
            long v271;
            long v276;
            long v279;
            long v287;
            long v289;
            long v295;
            long v299;
            long v301;
            long v304;
            long v308;
            long v309;
            long v315;
            long v316;
            long v320;
            long v322;
            long v323;
            long v325;
            long v326;
            byte v330;
            long v332;
            long v334;
            long v335;
            long v341;
            long v345;
            long v350;
            long v352;
            long v353;
            long v357;
            long v361;
            long v363;
            long v369;
            long v371;
            long v378;
            long v380;
            long v385;
            long v386;
            long v391;
            long v393;
            long v397;
            long v398;
            long v401;
            long v407;
            long v408;
            long v413;
            long v415;
            long v422;
            long v427;
            long v430;
            long v438;
            long v440;
            long v446;
            long v448;
            long v454;
            long v457;
            long v459;
            long v465;
            long v468;
            long v473;
            long v481;
            long v483;

        if (((int)(NativeSupport.raw(45889, v481))) == 0) {
            v39 = Object.lookup();
            return;
            v41 = new Class[3];
            v41[0] = MethodHandles.Lookup.class;
            v41[1] = String.class;
            v41[2] = MethodType.class;
            v48 = MethodType.methodType();
            v39.findStatic();
            v56 = new Class[2];
            v62 = GetStaticObjectField(Long.class);
            v56[0] = v62;
            v56[1] = Long.TYPE;
            v65 = MethodType.methodType();
            v67 = new Object[3];
            v67[0] = v39;
            v67[1] = "A";
            v67[2] = v65;
            v481 = InternalUtil.invokeMethodHandle();
            v481 = InternalUtil.spreadOf();
            v73 = NewGlobalRef(v481);
            v481 = sub_46EF4360ED20(a1, 45889, v73);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        v20 = v18.intValue();
        if (v20 == 0) {
            if (((int)(NativeSupport.raw(45890, v481))) != 0) {
                // goto LABEL_64;
            }
            if (Object.class == 0) {
                // goto LABEL_129;
            }
            if (lookup == 0) {
                // goto LABEL_129;
            }
            v146 = Object.lookup();
            // goto LABEL_129;
            v181 = env;
            if (Class.class == 0) {
                // goto LABEL_186;
            }
            v182 = NativeSupport.raw(a1, 3, Class.class, 0);
            v181 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_186;
            }
            NativeSupport.raw(a1, v182, 0, MethodHandles.Lookup.class);
            v181 = env;
            if (String.class == 0) {
                // goto LABEL_186;
            }
            NativeSupport.raw(a1, v182, 1, String.class);
            v181 = env;
            if (MethodType.class == 0) {
                // goto LABEL_186;
            }
            NativeSupport.raw(a1, v182, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_129;
            }
            v188 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_129;
            }
            // goto LABEL_129;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_129;
            }
            v190 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, "c");
                v146.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_129;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_129;
                }
                v196 = env;
                v483 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v181 = env;
                // label LABEL_186:
                v147 = NativeSupport.raw(a1);
                // goto LABEL_130;
                NativeSupport.raw(a1, v198, 0, v199);
                if (Long.class == 0) {
                    // goto LABEL_129;
                }
                v196 = env;
                v204 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v198[1] = v204;
                v198[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_129;
                }
                v208 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_129;
                }
                v181 = env;
                v210 = NativeSupport.raw(a1, 3, Object.class, 0, v198, v188);
                v210[0] = v146;
                v210[1] = "\u00ef";
                v210[2] = v208;
                if (InternalUtil.class == 0) {
                    // goto LABEL_129;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_129;
                }
                v481 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_129;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_129;
                }
                v481 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_129;
                }
                v216 = NewGlobalRef(v481);
                v481 = sub_46EF4360ED20(a1, 45890, v216);
                // label LABEL_64:
                v75 = env;
                if (Object.class == 0) {
                    v148 = NativeSupport.raw(a1);
                    v150 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_182;
                    }
                    if ((NativeSupport.raw(a1, v148, Pl.class)) == 0) {
                        if ((v148 instanceof Pl) == 0) {
                            // goto LABEL_183;
                        }
                        // goto LABEL_210;
                    }
                    // label LABEL_140:
                    if (((int)(NativeSupport.raw(45892, v481))) != 0) {
                        // goto LABEL_141;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_155;
                    }
                    if (lookup == 0) {
                        // goto LABEL_155;
                    }
                    v179 = Object.lookup();
                    // goto LABEL_155;
                    v162 = env;
                    if (Class.class == 0) {
                        // goto LABEL_206;
                    }
                    v218 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v162 = env;
                    // label LABEL_206:
                    v177 = NativeSupport.raw(a1);
                    // goto LABEL_207;
                    NativeSupport.raw(a1, v218, 2, v221);
                    if (methodType == 0) {
                        // goto LABEL_155;
                    }
                    v225 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_155;
                    }
                    // goto LABEL_155;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_155;
                    }
                    v227 = env;
                    if (self.findStatic == 0) {
                        v177 = NativeSupport.raw(a1);
                        // goto LABEL_207;
                    }
                    v468 = NativeSupport.raw(a1, "c");
                    v179.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_155;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_343;
                    }
                    v232 = env;
                    v233 = NativeSupport.raw(a1, 3, Class.class, 0, v468, v225);
                    v232 = env;
                    NativeSupport.raw(a1, v233, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_205;
                    }
                    v238 = env;
                    if (Long.TYPE == 0) {
                        v245 = NativeSupport.raw(a1);
                        // goto LABEL_401;
                    }
                    v240 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v233[1] = v240;
                    v233[2] = Long.TYPE;
                    // label LABEL_205:
                    // label LABEL_401:
                    v154 = env;
                    // goto LABEL_137;
                    v232 = env;
                    v448 = NativeSupport.raw(a1, 3, Object.class, 0, v233);
                    v448[0] = v179;
                    v448[1] = "A";
                    v448[2] = v244;
                    v481 = InternalUtil.invokeMethodHandle();
                    v481 = InternalUtil.spreadOf();
                    v454 = NewGlobalRef(v481);
                    v481 = sub_46EF4360ED20(a1, 45892, v454);
                    // label LABEL_141:
                    v162 = env;
                    v163 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v163[0] = v245;
                    v169 = Long.valueOf();
                    v163[1] = v169;
                    v170 = Long.valueOf();
                    v163[2] = v170;
                    v174 = InternalUtil.invokeSpread();
                    v176 = env;
                    if (NativeSupport.hasException()) {
                        v177 = NativeSupport.raw(a1);
                        // label LABEL_207:
                        v247 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_362;
                        }
                        v158 = NativeSupport.raw(a1, v177, Pl.class);
                        // goto LABEL_209;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        if (v174 != 0) {
                            Throw(v174);
                        } else {
                            v299 = env;
                            if (NullPointerException.class == 0) {
                                v177 = NativeSupport.raw(a1);
                                // goto LABEL_207;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                    }
                    // label LABEL_155:
                    v177 = NativeSupport.exceptionOccurred();
                    // goto LABEL_207;
                    // goto LABEL_206;
                    // goto LABEL_205;
                    v245 = NativeSupport.raw(a1);
                    // goto LABEL_401;
                }
                v76 = NativeSupport.raw(a1, 3, Object.class, 0);
                v76[0] = self;
                if (Long.class == 0) {
                    // goto LABEL_134;
                }
                if (Long.class == 0) {
                    // goto LABEL_134;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_134;
                }
                v82 = Long.valueOf();
                v76[1] = v82;
                if (NativeSupport.hasException()) {
                    // goto LABEL_129;
                }
                v83 = Long.valueOf();
                v76[2] = v83;
                if (NativeSupport.hasException()) {
                    // goto LABEL_129;
                }
                // label LABEL_134:
                v148 = NativeSupport.exceptionOccurred();
                v150 = env;
                if (Pl.class == 0) {
                    // goto LABEL_182;
                }
                if ((NativeSupport.raw(a1, v148, Pl.class)) == 0) {
                    v154 = env;
                    // label LABEL_137:
                    v158 = NativeSupport.raw(a1, v148, Pl.class);
                    // label LABEL_209:
                    if (v158 == 0) {
                        // goto LABEL_183;
                    }
                    // goto LABEL_210;
                }
                // goto LABEL_140;
                v87 = v85.method();
                v89 = v87.booleanValue();
                if (v89 == 0) {
                    return;
                }
                if (self == 0) {
                    v91 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_270;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_265;
                    }
                }
                if (hF.class == 0) {
                    // goto LABEL_271;
                }
                v91 = env;
                v92 = NativeSupport.raw(a1, self, self.A);
                if (NativeSupport.hasException()) {
                    // goto LABEL_265;
                }
                if (((int)(NativeSupport.raw(45895, v481))) != 0) {
                    // goto LABEL_83;
                }
                if (Object.class == 0) {
                    // goto LABEL_265;
                }
                if (lookup == 0) {
                    // goto LABEL_265;
                }
                v332 = Object.lookup();
                // goto LABEL_265;
                v334 = env;
                if (Class.class == 0) {
                    // goto LABEL_402;
                }
                v335 = NativeSupport.raw(a1, 3, Class.class, 0);
                v334 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_402;
                }
                NativeSupport.raw(a1, v335, 0, MethodHandles.Lookup.class);
                v334 = env;
                if (String.class == 0) {
                    // goto LABEL_402;
                }
                NativeSupport.raw(a1, v335, 1, String.class);
                v334 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_402;
                }
                NativeSupport.raw(a1, v335, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_265;
                }
                v341 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_265;
                }
                if (hF.class == 0) {
                    // goto LABEL_265;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_265;
                }
                v345 = env;
                if (self.findStatic != 0) {
                    NativeSupport.raw(a1, "c");
                    v332.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_265;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_265;
                    }
                    v350 = env;
                    v483 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                    v334 = env;
                    // label LABEL_402:
                    v301 = NativeSupport.raw(a1);
                    // goto LABEL_266;
                    NativeSupport.raw(a1, v352, 0, v353);
                    if (Long.class == 0) {
                        // goto LABEL_265;
                    }
                    v350 = env;
                    v357 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v352[1] = v357;
                    v352[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_265;
                    }
                    v361 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_265;
                    }
                    v334 = env;
                    v363 = NativeSupport.raw(a1, 3, Object.class, 0, v352, v341);
                    v363[0] = v332;
                    v363[1] = "\u00ef";
                    v363[2] = v361;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_265;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_265;
                    }
                    v481 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_265;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_265;
                    }
                    v481 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_265;
                    }
                    v369 = NewGlobalRef(v481);
                    v481 = sub_46EF4360ED20(a1, 45895, v369);
                    // label LABEL_83:
                    v94 = env;
                    if (Object.class == 0) {
                        v304 = NativeSupport.raw(a1);
                        // label LABEL_272:
                        v150 = env;
                        if ((NativeSupport.raw(a1, v304, Pl.class)) == 0) {
                            v326 = env;
                            // label LABEL_293:
                            v330 = NativeSupport.raw(a1, v304, Pl.class);
                            // goto LABEL_348;
                        }
                        // label LABEL_274:
                        if (((int)(NativeSupport.raw(45900, v481))) != 0) {
                            // goto LABEL_275;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_291;
                        }
                        if (lookup == 0) {
                            // goto LABEL_291;
                        }
                        v325 = Object.lookup();
                        // goto LABEL_291;
                        v308 = env;
                        if (Class.class == 0) {
                            // goto LABEL_345;
                        }
                        v371 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v308 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_345;
                        }
                        NativeSupport.raw(a1, v371, 0, MethodHandles.Lookup.class);
                        v308 = env;
                        if (String.class == 0) {
                            // goto LABEL_345;
                        }
                        NativeSupport.raw(a1, v371, 1, String.class);
                        v308 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_345;
                        }
                        NativeSupport.raw(a1, v371, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_291;
                        }
                        v378 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_291;
                        }
                        // goto LABEL_291;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_291;
                        }
                        v380 = env;
                        if (self.findStatic == 0) {
                            v323 = NativeSupport.raw(a1);
                            // goto LABEL_346;
                        }
                        v473 = NativeSupport.raw(a1, "c");
                        v325.findStatic();
                        if (NativeSupport.hasException()) {
                            // label LABEL_291:
                            v323 = NativeSupport.exceptionOccurred();
                            // goto LABEL_346;
                        }
                        v385 = env;
                        v386 = NativeSupport.raw(a1, 3, Class.class, 0, v473, v378);
                        v385 = env;
                        NativeSupport.raw(a1, v386, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_342;
                        }
                        v391 = env;
                        if (Long.TYPE == 0) {
                            v398 = NativeSupport.raw(a1);
                            // goto LABEL_421;
                        }
                        v393 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v386[1] = v393;
                        v386[2] = Long.TYPE;
                        // label LABEL_342:
                        // label LABEL_421:
                        v326 = env;
                        // goto LABEL_293;
                        v385 = env;
                        v459 = NativeSupport.raw(a1, 3, Object.class, 0, v386);
                        v459[0] = v325;
                        v459[1] = "A";
                        v459[2] = v397;
                        v481 = InternalUtil.invokeMethodHandle();
                        v481 = InternalUtil.spreadOf();
                        v465 = NewGlobalRef(v481);
                        v481 = sub_46EF4360ED20(a1, 45900, v465);
                        // label LABEL_275:
                        v308 = env;
                        v309 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v309[0] = v398;
                        if (Long.class == 0) {
                            // goto LABEL_291;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_291;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_291;
                        }
                        v315 = Long.valueOf();
                        v309[1] = v315;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_291;
                        }
                        v316 = Long.valueOf();
                        v309[2] = v316;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_291;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_291;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_291;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_291;
                        }
                        v320 = InternalUtil.invokeSpread();
                        v322 = env;
                        if (NativeSupport.hasException()) {
                            v323 = NativeSupport.raw(a1);
                            // goto LABEL_346;
                        }
                        if ((NativeSupport.raw(a1)) != 0) {
                            // goto LABEL_291;
                        }
                        if (v320 != 0) {
                            Throw(v320);
                            // goto LABEL_291;
                        }
                        v457 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_291;
                        v323 = NativeSupport.raw(a1);
                        // label LABEL_346:
                        v247 = env;
                        v330 = NativeSupport.raw(a1, v323, Pl.class);
                        // label LABEL_348:
                        if (v330 == 0) {
                            // goto LABEL_183;
                        }
                        // goto LABEL_349;
                        // label LABEL_362:
                        NativeSupport.raw(a1);
                        // goto LABEL_183;
                        // label LABEL_345:
                        v323 = NativeSupport.raw(a1);
                        // goto LABEL_346;
                        // goto LABEL_342;
                        v398 = NativeSupport.raw(a1);
                        // goto LABEL_421;
                        // label LABEL_343:
                        v260 = NativeSupport.exceptionOccurred();
                        // goto LABEL_221;
                        // goto LABEL_182;
                    }
                    v96 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v96[0] = v92;
                    v102 = Long.valueOf();
                    v96[1] = v102;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_265;
                    }
                    v103 = Long.valueOf();
                    v96[2] = v103;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_265;
                    }
                    v107 = InternalUtil.invokeSpread();
                    v109 = v107.booleanValue();
                    if (v109 == 0) {
                        return;
                    }
                    // goto LABEL_18;
                    // goto LABEL_265;
                    // goto LABEL_271;
                    // label LABEL_265:
                    v301 = NativeSupport.exceptionOccurred();
                    // goto LABEL_266;
                    // label LABEL_271:
                    v304 = NativeSupport.exceptionOccurred();
                    // goto LABEL_272;
                    // goto LABEL_402;
                    v301 = NativeSupport.raw(a1);
                } else {
                    v301 = NativeSupport.raw(a1);
                }
                // label LABEL_266:
                v150 = env;
                if ((NativeSupport.raw(a1, v301, Pl.class)) == 0) {
                    if ((v301 instanceof Pl) == 0) {
                        // goto LABEL_183;
                    }
                    // label LABEL_349:
                    if (((int)(NativeSupport.raw(45903, v481))) == 0) {
                        v413 = Object.lookup();
                        return;
                        v415 = new Class[3];
                        v415[0] = MethodHandles.Lookup.class;
                        v415[1] = String.class;
                        v415[2] = MethodType.class;
                        v422 = MethodType.methodType();
                        return;
                        v413.findStatic();
                        return;
                        v427 = new Class[3];
                        v430 = env;
                        NativeSupport.raw(a1, v427, 0, Object.class);
                        v427[1] = Long.TYPE;
                        v427[2] = Long.TYPE;
                        v438 = MethodType.methodType();
                        v440 = new Object[3];
                        v440[0] = v413;
                        v440[1] = "A";
                        v440[2] = v438;
                        v481 = InternalUtil.invokeMethodHandle();
                        v481 = InternalUtil.spreadOf();
                        v446 = NewGlobalRef(v481);
                        v481 = sub_46EF4360ED20(a1, 45903, v446);
                    }
                    v401 = new Object[3];
                    v401[0] = v301;
                    v407 = Long.valueOf();
                    v401[1] = v407;
                    v408 = Long.valueOf();
                    v401[2] = v408;
                    v260 = InternalUtil.invokeSpread();
                    if (v260 == 0) {
                        // label LABEL_255:
                        return;
                    }
                    // goto LABEL_221;
                }
                // goto LABEL_274;
                // goto LABEL_182;
                // label LABEL_270:
                v304 = NativeSupport.raw(a1);
                // goto LABEL_272;
                // goto LABEL_129;
                // goto LABEL_134;
                // label LABEL_129:
                v147 = NativeSupport.exceptionOccurred();
                // goto LABEL_130;
                // goto LABEL_186;
                v147 = NativeSupport.raw(a1);
            } else {
                v147 = NativeSupport.raw(a1);
            }
            // label LABEL_130:
            v150 = env;
            if ((NativeSupport.raw(a1, v147, Pl.class)) == 0) {
                if ((v147 instanceof Pl) == 0) {
                    // goto LABEL_183;
                }
                // label LABEL_210:
                if (((int)(NativeSupport.raw(45894, v481))) == 0) {
                    v262 = Object.lookup();
                    return;
                    v264 = new Class[3];
                    v264[0] = MethodHandles.Lookup.class;
                    v264[1] = String.class;
                    v264[2] = MethodType.class;
                    v271 = MethodType.methodType();
                    return;
                    v262.findStatic();
                    return;
                    v276 = new Class[3];
                    v279 = env;
                    NativeSupport.raw(a1, v276, 0, Object.class);
                    v276[1] = Long.TYPE;
                    v276[2] = Long.TYPE;
                    v287 = MethodType.methodType();
                    v289 = new Object[3];
                    v289[0] = v262;
                    v289[1] = "A";
                    v289[2] = v287;
                    v481 = InternalUtil.invokeMethodHandle();
                    v481 = InternalUtil.spreadOf();
                    v295 = NewGlobalRef(v481);
                    v481 = sub_46EF4360ED20(a1, 45894, v295);
                }
                v249 = new Object[3];
                v249[0] = v147;
                v255 = Long.valueOf();
                v249[1] = v255;
                v256 = Long.valueOf();
                v249[2] = v256;
                v260 = InternalUtil.invokeSpread();
                if (v260 == 0) {
                    // goto LABEL_255;
                }
                // label LABEL_221:
                Throw(v260);
                return;
            }
            // goto LABEL_140;
            // label LABEL_182:
            NativeSupport.raw(a1);
            // label LABEL_183:
            Throw(v147);
            return;
        }
        // label LABEL_18:
        if (((int)(NativeSupport.raw(45904, v481))) == 0) {
            v111 = Object.lookup();
            return;
            v113 = new Class[3];
            v113[0] = MethodHandles.Lookup.class;
            v113[1] = String.class;
            v113[2] = MethodType.class;
            v120 = MethodType.methodType();
            return;
            v111.findStatic();
            v129 = new Class[2];
            v129[0] = Integer.TYPE;
            v129[1] = Long.TYPE;
            v136 = MethodType.methodType();
            v138 = new Object[3];
            v138[0] = v111;
            v138[1] = aWd;
            v138[2] = v136;
            v481 = InternalUtil.invokeMethodHandle();
            v481 = InternalUtil.spreadOf();
            v144 = NewGlobalRef(v481);
            v481 = sub_46EF4360ED20(a1, 45904, v144);
        }
        v22 = new Object[2];
        v26 = Integer.valueOf();
        v22[0] = v26;
        v30 = Long.valueOf();
        v22[1] = v30;
        v34 = InternalUtil.invokeSpread();
        v36 = v34.intValue();
        self.X = v36;
    }

    // native EA: 0x46ef39f1eac0  ((La/Yo;)V)
    // lift confidence: low
    public void U(Yo arg0) {
        // assembly fallback; JNI calls observed: GetStaticLongField, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, NewObjectArray, SetObjectArrayElement, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, NewObjectArray, SetObjectArrayElement, SetObjectArrayElement
        return;
    }

    // native EA: 0x46ef39f36370  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void l(Object[] arg0) {
            byte v11;
            int v14;
            byte v17;
            long v20;
            long v25;
            long v26;
            long v28;
            long v33;
            long v34;
            long v38;
            long v40;
            long v46;
            long v47;
            long v51;
            long v53;
            long v57;
            long v62;
            long v63;
            long v67;
            long v75;
            long v78;
            long v83;
            long v87;
            long v93;
            long v96;
            long v98;
            long v104;
            long v107;
            long v110;
            long v118;
            long v121;
            long v129;
            long v131;
            long v135;
            long v141;
            long v147;
            long v151;
            long v159;
            long v164;
            long v167;
            long v170;
            long v180;
            long v184;
            long v192;
            long v194;
            long v198;
            long v214;
            long v215;
            long v216;
            long v217;
            long v218;
            long v220;
            int v222;
            long v223;
            long v226;

        v226 = 1;
        if (arg0 == 0) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // goto LABEL_5;
        }
        v11 = arg0[1] instanceof Integer;
        if (v11 == 0) {
            // label LABEL_5:
            return;
        }
        if (arg0[1] == 0) {
            // goto LABEL_62;
        }
        v14 = arg0[1].intValue();
        if (arg0.length <= 0) {
            // goto LABEL_62;
        }
        v17 = arg0[0] instanceof Long;
        if (v17 == 0) {
            // label LABEL_62:
            // goto LABEL_63;
        }
        if (arg0[0] == 0) {
            // goto LABEL_67;
        }
        v20 = arg0[0].longValue();
        v25 = v20 ^ hF.a;
        v26 = v25 ^ 0x29B6E607A8B9;
        v222 = v25 ^ 0xE607A8B9;
        v226 = ((int)v25) ^ 0xE607A8B9;
        if (((int)(NativeSupport.raw(45906, v215))) == 0) {
            v216 = Object.lookup();
            return;
            v75 = new Class[3];
            v78 = env;
            NativeSupport.raw(a1, v75, 0, MethodHandles.Lookup.class);
            v75[1] = String.class;
            v75[2] = MethodType.class;
            v83 = MethodType.methodType();
            v216 = v216.findStatic();
            return;
            v87 = new Class[2];
            v93 = GetStaticObjectField(Long.class);
            v87[0] = v93;
            v87[1] = Long.TYPE;
            v96 = MethodType.methodType();
            v98 = new Object[3];
            v98[0] = v216;
            v98[1] = "A";
            v98[2] = v96;
            v215 = InternalUtil.invokeMethodHandle();
            v215 = InternalUtil.spreadOf();
            v104 = NewGlobalRef(v215);
            v215 = sub_46EF4360ED20(a1, 45906, v104);
        }
        v28 = new Object[2];
        v33 = Long.valueOf();
        v28[0] = v33;
        v34 = Long.valueOf();
        v28[1] = v34;
        v38 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(45907, v215))) == 0) {
            v216 = Object.lookup();
            v107 = new Class[3];
            v110 = env;
            NativeSupport.raw(a1, v107, 0, MethodHandles.Lookup.class);
            v107[1] = String.class;
            v107[2] = MethodType.class;
            v214 = MethodType.methodType();
            return;
            v214 = v216.findStatic();
            v118 = new Class[3];
            v121 = env;
            NativeSupport.raw(a1, v118, 0, Object.class);
            v118[1] = Long.TYPE;
            v118[2] = Long.TYPE;
            v129 = MethodType.methodType();
            v131 = new Object[3];
            v131[0] = v216;
            v131[1] = "\u00ef";
            v131[2] = v129;
            v215 = InternalUtil.invokeMethodHandle();
            v215 = InternalUtil.spreadOf();
            v135 = NewGlobalRef(v215);
            v215 = sub_46EF4360ED20(a1, 45907, v135);
        }
        v40 = new Object[3];
        v40[0] = v38;
        v46 = Long.valueOf();
        v40[1] = v46;
        v47 = Long.valueOf();
        v40[2] = v47;
        v51 = InternalUtil.invokeSpread();
        v226 = (int)(v26 >>> 32);
        if (((int)(NativeSupport.raw(45908, v215))) == 0) {
            v216 = Object.lookup();
            v141 = env;
            v214 = NativeSupport.raw(a1, Void.class);
            v218 = new Class[0];
            v218 = MethodType.methodType();
            v147 = new Class[3];
            v151 = env;
            NativeSupport.raw(a1, v147, 0, Long.TYPE);
            v147[1] = Integer.TYPE;
            v147[2] = Integer.TYPE;
            v159 = MethodType.methodType();
            v220 = MethodHandleNatives.linkMethodHandleConstant();
            v164 = new Class[0];
            v223 = MethodType.methodType();
            v167 = new Class[6];
            v170 = env;
            NativeSupport.raw(a1, v167, 0, MethodHandles.Lookup.class);
            v167[1] = String.class;
            v167[2] = MethodType.class;
            v167[3] = MethodType.class;
            v167[4] = MethodHandle.class;
            v167[5] = MethodType.class;
            v217 = MethodType.methodType();
            v217 = v216.findStatic();
            v180 = new Class[4];
            v180[0] = hF.class;
            v184 = env;
            NativeSupport.raw(a1, v180, 1, Long.TYPE);
            v180[2] = Integer.TYPE;
            v180[3] = Integer.TYPE;
            v192 = MethodType.methodType();
            v194 = new Object[6];
            v194[0] = v216;
            v194[1] = "run";
            v194[2] = v192;
            v194[3] = v218;
            v194[4] = v220;
            v194[5] = v223;
            v215 = InternalUtil.invokeMethodHandle();
            v215 = InternalUtil.spreadOf();
            v198 = NewGlobalRef(v215);
            v215 = sub_46EF4360ED20(a1, 45908, v198);
        }
        v53 = new Object[4];
        v53[0] = self;
        v57 = Long.valueOf();
        v53[1] = v57;
        v62 = Integer.valueOf();
        v53[2] = v62;
        v63 = Integer.valueOf();
        v53[3] = v63;
        v67 = InternalUtil.invokeSpread();
        if (v51 != 0) {
            v51.execute(v67);
            return;
        }
        // label LABEL_67:
        // label LABEL_63:
    }

    // native EA: 0x46ef39f38980  ((JLa/YW;)Z)
    // lift confidence: low
    private boolean y(long arg0, YW arg1) {
        // assembly fallback; JNI calls observed: GetStaticLongField, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, NewObjectArray, SetObjectArrayElement, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, NewObjectArray, SetObjectArrayElement, SetObjectArrayElement
        return false;
    }

    // native EA: 0x46ef39f4bac0  ((La/Y5;)V)
    // lift confidence: low
    public void K(Y5 arg0) {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v24;
            long v25;
            long v31;
            long v32;
            long v34;
            long v36;
            long v40;
            long v41;
            long v47;
            long v48;
            long v52;
            long v54;
            long v55;
            long v60;
            long v61;
            long v62;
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
            long v104;
            byte v109;
            long v111;
            long v114;
            long v115;
            long v121;
            long v122;
            long v126;
            long v128;
            long v129;
            long v131;
            long v132;
            long v138;
            long v140;
            long v146;
            long v148;
            long v149;
            long v154;
            long v158;
            long v160;
            long v166;
            long v168;
            long v171;
            long v175;
            long v177;
            long v183;
            long v184;
            long v189;
            long v191;
            long v194;
            long v195;
            long v197;
            long v199;
            long v204;
            long v205;
            long v209;
            long v211;
            long v213;
            long v220;
            long v225;
            long v234;
            long v236;
            long v242;
            long v245;
            long v246;
            byte v249;
            long v251;
            long v252;
            long v254;
            long v256;
            long v257;
            long v263;
            long v265;
            long v272;
            long v273;
            long v278;
            long v282;
            long v284;
            long v290;
            long v294;
            long v295;
            long v301;
            long v302;
            long v306;
            long v308;
            long v309;
            long v311;
            long v314;
            long v318;
            long v320;
            long v326;
            long v327;
            long v332;
            long v334;
            long v337;
            long v338;
            long v341;
            long v342;
            long v348;
            long v349;
            long v353;
            long v355;
            long v356;
            long v358;
            long v361;
            long v365;
            long v367;
            long v373;
            long v374;
            long v379;
            long v381;
            long v384;
            long v385;
            long v388;
            long v389;
            long v395;
            long v396;
            long v400;
            long v402;
            long v403;
            long v405;
            long v411;
            long v415;
            long v422;
            long v424;
            long v430;
            long v431;
            long v436;
            long v438;
            long v441;
            long v442;
            long v444;
            long v446;
            long v448;
            long v450;
            long v456;
            long v459;
            long v465;
            long v467;
            long v469;
            long v475;
            long v482;
            long v483;
            long v489;
            long v492;
            long v495;
            long v497;
            long v504;
            long v512;
            long v518;
            long v521;
            long v523;
            long v529;
            long v531;
            long v537;
            long v538;
            long v542;
            long v548;
            long v553;
            long v554;
            long v558;
            long v560;
            long v562;
            long v569;
            long v574;
            long v583;
            long v585;
            long v591;
            long v595;
            long v597;
            long v598;
            long v601;
            long v604;
            long v606;
            long v613;
            long v615;
            long v621;
            long v626;
            long v628;
            long v634;
            long v636;
            long v642;
            long v643;
            long v644;
            long v648;
            long v654;
            long v655;
            long v659;
            long v661;
            long v665;
            long v670;
            long v671;
            long v675;
            long v680;
            long v682;
            long v689;
            long v697;
            long v706;
            long v708;
            long v714;
            long v717;
            long v721;
            long v727;
            long v728;
            long v732;
            byte v733;
            long v735;
            long v736;
            long v739;
            long v746;
            long v748;
            long v754;
            long v755;
            long v760;
            long v762;
            long v765;
            long v767;
            long v773;
            long v776;
            long v781;
            long v782;
            long v786;
            long v788;
            long v790;
            long v797;
            long v802;
            long v811;
            long v813;
            long v819;
            long v821;
            long v823;
            byte v826;
            long v828;
            long v830;
            long v834;
            long v838;
            long v840;
            long v842;
            long v845;
            long v855;
            Object[] v856 = new Object[4];
            long v857;
            long v860;
            long v861;

        v8 = hF.a ^ 0x738FF39B4BC6;
        if (((int)(NativeSupport.raw(45936, v857))) == 0) {
            v67 = Object.lookup();
            return;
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
            v95[1] = "A";
            v95[2] = v93;
            v857 = InternalUtil.invokeMethodHandle();
            v857 = InternalUtil.spreadOf();
            v101 = NewGlobalRef(v857);
            v857 = sub_46EF4360ED20(a1, 45936, v101);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v855 = v20.intValue();
        if (v855 != 0) {
            if (((int)(NativeSupport.raw(45937, v857))) != 0) {
                // goto LABEL_19;
            }
            if (Object.class == 0) {
                // goto LABEL_93;
            }
            if (lookup == 0) {
                // goto LABEL_93;
            }
            v103 = Object.lookup();
            // goto LABEL_93;
            v131 = env;
            if (Class.class == 0) {
                // goto LABEL_150;
            }
            v132 = NativeSupport.raw(a1, 3, Class.class, 0);
            v131 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_150;
            }
            NativeSupport.raw(a1, v132, 0, MethodHandles.Lookup.class);
            v131 = env;
            if (String.class == 0) {
                // goto LABEL_150;
            }
            NativeSupport.raw(a1, v132, 1, String.class);
            v131 = env;
            if (MethodType.class == 0) {
                // goto LABEL_150;
            }
            NativeSupport.raw(a1, v132, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_93;
            }
            v138 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_93;
            }
            // goto LABEL_93;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_93;
            }
            v140 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, "c");
                v103.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_93;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_93;
                }
                v146 = env;
                v861 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v131 = env;
                // label LABEL_150:
                v104 = NativeSupport.raw(a1);
                // goto LABEL_94;
                NativeSupport.raw(a1, v148, 0, v149);
                if (Long.class == 0) {
                    // goto LABEL_93;
                }
                v146 = env;
                v154 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v148[1] = v154;
                v148[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_93;
                }
                v158 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_93;
                }
                v131 = env;
                v160 = NativeSupport.raw(a1, 3, Object.class, 0, v148, v138);
                v160[0] = v103;
                v160[1] = "\u00ef";
                v160[2] = v158;
                if (InternalUtil.class == 0) {
                    // goto LABEL_93;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_93;
                }
                v857 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_93;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_93;
                }
                v857 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_93;
                }
                v166 = NewGlobalRef(v857);
                v857 = sub_46EF4360ED20(a1, 45937, v166);
                // label LABEL_19:
                v24 = env;
                if (Object.class == 0) {
                    v62 = NativeSupport.raw(a1);
                    v111 = env;
                    if (Pl.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_833;
                    }
                    if ((NativeSupport.raw(a1, v62, Pl.class)) == 0) {
                        if ((v62 instanceof Pl) == 0) {
                            // goto LABEL_833;
                        }
                        // label LABEL_174:
                        // label LABEL_175:
                        if (((int)(NativeSupport.raw(45944, v857))) == 0) {
                            v211 = Object.lookup();
                            return;
                            v213 = new Class[3];
                            v213[0] = MethodHandles.Lookup.class;
                            v213[1] = String.class;
                            v213[2] = MethodType.class;
                            v220 = MethodType.methodType();
                            return;
                            v211.findStatic();
                            return;
                            v225 = new Class[3];
                            v225[0] = Object.class;
                            v225[1] = Long.TYPE;
                            v225[2] = Long.TYPE;
                            v234 = MethodType.methodType();
                            v236 = new Object[3];
                            v236[0] = v211;
                            v236[1] = "A";
                            v236[2] = v234;
                            v857 = InternalUtil.invokeMethodHandle();
                            v857 = InternalUtil.spreadOf();
                            v242 = NewGlobalRef(v857);
                            v857 = sub_46EF4360ED20(a1, 45944, v242);
                        }
                        v199 = new Object[3];
                        v199[0] = v62;
                        v204 = Long.valueOf();
                        v199[1] = v204;
                        v205 = Long.valueOf();
                        v199[2] = v205;
                        v209 = InternalUtil.invokeSpread();
                        if (v209 == 0) {
                            // goto LABEL_217;
                        }
                        // goto LABEL_186;
                    }
                    // goto LABEL_103;
                }
                v25 = NativeSupport.raw(a1, 3, Object.class, 0);
                v25[0] = v209;
                if (Long.class == 0) {
                    // goto LABEL_98;
                }
                if (Long.class == 0) {
                    // goto LABEL_98;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_98;
                }
                v31 = Long.valueOf();
                v25[1] = v31;
                if (NativeSupport.hasException()) {
                    // goto LABEL_93;
                }
                v32 = Long.valueOf();
                v25[2] = v32;
                if (NativeSupport.hasException()) {
                    // goto LABEL_93;
                }
                // label LABEL_98:
                v62 = NativeSupport.exceptionOccurred();
                v64 = env;
                if (Pl.class == 0) {
                    // goto LABEL_815;
                }
                if ((NativeSupport.raw(a1, v62, Pl.class)) == 0) {
                    v109 = v62 instanceof Pl;
                    // label LABEL_173:
                    if (v109 == 0) {
                        // goto LABEL_833;
                    }
                    // goto LABEL_174;
                }
                // label LABEL_103:
                if (((int)(NativeSupport.raw(45941, v857))) != 0) {
                    // goto LABEL_104;
                }
                // label LABEL_120:
                v129 = NativeSupport.exceptionOccurred();
                // label LABEL_171:
                v197 = env;
                if (Pl.class == 0) {
                    // goto LABEL_832;
                }
                v109 = NativeSupport.raw(a1, v129, Pl.class);
                // goto LABEL_173;
                v114 = env;
                if (Class.class == 0) {
                    // goto LABEL_170;
                }
                v168 = NativeSupport.raw(a1, 3, Class.class, 0);
                v114 = env;
                // label LABEL_170:
                v129 = NativeSupport.raw(a1);
                // goto LABEL_171;
                NativeSupport.raw(a1, v168, 2, v171);
                if (methodType == 0) {
                    // goto LABEL_120;
                }
                v175 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_120;
                }
                // goto LABEL_120;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_120;
                }
                v177 = env;
                if (self.findStatic == 0) {
                    v129 = NativeSupport.raw(a1);
                    // goto LABEL_171;
                }
                v834 = NativeSupport.raw(a1, "c");
                v128.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_120;
                }
                if (Pl.class == 0) {
                    // goto LABEL_755;
                }
                v183 = env;
                v184 = NativeSupport.raw(a1, 3, Class.class, 0, v834, v175);
                v183 = env;
                NativeSupport.raw(a1, v184, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_169;
                }
                v189 = env;
                if (Long.TYPE == 0) {
                    v195 = NativeSupport.raw(a1);
                    // goto LABEL_375;
                }
                v191 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v184[1] = v191;
                v184[2] = Long.TYPE;
                // label LABEL_169:
                // label LABEL_375:
                if ((v195 instanceof Pl) == 0) {
                    // goto LABEL_826;
                }
                // goto LABEL_175;
                v183 = env;
                v405 = NativeSupport.raw(a1, 3, Object.class, 0, v184);
                v405[0] = v128;
                v405[1] = "A";
                v405[2] = v194;
                v857 = InternalUtil.invokeMethodHandle();
                v857 = InternalUtil.spreadOf();
                v411 = NewGlobalRef(v857);
                v857 = sub_46EF4360ED20(a1, 45941, v411);
                // label LABEL_104:
                v114 = env;
                v115 = NativeSupport.raw(a1, 3, Object.class, 0);
                v115[0] = v195;
                v121 = Long.valueOf();
                v115[1] = v121;
                v122 = Long.valueOf();
                v115[2] = v122;
                v126 = InternalUtil.invokeSpread();
                if (v126 != 0) {
                    Throw();
                } else {
                    v245 = env;
                    if (NullPointerException.class == 0) {
                        v129 = NativeSupport.raw(a1);
                        // goto LABEL_171;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_120;
                // goto LABEL_170;
                // goto LABEL_169;
                v195 = NativeSupport.raw(a1);
                // goto LABEL_375;
                v36 = v34.method();
                v855 = (int)(v36.booleanValue());
                if (((int)v855) == 0) {
                    return;
                }
                if (self == 0) {
                    v251 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_259;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_228;
                    }
                }
                if (hF.class == 0) {
                    // goto LABEL_221;
                }
                if (self.A == 0) {
                    // goto LABEL_221;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_228;
                }
                if (((int)(NativeSupport.raw(45945, v857))) != 0) {
                    // label LABEL_38:
                    v40 = env;
                    if (Object.class == 0) {
                        v246 = NativeSupport.raw(a1);
                        // label LABEL_222:
                        v64 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_815;
                        }
                        if ((NativeSupport.raw(a1, v246, Pl.class)) == 0) {
                            v249 = v246 instanceof Pl;
                            // label LABEL_305:
                            if (v249 == 0) {
                                // goto LABEL_833;
                            }
                            // goto LABEL_306;
                        }
                        // label LABEL_262:
                        if (((int)(NativeSupport.raw(45950, v857))) != 0) {
                            // goto LABEL_263;
                        }
                        // label LABEL_279:
                        v309 = NativeSupport.exceptionOccurred();
                        // label LABEL_303:
                        v197 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_832;
                        }
                        v249 = NativeSupport.raw(a1, v309, Pl.class);
                        // goto LABEL_305;
                        v294 = env;
                        if (Class.class == 0) {
                            // goto LABEL_302;
                        }
                        v311 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v294 = env;
                        // label LABEL_302:
                        v309 = NativeSupport.raw(a1);
                        // goto LABEL_303;
                        NativeSupport.raw(a1, v311, 2, v314);
                        if (methodType == 0) {
                            // goto LABEL_279;
                        }
                        v318 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_279;
                        }
                        // goto LABEL_279;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_279;
                        }
                        v320 = env;
                        if (self.findStatic == 0) {
                            v309 = NativeSupport.raw(a1);
                            // goto LABEL_303;
                        }
                        v838 = NativeSupport.raw(a1, "c");
                        v308.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_279;
                        }
                        if (Pl.class == 0) {
                            // goto LABEL_755;
                        }
                        v326 = env;
                        v327 = NativeSupport.raw(a1, 3, Class.class, 0, v838, v318);
                        v326 = env;
                        NativeSupport.raw(a1, v327, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_301;
                        }
                        v332 = env;
                        if (Long.TYPE == 0) {
                            v338 = NativeSupport.raw(a1);
                            // goto LABEL_418;
                        }
                        v334 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v327[1] = v334;
                        v327[2] = Long.TYPE;
                        // label LABEL_301:
                        // label LABEL_418:
                        if ((v338 instanceof Pl) == 0) {
                            // goto LABEL_826;
                        }
                        // label LABEL_307:
                        if (((int)(NativeSupport.raw(45953, v857))) != 0) {
                            // goto LABEL_308;
                        }
                        // label LABEL_324:
                        v356 = NativeSupport.exceptionOccurred();
                        // label LABEL_345:
                        v197 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_832;
                        }
                        if ((NativeSupport.raw(a1, v356, Pl.class)) == 0) {
                            // goto LABEL_833;
                        }
                        // goto LABEL_347;
                        v341 = env;
                        if (Class.class == 0) {
                            // goto LABEL_344;
                        }
                        v358 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v341 = env;
                        // label LABEL_344:
                        v356 = NativeSupport.raw(a1);
                        // goto LABEL_345;
                        NativeSupport.raw(a1, v358, 2, v361);
                        if (methodType == 0) {
                            // goto LABEL_324;
                        }
                        v365 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_324;
                        }
                        // goto LABEL_324;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_324;
                        }
                        v367 = env;
                        if (self.findStatic == 0) {
                            v356 = NativeSupport.raw(a1);
                            // goto LABEL_345;
                        }
                        v840 = NativeSupport.raw(a1, "c");
                        v355.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_324;
                        }
                        if (Pl.class == 0) {
                            // goto LABEL_755;
                        }
                        v373 = env;
                        v374 = NativeSupport.raw(a1, 3, Class.class, 0, v840, v365);
                        v373 = env;
                        NativeSupport.raw(a1, v374, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_343;
                        }
                        v379 = env;
                        if (Long.TYPE == 0) {
                            v385 = NativeSupport.raw(a1);
                            // goto LABEL_428;
                        }
                        v381 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v374[1] = v381;
                        v374[2] = Long.TYPE;
                        // label LABEL_343:
                        // label LABEL_428:
                        if ((v385 instanceof Pl) == 0) {
                            // goto LABEL_826;
                        }
                        // label LABEL_348:
                        if (((int)(NativeSupport.raw(45954, v857))) != 0) {
                            // goto LABEL_349;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_365;
                        }
                        if (lookup == 0) {
                            // goto LABEL_365;
                        }
                        v402 = Object.lookup();
                        // goto LABEL_365;
                        v388 = env;
                        if (Class.class == 0) {
                            // goto LABEL_524;
                        }
                        v415 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v388 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_524;
                        }
                        NativeSupport.raw(a1, v415, 0, MethodHandles.Lookup.class);
                        v388 = env;
                        if (String.class == 0) {
                            // goto LABEL_524;
                        }
                        NativeSupport.raw(a1, v415, 1, String.class);
                        v388 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_524;
                        }
                        NativeSupport.raw(a1, v415, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_365;
                        }
                        v422 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_365;
                        }
                        // goto LABEL_365;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_365;
                        }
                        v424 = env;
                        v842 = NativeSupport.raw(a1, "c");
                        v402.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_365;
                        }
                        v430 = env;
                        v431 = NativeSupport.raw(a1, 3, Class.class, 0, v842, v422);
                        v430 = env;
                        NativeSupport.raw(a1, v431, 0, Object.class);
                        if (Long.class == 0) {
                            // label LABEL_395:
                            v442 = NativeSupport.exceptionOccurred();
                            // goto LABEL_440;
                        }
                        v436 = env;
                        if (Long.TYPE == 0) {
                            v442 = NativeSupport.raw(a1);
                            // goto LABEL_440;
                        }
                        v438 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v431[1] = v438;
                        v431[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_395;
                        }
                        v441 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_395;
                        }
                        v430 = env;
                        v469 = NativeSupport.raw(a1, 3, Object.class, 0, v431);
                        v469[0] = v402;
                        v469[1] = "A";
                        v469[2] = v441;
                        v857 = InternalUtil.invokeMethodHandle();
                        v857 = InternalUtil.spreadOf();
                        v475 = NewGlobalRef(v857);
                        v857 = sub_46EF4360ED20(a1, 45954, v475);
                        // label LABEL_349:
                        v388 = env;
                        v389 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v389[0] = v385;
                        if (Long.class == 0) {
                            // goto LABEL_365;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_365;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_365;
                        }
                        v395 = Long.valueOf();
                        v389[1] = v395;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_365;
                        }
                        v396 = Long.valueOf();
                        v389[2] = v396;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_365;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_365;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_365;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_365;
                        }
                        v400 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_365;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_365;
                        }
                        if (v400 != 0) {
                            Throw();
                            // label LABEL_365:
                            v403 = NativeSupport.exceptionOccurred();
                            // goto LABEL_525;
                        }
                        v448 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_365;
                        // goto LABEL_571;
                        // label LABEL_524:
                        v403 = NativeSupport.raw(a1);
                        // goto LABEL_525;
                        // goto LABEL_395;
                        v442 = NativeSupport.raw(a1);
                        // label LABEL_440:
                        if ((v442 instanceof Pl) != 0) {
                            // label LABEL_528:
                            if (((int)(NativeSupport.raw(45958, v857))) == 0) {
                                v560 = Object.lookup();
                                return;
                                v562 = new Class[3];
                                v562[0] = MethodHandles.Lookup.class;
                                v562[1] = String.class;
                                v562[2] = MethodType.class;
                                v569 = MethodType.methodType();
                                return;
                                v560.findStatic();
                                return;
                                v574 = new Class[3];
                                v574[0] = Object.class;
                                v574[1] = Long.TYPE;
                                v574[2] = Long.TYPE;
                                v583 = MethodType.methodType();
                                v585 = new Object[3];
                                v585[0] = v560;
                                v585[1] = "A";
                                v585[2] = v583;
                                v857 = InternalUtil.invokeMethodHandle();
                                v857 = InternalUtil.spreadOf();
                                v591 = NewGlobalRef(v857);
                                v857 = sub_46EF4360ED20(a1, 45958, v591);
                            }
                            v548 = new Object[3];
                            v548[0] = v442;
                            v553 = Long.valueOf();
                            v548[1] = v553;
                            v554 = Long.valueOf();
                            v548[2] = v554;
                            v558 = InternalUtil.invokeSpread();
                            if (v558 != 0) {
                                // goto LABEL_186;
                            }
                            // label LABEL_217:
                            return;
                        }
                        // label LABEL_826:
                        Throw(v442);
                        return;
                        // goto LABEL_755;
                        // label LABEL_568:
                        v403 = NativeSupport.raw(a1);
                        // goto LABEL_525;
                        v373 = env;
                        v459 = NativeSupport.raw(a1, 3, Object.class, 0, v374);
                        v459[0] = v355;
                        v459[1] = "A";
                        v459[2] = v384;
                        v857 = InternalUtil.invokeMethodHandle();
                        v857 = InternalUtil.spreadOf();
                        v465 = NewGlobalRef(v857);
                        v857 = sub_46EF4360ED20(a1, 45953, v465);
                        // label LABEL_308:
                        v341 = env;
                        v342 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v342[0] = v558;
                        v348 = Long.valueOf();
                        v342[1] = v348;
                        v349 = Long.valueOf();
                        v342[2] = v349;
                        v353 = InternalUtil.invokeSpread();
                        if (v353 != 0) {
                            Throw();
                        } else {
                            v446 = env;
                            if (NullPointerException.class == 0) {
                                v356 = NativeSupport.raw(a1);
                                // goto LABEL_345;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_324;
                        // goto LABEL_344;
                        // goto LABEL_343;
                        v385 = NativeSupport.raw(a1);
                        // goto LABEL_428;
                        v326 = env;
                        v450 = NativeSupport.raw(a1, 3, Object.class, 0, v327);
                        v450[0] = v308;
                        v450[1] = "A";
                        v450[2] = v337;
                        v857 = InternalUtil.invokeMethodHandle();
                        v857 = InternalUtil.spreadOf();
                        v456 = NewGlobalRef(v857);
                        v857 = sub_46EF4360ED20(a1, 45950, v456);
                        // label LABEL_263:
                        v294 = env;
                        v295 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v295[0] = v353;
                        v301 = Long.valueOf();
                        v295[1] = v301;
                        v302 = Long.valueOf();
                        v295[2] = v302;
                        v306 = InternalUtil.invokeSpread();
                        if (v306 != 0) {
                            Throw();
                        } else {
                            v444 = env;
                            if (NullPointerException.class == 0) {
                                v309 = NativeSupport.raw(a1);
                                // goto LABEL_303;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // goto LABEL_279;
                        // goto LABEL_302;
                        // goto LABEL_301;
                        v338 = NativeSupport.raw(a1);
                        // goto LABEL_418;
                    }
                    v41 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v41[0] = v306;
                    v47 = Long.valueOf();
                    v41[1] = v47;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_228;
                    }
                    v48 = Long.valueOf();
                    v41[2] = v48;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_228;
                    }
                    v52 = InternalUtil.invokeSpread();
                    v855 = (int)(v52.booleanValue());
                    v54 = hF.a ^ 0xCCDA2A4EDDA;
                    v55 = hF.a ^ 0x3C50EBA94842;
                    if (((int)v855) == 0) {
                        // goto LABEL_572;
                    }
                    v60 = env;
                    if (Long.valueOf == 0) {
                        v467 = NativeSupport.raw(a1);
                        // label LABEL_810:
                        v64 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_815;
                        }
                        if ((NativeSupport.raw(a1, v467, Pl.class)) != 0) {
                            // label LABEL_347:
                            // goto LABEL_348;
                        }
                        v826 = v467 instanceof Pl;
                        // label LABEL_813:
                        if (v826 == 0) {
                            // goto LABEL_833;
                        }
                        // goto LABEL_527;
                    }
                    if ((NativeSupport.hasException()) || (, v61 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2), , , hF.a ^ 0x722F487D2B76[0] = /*value unresolved*/ null, NativeSupport.hasException())) {
                        // label LABEL_59:
                        v64 = env;
                        if ((NativeSupport.raw(a1, v62, Pl.class)) == 0) {
                            if ((v62 instanceof Pl) == 0) {
                                // goto LABEL_833;
                            }
                            // goto LABEL_527;
                        }
                        // goto LABEL_347;
                        // label LABEL_815:
                        NativeSupport.raw(a1);
                        // goto LABEL_816;
                    }
                    if (v467 != 0) {
                        v855 = v467.f(hF.a ^ 0x722F487D2B76);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_59;
                        }
                        if (((int)v855) != 0) {
                            if (Object.class == 0) {
                                // goto LABEL_819;
                            }
                            // goto LABEL_819;
                            if (Long.class == 0) {
                                // goto LABEL_819;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_819;
                            }
                            v482 = env;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_365;
                            }
                            v483 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] hF.a ^ 0x3C50EBA94842[0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_365;
                            }
                            if (hF.class == 0) {
                                // goto LABEL_819;
                            }
                            if (self.k == 0) {
                                // goto LABEL_819;
                            }
                            if (self == 0) {
                                // goto LABEL_817;
                            }
                            self.k(hF.a ^ 0x3C50EBA94842);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_365;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_819;
                            }
                            // goto LABEL_819;
                            if (Long.class == 0) {
                                // goto LABEL_819;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_819;
                            }
                            v482 = env;
                            if (Long.valueOf == 0) {
                                // goto LABEL_820;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_365;
                            }
                            v489 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] hF.a ^ 0xCCDA2A4EDDA[0] = /*value unresolved*/ null;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_365;
                            }
                            if (hF.class == 0) {
                                // goto LABEL_819;
                            }
                            if (self.U == 0) {
                                // goto LABEL_819;
                            }
                            if (self == 0) {
                                // label LABEL_817:
                                v492 = env;
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // goto LABEL_819;
                                // goto LABEL_829;
                            }
                            self.U(hF.a ^ 0xCCDA2A4EDDA);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_365;
                            }
                            if (self == 0) {
                                v492 = env;
                                if (NullPointerException.class == 0) {
                                    // goto LABEL_829;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_365;
                                }
                            }
                            if (self.q == 0) {
                                // goto LABEL_819;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_365;
                            }
                            if (((int)(NativeSupport.raw(45957, v857))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_365;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_365;
                                }
                                v495 = Object.lookup();
                                // goto LABEL_365;
                                v388 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_524;
                                }
                                v497 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v388 = env;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_524;
                                }
                                NativeSupport.raw(a1, v497, 0, MethodHandles.Lookup.class);
                                v388 = env;
                                if (String.class == 0) {
                                    // goto LABEL_524;
                                }
                                NativeSupport.raw(a1, v497, 1, String.class);
                                v388 = env;
                                if (MethodType.class == 0) {
                                    // goto LABEL_524;
                                }
                                NativeSupport.raw(a1, v497, 2, MethodType.class);
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_365;
                                }
                                v504 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_365;
                                }
                                // goto LABEL_365;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_365;
                                }
                                v424 = env;
                                if (self.findStatic == 0) {
                                    // goto LABEL_568;
                                }
                                NativeSupport.raw(a1, "c");
                                v495.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_365;
                                }
                                if (Integer.class == 0) {
                                    // goto LABEL_365;
                                }
                                v448 = env;
                                if (Integer.TYPE == 0) {
                                    // goto LABEL_571;
                                }
                                NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                                v388 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_524;
                                }
                                v512 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v388 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_524;
                                }
                                NativeSupport.raw(a1, v512, 0, Object.class);
                                if (Long.class == 0) {
                                    // goto LABEL_365;
                                }
                                v448 = env;
                                if (Long.TYPE == 0) {
                                    // label LABEL_571:
                                    v403 = NativeSupport.raw(a1);
                                    // label LABEL_525:
                                    v197 = env;
                                    if ((NativeSupport.raw(a1, v403, Pl.class)) != 0) {
                                        // label LABEL_527:
                                        // goto LABEL_528;
                                    }
                                    // label LABEL_833:
                                    Throw(v403);
                                    return;
                                    // label LABEL_832:
                                    NativeSupport.raw(a1);
                                    // goto LABEL_833;
                                }
                                v518 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                v512[1] = v518;
                                v512[2] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_365;
                                }
                                v521 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_365;
                                }
                                v388 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_524;
                                }
                                v523 = NativeSupport.raw(a1, 3, Object.class, 0, v512, v504);
                                v523[0] = v495;
                                v523[1] = "\u00ef";
                                v523[2] = v521;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_365;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_365;
                                }
                                v857 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_365;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_365;
                                }
                                v857 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_365;
                                }
                                v529 = NewGlobalRef(v857);
                                v857 = sub_46EF4360ED20(a1, 45957, v529);
                            }
                            v482 = env;
                            v531 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v531[0] = self.q;
                            if (Long.class == 0) {
                                // goto LABEL_819;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_819;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_819;
                            }
                            v537 = Long.valueOf();
                            v531[1] = v537;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_365;
                            }
                            v538 = Long.valueOf();
                            v531[2] = v538;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_365;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_819;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_819;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_819;
                            }
                            v542 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_365;
                            }
                            if (Integer.class == 0) {
                                // goto LABEL_819;
                            }
                            if (self.intValue == 0) {
                                // goto LABEL_819;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_365;
                            }
                            if (v403 != 0) {
                                // goto LABEL_520;
                            }
                            v492 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // label LABEL_520:
                            v403.f = (int)(v542.intValue());
                            return;
                            // label LABEL_819:
                            v828 = NativeSupport.exceptionOccurred();
                            // label LABEL_830:
                            v197 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_832;
                            }
                            v826 = NativeSupport.raw(a1, v828, Pl.class);
                            // goto LABEL_813;
                            // label LABEL_829:
                            v828 = NativeSupport.raw(a1);
                            // goto LABEL_830;
                            // label LABEL_820:
                            v828 = NativeSupport.raw(a1);
                            // goto LABEL_830;
                        }
                        // label LABEL_572:
                        if (self == 0) {
                            v613 = env;
                            if (NullPointerException.class == 0) {
                                // goto LABEL_729;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_704;
                            }
                        }
                        if (hF.class == 0) {
                            // goto LABEL_704;
                        }
                        if (self.o == 0) {
                            // goto LABEL_704;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_704;
                        }
                        if (self == 0) {
                            v613 = env;
                            if (NullPointerException.class == 0) {
                                // goto LABEL_729;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_704;
                            }
                        }
                        if (self.f == 0) {
                            // goto LABEL_704;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_704;
                        }
                        if (((int)(NativeSupport.raw(45961, v857))) != 0) {
                            // goto LABEL_609;
                        }
                        // label LABEL_704:
                        v717 = NativeSupport.exceptionOccurred();
                        // goto LABEL_705;
                        v597 = env;
                        if (Class.class == 0) {
                            // goto LABEL_803;
                        }
                        v598 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v597 = env;
                        // label LABEL_803:
                        v717 = NativeSupport.raw(a1);
                        // goto LABEL_705;
                        NativeSupport.raw(a1, v598, 2, v601);
                        if (methodType == 0) {
                            // goto LABEL_704;
                        }
                        v604 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_704;
                        }
                        // goto LABEL_704;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_704;
                        }
                        v606 = env;
                        if (self.findStatic == 0) {
                            v717 = NativeSupport.raw(a1);
                            // label LABEL_705:
                            v64 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_815;
                            }
                            if ((NativeSupport.raw(a1, v717, Pl.class)) == 0) {
                                v733 = v717 instanceof Pl;
                                // label LABEL_759:
                                if (v733 == 0) {
                                    // goto LABEL_833;
                                }
                                // label LABEL_761:
                                if (((int)(NativeSupport.raw(45967, v857))) == 0) {
                                    v788 = Object.lookup();
                                    return;
                                    v790 = new Class[3];
                                    v790[0] = MethodHandles.Lookup.class;
                                    v790[1] = String.class;
                                    v790[2] = MethodType.class;
                                    v797 = MethodType.methodType();
                                    return;
                                    v788.findStatic();
                                    return;
                                    v802 = new Class[3];
                                    v802[0] = Object.class;
                                    v802[1] = Long.TYPE;
                                    v802[2] = Long.TYPE;
                                    v811 = MethodType.methodType();
                                    v813 = new Object[3];
                                    v813[0] = v788;
                                    v813[1] = "A";
                                    v813[2] = v811;
                                    v857 = InternalUtil.invokeMethodHandle();
                                    v857 = InternalUtil.spreadOf();
                                    v819 = NewGlobalRef(v857);
                                    v857 = sub_46EF4360ED20(a1, 45967, v819);
                                }
                                v776 = new Object[3];
                                v776[0] = v717;
                                v781 = Long.valueOf();
                                v776[1] = v781;
                                v782 = Long.valueOf();
                                v776[2] = v782;
                                v786 = InternalUtil.invokeSpread();
                                if (v786 == 0) {
                                    // goto LABEL_217;
                                }
                                // label LABEL_186:
                                Throw();
                                return;
                            }
                            if (((int)(NativeSupport.raw(45964, v857))) != 0) {
                                // label LABEL_708:
                                v654 = env;
                                v721 = NativeSupport.raw(a1, 3, Object.class, 0);
                                v721[0] = v717;
                                v727 = Long.valueOf();
                                v721[1] = v727;
                                v728 = Long.valueOf();
                                v721[2] = v728;
                                v732 = InternalUtil.invokeSpread();
                                if (v732 == 0) {
                                    // goto LABEL_804;
                                }
                                Throw();
                                // goto LABEL_725;
                                // goto LABEL_756;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_725;
                            }
                            if (lookup == 0) {
                                // goto LABEL_725;
                            }
                            v735 = Object.lookup();
                            // goto LABEL_725;
                            v654 = env;
                            if (Class.class == 0) {
                                // goto LABEL_756;
                            }
                            v739 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v654 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_756;
                            }
                            NativeSupport.raw(a1, v739, 0, MethodHandles.Lookup.class);
                            v654 = env;
                            if (String.class == 0) {
                                // goto LABEL_756;
                            }
                            NativeSupport.raw(a1, v739, 1, String.class);
                            v654 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_756;
                            }
                            NativeSupport.raw(a1, v739, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_725;
                            }
                            v746 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_725;
                            }
                            // goto LABEL_725;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_725;
                            }
                            v748 = env;
                            if (self.findStatic == 0) {
                                v736 = NativeSupport.raw(a1);
                                // goto LABEL_757;
                            }
                            v845 = NativeSupport.raw(a1, "c");
                            v735.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_725;
                            }
                            v754 = env;
                            v755 = NativeSupport.raw(a1, 3, Class.class, 0, v845, v746);
                            v754 = env;
                            NativeSupport.raw(a1, v755, 0, Object.class);
                            if (Long.class == 0) {
                                // goto LABEL_754;
                            }
                            v760 = env;
                            if (Long.TYPE == 0) {
                                v773 = NativeSupport.raw(a1);
                                // goto LABEL_824;
                            }
                            v762 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v755[1] = v762;
                            v755[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_754;
                            }
                            v765 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_754;
                            }
                            v754 = env;
                            v767 = NativeSupport.raw(a1, 3, Object.class, 0, v755);
                            v767[0] = v735;
                            v767[1] = "A";
                            v767[2] = v765;
                            v857 = InternalUtil.invokeMethodHandle();
                            v857 = InternalUtil.spreadOf();
                            v830 = NewGlobalRef(v857);
                            v857 = sub_46EF4360ED20(a1, 45964, v830);
                            // goto LABEL_708;
                            // label LABEL_754:
                            v773 = NativeSupport.exceptionOccurred();
                            // label LABEL_824:
                            if ((v773 instanceof Pl) == 0) {
                                // goto LABEL_826;
                            }
                            // goto LABEL_761;
                            v773 = NativeSupport.raw(a1);
                            // goto LABEL_824;
                            // label LABEL_755:
                            v62 = NativeSupport.exceptionOccurred();
                            // label LABEL_816:
                            // goto LABEL_833;
                        }
                        NativeSupport.raw(a1, "c");
                        v860 = v595.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_704;
                        }
                        if (Boolean.class == 0) {
                            // goto LABEL_704;
                        }
                        v613 = env;
                        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                        v597 = env;
                        if (Class.class == 0) {
                            // goto LABEL_803;
                        }
                        v615 = NativeSupport.raw(a1, 4, Class.class, 0);
                        v597 = env;
                        if (Object.class == 0) {
                            // goto LABEL_803;
                        }
                        NativeSupport.raw(a1, v615, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_704;
                        }
                        v613 = env;
                        v621 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v615[1] = v621;
                        v615[2] = Long.TYPE;
                        v615[3] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_704;
                        }
                        v626 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_704;
                        }
                        v597 = env;
                        v628 = NativeSupport.raw(a1, 3, Object.class, 0, v615, v604);
                        v628[0] = v595;
                        v628[1] = "\u00ef";
                        v628[2] = v626;
                        v857 = InternalUtil.invokeMethodHandle();
                        v857 = InternalUtil.spreadOf();
                        v634 = NewGlobalRef(v857);
                        v857 = sub_46EF4360ED20(a1, 45961, v634);
                        // label LABEL_609:
                        v597 = env;
                        v636 = NativeSupport.raw(a1, 4, Object.class, 0);
                        v636[0] = v773;
                        v642 = Long.valueOf();
                        v636[1] = v642;
                        v643 = Long.valueOf();
                        v636[2] = v643;
                        v644 = Long.valueOf();
                        v636[3] = v644;
                        v648 = InternalUtil.invokeSpread();
                        v855 = (int)(v648.booleanValue());
                        if (((int)v855) == 0) {
                            return;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_725;
                        }
                        // goto LABEL_725;
                        if (Long.class == 0) {
                            // goto LABEL_725;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_725;
                        }
                        v654 = env;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_725;
                        }
                        v655 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
                        v55[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_725;
                        }
                        if (hF.class == 0) {
                            // goto LABEL_725;
                        }
                        if (self.k == 0) {
                            // goto LABEL_725;
                        }
                        if (self == 0) {
                            // goto LABEL_804;
                        }
                        self.k(v55);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_725;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_725;
                        }
                        // label LABEL_725:
                        v736 = NativeSupport.exceptionOccurred();
                        // label LABEL_757:
                        v197 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_832;
                        }
                        v733 = NativeSupport.raw(a1, v736, Pl.class);
                        // goto LABEL_759;
                        v654 = env;
                        v661 = NativeSupport.raw(a1, v659, hF.valueOf, stack+2);
        // [invalid target] new Object[(int)1][0] = /*value unresolved*/ null;
                        self.U(v54);
                        // goto LABEL_647;
                        // goto LABEL_725;
                        // label LABEL_804:
                        v821 = env;
                        if (NullPointerException.class == 0) {
                            v736 = NativeSupport.raw(a1);
                            // goto LABEL_757;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_725;
                        // goto LABEL_725;
                        // label LABEL_756:
                        v736 = NativeSupport.raw(a1);
                        // goto LABEL_757;
                        // goto LABEL_704;
                        // goto LABEL_803;
                        // goto LABEL_704;
                        // goto LABEL_803;
                        // label LABEL_729:
                        v717 = NativeSupport.raw(a1);
                        // goto LABEL_705;
                    }
                    v823 = env;
                    if (NullPointerException.class == 0) {
                        v467 = NativeSupport.raw(a1);
                        // goto LABEL_810;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    v467 = NativeSupport.exceptionOccurred();
                    // goto LABEL_810;
                    // goto LABEL_228;
                    // goto LABEL_221;
                    // label LABEL_228:
                    v252 = NativeSupport.exceptionOccurred();
                    // goto LABEL_260;
                    // label LABEL_221:
                    v246 = NativeSupport.exceptionOccurred();
                    // goto LABEL_222;
                }
                if (Object.class == 0) {
                    // goto LABEL_228;
                }
                if (lookup == 0) {
                    // goto LABEL_228;
                }
                v254 = Object.lookup();
                // goto LABEL_228;
                v256 = env;
                if (Class.class == 0) {
                    // goto LABEL_396;
                }
                v257 = NativeSupport.raw(a1, 3, Class.class, 0);
                v256 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_396;
                }
                NativeSupport.raw(a1, v257, 0, MethodHandles.Lookup.class);
                v256 = env;
                if (String.class == 0) {
                    // goto LABEL_396;
                }
                NativeSupport.raw(a1, v257, 1, String.class);
                v256 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_396;
                }
                NativeSupport.raw(a1, v257, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_228;
                }
                v263 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_228;
                }
                // goto LABEL_228;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_228;
                }
                v265 = env;
                if (self.findStatic == 0) {
                    v252 = NativeSupport.raw(a1);
                    // label LABEL_260:
                    v64 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_815;
                    }
                    if ((NativeSupport.raw(a1, v252, Pl.class)) == 0) {
                        if ((v252 instanceof Pl) == 0) {
                            // goto LABEL_833;
                        }
                        // label LABEL_306:
                        // goto LABEL_307;
                    }
                    // goto LABEL_262;
                }
                NativeSupport.raw(a1, "c");
                v254.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_228;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_228;
                }
                v251 = env;
                v861 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v256 = env;
                // label LABEL_396:
                v252 = NativeSupport.raw(a1);
                // goto LABEL_260;
                NativeSupport.raw(a1, v272, 0, v273);
                if (Long.class == 0) {
                    // goto LABEL_228;
                }
                v251 = env;
                v278 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v272[1] = v278;
                v272[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_228;
                }
                v282 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_228;
                }
                v256 = env;
                v284 = NativeSupport.raw(a1, 3, Object.class, 0, v272, v263);
                v284[0] = v254;
                v284[1] = "\u00ef";
                v284[2] = v282;
                if (InternalUtil.class == 0) {
                    // goto LABEL_228;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_228;
                }
                v857 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_228;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_228;
                }
                v857 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_228;
                }
                v290 = NewGlobalRef(v857);
                v857 = sub_46EF4360ED20(a1, 45945, v290);
                // goto LABEL_38;
                // goto LABEL_396;
                // label LABEL_259:
                v252 = NativeSupport.raw(a1);
                // goto LABEL_260;
                // goto LABEL_93;
                // goto LABEL_98;
                // label LABEL_93:
                v104 = NativeSupport.exceptionOccurred();
                // goto LABEL_94;
                // goto LABEL_150;
                v104 = NativeSupport.raw(a1);
            } else {
                v104 = NativeSupport.raw(a1);
            }
            // label LABEL_94:
            v64 = env;
            if (Pl.class == 0) {
                // goto LABEL_815;
            }
            if ((NativeSupport.raw(a1, v104, Pl.class)) == 0) {
                if ((v104 instanceof Pl) == 0) {
                    // goto LABEL_833;
                }
                // goto LABEL_174;
            }
            // goto LABEL_103;
        }
        // label LABEL_647:
        if (((int)(NativeSupport.raw(45968, v857))) == 0) {
            v680 = Object.lookup();
            return;
            v682 = new Class[3];
            v682[0] = MethodHandles.Lookup.class;
            v682[1] = String.class;
            v682[2] = MethodType.class;
            v689 = MethodType.methodType();
            return;
            v680.findStatic();
            v697 = new Class[3];
            v697[0] = Object.class;
            v697[1] = Long.TYPE;
            v697[2] = Long.TYPE;
            v706 = MethodType.methodType();
            v708 = new Object[3];
            v708[0] = v680;
            v708[1] = "\u00ef";
            v708[2] = v706;
            v857 = InternalUtil.invokeMethodHandle();
            v857 = InternalUtil.spreadOf();
            v714 = NewGlobalRef(v857);
            v857 = sub_46EF4360ED20(a1, 45968, v714);
        }
        v665 = new Object[3];
        v665[0] = self.q;
        v670 = Long.valueOf();
        v665[1] = v670;
        v671 = Long.valueOf();
        v665[2] = v671;
        v675 = InternalUtil.invokeSpread();
        v252.f = (int)(v675.intValue());
    }

    // native EA: 0x46ef39f55820  ((La/cC;)La/oD;)
    // lift confidence: low
    public oD f(cC arg0) {
            long v9;
            long v10;
            long v16;
            long v17;
            long v21;
            long v23;
            long v25;
            long v27;
            long v29;
            long v36;
            long v38;
            long v42;
            long v46;
            long v49;
            long v52;
            long v54;
            long v60;
            byte v61;
            long v63;
            long v69;
            long v70;
            long v76;
            long v78;
            long v81;
            long v85;
            long v90;
            long v95;
            long v98;
            long v100;
            long v106;
            long v109;
            long v111;
            long v117;
            long v118;
            long v122;
            long v123;
            long v127;
            long v129;
            long v136;
            long v141;
            long v144;
            long v152;
            long v154;
            long v160;
            long v163;
            long v164;
            long v168;
            long v169;

        if (((int)(NativeSupport.raw(45971, v168))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_19;
            }
            if (lookup == 0) {
                // goto LABEL_19;
            }
            v27 = Object.lookup();
            // goto LABEL_19;
            v9 = env;
            if (Class.class == 0) {
                // goto LABEL_87;
            }
            v29 = NativeSupport.raw(a1, 3, Class.class, 0);
            v9 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_87;
            }
            NativeSupport.raw(a1, v29, 0, MethodHandles.Lookup.class);
            v9 = env;
            if (String.class == 0) {
                // goto LABEL_87;
            }
            NativeSupport.raw(a1, v29, 1, String.class);
            v9 = env;
            if (MethodType.class == 0) {
                // goto LABEL_87;
            }
            NativeSupport.raw(a1, v29, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_19;
            }
            v36 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            // goto LABEL_19;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_19;
            }
            v38 = env;
            if (self.findStatic == 0) {
                // goto LABEL_134;
            }
            v163 = NativeSupport.raw(a1, "c");
            v169 = v27.findStatic();
            // goto LABEL_19;
            v9 = env;
            if (Class.class == 0) {
                // goto LABEL_87;
            }
            v42 = NativeSupport.raw(a1, 2, Class.class, 0, v163, v36);
            if (Long.class == 0) {
                // goto LABEL_19;
            }
            v46 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_45;
            }
            v49 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v42[0] = v49;
            v42[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_19;
            }
            v52 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            v9 = env;
            if (Object.class == 0) {
                // goto LABEL_87;
            }
            v54 = NativeSupport.raw(a1, 3, Object.class, 0, v42);
            v54[0] = v27;
            v54[1] = "\u00ea";
            v54[2] = v52;
            if (InternalUtil.class == 0) {
                // goto LABEL_19;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_19;
            }
            v168 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_19;
            }
            v168 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            v60 = NewGlobalRef(v168);
            v168 = sub_46EF4360ED20(a1, 45971, v60);
        }
        v9 = env;
        if (Object.class == 0) {
            // goto LABEL_87;
        }
        v10 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_19;
        }
        if (Long.class == 0) {
            // goto LABEL_19;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_19;
        }
        v16 = Long.valueOf();
        v10[0] = v16;
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v17 = Long.valueOf();
        v10[1] = v17;
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_19;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_19;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_19;
        }
        v21 = InternalUtil.invokeSpread();
        v23 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_15:
            v25 = NativeSupport.raw(a1);
            // goto LABEL_88;
        }
        v61 = NativeSupport.raw(a1);
        v46 = env;
        if (v61 != 0) {
            // goto LABEL_45;
        }
        if ((NativeSupport.raw(a1, arg0, v21)) == 0) {
            return null;
        }
        if (((int)(NativeSupport.raw(45973, v168))) != 0) {
            // label LABEL_48:
            v9 = env;
            v63 = NativeSupport.raw(a1, 2, Object.class, 0, v10);
            v69 = Long.valueOf();
            v63[0] = v69;
            v70 = Long.valueOf();
            v63[1] = v70;
            InternalUtil.invokeSpread();
            v23 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_15;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                return null;
            }
            // goto LABEL_19;
            // goto LABEL_87;
        }
        // label LABEL_19:
        v25 = NativeSupport.exceptionOccurred();
        // goto LABEL_88;
        v9 = env;
        if (Class.class == 0) {
            // goto LABEL_87;
        }
        v78 = NativeSupport.raw(a1, 3, Class.class, 0);
        v9 = env;
        // label LABEL_87:
        v25 = NativeSupport.raw(a1);
        // goto LABEL_88;
        NativeSupport.raw(a1, v78, 2, v81);
        if (methodType == 0) {
            // goto LABEL_19;
        }
        v85 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        // goto LABEL_19;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_19;
        }
        v38 = env;
        v164 = NativeSupport.raw(a1, "c");
        v169 = v76.findStatic();
        // goto LABEL_19;
        v9 = env;
        if (Class.class == 0) {
            // goto LABEL_87;
        }
        v90 = NativeSupport.raw(a1, 2, Class.class, 0, v164, v85);
        if (Long.class == 0) {
            // goto LABEL_19;
        }
        v46 = env;
        v95 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v90[0] = v95;
        v90[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_19;
        }
        v98 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v9 = env;
        v100 = NativeSupport.raw(a1, 3, Object.class, 0, v90);
        v100[0] = v76;
        v100[1] = "\u00ea";
        v100[2] = v98;
        v168 = InternalUtil.invokeMethodHandle();
        v168 = InternalUtil.spreadOf();
        v106 = NewGlobalRef(v168);
        v168 = sub_46EF4360ED20(a1, 45973, v106);
        // goto LABEL_48;
        // goto LABEL_19;
        // goto LABEL_87;
        // label LABEL_45:
        v25 = NativeSupport.raw(a1);
        // goto LABEL_88;
        // label LABEL_134:
        v25 = NativeSupport.raw(a1);
        // label LABEL_88:
        v109 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_103;
        }
        if ((NativeSupport.raw(a1, v25, Pl.class)) == 0) {
            // label LABEL_103:
            v123 = env;
            // goto LABEL_104;
        }
        if (((int)(NativeSupport.raw(45988, v168))) == 0) {
            v127 = Object.lookup();
            return null;
            v129 = new Class[3];
            v129[0] = MethodHandles.Lookup.class;
            v129[1] = String.class;
            v129[2] = MethodType.class;
            v136 = MethodType.methodType();
            return null;
            v127.findStatic();
            return null;
            v141 = new Class[3];
            v144 = env;
            NativeSupport.raw(a1, v141, 0, Object.class);
            v141[1] = Long.TYPE;
            v141[2] = Long.TYPE;
            v152 = MethodType.methodType();
            v154 = new Object[3];
            v154[0] = v127;
            v154[1] = "A";
            v154[2] = v152;
            v168 = InternalUtil.invokeMethodHandle();
            v168 = InternalUtil.spreadOf();
            v160 = NewGlobalRef(v168);
            v168 = sub_46EF4360ED20(a1, 45988, v160);
        }
        v111 = new Object[3];
        v111[0] = v25;
        v117 = Long.valueOf();
        v111[1] = v117;
        v118 = Long.valueOf();
        v111[2] = v118;
        v122 = InternalUtil.invokeSpread();
        if (v122 != 0) {
            v123 = env;
            // label LABEL_104:
            NativeSupport.raw(a1, v122);
            return null;
        }
    }

    public void x(cC arg0, J arg1, Dw arg2) {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef39f57300  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void k(Object[] arg0) {
            byte v8;
            long v11;
            long v17;
            long v22;
            long v23;
            long v24;
            long v28;
            int v30;
            long v36;
            long v41;
            long v42;
            long v46;
            long v49;
            long v54;
            long v55;
            long v59;
            long v62;
            long v67;
            long v68;
            long v76;
            long v78;
            long v81;
            long v86;
            long v93;
            long v99;
            long v102;
            long v104;
            long v110;
            long v112;
            long v113;
            long v119;
            long v120;
            long v124;
            byte v126;
            long v128;
            long v129;
            long v135;
            long v140;
            long v141;
            long v145;
            long v147;
            long v153;
            long v158;
            long v166;
            long v168;
            long v172;
            long v174;
            long v179;
            long v180;
            long v184;
            long v186;
            long v192;
            long v198;
            long v207;
            long v209;
            long v213;
            long v216;
            long v221;
            long v222;
            long v226;
            long v228;
            long v234;
            long v240;
            long v249;
            long v251;
            long v255;
            long v258;
            long v263;
            long v264;
            long v268;
            long v273;
            long v274;
            long v275;
            long v277;
            long v281;
            byte v285;
            long v310;
            long v311;
            long v318;
            long v320;
            long v326;
            long v328;
            long v329;
            long v334;
            long v338;
            long v340;
            long v346;
            long v382;
            long v384;
            long v391;
            long v397;
            long v403;
            long v406;
            long v408;
            long v414;
            long v471;
            long v495;
            long v498;
            long v503;
            long v506;
            long v509;
            long v517;
            long v519;
            long v523;
            long v627;
            long v629;
            long v635;
            long v643;
            long v652;
            long v654;
            long v660;
            long v663;
            long v666;
            long v672;
            long v679;
            long v682;
            long v691;
            long v693;
            long v697;
            long v731;
            long v732;
            long v733;
            long v734;

        if (arg0 == 0) {
            // goto LABEL_65;
        }
        if (arg0.length <= 0) {
            // goto LABEL_65;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_65:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_393;
        }
        v11 = arg0[0].longValue();
        if (((int)(NativeSupport.raw(45977, v731))) == 0) {
            v76 = Object.lookup();
            return;
            v78 = new Class[3];
            v81 = env;
            NativeSupport.raw(a1, v78, 0, MethodHandles.Lookup.class);
            v78[1] = String.class;
            v78[2] = MethodType.class;
            v86 = MethodType.methodType();
            v76.findStatic();
            v93 = new Class[2];
            v99 = GetStaticObjectField(Long.class);
            v93[0] = v99;
            v93[1] = Long.TYPE;
            v102 = MethodType.methodType();
            v104 = new Object[3];
            v104[0] = v76;
            v104[1] = "A";
            v104[2] = v102;
            v731 = InternalUtil.invokeMethodHandle();
            v731 = InternalUtil.spreadOf();
            v110 = NewGlobalRef(v731);
            v731 = sub_46EF4360ED20(a1, 45977, v110);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = v11 ^ hF.a;
        v24 = Long.valueOf();
        v17[1] = v24;
        v28 = InternalUtil.invokeSpread();
        v30 = v28.intValue();
        if (v30 != 0) {
            // goto LABEL_25;
        }
        if (((int)(NativeSupport.raw(45978, v731))) != 0) {
            // goto LABEL_95;
        }
        if (Object.class == 0) {
            // goto LABEL_260;
        }
        if (lookup == 0) {
            // goto LABEL_260;
        }
        v273 = Object.lookup();
        // goto LABEL_260;
        v310 = env;
        if (Class.class == 0) {
            // goto LABEL_322;
        }
        v311 = NativeSupport.raw(a1, 3, Class.class, 0);
        v310 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_322;
        }
        NativeSupport.raw(a1, v311, 0, MethodHandles.Lookup.class);
        v310 = env;
        if (String.class == 0) {
            // goto LABEL_322;
        }
        NativeSupport.raw(a1, v311, 1, String.class);
        v310 = env;
        if (MethodType.class == 0) {
            // goto LABEL_322;
        }
        NativeSupport.raw(a1, v311, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_260;
        }
        v318 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_260;
        }
        // goto LABEL_260;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_260;
        }
        v320 = env;
        if (self.findStatic == 0) {
            v274 = NativeSupport.raw(a1);
            // goto LABEL_261;
        }
        NativeSupport.raw(a1, "c");
        v273.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_260;
        }
        if (Boolean.class == 0) {
            // goto LABEL_260;
        }
        v326 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_426;
        }
        v732 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v310 = env;
        // label LABEL_322:
        v274 = NativeSupport.raw(a1);
        // goto LABEL_261;
        NativeSupport.raw(a1, v328, 0, v329);
        if (Long.class == 0) {
            // goto LABEL_260;
        }
        v326 = env;
        if (Long.TYPE == 0) {
            // label LABEL_426:
            v274 = NativeSupport.raw(a1);
            // label LABEL_261:
            v277 = env;
            if (Pl.class == 0) {
                // goto LABEL_450;
            }
            if ((NativeSupport.raw(a1, v274, Pl.class)) == 0) {
                if ((v274 instanceof Pl) == 0) {
                    // goto LABEL_451;
                }
                // goto LABEL_381;
            }
            // goto LABEL_271;
        }
        v334 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v328[1] = v334;
        v328[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_260;
        }
        v338 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_260;
        }
        v310 = env;
        if (Object.class == 0) {
            // goto LABEL_322;
        }
        v340 = NativeSupport.raw(a1, 3, Object.class, 0, v328, v318);
        v340[0] = v273;
        v340[1] = "\u00ef";
        v340[2] = v338;
        if (InternalUtil.class == 0) {
            // goto LABEL_260;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_260;
        }
        v731 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_260;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_260;
        }
        v731 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_260;
        }
        v346 = NewGlobalRef(v731);
        v731 = sub_46EF4360ED20(a1, 45978, v346);
        // label LABEL_95:
        v112 = env;
        v113 = NativeSupport.raw(a1, 3, Object.class, 0);
        v113[0] = self;
        if (Long.class == 0) {
            // goto LABEL_265;
        }
        if (Long.class == 0) {
            // goto LABEL_265;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_265;
        }
        v119 = Long.valueOf();
        v113[1] = v119;
        if (NativeSupport.hasException()) {
            // goto LABEL_260;
        }
        v120 = Long.valueOf();
        v113[2] = v120;
        if (NativeSupport.hasException()) {
            // goto LABEL_260;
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
        v124 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_260:
            v274 = NativeSupport.exceptionOccurred();
            // goto LABEL_261;
        }
        // label LABEL_265:
        v275 = NativeSupport.exceptionOccurred();
        v277 = env;
        if (Pl.class == 0) {
            // goto LABEL_450;
        }
        if ((NativeSupport.raw(a1, v275, Pl.class)) == 0) {
            v281 = env;
            // label LABEL_268:
            v285 = NativeSupport.raw(a1, v275, Pl.class);
            // label LABEL_288:
            if (v285 == 0) {
                // goto LABEL_451;
            }
            // goto LABEL_381;
        }
        // goto LABEL_271;
        v126 = v124.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_260;
        }
        if (v126 == 0) {
            return;
        }
        if (self == 0) {
            v128 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_434;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // label LABEL_429:
                v275 = NativeSupport.exceptionOccurred();
                v277 = env;
                if ((NativeSupport.raw(a1, v275, Pl.class)) == 0) {
                    if ((v275 instanceof Pl) == 0) {
                        // goto LABEL_451;
                    }
                    // goto LABEL_517;
                }
                // goto LABEL_438;
                // goto LABEL_450;
            }
        }
        v128 = env;
        if (self.d == 0) {
            // label LABEL_434:
            v471 = NativeSupport.raw(a1);
            // goto LABEL_436;
        }
        v129 = NativeSupport.raw(a1, self, self.d);
        if (NativeSupport.hasException()) {
            // goto LABEL_429;
        }
        if (v23 > 0) {
            if (v129 == 0) {
                return;
            }
            if (self == 0) {
            }
        }
        if (self.d == 0) {
            // label LABEL_568:
            return;
        }
        self.d.D();
        if (((int)(NativeSupport.raw(45984, v731))) == 0) {
            v627 = Object.lookup();
            return;
            v629 = new Class[3];
            v629[0] = MethodHandles.Lookup.class;
            v629[1] = String.class;
            v629[2] = MethodType.class;
            v635 = MethodType.methodType();
            return;
            v732 = v627.findStatic();
            v643 = new Class[3];
            v643[0] = Object.class;
            v643[1] = Long.TYPE;
            v643[2] = Long.TYPE;
            v652 = MethodType.methodType();
            v654 = new Object[3];
            v654[0] = v627;
            v654[1] = "\u00ef";
            v654[2] = v652;
            v731 = InternalUtil.invokeMethodHandle();
            v731 = InternalUtil.spreadOf();
            v660 = NewGlobalRef(v731);
            v731 = sub_46EF4360ED20(a1, 45984, v660);
        }
        v135 = new Object[3];
        v135[0] = self.o;
        v140 = Long.valueOf();
        v135[1] = v140;
        v141 = Long.valueOf();
        v135[2] = v141;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(45985, v731))) == 0) {
            v145 = Object.lookup();
            return;
            v147 = new Class[3];
            v147[0] = MethodHandles.Lookup.class;
            v147[1] = String.class;
            v147[2] = MethodType.class;
            v153 = MethodType.methodType();
            return;
            v733 = v145.findStatic();
            return;
            v158 = new Class[2];
            v158[0] = Long.TYPE;
            v158[1] = Long.TYPE;
            v166 = MethodType.methodType();
            v168 = new Object[3];
            v168[0] = v145;
            v168[1] = "\u00ea";
            v168[2] = v166;
            v731 = InternalUtil.invokeMethodHandle();
            v731 = InternalUtil.spreadOf();
            v172 = NewGlobalRef(v731);
            v731 = sub_46EF4360ED20(a1, 45985, v172);
        }
        v174 = new Object[2];
        v179 = Long.valueOf();
        v174[0] = v179;
        v180 = Long.valueOf();
        v174[1] = v180;
        v733 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(45986, v731))) == 0) {
            v184 = Object.lookup();
            return;
            v186 = new Class[3];
            v186[0] = MethodHandles.Lookup.class;
            v186[1] = String.class;
            v186[2] = MethodType.class;
            v192 = MethodType.methodType();
            return;
            v734 = v184.findStatic();
            return;
            v198 = new Class[3];
            v198[0] = Object.class;
            v198[1] = Long.TYPE;
            v198[2] = Long.TYPE;
            v207 = MethodType.methodType();
            v209 = new Object[3];
            v209[0] = v184;
            v209[1] = "\u00ef";
            v209[2] = v207;
            v731 = InternalUtil.invokeMethodHandle();
            v731 = InternalUtil.spreadOf();
            v213 = NewGlobalRef(v731);
            v731 = sub_46EF4360ED20(a1, 45986, v213);
        }
        v216 = new Object[3];
        v216[0] = v733;
        v221 = Long.valueOf();
        v216[1] = v221;
        v222 = Long.valueOf();
        v216[2] = v222;
        v733 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(45987, v731))) == 0) {
            v226 = Object.lookup();
            return;
            v228 = new Class[3];
            v228[0] = MethodHandles.Lookup.class;
            v228[1] = String.class;
            v228[2] = MethodType.class;
            v234 = MethodType.methodType();
            return;
            v734 = v226.findStatic();
            return;
            v240 = new Class[3];
            v240[0] = Object.class;
            v240[1] = Long.TYPE;
            v240[2] = Long.TYPE;
            v249 = MethodType.methodType();
            v251 = new Object[3];
            v251[0] = v226;
            v251[1] = "\u00ef";
            v251[2] = v249;
            v731 = InternalUtil.invokeMethodHandle();
            v731 = InternalUtil.spreadOf();
            v255 = NewGlobalRef(v731);
            v731 = sub_46EF4360ED20(a1, 45987, v255);
        }
        v258 = new Object[3];
        v258[0] = v733;
        v263 = Long.valueOf();
        v258[1] = v263;
        v264 = Long.valueOf();
        v258[2] = v264;
        v268 = InternalUtil.invokeSpread();
        self.M = v268;
        // label LABEL_25:
        if (((int)(NativeSupport.raw(45998, v731))) == 0) {
            v382 = Object.lookup();
            return;
            v384 = new Class[3];
            v384[0] = MethodHandles.Lookup.class;
            v384[1] = String.class;
            v384[2] = MethodType.class;
            v391 = MethodType.methodType();
            v732 = v382.findStatic();
            return;
            v397 = new Class[2];
            v403 = GetStaticObjectField(Long.class);
            v397[0] = v403;
            v397[1] = Long.TYPE;
            v406 = MethodType.methodType();
            v408 = new Object[3];
            v408[0] = v382;
            v408[1] = "\u00ea";
            v408[2] = v406;
            v731 = InternalUtil.invokeMethodHandle();
            v731 = InternalUtil.spreadOf();
            v414 = NewGlobalRef(v731);
            v731 = sub_46EF4360ED20(a1, 45998, v414);
        }
        v36 = new Object[2];
        v41 = Long.valueOf();
        v36[0] = v41;
        v42 = Long.valueOf();
        v36[1] = v42;
        v46 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(45999, v731))) == 0) {
            v732 = Object.lookup();
            return;
            v495 = new Class[3];
            v498 = env;
            NativeSupport.raw(a1, v495, 0, MethodHandles.Lookup.class);
            v495[1] = String.class;
            v495[2] = MethodType.class;
            v503 = MethodType.methodType();
            return;
            v734 = v732.findStatic();
            return;
            v506 = new Class[3];
            v509 = env;
            NativeSupport.raw(a1, v506, 0, Object.class);
            v506[1] = Long.TYPE;
            v506[2] = Long.TYPE;
            v517 = MethodType.methodType();
            v519 = new Object[3];
            v519[0] = v732;
            v519[1] = "\u00ef";
            v519[2] = v517;
            v731 = InternalUtil.invokeMethodHandle();
            v731 = InternalUtil.spreadOf();
            v523 = NewGlobalRef(v731);
            v731 = sub_46EF4360ED20(a1, 45999, v523);
        }
        v49 = new Object[3];
        v49[0] = v46;
        v54 = Long.valueOf();
        v49[1] = v54;
        v55 = Long.valueOf();
        v49[2] = v55;
        v59 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(46000, v731))) == 0) {
            v732 = Object.lookup();
            return;
            v663 = new Class[3];
            v666 = env;
            NativeSupport.raw(a1, v663, 0, MethodHandles.Lookup.class);
            v663[1] = String.class;
            v663[2] = MethodType.class;
            v672 = MethodType.methodType();
            v733 = v732.findStatic();
            v679 = new Class[5];
            v679[0] = Object.class;
            v679[1] = Object.class;
            v682 = env;
            NativeSupport.raw(a1, v679, 2, Object.class);
            v679[3] = Long.TYPE;
            v679[4] = Long.TYPE;
            v691 = MethodType.methodType();
            v693 = new Object[3];
            v693[0] = v732;
            v693[1] = "\u00ef";
            v693[2] = v691;
            v731 = InternalUtil.invokeMethodHandle();
            v731 = InternalUtil.spreadOf();
            v697 = NewGlobalRef(v731);
            v731 = sub_46EF4360ED20(a1, 46000, v697);
        }
        v62 = new Object[5];
        v62[0] = self.v;
        v62[1] = self.M;
        v62[2] = v59;
        v67 = Long.valueOf();
        v62[3] = v67;
        v68 = Long.valueOf();
        v62[4] = v68;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef39f5f080  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean f(Object[] arg0) {
            byte v8;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v33;
            long v36;
            long v41;
            long v42;
            long v46;
            long v48;
            long v53;
            long v54;
            long v58;
            long v60;
            long v65;
            long v66;
            long v69;
            long v71;
            long v73;
            long v80;
            long v85;
            long v94;
            long v96;
            long v100;
            long v102;
            long v107;
            long v108;
            long v111;
            long v113;
            long v115;
            long v122;
            long v130;
            long v140;
            long v142;
            long v146;
            long v148;
            long v153;
            long v154;
            long v158;
            long v162;
            long v165;
            long v167;
            long v168;
            long v175;
            long v177;
            long v184;
            long v189;
            long v194;
            long v197;
            long v199;
            long v205;
            long v207;
            long v211;
            long v217;
            long v218;
            long v222;
            long v224;
            long v225;
            long v227;
            long v230;
            long v232;
            long v233;
            long v240;
            long v242;
            long v248;
            long v249;
            long v254;
            long v256;
            long v259;
            long v261;
            long v267;
            long v273;
            long v275;
            long v282;
            long v290;
            long v296;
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
            long v340;
            long v342;
            long v344;
            long v351;
            long v356;
            long v365;
            long v367;
            long v371;
            long v373;
            long v375;
            long v381;
            long v386;
            long v395;
            long v397;
            long v401;
            boolean v402;
            int v403;
            long v405;
            long v412;
            long v414;
            long v421;
            long v426;
            long v435;
            long v437;
            long v443;
            long v445;
            long v450;
            long v451;
            long v455;
            long v457;
            long v459;
            long v465;
            long v466;
            long v470;
            long v472;
            long v474;
            long v481;
            long v488;
            long v491;
            long v496;
            long v498;
            long v500;
            long v506;
            long v508;
            long v512;
            long v516;
            long v520;
            long v524;
            long v528;
            long v530;
            long v531;
            long v534;
            long v538;
            long v540;
            long v546;
            long v547;
            long v552;
            long v554;
            long v557;
            long v559;
            long v565;
            long v567;
            long v569;
            long v572;
            byte v573;
            long v574;
            long v576;
            long v578;
            long v584;
            long v585;
            long v589;
            long v593;
            long v595;
            long v596;
            long v599;
            long v603;
            long v605;
            long v611;
            long v612;
            long v617;
            long v619;
            long v622;
            long v624;
            long v630;
            long v634;
            long v636;
            long v643;
            long v648;
            long v657;
            long v659;
            long v665;
            long v667;
            long v672;
            long v673;
            long v677;
            long v679;
            long v681;
            long v688;
            long v693;
            long v702;
            long v704;
            long v708;
            long v710;
            long v715;
            long v716;
            long v720;
            long v722;
            long v724;
            long v731;
            long v739;
            long v749;
            long v751;
            long v755;
            long v757;
            long v762;
            long v763;
            long v767;
            long v770;
            long v772;
            long v779;
            long v784;
            long v792;
            long v794;
            long v798;
            long v800;
            long v805;
            long v806;
            long v810;
            long v812;
            long v814;
            long v821;
            long v826;
            long v835;
            long v837;
            long v841;
            long v843;
            long v848;
            long v849;
            long v853;
            long v855;
            long v857;
            long v864;
            long v869;
            long v878;
            long v880;
            long v884;
            long v886;
            long v891;
            long v892;
            long v896;
            long v898;
            long v900;
            long v907;
            long v912;
            long v921;
            long v923;
            long v927;
            long v929;
            long v934;
            long v936;
            byte v937;
            long v938;
            long v940;
            long v942;
            long v944;
            long v950;
            long v951;
            long v955;
            long v956;
            long v960;
            long v962;
            long v964;
            long v971;
            long v976;
            long v985;
            long v987;
            long v991;
            long v993;
            long v998;
            long v999;
            long v1003;
            long v1005;
            long v1007;
            long v1014;
            long v1022;
            long v1032;
            long v1034;
            long v1038;
            long v1040;
            long v1045;
            long v1046;
            long v1050;
            long v1054;
            long v1056;
            long v1063;
            long v1068;
            long v1077;
            long v1079;
            long v1085;
            long v1089;
            long v1092;
            long v1094;
            long v1101;
            long v1106;
            long v1115;
            long v1117;
            long v1124;
            long v1129;
            long v1130;
            long v1134;
            long v1140;
            long v1147;
            long v1149;
            long v1174;
            long v1175;
            long v1176;
            long v1178;
            long v1179;
            long v1181;
            long v1182;

        if (arg0 == 0) {
            // label LABEL_231:
            // goto LABEL_234;
        }
        if (arg0.length <= 0) {
            // goto LABEL_234;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_234:
            // goto LABEL_235;
        }
        if (arg0[0] == 0) {
            // goto LABEL_231;
        }
        v1176 = arg0[0].longValue();
        v15 = hF.a ^ v1176;
        if (((int)(NativeSupport.raw(45989, v1174))) == 0) {
            v273 = Object.lookup();
            return false;
            v275 = new Class[3];
            v275[0] = MethodHandles.Lookup.class;
            v275[1] = String.class;
            v275[2] = MethodType.class;
            v282 = MethodType.methodType();
            v273.findStatic();
            v290 = new Class[2];
            v296 = GetStaticObjectField(Long.class);
            v290[0] = v296;
            v290[1] = Long.TYPE;
            v299 = MethodType.methodType();
            v301 = new Object[3];
            v301[0] = v273;
            v301[1] = "A";
            v301[2] = v299;
            v1174 = InternalUtil.invokeMethodHandle();
            v1174 = InternalUtil.spreadOf();
            v307 = NewGlobalRef(v1174);
            v1174 = sub_46EF4360ED20(a1, 45989, v307);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        v1175 = v27.intValue();
        return false;
        v33 = Long.valueOf(v15 ^ 0x14ED0C3E2F47);
        // [invalid target] v15 ^ 0x14ED0C3E2F47[0] = /*value unresolved*/ null;
        if (self == 0) {
            // goto LABEL_231;
        }
        v1176 = self.x(v15 ^ 0x14ED0C3E2F47);
        if (v1176 == 0) {
            return false;
        }
        if (((int)(NativeSupport.raw(45992, v1174))) == 0) {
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
            v334[1] = "\u00ea";
            v334[2] = v332;
            v1174 = InternalUtil.invokeMethodHandle();
            v1174 = InternalUtil.spreadOf();
            v340 = NewGlobalRef(v1174);
            v1174 = sub_46EF4360ED20(a1, 45992, v340);
        }
        v36 = new Object[2];
        v41 = Long.valueOf();
        v36[0] = v41;
        v42 = Long.valueOf();
        v36[1] = v42;
        v46 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(45993, v1174))) == 0) {
            v342 = Object.lookup();
            return false;
            v344 = new Class[3];
            v344[0] = MethodHandles.Lookup.class;
            v344[1] = String.class;
            v344[2] = MethodType.class;
            v351 = MethodType.methodType();
            return false;
            v1179 = v342.findStatic();
            v356 = new Class[3];
            v356[0] = Object.class;
            v356[1] = Long.TYPE;
            v356[2] = Long.TYPE;
            v365 = MethodType.methodType();
            v367 = new Object[3];
            v367[0] = v342;
            v367[1] = "\u00ef";
            v367[2] = v365;
            v1174 = InternalUtil.invokeMethodHandle();
            v1174 = InternalUtil.spreadOf();
            v371 = NewGlobalRef(v1174);
            v1174 = sub_46EF4360ED20(a1, 45993, v371);
        }
        v48 = new Object[3];
        v48[0] = v46;
        v53 = Long.valueOf();
        v48[1] = v53;
        v54 = Long.valueOf();
        v48[2] = v54;
        v58 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(45995, v1174))) == 0) {
            v373 = Object.lookup();
            return false;
            v375 = new Class[3];
            v375[0] = MethodHandles.Lookup.class;
            v375[1] = String.class;
            v375[2] = MethodType.class;
            v381 = MethodType.methodType();
            return false;
            v1179 = v373.findStatic();
            return false;
            v386 = new Class[3];
            v386[0] = Object.class;
            v386[1] = Long.TYPE;
            v386[2] = Long.TYPE;
            v395 = MethodType.methodType();
            v397 = new Object[3];
            v397[0] = v373;
            v397[1] = "\u00ef";
            v397[2] = v395;
            v1174 = InternalUtil.invokeMethodHandle();
            v1174 = InternalUtil.spreadOf();
            v401 = NewGlobalRef(v1174);
            v1174 = sub_46EF4360ED20(a1, 45995, v401);
        }
        v60 = new Object[3];
        v60[0] = v58;
        v65 = Long.valueOf();
        v60[1] = v65;
        v66 = Long.valueOf();
        v60[2] = v66;
        v69 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(45996, v1174))) == 0) {
            v71 = Object.lookup();
            return false;
            v73 = new Class[3];
            v73[0] = MethodHandles.Lookup.class;
            v73[1] = String.class;
            v73[2] = MethodType.class;
            v80 = MethodType.methodType();
            return false;
            v1181 = v71.findStatic();
            return false;
            v85 = new Class[3];
            v85[0] = Object.class;
            v85[1] = Long.TYPE;
            v85[2] = Long.TYPE;
            v94 = MethodType.methodType();
            v96 = new Object[3];
            v96[0] = v71;
            v96[1] = "\u00ef";
            v96[2] = v94;
            v1174 = InternalUtil.invokeMethodHandle();
            v1174 = InternalUtil.spreadOf();
            v100 = NewGlobalRef(v1174);
            v1174 = sub_46EF4360ED20(a1, 45996, v100);
        }
        v102 = new Object[3];
        v102[0] = v1176;
        v107 = Long.valueOf();
        v102[1] = v107;
        v108 = Long.valueOf();
        v102[2] = v108;
        v111 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(45997, v1174))) == 0) {
            v113 = Object.lookup();
            return false;
            v115 = new Class[3];
            v115[0] = MethodHandles.Lookup.class;
            v115[1] = String.class;
            v115[2] = MethodType.class;
            v122 = MethodType.methodType();
            return false;
            v1181 = v113.findStatic();
            v130 = new Class[4];
            v130[0] = Object.class;
            v130[1] = Object.class;
            v130[2] = Long.TYPE;
            v130[3] = Long.TYPE;
            v140 = MethodType.methodType();
            v142 = new Object[3];
            v142[0] = v113;
            v142[1] = "A";
            v142[2] = v140;
            v1174 = InternalUtil.invokeMethodHandle();
            v1174 = InternalUtil.spreadOf();
            v146 = NewGlobalRef(v1174);
            v1174 = sub_46EF4360ED20(a1, 45997, v146);
        }
        v148 = new Object[4];
        v148[0] = v69;
        v148[1] = v111;
        v153 = Long.valueOf();
        v148[2] = v153;
        v154 = Long.valueOf();
        v148[3] = v154;
        v158 = InternalUtil.invokeSpread();
        v1175 = v158.doubleValue();
        LOBYTE(InternalUtil.class) = v15 != 1;
        if (v15 <= 1) {
            // goto LABEL_353;
        }
        v1176 = v1175;
        if (v1175 == 0) {
            // goto LABEL_353;
        }
        if (self == 0) {
            v162 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_349;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_199;
            }
        }
        if (hF.class == 0) {
            // goto LABEL_199;
        }
        if (self.I == 0) {
            // goto LABEL_199;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_199;
        }
        if (((int)(NativeSupport.raw(46003, v1174))) != 0) {
            // goto LABEL_182;
        }
        if (Object.class == 0) {
            // goto LABEL_199;
        }
        if (lookup == 0) {
            // goto LABEL_199;
        }
        v165 = Object.lookup();
        // goto LABEL_199;
        v167 = env;
        if (Class.class == 0) {
            // goto LABEL_321;
        }
        v168 = NativeSupport.raw(a1, 3, Class.class, 0);
        v167 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_321;
        }
        NativeSupport.raw(a1, v168, 0, MethodHandles.Lookup.class);
        v167 = env;
        if (String.class == 0) {
            // goto LABEL_321;
        }
        NativeSupport.raw(a1, v168, 1, String.class);
        v167 = env;
        if (MethodType.class == 0) {
            // goto LABEL_321;
        }
        NativeSupport.raw(a1, v168, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_199;
        }
        v175 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_199;
        }
        // goto LABEL_199;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_199;
        }
        v177 = env;
        if (self.findStatic == 0) {
            v224 = NativeSupport.raw(a1);
            // label LABEL_200:
            v227 = env;
            if ((NativeSupport.raw(a1, v224, Pl.class)) == 0) {
                if ((v224 instanceof Pl) != 0) {
                    // label LABEL_526:
                    // goto LABEL_370;
                }
                // label LABEL_1042:
                v940 = env;
                // goto LABEL_1043;
            }
            if (((int)(NativeSupport.raw(46009, v1174))) != 0) {
                // label LABEL_412:
                v232 = env;
                v459 = NativeSupport.raw(a1, 3, Object.class, 0);
                v459[0] = v224;
                if (Long.class == 0) {
                    // goto LABEL_523;
                }
                if (Long.class == 0) {
                    // goto LABEL_523;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_523;
                }
                v465 = Long.valueOf();
                v459[1] = v465;
                if (NativeSupport.hasException()) {
                    // goto LABEL_523;
                }
                v466 = Long.valueOf();
                v459[2] = v466;
                if (NativeSupport.hasException()) {
                    // goto LABEL_523;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_523;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_523;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_523;
                }
                v470 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_523;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_523;
                }
                if (v470 != 0) {
                    Throw();
                    // goto LABEL_523;
                }
                v488 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_523;
                // label LABEL_848:
                v524 = NativeSupport.raw(a1);
                // label LABEL_524:
                v572 = env;
                if ((NativeSupport.raw(a1, v524, Pl.class)) != 0) {
                    // goto LABEL_526;
                }
                // goto LABEL_1042;
                // label LABEL_1041:
                NativeSupport.raw(a1);
                // goto LABEL_1042;
                // goto LABEL_477;
            }
            if (Object.class == 0) {
                // goto LABEL_523;
            }
            if (lookup == 0) {
                // goto LABEL_523;
            }
            v230 = Object.lookup();
            // goto LABEL_523;
            v232 = env;
            if (Class.class == 0) {
                // goto LABEL_477;
            }
            v233 = NativeSupport.raw(a1, 3, Class.class, 0);
            v232 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_477;
            }
            NativeSupport.raw(a1, v233, 0, MethodHandles.Lookup.class);
            v232 = env;
            if (String.class == 0) {
                // goto LABEL_477;
            }
            NativeSupport.raw(a1, v233, 1, String.class);
            v232 = env;
            if (MethodType.class == 0) {
                // goto LABEL_477;
            }
            NativeSupport.raw(a1, v233, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_523;
            }
            v240 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_523;
            }
            // goto LABEL_523;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_523;
            }
            v242 = env;
            v1140 = NativeSupport.raw(a1, "c");
            v230.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_523:
                v524 = NativeSupport.exceptionOccurred();
                // goto LABEL_524;
            }
            v248 = env;
            v249 = NativeSupport.raw(a1, 3, Class.class, 0, v1140, v240, MethodHandles.Lookup.class);
            v248 = env;
            NativeSupport.raw(a1, v249, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_230:
                v267 = NativeSupport.exceptionOccurred();
                // goto LABEL_368;
            }
            v254 = env;
            if (Long.TYPE == 0) {
                v267 = NativeSupport.raw(a1);
                // label LABEL_368:
                if ((v267 instanceof Pl) != 0) {
                    // label LABEL_370:
                    if (((int)(NativeSupport.raw(46015, v1174))) == 0) {
                        v412 = Object.lookup();
                        return false;
                        v414 = new Class[3];
                        v414[0] = MethodHandles.Lookup.class;
                        v414[1] = String.class;
                        v414[2] = MethodType.class;
                        v421 = MethodType.methodType();
                        return false;
                        v412.findStatic();
                        return false;
                        v426 = new Class[3];
                        v426[0] = Object.class;
                        v426[1] = Long.TYPE;
                        v426[2] = Long.TYPE;
                        v435 = MethodType.methodType();
                        v437 = new Object[3];
                        v437[0] = v412;
                        v437[1] = "A";
                        v437[2] = v435;
                        v1174 = InternalUtil.invokeMethodHandle();
                        v1174 = InternalUtil.spreadOf();
                        v443 = NewGlobalRef(v1174);
                        v1174 = sub_46EF4360ED20(a1, 46015, v443);
                    }
                    v445 = new Object[3];
                    v445[0] = v267;
                    v450 = Long.valueOf();
                    v445[1] = v450;
                    v451 = Long.valueOf();
                    v445[2] = v451;
                    v455 = InternalUtil.invokeSpread();
                    if (v455 == 0) {
                        // label LABEL_235:
                        return false;
                    }
                    // label LABEL_1040:
                    v940 = env;
                    // goto LABEL_1043;
                    return false;
                }
                // label LABEL_859:
                v940 = env;
                // label LABEL_1043:
                NativeSupport.raw(a1, v267);
                return false;
            }
            v256 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v249[1] = v256;
            v249[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_230;
            }
            v259 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_230;
            }
            v248 = env;
            v261 = NativeSupport.raw(a1, 3, Object.class, 0, v249);
            v261[0] = v230;
            v261[1] = "A";
            v261[2] = v259;
            if (InternalUtil.class == 0) {
                // goto LABEL_230;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_230;
            }
            v1174 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_230;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_230;
            }
            v1174 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_230;
            }
            v457 = NewGlobalRef(v1174);
            v1174 = sub_46EF4360ED20(a1, 46009, v457);
            // goto LABEL_412;
            v267 = NativeSupport.raw(a1);
            // goto LABEL_368;
            // goto LABEL_580;
            // label LABEL_478:
            v524 = NativeSupport.raw(a1);
            // goto LABEL_524;
            // label LABEL_579:
            NativeSupport.raw(a1);
            // label LABEL_581:
            // goto LABEL_1042;
        }
        NativeSupport.raw(a1, "c");
        v1181 = v165.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_199;
        }
        if (Boolean.class == 0) {
            // goto LABEL_199;
        }
        v162 = env;
        if (Boolean.TYPE == 0) {
            // label LABEL_349:
            v224 = NativeSupport.raw(a1);
            // goto LABEL_200;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v167 = env;
        if (Class.class == 0) {
            // goto LABEL_321;
        }
        v184 = NativeSupport.raw(a1, 4, Class.class, 0);
        v167 = env;
        if (Object.class == 0) {
            // goto LABEL_321;
        }
        NativeSupport.raw(a1, v184, 0, Object.class);
        if (Double.class == 0) {
            // label LABEL_199:
            v224 = NativeSupport.exceptionOccurred();
            // goto LABEL_200;
        }
        v162 = env;
        if (Double.TYPE == 0) {
            // goto LABEL_349;
        }
        v189 = NativeSupport.raw(a1, Double.class, Double.TYPE);
        v184[1] = v189;
        if (Long.class == 0) {
            // goto LABEL_199;
        }
        v162 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_349;
        }
        v194 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v184[2] = v194;
        v184[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_199;
        }
        v197 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_199;
        }
        v167 = env;
        if (Object.class == 0) {
            // goto LABEL_321;
        }
        v199 = NativeSupport.raw(a1, 3, Object.class, 0, v184, v175);
        v199[0] = v165;
        v199[1] = "\u00ef";
        v199[2] = v197;
        if (InternalUtil.class == 0) {
            // goto LABEL_199;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_199;
        }
        v1174 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_199;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_199;
        }
        v1174 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_199;
        }
        v205 = NewGlobalRef(v1174);
        v1174 = sub_46EF4360ED20(a1, 46003, v205);
        // label LABEL_182:
        v167 = env;
        if (Object.class == 0) {
            // label LABEL_321:
            v224 = NativeSupport.raw(a1);
            // goto LABEL_200;
        }
        v207 = NativeSupport.raw(a1, 4, Object.class, 0);
        v207[0] = v455;
        if (Double.class == 0) {
            // goto LABEL_199;
        }
        if (Double.class == 0) {
            // goto LABEL_199;
        }
        if (Double.valueOf == 0) {
            // goto LABEL_199;
        }
        v211 = Double.valueOf();
        v207[1] = v211;
        if (NativeSupport.hasException()) {
            // goto LABEL_199;
        }
        if (Long.class == 0) {
            // goto LABEL_199;
        }
        if (Long.class == 0) {
            // goto LABEL_199;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_199;
        }
        v217 = Long.valueOf();
        v207[2] = v217;
        if (NativeSupport.hasException()) {
            // goto LABEL_199;
        }
        v218 = Long.valueOf();
        v207[3] = v218;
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
        v222 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_199;
        }
        if (Boolean.class == 0) {
            // goto LABEL_199;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_199;
        }
        v1175 = (int)(v222.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_199;
        }
        v402 = ((int)v1175) == 0;
        if (v402) {
            v1176 = 3776;
            if (((int)(NativeSupport.raw(46010, v1174))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_523;
                }
                if (lookup == 0) {
                    // goto LABEL_523;
                }
                v472 = Object.lookup();
                // goto LABEL_523;
                v232 = env;
                if (Class.class == 0) {
                    // goto LABEL_477;
                }
                v474 = NativeSupport.raw(a1, 3, Class.class, 0);
                v232 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_477;
                }
                NativeSupport.raw(a1, v474, 0, MethodHandles.Lookup.class);
                v232 = env;
                if (String.class == 0) {
                    // goto LABEL_477;
                }
                NativeSupport.raw(a1, v474, 1, String.class);
                v232 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_477;
                }
                NativeSupport.raw(a1, v474, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_523;
                }
                v481 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_523;
                }
                // goto LABEL_523;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_523;
                }
                v242 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_478;
                }
                NativeSupport.raw(a1, aBxes);
                v472.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_523;
                }
                if (Integer.class == 0) {
                    // goto LABEL_523;
                }
                v488 = env;
                if (Integer.TYPE == 0) {
                    // goto LABEL_848;
                }
                NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v232 = env;
                if (Class.class == 0) {
                    // goto LABEL_477;
                }
                v491 = NativeSupport.raw(a1, 2, Class.class, 0);
                v491[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_523;
                }
                v488 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_848;
                }
                v496 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v491[1] = v496;
                if (MethodType.class == 0) {
                    // goto LABEL_523;
                }
                v498 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_523;
                }
                v232 = env;
                if (Object.class == 0) {
                    // label LABEL_477:
                    v524 = NativeSupport.raw(a1);
                    // goto LABEL_524;
                }
                v500 = NativeSupport.raw(a1, 3, Object.class, 0, v491, v481);
                v500[0] = v472;
                v500[1] = aWd;
                v500[2] = v498;
                if (InternalUtil.class == 0) {
                    // goto LABEL_523;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_523;
                }
                v1174 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_523;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_523;
                }
                v1174 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_523;
                }
                v506 = NewGlobalRef(v1174);
                v1174 = sub_46EF4360ED20(a1, 46010, v506);
            }
            v232 = env;
            v508 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_523;
            }
            if (Integer.class == 0) {
                // goto LABEL_523;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_523;
            }
            v512 = Integer.valueOf();
            v508[0] = v512;
            if (NativeSupport.hasException()) {
                // goto LABEL_523;
            }
            if (Long.class == 0) {
                // goto LABEL_523;
            }
            if (Long.class == 0) {
                // goto LABEL_523;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_523;
            }
            v516 = Long.valueOf();
            v508[1] = v516;
            if (NativeSupport.hasException()) {
                // goto LABEL_523;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_523;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_523;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_523;
            }
            v520 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_523;
            }
            if (Integer.class == 0) {
                // goto LABEL_523;
            }
            if (self.intValue == 0) {
                // goto LABEL_523;
            }
            v1176 = v520.intValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_523;
            }
            if (self == 0) {
                v488 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_848;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_523;
                }
            }
            self.X = (int)v1176;
            return false;
            // goto LABEL_523;
            // goto LABEL_477;
        }
        // label LABEL_353:
        if (v15 < 2) {
            v403 = -InternalUtil.class;
        }
        v1176 = v1175;
        if (v15 > 0) {
            if (v1175 != 0) {
                if (self == 0) {
                    v405 = env;
                    if (NullPointerException.class == 0) {
                        v225 = NativeSupport.raw(a1);
                        v227 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_579;
                        }
                        if ((NativeSupport.raw(a1, v225, Pl.class)) == 0) {
                            v573 = v225 instanceof Pl;
                            // label LABEL_959:
                            if (v573 == 0) {
                                // goto LABEL_1042;
                            }
                            // goto LABEL_960;
                        }
                        // goto LABEL_481;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_363;
                    }
                }
                // label LABEL_363:
                v225 = NativeSupport.exceptionOccurred();
                v227 = env;
                if (Pl.class == 0) {
                    // goto LABEL_579;
                }
                if ((NativeSupport.raw(a1, v225, Pl.class)) == 0) {
                    if ((v225 instanceof Pl) == 0) {
                        // goto LABEL_1042;
                    }
                    // label LABEL_960:
                    // goto LABEL_961;
                }
                // label LABEL_481:
                if (((int)(NativeSupport.raw(46016, v1174))) != 0) {
                    // goto LABEL_534;
                }
                if (Object.class == 0) {
                    // goto LABEL_852;
                }
                if (lookup == 0) {
                    // goto LABEL_852;
                }
                v528 = Object.lookup();
                // goto LABEL_852;
                v530 = env;
                if (Class.class == 0) {
                    // goto LABEL_849;
                }
                v531 = NativeSupport.raw(a1, 3, Class.class, 0);
                v530 = env;
                // label LABEL_849:
                v574 = NativeSupport.raw(a1);
                // goto LABEL_957;
                NativeSupport.raw(a1, v531, 2, v534);
                if (methodType == 0) {
                    // goto LABEL_852;
                }
                v538 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_852;
                }
                // goto LABEL_852;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_852;
                }
                v540 = env;
                if (self.findStatic == 0) {
                    v574 = NativeSupport.raw(a1);
                    // label LABEL_957:
                    v572 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_1041;
                    }
                    v573 = NativeSupport.raw(a1, v574, Pl.class);
                    // goto LABEL_959;
                }
                v1147 = NativeSupport.raw(a1, "c");
                v528.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_852:
                    v574 = NativeSupport.exceptionOccurred();
                    // goto LABEL_957;
                }
                v546 = env;
                v547 = NativeSupport.raw(a1, 3, Class.class, 0, v1147, v538, MethodHandles.Lookup.class);
                v546 = env;
                NativeSupport.raw(a1, v547, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_509;
                }
                v552 = env;
                if (Long.TYPE == 0) {
                    v565 = NativeSupport.raw(a1);
                    // goto LABEL_531;
                }
                v554 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v547[1] = v554;
                v547[2] = Long.TYPE;
                // label LABEL_509:
                // label LABEL_531:
                if ((v565 instanceof Pl) == 0) {
                    // goto LABEL_859;
                }
                // label LABEL_961:
                if (((int)(NativeSupport.raw(46017, v1174))) == 0) {
                    v1054 = Object.lookup();
                    return false;
                    v1056 = new Class[3];
                    v1056[0] = MethodHandles.Lookup.class;
                    v1056[1] = String.class;
                    v1056[2] = MethodType.class;
                    v1063 = MethodType.methodType();
                    return false;
                    v1054.findStatic();
                    return false;
                    v1068 = new Class[3];
                    v1068[0] = Object.class;
                    v1068[1] = Long.TYPE;
                    v1068[2] = Long.TYPE;
                    v1077 = MethodType.methodType();
                    v1079 = new Object[3];
                    v1079[0] = v1054;
                    v1079[1] = "A";
                    v1079[2] = v1077;
                    v1174 = InternalUtil.invokeMethodHandle();
                    v1174 = InternalUtil.spreadOf();
                    v1085 = NewGlobalRef(v1174);
                    // label LABEL_1029:
                    v1174 = sub_46EF4360ED20(a1, 46017, v1085);
                    // goto LABEL_1030;
                }
                // goto LABEL_1030;
                v546 = env;
                v559 = NativeSupport.raw(a1, 3, Object.class, 0, v547);
                v559[0] = v528;
                v559[1] = "A";
                v559[2] = v557;
                if (InternalUtil.class == 0) {
                    // goto LABEL_509;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_509;
                }
                v1174 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_509;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_509;
                }
                v1174 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_509;
                }
                v576 = NewGlobalRef(v1174);
                v1174 = sub_46EF4360ED20(a1, 46016, v576);
                // label LABEL_534:
                v530 = env;
                v578 = NativeSupport.raw(a1, 3, Object.class, 0);
                v578[0] = v565;
                v584 = Long.valueOf();
                v578[1] = v584;
                v585 = Long.valueOf();
                v578[2] = v585;
                v589 = InternalUtil.invokeSpread();
                if (v589 != 0) {
                    Throw();
                } else {
                    v936 = env;
                    if (NullPointerException.class == 0) {
                        v574 = NativeSupport.raw(a1);
                        // goto LABEL_957;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_852;
                // goto LABEL_849;
                v565 = NativeSupport.raw(a1);
                // goto LABEL_531;
                // label LABEL_580:
                v225 = NativeSupport.exceptionOccurred();
                // goto LABEL_581;
                if (((int)v589) != 0) {
                    return false;
                }
            }
            v1176 = v1175;
        }
        if (v1175 != 0) {
            if (self == 0) {
                v567 = env;
                if (NullPointerException.class == 0) {
                    v569 = NativeSupport.raw(a1);
                    // label LABEL_548:
                    v227 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_579;
                    }
                    if ((NativeSupport.raw(a1, v569, Pl.class)) == 0) {
                        v937 = v569 instanceof Pl;
                        // label LABEL_998:
                        if (v937 == 0) {
                            // goto LABEL_1042;
                        }
                        // label LABEL_1000:
                        if (((int)(NativeSupport.raw(46020, v1174))) == 0) {
                            v1092 = Object.lookup();
                            return false;
                            v1094 = new Class[3];
                            v1094[0] = MethodHandles.Lookup.class;
                            v1094[1] = String.class;
                            v1094[2] = MethodType.class;
                            v1101 = MethodType.methodType();
                            return false;
                            v1092.findStatic();
                            return false;
                            v1106 = new Class[3];
                            v1106[0] = Object.class;
                            v1106[1] = Long.TYPE;
                            v1106[2] = Long.TYPE;
                            v1115 = MethodType.methodType();
                            v1117 = new Object[3];
                            v1117[0] = v1092;
                            v1117[1] = "A";
                            v1117[2] = v1115;
                            v1174 = InternalUtil.invokeMethodHandle();
                            v1174 = InternalUtil.spreadOf();
                            v1085 = NewGlobalRef(v1174);
                            // goto LABEL_1029;
                        }
                        // label LABEL_1030:
                        v1124 = new Object[3];
                        v1124[0] = v569;
                        v1129 = Long.valueOf();
                        v1124[1] = v1129;
                        v1130 = Long.valueOf();
                        v1124[2] = v1130;
                        v1134 = InternalUtil.invokeSpread();
                        if (v1134 == 0) {
                            // goto LABEL_235;
                        }
                        // goto LABEL_1040;
                        return false;
                    }
                    if (((int)(NativeSupport.raw(46019, v1174))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_994;
                        }
                        if (lookup == 0) {
                            // goto LABEL_994;
                        }
                        v593 = Object.lookup();
                        // goto LABEL_994;
                        v595 = env;
                        if (Class.class == 0) {
                            // goto LABEL_991;
                        }
                        v596 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v595 = env;
                        // label LABEL_991:
                        v938 = NativeSupport.raw(a1);
                        // goto LABEL_996;
                        NativeSupport.raw(a1, v596, 2, v599);
                        if (methodType == 0) {
                            // goto LABEL_994;
                        }
                        v603 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_994;
                        }
                        // goto LABEL_994;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_994;
                        }
                        v605 = env;
                        if (self.findStatic == 0) {
                            v938 = NativeSupport.raw(a1);
                            // label LABEL_996:
                            v572 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_1041;
                            }
                            v937 = NativeSupport.raw(a1, v938, Pl.class);
                            // goto LABEL_998;
                        }
                        v1149 = NativeSupport.raw(a1, "c");
                        v593.findStatic();
                        if (NativeSupport.hasException()) {
                            // label LABEL_994:
                            v938 = NativeSupport.exceptionOccurred();
                            // goto LABEL_996;
                        }
                        if (Pl.class == 0) {
                            // goto LABEL_580;
                        }
                        v611 = env;
                        if (Class.class == 0) {
                            // goto LABEL_856;
                        }
                        v612 = NativeSupport.raw(a1, 3, Class.class, 0, v1149, v603, MethodHandles.Lookup.class);
                        v611 = env;
                        if (Object.class == 0) {
                            // goto LABEL_856;
                        }
                        NativeSupport.raw(a1, v612, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_578;
                        }
                        v617 = env;
                        if (Long.TYPE == 0) {
                            v630 = NativeSupport.raw(a1);
                            // goto LABEL_857;
                        }
                        v619 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v612[1] = v619;
                        v612[2] = Long.TYPE;
                        // label LABEL_578:
                        // label LABEL_857:
                        if ((v630 instanceof Pl) == 0) {
                            // goto LABEL_859;
                        }
                        // goto LABEL_1000;
                        v611 = env;
                        if (Object.class == 0) {
                            // label LABEL_856:
                            v630 = NativeSupport.raw(a1);
                            // goto LABEL_857;
                        }
                        v624 = NativeSupport.raw(a1, 3, Object.class, 0, v612);
                        v624[0] = v593;
                        v624[1] = "A";
                        v624[2] = v622;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_578;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_578;
                        }
                        v1174 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_578;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_578;
                        }
                        v1174 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_578;
                        }
                        v942 = NewGlobalRef(v1174);
                        v1174 = sub_46EF4360ED20(a1, 46019, v942);
                    }
                    v595 = env;
                    v944 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v944[0] = v630;
                    v950 = Long.valueOf();
                    v944[1] = v950;
                    v951 = Long.valueOf();
                    v944[2] = v951;
                    v955 = InternalUtil.invokeSpread();
                    if (v955 != 0) {
                        Throw();
                    } else {
                        v1089 = env;
                        if (NullPointerException.class == 0) {
                            v938 = NativeSupport.raw(a1);
                            // goto LABEL_996;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_994;
                    // goto LABEL_991;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_520;
                }
            }
            // label LABEL_520:
            v569 = NativeSupport.exceptionOccurred();
            // goto LABEL_548;
            if (v955 == 0) {
                return false;
            }
        }
        if (((int)(NativeSupport.raw(46021, v1174))) == 0) {
            v634 = Object.lookup();
            return false;
            v636 = new Class[3];
            v636[0] = MethodHandles.Lookup.class;
            v636[1] = String.class;
            v636[2] = MethodType.class;
            v643 = MethodType.methodType();
            return false;
            v634.findStatic();
            return false;
            v648 = new Class[3];
            v648[0] = Object.class;
            v648[1] = Long.TYPE;
            v648[2] = Long.TYPE;
            v657 = MethodType.methodType();
            v659 = new Object[3];
            v659[0] = v634;
            v659[1] = "\u00ef";
            v659[2] = v657;
            v1174 = InternalUtil.invokeMethodHandle();
            v1174 = InternalUtil.spreadOf();
            v665 = NewGlobalRef(v1174);
            v1174 = sub_46EF4360ED20(a1, 46021, v665);
        }
        v667 = new Object[3];
        v667[0] = self.Z;
        v672 = Long.valueOf();
        v667[1] = v672;
        v673 = Long.valueOf();
        v667[2] = v673;
        v677 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(46023, v1174))) == 0) {
            v679 = Object.lookup();
            return false;
            v681 = new Class[3];
            v681[0] = MethodHandles.Lookup.class;
            v681[1] = String.class;
            v681[2] = MethodType.class;
            v688 = MethodType.methodType();
            return false;
            v1179 = v679.findStatic();
            return false;
            v693 = new Class[3];
            v693[0] = Object.class;
            v693[1] = Long.TYPE;
            v693[2] = Long.TYPE;
            v702 = MethodType.methodType();
            v704 = new Object[3];
            v704[0] = v679;
            v704[1] = "\u00ef";
            v704[2] = v702;
            v1174 = InternalUtil.invokeMethodHandle();
            v1174 = InternalUtil.spreadOf();
            v708 = NewGlobalRef(v1174);
            v1174 = sub_46EF4360ED20(a1, 46023, v708);
        }
        v710 = new Object[3];
        v710[0] = v1176;
        v715 = Long.valueOf();
        v710[1] = v715;
        v716 = Long.valueOf();
        v710[2] = v716;
        v720 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(46024, v1174))) == 0) {
            v722 = Object.lookup();
            return false;
            v724 = new Class[3];
            v724[0] = MethodHandles.Lookup.class;
            v724[1] = String.class;
            v724[2] = MethodType.class;
            v731 = MethodType.methodType();
            return false;
            v1179 = v722.findStatic();
            v739 = new Class[4];
            v739[0] = Object.class;
            v739[1] = Object.class;
            v739[2] = Long.TYPE;
            v739[3] = Long.TYPE;
            v749 = MethodType.methodType();
            v751 = new Object[3];
            v751[0] = v722;
            v751[1] = "A";
            v751[2] = v749;
            v1174 = InternalUtil.invokeMethodHandle();
            v1174 = InternalUtil.spreadOf();
            v755 = NewGlobalRef(v1174);
            v1174 = sub_46EF4360ED20(a1, 46024, v755);
        }
        v757 = new Object[4];
        v757[0] = v677;
        v757[1] = v720;
        v762 = Long.valueOf();
        v757[2] = v762;
        v763 = Long.valueOf();
        v757[3] = v763;
        v767 = InternalUtil.invokeSpread();
        v1175 = v767.doubleValue();
        if (((int)(NativeSupport.raw(46025, v1174))) == 0) {
            v770 = Object.lookup();
            return false;
            v772 = new Class[3];
            v772[0] = MethodHandles.Lookup.class;
            v772[1] = String.class;
            v772[2] = MethodType.class;
            v779 = MethodType.methodType();
            return false;
            v1179 = v770.findStatic();
            return false;
            v784 = new Class[2];
            v784[0] = Long.TYPE;
            v784[1] = Long.TYPE;
            v792 = MethodType.methodType();
            v794 = new Object[3];
            v794[0] = v770;
            v794[1] = "\u00ea";
            v794[2] = v792;
            v1174 = InternalUtil.invokeMethodHandle();
            v1174 = InternalUtil.spreadOf();
            v798 = NewGlobalRef(v1174);
            v1174 = sub_46EF4360ED20(a1, 46025, v798);
        }
        v800 = new Object[2];
        v805 = Long.valueOf();
        v800[0] = v805;
        v806 = Long.valueOf();
        v800[1] = v806;
        v810 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(46026, v1174))) == 0) {
            v812 = Object.lookup();
            return false;
            v814 = new Class[3];
            v814[0] = MethodHandles.Lookup.class;
            v814[1] = String.class;
            v814[2] = MethodType.class;
            v821 = MethodType.methodType();
            return false;
            v1179 = v812.findStatic();
            return false;
            v826 = new Class[3];
            v826[0] = Object.class;
            v826[1] = Long.TYPE;
            v826[2] = Long.TYPE;
            v835 = MethodType.methodType();
            v837 = new Object[3];
            v837[0] = v812;
            v837[1] = "\u00ef";
            v837[2] = v835;
            v1174 = InternalUtil.invokeMethodHandle();
            v1174 = InternalUtil.spreadOf();
            v841 = NewGlobalRef(v1174);
            v1174 = sub_46EF4360ED20(a1, 46026, v841);
        }
        v843 = new Object[3];
        v843[0] = v810;
        v848 = Long.valueOf();
        v843[1] = v848;
        v849 = Long.valueOf();
        v843[2] = v849;
        v853 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(46028, v1174))) == 0) {
            v855 = Object.lookup();
            return false;
            v857 = new Class[3];
            v857[0] = MethodHandles.Lookup.class;
            v857[1] = String.class;
            v857[2] = MethodType.class;
            v864 = MethodType.methodType();
            return false;
            v1179 = v855.findStatic();
            return false;
            v869 = new Class[3];
            v869[0] = Object.class;
            v869[1] = Long.TYPE;
            v869[2] = Long.TYPE;
            v878 = MethodType.methodType();
            v880 = new Object[3];
            v880[0] = v855;
            v880[1] = "\u00ef";
            v880[2] = v878;
            v1174 = InternalUtil.invokeMethodHandle();
            v1174 = InternalUtil.spreadOf();
            v884 = NewGlobalRef(v1174);
            v1174 = sub_46EF4360ED20(a1, 46028, v884);
        }
        v886 = new Object[3];
        v886[0] = v853;
        v891 = Long.valueOf();
        v886[1] = v891;
        v892 = Long.valueOf();
        v886[2] = v892;
        v896 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(46029, v1174))) == 0) {
            v898 = Object.lookup();
            return false;
            v900 = new Class[3];
            v900[0] = MethodHandles.Lookup.class;
            v900[1] = String.class;
            v900[2] = MethodType.class;
            v907 = MethodType.methodType();
            return false;
            v1179 = v898.findStatic();
            return false;
            v912 = new Class[3];
            v912[0] = Object.class;
            v912[1] = Long.TYPE;
            v912[2] = Long.TYPE;
            v921 = MethodType.methodType();
            v923 = new Object[3];
            v923[0] = v898;
            v923[1] = "\u00ef";
            v923[2] = v921;
            v1174 = InternalUtil.invokeMethodHandle();
            v1174 = InternalUtil.spreadOf();
            v927 = NewGlobalRef(v1174);
            v1174 = sub_46EF4360ED20(a1, 46029, v927);
        }
        v929 = new Object[3];
        v929[0] = v896;
        v934 = Long.valueOf();
        v929[1] = v934;
        v956 = Long.valueOf();
        v929[2] = v956;
        v960 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(46030, v1174))) == 0) {
            v962 = Object.lookup();
            return false;
            v964 = new Class[3];
            v964[0] = MethodHandles.Lookup.class;
            v964[1] = String.class;
            v964[2] = MethodType.class;
            v971 = MethodType.methodType();
            return false;
            v1182 = v962.findStatic();
            return false;
            v976 = new Class[3];
            v976[0] = Object.class;
            v976[1] = Long.TYPE;
            v976[2] = Long.TYPE;
            v985 = MethodType.methodType();
            v987 = new Object[3];
            v987[0] = v962;
            v987[1] = "\u00ef";
            v987[2] = v985;
            v1174 = InternalUtil.invokeMethodHandle();
            v1174 = InternalUtil.spreadOf();
            v991 = NewGlobalRef(v1174);
            v1174 = sub_46EF4360ED20(a1, 46030, v991);
        }
        v993 = new Object[3];
        v993[0] = v1176;
        v998 = Long.valueOf();
        v993[1] = v998;
        v999 = Long.valueOf();
        v993[2] = v999;
        v1003 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(46031, v1174))) == 0) {
            v1005 = Object.lookup();
            return false;
            v1007 = new Class[3];
            v1007[0] = MethodHandles.Lookup.class;
            v1007[1] = String.class;
            v1007[2] = MethodType.class;
            v1014 = MethodType.methodType();
            return false;
            v1178 = v1005.findStatic();
            v1022 = new Class[4];
            v1022[0] = Object.class;
            v1022[1] = Object.class;
            v1022[2] = Long.TYPE;
            v1022[3] = Long.TYPE;
            v1032 = MethodType.methodType();
            v1034 = new Object[3];
            v1034[0] = v1005;
            v1034[1] = "A";
            v1034[2] = v1032;
            v1174 = InternalUtil.invokeMethodHandle();
            v1174 = InternalUtil.spreadOf();
            v1038 = NewGlobalRef(v1174);
            v1174 = sub_46EF4360ED20(a1, 46031, v1038);
        }
        v1040 = new Object[4];
        v1040[0] = v960;
        v1040[1] = v1003;
        v1045 = Long.valueOf();
        v1040[2] = v1045;
        v1046 = Long.valueOf();
        v1040[3] = v1046;
        v1050 = InternalUtil.invokeSpread();
        v1175 = v1050.doubleValue();
    }

    private zr x(Object[] arg0) {
        // non-native method; body present in original jar bytecode
        return null;
    }

    // native EA: 0x46ef39f6c6c0  (([Ljava/lang/Object;)V)
    // lift confidence: medium
    private void U(Object[] arg0) {
            byte v8;
            long v16;
            long v20;
            long v24;
            long v28;
            int v30;
            long v38;
            long v40;
            long v46;
            long v55;
            long v63;
            long v65;
            long v71;
            Object[] v76 = new Object[2];

        if (arg0 == 0) {
            // goto LABEL_36;
        }
        if (arg0.length <= 0) {
            // goto LABEL_36;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_36:
            return;
        }
        if (arg0[0] != 0) {
            arg0[0].longValue();
            self.Z = 0;
            if (((int)(NativeSupport.raw(46002, stack))) == 0) {
                v38 = Object.lookup();
                return;
                v40 = new Class[3];
                v40[0] = MethodHandles.Lookup.class;
                v40[1] = String.class;
                v40[2] = MethodType.class;
                v46 = MethodType.methodType();
                return;
                v38.findStatic();
                v55 = new Class[2];
                v55[0] = Integer.TYPE;
                v55[1] = Long.TYPE;
                v63 = MethodType.methodType();
                v65 = new Object[3];
                v65[0] = v38;
                v65[1] = aWd;
                v65[2] = v63;
                v71 = NewGlobalRef(InternalUtil.spreadOf());
            }
            v16 = new Object[2];
            v20 = Integer.valueOf();
            v16[0] = v20;
            v24 = Long.valueOf();
            v16[1] = v24;
            v28 = InternalUtil.invokeSpread();
            v30 = v28.intValue();
            self.X = v30;
        }
    }

    // native EA: 0x46ef39f6d3f0  (()La/bZ;)
    // lift confidence: high
    public bZ O() {
            return self.S;
    }

    // native EA: 0x46ef39f6d4f0  (()La/ri;)
    // lift confidence: high
    public ri D() {
            return self.u;
    }

    // native EA: 0x46ef39f6d5f0  (()La/ri;)
    // lift confidence: high
    public ri O() {
            return self.A;
    }

    // native EA: 0x46ef39f6d6f0  (()La/bJ;)
    // lift confidence: high
    public bJ o() {
            return self.q;
    }

    // native EA: 0x46ef39f6d7f0  (()La/bJ;)
    // lift confidence: high
    public bJ P() {
            return self.I;
    }

    // native EA: 0x46ef39f6d8f0  (()La/AQ;)
    // lift confidence: high
    public AQ v() {
            return self.r;
    }

    // native EA: 0x46ef39f6d9f0  (()La/bN;)
    // lift confidence: high
    public bN b() {
            return self.G;
    }

    // native EA: 0x46ef39f6daf0  (()La/AQ;)
    // lift confidence: high
    public AQ E() {
            return self.c;
    }

    // native EA: 0x46ef39f6dbf0  (()La/AQ;)
    // lift confidence: high
    public AQ e() {
            return self.j;
    }

    // native EA: 0x46ef39f6dcf0  (()La/PW;)
    // lift confidence: high
    public PW G() {
            return self.v;
    }

    // native EA: 0x46ef39f6ddf0  (()La/aZ;)
    // lift confidence: high
    public aZ v() {
            return self.o;
    }

    // native EA: 0x46ef39f6def0  (()La/nI;)
    // lift confidence: high
    public nI N() {
            return self.d;
    }

    // native EA: 0x46ef39f6dff0  (()La/mz;)
    // lift confidence: high
    public mz M() {
            return self.M;
    }

    // native EA: 0x46ef39f729a0  (()I)
    // lift confidence: high
    public int f() {
            return self.f;
    }

    // native EA: 0x46ef39f6e0f0  (()La/W5;)
    // lift confidence: high
    public W5 N() {
            return self.Z;
    }

    // native EA: 0x46ef39f6e1f0  (()Z)
    // lift confidence: high
    public boolean d() {
            return (self.X != 0);
    }

    private void lambda$submit$0(br arg0, J arg1, long arg2) {
        // non-native method; body present in original jar bytecode
    }

    // native EA: 0x46ef39f6e2f0  ((JII)V)
    // lift confidence: low
    private void lambda$resetOnGameThread$0(long arg0, int arg1, int arg2) {
            long v11;
            long v13;
            long v18;
            long v19;
            long v23;
            int v26;
            long v29;
            long v31;
            long v38;
            long v46;
            long v52;
            long v55;
            long v57;
            long v63;
            long v65;
            long v66;
            long v72;
            long v73;
            long v75;
            long v77;
            long v80;
            long v81;
            long v84;
            long v88;
            long v89;
            long v95;
            long v96;
            long v100;
            long v106;
            long v107;
            long v109;
            long v111;
            long v112;
            long v113;
            long v117;
            long v118;
            long v124;
            long v125;
            long v129;
            long v133;
            long v134;
            long v140;
            long v141;
            long v145;
            long v147;
            long v148;
            byte v149;
            long v151;
            long v152;
            byte v155;
            long v157;
            long v158;
            long v164;
            long v166;
            long v172;
            long v174;
            long v175;
            long v180;
            long v184;
            long v186;
            long v192;
            long v194;
            long v195;
            long v202;
            long v204;
            long v210;
            long v212;
            long v213;
            long v218;
            long v221;
            long v223;
            long v229;
            long v230;
            long v232;
            long v235;
            long v239;
            long v241;
            long v247;
            long v248;
            long v253;
            long v255;
            long v258;
            long v259;
            long v261;
            long v263;
            long v265;
            long v272;
            long v277;
            long v286;
            long v288;
            long v294;
            long v298;
            long v305;
            long v307;
            long v313;
            long v314;
            long v319;
            long v321;
            long v324;
            long v325;
            long v328;
            long v330;
            long v333;
            long v338;
            long v339;
            long v343;
            long v344;
            long v347;
            long v349;
            long v356;
            long v361;
            long v370;
            long v372;
            long v380;
            long v386;
            long v390;
            long v396;
            long v400;
            long v402;
            long v405;
            long v412;
            Object[] v413 = new Object[4];
            long v414;
            long v416;
            long v418;

        v412 = arg1 | ((long)(arg0 << 32));
        v11 = v412 ^ hF.a;
        if (((int)(NativeSupport.raw(46007, v414))) == 0) {
            v29 = Object.lookup();
            return;
            v31 = new Class[3];
            v31[0] = MethodHandles.Lookup.class;
            v31[1] = String.class;
            v31[2] = MethodType.class;
            v38 = MethodType.methodType();
            v29.findStatic();
            v46 = new Class[2];
            v52 = GetStaticObjectField(Long.class);
            v46[0] = v52;
            v46[1] = Long.TYPE;
            v55 = MethodType.methodType();
            v57 = new Object[3];
            v57[0] = v29;
            v57[1] = "A";
            v57[2] = v55;
            v414 = InternalUtil.invokeMethodHandle();
            v414 = InternalUtil.spreadOf();
            v63 = NewGlobalRef(v414);
            v414 = sub_46EF4360ED20(a1, 46007, v63);
        }
        v13 = new Object[2];
        v18 = Long.valueOf();
        v13[0] = v18;
        v19 = Long.valueOf();
        v13[1] = v19;
        v23 = InternalUtil.invokeSpread();
        v412 = v23.intValue();
        if (v412 != 0) {
            // label LABEL_18:
            if (arg0 <= 0) {
                v26 = -(arg0 != 0);
            }
            if (arg0 < 0) {
                // goto LABEL_23;
            }
            if (v412 != 0) {
                // label LABEL_22:
                // label LABEL_23:
                self.f = (int)arg2;
                return;
            }
            if (((int)(NativeSupport.raw(46014, v414))) != 0) {
                // goto LABEL_82;
            }
            // label LABEL_112:
            v112 = NativeSupport.exceptionOccurred();
            // goto LABEL_113;
            v194 = env;
            if (Class.class == 0) {
                // goto LABEL_269;
            }
            v195 = NativeSupport.raw(a1, 3, Class.class, 0);
            v194 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_269;
            }
            NativeSupport.raw(a1, v195, 0, MethodHandles.Lookup.class);
            v194 = env;
            if (String.class == 0) {
                // goto LABEL_269;
            }
            NativeSupport.raw(a1, v195, 1, String.class);
            v194 = env;
            if (MethodType.class == 0) {
                // goto LABEL_269;
            }
            NativeSupport.raw(a1, v195, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_112;
            }
            v202 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_112;
            }
            // goto LABEL_112;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_112;
            }
            v204 = env;
            if (self.findStatic != 0) {
                NativeSupport.raw(a1, "c");
                v111.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_112;
                }
                if (Boolean.class == 0) {
                    // goto LABEL_112;
                }
                v210 = env;
                v416 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                v194 = env;
                // label LABEL_269:
                v112 = NativeSupport.raw(a1);
                // goto LABEL_113;
                NativeSupport.raw(a1, v212, 0, v213);
                if (Long.class == 0) {
                    // goto LABEL_112;
                }
                v210 = env;
                v218 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v212[1] = v218;
                v212[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_112;
                }
                v221 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_112;
                }
                v194 = env;
                v223 = NativeSupport.raw(a1, 3, Object.class, 0, v212, v202);
                v223[0] = v111;
                v223[1] = "\u00ef";
                v223[2] = v221;
                v414 = InternalUtil.invokeMethodHandle();
                v414 = InternalUtil.spreadOf();
                v229 = NewGlobalRef(v414);
                v414 = sub_46EF4360ED20(a1, 46014, v229);
                // label LABEL_82:
                v88 = env;
                if (Object.class == 0) {
                    v113 = NativeSupport.raw(a1);
                    v84 = env;
                    if ((NativeSupport.raw(a1, v113, Pl.class)) == 0) {
                        v155 = v113 instanceof Pl;
                        // goto LABEL_306;
                    }
                    // label LABEL_115:
                    if (((int)(NativeSupport.raw(46018, v414))) != 0) {
                        // goto LABEL_116;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_303;
                    }
                    if (lookup == 0) {
                        // goto LABEL_303;
                    }
                    v151 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_154;
                    }
                    // goto LABEL_303;
                    v106 = env;
                    if (Class.class == 0) {
                        // goto LABEL_289;
                    }
                    v298 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v106 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_289;
                    }
                    NativeSupport.raw(a1, v298, 0, MethodHandles.Lookup.class);
                    v106 = env;
                    if (String.class == 0) {
                        // goto LABEL_289;
                    }
                    NativeSupport.raw(a1, v298, 1, String.class);
                    v106 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_289;
                    }
                    NativeSupport.raw(a1, v298, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_154;
                    }
                    v305 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_154;
                    }
                    // goto LABEL_154;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_154;
                    }
                    v307 = env;
                    if (self.findStatic == 0) {
                        v152 = NativeSupport.raw(a1);
                        // goto LABEL_290;
                    }
                    v405 = NativeSupport.raw(a1, "c");
                    v151.findStatic();
                    if (NativeSupport.hasException()) {
                        // label LABEL_154:
                        v152 = NativeSupport.exceptionOccurred();
                        // goto LABEL_290;
                    }
                    v313 = env;
                    v314 = NativeSupport.raw(a1, 3, Class.class, 0, v405, v305);
                    v313 = env;
                    NativeSupport.raw(a1, v314, 0, Object.class);
                    if (Long.class == 0) {
                        // label LABEL_288:
                        v325 = NativeSupport.exceptionOccurred();
                        // goto LABEL_377;
                    }
                    v319 = env;
                    if (Long.TYPE == 0) {
                        v325 = NativeSupport.raw(a1);
                        // goto LABEL_377;
                    }
                    v321 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v314[1] = v321;
                    v314[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_288;
                    }
                    v324 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_288;
                    }
                    v313 = env;
                    v390 = NativeSupport.raw(a1, 3, Object.class, 0, v314);
                    v390[0] = v151;
                    v390[1] = "A";
                    v390[2] = v324;
                    v414 = InternalUtil.invokeMethodHandle();
                    v414 = InternalUtil.spreadOf();
                    v396 = NewGlobalRef(v414);
                    v414 = sub_46EF4360ED20(a1, 46018, v396);
                    // label LABEL_116:
                    v117 = env;
                    if (Object.class == 0) {
                        v230 = NativeSupport.raw(a1);
                        // goto LABEL_304;
                    }
                    v118 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v118[0] = v113;
                    v124 = Long.valueOf();
                    v118[1] = v124;
                    v125 = Long.valueOf();
                    v118[2] = v125;
                    v129 = InternalUtil.invokeSpread();
                    if (v129 != 0) {
                        Throw();
                    } else {
                        v330 = env;
                        if (NullPointerException.class == 0) {
                            v230 = NativeSupport.raw(a1);
                            // label LABEL_304:
                            v261 = env;
                            v155 = NativeSupport.raw(a1, v230, Pl.class);
                            // label LABEL_306:
                            if (v155 != 0) {
                                // goto LABEL_307;
                            }
                            // label LABEL_321:
                            v344 = env;
                            // goto LABEL_322;
                            // label LABEL_320:
                            NativeSupport.raw(a1);
                            // goto LABEL_321;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // label LABEL_303:
                    v230 = NativeSupport.exceptionOccurred();
                    // goto LABEL_304;
                    // goto LABEL_288;
                    v325 = NativeSupport.raw(a1);
                    // label LABEL_377:
                    if ((v325 instanceof Pl) != 0) {
                        // goto LABEL_308;
                    }
                    // label LABEL_379:
                    v344 = env;
                    // goto LABEL_322;
                    // goto LABEL_300;
                    // label LABEL_160:
                    NativeSupport.raw(a1);
                    // label LABEL_161:
                    // goto LABEL_321;
                }
                v89 = NativeSupport.raw(a1, 3, Object.class, 0);
                v89[0] = v325;
                v95 = Long.valueOf();
                v89[1] = v95;
                v96 = Long.valueOf();
                v89[2] = v96;
                v100 = InternalUtil.invokeSpread();
                v412 = (int)(v100.booleanValue());
                if (((int)v412) == 0) {
                    return;
                }
                if (Object.class == 0) {
                    // goto LABEL_154;
                }
                // goto LABEL_154;
                if (Long.class == 0) {
                    // goto LABEL_154;
                }
                if (Long.class == 0) {
                    // goto LABEL_154;
                }
                v106 = env;
                if (NativeSupport.hasException()) {
                    // goto LABEL_154;
                }
                v107 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] v11 ^ 0x5A0FF5DF4B43[0] = /*value unresolved*/ null;
                if (NativeSupport.hasException()) {
                    // goto LABEL_154;
                }
                if (hF.class == 0) {
                    // goto LABEL_154;
                }
                if (self.k == 0) {
                    // goto LABEL_154;
                }
                self.k(v11 ^ 0x5A0FF5DF4B43);
                // goto LABEL_22;
                // goto LABEL_154;
                v400 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_154;
                v152 = NativeSupport.raw(a1);
                // label LABEL_290:
                v261 = env;
                if ((NativeSupport.raw(a1, v152, Pl.class)) == 0) {
                    // goto LABEL_321;
                }
                // goto LABEL_307;
                // goto LABEL_320;
                // label LABEL_289:
                v152 = NativeSupport.raw(a1);
                // goto LABEL_290;
                // goto LABEL_112;
                // goto LABEL_112;
                // goto LABEL_269;
                v112 = NativeSupport.raw(a1);
            } else {
                v112 = NativeSupport.raw(a1);
            }
            // label LABEL_113:
            v84 = env;
            if ((NativeSupport.raw(a1, v112, Pl.class)) == 0) {
                if ((v112 instanceof Pl) == 0) {
                    // goto LABEL_321;
                }
                // label LABEL_307:
                // label LABEL_308:
                if (((int)(NativeSupport.raw(46022, v414))) != 0) {
                    // goto LABEL_309;
                }
                v347 = Object.lookup();
                return;
                v349 = new Class[3];
                v349[0] = MethodHandles.Lookup.class;
                v349[1] = String.class;
                v349[2] = MethodType.class;
                v356 = MethodType.methodType();
                return;
                v347.findStatic();
                return;
                v361 = new Class[3];
                v361[0] = Object.class;
                v361[1] = Long.TYPE;
                v361[2] = Long.TYPE;
                v370 = MethodType.methodType();
                v372 = new Object[3];
                v372[0] = v347;
                v372[1] = "A";
                v372[2] = v370;
                v414 = InternalUtil.invokeMethodHandle();
                v414 = InternalUtil.spreadOf();
                v294 = NewGlobalRef(v414);
                // label LABEL_351:
                v414 = sub_46EF4360ED20(a1, 46022, v294);
                // goto LABEL_309;
            }
            // goto LABEL_115;
            // goto LABEL_160;
        }
        if (((int)(NativeSupport.raw(46008, v414))) != 0) {
            // goto LABEL_55;
        }
        if (Object.class == 0) {
            // goto LABEL_73;
        }
        if (lookup == 0) {
            // goto LABEL_73;
        }
        v80 = Object.lookup();
        // goto LABEL_73;
        v157 = env;
        if (Class.class == 0) {
            // goto LABEL_188;
        }
        v158 = NativeSupport.raw(a1, 3, Class.class, 0);
        v157 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_188;
        }
        NativeSupport.raw(a1, v158, 0, MethodHandles.Lookup.class);
        v157 = env;
        if (String.class == 0) {
            // goto LABEL_188;
        }
        NativeSupport.raw(a1, v158, 1, String.class);
        v157 = env;
        if (MethodType.class == 0) {
            // goto LABEL_188;
        }
        NativeSupport.raw(a1, v158, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_73;
        }
        v164 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        // goto LABEL_73;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_73;
        }
        v166 = env;
        if (self.findStatic == 0) {
            v81 = NativeSupport.raw(a1);
            // goto LABEL_74;
        }
        NativeSupport.raw(a1, "c");
        v80.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        if (Boolean.class == 0) {
            // goto LABEL_73;
        }
        v172 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_298;
        }
        v418 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v157 = env;
        // label LABEL_188:
        v81 = NativeSupport.raw(a1);
        // goto LABEL_74;
        NativeSupport.raw(a1, v174, 0, v175);
        if (Long.class == 0) {
            // goto LABEL_73;
        }
        v172 = env;
        if (Long.TYPE == 0) {
            // label LABEL_298:
            v81 = NativeSupport.raw(a1);
            // label LABEL_74:
            v84 = env;
            if (Pl.class == 0) {
                // goto LABEL_160;
            }
            if ((NativeSupport.raw(a1, v81, Pl.class)) == 0) {
                if ((v81 instanceof Pl) == 0) {
                    // goto LABEL_321;
                }
                // label LABEL_239:
                // goto LABEL_240;
            }
            // goto LABEL_132;
        }
        v180 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v174[1] = v180;
        v174[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_73;
        }
        v184 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        v157 = env;
        if (Object.class == 0) {
            // goto LABEL_188;
        }
        v186 = NativeSupport.raw(a1, 3, Object.class, 0, v174, v164);
        v186[0] = v80;
        v186[1] = "\u00ef";
        v186[2] = v184;
        if (InternalUtil.class == 0) {
            // goto LABEL_73;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_73;
        }
        v414 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_73;
        }
        v414 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        v192 = NewGlobalRef(v414);
        v414 = sub_46EF4360ED20(a1, 46008, v192);
        // label LABEL_55:
        v65 = env;
        v66 = NativeSupport.raw(a1, 3, Object.class, 0);
        v66[0] = v81;
        if (Long.class == 0) {
            // goto LABEL_108;
        }
        if (Long.class == 0) {
            // goto LABEL_108;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_108;
        }
        v72 = Long.valueOf();
        v66[1] = v72;
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        v73 = Long.valueOf();
        v66[2] = v73;
        if (NativeSupport.hasException()) {
            // goto LABEL_73;
        }
        // label LABEL_108:
        v109 = NativeSupport.exceptionOccurred();
        // goto LABEL_130;
        v77 = v75.method();
        v412 = (int)(v77.booleanValue());
        if (((int)v412) == 0) {
            return;
        }
        // goto LABEL_18;
        // goto LABEL_73;
        // goto LABEL_108;
        // label LABEL_73:
        v81 = NativeSupport.exceptionOccurred();
        // goto LABEL_74;
        v109 = NativeSupport.raw(a1);
        // label LABEL_130:
        v84 = env;
        if (Pl.class == 0) {
            // goto LABEL_160;
        }
        if ((NativeSupport.raw(a1, v109, Pl.class)) == 0) {
            v149 = v109 instanceof Pl;
            // label LABEL_238:
            if (v149 == 0) {
                // goto LABEL_321;
            }
            // goto LABEL_239;
        }
        // label LABEL_132:
        if (((int)(NativeSupport.raw(46011, v414))) != 0) {
            // goto LABEL_133;
        }
        // label LABEL_149:
        v148 = NativeSupport.exceptionOccurred();
        // label LABEL_236:
        v261 = env;
        if (Pl.class == 0) {
            // goto LABEL_320;
        }
        v149 = NativeSupport.raw(a1, v148, Pl.class);
        // goto LABEL_238;
        v133 = env;
        if (Class.class == 0) {
            // goto LABEL_235;
        }
        v232 = NativeSupport.raw(a1, 3, Class.class, 0);
        v133 = env;
        // label LABEL_235:
        v148 = NativeSupport.raw(a1);
        // goto LABEL_236;
        NativeSupport.raw(a1, v232, 2, v235);
        if (methodType == 0) {
            // goto LABEL_149;
        }
        v239 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_149;
        }
        // goto LABEL_149;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_149;
        }
        v241 = env;
        if (self.findStatic == 0) {
            v148 = NativeSupport.raw(a1);
            // goto LABEL_236;
        }
        v402 = NativeSupport.raw(a1, "c");
        v147.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_149;
        }
        if (Pl.class == 0) {
            // label LABEL_300:
            NativeSupport.exceptionOccurred();
            // goto LABEL_161;
        }
        v247 = env;
        if (Class.class == 0) {
            // goto LABEL_366;
        }
        v248 = NativeSupport.raw(a1, 3, Class.class, 0, v402, v239);
        v247 = env;
        if (Object.class == 0) {
            // goto LABEL_366;
        }
        NativeSupport.raw(a1, v248, 0, Object.class);
        v253 = env;
        if (Long.TYPE == 0) {
            v259 = NativeSupport.raw(a1);
            // goto LABEL_367;
        }
        v255 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v248[1] = v255;
        v248[2] = Long.TYPE;
        v258 = Object.methodType();
        v247 = env;
        v380 = NativeSupport.raw(a1, 3, Object.class, 0, v248);
        v380[0] = v147;
        v380[1] = "A";
        v380[2] = v258;
        v414 = InternalUtil.invokeMethodHandle();
        v414 = InternalUtil.spreadOf();
        v386 = NewGlobalRef(v414);
        v414 = sub_46EF4360ED20(a1, 46011, v386);
        // label LABEL_133:
        v133 = env;
        v134 = NativeSupport.raw(a1, 3, Object.class, 0);
        v134[0] = v109;
        v140 = Long.valueOf();
        v134[1] = v140;
        v141 = Long.valueOf();
        v134[2] = v141;
        v145 = InternalUtil.invokeSpread();
        if (v145 != 0) {
            Throw();
        } else {
            v328 = env;
            if (NullPointerException.class == 0) {
                v148 = NativeSupport.raw(a1);
                // goto LABEL_236;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // goto LABEL_149;
        // goto LABEL_235;
        // goto LABEL_234;
        // label LABEL_366:
        v259 = NativeSupport.raw(a1);
        // goto LABEL_367;
        // label LABEL_234:
        v259 = NativeSupport.exceptionOccurred();
        // label LABEL_367:
        if ((v259 instanceof Pl) == 0) {
            // goto LABEL_379;
        }
        // label LABEL_240:
        if (((int)(NativeSupport.raw(46012, v414))) == 0) {
            v263 = Object.lookup();
            return;
            v265 = new Class[3];
            v265[0] = MethodHandles.Lookup.class;
            v265[1] = String.class;
            v265[2] = MethodType.class;
            v272 = MethodType.methodType();
            return;
            v263.findStatic();
            return;
            v277 = new Class[3];
            v277[0] = Object.class;
            v277[1] = Long.TYPE;
            v277[2] = Long.TYPE;
            v286 = MethodType.methodType();
            v288 = new Object[3];
            v288[0] = v263;
            v288[1] = "A";
            v288[2] = v286;
            v414 = InternalUtil.invokeMethodHandle();
            v414 = InternalUtil.spreadOf();
            v294 = NewGlobalRef(v414);
            // goto LABEL_351;
        }
        // label LABEL_309:
        v333 = new Object[3];
        v333[0] = v259;
        v338 = Long.valueOf();
        v333[1] = v338;
        v339 = Long.valueOf();
        v333[2] = v339;
        v343 = InternalUtil.invokeSpread();
        if (v343 != 0) {
            v344 = env;
            // label LABEL_322:
            NativeSupport.raw(a1);
            return;
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef39f72aa0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef39f72ab0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef39f73240  ((IJ)Ljava/lang/String;)
    // lift confidence: low
    private static String a(int arg0, long arg1) {
            int v6;
            long v9;
            long v22;
            long v25;
            long v29;
            long v30;
            long v36;
            long v41;
            long v47;
            int v50;
            long v51;
            long v56;
            long v58;
            int v59;
            long v71;
            long v73;
            long v76;
            long v77;
            long v84;
            long v87;
            byte v98;
            long v106;
            long v108;
            long v110;
            long v112;
            long v129;
            long v130;
            long v131;
            long v132;
            long v133;
            long v136;
            long v139;
            long v140;
            long v141;
            long v142;
            Object[] v156 = new Object[2];
            Object[] v158 = new Object[13];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x3F86;
        v129 = v6;
        if (UUID.class == 0) {
            // goto LABEL_186;
        }
        v9 = new UUID();
        if (v9 == 0) {
            // goto LABEL_186;
        }
        if (self. >= init>) {
            // goto LABEL_186;
        }
        if (v9 == 0) {
            // goto LABEL_183;
        }
        super.<init>(v6);
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        if (hF.class == 0) {
            // goto LABEL_186;
        }
        if (hF.g == 0) {
            // goto LABEL_186;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        if (Map.class == 0) {
            // goto LABEL_186;
        }
        if (self.get == 0) {
            // goto LABEL_186;
        }
        if (hF.g == 0) {
            // goto LABEL_183;
        }
        v129 = hF.g.get(v9);
        if (NativeSupport.hasException()) {
            // goto LABEL_186;
        }
        if (v129 != 0) {
            // label LABEL_15:
            if (String.class == 0) {
                // goto LABEL_186;
            }
            if ((v129 instanceof String) != 0) {
                if (0 != 0) {
                    PopLocalFrame(v129);
                }
                return null;
            }
            // label LABEL_189:
            // label LABEL_190:
            // goto LABEL_184;
        }
        if (Thread.class == 0) {
            // goto LABEL_23;
        }
        if (Thread.class == 0) {
            // goto LABEL_23;
        }
        if (Thread.currentThread == 0) {
            // goto LABEL_23;
        }
        v129 = Thread.currentThread();
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (self.threadId == 0) {
            // goto LABEL_23;
        }
        if (v129 == 0) {
            // goto LABEL_106;
        }
        v129 = v129.threadId();
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (Long.class == 0) {
            // goto LABEL_23;
        }
        if (Long.class == 0) {
            // goto LABEL_23;
        }
        v36 = env;
        if (Long.valueOf == 0) {
            // goto LABEL_110;
        }
        v129 = NativeSupport.raw(a1, Long.class, Long.valueOf, v129);
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (hF.class == 0) {
            // goto LABEL_23;
        }
        if (hF.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (hF.h == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, hF.class, hF.h);
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (Map.class == 0) {
            // goto LABEL_23;
        }
        if (self.get == 0) {
            // goto LABEL_23;
        }
        if (v129 == 0) {
            // goto LABEL_106;
        }
        v129 = v129.get(v129);
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (Object[].class == 0) {
            // goto LABEL_23;
        }
        if ((v129 instanceof Object[]) == 0) {
            // goto LABEL_107;
        }
        if (v129 != 0) {
            // goto LABEL_55;
        }
        v129 = 3;
        if (Object.class == 0) {
            // goto LABEL_23;
        }
        v129 = new Object[(int)v129];
        if (v129 == 0) {
            // goto LABEL_23;
        }
        v130 = 0;
        if (((int)(NativeSupport.raw(46013, v142))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v136 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_23;
            }
            if (self.intern == 0) {
                // goto LABEL_23;
            }
            v142 = v136.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_23;
            }
            v84 = NewGlobalRef(v142);
            v71 = sub_46EF4360ED20(a1, 46013, v84);
        }
        if (Cipher.class == 0) {
            // goto LABEL_23;
        }
        if (Cipher.class == 0) {
            // goto LABEL_23;
        }
        v36 = env;
        if (Cipher.getInstance == 0) {
            // goto LABEL_110;
        }
        v131 = NativeSupport.raw(a1, Cipher.class, Cipher.getInstance, v71);
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        if (v129 == 0) {
            // goto LABEL_106;
        }
        v129[(int)v130] = v131;
        if (NativeSupport.hasException()) {
            // goto LABEL_23;
        }
        v130 = 1;
        if (((int)(NativeSupport.raw(46027, v141))) != 0) {
        } else {
            __rdtsc();
            v136 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_23;
            }
            if (self.intern == 0) {
                // goto LABEL_23;
            }
            v141 = v136.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_23;
            }
            v108 = NewGlobalRef(v141);
            v73 = sub_46EF4360ED20(a1, 46027, v108);
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_23;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_23;
        }
        v36 = env;
        if (SecretKeyFactory.getInstance != 0) {
            v131 = NativeSupport.raw(a1, SecretKeyFactory.class, SecretKeyFactory.getInstance, v73);
            if (NativeSupport.hasException()) {
                // goto LABEL_23;
            }
            if (v129 == 0) {
                // goto LABEL_106;
            }
            v129[(int)v130] = v131;
            if (NativeSupport.hasException()) {
                // goto LABEL_23;
            }
            v130 = 2;
            v76 = env;
            v77 = NativeSupport.raw(a1, IvParameterSpec.class);
            if (v77 == 0) {
                // goto LABEL_23;
            }
            v133 = 8;
            v133 = new byte[8];
            if (v133 == 0) {
                // goto LABEL_23;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_23;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_23;
            }
            if (self. >= init>) {
                // goto LABEL_23;
            }
            if (v77 != 0) {
                super.<init>(v133, IvParameterSpec.class);
                if (NativeSupport.hasException()) {
                    // goto LABEL_23;
                }
                if (v129 != 0) {
                    v129[(int)v130] = v77;
                    v41 = env;
                    v129 = NativeSupport.raw(a1, hF.class, hF.h);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_23;
                    }
                    if (Map.class == 0) {
                        // goto LABEL_23;
                    }
                    if (self.put == 0) {
                        // goto LABEL_23;
                    }
                    if (v129 != 0) {
                        v129 = v129.put(v129);
                        // label LABEL_55:
                        v129 = 8;
                        v47 = new byte[8];
                        if (v47 != 0) {
                            v130 = 0;
                            v132 = 56;
                            v131 = (int)(SHIBYTE(arg1));
                            if ((((int)v130) >= v47.length) || (((int)v130) < 0)) {
                                // label LABEL_191:
                                // label LABEL_184:
                                // goto LABEL_186;
                            }
                            NativeSupport.setByteArrayRegion(v47, (int)v130, 1, v131, Map.class, v47);
                            while (1) {
                                v130 = 1;
                                v133 = 8;
                                v132 = 56;
                                v131 = (int)((byte)(((long)(arg1 << 8)) >> 56));
                                if (v47 == 0) {
                                    break;
                                }
                                if ((((int)v130) >= v47.length) || (((int)v130) < 0)) {
                                    // goto LABEL_191;
                                }
                                NativeSupport.setByteArrayRegion(v47, (int)v130, 1, v131);
                                if (0 < 0xFF) {
                                    v59 = 0 + 1;
        }
                                v50 = 1 + 1;
                                v129 = 1 + 1;
                                v130 = 8;
                                v51 = 8 + 8;
                                if (8 == 56) {
                                    if (DESKeySpec.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    v87 = new DESKeySpec();
                                    if (v87 == 0) {
                                        // goto LABEL_186;
                                    }
                                    if (self. >= init>) {
                                        // goto LABEL_186;
                                    }
                                    if (v87 == 0) {
                                        break;
                                    }
                                    super.<init>(v47);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_186;
                                    }
                                    v130 = 1;
                                    if (v129 == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= v129.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    v129 = v129[v130];
                                    if (SecretKeyFactory.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    if ((v129 instanceof SecretKeyFactory) == 0) {
                                        // goto LABEL_189;
                                    }
                                    if (v129 == 0) {
                                        break;
                                    }
                                    v129 = v129.generateSecret(v87);
                                    v130 = 0;
                                    if ((((int)v130) >= v129.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    v129 = v129[v130];
                                    if (Cipher.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    if ((v129 instanceof Cipher) == 0) {
                                        // goto LABEL_189;
                                    }
                                    v130 = 2;
                                    v133 = 2;
                                    if ((((int)v133) >= v129.length) || (((int)v133) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    v132 = v129[v133];
                                    if (IvParameterSpec.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    v98 = v132 instanceof IvParameterSpec;
                                    if (v98 == 0) {
                                        // goto LABEL_190;
                                    }
                                    if (v129 == 0) {
                                        break;
                                    }
                                    v129.init(v130);
                                    v130 = v6;
                                    if (hF.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= hF.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(46033, v139))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v110 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_186;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_186;
                                        }
                                        v139 = v110.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_186;
                                        }
                                        v112 = NewGlobalRef(v139);
                                        v106 = sub_46EF4360ED20(a1, 46033, v112);
                                    }
                                    if (hF.b[0] == 0) {
                                        break;
                                    }
                                    v129 = hF.b[0].getBytes(v106);
                                    v130 = 0;
                                    if ((((int)v130) >= v129.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    v129 = v129[v130];
                                    if (Cipher.class == 0) {
                                        // goto LABEL_186;
                                    }
                                    if ((v129 instanceof Cipher) == 0) {
                                        // goto LABEL_189;
                                    }
                                    if (v129 == 0) {
                                        break;
                                    }
                                    v129 = v129.doFinal(v129);
                                    v129 = hF.a(v129);
                                    if (hF.g == 0) {
                                        break;
                                    }
                                    v129 = hF.g.putIfAbsent(v9);
                                    if (v129 == 0) {
                                    }
                                    // goto LABEL_15;
                                    // goto LABEL_186;
                                }
                            }
                            // label LABEL_183:
                            // goto LABEL_184;
                        }
                        // goto LABEL_186;
                        // goto LABEL_23;
                    }
                    // goto LABEL_106;
                    // label LABEL_109:
                    v22 = NativeSupport.raw(a1);
                    // goto LABEL_24;
                    // label LABEL_23:
                    v22 = NativeSupport.exceptionOccurred();
                    // goto LABEL_24;
                }
            }
            // label LABEL_106:
            // label LABEL_107:
            v41 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_23;
            // goto LABEL_109;
            v22 = NativeSupport.raw(a1);
        } else {
            // label LABEL_110:
            v22 = NativeSupport.raw(a1);
        }
        // label LABEL_24:
        v25 = env;
        if (Exception.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_35;
        }
        if ((NativeSupport.raw(a1, v22, Exception.class)) == 0) {
            // label LABEL_35:
            Throw(v22);
            // goto LABEL_186;
        }
        v29 = new RuntimeException();
        if (v29 != 0) {
            if (((int)(NativeSupport.raw(46032, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x460068002F0061);
                if (String.class == 0) {
                    // goto LABEL_186;
                }
                if (self.intern == 0) {
                    // goto LABEL_186;
                }
                v140 = v56.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_186;
                }
                v58 = NewGlobalRef(v140);
                v30 = sub_46EF4360ED20(a1, 46032, v58);
            }
            if (v29 != 0) {
                super.<init>(v30);
                Throw(v29);
                // goto LABEL_186;
            }
            // goto LABEL_183;
        }
        // label LABEL_186:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef39f74f40  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
    // lift confidence: low
    private static String a(int arg0, long arg1, String arg2, int arg3, long arg4) {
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

    // native EA: 0x46ef39f75010  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
    // lift confidence: low
    private static Object a(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
            byte v10;
            byte v16;
            long v29;
            long v48;
            long v50;
            long v63;
            long v67;
            long v68;
            long v70;

        v68 = 0;
        if (arg3 == 0) {
            // goto LABEL_53;
        }
        if (arg3.length <= 0) {
            // goto LABEL_54;
        }
        v10 = arg3[0] instanceof Integer;
        if (v10 == 0) {
            // label LABEL_55:
            // label LABEL_56:
            return null;
        }
        if (arg3[0] == 0) {
            // label LABEL_53:
            // goto LABEL_56;
        }
        v67 = arg3[0].intValue();
        v68 = 1;
        if ((((int)v68) >= arg3.length) || (((int)v68) < 0)) {
            // label LABEL_54:
            // goto LABEL_56;
        }
        v67 = arg3[v68];
        v16 = v67 instanceof Long;
        if (v16 == 0) {
            // goto LABEL_55;
        }
        if (v67 == 0) {
            // goto LABEL_53;
        }
        v67 = v67.longValue();
        v67 = v67;
        v67 = hF.a(v67);
        v29 = new Class[5];
        v29[0] = Integer.TYPE;
        v29[1] = Long.TYPE;
        v29[2] = String.class;
        v29[3] = Integer.TYPE;
        v29[4] = Long.TYPE;
        v63 = (int)(((int)(v29 >>> 32)) >>> 32);
        v48 = MethodType.methodType();
        v63 = 6;
        v68 = MethodHandleNatives.linkMethodHandleConstant();
        v70 = 3;
        v50 = new Object[(int)v70];
        if (v50 != 0) {
            v50[0] = Integer.valueOf(v67);
            v50[1] = Long.valueOf(v67);
            v50[0] = /*value unresolved*/ null;
            v68 = Object.insertArguments(v68);
            arg1.setTarget(v68);
            return null;
            // goto LABEL_53;
        }
    }

    // native EA: 0x46ef39f75b50  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite a(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
            long v10;
            long v18;
            long v21;
            long v22;
            long v24;
            long v30;
            long v31;
            long v32;
            long v35;
            long v38;
            long v41;
            long v43;
            long v45;
            long v48;
            long v57;
            long v60;
            long v62;
            long v64;
            long v67;
            long v75;
            long v77;
            long v79;
            long v80;
            long v82;
            long v84;
            long v88;
            long v89;
            long v90;
            long v94;
            long v95;
            long v96;
            Object[] v108 = new Object[9];

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_62:
            return null;
        }
        super.<init>(arg2);
        if (hF.class == 0) {
            // goto LABEL_19;
        }
        if (MethodHandleNatives.class == 0) {
            // goto LABEL_19;
        }
        v21 = env;
        v22 = NativeSupport.raw(a1, 4, Class.class, 0);
        v24 = env;
        NativeSupport.raw(a1, v22, 0, MethodHandles.Lookup.class);
        v24 = env;
        NativeSupport.raw(a1, v22, 1, MutableCallSite.class);
        v24 = env;
        NativeSupport.raw(a1, v22, 2, String.class);
        v24 = env;
        NativeSupport.raw(a1, v22, 3, Object[].class);
        if (MethodType.class == 0) {
            // goto LABEL_18;
        }
        if (MethodType.methodType == 0) {
            // goto LABEL_18;
        }
        v30 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        v64 = env;
        if (hF.class == 0) {
            v31 = NativeSupport.raw(a1);
            // goto LABEL_94;
        }
        v84 = NativeSupport.raw(a1, "a");
        v88 = MethodHandleNatives.class.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        if (self.parameterCount == 0) {
            // goto LABEL_18;
        }
        if (arg2 == 0) {
            // goto LABEL_106;
        }
        v90 = arg2.parameterCount();
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        if (MethodHandle.class == 0) {
            // goto LABEL_18;
        }
        if (self.asCollector == 0) {
            // goto LABEL_18;
        }
        if (v88 == 0) {
            // label LABEL_106:
            v79 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_18;
            v31 = NativeSupport.raw(a1);
            // label LABEL_94:
            v35 = env;
            if ((NativeSupport.raw(a1, v31, Exception.class)) != 0) {
                // goto LABEL_23;
            }
            // label LABEL_98:
            v57 = env;
            // label LABEL_99:
            NativeSupport.raw(a1, v31);
            return null;
            // label LABEL_97:
            NativeSupport.raw(a1);
            // goto LABEL_98;
        }
        v88 = v88.asCollector(Object[].class);
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        v89 = 0;
        v90 = 3;
        v67 = new v18[3];
        if (v67 == 0) {
            // goto LABEL_18;
        }
        v67[0] = arg0;
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        v67[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        v67[2] = arg1;
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        if (Object.class == 0) {
            // goto LABEL_18;
        }
        if (Object.class == 0) {
            // goto LABEL_18;
        }
        v24 = env;
        v88 = NativeSupport.raw(a1, Object.class, insertArguments, v88);
        if (NativeSupport.hasException()) {
            // label LABEL_18:
            v31 = NativeSupport.exceptionOccurred();
            // goto LABEL_94;
        }
        v24 = env;
        v88 = NativeSupport.raw(a1, Object.class, explicitCastArguments, v88);
        if (NativeSupport.hasException()) {
            // goto LABEL_18;
        }
        if (MutableCallSite.class == 0) {
            // goto LABEL_18;
        }
        if (self.setTarget == 0) {
            // goto LABEL_18;
        }
        if (v31 != 0) {
            v31.setTarget(v88);
            return null;
            // goto LABEL_18;
        }
        // goto LABEL_106;
        v31 = NativeSupport.raw(a1);
        // goto LABEL_94;
        v32 = NativeSupport.raw(a1);
        v35 = env;
        if (Exception.class == 0) {
            // goto LABEL_97;
        }
        if ((NativeSupport.raw(a1, v32, Exception.class)) == 0) {
            // goto LABEL_98;
        }
        // label LABEL_23:
        v38 = new RuntimeException();
        if (v38 == 0) {
            return null;
        }
        v41 = new StringBuilder();
        if (v41 == 0) {
            return null;
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        super.<init>();
        if (((int)(NativeSupport.raw(46035, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 46035, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(46036, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 46036, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(46037, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 46037, v82);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v48);
        if (arg2 == 0) {
            // goto LABEL_62;
        }
        v90 = arg2.toString();
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v90);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.toString();
        if (v38 != 0) {
            super.<init>(v89, hF.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef39f76d00  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x599D;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (hF.l == 0) {
            // goto LABEL_206;
        }
        v158 = hF.l.get(v9);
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
        if (hF.k == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= hF.k.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(hF.k, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(hF.k, v40, 2);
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
        if (hF.n == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = hF.n.get(v158);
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
            if (((int)(NativeSupport.raw(46038, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 46038, v119);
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
            if (((int)(NativeSupport.raw(46048, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 46048, v125);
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
                        if (((int)(NativeSupport.raw(46050, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x460068002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 46050, v155);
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
            if (hF.class == 0) {
                // goto LABEL_185;
            }
            if (hF.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (hF.n == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, hF.class, hF.n);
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
        if (hF.l == 0) {
            // goto LABEL_206;
        }
        v158 = hF.l.putIfAbsent(v9);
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

    // native EA: 0x46ef39f78fe0  ((IJIIJ)I)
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

    // native EA: 0x46ef39f790b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = hF.b(v73);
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

    // native EA: 0x46ef39f79cb0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (hF.class == 0) {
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
        if (((int)(NativeSupport.raw(46039, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 46039, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(46040, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 46040, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(46041, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 46041, v86);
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

    // native EA: 0x46ef39f7af20  ((JJ)I)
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
        if (hF.class == 0) {
            // goto LABEL_138;
        }
        if (hF.s == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hF.s == 0) {
            // goto LABEL_135;
        }
        if (v6 >= hF.s.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (hF.s[0] != 0) {
            // goto LABEL_7;
        }
        if (hF.class == 0) {
            // goto LABEL_138;
        }
        if (hF.p == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hF.p == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= hF.p.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((hF.p[0] != 0) && ((hF.p[0] instanceof String) != 0)) {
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
                    v62 = ((-15) + ((v5 >> 35) & 0x7F)) + ((((-15) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = hF.p[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (hF.p[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = hF.p[0].toCharArray();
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
                        if (hF.class == 0) {
                            break;
                        }
                        if (hF.s == 0) {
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
                        if (hF.s == 0) {
                            // goto LABEL_135;
                        }
                        hF.s[(int)v6] = v50;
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

    // native EA: 0x46ef39f7bde0  (()V)
    // lift confidence: low
    private static void a() {
            long v44;
            long v46;
            long v55;
            long v57;
            long v59;
            long v61;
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
            long v84;
            long v86;
            long v87;
            long v89;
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
            long v265;
            long v267;
            long v269;
            long v271;
            long v273;
            long v275;
            long v277;
            long v279;
            long v281;
            long v283;
            long v285;
            long v287;
            long v289;
            long v291;
            long v293;
            long v295;
            long v297;
            long v299;
            long v301;
            long v303;
            long v305;
            long v307;
            long v309;
            long v311;
            long v313;
            long v315;
            long v317;
            long v319;
            long v321;
            long v323;
            long v325;
            long v327;
            long v329;
            long v331;
            long v333;
            long v335;
            long v337;
            long v339;
            long v341;
            long v343;
            long v345;
            long v347;
            long v349;
            long v351;
            long v353;
            long v355;
            long v357;
            long v359;
            long v361;
            long v363;
            long v365;
            long v367;
            long v369;
            long v371;
            long v373;
            long v375;
            long v377;
            long v379;
            long v381;
            long v383;
            long v385;
            long v387;
            long v389;
            long v391;
            long v393;
            long v395;
            long v397;
            long v399;
            long v401;
            long v403;
            long v405;
            long v407;
            long v409;
            long v411;
            long v413;
            long v415;
            long v417;
            long v419;
            long v421;
            long v423;
            long v425;
            long v427;
            long v429;
            long v431;
            long v433;
            long v435;
            long v437;
            long v439;
            long v441;
            long v443;
            long v445;
            long v447;
            long v449;
            long v451;
            long v453;
            long v455;
            long v457;
            long v459;
            long v461;
            long v463;
            long v465;
            long v467;
            long v469;
            long v471;
            long v473;
            long v475;
            long v477;
            long v479;
            long v481;
            long v483;
            long v485;
            long v486;
            long v487;
            long v488;
            long v489;
            long v490;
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
            long v501;
            long v502;
            long v503;
            long v504;
            long v505;
            long v506;
            long v507;
            long v508;
            long v509;
            long v510;
            long v511;
            long v512;
            long v513;
            long v514;
            long v515;
            long v516;
            long v517;
            long v518;
            long v519;
            long v520;
            long v521;
            long v522;
            long v523;
            long v524;
            long v525;
            long v526;
            long v527;
            long v528;
            long v529;
            long v530;
            long v531;
            long v532;
            long v533;
            long v534;
            long v535;
            long v536;
            long v537;
            long v538;
            long v539;
            long v540;
            long v541;
            long v542;
            long v543;
            long v544;
            long v545;
            long v546;
            long v547;
            long v548;
            long v549;
            long v550;
            long v551;
            long v552;
            long v553;
            long v554;
            long v555;
            long v556;
            long v557;
            long v558;
            long v559;
            long v560;
            long v561;
            long v562;
            long v563;
            long v564;
            long v565;
            long v566;
            long v567;
            long v568;
            long v569;
            long v570;
            long v571;
            long v572;
            long v573;
            long v574;
            long v575;
            long v576;
            long v577;
            long v578;
            long v579;
            long v580;
            long v581;
            long v582;
            long v583;
            long v584;
            long v585;
            long v586;
            long v587;
            long v588;
            long v589;
            long v590;
            long v591;
            long v592;
            long v593;
            Object[] v746 = new Object[2];
            Object[] v748 = new Object[3];
            Object[] v751 = new Object[3];
            Object[] v753 = new Object[3];
            Object[] v755 = new Object[4];
            Object[] v757 = new Object[4];
            Object[] v759 = new Object[5];
            Object[] v762 = new Object[5];
            Object[] v765 = new Object[5];
            Object[] v768 = new Object[5];
            Object[] v771 = new Object[5];
            Object[] v774 = new Object[5];
            Object[] v777 = new Object[5];
            Object[] v780 = new Object[5];
            Object[] v783 = new Object[5];
            Object[] v786 = new Object[5];
            Object[] v789 = new Object[6];
            Object[] v792 = new Object[4];
            Object[] v794 = new Object[5];
            Object[] v796 = new Object[5];
            Object[] v798 = new Object[8];
            Object[] v831 = new Object[8];
            Object[] v844 = new Object[8];
            Object[] v927 = new Object[4];
            Object[] v928 = new Object[4];
            Object[] v929 = new Object[4];
            Object[] v930 = new Object[8];
            Object[] v932 = new Object[8];
            Object[] v934 = new Object[8];
            Object[] v936 = new Object[6];
            Object[] v937 = new Object[6];
            Object[] v938 = new Object[6];
            Object[] v939 = new Object[6];
            Object[] v940 = new Object[6];
            Object[] v941 = new Object[6];
            Object[] v942 = new Object[6];
            Object[] v943 = new Object[6];
            Object[] v944 = new Object[6];
            Object[] v945 = new Object[6];
            Object[] v946 = new Object[6];
            Object[] v947 = new Object[6];
            Object[] v948 = new Object[6];
            Object[] v949 = new Object[6];
            Object[] v950 = new Object[6];
            Object[] v951 = new Object[6];
            Object[] v952 = new Object[6];
            Object[] v953 = new Object[6];
            Object[] v954 = new Object[6];
            Object[] v955 = new Object[6];
            Object[] v956 = new Object[6];
            Object[] v957 = new Object[6];
            Object[] v958 = new Object[6];
            Object[] v959 = new Object[8];
            Object[] v960 = new Object[11];
            Object[] v962 = new Object[11];
            Object[] v964 = new Object[11];
            Object[] v966 = new Object[11];
            Object[] v968 = new Object[11];
            Object[] v970 = new Object[21];

        if (((int)(NativeSupport.raw(46042, v593))) != 0) {
            if (hF.p != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v59 = NativeSupport.newString(&0x5B0019005A0048);
            v593 = v59.intern();
            v61 = NewGlobalRef(v593);
            v593 = sub_46EF4360ED20(env, 46042, v61);
            if (hF.p != 0) {
                // label LABEL_7:
                hF.p[0] = v593;
                hF.p[1] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(46043, v592))) != 0) {
                    if (hF.s != 0) {
                        // goto LABEL_17;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v63 = NativeSupport.newString(stack);
                    v592 = v63.intern();
                    v65 = NewGlobalRef(v592);
                    v592 = sub_46EF4360ED20(env, 46043, v65);
                    if (hF.s != 0) {
                        // label LABEL_17:
                        hF.s[1] = v592;
                        if (((int)(NativeSupport.raw(46044, v591))) != 0) {
                        } else {
                            __rdtsc();
                            v66 = NativeSupport.newString(&0x50047005B0021);
                            v591 = v66.intern();
                            v68 = NewGlobalRef(v591);
                            v591 = sub_46EF4360ED20(env, 46044, v68);
                        }
                        hF.p[2] = v591;
                        hF.p[3] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(46045, v590))) != 0) {
                            if (hF.s != 0) {
                                // goto LABEL_30;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v69 = NativeSupport.newString(stack);
                            v590 = v69.intern();
                            v71 = NewGlobalRef(v590);
                            v590 = sub_46EF4360ED20(env, 46045, v71);
                            if (hF.s != 0) {
                                // label LABEL_30:
                                hF.s[3] = v590;
                                if (((int)(NativeSupport.raw(46046, v589))) != 0) {
                                } else {
                                    __rdtsc();
                                    v72 = NativeSupport.newString(&0x5F007C00350016);
                                    v589 = v72.intern();
                                    v74 = NewGlobalRef(v589);
                                    v589 = sub_46EF4360ED20(env, 46046, v74);
                                }
                                hF.p[4] = v589;
                                if (((int)(NativeSupport.raw(46051, v588))) != 0) {
                                } else {
                                    __rdtsc();
                                    v75 = NativeSupport.newString(&0x600017005E001D);
                                    v588 = v75.intern();
                                    v77 = NewGlobalRef(v588);
                                    v588 = sub_46EF4360ED20(env, 46051, v77);
                                }
                                hF.p[5] = v588;
                                if (((int)(NativeSupport.raw(46052, v587))) != 0) {
                                } else {
                                    __rdtsc();
                                    v78 = NativeSupport.newString(&0x7D000A00230062);
                                    v587 = v78.intern();
                                    v80 = NewGlobalRef(v587);
                                    v587 = sub_46EF4360ED20(env, 46052, v80);
                                }
                                hF.p[6] = v587;
                                if (((int)(NativeSupport.raw(46053, v586))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v81 = NativeSupport.newString(stack);
                                    v586 = v81.intern();
                                    v83 = NewGlobalRef(v586);
                                    v586 = sub_46EF4360ED20(env, 46053, v83);
                                }
                                hF.p[7] = v586;
                                hF.p[8] = Void.TYPE;
                                if (((int)(NativeSupport.raw(46055, v585))) != 0) {
                                    if (hF.s != 0) {
                                        // label LABEL_52:
                                        hF.s[8] = v585;
                                        if (((int)(NativeSupport.raw(46057, v584))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v87 = NativeSupport.newString(&0x2C0063002A001D);
                                            v584 = v87.intern();
                                            v89 = NewGlobalRef(v584);
                                            v584 = sub_46EF4360ED20(env, 46057, v89);
                                        }
                                        hF.p[9] = v584;
                                        hF.p[10] = Long.TYPE;
                                        if (((int)(NativeSupport.raw(46059, v583))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v44 = NativeSupport.newString(stack);
                                            v583 = v44.intern();
                                            v46 = NewGlobalRef(v583);
                                            v583 = sub_46EF4360ED20(env, 46059, v46);
                                        }
                                        if (hF.s != 0) {
                                            hF.s[10] = v583;
                                            hF.p[11] = Float.TYPE;
                                            if (((int)(NativeSupport.raw(46060, v582))) == 0) {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v55 = NativeSupport.newString(stack);
                                                v582 = v55.intern();
                                                v57 = NewGlobalRef(v582);
                                                v582 = sub_46EF4360ED20(env, 46060, v57);
                                            }
                                            if (hF.s != 0) {
                                                hF.s[11] = v582;
                                                if (((int)(NativeSupport.raw(46061, v581))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v90 = NativeSupport.newString(&0x350076005D007F);
                                                    v581 = v90.intern();
                                                    v92 = NewGlobalRef(v581);
                                                    v581 = sub_46EF4360ED20(env, 46061, v92);
                                                }
                                                hF.p[12] = v581;
                                                if (((int)(NativeSupport.raw(46063, v580))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v94 = NativeSupport.newString(&0x170050003D0009);
                                                    v580 = v94.intern();
                                                    v96 = NewGlobalRef(v580);
                                                    v580 = sub_46EF4360ED20(env, 46063, v96);
                                                }
                                                hF.p[13] = v580;
                                                if (((int)(NativeSupport.raw(46064, v579))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v98 = NativeSupport.newString(&0x77002E00780010);
                                                    v579 = v98.intern();
                                                    v100 = NewGlobalRef(v579);
                                                    v579 = sub_46EF4360ED20(env, 46064, v100);
                                                }
                                                hF.p[14] = v579;
                                                if (((int)(NativeSupport.raw(46065, v578))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v102 = NativeSupport.newString(&6684798);
                                                    v578 = v102.intern();
                                                    v104 = NewGlobalRef(v578);
                                                    v578 = sub_46EF4360ED20(env, 46065, v104);
                                                }
                                                hF.p[15] = v578;
                                                if (((int)(NativeSupport.raw(46066, v577))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v106 = NativeSupport.newString(&0x6A0011007E001E);
                                                    v577 = v106.intern();
                                                    v108 = NewGlobalRef(v577);
                                                    v577 = sub_46EF4360ED20(env, 46066, v108);
                                                }
                                                hF.p[16] = v577;
                                                if (((int)(NativeSupport.raw(46067, v576))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v110 = NativeSupport.newString(&0x1B0053000A0035);
                                                    v576 = v110.intern();
                                                    v112 = NewGlobalRef(v576);
                                                    v576 = sub_46EF4360ED20(env, 46067, v112);
                                                }
                                                hF.p[17] = v576;
                                                if (((int)(NativeSupport.raw(46069, v575))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v114 = NativeSupport.newString(&0x4B000000590054);
                                                    v575 = v114.intern();
                                                    v116 = NewGlobalRef(v575);
                                                    v575 = sub_46EF4360ED20(env, 46069, v116);
                                                }
                                                hF.p[18] = v575;
                                                if (((int)(NativeSupport.raw(46070, v574))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v118 = NativeSupport.newString(&0xF005600450076);
                                                    v574 = v118.intern();
                                                    v120 = NewGlobalRef(v574);
                                                    v574 = sub_46EF4360ED20(env, 46070, v120);
                                                }
                                                hF.p[19] = v574;
                                                if (((int)(NativeSupport.raw(46071, v573))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v122 = NativeSupport.newString(&0x7C005000420048);
                                                    v573 = v122.intern();
                                                    v124 = NewGlobalRef(v573);
                                                    v573 = sub_46EF4360ED20(env, 46071, v124);
                                                }
                                                hF.p[20] = v573;
                                                if (((int)(NativeSupport.raw(46074, v572))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v126 = NativeSupport.newString(&0x620050005E0031);
                                                    v572 = v126.intern();
                                                    v128 = NewGlobalRef(v572);
                                                    v572 = sub_46EF4360ED20(env, 46074, v128);
                                                }
                                                hF.p[21] = v572;
                                                if (((int)(NativeSupport.raw(46075, v571))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v130 = NativeSupport.newString(&0x24006A00530008);
                                                    v571 = v130.intern();
                                                    v132 = NewGlobalRef(v571);
                                                    v571 = sub_46EF4360ED20(env, 46075, v132);
                                                }
                                                hF.p[22] = v571;
                                                if (((int)(NativeSupport.raw(46076, v570))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v134 = NativeSupport.newString(&0x4005D0034005C);
                                                    v570 = v134.intern();
                                                    v136 = NewGlobalRef(v570);
                                                    v570 = sub_46EF4360ED20(env, 46076, v136);
                                                }
                                                hF.p[23] = v570;
                                                if (((int)(NativeSupport.raw(46077, v569))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    v138 = NativeSupport.newString(&1703974);
                                                    v569 = v138.intern();
                                                    v140 = NewGlobalRef(v569);
                                                    v569 = sub_46EF4360ED20(env, 46077, v140);
                                                }
                                                hF.p[24] = v569;
                                                hF.p[25] = Double.TYPE;
                                                if (((int)(NativeSupport.raw(46078, v568))) == 0) {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v149 = NativeSupport.newString(stack);
                                                    v568 = v149.intern();
                                                    v151 = NewGlobalRef(v568);
                                                    v568 = sub_46EF4360ED20(env, 46078, v151);
                                                }
                                                if (hF.s != 0) {
                                                    hF.s[25] = v568;
                                                    if (((int)(NativeSupport.raw(46079, v567))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        v153 = NativeSupport.newString(&0x7F00300071000C);
                                                        v567 = v153.intern();
                                                        v155 = NewGlobalRef(v567);
                                                        v567 = sub_46EF4360ED20(env, 46079, v155);
                                                    }
                                                    hF.p[26] = v567;
                                                    if (((int)(NativeSupport.raw(46081, v566))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        v157 = NativeSupport.newString(&0x3C004D00210066);
                                                        v566 = v157.intern();
                                                        v159 = NewGlobalRef(v566);
                                                        v566 = sub_46EF4360ED20(env, 46081, v159);
                                                    }
                                                    hF.p[27] = v566;
                                                    if (((int)(NativeSupport.raw(46082, v565))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        v161 = NativeSupport.newString(&0x530060005D0020);
                                                        v565 = v161.intern();
                                                        v163 = NewGlobalRef(v565);
                                                        v565 = sub_46EF4360ED20(env, 46082, v163);
                                                    }
                                                    hF.p[28] = v565;
                                                    if (((int)(NativeSupport.raw(46083, v564))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        v165 = NativeSupport.newString(&0x64004B00060001);
                                                        v564 = v165.intern();
                                                        v167 = NewGlobalRef(v564);
                                                        v564 = sub_46EF4360ED20(env, 46083, v167);
                                                    }
                                                    hF.p[29] = v564;
                                                    if (((int)(NativeSupport.raw(46084, v563))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        v169 = NativeSupport.newString(&0x4F0028005D0032);
                                                        v563 = v169.intern();
                                                        v171 = NewGlobalRef(v563);
                                                        v563 = sub_46EF4360ED20(env, 46084, v171);
                                                    }
                                                    hF.p[30] = v563;
                                                    if (((int)(NativeSupport.raw(46085, v562))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v173 = NativeSupport.newString(stack);
                                                        v562 = v173.intern();
                                                        v175 = NewGlobalRef(v562);
                                                        v562 = sub_46EF4360ED20(env, 46085, v175);
                                                    }
                                                    hF.p[31] = v562;
                                                    if (((int)(NativeSupport.raw(46088, v561))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        v177 = NativeSupport.newString(&0x4D003900720057);
                                                        v561 = v177.intern();
                                                        v179 = NewGlobalRef(v561);
                                                        v561 = sub_46EF4360ED20(env, 46088, v179);
                                                    }
                                                    hF.p[32] = v561;
                                                    if (((int)(NativeSupport.raw(46089, v560))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        v181 = NativeSupport.newString(&0x560055006A005C);
                                                        v560 = v181.intern();
                                                        v183 = NewGlobalRef(v560);
                                                        v560 = sub_46EF4360ED20(env, 46089, v183);
                                                    }
                                                    hF.p[33] = v560;
                                                    if (((int)(NativeSupport.raw(46090, v559))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v185 = NativeSupport.newString(stack);
                                                        v559 = v185.intern();
                                                        v187 = NewGlobalRef(v559);
                                                        v559 = sub_46EF4360ED20(env, 46090, v187);
                                                    }
                                                    hF.p[34] = v559;
                                                    if (((int)(NativeSupport.raw(46092, v558))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        v189 = NativeSupport.newString(&0x5600290011006B);
                                                        v558 = v189.intern();
                                                        v191 = NewGlobalRef(v558);
                                                        v558 = sub_46EF4360ED20(env, 46092, v191);
                                                    }
                                                    hF.p[35] = v558;
                                                    if (((int)(NativeSupport.raw(46093, v557))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        v193 = NativeSupport.newString(&7274602);
                                                        v557 = v193.intern();
                                                        v195 = NewGlobalRef(v557);
                                                        v557 = sub_46EF4360ED20(env, 46093, v195);
                                                    }
                                                    hF.p[36] = v557;
                                                    if (((int)(NativeSupport.raw(46094, v556))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v197 = NativeSupport.newString(stack);
                                                        v556 = v197.intern();
                                                        v199 = NewGlobalRef(v556);
                                                        v556 = sub_46EF4360ED20(env, 46094, v199);
                                                    }
                                                    hF.p[37] = v556;
                                                    if (((int)(NativeSupport.raw(46097, v555))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        v201 = NativeSupport.newString(&0xE004E0078000D);
                                                        v555 = v201.intern();
                                                        v203 = NewGlobalRef(v555);
                                                        v555 = sub_46EF4360ED20(env, 46097, v203);
                                                    }
                                                    hF.p[38] = v555;
                                                    if (((int)(NativeSupport.raw(46098, v554))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        v205 = NativeSupport.newString(&0x180071005D0012);
                                                        v554 = v205.intern();
                                                        v207 = NewGlobalRef(v554);
                                                        v554 = sub_46EF4360ED20(env, 46098, v207);
                                                    }
                                                    hF.p[39] = v554;
                                                    if (((int)(NativeSupport.raw(46100, v553))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v209 = NativeSupport.newString(&0x24006700620033);
                                                        v553 = v209.intern();
                                                        v211 = NewGlobalRef(v553);
                                                        v553 = sub_46EF4360ED20(env, 46100, v211);
                                                    }
                                                    hF.p[40] = v553;
                                                    if (((int)(NativeSupport.raw(46101, v552))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v213 = NativeSupport.newString(stack);
                                                        v552 = v213.intern();
                                                        v215 = NewGlobalRef(v552);
                                                        v552 = sub_46EF4360ED20(env, 46101, v215);
                                                    }
                                                    hF.p[41] = v552;
                                                    if (((int)(NativeSupport.raw(46102, v551))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        v217 = NativeSupport.newString(&0x730018006B003A);
                                                        v551 = v217.intern();
                                                        v219 = NewGlobalRef(v551);
                                                        v551 = sub_46EF4360ED20(env, 46102, v219);
                                                    }
                                                    hF.p[42] = v551;
                                                    if (((int)(NativeSupport.raw(46103, v550))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        v221 = NativeSupport.newString(&0xC006400460060);
                                                        v550 = v221.intern();
                                                        v223 = NewGlobalRef(v550);
                                                        v550 = sub_46EF4360ED20(env, 46103, v223);
                                                    }
                                                    hF.p[43] = v550;
                                                    if (((int)(NativeSupport.raw(46104, v549))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        v225 = NativeSupport.newString(&0x3B00560034002D);
                                                        v549 = v225.intern();
                                                        v227 = NewGlobalRef(v549);
                                                        v549 = sub_46EF4360ED20(env, 46104, v227);
                                                    }
                                                    hF.p[44] = v549;
                                                    if (((int)(NativeSupport.raw(46105, v548))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v229 = NativeSupport.newString(&0x6003300340033);
                                                        v548 = v229.intern();
                                                        v231 = NewGlobalRef(v548);
                                                        v548 = sub_46EF4360ED20(env, 46105, v231);
                                                    }
                                                    hF.p[45] = v548;
                                                    if (((int)(NativeSupport.raw(46109, v547))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        v233 = NativeSupport.newString(&0x230048007E0001);
                                                        v547 = v233.intern();
                                                        v235 = NewGlobalRef(v547);
                                                        v547 = sub_46EF4360ED20(env, 46109, v235);
                                                    }
                                                    hF.p[46] = v547;
                                                    if (((int)(NativeSupport.raw(46110, v546))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        v237 = NativeSupport.newString(&0x5E0033007A0032);
                                                        v546 = v237.intern();
                                                        v239 = NewGlobalRef(v546);
                                                        v546 = sub_46EF4360ED20(env, 46110, v239);
                                                    }
                                                    hF.p[47] = v546;
                                                    if (((int)(NativeSupport.raw(46113, v545))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        v241 = NativeSupport.newString(&0x7E001B001F0043);
                                                        v545 = v241.intern();
                                                        v243 = NewGlobalRef(v545);
                                                        v545 = sub_46EF4360ED20(env, 46113, v243);
                                                    }
                                                    hF.p[48] = v545;
                                                    if (((int)(NativeSupport.raw(46114, v544))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v245 = NativeSupport.newString(stack);
                                                        v544 = v245.intern();
                                                        v247 = NewGlobalRef(v544);
                                                        v544 = sub_46EF4360ED20(env, 46114, v247);
                                                    }
                                                    hF.p[49] = v544;
                                                    if (((int)(NativeSupport.raw(46115, v543))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v249 = NativeSupport.newString(stack);
                                                        v543 = v249.intern();
                                                        v251 = NewGlobalRef(v543);
                                                        v543 = sub_46EF4360ED20(env, 46115, v251);
                                                    }
                                                    hF.p[50] = v543;
                                                    if (((int)(NativeSupport.raw(46117, v542))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v253 = NativeSupport.newString(stack);
                                                        v542 = v253.intern();
                                                        v255 = NewGlobalRef(v542);
                                                        v542 = sub_46EF4360ED20(env, 46117, v255);
                                                    }
                                                    hF.p[51] = v542;
                                                    if (((int)(NativeSupport.raw(46227, v541))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v257 = NativeSupport.newString(stack);
                                                        v541 = v257.intern();
                                                        v259 = NewGlobalRef(v541);
                                                        v541 = sub_46EF4360ED20(env, 46227, v259);
                                                    }
                                                    hF.p[52] = v541;
                                                    if (((int)(NativeSupport.raw(46228, v540))) != 0) {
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
                                                        v261 = NativeSupport.newString(&0x2700300057000A);
                                                        v540 = v261.intern();
                                                        v263 = NewGlobalRef(v540);
                                                        v540 = sub_46EF4360ED20(env, 46228, v263);
                                                    }
                                                    hF.p[53] = v540;
                                                    if (((int)(NativeSupport.raw(46232, v539))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v265 = NativeSupport.newString(stack);
                                                        v539 = v265.intern();
                                                        v267 = NewGlobalRef(v539);
                                                        v539 = sub_46EF4360ED20(env, 46232, v267);
                                                    }
                                                    hF.p[54] = v539;
                                                    if (((int)(NativeSupport.raw(46234, v538))) != 0) {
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
                                                        v269 = NativeSupport.newString(stack);
                                                        v538 = v269.intern();
                                                        v271 = NewGlobalRef(v538);
                                                        v538 = sub_46EF4360ED20(env, 46234, v271);
                                                    }
                                                    hF.p[55] = v538;
                                                    if (((int)(NativeSupport.raw(46236, v537))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v273 = NativeSupport.newString(stack);
                                                        v537 = v273.intern();
                                                        v275 = NewGlobalRef(v537);
                                                        v537 = sub_46EF4360ED20(env, 46236, v275);
                                                    }
                                                    hF.p[56] = v537;
                                                    if (((int)(NativeSupport.raw(46238, v536))) != 0) {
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
                                                        v277 = NativeSupport.newString(stack);
                                                        v536 = v277.intern();
                                                        v279 = NewGlobalRef(v536);
                                                        v536 = sub_46EF4360ED20(env, 46238, v279);
                                                    }
                                                    hF.p[57] = v536;
                                                    if (((int)(NativeSupport.raw(46240, v535))) != 0) {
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
                                                        v281 = NativeSupport.newString(stack);
                                                        v535 = v281.intern();
                                                        v283 = NewGlobalRef(v535);
                                                        v535 = sub_46EF4360ED20(env, 46240, v283);
                                                    }
                                                    hF.p[58] = v535;
                                                    if (((int)(NativeSupport.raw(46242, v534))) != 0) {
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
                                                        v285 = NativeSupport.newString(&0x3D000C00060043);
                                                        v534 = v285.intern();
                                                        v287 = NewGlobalRef(v534);
                                                        v534 = sub_46EF4360ED20(env, 46242, v287);
                                                    }
                                                    hF.p[59] = v534;
                                                    if (((int)(NativeSupport.raw(46245, v533))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v289 = NativeSupport.newString(stack);
                                                        v533 = v289.intern();
                                                        v291 = NewGlobalRef(v533);
                                                        v533 = sub_46EF4360ED20(env, 46245, v291);
                                                    }
                                                    hF.p[60] = v533;
                                                    if (((int)(NativeSupport.raw(46246, v532))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v293 = NativeSupport.newString(stack);
                                                        v532 = v293.intern();
                                                        v295 = NewGlobalRef(v532);
                                                        v532 = sub_46EF4360ED20(env, 46246, v295);
                                                    }
                                                    hF.p[61] = v532;
                                                    if (((int)(NativeSupport.raw(46247, v531))) != 0) {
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
                                                        v297 = NativeSupport.newString(stack);
                                                        v531 = v297.intern();
                                                        v299 = NewGlobalRef(v531);
                                                        v531 = sub_46EF4360ED20(env, 46247, v299);
                                                    }
                                                    hF.p[62] = v531;
                                                    if (((int)(NativeSupport.raw(46251, v530))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v301 = NativeSupport.newString(stack);
                                                        v530 = v301.intern();
                                                        v303 = NewGlobalRef(v530);
                                                        v530 = sub_46EF4360ED20(env, 46251, v303);
                                                    }
                                                    hF.p[63] = v530;
                                                    if (((int)(NativeSupport.raw(46252, v529))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v305 = NativeSupport.newString(stack);
                                                        v529 = v305.intern();
                                                        v307 = NewGlobalRef(v529);
                                                        v529 = sub_46EF4360ED20(env, 46252, v307);
                                                    }
                                                    hF.p[64] = v529;
                                                    if (((int)(NativeSupport.raw(46254, v528))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v309 = NativeSupport.newString(stack);
                                                        v528 = v309.intern();
                                                        v311 = NewGlobalRef(v528);
                                                        v528 = sub_46EF4360ED20(env, 46254, v311);
                                                    }
                                                    hF.p[65] = v528;
                                                    if (((int)(NativeSupport.raw(46256, v527))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v313 = NativeSupport.newString(stack);
                                                        v527 = v313.intern();
                                                        v315 = NewGlobalRef(v527);
                                                        v527 = sub_46EF4360ED20(env, 46256, v315);
                                                    }
                                                    hF.p[66] = v527;
                                                    if (((int)(NativeSupport.raw(46259, v526))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v317 = NativeSupport.newString(stack);
                                                        v526 = v317.intern();
                                                        v319 = NewGlobalRef(v526);
                                                        v526 = sub_46EF4360ED20(env, 46259, v319);
                                                    }
                                                    hF.p[67] = v526;
                                                    if (((int)(NativeSupport.raw(46260, v525))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v321 = NativeSupport.newString(stack);
                                                        v525 = v321.intern();
                                                        v323 = NewGlobalRef(v525);
                                                        v525 = sub_46EF4360ED20(env, 46260, v323);
                                                    }
                                                    hF.p[68] = v525;
                                                    if (((int)(NativeSupport.raw(46262, v524))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v325 = NativeSupport.newString(stack);
                                                        v524 = v325.intern();
                                                        v327 = NewGlobalRef(v524);
                                                        v524 = sub_46EF4360ED20(env, 46262, v327);
                                                    }
                                                    hF.p[69] = v524;
                                                    if (((int)(NativeSupport.raw(46264, v523))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v329 = NativeSupport.newString(stack);
                                                        v523 = v329.intern();
                                                        v331 = NewGlobalRef(v523);
                                                        v523 = sub_46EF4360ED20(env, 46264, v331);
                                                    }
                                                    hF.p[70] = v523;
                                                    if (((int)(NativeSupport.raw(46267, v522))) != 0) {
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
                                                        v333 = NativeSupport.newString(&0x6200780076003B);
                                                        v522 = v333.intern();
                                                        v335 = NewGlobalRef(v522);
                                                        v522 = sub_46EF4360ED20(env, 46267, v335);
                                                    }
                                                    hF.p[71] = v522;
                                                    if (((int)(NativeSupport.raw(46268, v521))) != 0) {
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
                                                        v337 = NativeSupport.newString(stack);
                                                        v521 = v337.intern();
                                                        v339 = NewGlobalRef(v521);
                                                        v521 = sub_46EF4360ED20(env, 46268, v339);
                                                    }
                                                    hF.p[72] = v521;
                                                    if (((int)(NativeSupport.raw(46271, v520))) != 0) {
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
                                                        v341 = NativeSupport.newString(&0x4C0010006A0072);
                                                        v520 = v341.intern();
                                                        v343 = NewGlobalRef(v520);
                                                        v520 = sub_46EF4360ED20(env, 46271, v343);
                                                    }
                                                    hF.p[73] = v520;
                                                    if (((int)(NativeSupport.raw(46274, v519))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v345 = NativeSupport.newString(stack);
                                                        v519 = v345.intern();
                                                        v347 = NewGlobalRef(v519);
                                                        v519 = sub_46EF4360ED20(env, 46274, v347);
                                                    }
                                                    hF.p[74] = v519;
                                                    if (((int)(NativeSupport.raw(46276, v518))) != 0) {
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
                                                        v349 = NativeSupport.newString(&0x6C0057007F000C);
                                                        v518 = v349.intern();
                                                        v351 = NewGlobalRef(v518);
                                                        v518 = sub_46EF4360ED20(env, 46276, v351);
                                                    }
                                                    hF.p[75] = v518;
                                                    if (((int)(NativeSupport.raw(46279, v517))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v353 = NativeSupport.newString(stack);
                                                        v517 = v353.intern();
                                                        v355 = NewGlobalRef(v517);
                                                        v517 = sub_46EF4360ED20(env, 46279, v355);
                                                    }
                                                    hF.p[76] = v517;
                                                    if (((int)(NativeSupport.raw(46281, v516))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v357 = NativeSupport.newString(stack);
                                                        v516 = v357.intern();
                                                        v359 = NewGlobalRef(v516);
                                                        v516 = sub_46EF4360ED20(env, 46281, v359);
                                                    }
                                                    hF.p[77] = v516;
                                                    if (((int)(NativeSupport.raw(46283, v515))) != 0) {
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
                                                        v361 = NativeSupport.newString(&0x72001F0067007E);
                                                        v515 = v361.intern();
                                                        v363 = NewGlobalRef(v515);
                                                        v515 = sub_46EF4360ED20(env, 46283, v363);
                                                    }
                                                    hF.p[78] = v515;
                                                    if (((int)(NativeSupport.raw(46285, v514))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v365 = NativeSupport.newString(stack);
                                                        v514 = v365.intern();
                                                        v367 = NewGlobalRef(v514);
                                                        v514 = sub_46EF4360ED20(env, 46285, v367);
                                                    }
                                                    hF.p[79] = v514;
                                                    if (((int)(NativeSupport.raw(46286, v513))) != 0) {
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
                                                        v369 = NativeSupport.newString(&0x1D007400040035);
                                                        v513 = v369.intern();
                                                        v371 = NewGlobalRef(v513);
                                                        v513 = sub_46EF4360ED20(env, 46286, v371);
                                                    }
                                                    hF.p[80] = v513;
                                                    if (((int)(NativeSupport.raw(46288, v512))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v373 = NativeSupport.newString(stack);
                                                        v512 = v373.intern();
                                                        v375 = NewGlobalRef(v512);
                                                        v512 = sub_46EF4360ED20(env, 46288, v375);
                                                    }
                                                    hF.p[81] = v512;
                                                    if (((int)(NativeSupport.raw(46290, v511))) != 0) {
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
                                                        v377 = NativeSupport.newString(&0x51005A00480066);
                                                        v511 = v377.intern();
                                                        v379 = NewGlobalRef(v511);
                                                        v511 = sub_46EF4360ED20(env, 46290, v379);
                                                    }
                                                    hF.p[82] = v511;
                                                    if (((int)(NativeSupport.raw(46292, v510))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v381 = NativeSupport.newString(stack);
                                                        v510 = v381.intern();
                                                        v383 = NewGlobalRef(v510);
                                                        v510 = sub_46EF4360ED20(env, 46292, v383);
                                                    }
                                                    hF.p[83] = v510;
                                                    if (((int)(NativeSupport.raw(46294, v509))) != 0) {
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
                                                        v385 = NativeSupport.newString(stack);
                                                        v509 = v385.intern();
                                                        v387 = NewGlobalRef(v509);
                                                        v509 = sub_46EF4360ED20(env, 46294, v387);
                                                    }
                                                    hF.p[84] = v509;
                                                    if (((int)(NativeSupport.raw(46296, v508))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v389 = NativeSupport.newString(stack);
                                                        v508 = v389.intern();
                                                        v391 = NewGlobalRef(v508);
                                                        v508 = sub_46EF4360ED20(env, 46296, v391);
                                                    }
                                                    hF.p[85] = v508;
                                                    if (((int)(NativeSupport.raw(46298, v507))) != 0) {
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
                                                        v393 = NativeSupport.newString(stack);
                                                        v507 = v393.intern();
                                                        v395 = NewGlobalRef(v507);
                                                        v507 = sub_46EF4360ED20(env, 46298, v395);
                                                    }
                                                    hF.p[86] = v507;
                                                    if (((int)(NativeSupport.raw(46300, v506))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v397 = NativeSupport.newString(stack);
                                                        v506 = v397.intern();
                                                        v399 = NewGlobalRef(v506);
                                                        v506 = sub_46EF4360ED20(env, 46300, v399);
                                                    }
                                                    hF.p[87] = v506;
                                                    if (((int)(NativeSupport.raw(46302, v505))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v401 = NativeSupport.newString(stack);
                                                        v505 = v401.intern();
                                                        v403 = NewGlobalRef(v505);
                                                        v505 = sub_46EF4360ED20(env, 46302, v403);
                                                    }
                                                    hF.p[88] = v505;
                                                    if (((int)(NativeSupport.raw(46303, v504))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v405 = NativeSupport.newString(stack);
                                                        v504 = v405.intern();
                                                        v407 = NewGlobalRef(v504);
                                                        v504 = sub_46EF4360ED20(env, 46303, v407);
                                                    }
                                                    hF.p[89] = v504;
                                                    if (((int)(NativeSupport.raw(46304, v503))) != 0) {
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
                                                        v409 = NativeSupport.newString(stack);
                                                        v503 = v409.intern();
                                                        v411 = NewGlobalRef(v503);
                                                        v503 = sub_46EF4360ED20(env, 46304, v411);
                                                    }
                                                    hF.p[90] = v503;
                                                    if (((int)(NativeSupport.raw(46305, v502))) != 0) {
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
                                                        v413 = NativeSupport.newString(&0x350033000B005E);
                                                        v502 = v413.intern();
                                                        v415 = NewGlobalRef(v502);
                                                        v502 = sub_46EF4360ED20(env, 46305, v415);
                                                    }
                                                    hF.p[91] = v502;
                                                    if (((int)(NativeSupport.raw(46306, v501))) != 0) {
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
                                                        v417 = NativeSupport.newString(stack);
                                                        v501 = v417.intern();
                                                        v419 = NewGlobalRef(v501);
                                                        v501 = sub_46EF4360ED20(env, 46306, v419);
                                                    }
                                                    hF.p[92] = v501;
                                                    if (((int)(NativeSupport.raw(46308, v500))) != 0) {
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
                                                        v421 = NativeSupport.newString(stack);
                                                        v500 = v421.intern();
                                                        v423 = NewGlobalRef(v500);
                                                        v500 = sub_46EF4360ED20(env, 46308, v423);
                                                    }
                                                    hF.p[93] = v500;
                                                    if (((int)(NativeSupport.raw(46311, v499))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v425 = NativeSupport.newString(stack);
                                                        v499 = v425.intern();
                                                        v427 = NewGlobalRef(v499);
                                                        v499 = sub_46EF4360ED20(env, 46311, v427);
                                                    }
                                                    hF.p[94] = v499;
                                                    if (((int)(NativeSupport.raw(46314, v498))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v429 = NativeSupport.newString(stack);
                                                        v498 = v429.intern();
                                                        v431 = NewGlobalRef(v498);
                                                        v498 = sub_46EF4360ED20(env, 46314, v431);
                                                    }
                                                    hF.p[95] = v498;
                                                    if (((int)(NativeSupport.raw(46316, v497))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v433 = NativeSupport.newString(stack);
                                                        v497 = v433.intern();
                                                        v435 = NewGlobalRef(v497);
                                                        v497 = sub_46EF4360ED20(env, 46316, v435);
                                                    }
                                                    hF.p[96] = v497;
                                                    if (((int)(NativeSupport.raw(46317, v496))) != 0) {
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
                                                        v437 = NativeSupport.newString(&0x6B0058006F0042);
                                                        v496 = v437.intern();
                                                        v439 = NewGlobalRef(v496);
                                                        v496 = sub_46EF4360ED20(env, 46317, v439);
                                                    }
                                                    hF.p[97] = v496;
                                                    if (((int)(NativeSupport.raw(46319, v495))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v441 = NativeSupport.newString(stack);
                                                        v495 = v441.intern();
                                                        v443 = NewGlobalRef(v495);
                                                        v495 = sub_46EF4360ED20(env, 46319, v443);
                                                    }
                                                    hF.p[98] = v495;
                                                    if (((int)(NativeSupport.raw(46320, v494))) != 0) {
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
                                                        v445 = NativeSupport.newString(&0x33004F001E003C);
                                                        v494 = v445.intern();
                                                        v447 = NewGlobalRef(v494);
                                                        v494 = sub_46EF4360ED20(env, 46320, v447);
                                                    }
                                                    hF.p[99] = v494;
                                                    if (((int)(NativeSupport.raw(46321, v493))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v449 = NativeSupport.newString(stack);
                                                        v493 = v449.intern();
                                                        v451 = NewGlobalRef(v493);
                                                        v493 = sub_46EF4360ED20(env, 46321, v451);
                                                    }
                                                    hF.p[100] = v493;
                                                    if (((int)(NativeSupport.raw(46323, v492))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v453 = NativeSupport.newString(stack);
                                                        v492 = v453.intern();
                                                        v455 = NewGlobalRef(v492);
                                                        v492 = sub_46EF4360ED20(env, 46323, v455);
                                                    }
                                                    hF.p[101] = v492;
                                                    if (((int)(NativeSupport.raw(46325, v491))) != 0) {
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
                                                        v457 = NativeSupport.newString(&0x170070005D0056);
                                                        v491 = v457.intern();
                                                        v459 = NewGlobalRef(v491);
                                                        v491 = sub_46EF4360ED20(env, 46325, v459);
                                                    }
                                                    hF.p[102] = v491;
                                                    if (((int)(NativeSupport.raw(46329, v490))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v461 = NativeSupport.newString(stack);
                                                        v490 = v461.intern();
                                                        v463 = NewGlobalRef(v490);
                                                        v490 = sub_46EF4360ED20(env, 46329, v463);
                                                    }
                                                    hF.p[103] = v490;
                                                    if (((int)(NativeSupport.raw(46331, v489))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v465 = NativeSupport.newString(stack);
                                                        v489 = v465.intern();
                                                        v467 = NewGlobalRef(v489);
                                                        v489 = sub_46EF4360ED20(env, 46331, v467);
                                                    }
                                                    hF.p[104] = v489;
                                                    if (((int)(NativeSupport.raw(46332, v488))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v469 = NativeSupport.newString(stack);
                                                        v488 = v469.intern();
                                                        v471 = NewGlobalRef(v488);
                                                        v488 = sub_46EF4360ED20(env, 46332, v471);
                                                    }
                                                    hF.p[105] = v488;
                                                    if (((int)(NativeSupport.raw(46333, v487))) != 0) {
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
                                                        v473 = NativeSupport.newString(stack);
                                                        v487 = v473.intern();
                                                        v475 = NewGlobalRef(v487);
                                                        v487 = sub_46EF4360ED20(env, 46333, v475);
                                                    }
                                                    hF.p[106] = v487;
                                                    if (((int)(NativeSupport.raw(46335, v486))) != 0) {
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
                                                        v477 = NativeSupport.newString(stack);
                                                        v486 = v477.intern();
                                                        v479 = NewGlobalRef(v486);
                                                        v486 = sub_46EF4360ED20(env, 46335, v479);
                                                    }
                                                    hF.p[107] = v486;
                                                    if (((int)(NativeSupport.raw(46338, v485))) != 0) {
                                                    } else {
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        __rdtsc();
                                                        v481 = NativeSupport.newString(stack);
                                                        v485 = v481.intern();
                                                        v483 = NewGlobalRef(v485);
                                                        v485 = sub_46EF4360ED20(env, 46338, v483);
                                                    }
                                                    hF.p[108] = v485;
                                                    return;
                                                }
        }
        }
                                        // label LABEL_244:
                                        return;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v84 = NativeSupport.newString(stack);
                                    v585 = v84.intern();
                                    v86 = NewGlobalRef(v585);
                                    v585 = sub_46EF4360ED20(env, 46055, v86);
                                    if (hF.s != 0) {
                                        // goto LABEL_52;
                                    }
                                }
                                // goto LABEL_244;
                            }
                        }
                        // goto LABEL_244;
                    }
                }
                // goto LABEL_244;
            }
        }
        // goto LABEL_244;
    }

    // native EA: 0x46ef39f871b0  ((JJ)Ljava/lang/Class;)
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

        v53 = hF.a(arg0);
        v54 = v53;
        if (hF.p == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= hF.p.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((hF.p[0] == 0) || (v15 = hF.p[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((hF.p[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (hF.class == 0) {
            // goto LABEL_41;
        }
        if (hF.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (hF.s == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, hF.class, hF.s);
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
        if (hF.class == 0) {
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
        if (hF.class == 0) {
            // goto LABEL_41;
        }
        if (hF.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, hF.class, hF.p);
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

    // native EA: 0x46ef39f87990  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef39f87e10  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (hF.class == 0) {
            // goto LABEL_4;
        }
        if (hF.a == 0) {
            // goto LABEL_4;
        }
        v30 = hF.a(arg0);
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
                if (hF.class == 0) {
                    // goto LABEL_4;
                }
                if (hF.b == 0) {
                    // goto LABEL_4;
                }
                v30 = hF.b(v30);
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

    // native EA: 0x46ef39f881f0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (hF.class == 0) {
            // goto LABEL_4;
        }
        if (hF.a == 0) {
            // goto LABEL_4;
        }
        v150 = hF.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hF.p == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (hF.p == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= hF.p.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (hF.p[0] != 0) {
            v16 = hF.p[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (hF.s == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (hF.s == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < hF.s.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (hF.s[0] != 0) {
                        v150 = hF.s[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (hF.s[0] != 0) {
                            v150 = hF.s[0].substring(v151);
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
                            if (hF.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hF.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = hF.b(v150);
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
                            if (hF.s[0] != 0) {
                                v150 = hF.s[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (hF.s[0] != 0) {
                                    v150 = hF.s[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (hF.s[0] != 0) {
                                        v150 = hF.s[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = hF.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (hF.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = hF.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (hF.p == 0) {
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
                                                if (hF.p == 0) {
                                                    // goto LABEL_182;
                                                }
                                                hF.p[(int)v151] = v124;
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
                                                        if (hF.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (hF.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = hF.b(v150);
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
                                            if (hF.s[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hF.s[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(46047, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 46047, v94);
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
                                                if (((int)(NativeSupport.raw(46049, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 46049, v148);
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
                                            if (hF.s[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hF.s[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = hF.s[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (hF.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (hF.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = hF.b(&0x7E36EFD323DE8);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = hF.s[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (hF.class == 0) {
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
        v108 = hF.p[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (hF.p[0] == 0) {
            // goto LABEL_182;
        }
        v150 = hF.p[0].getKey();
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

    // native EA: 0x46ef39f8a1d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef39f8a950  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (hF.class == 0) {
            // goto LABEL_4;
        }
        if (hF.a == 0) {
            // goto LABEL_4;
        }
        v37 = hF.a(arg0);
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
                if (hF.class == 0) {
                    // goto LABEL_4;
                }
                if (hF.b == 0) {
                    // goto LABEL_4;
                }
                v37 = hF.b(v37);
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

    // native EA: 0x46ef39f8adb0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (hF.class == 0) {
            // goto LABEL_4;
        }
        if (hF.a == 0) {
            // goto LABEL_4;
        }
        v315 = hF.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hF.p == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (hF.p == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= hF.p.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((hF.p[0] == 0) || (v16 = hF.p[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = hF.p[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (hF.p[0] != 0) {
                v315 = hF.p[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.s == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.s == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.s.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.s[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.s[0].substring(v316);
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
        if (hF.class == 0) {
            // goto LABEL_4;
        }
        if (hF.b == 0) {
            // goto LABEL_4;
        }
        v315 = hF.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.s[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.s[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.s[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.s[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.s[0].substring(v316);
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
                if (hF.class == 0) {
                    // goto LABEL_4;
                }
                if (hF.b == 0) {
                    // goto LABEL_4;
                }
                v315 = hF.b(v315);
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
        if (hF.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (hF.a == 0) {
                // goto LABEL_4;
            }
            v315 = hF.a(&AbstractMap.SimpleImmutableEntry.s[0]);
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
            if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.s[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(46054, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 46054, v105);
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
            if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.s[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = hF.b(&0x7E36EFD323DE8);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.s[0].getInterfaces();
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
                            if (hF.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hF.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = hF.b(v315);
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
                        if (hF.p == 0) {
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
                        if (hF.p == 0) {
                            // goto LABEL_289;
                        }
                        hF.p[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(46056, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 46056, v172);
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
                        if (((int)(NativeSupport.raw(46058, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 46058, v197);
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
                        if (hF.p[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hF.p[0].getName();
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
                        if (hF.p[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hF.p[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.s[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.s[0][0];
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
                                if (((int)(NativeSupport.raw(46062, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 46062, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.s[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.s[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.s[0].toString();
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
                        if (hF.class == 0) {
                            // goto LABEL_4;
                        }
                        if (hF.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = hF.b(&0x7E36EFD323DE8);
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
            if (hF.class == 0) {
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

    // native EA: 0x46ef39f8e2d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 230)) > 0x17) || (, !(_bittest(&8388625, (int)(v139 + 26))))) {
            if (((int)v139) != 107) {
                if (hF.class == 0) {
                    // goto LABEL_19;
                }
                if (hF.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (hF.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, hF.class, hF.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (hF.p == 0) {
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
                v139 = NativeSupport.raw(a1, hF.class, hF.p);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (hF.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, hF.class, hF.a, arg4);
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
                                    if (v139 == 65) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 239) {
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
        if (hF.class == 0) {
            // goto LABEL_19;
        }
        if (hF.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, hF.class, hF.c, arg4);
        v20 = env;
        if (hF.p == 0) {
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
        v139 = NativeSupport.raw(a1, hF.class, hF.p);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (hF.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, hF.class, hF.a, arg4);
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
                            case 230:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 234:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 253:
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
        if (((int)(NativeSupport.raw(46068, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 46068, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(46072, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 46072, v111);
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
        if (((int)(NativeSupport.raw(46073, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 46073, v114);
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

    // native EA: 0x46ef39f900e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = hF.a(arg0);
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

    // native EA: 0x46ef39f90760  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (hF.class == 0) {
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
        if (hF.class == 0) {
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
        if (((int)(NativeSupport.raw(46106, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 46106, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(46107, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 46107, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(46108, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 46108, v79);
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
            super.<init>(v86, hF.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef39f91910  (()V)
    // lift confidence: low
    private static void _9a155e812dfc9415827c16e0d0370a43() {
            long v22;
            long v30;
            long v31;
            long v36;
            long v40;
            long v42;
            int v46;
            long v49;
            long v51;
            long v52;
            long v54;
            int v56;
            int v58;
            long v65;
            long v72;
            long v74;
            long v75;
            long v77;
            int v81;
            int v83;
            long v84;
            long v87;
            long v88;
            long v90;
            int v104;
            int v109;
            long v116;
            long v123;
            long v128;
            long v129;
            long v131;
            long v136;
            long v137;
            long v139;
            long v143;
            long v147;
            int v148;
            int v149;
            long v155;
            int v156;
            long v166;
            long v171;
            long v173;
            long v174;
            long v176;
            long v190;
            long v191;
            long v193;
            long v197;
            long v199;
            long v201;
            long v203;
            long v205;
            long v207;
            long v209;
            long v211;
            long v213;
            int v229;
            int v231;
            long v233;
            int v234;
            long v236;
            int v237;
            long v239;
            int v240;
            long v242;
            int v243;
            int v245;
            int v249;
            long v250;
            int v251;
            long v252;
            int v253;
            long v254;
            int v255;
            long v256;
            int v257;
            long v258;
            int v259;
            long v260;
            int v261;
            long v262;
            int v263;
            long v264;
            int v265;
            int v274;
            long v278;
            long v285;
            long v287;
            long v289;
            long v290;
            long v292;
            long v295;
            long v297;
            long v299;
            long v301;
            long v303;
            long v305;
            long v307;
            long v309;
            int v316;
            int v320;
            long v329;
            long v336;
            long v337;
            long v338;
            long v339;
            long v343;
            long v344;
            long v346;
            long v347;
            long v348;
            long v361;
            int v362;
            long v363;
            long v364;
            long v365;
            long v366;
            long v367;
            long v368;
            long v369;
            long v370;
            long v371;
            long v372;
            int v434;
            int v437;
            Object[] v438 = new Object[2];
            Object[] v440 = new Object[2];
            Object[] v442 = new Object[2];
            Object[] v444 = new Object[4];
            Object[] v446 = new Object[4];
            Object[] v447 = new Object[8];
            Object[] v449 = new Object[6];
            Object[] v450 = new Object[109];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v336 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v336 == 0) {
            // goto LABEL_351;
        }
        v336 = v336.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Ly == 0) {
            // goto LABEL_4;
        }
        v336 = odd.Ly(v336);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hF.class == 0) {
            // goto LABEL_4;
        }
        if (hF.a == 0) {
            // goto LABEL_4;
        }
        hF.a = v336;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v336 = 109;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v336 = new Object[(int)v336];
        if (v336 == 0) {
            // goto LABEL_4;
        }
        if (hF.p == 0) {
            // goto LABEL_4;
        }
        hF.p = v336;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v336 = 109;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v336 = new String[(int)v336];
        if (v336 == 0) {
            // goto LABEL_4;
        }
        if (hF.s == 0) {
            // goto LABEL_4;
        }
        hF.s = v336;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hF.a == 0) {
            // goto LABEL_4;
        }
        hF.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (HashMap.class == 0) {
            // goto LABEL_4;
        }
        v22 = new HashMap();
        if (v22 == 0) {
            // goto LABEL_4;
        }
        v338.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_351;
        }
        super.<init>(v338);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hF.class == 0) {
            // goto LABEL_4;
        }
        if (hF.h == 0) {
            // goto LABEL_4;
        }
        hF.h = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hF.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = hF.a ^ 0x6E97B66A4CF9;
        if (((int)(NativeSupport.raw(46080, v372))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v49 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v372 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v372);
            v31 = sub_46EF4360ED20(env, 46080, v51);
        }
        v336 = Cipher.getInstance(v31);
        v337 = (int)(((int)(v336 >>> 32)) >>> 32);
        v337 = 2;
        if (((int)(NativeSupport.raw(46086, v371))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v371 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v371);
            v36 = sub_46EF4360ED20(env, 46086, v54);
        }
        v338.m256i_i64[0] = v36;
        v338.m256i_i64[0] = SecretKeyFactory.getInstance(v338);
        v338.m256i_i32[2] = 8;
        v40 = new byte[8];
        v338.m256i_i64[1] = v40;
        if (v40 != 0) {
            v338.m256i_i64[2] = v40;
            v338.m256i_i32[6] = 0;
            v42 = HIBYTE(hF.a);
            v339 = (int)(((int)(v42 >>> 32)) >>> 32);
            v348 = (byte)v42;
            v339 = (byte)v42;
            if ((v338.m256i_i32[6] >= v40.length) || (v338.m256i_i32[6] < 0)) {
                // goto LABEL_339;
            }
            NativeSupport.setByteArrayRegion(v40, v338.m256i_u32[6], 1, v339);
            do {
                v338.m256i_i64[2] = v338.m256i_i64[1];
                v338.m256i_i32[6] = 1;
                v339 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v338.m256i_i64[1] == 0) {
                    // goto LABEL_351;
                }
                v58 = v338.m256i_i64[1].length;
                if ((v338.m256i_i32[6] >= v58) || (v338.m256i_i32[6] < 0)) {
                    // goto LABEL_339;
                }
                NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v339);
                if (0 >= 0xFF) {
                    v437 = *v338.m256i_i8;
                    *v338.m256i_i8 = v437;
                } else {
                    v56 = 0 + 1;
                }
                v338.m256i_i32[4] = ++v46;
                v338.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v338.m256i_i64[2] = new DESKeySpec();
            if (v338.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v338.m256i_u64[2]) = *(v338.m256i_u64[1]);
            v338.m256i_i64[1] = v338.m256i_i64[3];
            v338.m256i_i64[2] = v338.m256i_i64[3];
            v338.m256i_i64[3] = v338.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v338.m256i_i64[2] == 0) {
                // goto LABEL_351;
            }
            super.<init>(v338.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v338.m256i_i64[0] == 0) {
                // goto LABEL_351;
            }
            v338.m256i_i64[0] = v338.m256i_i64[0].generateSecret(v338.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v65 = new IvParameterSpec();
            v338.m256i_i64[1] = v65;
            if (v65 == 0) {
                // goto LABEL_4;
            }
            v338.m256i_i64[2] = v65;
            v338.m256i_i32[6] = 8;
            v338.m256i_i64[3] = new byte[8];
            if (v338.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v338.m256i_i64[2] == 0) {
                // goto LABEL_351;
            }
            super.<init>(v338.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v336 == 0) {
                // goto LABEL_351;
            }
            v336.init(v337);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v336 = 2;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v72 = new String[(int)v336];
            if (v72 == 0) {
                // goto LABEL_4;
            }
            v336 = 0;
            if (((int)(NativeSupport.raw(46087, v370))) != 0) {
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
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v370 = v75.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v77 = NewGlobalRef(v370);
                v74 = sub_46EF4360ED20(env, 46087, v77);
            }
            v336 = sub_46EF4360F510(env, v74);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v361 = v336;
            while (1) {
                v344 = v56;
                v346 = 0;
                v83 = (-1) + 1;
                v337 = (-1) + 1;
                v84 = (int)(((int)(v337 >>> 32)) >>> 32);
                v338.m256i_i32[2] = 16;
                v84 = (16 + (-1)) + 1;
                v338.m256i_i64[0] = v84;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (v74 == 0) {
                    // goto LABEL_351;
                }
                v336 = v74.substring(v337);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v337 = -1;
                if (((int)(NativeSupport.raw(46091, v369))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v88 = NativeSupport.newString(stack);
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.intern == 0) {
                        // goto LABEL_4;
                    }
                    v369 = v88.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v90 = NewGlobalRef(v369);
                    v87 = sub_46EF4360ED20(env, 46091, v90);
                }
                v338.m256i_i64[0] = v87;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.getBytes == 0) {
                    // goto LABEL_4;
                }
                if (v336 == 0) {
                    // goto LABEL_351;
                }
                v337 = v336.getBytes(v338);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v338.m256i_i64[0] = v337;
                if (Cipher.class == 0) {
                    // goto LABEL_4;
                }
                if (self.doFinal == 0) {
                    // goto LABEL_4;
                }
                if (v336 == 0) {
                    // goto LABEL_351;
                }
                v337 = v336.doFinal(v338);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (hF.class == 0) {
                    // goto LABEL_4;
                }
                if (hF.a == 0) {
                    // goto LABEL_4;
                }
                v337 = hF.a(v337);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                if (v337 == 0) {
                    // goto LABEL_351;
                }
                v337 = v337.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v344) < 0xFF) {
                    v104 = v344 + 1;
        }
                v343 = 0;
                v338.m256i_i32[0] = v346;
                v338.m256i_i64[0] = v337;
                if (v72 == 0) {
                    // goto LABEL_351;
                }
                v72[(int)v346] = v337;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v336 = 16 + v83;
                v337 = __PAIR64__((int)(v336 >>> 32), v361);
                if ((16 + v83) >= ((int)v361)) {
                    break;
                }
                v337 = 16 + v83;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.charAt == 0) {
                    // goto LABEL_4;
                }
                if (v74 == 0) {
                    // goto LABEL_351;
                }
                v336 = v74.charAt(v337);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v343) == 255) {
                } else {
                    v109 = v343 + 1;
                }
                v81 = v346 + 1;
            }
            if (hF.class == 0) {
                // goto LABEL_4;
            }
            if (hF.b == 0) {
                // goto LABEL_4;
            }
            hF.b = v72;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (ConcurrentHashMap.class == 0) {
                // goto LABEL_4;
            }
            v116 = new ConcurrentHashMap();
            if (v116 == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v116 == 0) {
                // goto LABEL_351;
            }
            super.<init>();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (hF.class == 0) {
                // goto LABEL_4;
            }
            if (hF.g == 0) {
                // goto LABEL_4;
            }
            hF.g = v116;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (HashMap.class == 0) {
                // goto LABEL_4;
            }
            v123 = new HashMap();
            if (v123 == 0) {
                // goto LABEL_4;
            }
            v338.m256i_i32[0] = 13;
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v123 == 0) {
                // goto LABEL_351;
            }
            super.<init>(v338);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (hF.class == 0) {
                // goto LABEL_4;
            }
            if (hF.n == 0) {
                // goto LABEL_4;
            }
            hF.n = v123;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(46095, v368))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v129 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v368 = v129.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v131 = NewGlobalRef(v368);
                v128 = sub_46EF4360ED20(env, 46095, v131);
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (Cipher.getInstance == 0) {
                // goto LABEL_4;
            }
            v336 = Cipher.getInstance(v128);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v337 = (int)(((int)(v336 >>> 32)) >>> 32);
            v337 = 2;
            if (((int)(NativeSupport.raw(46096, v367))) != 0) {
            } else {
                __rdtsc();
                v137 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v367 = v137.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v139 = NewGlobalRef(v367);
                v136 = sub_46EF4360ED20(env, 46096, v139);
            }
            v338.m256i_i64[0] = v136;
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.getInstance == 0) {
                // goto LABEL_4;
            }
            v338.m256i_i64[0] = SecretKeyFactory.getInstance(v338);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v338.m256i_i32[2] = 8;
            v143 = new byte[8];
            v338.m256i_i64[1] = v143;
            if (v143 == 0) {
                // goto LABEL_4;
            }
            v338.m256i_i64[2] = v143;
            v338.m256i_i32[6] = 0;
            v339 = __PAIR64__((int)(v42 >>> 32), v348);
            if ((v338.m256i_i32[6] >= v143.length) || (v338.m256i_i32[6] < 0)) {
                // label LABEL_339:
                // goto LABEL_352;
            }
            NativeSupport.setByteArrayRegion(v143, v338.m256i_u32[6], 1, v339);
            do {
                v338.m256i_i64[2] = v338.m256i_i64[1];
                v343 = 1;
                v338.m256i_i32[6] = 1;
                v155 = ((long)(v30 << 8)) >> 56;
                v339 = (int)(((int)(v155 >>> 32)) >>> 32);
                v339 = (byte)v155;
                if (v338.m256i_i64[1] == 0) {
                    // goto LABEL_351;
                }
                v156 = v338.m256i_i64[1].length;
                if ((v338.m256i_i32[6] >= v156) || (v338.m256i_i32[6] < 0)) {
                    // goto LABEL_339;
                }
                NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v339);
                if (v343 >= 0xFF) {
                    v434 = *v338.m256i_i8;
                    *v338.m256i_i8 = v434;
                } else {
                    ++v149;
                }
                v148 = v343 + 1;
                v338.m256i_i32[4] = v343 + 1;
                v338.m256i_i32[6] = 8;
                v147 = 8 + 8;
            } while (v147 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v338.m256i_i64[2] = new DESKeySpec();
            if (v338.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v338.m256i_u64[2]) = *(v338.m256i_u64[1]);
            v338.m256i_i64[1] = v338.m256i_i64[3];
            v338.m256i_i64[2] = v338.m256i_i64[3];
            v338.m256i_i64[3] = v338.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v338.m256i_i64[2] == 0) {
                // goto LABEL_351;
            }
            super.<init>(v338.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v338.m256i_i64[0] == 0) {
                // goto LABEL_351;
            }
            v338.m256i_i64[0] = v338.m256i_i64[0].generateSecret(v338.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v166 = new IvParameterSpec();
            v338.m256i_i64[1] = v166;
            if (v166 == 0) {
                // goto LABEL_4;
            }
            v338.m256i_i64[2] = v166;
            v338.m256i_i32[6] = 8;
            v338.m256i_i64[3] = new byte[8];
            if (v338.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v338.m256i_i64[2] == 0) {
                // goto LABEL_351;
            }
            super.<init>(v338.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v336 == 0) {
                // goto LABEL_351;
            }
            v336.init(v337);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v336 = 52;
            v171 = new long[52];
            if (v171 == 0) {
                // goto LABEL_4;
            }
            v336 = 0;
            if (((int)(NativeSupport.raw(46099, v366))) != 0) {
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
                v174 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v366 = v174.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v176 = NewGlobalRef(v366);
                v173 = sub_46EF4360ED20(env, 46099, v176);
            }
            v336 = sub_46EF4360F510(env, v173);
            v337 = 0;
            v338.m256i_i32[0] = 8;
            // label LABEL_212:
            v347 = v336;
            v343 = 8;
            if (v173 == 0) {
                // goto LABEL_351;
            }
            v336 = v173.substring(v337);
            if (((int)(NativeSupport.raw(46131, v365))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v191 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v365 = v191.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v193 = NewGlobalRef(v365);
                v190 = sub_46EF4360ED20(env, 46131, v193);
            }
            if (v336 != 0) {
                v336 = v336.getBytes(v190);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v337 = 0;
                v338.m256i_i64[0] = v336;
                v338.m256i_i32[2] = 0;
                if (v336 != 0) {
                    if ((v338.m256i_i32[2] < v336.length) && (v338.m256i_i32[2] >= 0)) {
                        v197 = GetPrimitiveArrayCritical(v336, 0);
                        v338.m256i_i32[0] = *(v197 + v338.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v336, v197, 2);
                        v338.m256i_i64[0] = ((long)v338.m256i_u32[0]) << 56;
                        v338.m256i_i64[1] = v336;
                        v338.m256i_i32[4] = 1;
                        if ((v338.m256i_i32[4] < v336.length) && (v338.m256i_i32[4] >= 0)) {
                            v199 = GetPrimitiveArrayCritical(v336, 0);
                            v338.m256i_i32[2] = *(v199 + v338.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v336, v199, 2);
                            v338.m256i_i64[2] = 2;
                            v338.m256i_i64[0] = ((long)v338.m256i_u8[8]) << 48;
                            v338.m256i_i64[1] = v336;
                            if ((v338.m256i_i32[4] < v336.length) && (v338.m256i_i32[4] >= 0)) {
                                v201 = GetPrimitiveArrayCritical(v336, 0);
                                v338.m256i_i32[2] = *(v201 + v338.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v336, v201, 2);
                                v338.m256i_i64[2] = 3;
                                v338.m256i_i64[0] = ((long)v338.m256i_u8[8]) << 40;
                                v338.m256i_i64[1] = v336;
                                if ((v338.m256i_i32[4] < v336.length) && (v338.m256i_i32[4] >= 0)) {
                                    v203 = GetPrimitiveArrayCritical(v336, 0);
                                    v338.m256i_i32[2] = *(v203 + v338.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v336, v203, 2);
                                    v338.m256i_i64[2] = 4;
                                    v338.m256i_i64[0] = ((long)v338.m256i_u8[8]) << 32;
                                    v338.m256i_i64[1] = v336;
                                    if ((v338.m256i_i32[4] < v336.length) && (v338.m256i_i32[4] >= 0)) {
                                        v205 = GetPrimitiveArrayCritical(v336, 0);
                                        v338.m256i_i32[2] = *(v205 + v338.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v336, v205, 2);
                                        v338.m256i_i64[2] = 5;
                                        v338.m256i_i64[0] = (int)(v338.m256i_i32[2] << 24);
                                        v338.m256i_i64[1] = v336;
                                        if ((v338.m256i_i32[4] < v336.length) && (v338.m256i_i32[4] >= 0)) {
                                            v207 = GetPrimitiveArrayCritical(v336, 0);
                                            v338.m256i_i32[2] = *(v207 + v338.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v336, v207, 2);
                                            v338.m256i_i64[2] = 6;
                                            v338.m256i_i64[0] = v338.m256i_u8[8] << 16;
                                            v338.m256i_i64[1] = v336;
                                            if ((v338.m256i_i32[4] < v336.length) && (v338.m256i_i32[4] >= 0)) {
                                                v209 = GetPrimitiveArrayCritical(v336, 0);
                                                v338.m256i_i32[2] = *(v209 + v338.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v336, v209, 2);
                                                v338.m256i_i64[2] = 7;
                                                v338.m256i_i64[0] = (int)(v338.m256i_i16[4] << 8);
                                                v338.m256i_i64[1] = v336;
                                                if ((v338.m256i_i32[4] < v336.length) && (v338.m256i_i32[4] >= 0)) {
                                                    v211 = GetPrimitiveArrayCritical(v336, 0);
                                                    v338.m256i_i32[2] = *(v211 + v338.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v336, v211, 2);
                                                    v338.m256i_i64[0] = v338.m256i_u8[8];
                                                    v338.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v338.m256i_u64[1]) = *v338.m256i_i8;
                                                    v338.m256i_i64[0] = v338.m256i_i64[2];
                                                    v338.m256i_i32[2] = 8;
                                                    v213 = new byte[8];
                                                    v338.m256i_i64[1] = v213;
                                                    if (v213 != 0) {
                                                        v362 = 0 + 1;
                                                        while (1) {
                                                            v348 = v343;
                                                            v347 = v347;
                                                            v338.m256i_i64[2] = v213;
                                                            v338.m256i_i32[6] = 0;
                                                            v339 = (int)(SHIBYTE(v338.m256i_i64[1]));
                                                            if (v338.m256i_i32[6] >= v213.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v213, v338.m256i_u32[6], 1, v339, String.class);
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v338.m256i_i32[6] = 1;
                                                            v339 = (int)(SBYTE6(v338.m256i_i64[1]));
                                                            v229 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v229) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v339);
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v338.m256i_i32[6] = 2;
                                                            v339 = (int)(SBYTE5(v338.m256i_i64[1]));
                                                            v231 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v231) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v339);
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v338.m256i_i32[6] = 3;
                                                            v233 = (int)(v338.m256i_i64[1] >>> 32);
                                                            v233 = SBYTE4(v338.m256i_i64[1]);
                                                            v234 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v234) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v233);
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v338.m256i_i32[6] = 4;
                                                            v236 = v338.m256i_i64[1] >> 24;
                                                            v236 = SBYTE3(v338.m256i_i64[1]);
                                                            v237 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v237) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v236);
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v338.m256i_i32[6] = 5;
                                                            v239 = v338.m256i_i64[1] >> 16;
                                                            v239 = SBYTE2(v338.m256i_i64[1]);
                                                            v240 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v240) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v239);
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v338.m256i_i32[6] = 6;
                                                            v242 = v338.m256i_i64[1] >> 8;
                                                            v242 = SBYTE1(v338.m256i_i64[1]);
                                                            v243 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v243) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v242);
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v338.m256i_i32[6] = 7;
                                                            v339 = (int)(((int)(v338.m256i_i64[1] >>> 32)) >>> 32);
                                                            v339 = (byte)v338.m256i_i64[1];
                                                            v245 = v338.m256i_i64[1].length;
                                                            if ((v338.m256i_i32[6] >= v245) || (v338.m256i_i32[6] < 0)) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v338.m256i_i64[1], v338.m256i_u32[6], 1, v339);
                                                            v338.m256i_i64[1] = v336;
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v338.m256i_i64[1] == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            v338.m256i_i64[1] = v338.m256i_i64[1].doFinal(v338.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v338.m256i_i32[4] = 0;
                                                            if (v338.m256i_i64[1] == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            v249 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[4] >= v249) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v250 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                            v338.m256i_i32[2] = *(v250 + v338.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v250, 2);
                                                            v338.m256i_i64[1] = ((long)v338.m256i_u32[2]) << 56;
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v338.m256i_i32[6] = 1;
                                                            v251 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v251) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v252 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                            v338.m256i_i32[4] = *(v252 + v338.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v252, 2);
                                                            v338.m256i_i64[3] = 2;
                                                            v338.m256i_i64[1] = ((long)v338.m256i_u8[16]) << 48;
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v253 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v253) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v254 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                            v338.m256i_i32[4] = *(v254 + v338.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v254, 2);
                                                            v338.m256i_i64[3] = 3;
                                                            v338.m256i_i64[1] = ((long)v338.m256i_u8[16]) << 40;
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v255 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v255) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v256 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                            v338.m256i_i32[4] = *(v256 + v338.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v256, 2);
                                                            v338.m256i_i64[3] = 4;
                                                            v338.m256i_i64[1] = ((long)v338.m256i_u8[16]) << 32;
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v257 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v257) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v258 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                            v338.m256i_i32[4] = *(v258 + v338.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v258, 2);
                                                            v338.m256i_i64[3] = 5;
                                                            v338.m256i_i64[1] = (int)(v338.m256i_i32[4] << 24);
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v259 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v259) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v260 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                            v338.m256i_i32[4] = *(v260 + v338.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v260, 2);
                                                            v338.m256i_i64[3] = 6;
                                                            v338.m256i_i64[1] = v338.m256i_u8[16] << 16;
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v261 = v338.m256i_i64[1].length;
                                                            if (v338.m256i_i32[6] >= v261) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v262 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                            v338.m256i_i32[4] = *(v262 + v338.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v262, 2);
                                                            v338.m256i_i64[3] = 7;
                                                            v338.m256i_i64[1] = (int)(v338.m256i_i16[8] << 8);
                                                            v338.m256i_i64[2] = v338.m256i_i64[1];
                                                            v263 = v338.m256i_i64[1].length;
                                                            if ((v338.m256i_i32[6] >= v263) || (v338.m256i_i32[6] < 0)) {
                                                                // goto LABEL_339;
                                                            }
                                                            v264 = GetPrimitiveArrayCritical(v338.m256i_i64[1], 0);
                                                            v338.m256i_i32[4] = *(v264 + v338.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v338.m256i_i64[1], v264, 2);
                                                            v338.m256i_i64[3] = 255;
                                                            v338.m256i_i64[1] = v338.m256i_u8[16];
                                                            *(v338.m256i_u64[1]) = *v338.m256i_i8;
                                                            v338.m256i_i64[0] = v338.m256i_i64[2];
                                                            if (0 >= 0xFF) {
                                                            } else {
                                                                v265 = 0 + 1;
                                                            }
                                                            if (v338.m256i_i32[2] != 0) {
                                                                if (v171 == 0) {
                                                                    // goto LABEL_351;
                                                                }
                                                                if ((((int)v337) >= v171.length) || (((int)v337) < 0)) {
                                                                    // goto LABEL_339;
                                                                }
                                                                SetLongArrayRegion(v171, (int)v337, 1, v338.m256i_i64[0], Cipher.class);
                                                                v336 = v348;
                                                                v337 = v347;
                                                                if (((int)v348) < ((int)v347)) {
                                                                    if (v265 == 255) {
                                                                    } else {
                                                                        v316 = v265 + 1;
                                                                    }
                                                                    v337 = v348;
                                                                    v320 = v348 + 8;
                                                                    v338.m256i_i32[0] = v348 + 8;
                                                                    // goto LABEL_212;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(46133, v364))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v285 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v364 = v285.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v287 = NewGlobalRef(v364);
                                                                    v278 = sub_46EF4360ED20(env, 46133, v287);
                                                                }
                                                                v336 = sub_46EF4360F510(env, v278);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v336 == 0) {
                                                                    // goto LABEL_351;
                                                                }
                                                                if ((((int)v278) >= v336.length) || (((int)v278) < 0)) {
                                                                    // goto LABEL_339;
                                                                }
                                                                SetLongArrayRegion(v171, (int)v278, 1, v338.m256i_i64[0], String.class);
                                                                v336 = v348;
                                                                v337 = v347;
                                                                if (((int)v348) >= ((int)v347)) {
                                                                    hF.k = v171;
                                                                    v329 = new ConcurrentHashMap();
                                                                    if (v329 != 0) {
                                                                        if (v329 == 0) {
                                                                            // goto LABEL_351;
                                                                        }
                                                                        super.<init>();
                                                                        hF.l = v329;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v265 == 255) {
                                                                    // goto LABEL_303;
                                                                }
                                                                ++v274;
                                                            }
                                                            // label LABEL_303:
                                                            v344 = 0;
                                                            v348 = v347;
                                                            v337 = v348;
                                                            v346 = v348 + 8;
                                                            v338.m256i_i32[0] = v348 + 8;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v173 == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            v336 = v173.substring(v337);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(46136, v363))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v290 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v363 = v290.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v292 = NewGlobalRef(v363);
                                                                v289 = sub_46EF4360ED20(env, 46136, v292);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v336 == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            v336 = v336.getBytes(v289);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v337 = v362;
                                                            v338.m256i_i64[0] = v336;
                                                            v338.m256i_i32[2] = 0;
                                                            if (v336 == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            if (v338.m256i_i32[2] >= v336.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[2] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v295 = GetPrimitiveArrayCritical(v336, 0);
                                                            v338.m256i_i32[0] = *(v295 + v338.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v336, v295, 2);
                                                            v338.m256i_i64[0] = ((long)v338.m256i_u32[0]) << 56;
                                                            v338.m256i_i64[1] = v336;
                                                            v338.m256i_i32[4] = 1;
                                                            if (v338.m256i_i32[4] >= v336.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v297 = GetPrimitiveArrayCritical(v336, 0);
                                                            v338.m256i_i32[2] = *(v297 + v338.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v336, v297, 2);
                                                            v338.m256i_i64[2] = 2;
                                                            v338.m256i_i64[0] = ((long)v338.m256i_u8[8]) << 48;
                                                            v338.m256i_i64[1] = v336;
                                                            if (v338.m256i_i32[4] >= v336.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v299 = GetPrimitiveArrayCritical(v336, 0);
                                                            v338.m256i_i32[2] = *(v299 + v338.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v336, v299, 2);
                                                            v338.m256i_i64[2] = 3;
                                                            v338.m256i_i64[0] = ((long)v338.m256i_u8[8]) << 40;
                                                            v338.m256i_i64[1] = v336;
                                                            if (v338.m256i_i32[4] >= v336.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v301 = GetPrimitiveArrayCritical(v336, 0);
                                                            v338.m256i_i32[2] = *(v301 + v338.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v336, v301, 2);
                                                            v338.m256i_i64[2] = 4;
                                                            v338.m256i_i64[0] = ((long)v338.m256i_u8[8]) << 32;
                                                            v338.m256i_i64[1] = v336;
                                                            if (v338.m256i_i32[4] >= v336.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v303 = GetPrimitiveArrayCritical(v336, 0);
                                                            v338.m256i_i32[2] = *(v303 + v338.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v336, v303, 2);
                                                            v338.m256i_i64[2] = 5;
                                                            v338.m256i_i64[0] = (int)(v338.m256i_i32[2] << 24);
                                                            v338.m256i_i64[1] = v336;
                                                            if (v338.m256i_i32[4] >= v336.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v305 = GetPrimitiveArrayCritical(v336, 0);
                                                            v338.m256i_i32[2] = *(v305 + v338.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v336, v305, 2);
                                                            v338.m256i_i64[2] = 6;
                                                            v338.m256i_i64[0] = v338.m256i_u8[8] << 16;
                                                            v338.m256i_i64[1] = v336;
                                                            if (v338.m256i_i32[4] >= v336.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v338.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v307 = GetPrimitiveArrayCritical(v336, 0);
                                                            v338.m256i_i32[2] = *(v307 + v338.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v336, v307, 2);
                                                            v338.m256i_i64[2] = 7;
                                                            v338.m256i_i64[0] = (int)(v338.m256i_i16[4] << 8);
                                                            v338.m256i_i64[1] = v336;
                                                            if ((v338.m256i_i32[4] >= v336.length) || (v338.m256i_i32[4] < 0)) {
                                                                // goto LABEL_339;
                                                            }
                                                            v309 = GetPrimitiveArrayCritical(v336, 0);
                                                            v338.m256i_i32[2] = *(v309 + v338.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v336, v309, 2);
                                                            *v338.m256i_i8 = v338.m256i_u8[8] | ((int)v338.m256i_u64[0]);
                                                            *(v338.m256i_u64[1]) = *v338.m256i_i8;
                                                            v338.m256i_i64[0] = v338.m256i_i64[2];
                                                            v338.m256i_i32[2] = 8;
                                                            v338.m256i_i64[1] = new byte[8];
                                                            ++v362;
                                                            if (v338.m256i_i64[1] == 0) {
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
                    // goto LABEL_339;
                }
            }
            // label LABEL_351:
            // label LABEL_352:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
