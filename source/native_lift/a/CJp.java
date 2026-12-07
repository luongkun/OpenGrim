package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/CJp
public class CJp extends Enum {

    public static CJp v; // La/CJp;
    public static CJp G; // La/CJp;
    public static CJp Y; // La/CJp;
    private static CJp[] y; // [La/CJp;
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    // native EA: 0x46ef376e0590  (()[La/CJp;)
    // lift confidence: medium
    public static CJp[] values() {
            long v7;

        if (CJp.y == 0) {
            // label LABEL_12:
            return null;
        }
        v7 = CJp.y.clone();
        // goto LABEL_12;
    }

    // native EA: 0x46ef376e0750  ((Ljava/lang/String;)La/CJp;)
    // lift confidence: high
    public static CJp valueOf(String arg0) {
        if ((CJp.class != 0) && ((Enum.valueOf(CJp.class, arg0) instanceof CJp) == 0)) {
        }
            return null;
    }

    public CJp(String arg0, int arg1) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef376e08a0  ((La/i9;)Z)
    // lift confidence: low
    public static boolean L(i9 arg0) {
        // assembly fallback; JNI calls observed: ExceptionCheck x161, ExceptionClear x24, ExceptionOccurred x73, GetStaticLongField x1, GetStaticObjectField x37, IsInstanceOf x22, NewGlobalRef x16, NewObjectArray x64, NewStringUTF x32, SetObjectArrayElement x190, Throw x7, ThrowNew x7
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef376ea260  ((La/dw;IIILa/i9;)La/CJp;)
    // lift confidence: low
    public static CJp b(dw arg0, int arg1, int arg2, int arg3, i9 arg4) {
            long v14;
            long v19;
            long v20;
            long v24;
            byte v26;
            long v28;
            long v33;
            long v34;
            long v38;
            long v41;
            long v46;
            long v47;
            long v51;
            long v54;
            long v56;
            long v61;
            long v62;
            long v64;
            long v67;
            long v75;
            long v82;
            long v88;
            long v91;
            long v93;
            long v99;
            long v101;
            long v103;
            long v106;
            long v111;
            long v117;
            long v123;
            long v126;
            long v128;
            long v132;
            long v135;
            long v138;
            long v143;
            long v146;
            long v149;
            long v158;
            long v160;
            long v164;
            long v167;
            long v169;
            long v175;
            long v183;
            long v186;
            long v195;
            long v197;
            long v203;
            long v207;
            int v209;
            long v211;
            long v216;
            long v217;
            long v221;
            int v223;
            int v224;
            long v226;
            long v228;
            long v229;
            long v235;
            long v237;
            long v242;
            long v244;
            long v250;
            long v256;
            long v259;
            long v261;
            long v267;
            long v269;
            long v275;
            long v276;
            long v282;
            long v283;
            long v287;
            byte v289;
            long v290;
            long v292;
            long v294;
            long v297;
            long v303;
            long v309;
            long v312;
            long v321;
            long v323;
            long v327;
            long v372;
            long v374;
            long v380;
            long v389;
            long v398;
            long v400;
            long v406;
            long v408;
            long v413;
            long v414;
            long v418;
            int v420;
            long v422;
            long v424;
            long v425;
            long v431;
            long v433;
            long v436;
            long v441;
            long v443;
            long v451;
            long v454;
            long v456;
            long v462;
            long v464;
            long v470;
            long v471;
            long v472;
            long v478;
            long v479;
            long v484;
            long v487;
            long v489;
            long v496;
            long v501;
            long v506;
            long v509;
            long v511;
            long v517;
            long v519;
            long v525;
            long v526;
            long v531;
            long v555;
            long v557;
            long v559;
            long v562;
            long v566;
            long v574;
            long v581;
            long v584;
            long v586;
            long v592;
            long v596;
            long v602;
            long v603;
            long v607;
            byte v609;
            long v720;
            long v722;
            long v732;
            long v733;
            long v734;
            long v735;
            long v736;

        if (((int)(NativeSupport.raw(88609, v732))) == 0) {
            v64 = Object.lookup();
            v67 = new Class[3];
            v67[0] = MethodHandles.Lookup.class;
            v67[1] = String.class;
            v67[2] = MethodType.class;
            v75 = MethodType.methodType();
            v64.findStatic();
            v82 = new Class[2];
            v88 = GetStaticObjectField(Long.class);
            v82[0] = v88;
            v82[1] = Long.TYPE;
            v91 = MethodType.methodType();
            v93 = new Object[3];
            v93[0] = v64;
            v93[1] = "W";
            v93[2] = v91;
            v732 = InternalUtil.invokeMethodHandle();
            v732 = InternalUtil.spreadOf();
            v99 = NewGlobalRef(v732);
            v732 = sub_46EF4360ED20(a1, 88609, v99);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        v26 = v24.booleanValue();
        LOBYTE(MethodType.methodType) = v26;
        if (((int)(NativeSupport.raw(88611, v732))) == 0) {
            v101 = Object.lookup();
            return null;
            v103 = new Class[3];
            v106 = env;
            NativeSupport.raw(a1, v103, 0, MethodHandles.Lookup.class);
            v103[1] = String.class;
            v103[2] = MethodType.class;
            v111 = MethodType.methodType();
            v101.findStatic();
            v117 = new Class[2];
            v123 = GetStaticObjectField(Long.class);
            v117[0] = v123;
            v117[1] = Long.TYPE;
            v126 = MethodType.methodType();
            v128 = new Object[3];
            v128[0] = v101;
            v128[1] = "v";
            v128[2] = v126;
            v732 = InternalUtil.invokeMethodHandle();
            v732 = InternalUtil.spreadOf();
            v132 = NewGlobalRef(v732);
            v732 = sub_46EF4360ED20(a1, 88611, v132);
        }
        v28 = new Object[2];
        v33 = Long.valueOf();
        v28[0] = v33;
        v34 = Long.valueOf();
        v28[1] = v34;
        v38 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(88612, v732))) == 0) {
            v733 = Object.lookup();
            return null;
            v135 = new Class[3];
            v138 = env;
            NativeSupport.raw(a1, v135, 0, MethodHandles.Lookup.class);
            v135[1] = String.class;
            v135[2] = MethodType.class;
            v143 = MethodType.methodType();
            return null;
            v735 = v733.findStatic();
            v146 = new Class[4];
            v146[0] = Object.class;
            v149 = env;
            NativeSupport.raw(a1, v146, 1, Object.class);
            v146[2] = Long.TYPE;
            v146[3] = Long.TYPE;
            v158 = MethodType.methodType();
            v160 = new Object[3];
            v160[0] = v733;
            v160[1] = "\u00c8";
            v160[2] = v158;
            v732 = InternalUtil.invokeMethodHandle();
            v732 = InternalUtil.spreadOf();
            v164 = NewGlobalRef(v732);
            v732 = sub_46EF4360ED20(a1, 88612, v164);
        }
        v41 = new Object[4];
        v41[0] = arg4;
        v41[1] = v38;
        v46 = Long.valueOf();
        v41[2] = v46;
        v47 = Long.valueOf();
        v41[3] = v47;
        v51 = InternalUtil.invokeSpread();
        v54 = env;
        if ((NativeSupport.raw(a1, v51, iq.class)) == 0) {
            // goto LABEL_127;
        }
        if (((int)(NativeSupport.raw(88613, v732))) == 0) {
            v167 = Object.lookup();
            return null;
            v169 = new Class[3];
            v169[0] = MethodHandles.Lookup.class;
            v169[1] = String.class;
            v169[2] = MethodType.class;
            v175 = MethodType.methodType();
            return null;
            v167.findStatic();
            v183 = new Class[3];
            v186 = env;
            NativeSupport.raw(a1, v183, 0, Object.class);
            v183[1] = Long.TYPE;
            v183[2] = Long.TYPE;
            v195 = MethodType.methodType();
            v197 = new Object[3];
            v197[0] = v167;
            v197[1] = "\u00c8";
            v197[2] = v195;
            v732 = InternalUtil.invokeMethodHandle();
            v732 = InternalUtil.spreadOf();
            v203 = NewGlobalRef(v732);
            v732 = sub_46EF4360ED20(a1, 88613, v203);
        }
        v56 = new Object[3];
        v56[0] = v51;
        v61 = Long.valueOf();
        v56[1] = v61;
        v62 = Long.valueOf();
        v56[2] = v62;
        v207 = InternalUtil.invokeSpread();
        v209 = v207.intValue();
        if (((int)(NativeSupport.raw(88614, v732))) == 0) {
            v292 = Object.lookup();
            v294 = new Class[3];
            v297 = env;
            NativeSupport.raw(a1, v294, 0, MethodHandles.Lookup.class);
            v294[1] = String.class;
            v294[2] = MethodType.class;
            v303 = MethodType.methodType();
            v735 = v292.findStatic();
            v309 = new Class[3];
            v312 = env;
            NativeSupport.raw(a1, v309, 0, Object.class);
            v309[1] = Long.TYPE;
            v309[2] = Long.TYPE;
            v321 = MethodType.methodType();
            v323 = new Object[3];
            v323[0] = v292;
            v323[1] = "\u00c8";
            v323[2] = v321;
            v732 = InternalUtil.invokeMethodHandle();
            v732 = InternalUtil.spreadOf();
            v327 = NewGlobalRef(v732);
            v732 = sub_46EF4360ED20(a1, 88614, v327);
        }
        v211 = new Object[3];
        v211[0] = v51;
        v216 = Long.valueOf();
        v211[1] = v216;
        v217 = Long.valueOf();
        v211[2] = v217;
        v221 = InternalUtil.invokeSpread();
        v223 = v221.intValue();
        v735 = arg1 - v209;
        v224 = arg3 - v223;
        v734 = arg3 - v223;
        if (MethodType.methodType == 0) {
            // goto LABEL_332;
        }
        if (((int)(NativeSupport.raw(88616, v732))) != 0) {
            // goto LABEL_208;
        }
        if (Object.class == 0) {
            // goto LABEL_226;
        }
        if (lookup == 0) {
            // goto LABEL_226;
        }
        v226 = Object.lookup();
        // goto LABEL_226;
        v228 = env;
        if (Class.class == 0) {
            // goto LABEL_257;
        }
        v229 = NativeSupport.raw(a1, 3, Class.class, 0);
        v228 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_257;
        }
        NativeSupport.raw(a1, v229, 0, MethodHandles.Lookup.class);
        v228 = env;
        if (String.class == 0) {
            // goto LABEL_257;
        }
        NativeSupport.raw(a1, v229, 1, String.class);
        v228 = env;
        if (MethodType.class == 0) {
            // goto LABEL_257;
        }
        NativeSupport.raw(a1, v229, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_226;
        }
        v235 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_226;
        }
        // goto LABEL_226;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_226;
        }
        v237 = env;
        if (self.findStatic == 0) {
            v290 = NativeSupport.raw(a1);
            // goto LABEL_258;
        }
        NativeSupport.raw(a1, "a");
        v736 = v226.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_226;
        }
        if (Boolean.class == 0) {
            // goto LABEL_226;
        }
        v242 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_256;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v228 = env;
        if (Class.class == 0) {
            // goto LABEL_257;
        }
        v244 = NativeSupport.raw(a1, 5, Class.class, 0);
        v228 = env;
        if (Object.class == 0) {
            // goto LABEL_257;
        }
        NativeSupport.raw(a1, v244, 0, Object.class);
        if (Integer.class == 0) {
            // label LABEL_226:
            v290 = NativeSupport.exceptionOccurred();
            // goto LABEL_258;
        }
        v242 = env;
        if (Integer.TYPE == 0) {
            // label LABEL_256:
            v290 = NativeSupport.raw(a1);
            // goto LABEL_258;
        }
        v250 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v244[1] = v250;
        v244[2] = Integer.TYPE;
        if (Long.class == 0) {
            // goto LABEL_226;
        }
        v242 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_256;
        }
        v256 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v244[3] = v256;
        v244[4] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_226;
        }
        v259 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_226;
        }
        v228 = env;
        if (Object.class == 0) {
            // goto LABEL_257;
        }
        v261 = NativeSupport.raw(a1, 3, Object.class, 0, v244, v235);
        v261[0] = v226;
        v261[1] = "\u00c8";
        v261[2] = v259;
        if (InternalUtil.class == 0) {
            // goto LABEL_226;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_226;
        }
        v732 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_226;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_226;
        }
        v732 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_226;
        }
        v267 = NewGlobalRef(v732);
        v732 = sub_46EF4360ED20(a1, 88616, v267);
        // label LABEL_208:
        v228 = env;
        v269 = NativeSupport.raw(a1, 5, Object.class, 0);
        v269[0] = arg0;
        if (Integer.class == 0) {
            // goto LABEL_226;
        }
        if (Integer.class == 0) {
            // goto LABEL_226;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_226;
        }
        v275 = Integer.valueOf();
        v269[1] = v275;
        if (NativeSupport.hasException()) {
            // goto LABEL_226;
        }
        v276 = Integer.valueOf();
        v269[2] = v276;
        if (NativeSupport.hasException()) {
            // goto LABEL_226;
        }
        if (Long.class == 0) {
            // goto LABEL_226;
        }
        if (Long.class == 0) {
            // goto LABEL_226;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_226;
        }
        v282 = Long.valueOf();
        v269[3] = v282;
        if (NativeSupport.hasException()) {
            // goto LABEL_226;
        }
        v283 = Long.valueOf();
        v269[4] = v283;
        if (NativeSupport.hasException()) {
            // goto LABEL_226;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_226;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_226;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_226;
        }
        v287 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_226;
        }
        if (Boolean.class == 0) {
            // goto LABEL_226;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_226;
        }
        v289 = v287.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_226;
        }
        if (v289 == 0) {
            if (CJp.class == 0) {
                // goto LABEL_550;
            }
            if (CJp.class == 0) {
                // goto LABEL_550;
            }
            v555 = env;
            NativeSupport.raw(a1, CJp.class, CJp.Y);
            return null;
            // goto LABEL_550;
            // goto LABEL_551;
        }
        if (((int)(NativeSupport.raw(88622, v732))) == 0) {
            v372 = Object.lookup();
            return null;
            v374 = new Class[3];
            v374[0] = MethodHandles.Lookup.class;
            v374[1] = String.class;
            v374[2] = MethodType.class;
            v380 = MethodType.methodType();
            return null;
            v736 = v372.findStatic();
            v389 = new Class[3];
            v389[0] = Object.class;
            v389[1] = Long.TYPE;
            v389[2] = Long.TYPE;
            v398 = MethodType.methodType();
            v400 = new Object[3];
            v400[0] = v372;
            v400[1] = "\u00c8";
            v400[2] = v398;
            v732 = InternalUtil.invokeMethodHandle();
            v732 = InternalUtil.spreadOf();
            v406 = NewGlobalRef(v732);
            v732 = sub_46EF4360ED20(a1, 88622, v406);
        }
        v408 = new Object[3];
        v408[0] = v51;
        v413 = Long.valueOf();
        v408[1] = v413;
        v414 = Long.valueOf();
        v408[2] = v414;
        v418 = InternalUtil.invokeSpread();
        v420 = v418.intValue();
        v224 = arg2 - v420;
        // label LABEL_332:
        v736 = v224;
        if (((int)(NativeSupport.raw(88623, v732))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_492;
            }
            if (lookup == 0) {
                // goto LABEL_492;
            }
            v422 = Object.lookup();
            // goto LABEL_492;
            v424 = env;
            if (Class.class == 0) {
                // goto LABEL_493;
            }
            v425 = NativeSupport.raw(a1, 3, Class.class, 0);
            v424 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_493;
            }
            NativeSupport.raw(a1, v425, 0, MethodHandles.Lookup.class);
            v424 = env;
            if (String.class == 0) {
                // goto LABEL_493;
            }
            NativeSupport.raw(a1, v425, 1, String.class);
            v424 = env;
            if (MethodType.class == 0) {
                // goto LABEL_493;
            }
            NativeSupport.raw(a1, v425, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_492;
            }
            v431 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_492;
            }
            // goto LABEL_492;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_492;
            }
            v433 = env;
            if (self.findStatic == 0) {
                // goto LABEL_495;
            }
            v720 = NativeSupport.raw(a1, "a");
            v733 = v422.findStatic();
            // goto LABEL_492;
            v424 = env;
            if (Class.class == 0) {
                // goto LABEL_493;
            }
            v436 = NativeSupport.raw(a1, 6, Class.class, 0, v720, v431, MethodHandles.Lookup.class);
            v424 = env;
            if (Object.class == 0) {
                // goto LABEL_493;
            }
            NativeSupport.raw(a1, v436, 0, Object.class);
            if (Integer.class == 0) {
                // goto LABEL_492;
            }
            v441 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_494;
            }
            v443 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v436[1] = v443;
            v436[2] = Integer.TYPE;
            v436[3] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_492;
            }
            v441 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_494;
            }
            v451 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v436[4] = v451;
            v436[5] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_492;
            }
            v454 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_492;
            }
            v424 = env;
            if (Object.class == 0) {
                // goto LABEL_493;
            }
            v456 = NativeSupport.raw(a1, 3, Object.class, 0, v436);
            v456[0] = v422;
            v456[1] = "\u00c8";
            v456[2] = v454;
            if (InternalUtil.class == 0) {
                // goto LABEL_492;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_492;
            }
            v732 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_492;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_492;
            }
            v732 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_492;
            }
            v462 = NewGlobalRef(v732);
            v732 = sub_46EF4360ED20(a1, 88623, v462);
        }
        v424 = env;
        if (Object.class == 0) {
            // goto LABEL_493;
        }
        v464 = NativeSupport.raw(a1, 6, Object.class, 0);
        v464[0] = arg0;
        if (Integer.class == 0) {
            // goto LABEL_492;
        }
        if (Integer.class == 0) {
            // goto LABEL_492;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_492;
        }
        v470 = Integer.valueOf();
        v464[1] = v470;
        if (NativeSupport.hasException()) {
            // goto LABEL_492;
        }
        v471 = Integer.valueOf();
        v464[2] = v471;
        if (NativeSupport.hasException()) {
            // goto LABEL_492;
        }
        v472 = Integer.valueOf();
        v464[3] = v472;
        if (NativeSupport.hasException()) {
            // goto LABEL_492;
        }
        if (Long.class == 0) {
            // goto LABEL_492;
        }
        if (Long.class == 0) {
            // goto LABEL_492;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_492;
        }
        v478 = Long.valueOf();
        v464[4] = v478;
        if (NativeSupport.hasException()) {
            // goto LABEL_492;
        }
        v479 = Long.valueOf();
        v464[5] = v479;
        if (NativeSupport.hasException()) {
            // goto LABEL_492;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_492;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_492;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_492;
        }
        v736 = InternalUtil.invokeSpread();
        v484 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_418:
            v531 = NativeSupport.raw(a1);
            // goto LABEL_496;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_492;
        }
        if (((int)(NativeSupport.raw(88625, v732))) != 0) {
            // goto LABEL_408;
        }
        if (Object.class == 0) {
            // goto LABEL_492;
        }
        if (lookup == 0) {
            // goto LABEL_492;
        }
        v487 = Object.lookup();
        // goto LABEL_492;
        v424 = env;
        if (Class.class == 0) {
            // goto LABEL_493;
        }
        v489 = NativeSupport.raw(a1, 3, Class.class, 0);
        v424 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_493;
        }
        NativeSupport.raw(a1, v489, 0, MethodHandles.Lookup.class);
        v424 = env;
        if (String.class == 0) {
            // goto LABEL_493;
        }
        NativeSupport.raw(a1, v489, 1, String.class);
        v424 = env;
        if (MethodType.class == 0) {
            // goto LABEL_493;
        }
        NativeSupport.raw(a1, v489, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_492;
        }
        v496 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_492;
        }
        // goto LABEL_492;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_492;
        }
        v433 = env;
        if (self.findStatic == 0) {
            // goto LABEL_495;
        }
        v722 = NativeSupport.raw(a1, "a");
        v733 = v487.findStatic();
        // goto LABEL_492;
        v424 = env;
        if (Class.class == 0) {
            // goto LABEL_493;
        }
        v501 = NativeSupport.raw(a1, 2, Class.class, 0, v722, v496, MethodHandles.Lookup.class);
        if (Long.class == 0) {
            // goto LABEL_492;
        }
        v441 = env;
        if (Long.TYPE == 0) {
            // label LABEL_494:
            v531 = NativeSupport.raw(a1);
            // goto LABEL_496;
        }
        v506 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v501[0] = v506;
        v501[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_492;
        }
        v509 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_492;
        }
        v424 = env;
        if (Object.class == 0) {
            // goto LABEL_493;
        }
        v511 = NativeSupport.raw(a1, 3, Object.class, 0, v501);
        v511[0] = v487;
        v511[1] = "v";
        v511[2] = v509;
        if (InternalUtil.class == 0) {
            // goto LABEL_492;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_492;
        }
        v732 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_492;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_492;
        }
        v732 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_492;
        }
        v517 = NewGlobalRef(v732);
        v732 = sub_46EF4360ED20(a1, 88625, v517);
        // label LABEL_408:
        v424 = env;
        if (Object.class == 0) {
            // goto LABEL_493;
        }
        v519 = NativeSupport.raw(a1, 2, Object.class, 0, v464);
        if (Long.class == 0) {
            // goto LABEL_492;
        }
        if (Long.class == 0) {
            // goto LABEL_492;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_492;
        }
        v525 = Long.valueOf();
        v519[0] = v525;
        if (NativeSupport.hasException()) {
            // goto LABEL_492;
        }
        v526 = Long.valueOf();
        v519[1] = v526;
        if (NativeSupport.hasException()) {
            // goto LABEL_492;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_492;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_492;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_492;
        }
        v733 = InternalUtil.invokeSpread();
        v484 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_418;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_492;
        }
        if (((int)(NativeSupport.raw(88627, v732))) != 0) {
            // goto LABEL_474;
        }
        if (Object.class == 0) {
            // goto LABEL_492;
        }
        if (lookup == 0) {
            // goto LABEL_492;
        }
        v557 = Object.lookup();
        // goto LABEL_492;
        v424 = env;
        if (Class.class == 0) {
            // goto LABEL_493;
        }
        v559 = NativeSupport.raw(a1, 3, Class.class, 0);
        v424 = env;
        // label LABEL_493:
        v531 = NativeSupport.raw(a1);
        // goto LABEL_496;
        NativeSupport.raw(a1, v559, 2, v562);
        if (methodType == 0) {
            // goto LABEL_492;
        }
        v566 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_492;
        }
        // goto LABEL_492;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_492;
        }
        v433 = env;
        NativeSupport.raw(a1, "a");
        v734 = v557.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_492;
        }
        if (Boolean.class == 0) {
            // goto LABEL_492;
        }
        v441 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_494;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v424 = env;
        if (Class.class == 0) {
            // goto LABEL_493;
        }
        v574 = NativeSupport.raw(a1, 4, Class.class, 0);
        v424 = env;
        if (Object.class == 0) {
            // goto LABEL_493;
        }
        NativeSupport.raw(a1, v574, 0, Object.class);
        v574[1] = Object.class;
        if (Long.class == 0) {
            // goto LABEL_492;
        }
        v441 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_494;
        }
        v581 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v574[2] = v581;
        v574[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_492;
        }
        v584 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_492;
        }
        v424 = env;
        if (Object.class == 0) {
            // goto LABEL_493;
        }
        v586 = NativeSupport.raw(a1, 3, Object.class, 0, v574, v566);
        v586[0] = v557;
        v586[1] = "\u00c8";
        v586[2] = v584;
        if (InternalUtil.class == 0) {
            // goto LABEL_492;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_492;
        }
        v732 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_492;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_492;
        }
        v732 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_492;
        }
        v592 = NewGlobalRef(v732);
        v732 = sub_46EF4360ED20(a1, 88627, v592);
        // label LABEL_474:
        v424 = env;
        if (Object.class == 0) {
            // goto LABEL_493;
        }
        v596 = NativeSupport.raw(a1, 4, Object.class, 0, v519);
        v596[0] = v736;
        v596[1] = v733;
        if (Long.class == 0) {
            // goto LABEL_492;
        }
        if (Long.class == 0) {
            // goto LABEL_492;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_492;
        }
        v602 = Long.valueOf();
        v596[2] = v602;
        if (NativeSupport.hasException()) {
            // goto LABEL_492;
        }
        v603 = Long.valueOf();
        v596[3] = v603;
        if (NativeSupport.hasException()) {
            // goto LABEL_492;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_492;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_492;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_492;
        }
        v607 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_492;
        }
        if (Boolean.class == 0) {
            // goto LABEL_492;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_492;
        }
        v609 = v607.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_492;
        }
        if (v609 != 0) {
            v441 = env;
            NativeSupport.raw(a1, CJp.class, CJp.v);
            return null;
            // goto LABEL_492;
            // goto LABEL_494;
            // label LABEL_492:
            v531 = NativeSupport.exceptionOccurred();
            // goto LABEL_496;
        }
    }

    // native EA: 0x46ef376f1f80  (()[La/CJp;)
    // lift confidence: high
    private static CJp[] T() {
            long v4;

        v4 = new CJp[3];
        if (v4 != 0) {
            v4[0] = CJp.v;
            v4[1] = CJp.G;
            v4[2] = CJp.Y;
        }
            return v4[2] = CJp.Y;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef376f22f0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef376f2300  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef376f2a90  ((JJ)I)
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
        if (CJp.class == 0) {
            // goto LABEL_138;
        }
        if (CJp.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CJp.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= CJp.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (CJp.c[0] != 0) {
            // goto LABEL_7;
        }
        if (CJp.class == 0) {
            // goto LABEL_138;
        }
        if (CJp.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (CJp.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= CJp.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((CJp.b[0] != 0) && ((CJp.b[0] instanceof String) != 0)) {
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
                    v62 = ((-7) + ((v5 >> 35) & 0x7F)) + ((((-7) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = CJp.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (CJp.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = CJp.b[0].toCharArray();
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
                        if (CJp.class == 0) {
                            break;
                        }
                        if (CJp.c == 0) {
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
                        if (CJp.c == 0) {
                            // goto LABEL_135;
                        }
                        CJp.c[(int)v6] = v50;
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

    // native EA: 0x46ef376f3950  (()V)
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
            long v146;
            long v147;
            long v148;
            long v149;
            long v150;
            long v151;
            long v152;
            long v153;
            long v154;
            long v155;
            long v156;
            long v157;
            long v158;
            long v159;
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
            Object[] v220 = new Object[4];
            Object[] v222 = new Object[4];
            Object[] v224 = new Object[5];
            Object[] v227 = new Object[5];
            Object[] v230 = new Object[5];
            Object[] v233 = new Object[5];
            Object[] v236 = new Object[8];
            Object[] v239 = new Object[8];
            Object[] v242 = new Object[4];
            Object[] v243 = new Object[6];
            Object[] v244 = new Object[6];
            Object[] v245 = new Object[6];
            Object[] v246 = new Object[6];
            Object[] v247 = new Object[6];
            Object[] v248 = new Object[6];
            Object[] v249 = new Object[6];
            Object[] v250 = new Object[6];
            Object[] v251 = new Object[11];
            Object[] v253 = new Object[8];
            Object[] v254 = new Object[14];

        if (((int)(NativeSupport.raw(88633, v175))) != 0) {
            if (CJp.b == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            __rdtsc();
            v35 = NativeSupport.newString(&0x62005B00500042);
            v175 = v35.intern();
            v37 = NewGlobalRef(v175);
            v175 = sub_46EF4360ED20(env, 88633, v37);
            if (CJp.b == 0) {
                // goto LABEL_70;
            }
        }
        CJp.b[0] = v175;
        if (((int)(NativeSupport.raw(88634, v174))) != 0) {
        } else {
            __rdtsc();
            v39 = NativeSupport.newString(&0x1100110018002A);
            v174 = v39.intern();
            v41 = NewGlobalRef(v174);
            v174 = sub_46EF4360ED20(env, 88634, v41);
        }
        CJp.b[1] = v174;
        if (((int)(NativeSupport.raw(88635, v173))) != 0) {
        } else {
            __rdtsc();
            v42 = NativeSupport.newString(&0x7C000D0030000F);
            v173 = v42.intern();
            v44 = NewGlobalRef(v173);
            v173 = sub_46EF4360ED20(env, 88635, v44);
        }
        CJp.b[2] = v173;
        if (((int)(NativeSupport.raw(88636, v172))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&0x2F007C0017005D);
            v172 = v45.intern();
            v47 = NewGlobalRef(v172);
            v172 = sub_46EF4360ED20(env, 88636, v47);
        }
        CJp.b[3] = v172;
        if (((int)(NativeSupport.raw(88637, v171))) != 0) {
        } else {
            __rdtsc();
            v48 = NativeSupport.newString(&0x5C002E003F0016);
            v171 = v48.intern();
            v50 = NewGlobalRef(v171);
            v171 = sub_46EF4360ED20(env, 88637, v50);
        }
        CJp.b[4] = v171;
        CJp.b[5] = Integer.TYPE;
        if (((int)(NativeSupport.raw(88638, v170))) != 0) {
            if (CJp.c == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v51 = NativeSupport.newString(stack);
            v170 = v51.intern();
            v53 = NewGlobalRef(v170);
            v170 = sub_46EF4360ED20(env, 88638, v53);
            if (CJp.c == 0) {
                // goto LABEL_70;
            }
        }
        CJp.c[5] = v170;
        if (((int)(NativeSupport.raw(88639, v169))) != 0) {
        } else {
            __rdtsc();
            v54 = NativeSupport.newString(&0x37007E007F0013);
            v169 = v54.intern();
            v56 = NewGlobalRef(v169);
            v169 = sub_46EF4360ED20(env, 88639, v56);
        }
        CJp.b[6] = v169;
        if (((int)(NativeSupport.raw(88640, v168))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v57 = NativeSupport.newString(&0x52006D00260026);
            v168 = v57.intern();
            v59 = NewGlobalRef(v168);
            v168 = sub_46EF4360ED20(env, 88640, v59);
        }
        CJp.b[7] = v168;
        CJp.b[8] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(88641, v167))) != 0) {
            if (CJp.c != 0) {
                // goto LABEL_45;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v167 = v60.intern();
            v62 = NewGlobalRef(v167);
            v167 = sub_46EF4360ED20(env, 88641, v62);
            if (CJp.c != 0) {
                // label LABEL_45:
                CJp.c[8] = v167;
                if (((int)(NativeSupport.raw(88642, v166))) != 0) {
                } else {
                    __rdtsc();
                    v63 = NativeSupport.newString(&0x13003F0036004A);
                    v166 = v63.intern();
                    v65 = NewGlobalRef(v166);
                    v166 = sub_46EF4360ED20(env, 88642, v65);
                }
                CJp.b[9] = v166;
                if (((int)(NativeSupport.raw(88643, v165))) != 0) {
                } else {
                    __rdtsc();
                    v66 = NativeSupport.newString(&0x30004A00230063);
                    v165 = v66.intern();
                    v68 = NewGlobalRef(v165);
                    v165 = sub_46EF4360ED20(env, 88643, v68);
                }
                CJp.b[10] = v165;
                if (((int)(NativeSupport.raw(88644, v164))) != 0) {
                } else {
                    __rdtsc();
                    v69 = NativeSupport.newString(&0x600048005D0053);
                    v164 = v69.intern();
                    v71 = NewGlobalRef(v164);
                    v164 = sub_46EF4360ED20(env, 88644, v71);
                }
                CJp.b[11] = v164;
                if (((int)(NativeSupport.raw(88645, v163))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v72 = NativeSupport.newString(stack);
                    v163 = v72.intern();
                    v74 = NewGlobalRef(v163);
                    v163 = sub_46EF4360ED20(env, 88645, v74);
                }
                CJp.b[12] = v163;
                if (((int)(NativeSupport.raw(88646, v162))) != 0) {
                } else {
                    __rdtsc();
                    v75 = NativeSupport.newString(&0x720027003F006E);
                    v162 = v75.intern();
                    v77 = NewGlobalRef(v162);
                    v162 = sub_46EF4360ED20(env, 88646, v77);
                }
                CJp.b[13] = v162;
                if (((int)(NativeSupport.raw(88647, v161))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v78 = NativeSupport.newString(stack);
                    v161 = v78.intern();
                    v80 = NewGlobalRef(v161);
                    v161 = sub_46EF4360ED20(env, 88647, v80);
                }
                CJp.b[14] = v161;
                if (((int)(NativeSupport.raw(88648, v160))) != 0) {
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
                    v160 = v81.intern();
                    v83 = NewGlobalRef(v160);
                    v160 = sub_46EF4360ED20(env, 88648, v83);
                }
                CJp.b[15] = v160;
                if (((int)(NativeSupport.raw(88649, v159))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v85 = NativeSupport.newString(stack);
                    v159 = v85.intern();
                    v87 = NewGlobalRef(v159);
                    v159 = sub_46EF4360ED20(env, 88649, v87);
                }
                CJp.b[16] = v159;
                if (((int)(NativeSupport.raw(88650, v158))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v89 = NativeSupport.newString(stack);
                    v158 = v89.intern();
                    v91 = NewGlobalRef(v158);
                    v158 = sub_46EF4360ED20(env, 88650, v91);
                }
                CJp.b[17] = v158;
                if (((int)(NativeSupport.raw(88651, v157))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v93 = NativeSupport.newString(stack);
                    v157 = v93.intern();
                    v95 = NewGlobalRef(v157);
                    v157 = sub_46EF4360ED20(env, 88651, v95);
                }
                CJp.b[18] = v157;
                if (((int)(NativeSupport.raw(88652, v156))) != 0) {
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
                    v97 = NativeSupport.newString(stack);
                    v156 = v97.intern();
                    v99 = NewGlobalRef(v156);
                    v156 = sub_46EF4360ED20(env, 88652, v99);
                }
                CJp.b[19] = v156;
                if (((int)(NativeSupport.raw(88653, v155))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v101 = NativeSupport.newString(stack);
                    v155 = v101.intern();
                    v103 = NewGlobalRef(v155);
                    v155 = sub_46EF4360ED20(env, 88653, v103);
                }
                CJp.b[20] = v155;
                if (((int)(NativeSupport.raw(88654, v154))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v105 = NativeSupport.newString(stack);
                    v154 = v105.intern();
                    v107 = NewGlobalRef(v154);
                    v154 = sub_46EF4360ED20(env, 88654, v107);
                }
                CJp.b[21] = v154;
                if (((int)(NativeSupport.raw(88655, v153))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(stack);
                    v153 = v109.intern();
                    v111 = NewGlobalRef(v153);
                    v153 = sub_46EF4360ED20(env, 88655, v111);
                }
                CJp.b[22] = v153;
                if (((int)(NativeSupport.raw(88656, v152))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v113 = NativeSupport.newString(stack);
                    v152 = v113.intern();
                    v115 = NewGlobalRef(v152);
                    v152 = sub_46EF4360ED20(env, 88656, v115);
                }
                CJp.b[23] = v152;
                if (((int)(NativeSupport.raw(88658, v151))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v117 = NativeSupport.newString(stack);
                    v151 = v117.intern();
                    v119 = NewGlobalRef(v151);
                    v151 = sub_46EF4360ED20(env, 88658, v119);
                }
                CJp.b[24] = v151;
                if (((int)(NativeSupport.raw(88659, v150))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v121 = NativeSupport.newString(stack);
                    v150 = v121.intern();
                    v123 = NewGlobalRef(v150);
                    v150 = sub_46EF4360ED20(env, 88659, v123);
                }
                CJp.b[25] = v150;
                if (((int)(NativeSupport.raw(88661, v149))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v125 = NativeSupport.newString(stack);
                    v149 = v125.intern();
                    v127 = NewGlobalRef(v149);
                    v149 = sub_46EF4360ED20(env, 88661, v127);
                }
                CJp.b[26] = v149;
                if (((int)(NativeSupport.raw(88662, v148))) != 0) {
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
                    v129 = NativeSupport.newString(stack);
                    v148 = v129.intern();
                    v131 = NewGlobalRef(v148);
                    v148 = sub_46EF4360ED20(env, 88662, v131);
                }
                CJp.b[27] = v148;
                if (((int)(NativeSupport.raw(88663, v147))) != 0) {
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
                    v133 = NativeSupport.newString(stack);
                    v147 = v133.intern();
                    v135 = NewGlobalRef(v147);
                    v147 = sub_46EF4360ED20(env, 88663, v135);
                }
                CJp.b[28] = v147;
                if (((int)(NativeSupport.raw(88664, v146))) != 0) {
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
                    v137 = NativeSupport.newString(stack);
                    v146 = v137.intern();
                    v139 = NewGlobalRef(v146);
                    v146 = sub_46EF4360ED20(env, 88664, v139);
                }
                CJp.b[29] = v146;
                if (((int)(NativeSupport.raw(88665, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v141 = NativeSupport.newString(stack);
                    v145 = v141.intern();
                    v143 = NewGlobalRef(v145);
                    v145 = sub_46EF4360ED20(env, 88665, v143);
                }
                CJp.b[30] = v145;
                return;
            }
        }
        // label LABEL_70:
    }

    // native EA: 0x46ef376f6cc0  ((JJ)Ljava/lang/Class;)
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

        v53 = CJp.a(arg0);
        v54 = v53;
        if (CJp.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= CJp.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((CJp.b[0] == 0) || (v15 = CJp.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((CJp.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (CJp.class == 0) {
            // goto LABEL_41;
        }
        if (CJp.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (CJp.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, CJp.class, CJp.c);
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
        if (CJp.class == 0) {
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
        if (CJp.class == 0) {
            // goto LABEL_41;
        }
        if (CJp.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, CJp.class, CJp.b);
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

    // native EA: 0x46ef376f74a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef376f7920  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (CJp.class == 0) {
            // goto LABEL_4;
        }
        if (CJp.a == 0) {
            // goto LABEL_4;
        }
        v30 = CJp.a(arg0);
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
                if (CJp.class == 0) {
                    // goto LABEL_4;
                }
                if (CJp.b == 0) {
                    // goto LABEL_4;
                }
                v30 = CJp.b(v30);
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

    // native EA: 0x46ef376f7d00  ((JJ)Ljava/lang/reflect/Field;)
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

        if (CJp.class == 0) {
            // goto LABEL_4;
        }
        if (CJp.a == 0) {
            // goto LABEL_4;
        }
        v150 = CJp.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CJp.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (CJp.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= CJp.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (CJp.b[0] != 0) {
            v16 = CJp.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (CJp.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (CJp.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < CJp.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (CJp.c[0] != 0) {
                        v150 = CJp.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (CJp.c[0] != 0) {
                            v150 = CJp.c[0].substring(v151);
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
                            if (CJp.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CJp.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = CJp.b(v150);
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
                            if (CJp.c[0] != 0) {
                                v150 = CJp.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (CJp.c[0] != 0) {
                                    v150 = CJp.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (CJp.c[0] != 0) {
                                        v150 = CJp.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = CJp.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (CJp.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = CJp.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (CJp.b == 0) {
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
                                                if (CJp.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                CJp.b[(int)v151] = v124;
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
                                                        if (CJp.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (CJp.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = CJp.b(v150);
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
                                            if (CJp.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CJp.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(88657, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 88657, v94);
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
                                                if (((int)(NativeSupport.raw(88660, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 88660, v148);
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
                                            if (CJp.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = CJp.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = CJp.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (CJp.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (CJp.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = CJp.b(&0x39304B55DBF49);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = CJp.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (CJp.class == 0) {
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
        v108 = CJp.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (CJp.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = CJp.b[0].getKey();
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

    // native EA: 0x46ef376f9d10  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef376fa490  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (CJp.class == 0) {
            // goto LABEL_4;
        }
        if (CJp.a == 0) {
            // goto LABEL_4;
        }
        v37 = CJp.a(arg0);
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
                if (CJp.class == 0) {
                    // goto LABEL_4;
                }
                if (CJp.b == 0) {
                    // goto LABEL_4;
                }
                v37 = CJp.b(v37);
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

    // native EA: 0x46ef376fa8f0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (CJp.class == 0) {
            // goto LABEL_4;
        }
        if (CJp.a == 0) {
            // goto LABEL_4;
        }
        v315 = CJp.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CJp.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (CJp.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= CJp.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((CJp.b[0] == 0) || (v16 = CJp.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = CJp.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (CJp.b[0] != 0) {
                v315 = CJp.b[0].getKey();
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
        if (CJp.class == 0) {
            // goto LABEL_4;
        }
        if (CJp.b == 0) {
            // goto LABEL_4;
        }
        v315 = CJp.b(v315);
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
                if (CJp.class == 0) {
                    // goto LABEL_4;
                }
                if (CJp.b == 0) {
                    // goto LABEL_4;
                }
                v315 = CJp.b(v315);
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
        if (CJp.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (CJp.a == 0) {
                // goto LABEL_4;
            }
            v315 = CJp.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (((int)(NativeSupport.raw(88666, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 88666, v105);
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
                v315 = CJp.b(&0x39304B55DBF49);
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
                            if (CJp.class == 0) {
                                // goto LABEL_4;
                            }
                            if (CJp.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = CJp.b(v315);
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
                        if (CJp.b == 0) {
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
                        if (CJp.b == 0) {
                            // goto LABEL_289;
                        }
                        CJp.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(88667, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 88667, v172);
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
                        if (((int)(NativeSupport.raw(88668, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 88668, v197);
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
                        if (CJp.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CJp.b[0].getName();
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
                        if (CJp.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = CJp.b[0].getName();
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
                                if (((int)(NativeSupport.raw(88670, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 88670, v223);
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
                        if (CJp.class == 0) {
                            // goto LABEL_4;
                        }
                        if (CJp.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = CJp.b(&0x39304B55DBF49);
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
            if (CJp.class == 0) {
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

    // native EA: 0x46ef376fde10  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((((int)(v138 - 248)) >= 2) && (((int)v138) != 122)) && (((int)v138) != 118)) {
            if (CJp.class == 0) {
                // goto LABEL_19;
            }
            if (CJp.class == 0) {
                // goto LABEL_19;
            }
            v15 = env;
            if (CJp.d == 0) {
                // goto LABEL_45;
            }
            v138 = NativeSupport.raw(a1, CJp.class, CJp.d, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_19:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_20;
            }
            v45 = env;
            if (CJp.b == 0) {
                // label LABEL_219:
                v46 = NativeSupport.raw(a1);
                // label LABEL_220:
                v27 = env;
                if ((NativeSupport.raw(a1, v46, Exception.class)) != 0) {
                    // goto LABEL_24;
                }
                // goto LABEL_224;
                // goto LABEL_223;
            }
            v138 = NativeSupport.raw(a1, CJp.class, CJp.b);
            if (NativeSupport.hasException()) {
                // label LABEL_48:
                v46 = NativeSupport.exceptionOccurred();
                // goto LABEL_220;
            }
            v66 = env;
            if (CJp.a == 0) {
                // goto LABEL_106;
            }
            v139 = NativeSupport.raw(a1, CJp.class, CJp.a, arg4);
            if (NativeSupport.hasException()) {
                // goto LABEL_48;
            }
            if (v138 == 0) {
                // goto LABEL_216;
            }
            if ((((int)v139) >= v138.length) || (((int)v139) < 0)) {
                // goto LABEL_217;
            }
            v138 = v138[v139];
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_48;
            }
            v70 = v138 instanceof AbstractMap.SimpleImmutableEntry;
            if (v70 != 0) {
                if (AbstractMap.SimpleImmutableEntry.class == 0) {
                    // goto LABEL_48;
                }
                if (self.getValue == 0) {
                    // goto LABEL_48;
                }
                if (v138 == 0) {
                    // goto LABEL_216;
                }
                v138 = v138.getValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_48;
                }
                if (Class.class == 0) {
                    // goto LABEL_48;
                }
                if ((v138 instanceof Class) != 0) {
                    if (Method.class == 0) {
                        // goto LABEL_48;
                    }
                    if (self.getName == 0) {
                        // goto LABEL_48;
                    }
                    if (v138 != 0) {
                        v138 = v138.getName();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_48;
                        }
                        if (self.getReturnType == 0) {
                            // goto LABEL_48;
                        }
                        if (v138 != 0) {
                            v138 = v138.getReturnType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_48;
                            }
                            if (self.getParameterTypes == 0) {
                                // goto LABEL_48;
                            }
                            if (v138 != 0) {
                                v139 = v138.getParameterTypes();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_48;
                                }
                                if (MethodType.class == 0) {
                                    // goto LABEL_48;
                                }
                                if (MethodType.class == 0) {
                                    // goto LABEL_48;
                                }
                                v66 = env;
                                v138 = NativeSupport.raw(a1, MethodType.class, MethodType.methodType, v138);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_48;
                                }
                                if (v138 == 87) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_48;
                                    }
                                } else {
                                    if (v138 == 200) {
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
                                v138 = arg0.findSpecial(v138);
                                // goto LABEL_176;
                                // goto LABEL_48;
                                // goto LABEL_216;
                                // label LABEL_106:
                                v46 = NativeSupport.raw(a1);
                                // goto LABEL_220;
                            }
                        }
                    }
                    // label LABEL_216:
                    // label LABEL_217:
                    v45 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_48;
                    // goto LABEL_219;
                }
        }
            // goto LABEL_217;
        }
        if (CJp.class == 0) {
            // goto LABEL_19;
        }
        if (CJp.class == 0) {
            // goto LABEL_19;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, CJp.class, CJp.c, arg4);
        v19 = env;
        if (CJp.b == 0) {
            // label LABEL_197:
            v20 = NativeSupport.raw(a1);
            // label LABEL_198:
            v27 = env;
            if ((NativeSupport.raw(a1, v20, Exception.class)) != 0) {
                // goto LABEL_23;
            }
            // label LABEL_224:
            v105 = env;
            // label LABEL_225:
            NativeSupport.raw(a1, v20);
            return null;
            // goto LABEL_223;
        }
        v138 = NativeSupport.raw(a1, CJp.class, CJp.b);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v20 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v49 = env;
        if (CJp.a == 0) {
            v20 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v139 = NativeSupport.raw(a1, CJp.class, CJp.a, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_14;
        }
        if (v138 == 0) {
            // goto LABEL_194;
        }
        if ((((int)v139) >= v138.length) || (((int)v139) < 0)) {
            // goto LABEL_195;
        }
        v138 = v138[v139];
        if (AbstractMap.SimpleImmutableEntry.class == 0) {
            // goto LABEL_14;
        }
        v53 = v138 instanceof AbstractMap.SimpleImmutableEntry;
        if (v53 != 0) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_14;
            }
            if (self.getValue == 0) {
                // goto LABEL_14;
            }
            if (v138 == 0) {
                // label LABEL_194:
                // label LABEL_195:
                v19 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_14;
                // goto LABEL_197;
            }
            v138 = v138.getValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_14;
            }
            if (Class.class == 0) {
                // goto LABEL_14;
            }
            if ((v138 instanceof Class) != 0) {
                if (Field.class == 0) {
                    // goto LABEL_14;
                }
                if (self.getName == 0) {
                    // goto LABEL_14;
                }
                if (v138 != 0) {
                    v138 = v138.getName();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_14;
                    }
                    if (self.getType == 0) {
                        // goto LABEL_14;
                    }
                    if (v138 != 0) {
                        v138 = v138.getType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_14;
                        }
                        switch (v138) {
                            case 118:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 248:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 249:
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
                        v138 = arg0.findStaticSetter(v138);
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
                            v139 = arg3.parameterCount();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_203;
                            }
                            v139 = v139 - 2;
                            v140 = 2;
                            if (Class.class == 0) {
                                // goto LABEL_203;
                            }
                            v119 = new Class[(int)v140];
                            if (v119 == 0) {
                                // goto LABEL_203;
                            }
                            v142 = 0;
                            if (Long.class == 0) {
                                // goto LABEL_203;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_203;
                            }
                            v123 = env;
                            v143 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v119[(int)v142] = v143;
                            v142 = 1;
                            v119[(int)v142] = Long.TYPE;
                            v129 = env;
                            v138 = NativeSupport.raw(a1, Object.class, dropArguments, v138);
                            return null;
                            // goto LABEL_203;
                            v133 = NativeSupport.raw(a1);
                            // label LABEL_204:
                            v27 = env;
                            if ((NativeSupport.raw(a1, v133, Exception.class)) != 0) {
                                // goto LABEL_24;
                            }
                            // goto LABEL_224;
                            // label LABEL_223:
                            NativeSupport.raw(a1);
                            // goto LABEL_224;
                            // label LABEL_203:
                            v133 = NativeSupport.exceptionOccurred();
                            // goto LABEL_204;
                        } else {
                            v123 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_203;
                        }
                        v133 = NativeSupport.raw(a1);
                        // goto LABEL_204;
                    }
                }
                // goto LABEL_194;
            }
        }
        // goto LABEL_195;
        // goto LABEL_19;
        // label LABEL_45:
        v24 = NativeSupport.raw(a1);
        // label LABEL_20:
        v27 = env;
        if (Exception.class == 0) {
            // goto LABEL_223;
        }
        if ((NativeSupport.raw(a1, v24, Exception.class)) == 0) {
            // goto LABEL_224;
        }
        // label LABEL_23:
        // label LABEL_24:
        v34 = new StringBuilder();
        if (v34 == 0) {
            return null;
        }
        if (v34 == 0) {
            // goto LABEL_156;
        }
        super.<init>();
        v139 = sub_46EF4360F4C0(a1, v24);
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.getName();
        if (v34 == 0) {
            // goto LABEL_156;
        }
        v138 = v34.append(v139);
        if (((int)(NativeSupport.raw(88672, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 88672, v92);
        }
        if (v138 == 0) {
            // goto LABEL_156;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(88673, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 88673, v110);
                }
                // goto LABEL_129;
            }
        }
        if (v93 == 0) {
            // goto LABEL_156;
        }
        v139 = v93.toString();
        // label LABEL_129:
        if (v138 == 0) {
            // goto LABEL_156;
        }
        v138 = v138.append(v139);
        if (((int)(NativeSupport.raw(88675, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 88675, v113);
        }
        if (v138 == 0) {
            // goto LABEL_156;
        }
        v138 = v138.append(v95);
        if (v24 == 0) {
            // goto LABEL_156;
        }
        v139 = v24.toString();
        if (v138 == 0) {
            // goto LABEL_156;
        }
        v138 = v138.append(v139);
        v101 = new RuntimeException();
        if (v101 == 0) {
            return null;
        }
        if (v34 == 0) {
            // goto LABEL_156;
        }
        v140 = v34.toString();
        if (v101 != 0) {
            super.<init>(v140);
            v105 = env;
            // goto LABEL_225;
        }
        // goto LABEL_156;
    }

    // native EA: 0x46ef376ffc20  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = CJp.a(arg0);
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

    // native EA: 0x46ef377002d0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_61:
            return null;
        }
        super.<init>(arg2);
        if (CJp.class == 0) {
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
        if (CJp.class == 0) {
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
        if (((int)(NativeSupport.raw(88674, v93))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v58 = NativeSupport.newString(&0x4A0043002F0061);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 88674, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(88676, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 88676, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(88677, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 88677, v79);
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
            super.<init>(v86, CJp.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef37701490  (()V)
    // lift confidence: low
    private static void _c3f1558abebb322126f08c9dacda51fc() {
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
            int v69;
            int v72;
            int v74;
            long v75;
            long v78;
            long v79;
            long v81;
            int v98;
            int v100;
            long v102;
            long v104;
            long v106;
            long v114;
            long v118;
            long v131;
            long v132;
            long v133;
            long v134;
            long v141;
            long v142;
            long v143;
            long v144;
            int v164;
            Object[] v165 = new Object[2];
            Object[] v167 = new Object[6];
            Object[] v169 = new Object[13];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v131 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v131 == 0) {
            // goto LABEL_153;
        }
        v131 = v131.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Bg == 0) {
            // goto LABEL_4;
        }
        v131 = odd.Bg(v131);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CJp.class == 0) {
            // goto LABEL_4;
        }
        if (CJp.a == 0) {
            // goto LABEL_4;
        }
        CJp.a = v131;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v14 = CJp.a ^ 0x7EE95D6E62F;
        v131 = (int)(((CJp.a ^ 0x7EE95D6E62F) >> 32) >>> 32);
        v131 = 31;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v131 = new Object[(int)v131];
        if (v131 == 0) {
            // goto LABEL_4;
        }
        if (CJp.b == 0) {
            // goto LABEL_4;
        }
        CJp.b = v131;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v131 = 31;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v131 = new String[(int)v131];
        if (v131 == 0) {
            // goto LABEL_4;
        }
        if (CJp.c == 0) {
            // goto LABEL_4;
        }
        CJp.c = v131;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (CJp.a == 0) {
            // goto LABEL_4;
        }
        CJp.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(88679, v144))) != 0) {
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
            v144 = v41.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v43 = NewGlobalRef(v144);
            v23 = sub_46EF4360ED20(env, 88679, v43);
        }
        v131 = Cipher.getInstance(v23);
        v132 = (int)(((int)(v131 >>> 32)) >>> 32);
        v132 = 2;
        if (((int)(NativeSupport.raw(88680, v143))) != 0) {
        } else {
            __rdtsc();
            v44 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v143 = v44.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v46 = NewGlobalRef(v143);
            v28 = sub_46EF4360ED20(env, 88680, v46);
        }
        v133.m256i_i64[0] = v28;
        v133.m256i_i64[0] = SecretKeyFactory.getInstance(v133);
        v133.m256i_i32[2] = 8;
        v32 = new byte[8];
        v133.m256i_i64[1] = v32;
        if (v32 != 0) {
            v133.m256i_i64[2] = v32;
            v133.m256i_i32[6] = 0;
            v34 = HIBYTE(CJp.a);
            v134 = (int)(((int)(v34 >>> 32)) >>> 32);
            v134 = (byte)v34;
            if ((v133.m256i_i32[6] >= v32.length) || (v133.m256i_i32[6] < 0)) {
                // label LABEL_156:
                // label LABEL_154:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v32, v133.m256i_u32[6], 1, v134);
            while (1) {
                v133.m256i_i64[2] = v133.m256i_i64[1];
                v133.m256i_i32[6] = 1;
                v134 = (int)((byte)(((long)(v14 << 8)) >> 56));
                if (v133.m256i_i64[1] == 0) {
                    break;
                }
                v50 = v133.m256i_i64[1].length;
                if ((v133.m256i_i32[6] >= v50) || (v133.m256i_i32[6] < 0)) {
                    // goto LABEL_156;
                }
                NativeSupport.setByteArrayRegion(v133.m256i_i64[1], v133.m256i_u32[6], 1, v134);
                if (0 < 0xFF) {
                    v47 = 0 + 1;
                } else {
                    v164 = *v133.m256i_i8;
                    *v133.m256i_i8 = v164;
                }
                v133.m256i_i32[4] = ++v38;
                v133.m256i_i32[6] = 8;
                if (8 == 64) {
                    v133.m256i_i64[2] = new DESKeySpec();
                    if (v133.m256i_i64[2] != 0) {
                        *(v133.m256i_u64[2]) = *(v133.m256i_u64[1]);
                        v133.m256i_i64[1] = v133.m256i_i64[3];
                        v133.m256i_i64[2] = v133.m256i_i64[3];
                        v133.m256i_i64[3] = v133.m256i_i64[2];
                        if (v133.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v133.m256i_u64[3]);
                        if (v133.m256i_i64[0] == 0) {
                            break;
                        }
                        v133.m256i_i64[0] = v133.m256i_i64[0].generateSecret(v133.m256i_u64[1]);
                        v57 = new IvParameterSpec();
                        v133.m256i_i64[1] = v57;
                        if (v57 != 0) {
                            v133.m256i_i64[2] = v57;
                            v133.m256i_i32[6] = 8;
                            v133.m256i_i64[3] = new byte[8];
                            if (v133.m256i_i64[3] != 0) {
                                if (v133.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v133.m256i_u64[3]);
                                if (v131 == 0) {
                                    break;
                                }
                                v131.init(v132);
                                v131 = 3;
                                v64 = new String[(int)v131];
                                if (v64 != 0) {
                                    v131 = 0;
                                    if (((int)(NativeSupport.raw(88682, v142))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v102 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v142 = v102.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v104 = NewGlobalRef(v142);
                                        v66 = sub_46EF4360ED20(env, 88682, v104);
                                    }
                                    v131 = sub_46EF4360F510(env, v66);
                                    while (1) {
                                        v74 = (-1) + 1;
                                        v132 = v74;
                                        v75 = (int)(((int)(v132 >>> 32)) >>> 32);
                                        v133.m256i_i32[2] = 8;
                                        v75 = 8 + v74;
                                        v133.m256i_i64[0] = v75;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.substring == 0) {
                                            break;
                                        }
                                        if (v66 == 0) {
                                            // goto LABEL_153;
                                        }
                                        v131 = v66.substring(v132);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v132 = -1;
                                        if (((int)(NativeSupport.raw(88683, v141))) != 0) {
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
                                            v141 = v79.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v81 = NewGlobalRef(v141);
                                            v78 = sub_46EF4360ED20(env, 88683, v81);
                                        }
                                        v133.m256i_i64[0] = v78;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.getBytes == 0) {
                                            break;
                                        }
                                        if (v131 == 0) {
                                            // goto LABEL_153;
                                        }
                                        v132 = v131.getBytes(v133);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v133.m256i_i64[0] = v132;
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v131 == 0) {
                                            // goto LABEL_153;
                                        }
                                        v132 = v131.doFinal(v133);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (CJp.class == 0) {
                                            break;
                                        }
                                        if (CJp.a == 0) {
                                            break;
                                        }
                                        v132 = CJp.a(v132);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.intern == 0) {
                                            break;
                                        }
                                        if (v132 == 0) {
                                            // goto LABEL_153;
                                        }
                                        v132 = v132.intern();
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (0 < 0xFF) {
                                            v98 = 0 + 1;
        }
                                        v133.m256i_i32[0] = 0;
                                        v133.m256i_i64[0] = v132;
                                        if (v64 == 0) {
                                            // goto LABEL_153;
                                        }
                                        v64[0] = v132;
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v131 = 8 + v74;
                                        v100 = 8 + v74;
                                        v132 = __PAIR64__((int)(v131 >>> 32), v131);
                                        if ((8 + v74) >= v131) {
                                            v106 = new CJp();
                                            if (v106 != 0) {
                                                v133.m256i_i64[0] = v64;
                                                v133.m256i_i32[2] = 2;
                                                if ((v133.m256i_i32[2] >= v64.length) || (v133.m256i_i32[2] < 0)) {
                                                    // goto LABEL_156;
                                                }
                                                v133.m256i_i64[0] = v64[0];
                                                v133.m256i_i32[2] = 0;
                                                if (v106 == 0) {
                                                    // goto LABEL_153;
                                                }
                                                super.<init>(v133);
                                                CJp.v = v106;
                                                v114 = new CJp();
                                                if (v114 != 0) {
                                                    v133.m256i_i64[0] = v64;
                                                    v133.m256i_i32[2] = 0;
                                                    if ((v133.m256i_i32[2] >= v64.length) || (v133.m256i_i32[2] < 0)) {
                                                        // goto LABEL_156;
                                                    }
                                                    v133.m256i_i64[0] = v64[0];
                                                    v133.m256i_i32[2] = 1;
                                                    if (v114 == 0) {
                                                        // goto LABEL_153;
                                                    }
                                                    super.<init>(v133);
                                                    CJp.G = v114;
                                                    v118 = new CJp();
                                                    if (v118 != 0) {
                                                        v133.m256i_i64[0] = v64;
                                                        v133.m256i_i32[2] = 1;
                                                        if ((v133.m256i_i32[2] >= v64.length) || (v133.m256i_i32[2] < 0)) {
                                                            // goto LABEL_156;
                                                        }
                                                        v133.m256i_i64[0] = v64[0];
                                                        v133.m256i_i32[2] = 2;
                                                        if (v118 == 0) {
                                                            // goto LABEL_153;
                                                        }
                                                        super.<init>(v133);
                                                        CJp.Y = v118;
                                                        v131 = CJp.T();
                                                        CJp.y = v131;
                                                    }
                                                }
                                            }
                                            // goto LABEL_4;
                                        }
                                        v132 = v100;
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.charAt == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (v66 == 0) {
                                            // goto LABEL_153;
                                        }
                                        v131 = v66.charAt(v132);
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (0 == 255) {
                                        } else {
                                            v69 = 0 + 1;
                                        }
                                        v72 = 0 + 1;
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_153:
            // goto LABEL_154;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
