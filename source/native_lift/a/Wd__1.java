package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Wd
public class Wd {

    private static Map b; // Ljava/util/Map;
    private static long a; // J
    private static long c; // J
    private static Object[] d; // [Ljava/lang/Object;
    private static String[] e; // [Ljava/lang/String;

    public Wd() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef41e96640  ((La/Yr;)V)
    // lift confidence: high
    public void P(Yr arg0) {
        if (Wd.b != 0) {
            Wd.b.clear();
        }
    }

    // native EA: 0x46ef41e967c0  ((La/Y5;)V)
    // lift confidence: low
    public void T(Y5 arg0) {
            long v6;
            long v8;
            long v13;
            long v14;
            long v18;
            long v21;
            long v22;
            long v24;
            long v28;
            long v29;
            long v33;
            long v35;
            long v36;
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
            long v78;
            long v79;
            long v83;
            float v85;
            long v100;
            long v110;
            long v124;
            long v129;
            long v131;
            long v133;
            long v141;
            long v147;
            long v159;
            long v163;
            long v169;
            long v171;
            long v176;
            long v177;
            long v181;
            long v185;
            long v188;
            long v190;
            long v197;
            long v202;
            long v208;
            long v211;
            long v213;
            long v219;
            long v221;
            long v222;
            long v223;
            long v225;
            long v226;
            long v229;
            long v230;
            long v236;
            long v237;
            long v241;
            long v243;
            long v244;
            long v246;
            long v247;
            long v253;
            long v257;
            long v264;
            long v265;
            long v269;
            long v271;
            long v277;
            long v279;
            long v286;
            long v288;
            long v293;
            long v294;
            long v299;
            long v301;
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
            long v353;
            long v354;
            long v356;
            long v358;
            long v365;
            long v370;
            long v373;
            long v381;
            long v383;
            long v389;
            long v392;
            long v394;
            long v400;
            long v404;
            long v407;
            long v412;
            long v415;
            long v418;
            long v420;
            long v426;
            long v428;
            long v431;
            long v437;
            long v441;
            long v443;
            long v450;
            long v458;
            long v465;
            long v468;
            long v470;
            long v474;
            long v478;
            long v479;
            long v482;
            long v484;
            long v491;
            long v497;
            long v503;
            long v506;
            long v508;
            long v514;
            long v523;
            long v525;
            long v530;
            long v540;
            long v541;
            long v542;
            long v543;
            long v546;
            long v547;
            long v548;

        v6 = Wd.a ^ 0x3672DB725BFC;
        if (((int)(NativeSupport.raw(60409, v540))) == 0) {
            v188 = Object.lookup();
            return;
            v190 = new Class[3];
            v190[0] = MethodHandles.Lookup.class;
            v190[1] = String.class;
            v190[2] = MethodType.class;
            v197 = MethodType.methodType();
            v541 = v188.findStatic();
            return;
            v202 = new Class[2];
            v208 = GetStaticObjectField(Long.class);
            v202[0] = v208;
            v202[1] = Long.TYPE;
            v211 = MethodType.methodType();
            v213 = new Object[3];
            v213[0] = v188;
            v213[1] = "M";
            v213[2] = v211;
            v540 = InternalUtil.invokeMethodHandle();
            v540 = InternalUtil.spreadOf();
            v219 = NewGlobalRef(v540);
            v540 = sub_46EF4360ED20(a1, 60409, v219);
        }
        v8 = new Object[2];
        v13 = Long.valueOf();
        v8[0] = v13;
        v14 = Long.valueOf();
        v8[1] = v14;
        v18 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(60410, v540))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_182;
            }
            if (lookup == 0) {
                // goto LABEL_182;
            }
            v221 = Object.lookup();
            // goto LABEL_182;
            v246 = env;
            if (Class.class == 0) {
                // goto LABEL_232;
            }
            v247 = NativeSupport.raw(a1, 3, Class.class, 0);
            v246 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_232;
            }
            NativeSupport.raw(a1, v247, 0, MethodHandles.Lookup.class);
            v246 = env;
            if (String.class == 0) {
                // goto LABEL_232;
            }
            NativeSupport.raw(a1, v247, 1, String.class);
            v246 = env;
            if (MethodType.class == 0) {
                // goto LABEL_232;
            }
            NativeSupport.raw(a1, v247, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_182;
            }
            v253 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_182;
            }
            if (Wd.class == 0) {
                // goto LABEL_182;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_182;
            }
            v257 = env;
            if (self.findStatic == 0) {
                v222 = NativeSupport.raw(a1);
                // goto LABEL_183;
            }
            v523 = NativeSupport.raw(a1, "a");
            v546 = v221.findStatic();
            // goto LABEL_182;
            v246 = env;
            if (Class.class == 0) {
                // goto LABEL_232;
            }
            v547 = NativeSupport.raw(a1, 2, Class.class, 0, v523, v253);
            if (Long.class == 0) {
                // goto LABEL_182;
            }
            v264 = env;
            if (Long.TYPE == 0) {
                v222 = NativeSupport.raw(a1);
                // goto LABEL_183;
            }
            v265 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v547[0] = v265;
            v547[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_182;
            }
            v269 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_182;
            }
            v246 = env;
            if (Object.class == 0) {
                // label LABEL_232:
                v222 = NativeSupport.raw(a1);
                // goto LABEL_183;
            }
            v271 = NativeSupport.raw(a1, 3, Object.class, 0, v547);
            v271[0] = v221;
            v271[1] = "\u00ca";
            v271[2] = v269;
            if (InternalUtil.class == 0) {
                // goto LABEL_182;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_182;
            }
            v540 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_182;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_182;
            }
            v540 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_182;
            }
            v277 = NewGlobalRef(v540);
            v540 = sub_46EF4360ED20(a1, 60410, v277);
        }
        v21 = env;
        if (Object.class == 0) {
            v226 = NativeSupport.raw(a1);
            // goto LABEL_188;
        }
        v22 = NativeSupport.raw(a1, 2, Object.class, 0, v8);
        // label LABEL_186:
        v226 = NativeSupport.exceptionOccurred();
        // label LABEL_188:
        v225 = env;
        if (Pl.class == 0) {
            // goto LABEL_268;
        }
        if ((NativeSupport.raw(a1, v226, Pl.class)) == 0) {
            // goto LABEL_269;
        }
        // label LABEL_190:
        if (((int)(NativeSupport.raw(60415, v540))) != 0) {
            // goto LABEL_191;
        }
        if (Object.class == 0) {
            // goto LABEL_207;
        }
        if (lookup == 0) {
            // goto LABEL_207;
        }
        v243 = Object.lookup();
        // goto LABEL_207;
        v229 = env;
        if (Class.class == 0) {
            // goto LABEL_252;
        }
        v279 = NativeSupport.raw(a1, 3, Class.class, 0);
        v229 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_252;
        }
        NativeSupport.raw(a1, v279, 0, MethodHandles.Lookup.class);
        v229 = env;
        if (String.class == 0) {
            // goto LABEL_252;
        }
        NativeSupport.raw(a1, v279, 1, String.class);
        v229 = env;
        if (MethodType.class == 0) {
            // goto LABEL_252;
        }
        NativeSupport.raw(a1, v279, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_207;
        }
        v286 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_207;
        }
        // goto LABEL_207;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_207;
        }
        v288 = env;
        if (self.findStatic == 0) {
            v244 = NativeSupport.raw(a1);
            // goto LABEL_253;
        }
        v525 = NativeSupport.raw(a1, "a");
        v243.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_207;
        }
        if (Pl.class == 0) {
            v223 = NativeSupport.exceptionOccurred();
            // goto LABEL_269;
        }
        v293 = env;
        v294 = NativeSupport.raw(a1, 3, Class.class, 0, v525, v286);
        v293 = env;
        NativeSupport.raw(a1, v294, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_251;
        }
        v299 = env;
        if (Long.TYPE == 0) {
            v305 = NativeSupport.raw(a1);
            // goto LABEL_379;
        }
        v301 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v294[1] = v301;
        v294[2] = Long.TYPE;
        // label LABEL_251:
        // label LABEL_379:
        if ((v305 instanceof Pl) == 0) {
            Throw(v305);
            return;
        }
        // goto LABEL_256;
        v293 = env;
        v431 = NativeSupport.raw(a1, 3, Object.class, 0, v294);
        v431[0] = v243;
        v431[1] = "M";
        v431[2] = v304;
        v540 = InternalUtil.invokeMethodHandle();
        v540 = InternalUtil.spreadOf();
        v437 = NewGlobalRef(v540);
        v540 = sub_46EF4360ED20(a1, 60415, v437);
        // label LABEL_191:
        v229 = env;
        v230 = NativeSupport.raw(a1, 3, Object.class, 0);
        v230[0] = v305;
        if (Long.class == 0) {
            // goto LABEL_207;
        }
        if (Long.class == 0) {
            // goto LABEL_207;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_207;
        }
        v236 = Long.valueOf();
        v230[1] = v236;
        if (NativeSupport.hasException()) {
            // goto LABEL_207;
        }
        v237 = Long.valueOf();
        v230[2] = v237;
        if (NativeSupport.hasException()) {
            // goto LABEL_207;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_207;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_207;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_207;
        }
        v241 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_207;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_207;
        }
        if (v241 != 0) {
            Throw();
            // label LABEL_207:
            v244 = NativeSupport.exceptionOccurred();
            // goto LABEL_253;
        }
        v392 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_207;
        v244 = NativeSupport.raw(a1);
        // label LABEL_253:
        v225 = env;
        if ((NativeSupport.raw(a1, v244, Pl.class)) != 0) {
            // goto LABEL_255;
        }
        // label LABEL_269:
        Throw(v244);
        return;
        // label LABEL_268:
        NativeSupport.raw(a1);
        // goto LABEL_269;
        // label LABEL_252:
        v244 = NativeSupport.raw(a1);
        // goto LABEL_253;
        // goto LABEL_251;
        v305 = NativeSupport.raw(a1);
        // goto LABEL_379;
        v28 = v24.method();
        v22[0] = v28;
        v29 = InternalUtil.class.method();
        v22[1] = v29;
        v33 = InternalUtil.invokeSpread();
        if (v18 == 0) {
            // label LABEL_51:
            if (((int)(NativeSupport.raw(60420, v540))) == 0) {
                v356 = Object.lookup();
                return;
                v358 = new Class[3];
                v358[0] = MethodHandles.Lookup.class;
                v358[1] = String.class;
                v358[2] = MethodType.class;
                v365 = MethodType.methodType();
                return;
                v356.findStatic();
                return;
                v370 = new Class[3];
                v373 = env;
                NativeSupport.raw(a1, v370, 0, Object.class);
                v370[1] = Long.TYPE;
                v370[2] = Long.TYPE;
                v381 = MethodType.methodType();
                v383 = new Object[3];
                v383[0] = v356;
                v383[1] = "P";
                v383[2] = v381;
                v540 = InternalUtil.invokeMethodHandle();
                v540 = InternalUtil.spreadOf();
                v389 = NewGlobalRef(v540);
                v540 = sub_46EF4360ED20(a1, 60420, v389);
            }
            v61 = new Object[3];
            v61[0] = v33;
            v66 = Long.valueOf();
            v61[1] = v66;
            v67 = Long.valueOf();
            v61[2] = v67;
            v71 = InternalUtil.invokeSpread();
            if (((int)(NativeSupport.raw(60421, v540))) == 0) {
                v441 = Object.lookup();
                return;
                v443 = new Class[3];
                v443[0] = MethodHandles.Lookup.class;
                v443[1] = String.class;
                v443[2] = MethodType.class;
                v450 = MethodType.methodType();
                return;
                v441.findStatic();
                v458 = new Class[3];
                v458[0] = Object.class;
                v465 = GetStaticObjectField(Long.class);
                v458[1] = v465;
                v458[2] = Long.TYPE;
                v468 = MethodType.methodType();
                v470 = new Object[3];
                v470[0] = v441;
                v470[1] = "M";
                v470[2] = v468;
                v540 = InternalUtil.invokeMethodHandle();
                v540 = InternalUtil.spreadOf();
                v474 = NewGlobalRef(v540);
                v540 = sub_46EF4360ED20(a1, 60421, v474);
            }
            v73 = new Object[3];
            v73[0] = v71;
            v78 = Long.valueOf();
            v73[1] = v78;
            v79 = Long.valueOf();
            v73[2] = v79;
            v83 = InternalUtil.invokeSpread();
            v542 = v83.intValue();
            v543 = 0x40000000;
            v85 = ((float)((int)v542)) + ((float)((int)v542));
            v542 = v85;
            v542 = System.currentTimeMillis();
            if (Wd.b != 0) {
                v542 = Wd.b.values();
                v543 = Wd.a ^ 0x320507316B23;
                if (((int)(NativeSupport.raw(60429, v540))) == 0) {
                    v547 = Object.lookup();
                    v100 = new Class[1];
                    v100[0] = Object.class;
                    v546 = MethodType.methodType();
                    v110 = new Class[4];
                    v110[0] = Long.TYPE;
                    v110[1] = Long.TYPE;
                    v110[2] = Float.TYPE;
                    v110[3] = Long.class;
                    v124 = MethodType.methodType();
                    v548 = MethodHandleNatives.linkMethodHandleConstant();
                    v129 = new Class[1];
                    v129[0] = Long.class;
                    v131 = MethodType.methodType();
                    return;
                    v133 = new Class[6];
                    v133[0] = MethodHandles.Lookup.class;
                    v133[1] = String.class;
                    v133[2] = MethodType.class;
                    v133[3] = MethodType.class;
                    v133[4] = MethodHandle.class;
                    v133[5] = MethodType.class;
                    v141 = MethodType.methodType();
                    return;
                    v547.findStatic();
                    return;
                    v147 = new Class[3];
                    v147[0] = Long.TYPE;
                    v147[1] = Long.TYPE;
                    v147[2] = Float.TYPE;
                    v159 = MethodType.methodType();
                    v163 = new Object[6];
                    v163[0] = v547;
                    v163[1] = "test";
                    v163[2] = v159;
                    v163[3] = v546;
                    v163[4] = v548;
                    v163[5] = v131;
                    v540 = InternalUtil.invokeMethodHandle();
                    v540 = InternalUtil.spreadOf();
                    v169 = NewGlobalRef(v540);
                    v540 = sub_46EF4360ED20(a1, 60429, v169);
                }
                v171 = new Object[3];
                v176 = Long.valueOf();
                v171[0] = v176;
                v177 = Long.valueOf();
                v171[1] = v177;
                v181 = Float.valueOf();
                v171[2] = v181;
                v185 = InternalUtil.invokeSpread();
                if (v542 != 0) {
                    v542 = v542.removeIf(v185);
                    return;
                }
            }
            // goto LABEL_332;
        }
        if (((int)(NativeSupport.raw(60412, v540))) != 0) {
            // label LABEL_29:
            v35 = env;
            v36 = NativeSupport.raw(a1, 3, Object.class, 0, v22);
            v36[0] = v542;
            v42 = Long.valueOf();
            v36[1] = v42;
            v43 = Long.valueOf();
            v36[2] = v43;
            v47 = InternalUtil.invokeSpread();
            if (v47 != 0) {
                if (((int)(NativeSupport.raw(60419, v540))) == 0) {
                    v482 = Object.lookup();
                    return;
                    v484 = new Class[3];
                    v484[0] = MethodHandles.Lookup.class;
                    v484[1] = String.class;
                    v484[2] = MethodType.class;
                    v491 = MethodType.methodType();
                    v541 = v482.findStatic();
                    return;
                    v497 = new Class[2];
                    v503 = GetStaticObjectField(Long.class);
                    v497[0] = v503;
                    v497[1] = Long.TYPE;
                    v506 = MethodType.methodType();
                    v508 = new Object[3];
                    v508[0] = v482;
                    v508[1] = "\u00ca";
                    v508[2] = v506;
                    v540 = InternalUtil.invokeMethodHandle();
                    v540 = InternalUtil.spreadOf();
                    v514 = NewGlobalRef(v540);
                    v540 = sub_46EF4360ED20(a1, 60419, v514);
                }
                v49 = new Object[2];
                v54 = Long.valueOf();
                v49[0] = v54;
                v55 = Long.valueOf();
                v49[1] = v55;
                v59 = InternalUtil.invokeSpread();
                // goto LABEL_51;
            }
            if (Wd.class == 0) {
                // goto LABEL_415;
            }
            if (Wd.class == 0) {
                // goto LABEL_415;
            }
            v478 = env;
            v542 = NativeSupport.raw(a1, Wd.class, Wd.b);
            if (NativeSupport.hasException()) {
                // goto LABEL_415;
            }
            if (Map.class == 0) {
                // goto LABEL_415;
            }
            if (self.clear == 0) {
                // goto LABEL_415;
            }
            if (v542 != 0) {
                v542.clear();
                return;
                // goto LABEL_415;
            }
            v478 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_415:
            v479 = NativeSupport.exceptionOccurred();
            // goto LABEL_416;
            v479 = NativeSupport.raw(a1);
            // label LABEL_416:
            v225 = env;
            if ((NativeSupport.raw(a1, v479, Pl.class)) == 0) {
                // goto LABEL_269;
            }
            // goto LABEL_255;
            // goto LABEL_268;
            // goto LABEL_302;
            // goto LABEL_363;
        }
        // label LABEL_302:
        v354 = NativeSupport.exceptionOccurred();
        // goto LABEL_364;
        v35 = env;
        v394 = NativeSupport.raw(a1, 3, Class.class, 0);
        v35 = env;
        NativeSupport.raw(a1, v394, 0, MethodHandles.Lookup.class);
        v35 = env;
        NativeSupport.raw(a1, v394, 1, String.class);
        v35 = env;
        NativeSupport.raw(a1, v394, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_302;
        }
        v400 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_302;
        }
        if (Wd.class == 0) {
            // goto LABEL_302;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_302;
        }
        v404 = env;
        if (self.findStatic != 0) {
            v530 = NativeSupport.raw(a1, "a");
            v546 = v353.findStatic();
            // goto LABEL_302;
            v35 = env;
            if (Class.class == 0) {
                // goto LABEL_363;
            }
            v407 = NativeSupport.raw(a1, 3, Class.class, 0, v530, v400);
            v35 = env;
            if (Object.class == 0) {
                // goto LABEL_363;
            }
            NativeSupport.raw(a1, v407, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_302;
            }
            v412 = env;
            v415 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v407[1] = v415;
            v407[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_302;
            }
            v418 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_302;
            }
            v35 = env;
            v420 = NativeSupport.raw(a1, 3, Object.class, 0, v407);
            v420[0] = v353;
            v420[1] = "P";
            v420[2] = v418;
            v540 = InternalUtil.invokeMethodHandle();
            v540 = InternalUtil.spreadOf();
            v426 = NewGlobalRef(v540);
            v540 = sub_46EF4360ED20(a1, 60412, v426);
            // goto LABEL_29;
            // goto LABEL_302;
            // goto LABEL_363;
            v354 = NativeSupport.raw(a1);
        } else {
            v354 = NativeSupport.raw(a1);
        }
        // label LABEL_364:
        v428 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_269;
        }
        if ((NativeSupport.raw(a1, v354, Pl.class)) == 0) {
            if ((v354 instanceof Pl) == 0) {
                // goto LABEL_269;
            }
            // label LABEL_255:
            // label LABEL_256:
            if (((int)(NativeSupport.raw(60417, v540))) == 0) {
                v320 = Object.lookup();
                return;
                v322 = new Class[3];
                v322[0] = MethodHandles.Lookup.class;
                v322[1] = String.class;
                v322[2] = MethodType.class;
                v329 = MethodType.methodType();
                return;
                v320.findStatic();
                return;
                v334 = new Class[3];
                v334[0] = Object.class;
                v334[1] = Long.TYPE;
                v334[2] = Long.TYPE;
                v343 = MethodType.methodType();
                v345 = new Object[3];
                v345[0] = v320;
                v345[1] = "M";
                v345[2] = v343;
                v540 = InternalUtil.invokeMethodHandle();
                v540 = InternalUtil.spreadOf();
                v351 = NewGlobalRef(v540);
                v540 = sub_46EF4360ED20(a1, 60417, v351);
            }
            v308 = new Object[3];
            v308[0] = v354;
            v313 = Long.valueOf();
            v308[1] = v313;
            v314 = Long.valueOf();
            v308[2] = v314;
            v318 = InternalUtil.invokeSpread();
            if (v318 != 0) {
                Throw();
                return;
            }
            // label LABEL_332:
            return;
        }
        // goto LABEL_190;
        // label LABEL_363:
        v354 = NativeSupport.raw(a1);
        // goto LABEL_364;
        // goto LABEL_182;
        // goto LABEL_186;
        // label LABEL_182:
        v222 = NativeSupport.exceptionOccurred();
        // label LABEL_183:
        v225 = env;
        if (Pl.class == 0) {
            // goto LABEL_268;
        }
        if ((NativeSupport.raw(a1, v222, Pl.class)) == 0) {
            // goto LABEL_269;
        }
        // goto LABEL_190;
    }

    // native EA: 0x46ef41e9c550  ((La/Yt;)V)
    // lift confidence: low
    public void W(Yt arg0) {
            long v8;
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
            long v38;
            long v44;
            long v45;
            long v49;
            long v51;
            long v57;
            long v58;
            long v62;
            long v67;
            long v69;
            long v71;
            long v72;
            long v79;
            long v81;
            long v85;
            long v91;
            long v94;
            long v96;
            long v102;
            long v104;
            long v110;
            long v111;
            long v115;
            long v118;
            long v120;
            long v127;
            long v132;
            long v138;
            long v141;
            long v143;
            long v149;
            long v151;
            long v152;
            long v154;
            long v161;
            long v165;
            long v168;
            long v172;
            long v175;
            long v178;
            long v180;
            long v186;
            long v189;
            long v191;
            long v192;
            long v198;
            long v199;
            long v203;
            long v205;
            long v206;
            long v208;
            long v210;
            long v217;
            long v223;
            long v224;
            long v229;
            long v231;
            long v234;
            long v235;
            long v237;
            long v238;
            long v240;
            long v244;
            long v249;
            long v250;
            long v254;
            long v255;
            long v258;
            long v260;
            long v267;
            long v272;
            long v281;
            long v283;
            long v289;
            long v292;
            long v299;
            long v301;
            long v305;
            long v310;
            long v311;
            long v315;
            long v317;
            long v323;
            long v325;
            long v331;
            long v335;
            long v337;
            long v344;
            long v352;
            long v359;
            long v362;
            long v364;
            long v370;
            long v372;
            long v378;
            long v380;
            long v381;
            long v384;
            long v388;
            long v392;
            long v393;

        v8 = Wd.a ^ 0x5F9F7C81C8C1;
        if (((int)(NativeSupport.raw(60411, v392))) == 0) {
            v118 = Object.lookup();
            return;
            v120 = new Class[3];
            v120[0] = MethodHandles.Lookup.class;
            v120[1] = String.class;
            v120[2] = MethodType.class;
            v127 = MethodType.methodType();
            v393 = v118.findStatic();
            return;
            v132 = new Class[2];
            v138 = GetStaticObjectField(Long.class);
            v132[0] = v138;
            v132[1] = Long.TYPE;
            v141 = MethodType.methodType();
            v143 = new Object[3];
            v143[0] = v118;
            v143[1] = "M";
            v143[2] = v141;
            v392 = InternalUtil.invokeMethodHandle();
            v392 = InternalUtil.spreadOf();
            v149 = NewGlobalRef(v392);
            v392 = sub_46EF4360ED20(a1, 60411, v149);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(60413, v392))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_133;
            }
            if (lookup == 0) {
                // goto LABEL_133;
            }
            v151 = Object.lookup();
            // goto LABEL_133;
            v23 = env;
            if (Class.class == 0) {
                // goto LABEL_158;
            }
            v154 = NativeSupport.raw(a1, 3, Class.class, 0);
            v23 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_158;
            }
            NativeSupport.raw(a1, v154, 0, MethodHandles.Lookup.class);
            v23 = env;
            if (String.class == 0) {
                // goto LABEL_158;
            }
            NativeSupport.raw(a1, v154, 1, String.class);
            v23 = env;
            if (MethodType.class == 0) {
                // goto LABEL_158;
            }
            NativeSupport.raw(a1, v154, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_133;
            }
            v161 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_133;
            }
            if (Wd.class == 0) {
                // goto LABEL_133;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_133;
            }
            v165 = env;
            if (self.findStatic == 0) {
                v152 = NativeSupport.raw(a1);
                // goto LABEL_159;
            }
            v380 = NativeSupport.raw(a1, "a");
            v393 = v151.findStatic();
            // goto LABEL_133;
            v23 = env;
            if (Class.class == 0) {
                // goto LABEL_158;
            }
            v168 = NativeSupport.raw(a1, 2, Class.class, 0, v380, v161);
            if (Long.class == 0) {
                // goto LABEL_133;
            }
            v172 = env;
            if (Long.TYPE == 0) {
                v152 = NativeSupport.raw(a1);
                // goto LABEL_159;
            }
            v175 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v168[0] = v175;
            v168[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_133;
            }
            v178 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_133;
            }
            v23 = env;
            if (Object.class == 0) {
                // goto LABEL_158;
            }
            v180 = NativeSupport.raw(a1, 3, Object.class, 0, v168);
            v180[0] = v151;
            v180[1] = "M";
            v180[2] = v178;
            // label LABEL_133:
            v152 = NativeSupport.exceptionOccurred();
            // label LABEL_159:
            v189 = env;
            if (Pl.class == 0) {
                // goto LABEL_227;
            }
            if ((NativeSupport.raw(a1, v152, Pl.class)) == 0) {
                // goto LABEL_228;
            }
            // goto LABEL_161;
            v186 = NewGlobalRef(v392);
            v392 = sub_46EF4360ED20(a1, 60413, v186);
        }
        v23 = env;
        v24 = NativeSupport.raw(a1, 2, Object.class, 0, v10);
        v30 = Long.valueOf();
        v24[0] = v30;
        v31 = Long.valueOf();
        v24[1] = v31;
        v35 = InternalUtil.invokeSpread();
        if (v20 == 0) {
            return;
        }
        if (((int)(NativeSupport.raw(60414, v392))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_207;
            }
            if (lookup == 0) {
                // goto LABEL_207;
            }
            v237 = Object.lookup();
            // goto LABEL_207;
            v37 = env;
            if (Class.class == 0) {
                // goto LABEL_329;
            }
            v292 = NativeSupport.raw(a1, 3, Class.class, 0);
            v37 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_329;
            }
            NativeSupport.raw(a1, v292, 0, MethodHandles.Lookup.class);
            v37 = env;
            if (String.class == 0) {
                // goto LABEL_329;
            }
            NativeSupport.raw(a1, v292, 1, String.class);
            v37 = env;
            if (MethodType.class == 0) {
                // goto LABEL_329;
            }
            NativeSupport.raw(a1, v292, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_207;
            }
            v299 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_207;
            }
            // goto LABEL_207;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_207;
            }
            v301 = env;
            if (self.findStatic == 0) {
                // goto LABEL_336;
            }
            v384 = NativeSupport.raw(a1, "a");
            v237.findStatic();
            // goto LABEL_207;
            v37 = env;
            if (Class.class == 0) {
                // goto LABEL_329;
            }
            v305 = NativeSupport.raw(a1, 3, Class.class, 0, v384, v299);
            v37 = env;
            if (Object.class == 0) {
                // goto LABEL_329;
            }
            NativeSupport.raw(a1, v305, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_207;
            }
            v310 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_337;
            }
            v311 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v305[1] = v311;
            v305[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_207;
            }
            v315 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_207;
            }
            v37 = env;
            if (Object.class == 0) {
                // goto LABEL_329;
            }
            v317 = NativeSupport.raw(a1, 3, Object.class, 0, v305);
            v317[0] = v237;
            v317[1] = "P";
            v317[2] = v315;
            if (InternalUtil.class == 0) {
                // goto LABEL_207;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_207;
            }
            v392 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_207;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_207;
            }
            v392 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_207;
            }
            v323 = NewGlobalRef(v392);
            v392 = sub_46EF4360ED20(a1, 60414, v323);
        }
        v37 = env;
        if (Object.class == 0) {
            // goto LABEL_329;
        }
        v38 = NativeSupport.raw(a1, 3, Object.class, 0, v24);
        v38[0] = v35;
        if (Long.class == 0) {
            // goto LABEL_207;
        }
        if (Long.class == 0) {
            // goto LABEL_207;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_207;
        }
        v44 = Long.valueOf();
        v38[1] = v44;
        if (NativeSupport.hasException()) {
            // goto LABEL_207;
        }
        v45 = Long.valueOf();
        v38[2] = v45;
        if (NativeSupport.hasException()) {
            // goto LABEL_207;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_207;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_207;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_207;
        }
        v49 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_207;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_207;
        }
        if (((int)(NativeSupport.raw(60416, v392))) != 0) {
            // goto LABEL_41;
        }
        if (Object.class == 0) {
            // goto LABEL_207;
        }
        if (lookup == 0) {
            // goto LABEL_207;
        }
        v335 = Object.lookup();
        // goto LABEL_207;
        v37 = env;
        if (Class.class == 0) {
            // goto LABEL_329;
        }
        v337 = NativeSupport.raw(a1, 3, Class.class, 0);
        v37 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_329;
        }
        NativeSupport.raw(a1, v337, 0, MethodHandles.Lookup.class);
        v37 = env;
        if (String.class == 0) {
            // goto LABEL_329;
        }
        NativeSupport.raw(a1, v337, 1, String.class);
        v37 = env;
        if (MethodType.class == 0) {
            // goto LABEL_329;
        }
        NativeSupport.raw(a1, v337, 2, MethodType.class);
        // label LABEL_207:
        v238 = NativeSupport.exceptionOccurred();
        // label LABEL_330:
        v372 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_335;
        }
        if ((NativeSupport.raw(a1, v238, Pl.class)) == 0) {
            if ((v238 instanceof Pl) != 0) {
                // goto LABEL_181;
            }
            // goto LABEL_228;
        }
        // label LABEL_161:
        if (((int)(NativeSupport.raw(60418, v392))) != 0) {
            // goto LABEL_162;
        }
        if (Object.class == 0) {
            // goto LABEL_211;
        }
        if (lookup == 0) {
            // goto LABEL_211;
        }
        v205 = Object.lookup();
        // goto LABEL_178;
        v71 = env;
        if (Class.class == 0) {
            // goto LABEL_202;
        }
        v210 = NativeSupport.raw(a1, 3, Class.class, 0);
        v71 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_202;
        }
        NativeSupport.raw(a1, v210, 0, MethodHandles.Lookup.class);
        v71 = env;
        if (String.class == 0) {
            // goto LABEL_202;
        }
        NativeSupport.raw(a1, v210, 1, String.class);
        v71 = env;
        if (MethodType.class == 0) {
            // goto LABEL_202;
        }
        NativeSupport.raw(a1, v210, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_178;
        }
        v217 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_178;
        }
        // goto LABEL_178;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_178;
        }
        v81 = env;
        if (self.findStatic == 0) {
            // goto LABEL_208;
        }
        v381 = NativeSupport.raw(a1, "a");
        v205.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_178;
        }
        v223 = env;
        v224 = NativeSupport.raw(a1, 3, Class.class, 0, v381, v217);
        v223 = env;
        NativeSupport.raw(a1, v224, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_201;
        }
        v229 = env;
        if (Long.TYPE == 0) {
            v235 = NativeSupport.raw(a1);
            // goto LABEL_297;
        }
        v231 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v224[1] = v231;
        v224[2] = Long.TYPE;
        // label LABEL_201:
        // label LABEL_297:
        if ((v235 instanceof Pl) == 0) {
            v255 = env;
            // goto LABEL_229;
        }
        // goto LABEL_215;
        v223 = env;
        v325 = NativeSupport.raw(a1, 3, Object.class, 0, v224);
        v325[0] = v205;
        v325[1] = "M";
        v325[2] = v234;
        v392 = InternalUtil.invokeMethodHandle();
        v392 = InternalUtil.spreadOf();
        v331 = NewGlobalRef(v392);
        v392 = sub_46EF4360ED20(a1, 60418, v331);
        // label LABEL_162:
        v191 = env;
        if (Object.class == 0) {
            v208 = NativeSupport.raw(a1);
            // goto LABEL_212;
        }
        v192 = NativeSupport.raw(a1, 3, Object.class, 0);
        v192[0] = v235;
        v198 = Long.valueOf();
        v192[1] = v198;
        v199 = Long.valueOf();
        v192[2] = v199;
        v203 = InternalUtil.invokeSpread();
        if (v203 != 0) {
            Throw();
        } else {
            v240 = env;
            if (NullPointerException.class == 0) {
                v208 = NativeSupport.raw(a1);
                // label LABEL_212:
                v189 = env;
                if ((NativeSupport.raw(a1, v208, Pl.class)) != 0) {
                    // goto LABEL_215;
                }
                // goto LABEL_228;
                // goto LABEL_227;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        // label LABEL_211:
        v208 = NativeSupport.exceptionOccurred();
        // goto LABEL_212;
        // goto LABEL_201;
        v235 = NativeSupport.raw(a1);
        // goto LABEL_297;
        NativeSupport.exceptionOccurred();
        // label LABEL_335:
        // goto LABEL_228;
        v301 = env;
        NativeSupport.raw(a1, "a");
        v335.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_207;
        }
        if (Boolean.class == 0) {
            // goto LABEL_207;
        }
        v310 = env;
        v393 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v37 = env;
        if (Class.class == 0) {
            // goto LABEL_329;
        }
        v352 = NativeSupport.raw(a1, 3, Class.class, 0);
        v37 = env;
        if (Object.class == 0) {
            // goto LABEL_329;
        }
        NativeSupport.raw(a1, v352, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_207;
        }
        v310 = env;
        v359 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v352[1] = v359;
        v352[2] = Long.TYPE;
        v362 = MethodType.class.method();
        v37 = env;
        if (Object.class == 0) {
            // goto LABEL_329;
        }
        v364 = NativeSupport.raw(a1, 3, Object.class, 0, v352, v344);
        v364[0] = v335;
        v364[1] = "P";
        v364[2] = v362;
        v392 = InternalUtil.invokeMethodHandle();
        v392 = InternalUtil.spreadOf();
        v370 = NewGlobalRef(v392);
        v392 = sub_46EF4360ED20(a1, 60416, v370);
        // label LABEL_41:
        v37 = env;
        v51 = NativeSupport.raw(a1, 3, Object.class, 0, v38);
        v51[0] = v208;
        v57 = Long.valueOf();
        v51[1] = v57;
        v58 = Long.valueOf();
        v51[2] = v58;
        v62 = InternalUtil.invokeSpread();
        v388 = (int)(v62.booleanValue());
        if (((int)v388) == 0) {
            return;
        }
        if (Wd.class == 0) {
            // goto LABEL_178;
        }
        if (Wd.class == 0) {
            // goto LABEL_178;
        }
        v67 = env;
        if (Wd.b == 0) {
            // goto LABEL_340;
        }
        v388 = NativeSupport.raw(a1, Wd.class, Wd.b);
        if (NativeSupport.hasException()) {
            // label LABEL_178:
            v206 = NativeSupport.exceptionOccurred();
            // goto LABEL_179;
        }
        if (((int)(NativeSupport.raw(60422, v392))) != 0) {
            // label LABEL_88:
            v71 = env;
            v104 = NativeSupport.raw(a1, 3, Object.class, 0);
            v104[0] = arg0;
            if (Long.class == 0) {
                // goto LABEL_178;
            }
            if (Long.class == 0) {
                // goto LABEL_178;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_178;
            }
            v110 = Long.valueOf();
            v104[1] = v110;
            if (NativeSupport.hasException()) {
                // goto LABEL_178;
            }
            v111 = Long.valueOf();
            v104[2] = v111;
            if (NativeSupport.hasException()) {
                // goto LABEL_178;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_178;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_178;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_178;
            }
            v115 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_178;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_178;
            }
            if (Map.class == 0) {
                // goto LABEL_178;
            }
            if (self.remove == 0) {
                // goto LABEL_178;
            }
            if (v388 != 0) {
                v388 = v388.remove(v115);
                return;
                // goto LABEL_178;
            }
            v67 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_178;
            // goto LABEL_340;
            // label LABEL_202:
            v206 = NativeSupport.raw(a1);
            // goto LABEL_179;
        }
        if (Object.class == 0) {
            // goto LABEL_178;
        }
        if (lookup == 0) {
            // goto LABEL_178;
        }
        v69 = Object.lookup();
        // goto LABEL_178;
        v71 = env;
        if (Class.class == 0) {
            // goto LABEL_202;
        }
        v72 = NativeSupport.raw(a1, 3, Class.class, 0);
        v71 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_202;
        }
        NativeSupport.raw(a1, v72, 0, MethodHandles.Lookup.class);
        v71 = env;
        if (String.class == 0) {
            // goto LABEL_202;
        }
        NativeSupport.raw(a1, v72, 1, String.class);
        v71 = env;
        if (MethodType.class == 0) {
            // goto LABEL_202;
        }
        NativeSupport.raw(a1, v72, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_178;
        }
        v79 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_178;
        }
        // goto LABEL_178;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_178;
        }
        v81 = env;
        v378 = NativeSupport.raw(a1, "a");
        v393 = v69.findStatic();
        // goto LABEL_178;
        v71 = env;
        if (Class.class == 0) {
            // goto LABEL_202;
        }
        v85 = NativeSupport.raw(a1, 3, Class.class, 0, v378, v79);
        v71 = env;
        if (Object.class == 0) {
            // goto LABEL_202;
        }
        NativeSupport.raw(a1, v85, 0, Object.class);
        v67 = env;
        v91 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v85[1] = v91;
        v85[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_178;
        }
        v94 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_178;
        }
        v71 = env;
        if (Object.class == 0) {
            // goto LABEL_202;
        }
        v96 = NativeSupport.raw(a1, 3, Object.class, 0, v85);
        v96[0] = v69;
        v96[1] = "P";
        v96[2] = v94;
        if (InternalUtil.class == 0) {
            // goto LABEL_178;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_178;
        }
        v392 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_178;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_178;
        }
        v392 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_178;
        }
        v102 = NewGlobalRef(v392);
        v392 = sub_46EF4360ED20(a1, 60422, v102);
        // goto LABEL_88;
        // label LABEL_340:
        v206 = NativeSupport.raw(a1);
        // label LABEL_179:
        v189 = env;
        if ((NativeSupport.raw(a1, v206, Pl.class)) != 0) {
            // label LABEL_181:
            // label LABEL_215:
            if (((int)(NativeSupport.raw(60423, v392))) == 0) {
                v258 = Object.lookup();
                return;
                v260 = new Class[3];
                v260[0] = MethodHandles.Lookup.class;
                v260[1] = String.class;
                v260[2] = MethodType.class;
                v267 = MethodType.methodType();
                return;
                v258.findStatic();
                return;
                v272 = new Class[3];
                v272[0] = Object.class;
                v272[1] = Long.TYPE;
                v272[2] = Long.TYPE;
                v281 = MethodType.methodType();
                v283 = new Object[3];
                v283[0] = v258;
                v283[1] = "M";
                v283[2] = v281;
                v392 = InternalUtil.invokeMethodHandle();
                v392 = InternalUtil.spreadOf();
                v289 = NewGlobalRef(v392);
                v392 = sub_46EF4360ED20(a1, 60423, v289);
            }
            v244 = new Object[3];
            v244[0] = v206;
            v249 = Long.valueOf();
            v244[1] = v249;
            v250 = Long.valueOf();
            v244[2] = v250;
            v254 = InternalUtil.invokeSpread();
            if (v254 == 0) {
                return;
            }
            v255 = env;
            // label LABEL_229:
            NativeSupport.raw(a1);
            return;
        }
        // label LABEL_228:
        v255 = env;
        // goto LABEL_229;
        // label LABEL_227:
        NativeSupport.raw(a1);
        // goto LABEL_228;
        // goto LABEL_178;
        // label LABEL_208:
        v206 = NativeSupport.raw(a1);
        // goto LABEL_179;
        // goto LABEL_207;
        // label LABEL_329:
        v238 = NativeSupport.raw(a1);
        // goto LABEL_330;
        // goto LABEL_207;
        // label LABEL_337:
        v238 = NativeSupport.raw(a1);
        // goto LABEL_330;
        // label LABEL_336:
        v238 = NativeSupport.raw(a1);
        // goto LABEL_330;
        // goto LABEL_133;
        // label LABEL_158:
        v152 = NativeSupport.raw(a1);
        // goto LABEL_159;
    }

    // native EA: 0x46ef41ea0800  ((La/Lf;)Z)
    // lift confidence: low
    public boolean j(Lf arg0) {
        // assembly fallback; JNI calls observed: CallStaticBooleanMethodA x2, CallStaticLongMethodA x1, CallStaticObjectMethodA x3, CallStaticVoidMethodA x1, CallVoidMethodA x1, ExceptionCheck x376, ExceptionClear x215, ExceptionOccurred x297, GetStaticLongField x2, GetStaticObjectField x75, IsInstanceOf x366, IsSameObject x3, NewGlobalRef x36, NewIntArray x1, NewObjectArray x145, NewStringUTF x72, SetObjectArrayElement x420, Throw x14, ThrowNew
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef41ebb1f0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private static boolean p(Object[] arg0) {
            byte v10;
            long v21;
            long v23;
            long v28;
            long v29;
            long v33;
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
            long v69;
            boolean v70;
            long v72;
            long v74;
            long v75;
            long v82;
            long v84;
            long v88;
            long v92;
            long v94;
            long v97;
            long v99;
            long v105;
            long v107;
            long v113;
            long v114;
            long v118;
            long v119;
            long v125;
            long v127;
            long v134;
            long v139;
            long v145;
            long v148;
            long v150;
            long v156;
            long v158;
            long v160;
            long v167;
            long v172;
            long v178;
            long v181;
            long v183;
            long v187;
            long v189;
            long v191;
            long v198;
            long v203;
            long v206;
            long v214;
            long v216;
            long v220;
            long v222;
            long v224;
            long v231;
            long v237;
            long v247;
            long v249;
            long v253;
            long v256;
            long v259;
            long v261;
            long v262;
            long v269;
            long v271;
            long v277;
            long v278;
            long v283;
            long v285;
            long v288;
            long v290;
            long v296;
            byte v299;
            long v304;
            long v306;
            long v307;
            long v314;
            long v316;
            long v320;
            long v324;
            long v326;
            long v329;
            long v331;
            long v337;
            long v339;
            long v345;
            long v346;
            long v350;
            long v351;
            long v352;
            long v356;
            long v358;
            long v365;
            long v370;
            long v379;
            long v381;
            long v387;
            long v390;
            long v392;
            long v398;
            long v399;
            long v403;
            long v408;
            long v410;
            long v414;
            long v416;
            long v423;
            long v428;
            long v437;
            long v439;
            long v446;
            long v451;
            long v452;
            long v456;
            long v457;
            long v463;
            long v469;
            long v471;
            long v475;
            long v476;
            long v477;
            long v478;
            long v481;
            long v483;

        v478 = 1;
        if (arg0 == 0) {
            // goto LABEL_410;
        }
        if (arg0.length <= 1) {
            // goto LABEL_411;
        }
        v10 = arg0[1] instanceof Long;
        if (v10 == 0) {
            // goto LABEL_411;
        }
        if (arg0[1] == 0) {
            // label LABEL_410:
            // label LABEL_411:
            // goto LABEL_412;
        }
        v477 = arg0[1].longValue();
        v478 = 2;
        if (arg0 == 0) {
            // goto LABEL_103;
        }
        if ((((int)v478) >= arg0.length) || ((v478 & 0x80000000) != 0)) {
            // goto LABEL_103;
        }
        v477 = arg0[v478];
        if ((v477 instanceof M3) == 0) {
            // label LABEL_103:
            // label LABEL_412:
            return false;
        }
        v21 = Wd.a ^ v477;
        if (((int)(NativeSupport.raw(60436, v475))) == 0) {
            v125 = Object.lookup();
            return false;
            v127 = new Class[3];
            v127[0] = MethodHandles.Lookup.class;
            v127[1] = String.class;
            v127[2] = MethodType.class;
            v134 = MethodType.methodType();
            v481 = v125.findStatic();
            return false;
            v139 = new Class[2];
            v145 = GetStaticObjectField(Long.class);
            v139[0] = v145;
            v139[1] = Long.TYPE;
            v148 = MethodType.methodType();
            v150 = new Object[3];
            v150[0] = v125;
            v150[1] = "M";
            v150[2] = v148;
            v475 = InternalUtil.invokeMethodHandle();
            v475 = InternalUtil.spreadOf();
            v156 = NewGlobalRef(v475);
            v475 = sub_46EF4360ED20(a1, 60436, v156);
        }
        v23 = new Object[2];
        v28 = Long.valueOf();
        v23[0] = v28;
        v29 = Long.valueOf();
        v23[1] = v29;
        v33 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(60437, v475))) == 0) {
            v158 = Object.lookup();
            return false;
            v160 = new Class[3];
            v160[0] = MethodHandles.Lookup.class;
            v160[1] = String.class;
            v160[2] = MethodType.class;
            v167 = MethodType.methodType();
            return false;
            v481 = v158.findStatic();
            return false;
            v172 = new Class[2];
            v178 = GetStaticObjectField(Long.class);
            v172[0] = v178;
            v172[1] = Long.TYPE;
            v181 = MethodType.methodType();
            v183 = new Object[3];
            v183[0] = v158;
            v183[1] = "\u00ca";
            v183[2] = v181;
            v475 = InternalUtil.invokeMethodHandle();
            v475 = InternalUtil.spreadOf();
            v187 = NewGlobalRef(v475);
            v475 = sub_46EF4360ED20(a1, 60437, v187);
        }
        v35 = new Object[2];
        v40 = Long.valueOf();
        v35[0] = v40;
        v41 = Long.valueOf();
        v35[1] = v41;
        v45 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(60438, v475))) == 0) {
            v189 = Object.lookup();
            return false;
            v191 = new Class[3];
            v191[0] = MethodHandles.Lookup.class;
            v191[1] = String.class;
            v191[2] = MethodType.class;
            v198 = MethodType.methodType();
            return false;
            v189.findStatic();
            return false;
            v203 = new Class[3];
            v206 = env;
            NativeSupport.raw(a1, v203, 0, Object.class);
            v203[1] = Long.TYPE;
            v203[2] = Long.TYPE;
            v214 = MethodType.methodType();
            v216 = new Object[3];
            v216[0] = v189;
            v216[1] = "P";
            v216[2] = v214;
            v475 = InternalUtil.invokeMethodHandle();
            v475 = InternalUtil.spreadOf();
            v220 = NewGlobalRef(v475);
            v475 = sub_46EF4360ED20(a1, 60438, v220);
        }
        v47 = new Object[3];
        v47[0] = v45;
        v52 = Long.valueOf();
        v47[1] = v52;
        v53 = Long.valueOf();
        v47[2] = v53;
        v57 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(60440, v475))) == 0) {
            v222 = Object.lookup();
            return false;
            v224 = new Class[3];
            v224[0] = MethodHandles.Lookup.class;
            v224[1] = String.class;
            v224[2] = MethodType.class;
            v231 = MethodType.methodType();
            return false;
            v481 = v222.findStatic();
            return false;
            v237 = new Class[4];
            v237[0] = Object.class;
            v237[1] = Object.class;
            v237[2] = Long.TYPE;
            v237[3] = Long.TYPE;
            v247 = MethodType.methodType();
            v249 = new Object[3];
            v249[0] = v222;
            v249[1] = "P";
            v249[2] = v247;
            v475 = InternalUtil.invokeMethodHandle();
            v475 = InternalUtil.spreadOf();
            v253 = NewGlobalRef(v475);
            v475 = sub_46EF4360ED20(a1, 60440, v253);
        }
        v59 = new Object[4];
        v59[0] = v57;
        v59[1] = v477;
        v64 = Long.valueOf();
        v59[2] = v64;
        v65 = Long.valueOf();
        v59[3] = v65;
        v69 = InternalUtil.invokeSpread();
        v70 = v33 == 0;
        if (v70) {
            // goto LABEL_263;
        }
        if (((int)(NativeSupport.raw(60441, v475))) != 0) {
            // goto LABEL_89;
        }
        if (Object.class == 0) {
            // goto LABEL_100;
        }
        if (lookup == 0) {
            // goto LABEL_100;
        }
        v72 = Object.lookup();
        // goto LABEL_100;
        v74 = env;
        if (Class.class == 0) {
            // goto LABEL_212;
        }
        v75 = NativeSupport.raw(a1, 3, Class.class, 0);
        v74 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_212;
        }
        NativeSupport.raw(a1, v75, 0, MethodHandles.Lookup.class);
        v74 = env;
        if (String.class == 0) {
            // goto LABEL_212;
        }
        NativeSupport.raw(a1, v75, 1, String.class);
        v74 = env;
        if (MethodType.class == 0) {
            // goto LABEL_212;
        }
        NativeSupport.raw(a1, v75, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_100;
        }
        v82 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        // goto LABEL_100;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_100;
        }
        v84 = env;
        if (self.findStatic == 0) {
            v119 = NativeSupport.raw(a1);
            // goto LABEL_213;
        }
        v463 = NativeSupport.raw(a1, "a");
        v483 = v72.findStatic();
        // goto LABEL_100;
        v74 = env;
        if (Class.class == 0) {
            // goto LABEL_212;
        }
        v88 = NativeSupport.raw(a1, 2, Class.class, 0, v463, v82, MethodHandles.Lookup.class);
        if (Long.class == 0) {
            // label LABEL_100:
            v119 = NativeSupport.exceptionOccurred();
            // goto LABEL_213;
        }
        v92 = env;
        if (Long.TYPE == 0) {
            v119 = NativeSupport.raw(a1);
            // label LABEL_213:
            v256 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v119, Pl.class)) == 0) {
                    if ((v119 instanceof Pl) != 0) {
                        // label LABEL_363:
                        // goto LABEL_310;
                    }
                    // label LABEL_415:
                    v457 = env;
                    // goto LABEL_418;
                }
                if (((int)(NativeSupport.raw(60443, v475))) != 0) {
                    // label LABEL_340:
                    v261 = env;
                    v392 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v392[0] = v119;
                    if (Long.class == 0) {
                        // goto LABEL_360;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_360;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_360;
                    }
                    v398 = Long.valueOf();
                    v392[1] = v398;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_360;
                    }
                    v399 = Long.valueOf();
                    v392[2] = v399;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_360;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_360;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_360;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_360;
                    }
                    v403 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_360;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_360;
                    }
                    if (v403 != 0) {
                        Throw();
                        // goto LABEL_360;
                    }
                    // goto LABEL_354;
                    // label LABEL_353:
                    v352 = NativeSupport.raw(a1);
                    // goto LABEL_361;
                }
                if (Object.class == 0) {
                    // goto LABEL_360;
                }
                if (lookup == 0) {
                    // goto LABEL_360;
                }
                v259 = Object.lookup();
                // goto LABEL_360;
                v261 = env;
                if (Class.class == 0) {
                    // goto LABEL_353;
                }
                v262 = NativeSupport.raw(a1, 3, Class.class, 0);
                v261 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_353;
                }
                NativeSupport.raw(a1, v262, 0, MethodHandles.Lookup.class);
                v261 = env;
                if (String.class == 0) {
                    // goto LABEL_353;
                }
                NativeSupport.raw(a1, v262, 1, String.class);
                v261 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_353;
                }
                NativeSupport.raw(a1, v262, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_360;
                }
                v269 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_360;
                }
                // goto LABEL_360;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_360;
                }
                v271 = env;
                if (self.findStatic == 0) {
                    v352 = NativeSupport.raw(a1);
                    // goto LABEL_361;
                }
                v469 = NativeSupport.raw(a1, "a");
                v259.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_360;
                }
                v277 = env;
                v278 = NativeSupport.raw(a1, 3, Class.class, 0, v469, v269, MethodHandles.Lookup.class);
                v277 = env;
                NativeSupport.raw(a1, v278, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_243;
                }
                v283 = env;
                if (Long.TYPE == 0) {
                    v296 = NativeSupport.raw(a1);
                    // goto LABEL_308;
                }
                v285 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v278[1] = v285;
                v278[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_243;
                }
                v288 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_243;
                }
                v277 = env;
                v290 = NativeSupport.raw(a1, 3, Object.class, 0, v278);
                v290[0] = v259;
                v290[1] = "M";
                v290[2] = v288;
                // label LABEL_243:
                v296 = NativeSupport.exceptionOccurred();
                // label LABEL_308:
                if ((v296 instanceof Pl) == 0) {
                    v457 = env;
                    // goto LABEL_418;
                }
                // label LABEL_310:
                if (((int)(NativeSupport.raw(60448, v475))) == 0) {
                    v356 = Object.lookup();
                    return false;
                    v358 = new Class[3];
                    v358[0] = MethodHandles.Lookup.class;
                    v358[1] = String.class;
                    v358[2] = MethodType.class;
                    v365 = MethodType.methodType();
                    return false;
                    v356.findStatic();
                    return false;
                    v370 = new Class[3];
                    v370[0] = Object.class;
                    v370[1] = Long.TYPE;
                    v370[2] = Long.TYPE;
                    v379 = MethodType.methodType();
                    v381 = new Object[3];
                    v381[0] = v356;
                    v381[1] = "M";
                    v381[2] = v379;
                    v475 = InternalUtil.invokeMethodHandle();
                    v475 = InternalUtil.spreadOf();
                    v387 = NewGlobalRef(v475);
                    // label LABEL_398:
                    v475 = sub_46EF4360ED20(a1, 60448, v387);
                    // goto LABEL_399;
                }
                // goto LABEL_399;
                v390 = NewGlobalRef(v475);
                v475 = sub_46EF4360ED20(a1, 60443, v390);
                // goto LABEL_340;
                v296 = NativeSupport.raw(a1);
                // goto LABEL_308;
                NativeSupport.exceptionOccurred();
            } else {
                NativeSupport.raw(a1);
            }
            // goto LABEL_415;
        }
        v94 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v88[0] = v94;
        v88[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_100;
        }
        v97 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        v74 = env;
        if (Object.class == 0) {
            // goto LABEL_212;
        }
        v99 = NativeSupport.raw(a1, 3, Object.class, 0, v88);
        v99[0] = v72;
        v99[1] = "\u00ca";
        v99[2] = v97;
        if (InternalUtil.class == 0) {
            // goto LABEL_100;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_100;
        }
        v475 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_100;
        }
        v475 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        v105 = NewGlobalRef(v475);
        v475 = sub_46EF4360ED20(a1, 60441, v105);
        // label LABEL_89:
        v74 = env;
        if (Object.class == 0) {
            // label LABEL_212:
            v119 = NativeSupport.raw(a1);
            // goto LABEL_213;
        }
        v107 = NativeSupport.raw(a1, 2, Object.class, 0, v59);
        if (Long.class == 0) {
            // goto LABEL_100;
        }
        if (Long.class == 0) {
            // goto LABEL_100;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_100;
        }
        v113 = Long.valueOf();
        v107[0] = v113;
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        v114 = Long.valueOf();
        v107[1] = v114;
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_100;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_100;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_100;
        }
        v118 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_100;
        }
        if (v296 == v118) {
            v477 = 0;
            if ((((int)v477) >= arg0.length) || (((int)v477) < 0)) {
                // goto LABEL_357;
            }
            v476 = arg0[v477];
            if (Lf.class == 0) {
                // goto LABEL_360;
            }
            v299 = v476 instanceof Lf;
            if (v299 == 0) {
                // goto LABEL_357;
            }
            if (Lf.class == 0) {
                // goto LABEL_360;
            }
            if (self.As == 0) {
                // goto LABEL_360;
            }
            if (v476 == 0) {
                // goto LABEL_354;
            }
            v476 = v476.As();
            if (NativeSupport.hasException()) {
                // goto LABEL_360;
            }
            if (CNb.class == 0) {
                // goto LABEL_360;
            }
            if (self.I == 0) {
                // goto LABEL_360;
            }
            if (v476 == 0) {
                // label LABEL_354:
                // label LABEL_357:
                v408 = env;
                if (NullPointerException.class == 0) {
                    v352 = NativeSupport.raw(a1);
                    // goto LABEL_361;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // label LABEL_360:
                v352 = NativeSupport.exceptionOccurred();
                // label LABEL_361:
                v410 = env;
                if ((NativeSupport.raw(a1, v352, Pl.class)) != 0) {
                    // goto LABEL_363;
                }
                // goto LABEL_415;
                // label LABEL_414:
                NativeSupport.raw(a1);
                // goto LABEL_415;
            }
            v476.I(v477);
            if (NativeSupport.hasException()) {
                // goto LABEL_360;
            }
        }
        // label LABEL_263:
        if (((int)(NativeSupport.raw(60449, v475))) != 0) {
            // goto LABEL_291;
        }
        // label LABEL_302:
        v351 = NativeSupport.exceptionOccurred();
        // goto LABEL_367;
        v306 = env;
        v307 = NativeSupport.raw(a1, 3, Class.class, 0);
        v306 = env;
        NativeSupport.raw(a1, v307, 0, MethodHandles.Lookup.class);
        v306 = env;
        NativeSupport.raw(a1, v307, 1, String.class);
        v306 = env;
        NativeSupport.raw(a1, v307, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_302;
        }
        v314 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_302;
        }
        // goto LABEL_302;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_302;
        }
        v316 = env;
        if (self.findStatic == 0) {
            v351 = NativeSupport.raw(a1);
            // goto LABEL_367;
        }
        v471 = NativeSupport.raw(a1, "a");
        v304.findStatic();
        // goto LABEL_302;
        v306 = env;
        v320 = NativeSupport.raw(a1, 2, Class.class, 0, v471, v314, MethodHandles.Lookup.class);
        if (Long.class == 0) {
            // goto LABEL_302;
        }
        v324 = env;
        if (Long.TYPE == 0) {
            v351 = NativeSupport.raw(a1);
            // goto LABEL_367;
        }
        v326 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v320[0] = v326;
        v320[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_302;
        }
        v329 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_302;
        }
        v306 = env;
        v331 = NativeSupport.raw(a1, 3, Object.class, 0, v320);
        v331[0] = v304;
        v331[1] = "\u00ca";
        v331[2] = v329;
        v475 = InternalUtil.invokeMethodHandle();
        v475 = InternalUtil.spreadOf();
        v337 = NewGlobalRef(v475);
        v475 = sub_46EF4360ED20(a1, 60449, v337);
        // label LABEL_291:
        v306 = env;
        v339 = NativeSupport.raw(a1, 2, Object.class, 0);
        v345 = Long.valueOf();
        v339[0] = v345;
        v346 = Long.valueOf();
        v339[1] = v346;
        v350 = InternalUtil.invokeSpread();
        v69 == v350;
        return false;
        // goto LABEL_302;
        // goto LABEL_366;
        // goto LABEL_302;
        // label LABEL_366:
        v351 = NativeSupport.raw(a1);
        // label LABEL_367:
        v410 = env;
        if (Pl.class == 0) {
            // goto LABEL_414;
        }
        if ((NativeSupport.raw(a1, v351, Pl.class)) == 0) {
            // goto LABEL_415;
        }
        if (((int)(NativeSupport.raw(60451, v475))) == 0) {
            v414 = Object.lookup();
            return false;
            v416 = new Class[3];
            v416[0] = MethodHandles.Lookup.class;
            v416[1] = String.class;
            v416[2] = MethodType.class;
            v423 = MethodType.methodType();
            return false;
            v414.findStatic();
            return false;
            v428 = new Class[3];
            v428[0] = Object.class;
            v428[1] = Long.TYPE;
            v428[2] = Long.TYPE;
            v437 = MethodType.methodType();
            v439 = new Object[3];
            v439[0] = v414;
            v439[1] = "M";
            v439[2] = v437;
            v475 = InternalUtil.invokeMethodHandle();
            v475 = InternalUtil.spreadOf();
            v387 = NewGlobalRef(v475);
            // goto LABEL_398;
        }
        // label LABEL_399:
        v446 = new Object[3];
        v446[0] = v351;
        v451 = Long.valueOf();
        v446[1] = v451;
        v452 = Long.valueOf();
        v446[2] = v452;
        v456 = InternalUtil.invokeSpread();
        if (v456 != 0) {
            v457 = env;
            // label LABEL_418:
            NativeSupport.raw(a1);
            return false;
        }
        // goto LABEL_410;
    }

    // native EA: 0x46ef41ec03b0  ((La/wX;)Z)
    // lift confidence: low
    public static boolean d(wX arg0) {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v24;
            long v25;
            long v28;
            long v31;
            long v32;
            long v38;
            long v39;
            long v43;
            long v45;
            long v47;
            long v54;
            long v59;
            long v65;
            long v68;
            long v70;
            long v76;
            byte v77;
            long v79;
            long v80;
            long v83;
            long v86;
            long v90;
            long v92;
            long v97;
            long v98;
            long v103;
            long v105;
            long v108;
            long v109;
            long v111;
            long v113;
            long v118;
            long v119;
            long v123;
            long v124;
            long v127;
            long v129;
            long v136;
            long v141;
            long v150;
            long v152;
            long v158;
            long v162;
            long v164;
            long v170;
            long v175;
            long v179;
            long v180;
            long v183;

        v8 = Wd.a ^ 0x7130E84314B9;
        if (((int)(NativeSupport.raw(60452, v179))) == 0) {
            v45 = Object.lookup();
            return false;
            v47 = new Class[3];
            v47[0] = MethodHandles.Lookup.class;
            v47[1] = String.class;
            v47[2] = MethodType.class;
            v54 = MethodType.methodType();
            v183 = v45.findStatic();
            return false;
            v59 = new Class[2];
            v65 = GetStaticObjectField(Long.class);
            v59[0] = v65;
            v59[1] = Long.TYPE;
            v68 = MethodType.methodType();
            v70 = new Object[3];
            v70[0] = v45;
            v70[1] = "M";
            v70[2] = v68;
            v179 = InternalUtil.invokeMethodHandle();
            v179 = InternalUtil.spreadOf();
            v76 = NewGlobalRef(v179);
            v179 = sub_46EF4360ED20(a1, 60452, v76);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        if (Wd.class == 0) {
            // goto LABEL_20;
        }
        if (Wd.class == 0) {
            // goto LABEL_20;
        }
        v24 = env;
        v180 = NativeSupport.raw(a1, Wd.class, Wd.b);
        if (NativeSupport.hasException()) {
            // goto LABEL_20;
        }
        if (Map.class == 0) {
            // goto LABEL_20;
        }
        if (self.containsKey == 0) {
            // goto LABEL_20;
        }
        if (v180 != 0) {
            v180 = v180.containsKey(arg0);
            return false;
            // goto LABEL_20;
        }
        v24 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // label LABEL_20:
        v25 = NativeSupport.exceptionOccurred();
        // goto LABEL_21;
        v25 = NativeSupport.raw(a1);
        // label LABEL_21:
        v28 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v25, Pl.class)) == 0) {
                v77 = v25 instanceof Pl;
                // label LABEL_97:
                if (v77 != 0) {
                    // label LABEL_99:
                    if (((int)(NativeSupport.raw(60455, v179))) == 0) {
                        v127 = Object.lookup();
                        return false;
                        v129 = new Class[3];
                        v129[0] = MethodHandles.Lookup.class;
                        v129[1] = String.class;
                        v129[2] = MethodType.class;
                        v136 = MethodType.methodType();
                        return false;
                        v127.findStatic();
                        return false;
                        v141 = new Class[3];
                        v141[0] = Object.class;
                        v141[1] = Long.TYPE;
                        v141[2] = Long.TYPE;
                        v150 = MethodType.methodType();
                        v152 = new Object[3];
                        v152[0] = v127;
                        v152[1] = "M";
                        v152[2] = v150;
                        v179 = InternalUtil.invokeMethodHandle();
                        v179 = InternalUtil.spreadOf();
                        v158 = NewGlobalRef(v179);
                        v179 = sub_46EF4360ED20(a1, 60455, v158);
                    }
                    v113 = new Object[3];
                    v113[0] = v25;
                    v118 = Long.valueOf();
                    v113[1] = v118;
                    v119 = Long.valueOf();
                    v113[2] = v119;
                    v123 = InternalUtil.invokeSpread();
                    if (v123 == 0) {
                        return false;
                    }
                    v124 = env;
                    // label LABEL_141:
                    NativeSupport.raw(a1);
                    return false;
                }
                // label LABEL_140:
                v124 = env;
                // goto LABEL_141;
            }
            if (((int)(NativeSupport.raw(60454, v179))) != 0) {
                // label LABEL_24:
                v31 = env;
                v32 = NativeSupport.raw(a1, 3, Object.class, 0, v10);
                v32[0] = v25;
                v38 = Long.valueOf();
                v32[1] = v38;
                v39 = Long.valueOf();
                v32[2] = v39;
                v43 = InternalUtil.invokeSpread();
                if (v43 != 0) {
                    Throw();
                } else {
                    v162 = env;
                    if (NullPointerException.class == 0) {
                        v80 = NativeSupport.raw(a1);
                        // goto LABEL_95;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_69;
                // goto LABEL_94;
            }
            // label LABEL_69:
            v80 = NativeSupport.exceptionOccurred();
            // label LABEL_95:
            v111 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_140;
            }
            v77 = NativeSupport.raw(a1, v80, Pl.class);
            // goto LABEL_97;
            v31 = env;
            if (Class.class == 0) {
                // goto LABEL_94;
            }
            v83 = NativeSupport.raw(a1, 3, Class.class, 0);
            v31 = env;
            // label LABEL_94:
            v80 = NativeSupport.raw(a1);
            // goto LABEL_95;
            NativeSupport.raw(a1, v83, 2, v86);
            if (methodType == 0) {
                // goto LABEL_69;
            }
            v90 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_69;
            }
            // goto LABEL_69;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_69;
            }
            v92 = env;
            if (self.findStatic == 0) {
                v80 = NativeSupport.raw(a1);
                // goto LABEL_95;
            }
            v175 = NativeSupport.raw(a1, "a");
            v79.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_69;
            }
            v97 = env;
            v98 = NativeSupport.raw(a1, 3, Class.class, 0, v175, v90, MethodHandles.Lookup.class, v179);
            v97 = env;
            NativeSupport.raw(a1, v98, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_93;
            }
            v103 = env;
            if (Long.TYPE == 0) {
                v109 = NativeSupport.raw(a1);
                // goto LABEL_161;
            }
            v105 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v98[1] = v105;
            v98[2] = Long.TYPE;
            // label LABEL_93:
            // label LABEL_161:
            if ((v109 instanceof Pl) == 0) {
                v124 = env;
                // goto LABEL_141;
            }
            // goto LABEL_99;
            v97 = env;
            v164 = NativeSupport.raw(a1, 3, Object.class, 0, v98);
            v164[0] = v79;
            v164[1] = "M";
            v164[2] = v108;
            v179 = InternalUtil.invokeMethodHandle();
            v179 = InternalUtil.spreadOf();
            v170 = NewGlobalRef(v179);
            v179 = sub_46EF4360ED20(a1, 60454, v170);
            // goto LABEL_24;
            // goto LABEL_93;
            v109 = NativeSupport.raw(a1);
            // goto LABEL_161;
            NativeSupport.exceptionOccurred();
        } else {
            NativeSupport.raw(a1);
        }
        // goto LABEL_140;
    }

    // native EA: 0x46ef41ec21b0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private static void r(Object[] arg0) {
            byte v13;
            long v20;
            long v22;
            long v27;
            long v28;
            long v32;
            long v37;
            long v38;
            long v41;
            long v43;
            long v48;
            long v49;
            long v53;
            long v54;
            long v58;
            long v60;
            long v63;
            long v69;
            long v72;
            long v78;
            long v81;
            long v83;
            long v89;
            long v91;
            long v93;
            long v100;
            long v105;
            long v114;
            long v116;
            long v122;
            long v129;
            long v136;
            long v137;
            long v138;
            long v140;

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
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        v13 = arg0[1] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_9;
        }
        if (arg0[1] != 0) {
            v138 = arg0[1].longValue();
            v20 = Wd.a ^ v138;
            if (((int)(NativeSupport.raw(60457, v136))) == 0) {
                v58 = Object.lookup();
                return;
                v60 = new Class[3];
                v63 = env;
                NativeSupport.raw(a1, v60, 0, MethodHandles.Lookup.class);
                v60[1] = String.class;
                v60[2] = MethodType.class;
                v69 = MethodType.methodType();
                v140 = v58.findStatic();
                return;
                v72 = new Class[2];
                v78 = GetStaticObjectField(Long.class);
                v72[0] = v78;
                v72[1] = Long.TYPE;
                v81 = MethodType.methodType();
                v83 = new Object[3];
                v83[0] = v58;
                v83[1] = "M";
                v83[2] = v81;
                v136 = InternalUtil.invokeMethodHandle();
                v136 = InternalUtil.spreadOf();
                v89 = NewGlobalRef(v136);
                v136 = sub_46EF4360ED20(a1, 60457, v89);
            }
            v22 = new Object[2];
            v27 = Long.valueOf();
            v22[0] = v27;
            v28 = Long.valueOf();
            v22[1] = v28;
            v32 = InternalUtil.invokeSpread();
            if ((v32 == 0) || (arg0[0] == 0)) {
                return;
            }
            if (Wd.class == 0) {
                // goto LABEL_37;
            }
            if (Wd.class == 0) {
                // goto LABEL_37;
            }
            v37 = env;
            v137 = NativeSupport.raw(a1, Wd.class, Wd.b);
            if (NativeSupport.hasException()) {
                // goto LABEL_37;
            }
            if (System.class == 0) {
                // goto LABEL_37;
            }
            if (System.class == 0) {
                // goto LABEL_37;
            }
            if (System.currentTimeMillis == 0) {
                // goto LABEL_37;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_37;
            }
            if (Long.class == 0) {
                // goto LABEL_37;
            }
            if (Long.class == 0) {
                // goto LABEL_37;
            }
            v129 = env;
            if (Long.valueOf == 0) {
                v38 = NativeSupport.raw(a1);
                // goto LABEL_38;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_37;
            }
            if (Map.class == 0) {
                // goto LABEL_37;
            }
            if (self.put == 0) {
                // goto LABEL_37;
            }
            if (v137 != 0) {
                v137 = v137.put(arg0[0]);
                return;
                // goto LABEL_37;
            }
            v37 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_37:
            v38 = NativeSupport.exceptionOccurred();
            // goto LABEL_38;
            v38 = NativeSupport.raw(a1);
            // label LABEL_38:
            v41 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v38, Pl.class)) != 0) {
                    if (((int)(NativeSupport.raw(60460, v136))) == 0) {
                        v91 = Object.lookup();
                        return;
                        v93 = new Class[3];
                        v93[0] = MethodHandles.Lookup.class;
                        v93[1] = String.class;
                        v93[2] = MethodType.class;
                        v100 = MethodType.methodType();
                        return;
                        v91.findStatic();
                        return;
                        v105 = new Class[3];
                        v105[0] = Object.class;
                        v105[1] = Long.TYPE;
                        v105[2] = Long.TYPE;
                        v114 = MethodType.methodType();
                        v116 = new Object[3];
                        v116[0] = v91;
                        v116[1] = "M";
                        v116[2] = v114;
                        v136 = InternalUtil.invokeMethodHandle();
                        v136 = InternalUtil.spreadOf();
                        v122 = NewGlobalRef(v136);
                        v136 = sub_46EF4360ED20(a1, 60460, v122);
                    }
                    v43 = new Object[3];
                    v43[0] = v38;
                    v48 = Long.valueOf();
                    v43[1] = v48;
                    v49 = Long.valueOf();
                    v43[2] = v49;
                    v53 = InternalUtil.invokeSpread();
                    if (v53 != 0) {
                        v54 = env;
                        // label LABEL_84:
                        NativeSupport.raw(a1);
                        return;
                    }
                    // goto LABEL_53;
                }
            } else {
                NativeSupport.raw(a1);
            }
            v54 = env;
            // goto LABEL_84;
        }
        // label LABEL_53:
    }

    // native EA: 0x46ef41ec3900  ((JJFLjava/lang/Long;)Z)
    // lift confidence: medium
    private static boolean lambda$onTick$0(long arg0, long arg1, float arg2, Long arg3) {
            long v11;
            long v16;
            long v17;
            long v23;
            long v26;
            long v34;
            long v38;
            long v44;
            long v47;
            long v49;
            long v55;
            long v57;
            long v58;
            long v119;
            long v121;

        if (((int)(NativeSupport.raw(60461, v119))) == 0) {
            v23 = Object.lookup();
            v26 = new Class[3];
            v26[0] = MethodHandles.Lookup.class;
            v26[1] = String.class;
            v26[2] = MethodType.class;
            v34 = MethodType.methodType();
            v121 = v23.findStatic();
            return false;
            v38 = new Class[2];
            v44 = GetStaticObjectField(Long.class);
            v38[0] = v44;
            v38[1] = Long.TYPE;
            v47 = MethodType.methodType();
            v49 = new Object[3];
            v49[0] = v23;
            v49[1] = "M";
            v49[2] = v47;
            v119 = InternalUtil.invokeMethodHandle();
            v119 = InternalUtil.spreadOf();
            v55 = NewGlobalRef(v119);
            v119 = sub_46EF4360ED20(a1, 60461, v55);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        InternalUtil.invokeSpread();
        if (arg3 != 0) {
            arg3.longValue();
            return false;
        } else {
            v57 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v58 = NativeSupport.exceptionOccurred();
        // goto LABEL_49;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef41ec4bd0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef41ec4be0  ((JJ)I)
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
        if (Wd.class == 0) {
            // goto LABEL_138;
        }
        if (Wd.e == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Wd.e == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Wd.e.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Wd.e[0] != 0) {
            // goto LABEL_7;
        }
        if (Wd.class == 0) {
            // goto LABEL_138;
        }
        if (Wd.d == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Wd.d == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Wd.d.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Wd.d[0] != 0) && ((Wd.d[0] instanceof String) != 0)) {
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
                    v62 = ((-1) + ((v5 >> 35) & 0x7F)) + ((((-1) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = Wd.d[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Wd.d[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Wd.d[0].toCharArray();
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
                        if (Wd.class == 0) {
                            break;
                        }
                        if (Wd.e == 0) {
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
                        if (Wd.e == 0) {
                            // goto LABEL_135;
                        }
                        Wd.e[(int)v6] = v50;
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

    // native EA: 0x46ef41ec5aa0  (()V)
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
            Object[] v288 = new Object[3];
            Object[] v290 = new Object[4];
            Object[] v292 = new Object[4];
            Object[] v294 = new Object[5];
            Object[] v297 = new Object[5];
            Object[] v300 = new Object[5];
            Object[] v303 = new Object[8];
            Object[] v306 = new Object[8];
            Object[] v309 = new Object[8];
            Object[] v312 = new Object[4];
            Object[] v313 = new Object[6];
            Object[] v314 = new Object[6];
            Object[] v315 = new Object[6];
            Object[] v316 = new Object[6];
            Object[] v317 = new Object[6];
            Object[] v318 = new Object[6];
            Object[] v319 = new Object[6];
            Object[] v320 = new Object[6];
            Object[] v321 = new Object[6];
            Object[] v322 = new Object[6];
            Object[] v323 = new Object[11];
            Object[] v325 = new Object[13];

        if (((int)(NativeSupport.raw(60470, v227))) != 0) {
            if (Wd.d != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x2E00590010002B);
            v227 = v35.intern();
            v37 = NewGlobalRef(v227);
            v227 = sub_46EF4360ED20(env, 60470, v37);
            if (Wd.d != 0) {
                // label LABEL_7:
                Wd.d[0] = v227;
                if (((int)(NativeSupport.raw(60472, v226))) != 0) {
                } else {
                    __rdtsc();
                    v39 = NativeSupport.newString(&0x16007E000E0013);
                    v226 = v39.intern();
                    v41 = NewGlobalRef(v226);
                    v226 = sub_46EF4360ED20(env, 60472, v41);
                }
                Wd.d[1] = v226;
                if (((int)(NativeSupport.raw(60473, v225))) != 0) {
                } else {
                    __rdtsc();
                    v42 = NativeSupport.newString(&0x7B005F00180013);
                    v225 = v42.intern();
                    v44 = NewGlobalRef(v225);
                    v225 = sub_46EF4360ED20(env, 60473, v44);
                }
                Wd.d[2] = v225;
                if (((int)(NativeSupport.raw(60474, v224))) != 0) {
                } else {
                    __rdtsc();
                    v45 = NativeSupport.newString(&6881367);
                    v224 = v45.intern();
                    v47 = NewGlobalRef(v224);
                    v224 = sub_46EF4360ED20(env, 60474, v47);
                }
                Wd.d[3] = v224;
                if (((int)(NativeSupport.raw(60475, v223))) != 0) {
                } else {
                    __rdtsc();
                    v48 = NativeSupport.newString(&0x2A004F004A003C);
                    v223 = v48.intern();
                    v50 = NewGlobalRef(v223);
                    v223 = sub_46EF4360ED20(env, 60475, v50);
                }
                Wd.d[4] = v223;
                if (((int)(NativeSupport.raw(60476, v222))) != 0) {
                } else {
                    __rdtsc();
                    v51 = NativeSupport.newString(&0x2E000E004F0036);
                    v222 = v51.intern();
                    v53 = NewGlobalRef(v222);
                    v222 = sub_46EF4360ED20(env, 60476, v53);
                }
                Wd.d[5] = v222;
                if (((int)(NativeSupport.raw(60477, v221))) != 0) {
                } else {
                    __rdtsc();
                    v54 = NativeSupport.newString(&0x6800620062001F);
                    v221 = v54.intern();
                    v56 = NewGlobalRef(v221);
                    v221 = sub_46EF4360ED20(env, 60477, v56);
                }
                Wd.d[6] = v221;
                if (((int)(NativeSupport.raw(60478, v220))) != 0) {
                } else {
                    __rdtsc();
                    v57 = NativeSupport.newString(&0x750050002D0023);
                    v220 = v57.intern();
                    v59 = NewGlobalRef(v220);
                    v220 = sub_46EF4360ED20(env, 60478, v59);
                }
                Wd.d[7] = v220;
                if (((int)(NativeSupport.raw(60479, v219))) != 0) {
                } else {
                    __rdtsc();
                    v60 = NativeSupport.newString(&0x7F005C001A000B);
                    v219 = v60.intern();
                    v62 = NewGlobalRef(v219);
                    v219 = sub_46EF4360ED20(env, 60479, v62);
                }
                Wd.d[8] = v219;
                if (((int)(NativeSupport.raw(60481, v218))) != 0) {
                } else {
                    __rdtsc();
                    v63 = NativeSupport.newString(&0x32003D00710070);
                    v218 = v63.intern();
                    v65 = NewGlobalRef(v218);
                    v218 = sub_46EF4360ED20(env, 60481, v65);
                }
                Wd.d[9] = v218;
                Wd.d[10] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(60482, v217))) != 0) {
                    if (Wd.e != 0) {
                        // goto LABEL_44;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v66 = NativeSupport.newString(stack);
                    v217 = v66.intern();
                    v68 = NewGlobalRef(v217);
                    v217 = sub_46EF4360ED20(env, 60482, v68);
                    if (Wd.e != 0) {
                        // label LABEL_44:
                        Wd.e[10] = v217;
                        if (((int)(NativeSupport.raw(60483, v216))) != 0) {
                        } else {
                            __rdtsc();
                            v69 = NativeSupport.newString(&0x7200710007000A);
                            v216 = v69.intern();
                            v71 = NewGlobalRef(v216);
                            v216 = sub_46EF4360ED20(env, 60483, v71);
                        }
                        Wd.d[11] = v216;
                        if (((int)(NativeSupport.raw(60484, v215))) != 0) {
                        } else {
                            __rdtsc();
                            v72 = NativeSupport.newString(&0x50002D00040062);
                            v215 = v72.intern();
                            v74 = NewGlobalRef(v215);
                            v215 = sub_46EF4360ED20(env, 60484, v74);
                        }
                        Wd.d[12] = v215;
                        if (((int)(NativeSupport.raw(60485, v214))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v75 = NativeSupport.newString(stack);
                            v214 = v75.intern();
                            v77 = NewGlobalRef(v214);
                            v214 = sub_46EF4360ED20(env, 60485, v77);
                        }
                        Wd.d[13] = v214;
                        Wd.d[14] = Void.TYPE;
                        if (((int)(NativeSupport.raw(60487, v213))) != 0) {
                            if (Wd.e != 0) {
                                // label LABEL_63:
                                Wd.e[14] = v213;
                                if (((int)(NativeSupport.raw(60489, v212))) != 0) {
                                } else {
                                    __rdtsc();
                                    v81 = NativeSupport.newString(&0x21003B00490040);
                                    v212 = v81.intern();
                                    v83 = NewGlobalRef(v212);
                                    v212 = sub_46EF4360ED20(env, 60489, v83);
                                }
                                Wd.d[15] = v212;
                                if (((int)(NativeSupport.raw(60490, v211))) != 0) {
                                } else {
                                    __rdtsc();
                                    v85 = NativeSupport.newString(&0x1B001800740053);
                                    v211 = v85.intern();
                                    v87 = NewGlobalRef(v211);
                                    v211 = sub_46EF4360ED20(env, 60490, v87);
                                }
                                Wd.d[16] = v211;
                                if (((int)(NativeSupport.raw(60491, v210))) != 0) {
                                } else {
                                    __rdtsc();
                                    v89 = NativeSupport.newString(&0x2300140010002C);
                                    v210 = v89.intern();
                                    v91 = NewGlobalRef(v210);
                                    v210 = sub_46EF4360ED20(env, 60491, v91);
                                }
                                Wd.d[17] = v210;
                                if (((int)(NativeSupport.raw(60492, v209))) != 0) {
                                } else {
                                    __rdtsc();
                                    v93 = NativeSupport.newString(&0x72007C00550046);
                                    v209 = v93.intern();
                                    v95 = NewGlobalRef(v209);
                                    v209 = sub_46EF4360ED20(env, 60492, v95);
                                }
                                Wd.d[18] = v209;
                                if (((int)(NativeSupport.raw(60493, v208))) != 0) {
                                } else {
                                    __rdtsc();
                                    v97 = NativeSupport.newString(&1441840);
                                    v208 = v97.intern();
                                    v99 = NewGlobalRef(v208);
                                    v208 = sub_46EF4360ED20(env, 60493, v99);
                                }
                                Wd.d[19] = v208;
                                if (((int)(NativeSupport.raw(60494, v207))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v101 = NativeSupport.newString(&0x3005C007B006F);
                                    v207 = v101.intern();
                                    v103 = NewGlobalRef(v207);
                                    v207 = sub_46EF4360ED20(env, 60494, v103);
                                }
                                Wd.d[20] = v207;
                                Wd.d[21] = Integer.TYPE;
                                if (((int)(NativeSupport.raw(60495, v206))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v112 = NativeSupport.newString(stack);
                                    v206 = v112.intern();
                                    v114 = NewGlobalRef(v206);
                                    v206 = sub_46EF4360ED20(env, 60495, v114);
                                }
                                if (Wd.e != 0) {
                                    Wd.e[21] = v206;
                                    if (((int)(NativeSupport.raw(60497, v205))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v116 = NativeSupport.newString(stack);
                                        v205 = v116.intern();
                                        v118 = NewGlobalRef(v205);
                                        v205 = sub_46EF4360ED20(env, 60497, v118);
                                    }
                                    Wd.d[22] = v205;
                                    if (((int)(NativeSupport.raw(60499, v204))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v120 = NativeSupport.newString(stack);
                                        v204 = v120.intern();
                                        v122 = NewGlobalRef(v204);
                                        v204 = sub_46EF4360ED20(env, 60499, v122);
                                    }
                                    Wd.d[23] = v204;
                                    if (((int)(NativeSupport.raw(60500, v203))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v124 = NativeSupport.newString(stack);
                                        v203 = v124.intern();
                                        v126 = NewGlobalRef(v203);
                                        v203 = sub_46EF4360ED20(env, 60500, v126);
                                    }
                                    Wd.d[24] = v203;
                                    if (((int)(NativeSupport.raw(60501, v202))) != 0) {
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
                                        v128 = NativeSupport.newString(stack);
                                        v202 = v128.intern();
                                        v130 = NewGlobalRef(v202);
                                        v202 = sub_46EF4360ED20(env, 60501, v130);
                                    }
                                    Wd.d[25] = v202;
                                    if (((int)(NativeSupport.raw(60503, v201))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v132 = NativeSupport.newString(stack);
                                        v201 = v132.intern();
                                        v134 = NewGlobalRef(v201);
                                        v201 = sub_46EF4360ED20(env, 60503, v134);
                                    }
                                    Wd.d[26] = v201;
                                    if (((int)(NativeSupport.raw(60504, v200))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v136 = NativeSupport.newString(stack);
                                        v200 = v136.intern();
                                        v138 = NewGlobalRef(v200);
                                        v200 = sub_46EF4360ED20(env, 60504, v138);
                                    }
                                    Wd.d[27] = v200;
                                    if (((int)(NativeSupport.raw(60505, v199))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v140 = NativeSupport.newString(stack);
                                        v199 = v140.intern();
                                        v142 = NewGlobalRef(v199);
                                        v199 = sub_46EF4360ED20(env, 60505, v142);
                                    }
                                    Wd.d[28] = v199;
                                    if (((int)(NativeSupport.raw(60506, v198))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v144 = NativeSupport.newString(stack);
                                        v198 = v144.intern();
                                        v146 = NewGlobalRef(v198);
                                        v198 = sub_46EF4360ED20(env, 60506, v146);
                                    }
                                    Wd.d[29] = v198;
                                    if (((int)(NativeSupport.raw(60508, v197))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v148 = NativeSupport.newString(stack);
                                        v197 = v148.intern();
                                        v150 = NewGlobalRef(v197);
                                        v197 = sub_46EF4360ED20(env, 60508, v150);
                                    }
                                    Wd.d[30] = v197;
                                    if (((int)(NativeSupport.raw(60509, v196))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v152 = NativeSupport.newString(stack);
                                        v196 = v152.intern();
                                        v154 = NewGlobalRef(v196);
                                        v196 = sub_46EF4360ED20(env, 60509, v154);
                                    }
                                    Wd.d[31] = v196;
                                    if (((int)(NativeSupport.raw(60511, v195))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v156 = NativeSupport.newString(stack);
                                        v195 = v156.intern();
                                        v158 = NewGlobalRef(v195);
                                        v195 = sub_46EF4360ED20(env, 60511, v158);
                                    }
                                    Wd.d[32] = v195;
                                    if (((int)(NativeSupport.raw(60512, v194))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v160 = NativeSupport.newString(stack);
                                        v194 = v160.intern();
                                        v162 = NewGlobalRef(v194);
                                        v194 = sub_46EF4360ED20(env, 60512, v162);
                                    }
                                    Wd.d[33] = v194;
                                    if (((int)(NativeSupport.raw(60513, v193))) != 0) {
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
                                        v164 = NativeSupport.newString(stack);
                                        v193 = v164.intern();
                                        v166 = NewGlobalRef(v193);
                                        v193 = sub_46EF4360ED20(env, 60513, v166);
                                    }
                                    Wd.d[34] = v193;
                                    if (((int)(NativeSupport.raw(60514, v192))) != 0) {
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
                                        v168 = NativeSupport.newString(stack);
                                        v192 = v168.intern();
                                        v170 = NewGlobalRef(v192);
                                        v192 = sub_46EF4360ED20(env, 60514, v170);
                                    }
                                    Wd.d[35] = v192;
                                    if (((int)(NativeSupport.raw(60515, v191))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v172 = NativeSupport.newString(stack);
                                        v191 = v172.intern();
                                        v174 = NewGlobalRef(v191);
                                        v191 = sub_46EF4360ED20(env, 60515, v174);
                                    }
                                    Wd.d[36] = v191;
                                    if (((int)(NativeSupport.raw(60516, v190))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v176 = NativeSupport.newString(stack);
                                        v190 = v176.intern();
                                        v178 = NewGlobalRef(v190);
                                        v190 = sub_46EF4360ED20(env, 60516, v178);
                                    }
                                    Wd.d[37] = v190;
                                    if (((int)(NativeSupport.raw(60517, v189))) != 0) {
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
                                        v180 = NativeSupport.newString(stack);
                                        v189 = v180.intern();
                                        v182 = NewGlobalRef(v189);
                                        v189 = sub_46EF4360ED20(env, 60517, v182);
                                    }
                                    Wd.d[38] = v189;
                                    if (((int)(NativeSupport.raw(60518, v188))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v184 = NativeSupport.newString(stack);
                                        v188 = v184.intern();
                                        v186 = NewGlobalRef(v188);
                                        v188 = sub_46EF4360ED20(env, 60518, v186);
                                    }
                                    Wd.d[39] = v188;
                                    return;
                                }
                                // label LABEL_189:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v78 = NativeSupport.newString(stack);
                            v213 = v78.intern();
                            v80 = NewGlobalRef(v213);
                            v213 = sub_46EF4360ED20(env, 60487, v80);
                            if (Wd.e != 0) {
                                // goto LABEL_63;
                            }
                        }
                        // goto LABEL_189;
                    }
                }
                // goto LABEL_189;
            }
        }
        // goto LABEL_189;
    }

    // native EA: 0x46ef41ec9b90  ((JJ)Ljava/lang/Class;)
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

        v53 = Wd.a(arg0);
        v54 = v53;
        if (Wd.d == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= Wd.d.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((Wd.d[0] == 0) || (v15 = Wd.d[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((Wd.d[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (Wd.class == 0) {
            // goto LABEL_41;
        }
        if (Wd.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (Wd.e == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, Wd.class, Wd.e);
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
        if (Wd.class == 0) {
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
        if (Wd.class == 0) {
            // goto LABEL_41;
        }
        if (Wd.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, Wd.class, Wd.d);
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

    // native EA: 0x46ef41eca370  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef41eca7f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (Wd.class == 0) {
            // goto LABEL_4;
        }
        if (Wd.a == 0) {
            // goto LABEL_4;
        }
        v30 = Wd.a(arg0);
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
                if (Wd.class == 0) {
                    // goto LABEL_4;
                }
                if (Wd.b == 0) {
                    // goto LABEL_4;
                }
                v30 = Wd.b(v30);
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

    // native EA: 0x46ef41ecabd0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (Wd.class == 0) {
            // goto LABEL_4;
        }
        if (Wd.a == 0) {
            // goto LABEL_4;
        }
        v150 = Wd.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Wd.d == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Wd.d == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Wd.d.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Wd.d[0] != 0) {
            v16 = Wd.d[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Wd.e == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Wd.e == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Wd.e.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Wd.e[0] != 0) {
                        v150 = Wd.e[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Wd.e[0] != 0) {
                            v150 = Wd.e[0].substring(v151);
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
                            if (Wd.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Wd.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Wd.b(v150);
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
                            if (Wd.e[0] != 0) {
                                v150 = Wd.e[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Wd.e[0] != 0) {
                                    v150 = Wd.e[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Wd.e[0] != 0) {
                                        v150 = Wd.e[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Wd.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Wd.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Wd.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Wd.d == 0) {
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
                                                if (Wd.d == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Wd.d[(int)v151] = v124;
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
                                                        if (Wd.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Wd.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Wd.b(v150);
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
                                            if (Wd.e[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Wd.e[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(60519, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 60519, v94);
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
                                                if (((int)(NativeSupport.raw(60532, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 60532, v148);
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
                                            if (Wd.e[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Wd.e[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Wd.e[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Wd.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Wd.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Wd.b(&0x355F0FA8F16D5);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Wd.e[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Wd.class == 0) {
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
        v108 = Wd.d[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (Wd.d[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Wd.d[0].getKey();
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

    // native EA: 0x46ef41eccbe0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef41ecd360  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (Wd.class == 0) {
            // goto LABEL_4;
        }
        if (Wd.a == 0) {
            // goto LABEL_4;
        }
        v37 = Wd.a(arg0);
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
                if (Wd.class == 0) {
                    // goto LABEL_4;
                }
                if (Wd.b == 0) {
                    // goto LABEL_4;
                }
                v37 = Wd.b(v37);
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

    // native EA: 0x46ef41ecd7c0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (Wd.class == 0) {
            // goto LABEL_4;
        }
        if (Wd.a == 0) {
            // goto LABEL_4;
        }
        v315 = Wd.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Wd.d == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (Wd.d == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= Wd.d.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((Wd.d[0] == 0) || (v16 = Wd.d[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = Wd.d[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (Wd.d[0] != 0) {
                v315 = Wd.d[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.e == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.e.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.e[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.e[0].substring(v316);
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
        if (Wd.class == 0) {
            // goto LABEL_4;
        }
        if (Wd.b == 0) {
            // goto LABEL_4;
        }
        v315 = Wd.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.e[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.e[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.e[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.e[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.e[0].substring(v316);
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
                if (Wd.class == 0) {
                    // goto LABEL_4;
                }
                if (Wd.b == 0) {
                    // goto LABEL_4;
                }
                v315 = Wd.b(v315);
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
        if (Wd.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (Wd.a == 0) {
                // goto LABEL_4;
            }
            v315 = Wd.a(&AbstractMap.SimpleImmutableEntry.e[0]);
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
            if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.e[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(60520, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 60520, v105);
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
            if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.e[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = Wd.b(&0x355F0FA8F16D5);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.e[0].getInterfaces();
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
                            if (Wd.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Wd.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = Wd.b(v315);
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
                        if (Wd.d == 0) {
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
                        if (Wd.d == 0) {
                            // goto LABEL_289;
                        }
                        Wd.d[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(60521, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 60521, v172);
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
                        if (((int)(NativeSupport.raw(60522, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 60522, v197);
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
                        if (Wd.d[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Wd.d[0].getName();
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
                        if (Wd.d[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Wd.d[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.e[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.e[0][0];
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
                                if (((int)(NativeSupport.raw(60523, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 60523, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.e[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.e[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.e[0].toString();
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
                        if (Wd.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Wd.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = Wd.b(&0x355F0FA8F16D5);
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
            if (Wd.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.d == 0) {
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
        if (Class.d == 0) {
            // goto LABEL_289;
        }
        Class.d[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef41ed0ce0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 201)) > 0x36) || (, !(_bittest64(&0x40001000000003, (int)(v139 + 55))))) {
            if (Wd.class == 0) {
                // goto LABEL_18;
            }
            if (Wd.class == 0) {
                // goto LABEL_18;
            }
            v16 = env;
            if (Wd.d == 0) {
                // goto LABEL_44;
            }
            v139 = NativeSupport.raw(a1, Wd.class, Wd.d, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_18:
                v25 = NativeSupport.exceptionOccurred();
                // goto LABEL_19;
            }
            v46 = env;
            if (Wd.d == 0) {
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
            v139 = NativeSupport.raw(a1, Wd.class, Wd.d);
            if (NativeSupport.hasException()) {
                // label LABEL_47:
                v47 = NativeSupport.exceptionOccurred();
                // goto LABEL_219;
            }
            v67 = env;
            if (Wd.a == 0) {
                // goto LABEL_105;
            }
            v140 = NativeSupport.raw(a1, Wd.class, Wd.a, arg4);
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
                                if (v139 == 77) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_47;
                                    }
                                } else {
                                    if (v139 == 80) {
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
        if (Wd.class == 0) {
            // goto LABEL_18;
        }
        if (Wd.class == 0) {
            // goto LABEL_18;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, Wd.class, Wd.c, arg4);
        v20 = env;
        if (Wd.d == 0) {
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
        v139 = NativeSupport.raw(a1, Wd.class, Wd.d);
        if (NativeSupport.hasException()) {
            // label LABEL_13:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_197;
        }
        v50 = env;
        if (Wd.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_197;
        }
        v140 = NativeSupport.raw(a1, Wd.class, Wd.a, arg4);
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
                            case 201:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 202:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_13;
                                }
                                break;
                            case 237:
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
        if (((int)(NativeSupport.raw(60524, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 60524, v93);
        }
        if (v139 == 0) {
            // goto LABEL_155;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(60525, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 60525, v111);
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
        if (((int)(NativeSupport.raw(60526, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 60526, v114);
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

    // native EA: 0x46ef41ed2af0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = Wd.a(arg0);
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

    // native EA: 0x46ef41ed3170  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Wd.class == 0) {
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
        if (Wd.class == 0) {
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
        if (((int)(NativeSupport.raw(60527, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 60527, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(60528, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 60528, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(60529, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 60529, v79);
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
            super.<init>(v86, Wd.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef41ed4320  (()V)
    // lift confidence: low
    private static void _bcb5bfb92affaae162f0df85aa145862() {
            long v23;
            long v24;
            long v28;
            long v29;
            long v33;
            long v35;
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
            long v109;
            long v120;
            byte v128;
            byte v129;
            byte v130;
            long v134;
            long v135;
            long v141;
            int v142;
            Object[] v144 = new Object[4];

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
            // goto LABEL_129;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.ai == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Wd.class == 0) {
            // goto LABEL_4;
        }
        if (Wd.a == 0) {
            // goto LABEL_4;
        }
        Wd.a = odd.ai(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (Wd.d == 0) {
            // goto LABEL_4;
        }
        Wd.d = new Object[(int)40];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (Wd.e == 0) {
            // goto LABEL_4;
        }
        Wd.e = new String[(int)40];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Wd.a == 0) {
            // goto LABEL_4;
        }
        Wd.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Wd.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v23 = Wd.a ^ 0x3F37EB3D3638;
        if (((int)(NativeSupport.raw(60530, v135))) != 0) {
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
            v135 = v41.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v43 = NewGlobalRef(v135);
            v24 = sub_46EF4360ED20(env, 60530, v43);
        }
        v28 = Cipher.getInstance(v24);
        if (((int)(NativeSupport.raw(60531, v134))) != 0) {
        } else {
            __rdtsc();
            v44 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v134 = v44.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v46 = NewGlobalRef(v134);
            v29 = sub_46EF4360ED20(env, 60531, v46);
        }
        v33 = new byte[8];
        if (v33 != 0) {
            v35 = HIBYTE(Wd.a);
            v120 = (int)(((int)(v35 >>> 32)) >>> 32);
            v120 = (byte)v35;
            if ((((int)0) >= v33.length) || (((int)0) < 0)) {
                // label LABEL_132:
                // label LABEL_130:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v33, (int)0, 1, v120);
            while (1) {
                v120 = (int)((byte)(((long)(v23 << 8)) >> 56));
                if (v33 == 0) {
                    break;
                }
                if ((((int)1) >= v33.length) || (((int)1) < 0)) {
                    // goto LABEL_132;
                }
                NativeSupport.setByteArrayRegion(v33, (int)1, 1, v120);
                if (0 >= 0xFF) {
                    v141 = Cipher.getInstance(v24);
                    v142 = SecretKeyFactory.getInstance(v29);
                    SecretKeyFactory.getInstance(v29) = v142;
                } else {
                    v48 = 0 + 1;
                }
                if (8 == 64) {
                    if (v33 == 0) {
                        break;
                    }
                    super.<init>(v33);
                    if ((SecretKeyFactory.getInstance(v29)) == 0) {
                        break;
                    }
                    v58 = new IvParameterSpec();
                    if (v58 != 0) {
                        if (v58 == 0) {
                            break;
                        }
                        super.<init>(new byte[8]);
                        if (v141 == 0) {
                            break;
                        }
                        v141.init(2, SecretKeyFactory.getInstance(v29).generateSecret(v33), v58);
                        v64 = new byte[8];
                        if (v64 != 0) {
                            if (((int)0) >= v64.length) {
                                // goto LABEL_132;
                            }
                            if (((int)0) < 0) {
                                // goto LABEL_132;
                            }
                            v130 = (int)(SHIBYTE(0xF6074C0CBF746B8));
                            NativeSupport.setByteArrayRegion(v64, (int)0, 1, v130, Cipher.class);
                            if (((int)1) >= v64.length) {
                                // goto LABEL_132;
                            }
                            if (((int)1) < 0) {
                                // goto LABEL_132;
                            }
                            v129 = (int)(SBYTE6(0xF6074C0CBF746B8));
                            NativeSupport.setByteArrayRegion(v64, (int)1, 1, v129);
                            if (((int)2) >= v64.length) {
                                // goto LABEL_132;
                            }
                            if (((int)2) < 0) {
                                // goto LABEL_132;
                            }
                            v128 = (int)(SBYTE5(0xF6074C0CBF746B8));
                            NativeSupport.setByteArrayRegion(v64, (int)2, 1, v128);
                            v72 = (int)(0xF6074C0CBF746B8 >>> 32);
                            v72 = SBYTE4(0xF6074C0CBF746B8);
                            if (((int)3) >= v64.length) {
                                // goto LABEL_132;
                            }
                            if (((int)3) < 0) {
                                // goto LABEL_132;
                            }
                            NativeSupport.setByteArrayRegion(v64, (int)3, 1, v72);
                            v75 = 0xF6074C0CBF746B8 >> 24;
                            v75 = SBYTE3(0xF6074C0CBF746B8);
                            if (((int)4) >= v64.length) {
                                // goto LABEL_132;
                            }
                            if (((int)4) < 0) {
                                // goto LABEL_132;
                            }
                            NativeSupport.setByteArrayRegion(v64, (int)4, 1, v75);
                            v78 = 0xF6074C0CBF746B8 >> 16;
                            v78 = SBYTE2(0xF6074C0CBF746B8);
                            if (((int)5) >= v64.length) {
                                // goto LABEL_132;
                            }
                            if (((int)5) < 0) {
                                // goto LABEL_132;
                            }
                            NativeSupport.setByteArrayRegion(v64, (int)5, 1, v78);
                            v81 = 0xF6074C0CBF746B8 >> 8;
                            v81 = SBYTE1(0xF6074C0CBF746B8);
                            if (((int)6) >= v64.length) {
                                // goto LABEL_132;
                            }
                            if (((int)6) < 0) {
                                // goto LABEL_132;
                            }
                            NativeSupport.setByteArrayRegion(v64, (int)6, 1, v81);
                            if ((((int)7) >= v64.length) || (((int)7) < 0)) {
                                // goto LABEL_132;
                            }
                            NativeSupport.setByteArrayRegion(v64, (int)7, 1, &0xF6074C0CBF746B8);
                            if (v28 == 0) {
                                break;
                            }
                            v87 = v28.doFinal(v64);
                            if ((v28.doFinal(v64)) == 0) {
                                break;
                            }
                            v88 = v28.doFinal(v64).length;
                            if (((int)0) >= v88) {
                                // goto LABEL_132;
                            }
                            if (((int)0) < 0) {
                                // goto LABEL_132;
                            }
                            v89 = GetPrimitiveArrayCritical(v87, 0);
                            ReleasePrimitiveArrayCritical(v87, v89, 2);
                            if (((int)1) >= v87.length) {
                                // goto LABEL_132;
                            }
                            if (((int)1) < 0) {
                                // goto LABEL_132;
                            }
                            v91 = GetPrimitiveArrayCritical(v87, 0);
                            ReleasePrimitiveArrayCritical(v87, v91, 2);
                            if (((int)2) >= v87.length) {
                                // goto LABEL_132;
                            }
                            if (((int)2) < 0) {
                                // goto LABEL_132;
                            }
                            v93 = GetPrimitiveArrayCritical(v87, 0);
                            ReleasePrimitiveArrayCritical(v87, v93, 2);
                            if (((int)3) >= v87.length) {
                                // goto LABEL_132;
                            }
                            if (((int)3) < 0) {
                                // goto LABEL_132;
                            }
                            v95 = GetPrimitiveArrayCritical(v87, 0);
                            ReleasePrimitiveArrayCritical(v87, v95, 2);
                            if (((int)4) >= v87.length) {
                                // goto LABEL_132;
                            }
                            if (((int)4) < 0) {
                                // goto LABEL_132;
                            }
                            v97 = GetPrimitiveArrayCritical(v87, 0);
                            ReleasePrimitiveArrayCritical(v87, v97, 2);
                            if (((int)5) >= v87.length) {
                                // goto LABEL_132;
                            }
                            if (((int)5) < 0) {
                                // goto LABEL_132;
                            }
                            v99 = GetPrimitiveArrayCritical(v87, 0);
                            ReleasePrimitiveArrayCritical(v87, v99, 2);
                            if (((int)6) >= v87.length) {
                                // goto LABEL_132;
                            }
                            if (((int)6) < 0) {
                                // goto LABEL_132;
                            }
                            v101 = GetPrimitiveArrayCritical(v87, 0);
                            ReleasePrimitiveArrayCritical(v87, v101, 2);
                            if ((((int)7) >= v87.length) || (((int)7) < 0)) {
                                // goto LABEL_132;
                            }
                            v103 = GetPrimitiveArrayCritical(v87, 0);
                            ReleasePrimitiveArrayCritical(v87, v103, 2);
                            if ((v48 - 255) <= 0xFFFFFEFF) {
                            }
                            Wd.c = 0xF6074C0CBF746B8;
                            v109 = new HashMap();
                            if (v109 != 0) {
                                if (v109 == 0) {
                                    break;
                                }
                                super.<init>();
                                Wd.b = v109;
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_129:
            // goto LABEL_130;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
