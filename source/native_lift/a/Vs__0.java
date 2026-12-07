package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/Vs
public class Vs extends Vb {

     IZ this$0; // La/IZ;
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public Vs(IZ arg0) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef41de5250  (()Z)
    // lift confidence: low
    protected boolean Z() {
            long v8;
            long v10;
            long v15;
            long v16;
            long v20;
            long v27;
            long v28;
            long v34;
            long v35;
            long v39;
            long v41;
            long v46;
            long v47;
            long v51;
            long v54;
            long v56;
            long v63;
            long v68;
            long v74;
            long v77;
            long v79;
            long v85;
            long v89;
            long v90;
            long v93;
            long v96;
            long v97;
            long v103;
            long v104;
            long v108;
            long v110;
            long v111;
            long v113;
            long v115;
            long v121;
            long v125;
            long v128;
            long v129;
            long v135;
            long v138;
            long v140;
            long v146;
            long v148;
            long v151;
            long v155;
            long v157;
            long v163;
            long v164;
            long v169;
            long v171;
            long v174;
            long v175;
            long v177;
            long v179;
            long v180;
            long v186;
            long v187;
            long v191;
            long v193;
            long v194;
            long v196;
            long v199;
            long v203;
            long v205;
            long v210;
            long v211;
            long v216;
            long v218;
            long v221;
            long v222;
            long v226;
            long v227;
            long v233;
            long v234;
            long v238;
            long v240;
            long v241;
            long v243;
            long v250;
            long v252;
            long v258;
            long v259;
            long v264;
            long v266;
            long v269;
            long v270;
            long v272;
            long v274;
            long v277;
            long v282;
            long v283;
            long v287;
            double v289;
            long v298;
            long v305;
            long v310;
            long v315;
            long v316;
            long v320;
            long v321;
            long v324;
            long v326;
            long v333;
            long v338;
            long v347;
            long v349;
            long v355;
            long v357;
            long v360;
            long v364;
            long v370;
            long v374;
            long v381;
            long v389;
            long v398;
            long v400;
            long v406;
            long v408;
            long v414;
            long v418;
            long v424;
            long v428;
            long v430;
            long v433;
            long v438;
            long v447;
            long v456;
            long v458;
            long v464;
            long v467;
            long v469;
            long v471;
            long v473;
            long v479;
            Object[] v480 = new Object[4];
            long v481;
            long v482;
            long v483;

        v8 = Vs.a ^ 0x7E239AF6E16D;
        if (((int)(NativeSupport.raw(61594, v481))) == 0) {
            v54 = Object.lookup();
            return false;
            v56 = new Class[3];
            v56[0] = MethodHandles.Lookup.class;
            v56[1] = String.class;
            v56[2] = MethodType.class;
            v63 = MethodType.methodType();
            v482 = v54.findStatic();
            return false;
            v68 = new Class[2];
            v74 = GetStaticObjectField(Long.class);
            v68[0] = v74;
            v68[1] = Long.TYPE;
            v77 = MethodType.methodType();
            v79 = new Object[3];
            v79[0] = v54;
            v79[1] = "T";
            v79[2] = v77;
            v481 = InternalUtil.invokeMethodHandle();
            v481 = InternalUtil.spreadOf();
            v85 = NewGlobalRef(v481);
            v481 = sub_46EF4360ED20(a1, 61594, v85);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        if (self == 0) {
        }
        if (self.this$0 == 0) {
        }
        if (self == 0) {
            v89 = env;
            if (NullPointerException.class == 0) {
                // label LABEL_141:
                v90 = NativeSupport.raw(a1);
                // goto LABEL_89;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_88;
            }
        }
        if (Vs.class == 0) {
            // goto LABEL_88;
        }
        if (self.this$0 == 0) {
            // goto LABEL_88;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        if (((int)(NativeSupport.raw(61595, v481))) != 0) {
            // goto LABEL_29;
        }
        if (Object.class == 0) {
            // goto LABEL_88;
        }
        if (lookup == 0) {
            // goto LABEL_88;
        }
        v113 = Object.lookup();
        // goto LABEL_88;
        v27 = env;
        if (Class.class == 0) {
            // goto LABEL_183;
        }
        v115 = NativeSupport.raw(a1, 3, Class.class, 0);
        v27 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_183;
        }
        NativeSupport.raw(a1, v115, 0, MethodHandles.Lookup.class);
        v27 = env;
        if (String.class == 0) {
            // goto LABEL_183;
        }
        NativeSupport.raw(a1, v115, 1, String.class);
        v27 = env;
        if (MethodType.class == 0) {
            // goto LABEL_183;
        }
        NativeSupport.raw(a1, v115, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_88;
        }
        v121 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        if (Vs.class == 0) {
            // goto LABEL_88;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_88;
        }
        v125 = env;
        if (self.findStatic == 0) {
            v90 = NativeSupport.raw(a1);
            // label LABEL_89:
            v93 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // label LABEL_106:
                // goto LABEL_328;
            }
            if ((NativeSupport.raw(a1, v90, Pl.class)) == 0) {
                if ((v90 instanceof Pl) == 0) {
                    // goto LABEL_328;
                }
                // label LABEL_164:
                // goto LABEL_165;
            }
            if (((int)(NativeSupport.raw(61596, v481))) != 0) {
                // label LABEL_92:
                v96 = env;
                v97 = NativeSupport.raw(a1, 3, Object.class, 0);
                v97[0] = v90;
                v103 = Long.valueOf();
                v97[1] = v103;
                v104 = Long.valueOf();
                v97[2] = v104;
                v108 = InternalUtil.invokeSpread();
                if (v108 != 0) {
                    Throw();
                } else {
                    v272 = env;
                    if (NullPointerException.class == 0) {
                        v111 = NativeSupport.raw(a1);
                        // goto LABEL_162;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_112;
                // goto LABEL_161;
            }
            // label LABEL_112:
            v111 = NativeSupport.exceptionOccurred();
            // label LABEL_162:
            v177 = env;
            if (Pl.class == 0) {
                // goto LABEL_327;
            }
            if ((NativeSupport.raw(a1, v111, Pl.class)) == 0) {
                // goto LABEL_328;
            }
            // goto LABEL_164;
            v96 = env;
            if (Class.class == 0) {
                // goto LABEL_161;
            }
            v148 = NativeSupport.raw(a1, 3, Class.class, 0);
            v96 = env;
            // label LABEL_161:
            v111 = NativeSupport.raw(a1);
            // goto LABEL_162;
            NativeSupport.raw(a1, v148, 2, v151);
            if (methodType == 0) {
                // goto LABEL_112;
            }
            v155 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_112;
            }
            // goto LABEL_112;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_112;
            }
            v157 = env;
            if (self.findStatic == 0) {
                v111 = NativeSupport.raw(a1);
                // goto LABEL_162;
            }
            v469 = NativeSupport.raw(a1, "a");
            v110.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_112;
            }
            if (Pl.class == 0) {
                // goto LABEL_248;
            }
            v163 = env;
            v164 = NativeSupport.raw(a1, 3, Class.class, 0, v469, v155);
            v163 = env;
            NativeSupport.raw(a1, v164, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_160;
            }
            v169 = env;
            if (Long.TYPE == 0) {
                v175 = NativeSupport.raw(a1);
                // goto LABEL_383;
            }
            v171 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v164[1] = v171;
            v164[2] = Long.TYPE;
            // label LABEL_160:
            // label LABEL_383:
            if ((v175 instanceof Pl) == 0) {
                // goto LABEL_432;
            }
            // label LABEL_165:
            if (((int)(NativeSupport.raw(61597, v481))) != 0) {
                // goto LABEL_166;
            }
            // label LABEL_182:
            v194 = NativeSupport.exceptionOccurred();
            // label LABEL_204:
            v177 = env;
            if (Pl.class == 0) {
                // goto LABEL_327;
            }
            if ((NativeSupport.raw(a1, v194, Pl.class)) == 0) {
                // goto LABEL_328;
            }
            // goto LABEL_207;
            v179 = env;
            if (Class.class == 0) {
                // goto LABEL_203;
            }
            v196 = NativeSupport.raw(a1, 3, Class.class, 0);
            v179 = env;
            // label LABEL_203:
            v194 = NativeSupport.raw(a1);
            // goto LABEL_204;
            NativeSupport.raw(a1, v196, 2, v199);
            if (methodType == 0) {
                // goto LABEL_182;
            }
            v203 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_182;
            }
            // goto LABEL_182;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_182;
            }
            v205 = env;
            if (self.findStatic == 0) {
                v194 = NativeSupport.raw(a1);
                // goto LABEL_204;
            }
            v471 = NativeSupport.raw(a1, "a");
            v193.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_182;
            }
            v210 = env;
            v211 = NativeSupport.raw(a1, 3, Class.class, 0, v471, v203);
            v210 = env;
            NativeSupport.raw(a1, v211, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_202;
            }
            v216 = env;
            if (Long.TYPE == 0) {
                v222 = NativeSupport.raw(a1);
                // goto LABEL_419;
            }
            v218 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v211[1] = v218;
            v211[2] = Long.TYPE;
            // label LABEL_202:
            // label LABEL_419:
            if ((v222 instanceof Pl) == 0) {
                // goto LABEL_432;
            }
            // label LABEL_207:
            if (((int)(NativeSupport.raw(61598, v481))) != 0) {
                // label LABEL_208:
                v226 = env;
                if (Object.class == 0) {
                    // goto LABEL_311;
                }
                v227 = NativeSupport.raw(a1, 3, Object.class, 0);
                v227[0] = v222;
                if (Long.class == 0) {
                    // goto LABEL_224;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_224;
                }
                v233 = Long.valueOf();
                v227[1] = v233;
                if (NativeSupport.hasException()) {
                    // goto LABEL_224;
                }
                v234 = Long.valueOf();
                v227[2] = v234;
                if (NativeSupport.hasException()) {
                    // goto LABEL_224;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_224;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_224;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_224;
                }
                v238 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_224;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_224;
                }
                if (v238 == 0) {
                    // goto LABEL_358;
                }
                Throw();
                // label LABEL_224:
                v241 = NativeSupport.exceptionOccurred();
                // goto LABEL_312;
            }
            if (Object.class == 0) {
                // goto LABEL_224;
            }
            if (lookup == 0) {
                // goto LABEL_224;
            }
            v240 = Object.lookup();
            // goto LABEL_224;
            v226 = env;
            if (Class.class == 0) {
                // goto LABEL_311;
            }
            v243 = NativeSupport.raw(a1, 3, Class.class, 0);
            v226 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_311;
            }
            NativeSupport.raw(a1, v243, 0, MethodHandles.Lookup.class);
            v226 = env;
            if (String.class == 0) {
                // goto LABEL_311;
            }
            NativeSupport.raw(a1, v243, 1, String.class);
            v226 = env;
            if (MethodType.class == 0) {
                // goto LABEL_311;
            }
            NativeSupport.raw(a1, v243, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_224;
            }
            v250 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_224;
            }
            // goto LABEL_224;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_224;
            }
            v252 = env;
            if (self.findStatic == 0) {
                v241 = NativeSupport.raw(a1);
                // goto LABEL_312;
            }
            v473 = NativeSupport.raw(a1, "a");
            v240.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_224;
            }
            v258 = env;
            v259 = NativeSupport.raw(a1, 3, Class.class, 0, v473, v250);
            v258 = env;
            NativeSupport.raw(a1, v259, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_243:
                v270 = NativeSupport.exceptionOccurred();
                // goto LABEL_430;
            }
            v264 = env;
            if (Long.TYPE == 0) {
                v270 = NativeSupport.raw(a1);
                // goto LABEL_430;
            }
            v266 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v259[1] = v266;
            v259[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_243;
            }
            v269 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_243;
            }
            v258 = env;
            v418 = NativeSupport.raw(a1, 3, Object.class, 0, v259);
            v418[0] = v240;
            v418[1] = "T";
            v418[2] = v269;
            v481 = InternalUtil.invokeMethodHandle();
            v481 = InternalUtil.spreadOf();
            v424 = NewGlobalRef(v481);
            v481 = sub_46EF4360ED20(a1, 61598, v424);
            // goto LABEL_208;
            // goto LABEL_243;
            v270 = NativeSupport.raw(a1);
            // label LABEL_430:
            if ((v270 instanceof Pl) != 0) {
                // goto LABEL_315;
            }
            // label LABEL_432:
            v321 = env;
            // goto LABEL_329;
            // goto LABEL_248;
            v210 = env;
            v408 = NativeSupport.raw(a1, 3, Object.class, 0, v211);
            v408[0] = v193;
            v408[1] = "T";
            v408[2] = v221;
            v481 = InternalUtil.invokeMethodHandle();
            v481 = InternalUtil.spreadOf();
            v414 = NewGlobalRef(v481);
            v481 = sub_46EF4360ED20(a1, 61597, v414);
            // label LABEL_166:
            v179 = env;
            v180 = NativeSupport.raw(a1, 3, Object.class, 0);
            v180[0] = v270;
            v186 = Long.valueOf();
            v180[1] = v186;
            v187 = Long.valueOf();
            v180[2] = v187;
            v191 = InternalUtil.invokeSpread();
            if (v191 != 0) {
                Throw();
            } else {
                v274 = env;
                if (NullPointerException.class == 0) {
                    v194 = NativeSupport.raw(a1);
                    // goto LABEL_204;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_182;
            // goto LABEL_203;
            // goto LABEL_202;
            v222 = NativeSupport.raw(a1);
            // goto LABEL_419;
            // label LABEL_248:
            NativeSupport.exceptionOccurred();
            // goto LABEL_106;
            v163 = env;
            v364 = NativeSupport.raw(a1, 3, Object.class, 0, v164);
            v364[0] = v110;
            v364[1] = "T";
            v364[2] = v174;
            v481 = InternalUtil.invokeMethodHandle();
            v481 = InternalUtil.spreadOf();
            v370 = NewGlobalRef(v481);
            v481 = sub_46EF4360ED20(a1, 61596, v370);
            // goto LABEL_92;
            // goto LABEL_160;
            v175 = NativeSupport.raw(a1);
            // goto LABEL_383;
        }
        v467 = NativeSupport.raw(a1, "a");
        v483 = v113.findStatic();
        // goto LABEL_88;
        v27 = env;
        // label LABEL_183:
        v90 = NativeSupport.raw(a1);
        // goto LABEL_89;
        NativeSupport.raw(a1, v128, 0, v129);
        if (Long.class == 0) {
            // label LABEL_88:
            v90 = NativeSupport.exceptionOccurred();
            // goto LABEL_89;
        }
        v89 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_141;
        }
        v135 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v128[1] = v135;
        v128[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_88;
        }
        v138 = MethodType.class.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        v27 = env;
        if (Object.class == 0) {
            // goto LABEL_183;
        }
        v140 = NativeSupport.raw(a1, 3, Object.class, 0, v128);
        v140[0] = v113;
        v140[1] = "W";
        v140[2] = v138;
        if (InternalUtil.class == 0) {
            // goto LABEL_88;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_88;
        }
        v481 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_88;
        }
        v481 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        v146 = NewGlobalRef(v481);
        v481 = sub_46EF4360ED20(a1, 61595, v146);
        // label LABEL_29:
        v27 = env;
        if (Object.class == 0) {
            // goto LABEL_183;
        }
        v28 = NativeSupport.raw(a1, 3, Object.class, 0);
        v28[0] = v191;
        if (Long.class == 0) {
            // goto LABEL_88;
        }
        if (Long.class == 0) {
            // goto LABEL_88;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_88;
        }
        v34 = Long.valueOf();
        v28[1] = v34;
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        v35 = Long.valueOf();
        v28[2] = v35;
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_88;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_88;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_88;
        }
        v39 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        if (v39 == 0) {
            // goto LABEL_295;
        }
        if (v20 != 0) {
            // label LABEL_42:
            if (((int)(NativeSupport.raw(61601, v481))) == 0) {
                v360 = Object.lookup();
                return false;
                v374 = new Class[3];
                v374[0] = MethodHandles.Lookup.class;
                v374[1] = String.class;
                v374[2] = MethodType.class;
                v381 = MethodType.methodType();
                return false;
                v360.findStatic();
                v389 = new Class[3];
                v389[0] = Object.class;
                v389[1] = Long.TYPE;
                v389[2] = Long.TYPE;
                v398 = MethodType.methodType();
                v400 = new Object[3];
                v400[0] = v360;
                v400[1] = "W";
                v400[2] = v398;
                v481 = InternalUtil.invokeMethodHandle();
                v481 = InternalUtil.spreadOf();
                v406 = NewGlobalRef(v481);
                v481 = sub_46EF4360ED20(a1, 61601, v406);
            }
            v41 = new Object[3];
            v41[0] = self.this$0.e0;
            v46 = Long.valueOf();
            v41[1] = v46;
            v47 = Long.valueOf();
            v41[2] = v47;
            v51 = InternalUtil.invokeSpread();
            v479 = (int)(v51.booleanValue());
            return false;
        }
        if (self.this$0.e0 == 0) {
            // label LABEL_295:
            if (self == 0) {
                v357 = env;
                if (NullPointerException.class == 0) {
                    // label LABEL_369:
                    v241 = NativeSupport.raw(a1);
                    // label LABEL_312:
                    v177 = env;
                    if ((NativeSupport.raw(a1, v241, Pl.class)) != 0) {
                        // label LABEL_315:
                        if (((int)(NativeSupport.raw(61599, v481))) == 0) {
                            v324 = Object.lookup();
                            return false;
                            v326 = new Class[3];
                            v326[0] = MethodHandles.Lookup.class;
                            v326[1] = String.class;
                            v326[2] = MethodType.class;
                            v333 = MethodType.methodType();
                            return false;
                            v324.findStatic();
                            return false;
                            v338 = new Class[3];
                            v338[0] = Object.class;
                            v338[1] = Long.TYPE;
                            v338[2] = Long.TYPE;
                            v347 = MethodType.methodType();
                            v349 = new Object[3];
                            v349[0] = v324;
                            v349[1] = "T";
                            v349[2] = v347;
                            v481 = InternalUtil.invokeMethodHandle();
                            v481 = InternalUtil.spreadOf();
                            v355 = NewGlobalRef(v481);
                            v481 = sub_46EF4360ED20(a1, 61599, v355);
                        }
                        v310 = new Object[3];
                        v310[0] = v241;
                        v315 = Long.valueOf();
                        v310[1] = v315;
                        v316 = Long.valueOf();
                        v310[2] = v316;
                        v320 = InternalUtil.invokeSpread();
                        if (v320 == 0) {
                            // goto LABEL_361;
                        }
                        v321 = env;
                        // label LABEL_329:
                        NativeSupport.raw(a1);
                        return false;
                    }
                    // label LABEL_328:
                    v321 = env;
                    // goto LABEL_329;
                    // label LABEL_327:
                    NativeSupport.raw(a1);
                    // goto LABEL_328;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_224;
                }
            }
            if (Vs.class == 0) {
                // goto LABEL_224;
            }
            if (self.this$0 == 0) {
                // goto LABEL_224;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_224;
            }
            if (Object.class == 0) {
                // goto LABEL_224;
            }
            // goto LABEL_224;
            if (Long.class == 0) {
                // goto LABEL_224;
            }
            if (Long.class == 0) {
                // goto LABEL_224;
            }
            v226 = env;
            if (NativeSupport.hasException()) {
                // goto LABEL_224;
            }
            v305 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+2);
        // [invalid target] Vs.a ^ 0x2A83B2516F4E[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_224;
            }
            if (IZ.class == 0) {
                // goto LABEL_224;
            }
            if (self.L == 0) {
                // goto LABEL_224;
            }
            if (v320.this$0 != 0) {
                v320.this$0.L(Vs.a ^ 0x2A83B2516F4E);
                return false;
                // goto LABEL_224;
            }
            // label LABEL_358:
            v357 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_224;
            // goto LABEL_369;
            // label LABEL_311:
            v241 = NativeSupport.raw(a1);
            // goto LABEL_312;
        }
        if (((int)(NativeSupport.raw(61600, v481))) == 0) {
            v428 = Object.lookup();
            return false;
            v430 = new Class[3];
            v433 = env;
            NativeSupport.raw(a1, v430, 0, MethodHandles.Lookup.class);
            v430[1] = String.class;
            v430[2] = MethodType.class;
            v438 = MethodType.methodType();
            v483 = v428.findStatic();
            v447 = new Class[3];
            v447[0] = Object.class;
            v447[1] = Long.TYPE;
            v447[2] = Long.TYPE;
            v456 = MethodType.methodType();
            v458 = new Object[3];
            v458[0] = v428;
            v458[1] = "W";
            v458[2] = v456;
            v481 = InternalUtil.invokeMethodHandle();
            v481 = InternalUtil.spreadOf();
            v464 = NewGlobalRef(v481);
            v481 = sub_46EF4360ED20(a1, 61600, v464);
        }
        v277 = new Object[3];
        v277[0] = self.this$0.e0;
        v282 = Long.valueOf();
        v277[1] = v282;
        v283 = Long.valueOf();
        v277[2] = v283;
        v287 = InternalUtil.invokeSpread();
        v289 = v287.floatValue();
        self.this$0.eE = /*value unresolved*/ 0;
        v298 = Long.valueOf(Vs.a ^ 0x50CBA97C9C7);
        // [invalid target] Vs.a ^ 0x50CBA97C9C7[0] = /*value unresolved*/ null;
        if (self.this$0 != 0) {
            self.this$0.J(Vs.a ^ 0x50CBA97C9C7);
            // goto LABEL_42;
        }
        // label LABEL_361:
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef41deabb0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef41deabc0  ((JJ)I)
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
        if (Vs.class == 0) {
            // goto LABEL_138;
        }
        if (Vs.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Vs.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= Vs.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (Vs.c[0] != 0) {
            // goto LABEL_7;
        }
        if (Vs.class == 0) {
            // goto LABEL_138;
        }
        if (Vs.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Vs.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= Vs.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((Vs.b[0] != 0) && ((Vs.b[0] instanceof String) != 0)) {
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
                    v62 = ((-9) + ((v5 >> 35) & 0x7F)) + ((((-9) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = Vs.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (Vs.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = Vs.b[0].toCharArray();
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
                        if (Vs.class == 0) {
                            break;
                        }
                        if (Vs.c == 0) {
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
                        if (Vs.c == 0) {
                            // goto LABEL_135;
                        }
                        Vs.c[(int)v6] = v50;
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

    // native EA: 0x46ef41deba80  (()V)
    // lift confidence: low
    private static void b() {
            long v34;
            long v36;
            long v38;
            long v40;
            long v41;
            long v43;
            long v44;
            long v46;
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
            long v81;
            long v82;
            long v83;
            long v84;
            long v85;
            long v86;
            long v87;
            long v88;
            long v89;
            long v90;
            long v91;
            long v92;
            long v93;
            long v94;
            long v95;
            Object[] v119 = new Object[3];
            Object[] v122 = new Object[4];
            Object[] v124 = new Object[5];
            Object[] v127 = new Object[8];
            Object[] v130 = new Object[4];
            Object[] v131 = new Object[6];
            Object[] v132 = new Object[6];
            Object[] v133 = new Object[11];

        if (((int)(NativeSupport.raw(61602, v95))) != 0) {
            if (Vs.b == 0) {
                // goto LABEL_68;
            }
        } else {
            __rdtsc();
            v34 = NativeSupport.newString(&0x7001800640038);
            v95 = v34.intern();
            v36 = NewGlobalRef(v95);
            v95 = sub_46EF4360ED20(env, 61602, v36);
            if (Vs.b == 0) {
                // goto LABEL_68;
            }
        }
        Vs.b[0] = v95;
        if (((int)(NativeSupport.raw(61603, v94))) != 0) {
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&8323152);
            v94 = v38.intern();
            v40 = NewGlobalRef(v94);
            v94 = sub_46EF4360ED20(env, 61603, v40);
        }
        Vs.b[1] = v94;
        if (((int)(NativeSupport.raw(61604, v93))) != 0) {
        } else {
            __rdtsc();
            v41 = NativeSupport.newString(&0x170055006E0028);
            v93 = v41.intern();
            v43 = NewGlobalRef(v93);
            v93 = sub_46EF4360ED20(env, 61604, v43);
        }
        Vs.b[2] = v93;
        Vs.b[3] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(61605, v92))) != 0) {
            if (Vs.c == 0) {
                // goto LABEL_68;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v44 = NativeSupport.newString(stack);
            v92 = v44.intern();
            v46 = NewGlobalRef(v92);
            v92 = sub_46EF4360ED20(env, 61605, v46);
            if (Vs.c == 0) {
                // goto LABEL_68;
            }
        }
        Vs.c[3] = v92;
        if (((int)(NativeSupport.raw(61606, v91))) != 0) {
        } else {
            __rdtsc();
            v47 = NativeSupport.newString(&0x7400060020005A);
            v91 = v47.intern();
            v49 = NewGlobalRef(v91);
            v91 = sub_46EF4360ED20(env, 61606, v49);
        }
        Vs.b[4] = v91;
        if (((int)(NativeSupport.raw(61607, v90))) != 0) {
        } else {
            __rdtsc();
            v50 = NativeSupport.newString(&8323179);
            v90 = v50.intern();
            v52 = NewGlobalRef(v90);
            v90 = sub_46EF4360ED20(env, 61607, v52);
        }
        Vs.b[5] = v90;
        if (((int)(NativeSupport.raw(61608, v89))) != 0) {
        } else {
            __rdtsc();
            v53 = NativeSupport.newString(&0x520031002D0016);
            v89 = v53.intern();
            v55 = NewGlobalRef(v89);
            v89 = sub_46EF4360ED20(env, 61608, v55);
        }
        Vs.b[6] = v89;
        if (((int)(NativeSupport.raw(61609, v88))) != 0) {
        } else {
            __rdtsc();
            v56 = NativeSupport.newString(&0x1D001D00550011);
            v88 = v56.intern();
            v58 = NewGlobalRef(v88);
            v88 = sub_46EF4360ED20(env, 61609, v58);
        }
        Vs.b[7] = v88;
        Vs.b[8] = Float.TYPE;
        if (((int)(NativeSupport.raw(61610, v87))) != 0) {
            if (Vs.c != 0) {
                // goto LABEL_45;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v59 = NativeSupport.newString(stack);
            v87 = v59.intern();
            v61 = NewGlobalRef(v87);
            v87 = sub_46EF4360ED20(env, 61610, v61);
            if (Vs.c != 0) {
                // label LABEL_45:
                Vs.c[8] = v87;
                if (((int)(NativeSupport.raw(61611, v86))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v62 = NativeSupport.newString(stack);
                    v86 = v62.intern();
                    v64 = NewGlobalRef(v86);
                    v86 = sub_46EF4360ED20(env, 61611, v64);
                }
                Vs.b[9] = v86;
                if (((int)(NativeSupport.raw(61612, v85))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v65 = NativeSupport.newString(stack);
                    v85 = v65.intern();
                    v67 = NewGlobalRef(v85);
                    v85 = sub_46EF4360ED20(env, 61612, v67);
                }
                Vs.b[10] = v85;
                if (((int)(NativeSupport.raw(61613, v84))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v68 = NativeSupport.newString(stack);
                    v84 = v68.intern();
                    v70 = NewGlobalRef(v84);
                    v84 = sub_46EF4360ED20(env, 61613, v70);
                }
                Vs.b[11] = v84;
                if (((int)(NativeSupport.raw(61614, v83))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v71 = NativeSupport.newString(stack);
                    v83 = v71.intern();
                    v73 = NewGlobalRef(v83);
                    v83 = sub_46EF4360ED20(env, 61614, v73);
                }
                Vs.b[12] = v83;
                if (((int)(NativeSupport.raw(61615, v82))) != 0) {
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
                    v74 = NativeSupport.newString(stack);
                    v82 = v74.intern();
                    v76 = NewGlobalRef(v82);
                    v82 = sub_46EF4360ED20(env, 61615, v76);
                }
                Vs.b[13] = v82;
                if (((int)(NativeSupport.raw(61616, v81))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v77 = NativeSupport.newString(stack);
                    v81 = v77.intern();
                    v79 = NewGlobalRef(v81);
                    v81 = sub_46EF4360ED20(env, 61616, v79);
                }
                Vs.b[14] = v81;
                return;
            }
        }
        // label LABEL_68:
    }

    // native EA: 0x46ef41ded390  ((JJ)Ljava/lang/Class;)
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

        v53 = Vs.e(arg0);
        v54 = v53;
        if (Vs.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= Vs.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((Vs.b[0] == 0) || (v15 = Vs.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((Vs.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (Vs.class == 0) {
            // goto LABEL_41;
        }
        if (Vs.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (Vs.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, Vs.class, Vs.c);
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
        if (Vs.class == 0) {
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
        if (Vs.class == 0) {
            // goto LABEL_41;
        }
        if (Vs.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, Vs.class, Vs.b);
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

    // native EA: 0x46ef41dedb70  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef41dedff0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field d(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (Vs.class == 0) {
            // goto LABEL_4;
        }
        if (Vs.c == 0) {
            // goto LABEL_4;
        }
        v30 = Vs.c(arg0);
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
                if (Vs.class == 0) {
                    // goto LABEL_4;
                }
                if (Vs.d == 0) {
                    // goto LABEL_4;
                }
                v30 = Vs.d(v30);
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

    // native EA: 0x46ef41dee3d0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (Vs.class == 0) {
            // goto LABEL_4;
        }
        if (Vs.e == 0) {
            // goto LABEL_4;
        }
        v150 = Vs.e(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Vs.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (Vs.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= Vs.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (Vs.b[0] != 0) {
            v16 = Vs.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (Vs.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (Vs.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < Vs.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (Vs.c[0] != 0) {
                        v150 = Vs.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (Vs.c[0] != 0) {
                            v150 = Vs.c[0].substring(v151);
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
                            if (Vs.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Vs.f == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Vs.f(v150);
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
                            if (Vs.c[0] != 0) {
                                v150 = Vs.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (Vs.c[0] != 0) {
                                    v150 = Vs.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (Vs.c[0] != 0) {
                                        v150 = Vs.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = Vs.f(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (Vs.c == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = Vs.c(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (Vs.b == 0) {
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
                                                if (Vs.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                Vs.b[(int)v151] = v124;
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
                                                        if (Vs.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (Vs.d == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = Vs.d(v150);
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
                                            if (Vs.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Vs.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(61617, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 61617, v94);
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
                                                if (((int)(NativeSupport.raw(61618, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 61618, v148);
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
                                            if (Vs.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = Vs.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = Vs.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (Vs.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Vs.f == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = Vs.f(&0x26D934FA301B4);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = Vs.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (Vs.class == 0) {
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
        v108 = Vs.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (Vs.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = Vs.b[0].getKey();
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

    // native EA: 0x46ef41df03e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef41df0b60  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method d(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (Vs.class == 0) {
            // goto LABEL_4;
        }
        if (Vs.c == 0) {
            // goto LABEL_4;
        }
        v37 = Vs.c(arg0);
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
                if (Vs.class == 0) {
                    // goto LABEL_4;
                }
                if (Vs.d == 0) {
                    // goto LABEL_4;
                }
                v37 = Vs.d(v37);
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

    // native EA: 0x46ef41df0fc0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (Vs.class == 0) {
            // goto LABEL_4;
        }
        if (Vs.e == 0) {
            // goto LABEL_4;
        }
        v315 = Vs.e(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Vs.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (Vs.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= Vs.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((Vs.b[0] == 0) || (v16 = Vs.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = Vs.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (Vs.b[0] != 0) {
                v315 = Vs.b[0].getKey();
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
        if (Vs.class == 0) {
            // goto LABEL_4;
        }
        if (Vs.f == 0) {
            // goto LABEL_4;
        }
        v315 = Vs.f(v315);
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
                if (Vs.class == 0) {
                    // goto LABEL_4;
                }
                if (Vs.f == 0) {
                    // goto LABEL_4;
                }
                v315 = Vs.f(v315);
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
        if (Vs.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (Vs.c == 0) {
                // goto LABEL_4;
            }
            v315 = Vs.c(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (((int)(NativeSupport.raw(61619, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 61619, v105);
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
                v315 = Vs.f(&0x26D934FA301B4);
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
                            if (Vs.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Vs.d == 0) {
                                // goto LABEL_4;
                            }
                            v315 = Vs.d(v315);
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
                        if (Vs.b == 0) {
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
                        if (Vs.b == 0) {
                            // goto LABEL_289;
                        }
                        Vs.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(61620, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 61620, v172);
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
                        if (((int)(NativeSupport.raw(61621, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 61621, v197);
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
                        if (Vs.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Vs.b[0].getName();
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
                        if (Vs.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = Vs.b[0].getName();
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
                                if (((int)(NativeSupport.raw(61622, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 61622, v223);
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
                        if (Vs.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Vs.f == 0) {
                            // goto LABEL_4;
                        }
                        v315 = Vs.f(&0x26D934FA301B4);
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
            if (Vs.class == 0) {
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

    // native EA: 0x46ef41df44e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 213) {
            if ((((int)v138) != 77) && (((int)v138) != 81)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 241) || (((int)v138) == 214)) {
            // label LABEL_11:
            if (Vs.class == 0) {
                // goto LABEL_22;
            }
            if (Vs.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (Vs.g == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, Vs.class, Vs.g, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (Vs.b == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, Vs.class, Vs.b);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (Vs.e == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, Vs.class, Vs.e, arg4);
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
                        case 241:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 214:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 77:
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
        if (Vs.class == 0) {
            // goto LABEL_22;
        }
        if (Vs.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, Vs.class, Vs.h, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (Vs.b == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, Vs.class, Vs.b);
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
        if (Vs.e == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, Vs.class, Vs.e, arg4);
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
                                if (v138 == 84) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 87) {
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
        if (((int)(NativeSupport.raw(61623, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 61623, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(61624, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 61624, v110);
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
        if (((int)(NativeSupport.raw(61625, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 61625, v113);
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

    // native EA: 0x46ef41df6330  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = Vs.b(arg0);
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

    // native EA: 0x46ef41df69e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (Vs.class == 0) {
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
        if (Vs.class == 0) {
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
        if (((int)(NativeSupport.raw(61626, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 61626, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(61627, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 61627, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(61628, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 61628, v79);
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
            super.<init>(v86, Vs.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef41df7b90  (()V)
    // lift confidence: high
    private static void _2298c2017d27cca68342a29d31f9d809() {
            long v5;

        v5 = Object.lookup();
        if (v5 != 0) {
            Vs.a = odd.vI(v5.lookupClass());
            Vs.b = new Object[(int)15];
            Vs.c = new String[(int)15];
            Vs.b();
        }
    }

}
