package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/BA
public class BA extends B2 {

    private BooleanSupplier K; // Ljava/util/function/BooleanSupplier;
    private boolean z; // Z
    private CJJ y; // La/CJJ;
    private C01 i; // La/C01;
    private C01 h; // La/C01;
    private C01 R; // La/C01;
    private boolean n; // Z
    private zD s; // La/zD;
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap d; // Ljava/util/concurrent/ConcurrentMap;
    private static Map e; // Ljava/util/Map;
    private static Object[] j; // [Ljava/lang/Object;
    private static String[] k; // [Ljava/lang/String;

    public BA(xC arg0, AC arg1, BooleanSupplier arg2) {
        // non-native constructor; body in original jar
    }

    public BA(xC arg0, AC arg1, BooleanSupplier arg2, boolean arg3) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef36156280  (()Z)
    // lift confidence: low
    public boolean g() {
        // assembly fallback; JNI calls observed: GetStaticLongField, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, ExceptionOccurred, ExceptionClear, IsInstanceOf, ExceptionCheck, NewObjectArray, SetObjectArrayElement, SetObjectArrayElement, SetObjectArrayElement
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef36170800  (()Z)
    // lift confidence: low
    public boolean F() {
        // assembly fallback; JNI calls observed: CallBooleanMethodA x9, CallStaticObjectMethodA x27, CallVoidMethodA x18, ExceptionCheck x1040, ExceptionClear x577, ExceptionOccurred x860, GetBooleanField x2, GetObjectField x13, GetStaticLongField x1, GetStaticObjectField x212, IsInstanceOf x615, IsSameObject x2, NewGlobalRef x90, NewObjectArray x379, NewStringUTF x180, PopLocalFrame x3, SetObjectArrayElement x1079, Throw x58, ThrowNew x97
        // no recoverable value in 0-byte assembly body; defaulted
        return false;
    }

    // native EA: 0x46ef361bbea0  (()V)
    // lift confidence: low
    public void h() {
            long v12;

        v12 = Long.valueOf(BA.a ^ 0x1DCF980A1549);
        // [invalid target] BA.a ^ 0x1DCF980A1549[0] = /*value unresolved*/ null;
        if (self != 0) {
            self.e(BA.a ^ 0x1DCF980A1549);
        }
    }

    // native EA: 0x46ef361bc160  (()Z)
    // lift confidence: high
    public boolean M() {
            return (self.z != 0);
    }

    // native EA: 0x46ef361bc260  (()Z)
    // lift confidence: high
    public boolean h() {
            return (self.z != 0);
    }

    // native EA: 0x46ef361bc360  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean k(Object[] arg0) {
            byte v7;
            long v14;
            long v16;
            long v21;
            long v22;
            long v26;
            long v29;
            long v34;
            long v35;
            long v39;
            long v45;
            long v46;
            long v49;
            long v52;
            long v53;
            long v59;
            long v60;
            long v64;
            long v69;
            long v71;
            long v78;
            long v86;
            long v94;
            long v96;
            long v102;
            long v104;
            long v106;
            long v113;
            long v118;
            long v124;
            long v127;
            long v129;
            long v133;
            byte v134;
            long v136;
            long v137;
            long v140;
            long v145;
            long v146;
            long v150;
            long v157;
            long v159;
            long v166;
            long v171;
            long v177;
            long v180;
            long v182;
            long v188;
            long v190;
            long v193;
            long v197;
            long v199;
            long v204;
            long v205;
            long v210;
            long v212;
            long v215;
            long v216;
            long v218;
            long v220;
            long v225;
            long v226;
            long v230;
            long v231;
            long v235;
            long v237;
            long v244;
            long v249;
            long v258;
            long v260;
            long v266;
            long v269;
            long v271;
            long v277;
            long v283;
            long v288;
            long v289;
            long v290;
            long v291;
            long v292;

        v291 = 0;
        if (arg0 == 0) {
            // goto LABEL_208;
        }
        if (arg0.length <= 0) {
            // goto LABEL_209;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // goto LABEL_209;
        }
        if (arg0[0] == 0) {
            // label LABEL_208:
            // label LABEL_209:
            return false;
        }
        v290 = arg0[0].longValue();
        v14 = BA.a ^ v290;
        if (((int)(NativeSupport.raw(96025, v288))) == 0) {
            v69 = Object.lookup();
            return false;
            v71 = new Class[3];
            v71[0] = MethodHandles.Lookup.class;
            v71[1] = String.class;
            v71[2] = MethodType.class;
            v78 = MethodType.methodType();
            v69.findStatic();
            v86 = new Class[2];
            v86[0] = Long.TYPE;
            v86[1] = Long.TYPE;
            v94 = MethodType.methodType();
            v96 = new Object[3];
            v96[0] = v69;
            v96[1] = "\u00df";
            v96[2] = v94;
            v288 = InternalUtil.invokeMethodHandle();
            v288 = InternalUtil.spreadOf();
            v102 = NewGlobalRef(v288);
            v288 = sub_46EF4360ED20(a1, 96025, v102);
        }
        v16 = new Object[2];
        v21 = Long.valueOf();
        v16[0] = v21;
        v22 = Long.valueOf();
        v16[1] = v22;
        v26 = InternalUtil.invokeSpread();
        v289 = v26.intValue();
        if (((int)(NativeSupport.raw(96026, v288))) == 0) {
            v104 = Object.lookup();
            return false;
            v106 = new Class[3];
            v106[0] = MethodHandles.Lookup.class;
            v106[1] = String.class;
            v106[2] = MethodType.class;
            v113 = MethodType.methodType();
            return false;
            v292 = v104.findStatic();
            return false;
            v118 = new Class[2];
            v124 = GetStaticObjectField(Long.class);
            v118[0] = v124;
            v118[1] = Long.TYPE;
            v127 = MethodType.methodType();
            v129 = new Object[3];
            v129[0] = v104;
            v129[1] = "\u00df";
            v129[2] = v127;
            v288 = InternalUtil.invokeMethodHandle();
            v288 = InternalUtil.spreadOf();
            v133 = NewGlobalRef(v288);
            v288 = sub_46EF4360ED20(a1, 96026, v133);
        }
        v29 = new Object[2];
        v34 = Long.valueOf();
        v29[0] = v34;
        v35 = Long.valueOf();
        v29[1] = v35;
        v39 = InternalUtil.invokeSpread();
        v290 = v289;
        if (v289 != 0) {
            if (Lf.class == 0) {
                // goto LABEL_39;
            }
            if (Lf.class == 0) {
                // goto LABEL_39;
            }
            v45 = env;
            v290 = NativeSupport.raw(a1, Lf.class, Lf.A);
            if (NativeSupport.hasException()) {
                // goto LABEL_39;
            }
            if (L1.class == 0) {
                // goto LABEL_39;
            }
            if (self.W == 0) {
                // goto LABEL_39;
            }
            if (v39 != 0) {
                v289 = v39.W(v290);
                if (((int)v289) == 0) {
                    return false;
                }
                // goto LABEL_124;
                // goto LABEL_39;
            }
            v45 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_39:
            v46 = NativeSupport.exceptionOccurred();
            // goto LABEL_40;
            v46 = NativeSupport.raw(a1);
            // label LABEL_40:
            v49 = env;
            if (Pl.class != 0) {
                if ((NativeSupport.raw(a1, v46, Pl.class)) == 0) {
                    v134 = v46 instanceof Pl;
                    // label LABEL_194:
                    if (v134 != 0) {
                        // label LABEL_196:
                        if (((int)(NativeSupport.raw(96028, v288))) == 0) {
                            v235 = Object.lookup();
                            return false;
                            v237 = new Class[3];
                            v237[0] = MethodHandles.Lookup.class;
                            v237[1] = String.class;
                            v237[2] = MethodType.class;
                            v244 = MethodType.methodType();
                            return false;
                            v235.findStatic();
                            return false;
                            v249 = new Class[3];
                            v249[0] = Object.class;
                            v249[1] = Long.TYPE;
                            v249[2] = Long.TYPE;
                            v258 = MethodType.methodType();
                            v260 = new Object[3];
                            v260[0] = v235;
                            v260[1] = "\u00df";
                            v260[2] = v258;
                            v288 = InternalUtil.invokeMethodHandle();
                            v288 = InternalUtil.spreadOf();
                            v266 = NewGlobalRef(v288);
                            v288 = sub_46EF4360ED20(a1, 96028, v266);
                        }
                        v220 = new Object[3];
                        v220[0] = v46;
                        v225 = Long.valueOf();
                        v220[1] = v225;
                        v226 = Long.valueOf();
                        v220[2] = v226;
                        v230 = InternalUtil.invokeSpread();
                        if (v230 == 0) {
                            // goto LABEL_208;
                        }
                        v231 = env;
                        // label LABEL_242:
                        NativeSupport.raw(a1);
                        return false;
                    }
                    // label LABEL_241:
                    v231 = env;
                    // goto LABEL_242;
                }
                if (((int)(NativeSupport.raw(96027, v288))) != 0) {
                    // label LABEL_43:
                    v52 = env;
                    v53 = NativeSupport.raw(a1, 3, Object.class, 0, v29);
                    v53[0] = v46;
                    v59 = Long.valueOf();
                    v53[1] = v59;
                    v60 = Long.valueOf();
                    v53[2] = v60;
                    v64 = InternalUtil.invokeSpread();
                    if (v64 != 0) {
                        Throw();
                    } else {
                        v269 = env;
                        if (NullPointerException.class == 0) {
                            v137 = NativeSupport.raw(a1);
                            // goto LABEL_192;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_117;
                    // goto LABEL_191;
                }
                // label LABEL_117:
                v137 = NativeSupport.exceptionOccurred();
                // label LABEL_192:
                v218 = env;
                if (Pl.class == 0) {
                    NativeSupport.raw(a1);
                    // goto LABEL_241;
                }
                v134 = NativeSupport.raw(a1, v137, Pl.class);
                // goto LABEL_194;
                v52 = env;
                if (Class.class == 0) {
                    // goto LABEL_191;
                }
                v190 = NativeSupport.raw(a1, 3, Class.class, 0);
                v52 = env;
                // label LABEL_191:
                v137 = NativeSupport.raw(a1);
                // goto LABEL_192;
                NativeSupport.raw(a1, v190, 2, v193);
                if (methodType == 0) {
                    // goto LABEL_117;
                }
                v197 = Object.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_117;
                }
                // goto LABEL_117;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_117;
                }
                v199 = env;
                if (self.findStatic == 0) {
                    v137 = NativeSupport.raw(a1);
                    // goto LABEL_192;
                }
                v283 = NativeSupport.raw(a1, "c");
                v136.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_117;
                }
                v204 = env;
                v205 = NativeSupport.raw(a1, 3, Class.class, 0, v283, v197, MethodHandles.Lookup.class);
                v204 = env;
                NativeSupport.raw(a1, v205, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_190;
                }
                v210 = env;
                if (Long.TYPE == 0) {
                    v216 = NativeSupport.raw(a1);
                    // goto LABEL_260;
                }
                v212 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v205[1] = v212;
                v205[2] = Long.TYPE;
                // label LABEL_190:
                // label LABEL_260:
                if ((v216 instanceof Pl) == 0) {
                    v231 = env;
                    // goto LABEL_242;
                }
                // goto LABEL_196;
                v204 = env;
                v271 = NativeSupport.raw(a1, 3, Object.class, 0, v205);
                v271[0] = v136;
                v271[1] = "\u00df";
                v271[2] = v215;
                v288 = InternalUtil.invokeMethodHandle();
                v288 = InternalUtil.spreadOf();
                v277 = NewGlobalRef(v288);
                v288 = sub_46EF4360ED20(a1, 96027, v277);
                // goto LABEL_43;
                // goto LABEL_190;
                v216 = NativeSupport.raw(a1);
                // goto LABEL_260;
                NativeSupport.exceptionOccurred();
            } else {
                NativeSupport.raw(a1);
            }
            // goto LABEL_241;
        }
        // label LABEL_124:
        if (((int)(NativeSupport.raw(96029, v288))) == 0) {
            v157 = Object.lookup();
            return false;
            v159 = new Class[3];
            v159[0] = MethodHandles.Lookup.class;
            v159[1] = String.class;
            v159[2] = MethodType.class;
            v166 = MethodType.methodType();
            return false;
            v157.findStatic();
            return false;
            v171 = new Class[2];
            v177 = GetStaticObjectField(Long.class);
            v171[0] = v177;
            v171[1] = Long.TYPE;
            v180 = MethodType.methodType();
            v182 = new Object[3];
            v182[0] = v157;
            v182[1] = "X";
            v182[2] = v180;
            v288 = InternalUtil.invokeMethodHandle();
            v288 = InternalUtil.spreadOf();
            v188 = NewGlobalRef(v288);
            v288 = sub_46EF4360ED20(a1, 96029, v188);
        }
        v140 = new Object[2];
        v145 = Long.valueOf();
        v140[0] = v145;
        v146 = Long.valueOf();
        v140[1] = v146;
        v150 = InternalUtil.invokeSpread();
        v290 = Lf.s(v150);
        if (v290 == 0) {
            // goto LABEL_208;
        }
        v290 = v290.f();
        if (v216 != 0) {
            v289 = v216.W(v290);
            return false;
        }
        // goto LABEL_208;
    }

    // native EA: 0x46ef361bf550  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void M(Object[] arg0) {
            byte v11;
            long v24;
            long v26;
            long v31;
            long v32;
            long v36;
            long v39;
            long v41;
            long v42;
            long v48;
            long v49;
            long v51;
            long v53;
            long v55;
            long v56;
            long v62;
            long v63;
            long v65;
            long v67;
            long v69;
            long v71;
            long v72;
            long v78;
            long v80;
            long v84;
            long v88;
            long v90;
            long v93;
            long v95;
            long v101;
            long v103;
            long v104;
            long v110;
            long v111;
            long v113;
            long v115;
            long v116;
            long v121;
            long v123;
            long v130;
            long v138;
            long v146;
            long v148;
            long v154;
            long v155;
            long v157;
            long v158;
            long v160;
            long v162;
            long v164;
            long v165;
            long v171;
            long v172;
            long v176;
            long v178;
            long v179;
            long v181;
            long v182;
            long v184;
            long v186;
            long v189;
            long v193;
            long v195;
            long v201;
            long v202;
            long v207;
            long v209;
            long v212;
            long v213;
            long v216;
            long v217;
            long v223;
            long v224;
            long v228;
            long v230;
            long v231;
            long v232;
            long v235;
            long v238;
            long v242;
            long v244;
            long v250;
            long v251;
            long v256;
            long v258;
            long v261;
            long v262;
            long v265;
            long v270;
            long v271;
            long v275;
            long v276;
            long v280;
            long v282;
            long v289;
            long v294;
            long v303;
            long v305;
            long v311;
            long v313;
            long v314;
            long v321;
            long v325;
            long v328;
            long v332;
            long v335;
            long v338;
            long v340;
            long v346;
            long v348;
            long v350;
            long v352;
            long v353;
            long v359;
            long v360;
            long v364;
            long v366;
            long v368;
            long v369;
            long v375;
            long v377;
            long v381;
            long v386;
            long v388;
            long v391;
            long v393;
            long v399;
            long v401;
            long v402;
            long v408;
            long v409;
            long v413;
            long v415;
            long v417;
            long v423;
            long v428;
            long v433;
            long v436;
            long v438;
            long v444;
            long v446;
            long v452;
            long v453;
            long v457;
            long v459;
            long v461;
            long v467;
            long v475;
            long v482;
            long v485;
            long v487;
            long v493;
            long v495;
            long v501;
            long v502;
            long v506;
            long v509;
            long v515;
            long v519;
            long v520;
            long v524;
            long v525;
            long v528;
            long v529;
            long v535;
            long v536;
            long v540;
            long v541;
            long v542;
            long v544;
            long v545;
            byte v548;
            long v551;
            long v557;
            long v561;
            long v562;
            long v568;
            long v570;
            long v574;
            long v575;
            long v579;
            long v581;
            long v584;
            long v586;
            long v592;
            long v594;
            long v600;
            long v605;
            long v611;
            long v614;
            long v616;
            long v622;
            long v624;
            long v630;
            long v634;
            long v641;
            long v643;
            long v649;
            long v650;
            long v655;
            long v657;
            long v660;
            long v662;
            long v668;
            long v670;
            long v673;
            long v678;
            long v679;
            long v684;
            long v686;
            long v690;
            long v695;
            long v696;
            long v700;
            long v704;
            long v706;
            long v713;
            long v718;
            long v727;
            long v729;
            long v735;
            int v737;
            long v741;
            long v748;
            long v753;
            long v754;
            long v758;
            long v760;
            long v762;
            long v769;
            long v774;
            long v783;
            long v785;
            long v791;
            long v793;
            long v794;
            long v797;
            long v801;
            long v806;
            long v807;
            long v811;
            long v813;
            long v815;
            long v822;
            long v827;
            long v836;
            long v838;
            long v844;
            long v845;
            long v848;
            long v849;
            long v851;
            long v854;
            long v856;
            long v858;
            long v860;
            long v861;
            long v862;
            long v870;
            long v871;
            long v872;
            long v873;
            long v874;

        v871 = (long)arg0;
        v872.m256i_i64[0] = (long)arg0;
        v872.m256i_i32[2] = 1;
        if (arg0 == null) {
            // goto LABEL_5;
        }
        if (arg0.length <= 1) {
            // goto LABEL_5;
        }
        v872.m256i_i64[0] = arg0[1];
        v11 = arg0[1] instanceof Integer;
        if (v11 == 0) {
            // label LABEL_5:
            return;
        }
        if (v872.m256i_i64[0] == 0) {
            // goto LABEL_257;
        }
        v872.m256i_i32[0] = v872.m256i_i64[0].intValue();
        v872.m256i_i64[0] = v871;
        v872.m256i_i32[2] = 0;
        if (v871 == 0) {
            // goto LABEL_257;
        }
        if ((v872.m256i_i32[2] >= v871.length) || (v872.m256i_i32[2] < 0)) {
            // goto LABEL_113;
        }
        v872.m256i_i64[0] = v871[0];
        if ((v872.m256i_i64[0] instanceof Integer) == 0) {
            // label LABEL_114:
            // goto LABEL_258;
        }
        if (v872.m256i_i64[0] == 0) {
            // goto LABEL_257;
        }
        v872.m256i_i32[0] = v872.m256i_i64[0].intValue();
        v872.m256i_i64[0] = v871;
        v872.m256i_i32[2] = 2;
        if (v871 == 0) {
            // goto LABEL_257;
        }
        if ((v872.m256i_i32[2] >= v871.length) || (v872.m256i_i32[2] < 0)) {
            // label LABEL_113:
            // goto LABEL_258;
        }
        v872.m256i_i64[0] = v871[0];
        if ((v872.m256i_i64[0] instanceof Integer) == 0) {
            // goto LABEL_114;
        }
        if (v872.m256i_i64[0] == 0) {
            // label LABEL_257:
            // label LABEL_258:
            return;
        }
        v872.m256i_i32[0] = v872.m256i_i64[0].intValue();
        v872.m256i_i32[2] = 48;
        v872.m256i_i64[0] = v872.m256i_u16[0];
        v871 = (v872.m256i_u16[0] | (((long)v872.m256i_i32[0]) << 32)) | ((int)(v872.m256i_i32[0] << 16));
        v872.m256i_i64[0] = BA.a;
        v24 = v871 ^ v872.m256i_i64[0];
        v872.m256i_i64[1] = 0x1FB0C50F64EA;
        v872.m256i_i64[0] = v24;
        if (((int)(NativeSupport.raw(96030, v870))) == 0) {
            v121 = Object.lookup();
            return;
            v123 = new Class[3];
            v123[0] = MethodHandles.Lookup.class;
            v123[1] = String.class;
            v123[2] = MethodType.class;
            v130 = MethodType.methodType();
            v121.findStatic();
            v138 = new Class[2];
            v138[0] = Long.TYPE;
            v138[1] = Long.TYPE;
            v146 = MethodType.methodType();
            v148 = new Object[3];
            v148[0] = v121;
            v148[1] = "\u00df";
            v148[2] = v146;
            v870 = InternalUtil.invokeMethodHandle();
            v870 = InternalUtil.spreadOf();
            v154 = NewGlobalRef(v870);
            v870 = sub_46EF4360ED20(env, 96030, v154);
        }
        v26 = new Object[2];
        v31 = Long.valueOf();
        v26[0] = v31;
        v32 = Long.valueOf();
        v26[1] = v32;
        v36 = InternalUtil.invokeSpread();
        v871 = v36.intValue();
        v871 = (long)self;
        if (self == null) {
            v157 = env;
            if (NullPointerException.class == 0) {
                v155 = NativeSupport.raw(env);
                // goto LABEL_149;
            }
            NativeSupport.raw(env, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_145;
            }
        }
        v155 = NativeSupport.exceptionOccurred();
        // label LABEL_149:
        v162 = env;
        if (Pl.class == 0) {
            // goto LABEL_687;
        }
        if ((NativeSupport.raw(env, v155, Pl.class)) == 0) {
            // goto LABEL_688;
        }
        // goto LABEL_151;
        v871 = NativeSupport.getField(v871, v39);
        if (NativeSupport.hasException()) {
            // label LABEL_145:
            v158 = NativeSupport.exceptionOccurred();
            v160 = env;
            if (Pl.class == 0) {
                // goto LABEL_847;
            }
            if ((NativeSupport.raw(env, v158, Pl.class)) == 0) {
                // goto LABEL_848;
            }
            // goto LABEL_151;
        }
        if (((int)v871) == 0) {
            // label LABEL_651:
            v871 = 0;
            // label LABEL_652:
            if (v872.m256i_i32[0] < 0) {
                if (v871 == 0) {
                    return;
                }
            } else {
                if ((v871 == 0) && (((int)v871) != 0)) {
                    // goto LABEL_655;
                }
            }
            v871 = (long)self;
            v872.m256i_i64[0] = v24 ^ 0x1FB0C50F64EA;
            v872.m256i_i32[2] = 1;
            v872.m256i_i64[1] = new Object[v872.m256i_u32[2]];
            if (v872.m256i_i64[1] != 0) {
                *(v872.m256i_u64[1]) = *v872.m256i_i8;
                v872.m256i_i64[0] = v872.m256i_i64[2];
                *(v872.m256i_u64[2]) = *(v872.m256i_u64[1]);
                v872.m256i_i64[1] = v872.m256i_i64[3];
                v684 = env;
                if (Long.valueOf == 0) {
                    v686 = NativeSupport.raw(env);
                    // goto LABEL_669;
                }
                v872.m256i_i64[2] = NativeSupport.raw(env, Long.class, Long.valueOf, v872.m256i_u64[2]);
                v872.m256i_i32[6] = 0;
                v872.m256i_i64[2] = v872.m256i_i64[3];
                v872.m256i_i64[3] = v872.m256i_i64[2];
                v872.m256i_i64[1][0] = /*value unresolved*/ null;
                if (v871 != 0) {
                    v871.e(v872);
                    return;
                } else {
                    v793 = env;
                    if (NullPointerException.class == 0) {
                        v686 = NativeSupport.raw(env);
                        // goto LABEL_669;
                    }
                    NativeSupport.raw(env, NullPointerException.class, unk_46EF43BC18C8);
                }
            }
            v686 = NativeSupport.exceptionOccurred();
            // label LABEL_669:
            v162 = env;
            if (Pl.class == 0) {
                // goto LABEL_687;
            }
            if ((NativeSupport.raw(env, v686, Pl.class)) == 0) {
                // goto LABEL_688;
            }
            v872.m256i_i64[0] = 0x4E82A8DE30B5FA29;
            v872.m256i_i64[1] = v24;
            if (((int)(NativeSupport.raw(96046, v870))) == 0) {
                v704 = Object.lookup();
                return;
                v706 = new Class[3];
                v706[0] = MethodHandles.Lookup.class;
                v706[1] = String.class;
                v706[2] = MethodType.class;
                v713 = MethodType.methodType();
                return;
                v704.findStatic();
                return;
                v718 = new Class[3];
                v718[0] = Object.class;
                v718[1] = Long.TYPE;
                v718[2] = Long.TYPE;
                v727 = MethodType.methodType();
                v729 = new Object[3];
                v729[0] = v704;
                v729[1] = "\u00df";
                v729[2] = v727;
                v870 = InternalUtil.invokeMethodHandle();
                v870 = InternalUtil.spreadOf();
                v735 = NewGlobalRef(v870);
                v870 = sub_46EF4360ED20(env, 96046, v735);
            }
            v690 = new Object[3];
            v690[0] = v686;
            v695 = Long.valueOf();
            v690[1] = v695;
            v696 = Long.valueOf();
            v690[2] = v696;
            v700 = InternalUtil.invokeSpread();
            if (v700 != 0) {
                // goto LABEL_256;
            }
            // label LABEL_755:
            return;
        }
        v872.m256i_i64[0] = v24;
        if (((int)(NativeSupport.raw(96031, v870))) != 0) {
            // goto LABEL_46;
        }
        if (Object.class == 0) {
            // goto LABEL_172;
        }
        if (lookup == 0) {
            // goto LABEL_172;
        }
        v181 = Object.lookup();
        // goto LABEL_172;
        v313 = env;
        if (Class.class == 0) {
            // goto LABEL_313;
        }
        v314 = NativeSupport.raw(env, 3, Class.class, 0);
        v313 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_313;
        }
        NativeSupport.raw(env, v314, 0, MethodHandles.Lookup.class);
        v313 = env;
        if (String.class == 0) {
            // goto LABEL_313;
        }
        NativeSupport.raw(env, v314, 1, String.class);
        v313 = env;
        if (MethodType.class == 0) {
            // goto LABEL_313;
        }
        NativeSupport.raw(env, v314, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_172;
        }
        v321 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_172;
        }
        if (BA.class == 0) {
            // goto LABEL_172;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_172;
        }
        v325 = env;
        if (self.findStatic == 0) {
            v182 = NativeSupport.raw(env);
            // goto LABEL_173;
        }
        v854 = NativeSupport.raw(env, "c");
        v874 = v181.findStatic();
        // goto LABEL_172;
        v313 = env;
        if (Class.class == 0) {
            // label LABEL_313:
            v182 = NativeSupport.raw(env);
            // goto LABEL_173;
        }
        v328 = NativeSupport.raw(env, 2, Class.class, 0, v854, v321, MethodHandles.Lookup.class, v870);
        if (Long.class == 0) {
            // label LABEL_172:
            v182 = NativeSupport.exceptionOccurred();
            // goto LABEL_173;
        }
        v332 = env;
        if (Long.TYPE == 0) {
            v182 = NativeSupport.raw(env);
            // label LABEL_173:
            v184 = env;
            if (Pl.class == 0) {
                // goto LABEL_174;
            }
            // goto LABEL_219;
        }
        v335 = NativeSupport.raw(env, Long.class, Long.TYPE);
        v328[0] = v335;
        v328[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_172;
        }
        v338 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_172;
        }
        v313 = env;
        if (Object.class == 0) {
            // goto LABEL_313;
        }
        v340 = NativeSupport.raw(env, 3, Object.class, 0, v328);
        v340[0] = v181;
        v340[1] = "X";
        v340[2] = v338;
        if (InternalUtil.class == 0) {
            // goto LABEL_172;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_172;
        }
        v870 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_172;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_172;
        }
        v870 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_172;
        }
        v346 = NewGlobalRef(v870);
        v870 = sub_46EF4360ED20(env, 96031, v346);
        // label LABEL_46:
        v41 = env;
        if (Object.class == 0) {
            v232 = NativeSupport.raw(env);
            // label LABEL_218:
            v184 = env;
            if (Pl.class == 0) {
                // goto LABEL_521;
            }
            // label LABEL_219:
            if ((NativeSupport.raw(env, v232, Pl.class)) == 0) {
                if ((v232 instanceof Pl) == 0) {
                    // goto LABEL_848;
                }
                // label LABEL_197:
                // goto LABEL_198;
            }
            // label LABEL_151:
            v872.m256i_i64[0] = 0x4E82A8DE30B5FA29;
            v872.m256i_i64[1] = v24;
            if (((int)(NativeSupport.raw(96032, v870))) != 0) {
                // goto LABEL_152;
            }
            // label LABEL_168:
            v179 = NativeSupport.exceptionOccurred();
            // label LABEL_195:
            v162 = env;
            if (Pl.class == 0) {
                // goto LABEL_687;
            }
            if ((NativeSupport.raw(env, v179, Pl.class)) == 0) {
                // goto LABEL_688;
            }
            // goto LABEL_197;
            v164 = env;
            if (Class.class == 0) {
                // goto LABEL_194;
            }
            v186 = NativeSupport.raw(env, 3, Class.class, 0);
            v164 = env;
            // label LABEL_194:
            v179 = NativeSupport.raw(env);
            // goto LABEL_195;
            NativeSupport.raw(env, v186, 2, v189);
            if (methodType == 0) {
                // goto LABEL_168;
            }
            v193 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_168;
            }
            // goto LABEL_168;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_168;
            }
            v195 = env;
            if (self.findStatic == 0) {
                v179 = NativeSupport.raw(env);
                // goto LABEL_195;
            }
            v849 = NativeSupport.raw(env, "c");
            v178.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_168;
            }
            if (Pl.class == 0) {
                // goto LABEL_318;
            }
            v201 = env;
            v202 = NativeSupport.raw(env, 3, Class.class, 0, v849, v193, MethodHandles.Lookup.class);
            v201 = env;
            NativeSupport.raw(env, v202, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_193;
            }
            v207 = env;
            if (Long.TYPE == 0) {
                v213 = NativeSupport.raw(env);
                // goto LABEL_536;
            }
            v209 = NativeSupport.raw(env, Long.class, Long.TYPE);
            v202[1] = v209;
            v202[2] = Long.TYPE;
            // label LABEL_193:
            // label LABEL_536:
            if ((v213 instanceof Pl) == 0) {
                // goto LABEL_600;
            }
            // label LABEL_198:
            v872.m256i_i64[0] = 0x4E82A8DE30B5FA29;
            v872.m256i_i64[1] = v24;
            if (((int)(NativeSupport.raw(96034, v870))) != 0) {
                // goto LABEL_199;
            }
            // label LABEL_215:
            v231 = NativeSupport.exceptionOccurred();
            // label LABEL_242:
            v162 = env;
            if (Pl.class == 0) {
                // goto LABEL_687;
            }
            if ((NativeSupport.raw(env, v231, Pl.class)) == 0) {
                // goto LABEL_688;
            }
            // label LABEL_244:
            // label LABEL_245:
            v872.m256i_i64[0] = 0x4E82A8DE30B5FA29;
            v872.m256i_i64[1] = v24;
            if (((int)(NativeSupport.raw(96036, v870))) == 0) {
                v280 = Object.lookup();
                return;
                v282 = new Class[3];
                v282[0] = MethodHandles.Lookup.class;
                v282[1] = String.class;
                v282[2] = MethodType.class;
                v289 = MethodType.methodType();
                return;
                v280.findStatic();
                return;
                v294 = new Class[3];
                v294[0] = Object.class;
                v294[1] = Long.TYPE;
                v294[2] = Long.TYPE;
                v303 = MethodType.methodType();
                v305 = new Object[3];
                v305[0] = v280;
                v305[1] = "\u00df";
                v305[2] = v303;
                v870 = InternalUtil.invokeMethodHandle();
                v870 = InternalUtil.spreadOf();
                v311 = NewGlobalRef(v870);
                v870 = sub_46EF4360ED20(env, 96036, v311);
            }
            v265 = new Object[3];
            v265[0] = v231;
            v270 = Long.valueOf();
            v265[1] = v270;
            v271 = Long.valueOf();
            v265[2] = v271;
            v275 = InternalUtil.invokeSpread();
            if (v275 != 0) {
                // label LABEL_256:
                v276 = env;
                // label LABEL_689:
                NativeSupport.raw(env);
                return;
            }
            // goto LABEL_257;
            v216 = env;
            if (Class.class == 0) {
                // goto LABEL_241;
            }
            v235 = NativeSupport.raw(env, 3, Class.class, 0);
            v216 = env;
            // label LABEL_241:
            v231 = NativeSupport.raw(env);
            // goto LABEL_242;
            NativeSupport.raw(env, v235, 2, v238);
            if (methodType == 0) {
                // goto LABEL_215;
            }
            v242 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_215;
            }
            // goto LABEL_215;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_215;
            }
            v244 = env;
            if (self.findStatic == 0) {
                v231 = NativeSupport.raw(env);
                // goto LABEL_242;
            }
            v851 = NativeSupport.raw(env, "c");
            v230.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_215;
            }
            v250 = env;
            v251 = NativeSupport.raw(env, 3, Class.class, 0, v851, v242, MethodHandles.Lookup.class);
            v250 = env;
            NativeSupport.raw(env, v251, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_240:
                v262 = NativeSupport.exceptionOccurred();
                // goto LABEL_598;
            }
            v256 = env;
            if (Long.TYPE == 0) {
                v262 = NativeSupport.raw(env);
                // goto LABEL_598;
            }
            v258 = NativeSupport.raw(env, Long.class, Long.TYPE);
            v251[1] = v258;
            v251[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_240;
            }
            v261 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_240;
            }
            v250 = env;
            v624 = NativeSupport.raw(env, 3, Object.class, 0, v251);
            v624[0] = v230;
            v624[1] = "\u00df";
            v624[2] = v261;
            v870 = InternalUtil.invokeMethodHandle();
            v870 = InternalUtil.spreadOf();
            v630 = NewGlobalRef(v870);
            v870 = sub_46EF4360ED20(env, 96034, v630);
            // label LABEL_199:
            v216 = env;
            v217 = NativeSupport.raw(env, 3, Object.class, 0);
            v217[0] = v275;
            v223 = Long.valueOf();
            v217[1] = v223;
            v224 = Long.valueOf();
            v217[2] = v224;
            v228 = InternalUtil.invokeSpread();
            if (v228 != 0) {
                Throw();
            } else {
                v350 = env;
                if (NullPointerException.class == 0) {
                    v231 = NativeSupport.raw(env);
                    // goto LABEL_242;
                }
                NativeSupport.raw(env, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_215;
            // goto LABEL_241;
            // goto LABEL_240;
            v262 = NativeSupport.raw(env);
            // label LABEL_598:
            if ((v262 instanceof Pl) != 0) {
                // goto LABEL_245;
            }
            // label LABEL_600:
            v276 = env;
            // goto LABEL_689;
            // label LABEL_318:
            NativeSupport.exceptionOccurred();
            // goto LABEL_688;
            v201 = env;
            v551 = NativeSupport.raw(env, 3, Object.class, 0, v202);
            v551[0] = v178;
            v551[1] = "\u00df";
            v551[2] = v212;
            v870 = InternalUtil.invokeMethodHandle();
            v870 = InternalUtil.spreadOf();
            v557 = NewGlobalRef(v870);
            v870 = sub_46EF4360ED20(env, 96032, v557);
            // label LABEL_152:
            v164 = env;
            v165 = NativeSupport.raw(env, 3, Object.class, 0);
            v165[0] = v262;
            v171 = Long.valueOf();
            v165[1] = v171;
            v172 = Long.valueOf();
            v165[2] = v172;
            v176 = InternalUtil.invokeSpread();
            if (v176 != 0) {
                Throw();
            } else {
                v348 = env;
                if (NullPointerException.class == 0) {
                    v179 = NativeSupport.raw(env);
                    // goto LABEL_195;
                }
                NativeSupport.raw(env, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_168;
            // goto LABEL_194;
            // goto LABEL_193;
            v213 = NativeSupport.raw(env);
            // goto LABEL_536;
        }
        v42 = NativeSupport.raw(env, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_216;
        }
        if (Long.class == 0) {
            // goto LABEL_216;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_216;
        }
        v48 = Long.valueOf();
        v42[0] = v48;
        if (NativeSupport.hasException()) {
            // goto LABEL_172;
        }
        v49 = Long.valueOf();
        v42[1] = v49;
        if (NativeSupport.hasException()) {
            // goto LABEL_172;
        }
        // label LABEL_216:
        v232 = NativeSupport.exceptionOccurred();
        // goto LABEL_218;
        v53 = v51.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_172;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_172;
        }
        if ((v872.m256i_i32[0] <= 0) || (v871 != 0)) {
            // goto LABEL_323;
        }
        v872.m256i_i64[0] = 0x4E879E7328B10E4F;
        v872.m256i_i64[1] = v24;
        if (((int)(NativeSupport.raw(96033, v870))) != 0) {
            // goto LABEL_60;
        }
        if (Object.class == 0) {
            // goto LABEL_482;
        }
        if (lookup == 0) {
            // goto LABEL_482;
        }
        v519 = Object.lookup();
        // goto LABEL_482;
        v561 = env;
        if (Class.class == 0) {
            // goto LABEL_601;
        }
        v562 = NativeSupport.raw(env, 3, Class.class, 0);
        v561 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_601;
        }
        NativeSupport.raw(env, v562, 0, MethodHandles.Lookup.class);
        v561 = env;
        if (String.class == 0) {
            // goto LABEL_601;
        }
        NativeSupport.raw(env, v562, 1, String.class);
        v561 = env;
        if (MethodType.class == 0) {
            // goto LABEL_601;
        }
        NativeSupport.raw(env, v562, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_482;
        }
        v568 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_482;
        }
        // goto LABEL_482;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_482;
        }
        v570 = env;
        if (self.findStatic == 0) {
            v520 = NativeSupport.raw(env);
            // goto LABEL_483;
        }
        v860 = NativeSupport.raw(env, "c");
        v874 = v519.findStatic();
        // goto LABEL_482;
        v561 = env;
        // label LABEL_601:
        v520 = NativeSupport.raw(env);
        // goto LABEL_483;
        NativeSupport.raw(env, v574, 0, v575);
        if (Long.class == 0) {
            // label LABEL_482:
            v520 = NativeSupport.exceptionOccurred();
            // goto LABEL_483;
        }
        v579 = env;
        if (Long.TYPE == 0) {
            v520 = NativeSupport.raw(env);
            // label LABEL_483:
            v184 = env;
            if ((NativeSupport.raw(env, v520, Pl.class)) == 0) {
                if ((v520 instanceof Pl) == 0) {
                    // goto LABEL_848;
                }
                // goto LABEL_244;
            }
            // goto LABEL_197;
            // label LABEL_174:
            NativeSupport.raw(env);
            // goto LABEL_848;
        }
        v581 = NativeSupport.raw(env, Long.class, Long.TYPE);
        v574[1] = v581;
        v574[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_482;
        }
        v584 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_482;
        }
        v561 = env;
        if (Object.class == 0) {
            // goto LABEL_601;
        }
        v586 = NativeSupport.raw(env, 3, Object.class, 0, v574);
        v586[0] = v519;
        v586[1] = "\u00cf";
        v586[2] = v584;
        if (InternalUtil.class == 0) {
            // goto LABEL_482;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_482;
        }
        v870 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_482;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_482;
        }
        v870 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_482;
        }
        v592 = NewGlobalRef(v870);
        v870 = sub_46EF4360ED20(env, 96033, v592);
        // label LABEL_60:
        v55 = env;
        if (Object.class == 0) {
            v541 = NativeSupport.raw(env);
            // label LABEL_516:
            v184 = env;
            if ((NativeSupport.raw(env, v541, Pl.class)) == 0) {
                v548 = v541 instanceof Pl;
                // label LABEL_519:
                if (v548 == 0) {
                    // goto LABEL_848;
                }
                // goto LABEL_244;
            }
            // goto LABEL_197;
            // label LABEL_521:
            NativeSupport.raw(env);
            // label LABEL_522:
            // goto LABEL_848;
        }
        v56 = NativeSupport.raw(env, 3, Object.class, 0, v42);
        v56[0] = v53;
        if (Long.class == 0) {
            // goto LABEL_509;
        }
        if (Long.class == 0) {
            // goto LABEL_509;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_509;
        }
        v62 = Long.valueOf();
        v56[1] = v62;
        if (NativeSupport.hasException()) {
            // goto LABEL_482;
        }
        v63 = Long.valueOf();
        v56[2] = v63;
        if (NativeSupport.hasException()) {
            // goto LABEL_482;
        }
        // label LABEL_509:
        v541 = NativeSupport.exceptionOccurred();
        // goto LABEL_516;
        v67 = v65.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_482;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_482;
        }
        if (v67 == 0) {
            // goto LABEL_651;
        }
        v872.m256i_i64[0] = v24;
        if (((int)(NativeSupport.raw(96035, v870))) != 0) {
            // goto LABEL_100;
        }
        if (Object.class == 0) {
            // goto LABEL_111;
        }
        if (lookup == 0) {
            // goto LABEL_111;
        }
        v69 = Object.lookup();
        // goto LABEL_111;
        v71 = env;
        if (Class.class == 0) {
            // goto LABEL_635;
        }
        v72 = NativeSupport.raw(env, 3, Class.class, 0);
        v71 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_635;
        }
        NativeSupport.raw(env, v72, 0, MethodHandles.Lookup.class);
        v71 = env;
        if (String.class == 0) {
            // goto LABEL_635;
        }
        NativeSupport.raw(env, v72, 1, String.class);
        v71 = env;
        if (MethodType.class == 0) {
            // goto LABEL_635;
        }
        NativeSupport.raw(env, v72, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_111;
        }
        v78 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_111;
        }
        // goto LABEL_111;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_111;
        }
        v80 = env;
        if (self.findStatic == 0) {
            v116 = NativeSupport.raw(env);
            // goto LABEL_636;
        }
        v848 = NativeSupport.raw(env, "c");
        v874 = v69.findStatic();
        // goto LABEL_111;
        v71 = env;
        if (Class.class == 0) {
            // label LABEL_635:
            v116 = NativeSupport.raw(env);
            // goto LABEL_636;
        }
        v84 = NativeSupport.raw(env, 2, Class.class, 0, v848, v78, MethodHandles.Lookup.class);
        if (Long.class == 0) {
            // label LABEL_111:
            v116 = NativeSupport.exceptionOccurred();
            // goto LABEL_636;
        }
        v88 = env;
        if (Long.TYPE == 0) {
            v116 = NativeSupport.raw(env);
            // label LABEL_636:
            v160 = env;
            if ((NativeSupport.raw(env, v116, Pl.class)) == 0) {
                // goto LABEL_848;
            }
            // goto LABEL_244;
            // goto LABEL_847;
        }
        v90 = NativeSupport.raw(env, Long.class, Long.TYPE);
        v84[0] = v90;
        v84[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_111;
        }
        v93 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_111;
        }
        v71 = env;
        if (Object.class == 0) {
            // goto LABEL_635;
        }
        v95 = NativeSupport.raw(env, 3, Object.class, 0, v84);
        v95[0] = v69;
        v95[1] = "X";
        v95[2] = v93;
        if (InternalUtil.class == 0) {
            // goto LABEL_111;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_111;
        }
        v870 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_111;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_111;
        }
        v870 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_111;
        }
        v101 = NewGlobalRef(v870);
        v870 = sub_46EF4360ED20(env, 96035, v101);
        // label LABEL_100:
        v103 = env;
        if (Object.class == 0) {
            v673 = NativeSupport.raw(env);
            // label LABEL_646:
            v160 = env;
            if (Pl.class == 0) {
                // goto LABEL_847;
            }
            v548 = NativeSupport.raw(env, v673, Pl.class);
            // goto LABEL_519;
        }
        v104 = NativeSupport.raw(env, 2, Object.class, 0, v56);
        if (Long.class == 0) {
            // goto LABEL_645;
        }
        if (Long.class == 0) {
            // goto LABEL_645;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_645;
        }
        v110 = Long.valueOf();
        v104[0] = v110;
        if (NativeSupport.hasException()) {
            // goto LABEL_111;
        }
        v111 = Long.valueOf();
        v104[1] = v111;
        if (NativeSupport.hasException()) {
            // goto LABEL_111;
        }
        // label LABEL_645:
        v673 = NativeSupport.exceptionOccurred();
        // goto LABEL_646;
        v115 = v113.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_111;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_111;
        }
        // label LABEL_323:
        v872.m256i_i64[0] = 0x4E879E7328B10E4F;
        v872.m256i_i64[1] = v24;
        if (((int)(NativeSupport.raw(96037, v870))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_490;
            }
            if (lookup == 0) {
                // goto LABEL_490;
            }
            v524 = Object.lookup();
            // goto LABEL_490;
            v368 = env;
            if (Class.class == 0) {
                // goto LABEL_589;
            }
            v594 = NativeSupport.raw(env, 3, Class.class, 0);
            v368 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_589;
            }
            NativeSupport.raw(env, v594, 0, MethodHandles.Lookup.class);
            v368 = env;
            if (String.class == 0) {
                // goto LABEL_589;
            }
            NativeSupport.raw(env, v594, 1, String.class);
            v368 = env;
            if (MethodType.class == 0) {
                // goto LABEL_589;
            }
            NativeSupport.raw(env, v594, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_490;
            }
            v600 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_490;
            }
            // goto LABEL_490;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_490;
            }
            v377 = env;
            if (self.findStatic == 0) {
                // goto LABEL_640;
            }
            v861 = NativeSupport.raw(env, "c");
            v874 = v524.findStatic();
            // goto LABEL_490;
            v368 = env;
            if (Class.class == 0) {
                // goto LABEL_589;
            }
            v605 = NativeSupport.raw(env, 3, Class.class, 0, v861, v600, MethodHandles.Lookup.class);
            v368 = env;
            if (Object.class == 0) {
                // goto LABEL_589;
            }
            NativeSupport.raw(env, v605, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_490;
            }
            v386 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_639;
            }
            v611 = NativeSupport.raw(env, Long.class, Long.TYPE);
            v605[1] = v611;
            v605[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_490;
            }
            v614 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_490;
            }
            v368 = env;
            if (Object.class == 0) {
                // goto LABEL_589;
            }
            v616 = NativeSupport.raw(env, 3, Object.class, 0, v605);
            v616[0] = v524;
            v616[1] = "\u00cf";
            v616[2] = v614;
            if (InternalUtil.class == 0) {
                // goto LABEL_490;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_490;
            }
            v870 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_490;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_490;
            }
            v870 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_490;
            }
            v622 = NewGlobalRef(v870);
            v870 = sub_46EF4360ED20(env, 96037, v622);
        }
        v352 = env;
        if (Object.class != 0) {
            v353 = NativeSupport.raw(env, 3, Object.class, 0);
            v353[0] = v115;
            v359 = Long.valueOf();
            v353[1] = v359;
            if (NativeSupport.hasException()) {
                // goto LABEL_490;
            }
            v360 = Long.valueOf();
            v353[2] = v360;
            if (NativeSupport.hasException()) {
                // goto LABEL_490;
            }
            v364 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_490;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_490;
            }
            v872.m256i_i64[0] = 0x4E86162F76690667;
            v872.m256i_i64[1] = v24;
            if (((int)(NativeSupport.raw(96038, v870))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_490;
                }
                if (lookup == 0) {
                    // goto LABEL_490;
                }
                v366 = Object.lookup();
                // goto LABEL_490;
                v368 = env;
                if (Class.class == 0) {
                    // goto LABEL_589;
                }
                v369 = NativeSupport.raw(env, 3, Class.class, 0);
                v368 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_589;
                }
                NativeSupport.raw(env, v369, 0, MethodHandles.Lookup.class);
                v368 = env;
                if (String.class == 0) {
                    // goto LABEL_589;
                }
                NativeSupport.raw(env, v369, 1, String.class);
                v368 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_589;
                }
                NativeSupport.raw(env, v369, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_490;
                }
                v375 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_490;
                }
                // goto LABEL_490;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_490;
                }
                v377 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_640;
                }
                v856 = NativeSupport.raw(env, "c");
                v874 = v366.findStatic();
                // goto LABEL_490;
                v368 = env;
                if (Class.class == 0) {
                    // goto LABEL_589;
                }
                v381 = NativeSupport.raw(env, 3, Class.class, 0, v856, v375, MethodHandles.Lookup.class);
                v368 = env;
                if (Object.class == 0) {
                    // goto LABEL_589;
                }
                NativeSupport.raw(env, v381, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_490;
                }
                v386 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_639;
                }
                v388 = NativeSupport.raw(env, Long.class, Long.TYPE);
                v381[1] = v388;
                v381[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_490;
                }
                v391 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_490;
                }
                v368 = env;
                if (Object.class == 0) {
                    // goto LABEL_589;
                }
                v393 = NativeSupport.raw(env, 3, Object.class, 0, v381);
                v393[0] = v366;
                v393[1] = "\u00cf";
                v393[2] = v391;
                if (InternalUtil.class == 0) {
                    // goto LABEL_490;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_490;
                }
                v870 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_490;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_490;
                }
                v870 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_490;
                }
                v399 = NewGlobalRef(v870);
                v870 = sub_46EF4360ED20(env, 96038, v399);
            }
            v401 = env;
            if (Object.class == 0) {
                v670 = NativeSupport.raw(env);
                // goto LABEL_632;
            }
            v402 = NativeSupport.raw(env, 3, Object.class, 0, v353);
            v402[0] = v364;
            v408 = Long.valueOf();
            v402[1] = v408;
            if (NativeSupport.hasException()) {
                // goto LABEL_490;
            }
            v409 = Long.valueOf();
            v402[2] = v409;
            if (NativeSupport.hasException()) {
                // goto LABEL_490;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_490;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_490;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_490;
            }
            v413 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_490;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_490;
            }
            v872.m256i_i64[0] = 0x4E86D538EA4CBA7D;
            v872.m256i_i64[1] = v24;
            if (((int)(NativeSupport.raw(96039, v870))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_490;
                }
                if (lookup == 0) {
                    // goto LABEL_490;
                }
                v415 = Object.lookup();
                // goto LABEL_490;
                v368 = env;
                if (Class.class == 0) {
                    // goto LABEL_589;
                }
                v417 = NativeSupport.raw(env, 3, Class.class, 0);
                v368 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_589;
                }
                NativeSupport.raw(env, v417, 0, MethodHandles.Lookup.class);
                v368 = env;
                if (String.class == 0) {
                    // goto LABEL_589;
                }
                NativeSupport.raw(env, v417, 1, String.class);
                v368 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_589;
                }
                NativeSupport.raw(env, v417, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_490;
                }
                v423 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_490;
                }
                // goto LABEL_490;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_490;
                }
                v377 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_640;
                }
                v858 = NativeSupport.raw(env, "c");
                v874 = v415.findStatic();
                // goto LABEL_490;
                v368 = env;
                if (Class.class == 0) {
                    // goto LABEL_589;
                }
                v428 = NativeSupport.raw(env, 2, Class.class, 0, v858, v423, MethodHandles.Lookup.class);
                if (Long.class == 0) {
                    // goto LABEL_490;
                }
                v386 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_639;
                }
                v433 = NativeSupport.raw(env, Long.class, Long.TYPE);
                v428[0] = v433;
                v428[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_490;
                }
                v436 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_490;
                }
                v368 = env;
                if (Object.class == 0) {
                    // goto LABEL_589;
                }
                v438 = NativeSupport.raw(env, 3, Object.class, 0, v428);
                v438[0] = v415;
                v438[1] = "X";
                v438[2] = v436;
                if (InternalUtil.class == 0) {
                    // goto LABEL_490;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_490;
                }
                v870 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_490;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_490;
                }
                v870 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_490;
                }
                v444 = NewGlobalRef(v870);
                v870 = sub_46EF4360ED20(env, 96039, v444);
            }
            v368 = env;
            if (Object.class == 0) {
                // goto LABEL_589;
            }
            v446 = NativeSupport.raw(env, 2, Object.class, 0, v402);
            if (Long.class == 0) {
                // goto LABEL_490;
            }
            if (Long.class == 0) {
                // goto LABEL_490;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_490;
            }
            v452 = Long.valueOf();
            v446[0] = v452;
            if (NativeSupport.hasException()) {
                // goto LABEL_490;
            }
            v453 = Long.valueOf();
            v446[1] = v453;
            if (NativeSupport.hasException()) {
                // goto LABEL_490;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_490;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_490;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_490;
            }
            v457 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_490;
            }
            v872.m256i_i64[0] = v457;
            if (NativeSupport.hasException()) {
                // goto LABEL_490;
            }
            v872.m256i_i64[1] = 0x4E84BA607E55ED58;
            v872.m256i_i64[2] = v24;
            if (((int)(NativeSupport.raw(96040, v870))) != 0) {
                // goto LABEL_444;
            }
            if (Object.class == 0) {
                // goto LABEL_490;
            }
            if (lookup == 0) {
                // goto LABEL_490;
            }
            v459 = Object.lookup();
            // goto LABEL_490;
            v368 = env;
            if (Class.class == 0) {
                // goto LABEL_589;
            }
            v461 = NativeSupport.raw(env, 3, Class.class, 0);
            v368 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_589;
            }
            NativeSupport.raw(env, v461, 0, MethodHandles.Lookup.class);
            v368 = env;
            if (String.class == 0) {
                // goto LABEL_589;
            }
            NativeSupport.raw(env, v461, 1, String.class);
            v368 = env;
            if (MethodType.class == 0) {
                // goto LABEL_589;
            }
            NativeSupport.raw(env, v461, 2, MethodType.class);
            // label LABEL_490:
            v525 = NativeSupport.exceptionOccurred();
            // label LABEL_491:
            v160 = env;
            if (Pl.class == 0) {
                // goto LABEL_847;
            }
            if ((NativeSupport.raw(env, v525, Pl.class)) == 0) {
                // goto LABEL_848;
            }
            // goto LABEL_493;
            v377 = env;
            NativeSupport.raw(env, "c");
            v874 = v459.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_490;
            }
            if (Boolean.class == 0) {
                // goto LABEL_490;
            }
            v386 = env;
            NativeSupport.raw(env, Boolean.class, Boolean.TYPE);
            v368 = env;
            if (Class.class == 0) {
                // goto LABEL_589;
            }
            v475 = NativeSupport.raw(env, 4, Class.class, 0);
            v368 = env;
            if (Object.class == 0) {
                // goto LABEL_589;
            }
            NativeSupport.raw(env, v475, 0, Object.class);
            v475[1] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_490;
            }
            v386 = env;
            v482 = NativeSupport.raw(env, Long.class, Long.TYPE);
            v475[2] = v482;
            v475[3] = Long.TYPE;
            v485 = MethodType.methodType();
            v368 = env;
            if (Object.class == 0) {
                // goto LABEL_589;
            }
            v487 = NativeSupport.raw(env, 3, Object.class, 0, v475, v467);
            v487[0] = v459;
            v487[1] = "\u00cf";
            v487[2] = v485;
            v870 = InternalUtil.invokeMethodHandle();
            v870 = InternalUtil.spreadOf();
            v493 = NewGlobalRef(v870);
            v870 = sub_46EF4360ED20(env, 96040, v493);
            // label LABEL_444:
            v368 = env;
            v495 = NativeSupport.raw(env, 4, Object.class, 0, v446);
            v495[0] = v413;
            v495[1] = v872.m256i_i64[0];
            v501 = Long.valueOf();
            v495[2] = v501;
            v502 = Long.valueOf();
            v495[3] = v502;
            v506 = InternalUtil.invokeSpread();
            v871 = (int)(v506.booleanValue());
            if (((int)v872.m256i_u32[0]) <= 0) {
                if (v871 != 0) {
                    // goto LABEL_652;
                }
                // goto LABEL_650;
            }
            v872.m256i_i32[0] = v871;
            if (v871 != 0) {
                // goto LABEL_652;
            }
            if (((int)v871) == 0) {
                // goto LABEL_651;
            }
            v871 = (long)self;
            if (self == null) {
                v509 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_845;
                }
                NativeSupport.raw(env, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // label LABEL_792:
                    v794 = NativeSupport.exceptionOccurred();
                    // goto LABEL_846;
                }
            }
            if (BA.class == 0) {
                // goto LABEL_792;
            }
            if (self.y == 0) {
                // goto LABEL_792;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_792;
            }
            v872.m256i_i64[0] = v24 ^ 0x4D9CD0897235;
            v872.m256i_i32[2] = 1;
            if (Object.class == 0) {
                // goto LABEL_792;
            }
            v872.m256i_i64[1] = new Object[v872.m256i_u32[2]];
            if (v872.m256i_i64[1] == 0) {
                // goto LABEL_792;
            }
            *(v872.m256i_u64[1]) = *v872.m256i_i8;
            v872.m256i_i64[0] = v872.m256i_i64[2];
            *(v872.m256i_u64[2]) = *(v872.m256i_u64[1]);
            v872.m256i_i64[1] = v872.m256i_i64[3];
            if (Long.class == 0) {
                // goto LABEL_792;
            }
            if (Long.class == 0) {
                // goto LABEL_792;
            }
            v515 = env;
            if (Long.valueOf == 0) {
                v794 = NativeSupport.raw(env);
                // goto LABEL_846;
            }
            v872.m256i_i64[2] = NativeSupport.raw(env, Long.class, Long.valueOf, v872.m256i_u64[2]);
            if (NativeSupport.hasException()) {
                // goto LABEL_792;
            }
            v872.m256i_i32[6] = 0;
            v872.m256i_i64[2] = v872.m256i_i64[3];
            v872.m256i_i64[3] = v872.m256i_i64[2];
            v872.m256i_i64[1][0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_792;
            }
            if (CJJ.class == 0) {
                // goto LABEL_792;
            }
            if (self.w == 0) {
                // goto LABEL_792;
            }
            if (v871.y != 0) {
                v871 = v871.y.w(v872);
                // label LABEL_650:
                if (((int)v871) == 0) {
                    if (v872.m256i_i32[0] < 0) {
                        return;
                    }
                    // label LABEL_655:
                    v871 = (long)self;
                    v872.m256i_i64[0] = v24 ^ 0x13B6C4C076F3;
                    if (CJJ.class == 0) {
                        // label LABEL_659:
                        v679 = NativeSupport.exceptionOccurred();
                        // goto LABEL_741;
                    }
                    v678 = env;
                    v872.m256i_i64[1] = NativeSupport.raw(env, CJJ.class, CJJ.L);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_659;
                    }
                    v872.m256i_i32[4] = 2;
                    if (Object.class == 0) {
                        // goto LABEL_659;
                    }
                    v872.m256i_i64[2] = new Object[v872.m256i_u32[4]];
                    if (v872.m256i_i64[2] == 0) {
                        // goto LABEL_659;
                    }
                    v737 = *(v872.m256i_u64[1]);
                    v872.m256i_i64[1] = v872.m256i_i64[2];
                    v872.m256i_i64[2] = *((v737) + 1);
                    v873 = 1;
                    v872.m256i_i64[3] = v873;
                    if ((*((v737) + 1)) != 0) {
                        *((v737) + 1)[0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_659;
                        }
                        *(v872.m256i_u64[1]) = *v872.m256i_i8;
                        v872.m256i_i64[0] = v872.m256i_i64[2];
                        *(v872.m256i_u64[2]) = *(v872.m256i_u64[1]);
                        v872.m256i_i64[1] = v872.m256i_i64[3];
                        if (Long.class == 0) {
                            // goto LABEL_659;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_659;
                        }
                        v741 = env;
                        if (Long.valueOf == 0) {
                            v679 = NativeSupport.raw(env);
                            // label LABEL_741:
                            v160 = env;
                            if ((NativeSupport.raw(env, v679, Pl.class)) != 0) {
                                // goto LABEL_743;
                            }
                            // label LABEL_848:
                            Throw(v679);
                            return;
                            // label LABEL_847:
                            NativeSupport.raw(env);
                            // goto LABEL_848;
                        }
                        v872.m256i_i64[2] = NativeSupport.raw(env, Long.class, Long.valueOf, v872.m256i_u64[2]);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_659;
                        }
                        v872.m256i_i32[6] = 0;
                        v872.m256i_i64[2] = v872.m256i_i64[3];
                        v872.m256i_i64[3] = v872.m256i_i64[2];
                        v872.m256i_i64[1][0] = /*value unresolved*/ null;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_659;
                        }
                        if (BA.class == 0) {
                            // goto LABEL_659;
                        }
                        if (self.V == 0) {
                            // goto LABEL_659;
                        }
                        if (v871 != 0) {
                            v871.V(v872);
                            return;
                            // goto LABEL_659;
                        }
                    }
                    v678 = env;
                    NativeSupport.raw(env, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_659;
                    v679 = NativeSupport.raw(env);
                    // goto LABEL_741;
                    v158 = NativeSupport.exceptionOccurred();
                    v162 = env;
                    if ((NativeSupport.raw(env, v158, Pl.class)) != 0) {
                        // label LABEL_743:
                        v872.m256i_i64[0] = 0x4E82A8DE30B5FA29;
                        v872.m256i_i64[1] = v24;
                        if (((int)(NativeSupport.raw(96045, v870))) == 0) {
                            v760 = Object.lookup();
                            return;
                            v762 = new Class[3];
                            v762[0] = MethodHandles.Lookup.class;
                            v762[1] = String.class;
                            v762[2] = MethodType.class;
                            v769 = MethodType.methodType();
                            return;
                            v760.findStatic();
                            return;
                            v774 = new Class[3];
                            v774[0] = Object.class;
                            v774[1] = Long.TYPE;
                            v774[2] = Long.TYPE;
                            v783 = MethodType.methodType();
                            v785 = new Object[3];
                            v785[0] = v760;
                            v785[1] = "\u00df";
                            v785[2] = v783;
                            v870 = InternalUtil.invokeMethodHandle();
                            v870 = InternalUtil.spreadOf();
                            v791 = NewGlobalRef(v870);
                            v870 = sub_46EF4360ED20(env, 96045, v791);
                        }
                        v748 = new Object[3];
                        v748[0] = v158;
                        v753 = Long.valueOf();
                        v748[1] = v753;
                        v754 = Long.valueOf();
                        v748[2] = v754;
                        v758 = InternalUtil.invokeSpread();
                        if (v758 != 0) {
                            // goto LABEL_256;
                        }
                        // goto LABEL_755;
                    }
                    // label LABEL_688:
                    v276 = env;
                    // goto LABEL_689;
                    // label LABEL_687:
                    NativeSupport.raw(env);
                    // goto LABEL_688;
                }
                // goto LABEL_651;
                // goto LABEL_792;
            }
            v509 = env;
            NativeSupport.raw(env, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_792;
            // label LABEL_845:
            v794 = NativeSupport.raw(env);
            // label LABEL_846:
            v160 = env;
            if (Pl.class == 0) {
                // goto LABEL_847;
            }
            // goto LABEL_629;
            // goto LABEL_490;
            // label LABEL_589:
            v525 = NativeSupport.raw(env);
            // goto LABEL_491;
            // goto LABEL_490;
            // label LABEL_639:
            v525 = NativeSupport.raw(env);
            // goto LABEL_491;
            // label LABEL_640:
            v525 = NativeSupport.raw(env);
            // goto LABEL_491;
            v670 = NativeSupport.exceptionOccurred();
            // label LABEL_632:
            v160 = env;
            if (Pl.class == 0) {
                // goto LABEL_847;
            }
            if ((NativeSupport.raw(env, v670, Pl.class)) == 0) {
                // goto LABEL_848;
            }
            // label LABEL_493:
            // goto LABEL_494;
            v542 = NativeSupport.exceptionOccurred();
        } else {
            v542 = NativeSupport.raw(env);
        }
        v160 = env;
        if (Pl.class == 0) {
            // goto LABEL_847;
        }
        if ((NativeSupport.raw(env, v542, Pl.class)) == 0) {
            // goto LABEL_848;
        }
        // label LABEL_494:
        v872.m256i_i64[0] = 0x4E82A8DE30B5FA29;
        v872.m256i_i64[1] = v24;
        if (((int)(NativeSupport.raw(96041, v870))) != 0) {
            // goto LABEL_495;
        }
        if (Object.class == 0) {
            // goto LABEL_514;
        }
        if (lookup == 0) {
            // goto LABEL_514;
        }
        v544 = Object.lookup();
        // goto LABEL_514;
        v528 = env;
        if (Class.class == 0) {
            // goto LABEL_627;
        }
        v634 = NativeSupport.raw(env, 3, Class.class, 0);
        v528 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_627;
        }
        NativeSupport.raw(env, v634, 0, MethodHandles.Lookup.class);
        v528 = env;
        if (String.class == 0) {
            // goto LABEL_627;
        }
        NativeSupport.raw(env, v634, 1, String.class);
        v528 = env;
        if (MethodType.class == 0) {
            // goto LABEL_627;
        }
        NativeSupport.raw(env, v634, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_514;
        }
        v641 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_514;
        }
        // goto LABEL_514;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_514;
        }
        v643 = env;
        if (self.findStatic == 0) {
            v545 = NativeSupport.raw(env);
            // goto LABEL_628;
        }
        v862 = NativeSupport.raw(env, "c");
        v544.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_514;
        }
        if (Pl.class == 0) {
            v158 = NativeSupport.exceptionOccurred();
            // goto LABEL_522;
        }
        v649 = env;
        if (Class.class == 0) {
            // goto LABEL_641;
        }
        v650 = NativeSupport.raw(env, 3, Class.class, 0, v862, v641, MethodHandles.Lookup.class);
        v649 = env;
        if (Object.class == 0) {
            // goto LABEL_641;
        }
        NativeSupport.raw(env, v650, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_626;
        }
        v655 = env;
        if (Long.TYPE == 0) {
            v668 = NativeSupport.raw(env);
            // goto LABEL_800;
        }
        v657 = NativeSupport.raw(env, Long.class, Long.TYPE);
        v650[1] = v657;
        v650[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_626;
        }
        v660 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_626;
        }
        v649 = env;
        if (Object.class == 0) {
            // label LABEL_641:
            v668 = NativeSupport.raw(env);
            // goto LABEL_800;
        }
        v662 = NativeSupport.raw(env, 3, Object.class, 0, v650);
        v662[0] = v544;
        v662[1] = "\u00df";
        v662[2] = v660;
        // label LABEL_626:
        v668 = NativeSupport.exceptionOccurred();
        // label LABEL_800:
        if ((v668 instanceof Pl) == 0) {
            Throw(v668);
            return;
        }
        // goto LABEL_802;
        v845 = NewGlobalRef(v870);
        v870 = sub_46EF4360ED20(env, 96041, v845);
        // label LABEL_495:
        v528 = env;
        if (Object.class == 0) {
            // label LABEL_627:
            v545 = NativeSupport.raw(env);
            // goto LABEL_628;
        }
        v529 = NativeSupport.raw(env, 3, Object.class, 0);
        v529[0] = v668;
        if (Long.class == 0) {
            // goto LABEL_514;
        }
        if (Long.class == 0) {
            // goto LABEL_514;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_514;
        }
        v535 = Long.valueOf();
        v529[1] = v535;
        if (NativeSupport.hasException()) {
            // goto LABEL_514;
        }
        v536 = Long.valueOf();
        v529[2] = v536;
        if (NativeSupport.hasException()) {
            // goto LABEL_514;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_514;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_514;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_514;
        }
        v540 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_514;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_514;
        }
        if (v540 != 0) {
            Throw();
            // label LABEL_514:
            v545 = NativeSupport.exceptionOccurred();
            // goto LABEL_628;
        }
        v797 = env;
        NativeSupport.raw(env, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_514;
        v545 = NativeSupport.raw(env);
        // label LABEL_628:
        v160 = env;
        if (Pl.class == 0) {
            // goto LABEL_847;
        }
        // label LABEL_629:
        if ((NativeSupport.raw(env, v545, Pl.class)) == 0) {
            // goto LABEL_848;
        }
        // label LABEL_802:
        v872.m256i_i64[0] = 0x4E82A8DE30B5FA29;
        v872.m256i_i64[1] = v24;
        if (((int)(NativeSupport.raw(96042, v870))) == 0) {
            v813 = Object.lookup();
            return;
            v815 = new Class[3];
            v815[0] = MethodHandles.Lookup.class;
            v815[1] = String.class;
            v815[2] = MethodType.class;
            v822 = MethodType.methodType();
            return;
            v813.findStatic();
            return;
            v827 = new Class[3];
            v827[0] = Object.class;
            v827[1] = Long.TYPE;
            v827[2] = Long.TYPE;
            v836 = MethodType.methodType();
            v838 = new Object[3];
            v838[0] = v813;
            v838[1] = "\u00df";
            v838[2] = v836;
            v870 = InternalUtil.invokeMethodHandle();
            v870 = InternalUtil.spreadOf();
            v844 = NewGlobalRef(v870);
            v870 = sub_46EF4360ED20(env, 96042, v844);
        }
        v801 = new Object[3];
        v801[0] = v545;
        v806 = Long.valueOf();
        v801[1] = v806;
        v807 = Long.valueOf();
        v801[2] = v807;
        v811 = InternalUtil.invokeSpread();
        if (v811 != 0) {
            Throw();
            return;
        }
        // goto LABEL_755;
    }

    // native EA: 0x46ef361c92d0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void e(Object[] arg0) {
            byte v8;
            long v11;
            long v15;
            long v17;
            long v22;
            long v23;
            long v27;
            long v33;
            long v38;
            long v39;
            long v43;
            long v46;
            long v51;
            long v52;
            long v56;
            long v64;
            long v70;
            long v77;
            long v79;
            long v86;
            long v91;
            long v99;
            long v101;
            long v107;
            long v111;
            long v113;
            long v120;
            long v128;
            long v131;
            long v140;
            long v142;
            long v148;
            long v150;
            long v152;
            long v159;
            long v165;
            long v173;
            long v175;
            long v179;
            long v186;
            long v187;
            long v189;

        if (arg0 == 0) {
            // goto LABEL_92;
        }
        if (arg0.length <= 0) {
            // goto LABEL_92;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_92:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_94;
        }
        v11 = arg0[0].longValue();
        v15 = BA.a ^ v11;
        if (((int)(NativeSupport.raw(96047, v186))) == 0) {
            v77 = Object.lookup();
            return;
            v79 = new Class[3];
            v79[0] = MethodHandles.Lookup.class;
            v79[1] = String.class;
            v79[2] = MethodType.class;
            v86 = MethodType.methodType();
            v189 = v77.findStatic();
            return;
            v91 = new Class[2];
            v91[0] = Long.TYPE;
            v91[1] = Long.TYPE;
            v99 = MethodType.methodType();
            v101 = new Object[3];
            v101[0] = v77;
            v101[1] = "\u00df";
            v101[2] = v99;
            v186 = InternalUtil.invokeMethodHandle();
            v186 = InternalUtil.spreadOf();
            v107 = NewGlobalRef(v186);
            v186 = sub_46EF4360ED20(a1, 96047, v107);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = Long.valueOf();
        v17[1] = v23;
        v27 = InternalUtil.invokeSpread();
        if (v27 == 0) {
            // goto LABEL_94;
        }
        v27.l(self.w);
        if (self == 0) {
            // goto LABEL_94;
        }
        self.p();
        if (((int)(NativeSupport.raw(96059, v186))) == 0) {
            v111 = Object.lookup();
            return;
            v113 = new Class[3];
            v113[0] = MethodHandles.Lookup.class;
            v113[1] = String.class;
            v113[2] = MethodType.class;
            v120 = MethodType.methodType();
            return;
            v111.findStatic();
            v128 = new Class[3];
            v131 = env;
            NativeSupport.raw(a1, v128, 0, Object.class);
            v128[1] = Long.TYPE;
            v128[2] = Long.TYPE;
            v140 = MethodType.methodType();
            v142 = new Object[3];
            v142[0] = v111;
            v142[1] = "\u00cf";
            v142[2] = v140;
            v186 = InternalUtil.invokeMethodHandle();
            v186 = InternalUtil.spreadOf();
            v148 = NewGlobalRef(v186);
            v186 = sub_46EF4360ED20(a1, 96059, v148);
        }
        v33 = new Object[3];
        v33[0] = self.H;
        v38 = Long.valueOf();
        v33[1] = v38;
        v39 = Long.valueOf();
        v33[2] = v39;
        v43 = InternalUtil.invokeSpread();
        v187 = (int)(v43.booleanValue());
        if (((int)(NativeSupport.raw(96060, v186))) == 0) {
            v150 = Object.lookup();
            return;
            v152 = new Class[3];
            v152[0] = MethodHandles.Lookup.class;
            v152[1] = String.class;
            v152[2] = MethodType.class;
            v159 = MethodType.methodType();
            v189 = v150.findStatic();
            v165 = new Class[2];
            v165[0] = Long.TYPE;
            v165[1] = Long.TYPE;
            v173 = MethodType.methodType();
            v175 = new Object[3];
            v175[0] = v150;
            v175[1] = "\u00df";
            v175[2] = v173;
            v186 = InternalUtil.invokeMethodHandle();
            v186 = InternalUtil.spreadOf();
            v179 = NewGlobalRef(v186);
            v186 = sub_46EF4360ED20(a1, 96060, v179);
        }
        v46 = new Object[2];
        v51 = Long.valueOf();
        v46[0] = v51;
        v52 = Long.valueOf();
        v46[1] = v52;
        v56 = InternalUtil.invokeSpread();
        if (v56 != 0) {
            v56.c(self.w);
            return;
            v64 = Long.valueOf(v15 ^ 0x541F9E200D0);
        // [invalid target] v15 ^ 0x541F9E200D0[0] = /*value unresolved*/ null;
            self.T(v15 ^ 0x541F9E200D0);
            v70 = Long.valueOf(v15 ^ 0x47950BBEC8E1);
        // [invalid target] v15 ^ 0x47950BBEC8E1[0] = /*value unresolved*/ null;
            self.z(v15 ^ 0x47950BBEC8E1);
            return;
            // goto LABEL_94;
            return;
        }
        // label LABEL_94:
    }

    // native EA: 0x46ef361cb750  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void T(Object[] arg0) {
            byte v8;
            long v15;
            long v20;
            long v21;
            long v25;
            int v27;
            long v33;
            long v35;
            long v38;
            long v43;
            long v50;
            long v56;
            long v59;
            long v61;
            long v67;
            long v69;
            long v70;
            long v72;
            long v73;
            long v77;
            long v80;
            long v83;
            long v84;
            long v90;
            long v91;
            long v95;
            long v97;
            long v98;
            long v99;
            byte v103;
            long v105;
            long v107;
            long v114;
            long v116;
            long v121;
            long v122;
            long v127;
            long v129;
            long v133;
            long v134;
            long v138;
            long v140;
            long v146;
            long v147;
            long v151;
            long v154;
            long v156;
            long v163;
            long v168;
            long v171;
            long v179;
            long v181;
            long v187;
            long v189;
            long v195;
            long v197;
            long v204;

        if (arg0 != 0) {
            if (arg0.length <= 0) {
            } else {
                v8 = arg0[0] instanceof Long;
                if (v8 != 0) {
                    if (arg0[0] == 0) {
                        // label LABEL_147:
                        return;
                    }
                    arg0[0].longValue();
                    if (((int)(NativeSupport.raw(96061, v204))) == 0) {
                        v33 = Object.lookup();
                        return;
                        v35 = new Class[3];
                        v38 = env;
                        NativeSupport.raw(a1, v35, 0, MethodHandles.Lookup.class);
                        v35[1] = String.class;
                        v35[2] = MethodType.class;
                        v43 = MethodType.methodType();
                        v33.findStatic();
                        v50 = new Class[2];
                        v56 = GetStaticObjectField(Long.class);
                        v50[0] = v56;
                        v50[1] = Long.TYPE;
                        v59 = MethodType.methodType();
                        v61 = new Object[3];
                        v61[0] = v33;
                        v61[1] = "\u00df";
                        v61[2] = v59;
                        v204 = InternalUtil.invokeMethodHandle();
                        v204 = InternalUtil.spreadOf();
                        v67 = NewGlobalRef(v204);
                        v204 = sub_46EF4360ED20(a1, 96061, v67);
                    }
                    v15 = new Object[2];
                    v20 = Long.valueOf();
                    v15[0] = v20;
                    v21 = Long.valueOf();
                    v15[1] = v21;
                    v25 = InternalUtil.invokeSpread();
                    v27 = v25.intValue();
                    if (v27 != 0) {
                        // goto LABEL_25;
                    }
                    // goto LABEL_62;
                    v69 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_81;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_62:
                    v69 = env;
                    v70 = NativeSupport.raw(a1, self, self.s);
                    if (v70 == 0) {
                        return;
                    }
                    // goto LABEL_194;
                    v72 = env;
                    if (NullPointerException.class == 0) {
                        // goto LABEL_131;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_194:
                    v72 = env;
                    if (self.s == 0) {
                        // goto LABEL_131;
                    }
                    v73 = NativeSupport.raw(a1, self, self.s);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_102;
                    }
                    if (zD.class == 0) {
                        // goto LABEL_102;
                    }
                    if (self.G == 0) {
                        // goto LABEL_102;
                    }
                    if (v73 != 0) {
                        v73.G();
                        // label LABEL_25:
                        self.s = 0;
                        return;
                        // goto LABEL_102;
                    }
                    // label LABEL_129:
                    v72 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_102;
                    // label LABEL_131:
                    v98 = NativeSupport.raw(a1);
                    // goto LABEL_132;
                    // goto LABEL_102;
                    // goto LABEL_80;
                    // label LABEL_81:
                    v77 = NativeSupport.raw(a1);
                    // label LABEL_82:
                    v80 = env;
                    if (Pl.class == 0) {
                        NativeSupport.raw(a1);
                        // goto LABEL_151;
                    }
                    if ((NativeSupport.raw(a1, v77, Pl.class)) == 0) {
                        v99 = env;
                        // label LABEL_98:
                        v103 = NativeSupport.raw(a1, v77, Pl.class);
                        // label LABEL_134:
                        if (v103 != 0) {
                            if (((int)(NativeSupport.raw(96064, v204))) == 0) {
                                v154 = Object.lookup();
                                return;
                                v156 = new Class[3];
                                v156[0] = MethodHandles.Lookup.class;
                                v156[1] = String.class;
                                v156[2] = MethodType.class;
                                v163 = MethodType.methodType();
                                return;
                                v154.findStatic();
                                return;
                                v168 = new Class[3];
                                v171 = env;
                                NativeSupport.raw(a1, v168, 0, Object.class);
                                v168[1] = Long.TYPE;
                                v168[2] = Long.TYPE;
                                v179 = MethodType.methodType();
                                v181 = new Object[3];
                                v181[0] = v154;
                                v181[1] = "\u00df";
                                v181[2] = v179;
                                v204 = InternalUtil.invokeMethodHandle();
                                v204 = InternalUtil.spreadOf();
                                v187 = NewGlobalRef(v204);
                                v204 = sub_46EF4360ED20(a1, 96064, v187);
                            }
                            v140 = new Object[3];
                            v140[0] = v77;
                            v146 = Long.valueOf();
                            v140[1] = v146;
                            v147 = Long.valueOf();
                            v140[2] = v147;
                            v151 = InternalUtil.invokeSpread();
                            if (v151 != 0) {
                                // label LABEL_146:
                                Throw(v151);
                                return;
                            }
                            // goto LABEL_147;
                        }
                        // label LABEL_151:
                        Throw(v77);
                        return;
                    }
                    if (((int)(NativeSupport.raw(96063, v204))) != 0) {
                        // goto LABEL_85;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_102;
                    }
                    if (lookup == 0) {
                        // goto LABEL_102;
                    }
                    v105 = Object.lookup();
                    // goto LABEL_102;
                    v83 = env;
                    if (Class.class == 0) {
                        // goto LABEL_122;
                    }
                    v107 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v83 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_122;
                    }
                    NativeSupport.raw(a1, v107, 0, MethodHandles.Lookup.class);
                    v83 = env;
                    if (String.class == 0) {
                        // goto LABEL_122;
                    }
                    NativeSupport.raw(a1, v107, 1, String.class);
                    v83 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_122;
                    }
                    NativeSupport.raw(a1, v107, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_102;
                    }
                    v114 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_102;
                    }
                    // goto LABEL_102;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_102;
                    }
                    v116 = env;
                    if (self.findStatic == 0) {
                        v98 = NativeSupport.raw(a1);
                        // goto LABEL_132;
                    }
                    v197 = NativeSupport.raw(a1, "c");
                    v105.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_102;
                    }
                    if (Pl.class == 0) {
                        v151 = NativeSupport.exceptionOccurred();
                        // goto LABEL_146;
                    }
                    v121 = env;
                    v122 = NativeSupport.raw(a1, 3, Class.class, 0, v197, v114);
                    v121 = env;
                    NativeSupport.raw(a1, v122, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_121;
                    }
                    v127 = env;
                    if (Long.TYPE == 0) {
                        v134 = NativeSupport.raw(a1);
                        // goto LABEL_191;
                    }
                    v129 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v122[1] = v129;
                    v122[2] = Long.TYPE;
                    // label LABEL_121:
                    // label LABEL_191:
                    v99 = env;
                    // goto LABEL_98;
                    v121 = env;
                    v189 = NativeSupport.raw(a1, 3, Object.class, 0, v122);
                    v189[0] = v105;
                    v189[1] = "\u00df";
                    v189[2] = v133;
                    v204 = InternalUtil.invokeMethodHandle();
                    v204 = InternalUtil.spreadOf();
                    v195 = NewGlobalRef(v204);
                    v204 = sub_46EF4360ED20(a1, 96063, v195);
                    // label LABEL_85:
                    v83 = env;
                    v84 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v84[0] = v134;
                    v90 = Long.valueOf();
                    v84[1] = v90;
                    v91 = Long.valueOf();
                    v84[2] = v91;
                    v95 = InternalUtil.invokeSpread();
                    v97 = env;
                    if (NativeSupport.hasException()) {
                        v98 = NativeSupport.raw(a1);
                        // label LABEL_132:
                        v138 = env;
                        if (Pl.class == 0) {
                            NativeSupport.raw(a1);
                            // goto LABEL_151;
                        }
                        v103 = NativeSupport.raw(a1, v98, Pl.class);
                        // goto LABEL_134;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        if (v95 == 0) {
                            // goto LABEL_129;
                        }
                        Throw(v95);
                    }
                    // label LABEL_102:
                    v98 = NativeSupport.exceptionOccurred();
                    // goto LABEL_132;
                    // label LABEL_122:
                    v98 = NativeSupport.raw(a1);
                    // goto LABEL_132;
                    // goto LABEL_121;
                    v134 = NativeSupport.raw(a1);
                    // goto LABEL_191;
                    // label LABEL_80:
                    v77 = NativeSupport.exceptionOccurred();
                    // goto LABEL_82;
                }
            }
        }
    }

    // native EA: 0x46ef361cd8c0  (([Ljava/lang/Object;)V)
    // lift confidence: medium
    private void z(Object[] arg0) {
            byte v8;
            long v23;
            long v27;
            long v31;
            long v35;
            int v37;
            long v48;
            long v50;
            long v56;
            long v65;
            long v73;
            long v75;
            long v81;
            Object[] v86 = new Object[2];

        if (arg0 == 0) {
            // goto LABEL_49;
        }
        if (arg0.length <= 0) {
            // goto LABEL_49;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_49:
            return;
        }
        if (arg0[0] != 0) {
            arg0[0].longValue();
            self.y = CJJ.s;
            self.i = 0;
            self.h = 0;
            self.R = 0;
            if (((int)(NativeSupport.raw(96065, stack))) == 0) {
                v48 = Object.lookup();
                return;
                v50 = new Class[3];
                v50[0] = MethodHandles.Lookup.class;
                v50[1] = String.class;
                v50[2] = MethodType.class;
                v56 = MethodType.methodType();
                return;
                v48.findStatic();
                v65 = new Class[2];
                v65[0] = Integer.TYPE;
                v65[1] = Long.TYPE;
                v73 = MethodType.methodType();
                v75 = new Object[3];
                v75[0] = v48;
                v75[1] = "k";
                v75[2] = v73;
                v81 = NewGlobalRef(InternalUtil.spreadOf());
            }
            v23 = new Object[2];
            v27 = Integer.valueOf();
            v23[0] = v27;
            v31 = Long.valueOf();
            v23[1] = v31;
            v35 = InternalUtil.invokeSpread();
            v37 = v35.intValue();
            self.n = v37;
        }
    }

    // native EA: 0x46ef361ce8e0  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void V(Object[] arg0) {
            byte v8;
            long v11;
            long v16;
            long v30;
            long v35;
            long v36;
            long v40;
            long v47;
            long v49;
            long v52;
            long v57;
            long v66;
            long v69;
            long v77;
            long v79;
            long v85;
            long v89;
            long v94;
            long v95;

        if (arg0 == 0) {
            // goto LABEL_17;
        }
        if (arg0.length <= 0) {
            // goto LABEL_17;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_17:
            return;
        }
        if (arg0[0] == 0) {
            // label LABEL_43:
            // goto LABEL_44;
        }
        v11 = arg0[0].longValue();
        v16 = v11 ^ BA.a;
        v95 = 1;
        if (arg0.length <= 1) {
            // goto LABEL_44;
        }
        if ((arg0[1] instanceof CJJ) == 0) {
            // label LABEL_44:
            return;
        }
        self.y = arg0[1];
        if (((int)(NativeSupport.raw(96066, v89))) == 0) {
            v47 = Object.lookup();
            return;
            v49 = new Class[3];
            v52 = env;
            NativeSupport.raw(a1, v49, 0, MethodHandles.Lookup.class);
            v49[1] = String.class;
            v49[2] = MethodType.class;
            v57 = MethodType.methodType();
            v47.findStatic();
            v66 = new Class[3];
            v69 = env;
            NativeSupport.raw(a1, v66, 0, Object.class);
            v66[1] = Long.TYPE;
            v66[2] = Long.TYPE;
            v77 = MethodType.methodType();
            v79 = new Object[3];
            v79[0] = v47;
            v79[1] = "\u00cf";
            v79[2] = v77;
            v89 = InternalUtil.invokeMethodHandle();
            v89 = InternalUtil.spreadOf();
            v85 = NewGlobalRef(v89);
            v89 = sub_46EF4360ED20(a1, 96066, v85);
        }
        v30 = new Object[3];
        v30[0] = self.H;
        v35 = Long.valueOf();
        v30[1] = v35;
        v36 = Long.valueOf();
        v30[2] = v36;
        v40 = InternalUtil.invokeSpread();
        v94 = v40.intValue();
        self.L(v94);
        return;
        // goto LABEL_43;
    }

    // native EA: 0x46ef361cf790  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean N(Object[] arg0) {
            byte v7;
            long v14;
            long v19;
            long v20;
            long v24;
            int v26;
            long v28;
            long v29;
            long v34;
            long v35;
            long v39;
            long v41;
            long v43;
            long v48;
            long v50;
            long v57;
            long v65;
            long v71;
            long v74;
            long v76;
            long v82;
            long v84;
            long v86;
            long v93;
            long v95;
            long v99;
            long v103;
            long v106;
            long v109;
            long v111;
            long v117;
            long v120;
            long v125;
            long v126;
            long v130;
            long v134;
            long v140;
            long v141;
            long v145;
            long v149;
            long v150;
            long v156;
            long v160;
            long v164;
            long v168;
            long v170;
            long v173;
            long v175;
            long v181;
            long v183;
            long v189;
            long v190;
            long v195;
            long v196;
            long v198;
            long v200;
            long v206;
            long v212;
            long v217;
            long v221;
            long v223;
            long v229;
            long v232;
            long v235;
            long v238;
            long v242;
            long v248;
            long v252;
            long v254;
            long v260;
            long v263;
            long v265;
            long v266;
            long v272;
            long v273;
            long v277;
            long v279;
            long v281;
            long v283;
            long v285;
            long v292;
            long v294;
            long v299;
            long v300;
            long v305;
            long v307;
            long v311;
            long v312;
            long v314;
            long v315;
            long v317;
            long v323;
            long v325;
            long v329;
            long v332;
            long v335;
            long v338;
            long v348;
            long v355;
            long v358;
            long v360;
            long v366;
            long v369;
            long v375;
            long v376;
            long v380;
            byte v382;
            long v384;
            long v388;
            long v394;
            long v401;
            long v406;
            long v409;
            long v411;
            long v417;
            long v419;
            long v425;
            long v426;
            long v432;
            long v434;
            long v440;
            long v446;
            long v452;
            long v455;
            long v457;
            long v463;
            long v466;
            long v472;
            long v473;
            long v479;
            long v481;
            long v487;
            long v492;
            long v498;
            long v501;
            long v503;
            long v509;
            long v512;
            long v518;
            long v519;
            long v525;
            long v527;
            long v528;
            long v534;
            long v536;
            long v540;
            long v544;
            long v546;
            long v549;
            long v551;
            long v557;
            long v559;
            long v565;
            long v566;
            long v571;
            long v572;
            long v575;
            long v581;
            long v582;
            long v587;
            long v589;
            long v596;
            long v601;
            long v604;
            long v612;
            long v614;
            long v620;
            long v622;
            long v624;
            long v630;
            long v638;
            long v645;
            long v648;
            long v650;
            long v656;
            long v659;
            long v665;
            long v666;
            long v670;
            long v718;
            long v721;
            long v724;
            long v726;
            long v728;
            long v731;
            long v734;
            long v736;
            long v737;
            long v747;
            long v748;
            long v749;
            long v750;
            long v753;

        if (arg0 == 0) {
            // goto LABEL_618;
        }
        if (arg0.length <= 0) {
            // goto LABEL_619;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // goto LABEL_619;
        }
        if (arg0[0] == 0) {
            // goto LABEL_618;
        }
        arg0[0].longValue();
        if (((int)(NativeSupport.raw(96068, v747))) == 0) {
            v48 = Object.lookup();
            return false;
            v50 = new Class[3];
            v50[0] = MethodHandles.Lookup.class;
            v50[1] = String.class;
            v50[2] = MethodType.class;
            v57 = MethodType.methodType();
            v48.findStatic();
            v65 = new Class[2];
            v71 = GetStaticObjectField(Long.class);
            v65[0] = v71;
            v65[1] = Long.TYPE;
            v74 = MethodType.methodType();
            v76 = new Object[3];
            v76[0] = v48;
            v76[1] = "\u00df";
            v76[2] = v74;
            v747 = InternalUtil.invokeMethodHandle();
            v747 = InternalUtil.spreadOf();
            v82 = NewGlobalRef(v747);
            v747 = sub_46EF4360ED20(a1, 96068, v82);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        v26 = v24.intValue();
        if (((int)(NativeSupport.raw(96069, v747))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_68;
            }
            if (lookup == 0) {
                // goto LABEL_68;
            }
            v84 = Object.lookup();
            // goto LABEL_68;
            v28 = env;
            if (Class.class == 0) {
                // goto LABEL_214;
            }
            v86 = NativeSupport.raw(a1, 3, Class.class, 0);
            v28 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_214;
            }
            NativeSupport.raw(a1, v86, 0, MethodHandles.Lookup.class);
            v28 = env;
            if (String.class == 0) {
                // goto LABEL_214;
            }
            NativeSupport.raw(a1, v86, 1, String.class);
            v28 = env;
            if (MethodType.class == 0) {
                // goto LABEL_214;
            }
            NativeSupport.raw(a1, v86, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_68;
            }
            v93 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
            // goto LABEL_68;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_68;
            }
            v95 = env;
            if (self.findStatic == 0) {
                // goto LABEL_255;
            }
            v718 = NativeSupport.raw(a1, "c");
            v748 = v84.findStatic();
            // goto LABEL_68;
            v28 = env;
            if (Class.class == 0) {
                // goto LABEL_214;
            }
            v99 = NativeSupport.raw(a1, 2, Class.class, 0, v718, v93);
            if (Long.class == 0) {
                // goto LABEL_68;
            }
            v103 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_259;
            }
            v106 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v99[0] = v106;
            v99[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_68;
            }
            v109 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
            v28 = env;
            if (Object.class == 0) {
                // goto LABEL_214;
            }
            v111 = NativeSupport.raw(a1, 3, Object.class, 0, v99);
            v111[0] = v84;
            v111[1] = "X";
            v111[2] = v109;
            if (InternalUtil.class == 0) {
                // goto LABEL_68;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_68;
            }
            v747 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_68;
            }
            v747 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
            v117 = NewGlobalRef(v747);
            v747 = sub_46EF4360ED20(a1, 96069, v117);
        }
        v28 = env;
        if (Object.class == 0) {
            // goto LABEL_214;
        }
        v29 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_68;
        }
        if (Long.class == 0) {
            // goto LABEL_68;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_68;
        }
        v34 = Long.valueOf();
        v29[0] = v34;
        if (NativeSupport.hasException()) {
            // goto LABEL_68;
        }
        v35 = Long.valueOf();
        v29[1] = v35;
        if (NativeSupport.hasException()) {
            // goto LABEL_68;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_68;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_68;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_68;
        }
        v39 = InternalUtil.invokeSpread();
        v41 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_35:
            v43 = NativeSupport.raw(a1);
            // label LABEL_215:
            v263 = env;
            if (Pl.class == 0) {
                // goto LABEL_622;
            }
            if ((NativeSupport.raw(a1, v43, Pl.class)) == 0) {
                // goto LABEL_623;
            }
            // label LABEL_217:
            if (((int)(NativeSupport.raw(96076, v747))) != 0) {
                // goto LABEL_218;
            }
            if (Object.class == 0) {
                // goto LABEL_232;
            }
            if (lookup == 0) {
                // goto LABEL_232;
            }
            v283 = Object.lookup();
            // goto LABEL_232;
            v265 = env;
            if (Class.class == 0) {
                // goto LABEL_484;
            }
            v285 = NativeSupport.raw(a1, 3, Class.class, 0);
            v265 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_484;
            }
            NativeSupport.raw(a1, v285, 0, MethodHandles.Lookup.class);
            v265 = env;
            if (String.class == 0) {
                // goto LABEL_484;
            }
            NativeSupport.raw(a1, v285, 1, String.class);
            v265 = env;
            if (MethodType.class == 0) {
                // goto LABEL_484;
            }
            NativeSupport.raw(a1, v285, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_232;
            }
            v292 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_232;
            }
            // goto LABEL_232;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_232;
            }
            v294 = env;
            v728 = NativeSupport.raw(a1, "c");
            v283.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_232:
                v281 = NativeSupport.exceptionOccurred();
                // goto LABEL_485;
            }
            if (Pl.class == 0) {
                v315 = NativeSupport.exceptionOccurred();
                // label LABEL_498:
                Throw(v315);
                return false;
            }
            v299 = env;
            v300 = NativeSupport.raw(a1, 3, Class.class, 0, v728, v292);
            v299 = env;
            NativeSupport.raw(a1, v300, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_251;
            }
            v305 = env;
            if (Long.TYPE == 0) {
                v312 = NativeSupport.raw(a1);
                // goto LABEL_269;
            }
            v307 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v300[1] = v307;
            v300[2] = Long.TYPE;
            // label LABEL_251:
            // label LABEL_269:
            v325 = env;
            // goto LABEL_270;
            v299 = env;
            v317 = NativeSupport.raw(a1, 3, Object.class, 0, v300);
            v317[0] = v283;
            v317[1] = "\u00df";
            v317[2] = v311;
            v747 = InternalUtil.invokeMethodHandle();
            v747 = InternalUtil.spreadOf();
            v323 = NewGlobalRef(v747);
            v747 = sub_46EF4360ED20(a1, 96076, v323);
            // label LABEL_218:
            v265 = env;
            v266 = NativeSupport.raw(a1, 3, Object.class, 0);
            v266[0] = v312;
            if (Long.class == 0) {
                // goto LABEL_232;
            }
            if (Long.class == 0) {
                // goto LABEL_232;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_232;
            }
            v272 = Long.valueOf();
            v266[1] = v272;
            if (NativeSupport.hasException()) {
                // goto LABEL_232;
            }
            v273 = Long.valueOf();
            v266[2] = v273;
            if (NativeSupport.hasException()) {
                // goto LABEL_232;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_232;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_232;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_232;
            }
            v277 = InternalUtil.invokeSpread();
            v279 = env;
            if (NativeSupport.hasException()) {
                // label LABEL_228:
                v281 = NativeSupport.raw(a1);
                // goto LABEL_485;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_232;
            }
            if (v277 != 0) {
                Throw(v277);
                // goto LABEL_232;
            }
            v314 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_232;
            // goto LABEL_528;
            // label LABEL_484:
            v281 = NativeSupport.raw(a1);
            // goto LABEL_485;
            // goto LABEL_251;
            v312 = NativeSupport.raw(a1);
            // goto LABEL_269;
            // label LABEL_527:
            v281 = NativeSupport.raw(a1);
            // goto LABEL_485;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_68;
        }
        if (((int)(NativeSupport.raw(96071, v747))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_68;
            }
            if (lookup == 0) {
                // goto LABEL_68;
            }
            v198 = Object.lookup();
            // goto LABEL_68;
            v28 = env;
            if (Class.class == 0) {
                // goto LABEL_214;
            }
            v200 = NativeSupport.raw(a1, 3, Class.class, 0);
            v28 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_214;
            }
            NativeSupport.raw(a1, v200, 0, MethodHandles.Lookup.class);
            v28 = env;
            if (String.class == 0) {
                // goto LABEL_214;
            }
            NativeSupport.raw(a1, v200, 1, String.class);
            v28 = env;
            if (MethodType.class == 0) {
                // goto LABEL_214;
            }
            NativeSupport.raw(a1, v200, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_68;
            }
            v206 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
            if (BA.class == 0) {
                // goto LABEL_68;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_68;
            }
            v95 = env;
            if (self.findStatic == 0) {
                // goto LABEL_255;
            }
            v724 = NativeSupport.raw(a1, "c");
            v198.findStatic();
            // goto LABEL_68;
            v28 = env;
            if (Class.class == 0) {
                // goto LABEL_214;
            }
            v212 = NativeSupport.raw(a1, 3, Class.class, 0, v724, v206);
            v28 = env;
            if (Object.class == 0) {
                // goto LABEL_214;
            }
            NativeSupport.raw(a1, v212, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_68;
            }
            v103 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_259;
            }
            v217 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v212[1] = v217;
            v212[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_68;
            }
            v221 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
            v28 = env;
            if (Object.class == 0) {
                // goto LABEL_214;
            }
            v223 = NativeSupport.raw(a1, 3, Object.class, 0, v212);
            v223[0] = v198;
            v223[1] = "\u00cf";
            v223[2] = v221;
            if (InternalUtil.class == 0) {
                // goto LABEL_68;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_68;
            }
            v747 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_68;
            }
            v747 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_68;
            }
            v229 = NewGlobalRef(v747);
            v747 = sub_46EF4360ED20(a1, 96071, v229);
        }
        v28 = env;
        if (Object.class == 0) {
            // goto LABEL_214;
        }
        v120 = NativeSupport.raw(a1, 3, Object.class, 0, v29);
        v120[0] = v39;
        if (Long.class == 0) {
            // goto LABEL_68;
        }
        if (Long.class == 0) {
            // goto LABEL_68;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_68;
        }
        v125 = Long.valueOf();
        v120[1] = v125;
        if (NativeSupport.hasException()) {
            // goto LABEL_68;
        }
        v126 = Long.valueOf();
        v120[2] = v126;
        if (NativeSupport.hasException()) {
            // goto LABEL_68;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_68;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_68;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_68;
        }
        v130 = InternalUtil.invokeSpread();
        v41 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_35;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // label LABEL_68:
            v43 = NativeSupport.exceptionOccurred();
            // goto LABEL_215;
        }
        if (((int)(NativeSupport.raw(96072, v747))) != 0) {
            // goto LABEL_107;
        }
        if (Object.class == 0) {
            // goto LABEL_68;
        }
        if (lookup == 0) {
            // goto LABEL_68;
        }
        v748 = Object.lookup();
        // goto LABEL_68;
        v28 = env;
        if (Class.class == 0) {
            // goto LABEL_214;
        }
        v232 = NativeSupport.raw(a1, 3, Class.class, 0);
        v28 = env;
        // label LABEL_214:
        v43 = NativeSupport.raw(a1);
        // goto LABEL_215;
        NativeSupport.raw(a1, v212, 2, v235);
        if (methodType == 0) {
            // goto LABEL_68;
        }
        v238 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_68;
        }
        if (BA.class == 0) {
            // goto LABEL_68;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_68;
        }
        v95 = env;
        if (self.findStatic == 0) {
            // label LABEL_255:
            v43 = NativeSupport.raw(a1);
            // goto LABEL_215;
        }
        v726 = NativeSupport.raw(a1, "c");
        v750 = v748.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_68;
        }
        if (Pg.class == 0) {
            // goto LABEL_68;
        }
        v28 = env;
        if (Class.class == 0) {
            // goto LABEL_214;
        }
        v242 = NativeSupport.raw(a1, 3, Class.class, 0, v726, v238);
        v28 = env;
        if (Object.class == 0) {
            // goto LABEL_214;
        }
        NativeSupport.raw(a1, v242, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_68;
        }
        v103 = env;
        if (Long.TYPE == 0) {
            // label LABEL_259:
            v43 = NativeSupport.raw(a1);
            // goto LABEL_215;
        }
        v248 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v242[1] = v248;
        v242[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_68;
        }
        v252 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_68;
        }
        v28 = env;
        if (Object.class == 0) {
            // goto LABEL_214;
        }
        v254 = NativeSupport.raw(a1, 3, Object.class, 0, v242);
        v254[0] = v748;
        v254[1] = "\u00cf";
        v254[2] = v252;
        if (InternalUtil.class == 0) {
            // goto LABEL_68;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_68;
        }
        v747 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_68;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_68;
        }
        v747 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_68;
        }
        v260 = NewGlobalRef(v747);
        v747 = sub_46EF4360ED20(a1, 96072, v260);
        // label LABEL_107:
        v28 = env;
        if (Object.class == 0) {
            // goto LABEL_214;
        }
        v134 = NativeSupport.raw(a1, 3, Object.class, 0, v120);
        v134[0] = v130;
        if (Long.class == 0) {
            // goto LABEL_68;
        }
        if (Long.class == 0) {
            // goto LABEL_68;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_68;
        }
        v140 = Long.valueOf();
        v134[1] = v140;
        if (NativeSupport.hasException()) {
            // goto LABEL_68;
        }
        v141 = Long.valueOf();
        v134[2] = v141;
        if (NativeSupport.hasException()) {
            // goto LABEL_68;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_68;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_68;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_68;
        }
        v145 = InternalUtil.invokeSpread();
        v41 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_35;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_68;
        }
        if (v26 == 0) {
            // goto LABEL_445;
        }
        if (((int)(NativeSupport.raw(96073, v747))) != 0) {
            // goto LABEL_147;
        }
        if (Object.class == 0) {
            // goto LABEL_317;
        }
        if (lookup == 0) {
            // goto LABEL_317;
        }
        v749 = Object.lookup();
        // goto LABEL_317;
        v149 = env;
        if (Class.class == 0) {
            // goto LABEL_321;
        }
        v150 = NativeSupport.raw(a1, 3, Class.class, 0);
        v149 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_321;
        }
        NativeSupport.raw(a1, v150, 0, MethodHandles.Lookup.class);
        v149 = env;
        if (String.class == 0) {
            // goto LABEL_321;
        }
        NativeSupport.raw(a1, v150, 1, String.class);
        v149 = env;
        if (MethodType.class == 0) {
            // goto LABEL_321;
        }
        NativeSupport.raw(a1, v150, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_317;
        }
        v156 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_317;
        }
        if (BA.class == 0) {
            // goto LABEL_317;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_317;
        }
        v160 = env;
        if (self.findStatic == 0) {
            // goto LABEL_323;
        }
        v721 = NativeSupport.raw(a1, "c");
        v749 = v749.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_317;
        }
        if (CNH.class == 0) {
            // goto LABEL_317;
        }
        v149 = env;
        if (Class.class == 0) {
            // goto LABEL_321;
        }
        v164 = NativeSupport.raw(a1, 2, Class.class, 0, v721, v156);
        if (Long.class == 0) {
            // goto LABEL_317;
        }
        v168 = env;
        v170 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v164[0] = v170;
        v164[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_317;
        }
        v173 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_317;
        }
        v149 = env;
        if (Object.class == 0) {
            // goto LABEL_321;
        }
        v175 = NativeSupport.raw(a1, 3, Object.class, 0, v164);
        v175[0] = v749;
        v175[1] = "X";
        v175[2] = v173;
        if (InternalUtil.class == 0) {
            // goto LABEL_317;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_317;
        }
        v747 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_317;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_317;
        }
        v747 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_317;
        }
        v181 = NewGlobalRef(v747);
        v747 = sub_46EF4360ED20(a1, 96073, v181);
        // label LABEL_147:
        v149 = env;
        if (Object.class == 0) {
            // goto LABEL_321;
        }
        v183 = NativeSupport.raw(a1, 2, Object.class, 0, v134);
        if (Long.class == 0) {
            // goto LABEL_317;
        }
        if (Long.class == 0) {
            // goto LABEL_317;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_317;
        }
        v189 = Long.valueOf();
        v183[0] = v189;
        if (NativeSupport.hasException()) {
            // goto LABEL_317;
        }
        v190 = Long.valueOf();
        v183[1] = v190;
        if (NativeSupport.hasException()) {
            // goto LABEL_317;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_317;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_317;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_317;
        }
        v749 = InternalUtil.invokeSpread();
        v195 = env;
        if (NativeSupport.hasException()) {
            v196 = NativeSupport.raw(a1);
            // goto LABEL_318;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_317;
        }
        if (((int)(NativeSupport.raw(96074, v747))) != 0) {
            // goto LABEL_304;
        }
        if (Object.class == 0) {
            // goto LABEL_317;
        }
        if (lookup == 0) {
            // goto LABEL_317;
        }
        v750 = Object.lookup();
        // goto LABEL_317;
        v149 = env;
        if (Class.class == 0) {
            // goto LABEL_321;
        }
        v332 = NativeSupport.raw(a1, 3, Class.class, 0);
        v149 = env;
        // label LABEL_321:
        v196 = NativeSupport.raw(a1);
        // goto LABEL_318;
        NativeSupport.raw(a1, v332, 2, v335);
        if (methodType == 0) {
            // goto LABEL_317;
        }
        v338 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_317;
        }
        if (BA.class == 0) {
            // goto LABEL_317;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_317;
        }
        v160 = env;
        NativeSupport.raw(a1, "c");
        v750 = v750.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_317;
        }
        if (Boolean.class == 0) {
            // goto LABEL_317;
        }
        v168 = env;
        v753 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v149 = env;
        if (Class.class == 0) {
            // goto LABEL_321;
        }
        v348 = NativeSupport.raw(a1, 4, Class.class, 0);
        v149 = env;
        if (Object.class == 0) {
            // goto LABEL_321;
        }
        NativeSupport.raw(a1, v348, 0, Object.class);
        v348[1] = Object.class;
        v168 = env;
        v355 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v348[2] = v355;
        v348[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_317;
        }
        v358 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_317;
        }
        v149 = env;
        v360 = NativeSupport.raw(a1, 3, Object.class, 0, v348, v338);
        v360[0] = v750;
        v360[1] = "\u00cf";
        v360[2] = v358;
        if (InternalUtil.class == 0) {
            // goto LABEL_317;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_317;
        }
        v747 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_317;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_317;
        }
        v747 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_317;
        }
        v366 = NewGlobalRef(v747);
        v747 = sub_46EF4360ED20(a1, 96074, v366);
        // label LABEL_304:
        v149 = env;
        v369 = NativeSupport.raw(a1, 4, Object.class, 0, v183);
        v369[0] = v145;
        v369[1] = v749;
        if (Long.class == 0) {
            // goto LABEL_317;
        }
        if (Long.class == 0) {
            // goto LABEL_317;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_317;
        }
        v375 = Long.valueOf();
        v369[2] = v375;
        if (NativeSupport.hasException()) {
            // goto LABEL_317;
        }
        v376 = Long.valueOf();
        v369[3] = v376;
        if (NativeSupport.hasException()) {
            // goto LABEL_317;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_317;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_317;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_317;
        }
        v380 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_317;
        }
        if (Boolean.class == 0) {
            // goto LABEL_317;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_317;
        }
        v382 = v380.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_317;
        }
        if (v382 == 0) {
            return false;
        }
        if (((int)(NativeSupport.raw(96078, v747))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_232;
            }
            if (lookup == 0) {
                // goto LABEL_232;
            }
            v748 = Object.lookup();
            // goto LABEL_232;
            v265 = env;
            if (Class.class == 0) {
                // goto LABEL_484;
            }
            v388 = NativeSupport.raw(a1, 3, Class.class, 0);
            v265 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_484;
            }
            NativeSupport.raw(a1, v388, 0, MethodHandles.Lookup.class);
            v265 = env;
            if (String.class == 0) {
                // goto LABEL_484;
            }
            NativeSupport.raw(a1, v388, 1, String.class);
            v265 = env;
            if (MethodType.class == 0) {
                // goto LABEL_484;
            }
            NativeSupport.raw(a1, v388, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_232;
            }
            v394 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_232;
            }
            if (BA.class == 0) {
                // goto LABEL_232;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_232;
            }
            v294 = env;
            if (self.findStatic == 0) {
                // goto LABEL_527;
            }
            v731 = NativeSupport.raw(a1, "c");
            v748 = v748.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_232;
            }
            if (mx.class == 0) {
                // goto LABEL_232;
            }
            v265 = env;
            if (Class.class == 0) {
                // goto LABEL_484;
            }
            v401 = NativeSupport.raw(a1, 2, Class.class, 0, v731, v394);
            if (Long.class == 0) {
                // goto LABEL_232;
            }
            v314 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_528;
            }
            v406 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v401[0] = v406;
            v401[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_232;
            }
            v409 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_232;
            }
            v265 = env;
            if (Object.class == 0) {
                // goto LABEL_484;
            }
            v411 = NativeSupport.raw(a1, 3, Object.class, 0, v401);
            v411[0] = v748;
            v411[1] = "X";
            v411[2] = v409;
            if (InternalUtil.class == 0) {
                // goto LABEL_232;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_232;
            }
            v747 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_232;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_232;
            }
            v747 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_232;
            }
            v417 = NewGlobalRef(v747);
            v747 = sub_46EF4360ED20(a1, 96078, v417);
        }
        v265 = env;
        if (Object.class == 0) {
            // goto LABEL_484;
        }
        v419 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_232;
        }
        if (Long.class == 0) {
            // goto LABEL_232;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_232;
        }
        v425 = Long.valueOf();
        v419[0] = v425;
        if (NativeSupport.hasException()) {
            // goto LABEL_232;
        }
        v426 = Long.valueOf();
        v419[1] = v426;
        if (NativeSupport.hasException()) {
            // goto LABEL_232;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_232;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_232;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_232;
        }
        v748 = InternalUtil.invokeSpread();
        v279 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_228;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_232;
        }
        if (((int)(NativeSupport.raw(96278, v747))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_232;
            }
            if (lookup == 0) {
                // goto LABEL_232;
            }
            v432 = Object.lookup();
            // goto LABEL_232;
            v265 = env;
            if (Class.class == 0) {
                // goto LABEL_484;
            }
            v434 = NativeSupport.raw(a1, 3, Class.class, 0);
            v265 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_484;
            }
            NativeSupport.raw(a1, v434, 0, MethodHandles.Lookup.class);
            v265 = env;
            if (String.class == 0) {
                // goto LABEL_484;
            }
            NativeSupport.raw(a1, v434, 1, String.class);
            v265 = env;
            if (MethodType.class == 0) {
                // goto LABEL_484;
            }
            NativeSupport.raw(a1, v434, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_232;
            }
            v440 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_232;
            }
            // goto LABEL_232;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_232;
            }
            v294 = env;
            if (self.findStatic == 0) {
                // goto LABEL_527;
            }
            v734 = NativeSupport.raw(a1, "c");
            v749 = v432.findStatic();
            // goto LABEL_232;
            v265 = env;
            if (Class.class == 0) {
                // goto LABEL_484;
            }
            v446 = NativeSupport.raw(a1, 3, Class.class, 0, v734, v440);
            v265 = env;
            if (Object.class == 0) {
                // goto LABEL_484;
            }
            NativeSupport.raw(a1, v446, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_232;
            }
            v314 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_528;
            }
            v452 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v446[1] = v452;
            v446[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_232;
            }
            v455 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_232;
            }
            v265 = env;
            if (Object.class == 0) {
                // goto LABEL_484;
            }
            v457 = NativeSupport.raw(a1, 3, Object.class, 0, v446);
            v457[0] = v432;
            v457[1] = "\u00cf";
            v457[2] = v455;
            if (InternalUtil.class == 0) {
                // goto LABEL_232;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_232;
            }
            v747 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_232;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_232;
            }
            v747 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_232;
            }
            v463 = NewGlobalRef(v747);
            v747 = sub_46EF4360ED20(a1, 96278, v463);
        }
        v265 = env;
        if (Object.class == 0) {
            // goto LABEL_484;
        }
        v466 = NativeSupport.raw(a1, 3, Object.class, 0, v419);
        v466[0] = v748;
        if (Long.class == 0) {
            // goto LABEL_232;
        }
        if (Long.class == 0) {
            // goto LABEL_232;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_232;
        }
        v472 = Long.valueOf();
        v466[1] = v472;
        if (NativeSupport.hasException()) {
            // goto LABEL_232;
        }
        v473 = Long.valueOf();
        v466[2] = v473;
        if (NativeSupport.hasException()) {
            // goto LABEL_232;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_232;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_232;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_232;
        }
        v748 = InternalUtil.invokeSpread();
        v279 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_228;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_232;
        }
        if (((int)(NativeSupport.raw(96279, v747))) != 0) {
            // goto LABEL_434;
        }
        if (Object.class == 0) {
            // goto LABEL_232;
        }
        if (lookup == 0) {
            // goto LABEL_232;
        }
        v479 = Object.lookup();
        // goto LABEL_232;
        v265 = env;
        if (Class.class == 0) {
            // goto LABEL_484;
        }
        v481 = NativeSupport.raw(a1, 3, Class.class, 0);
        v265 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_484;
        }
        NativeSupport.raw(a1, v481, 0, MethodHandles.Lookup.class);
        v265 = env;
        if (String.class == 0) {
            // goto LABEL_484;
        }
        NativeSupport.raw(a1, v481, 1, String.class);
        v265 = env;
        if (MethodType.class == 0) {
            // goto LABEL_484;
        }
        NativeSupport.raw(a1, v481, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_232;
        }
        v487 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_232;
        }
        // goto LABEL_232;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_232;
        }
        v294 = env;
        if (self.findStatic == 0) {
            // goto LABEL_527;
        }
        v736 = NativeSupport.raw(a1, "c");
        v749 = v479.findStatic();
        // goto LABEL_232;
        v265 = env;
        if (Class.class == 0) {
            // goto LABEL_484;
        }
        v492 = NativeSupport.raw(a1, 3, Class.class, 0, v736, v487);
        v265 = env;
        if (Object.class == 0) {
            // goto LABEL_484;
        }
        NativeSupport.raw(a1, v492, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_232;
        }
        v314 = env;
        v498 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v492[1] = v498;
        v492[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_232;
        }
        v501 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_232;
        }
        v265 = env;
        if (Object.class == 0) {
            // goto LABEL_484;
        }
        v503 = NativeSupport.raw(a1, 3, Object.class, 0, v492);
        v503[0] = v479;
        v503[1] = "\u00cf";
        v503[2] = v501;
        if (InternalUtil.class == 0) {
            // goto LABEL_232;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_232;
        }
        v747 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_232;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_232;
        }
        v747 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_232;
        }
        v509 = NewGlobalRef(v747);
        v747 = sub_46EF4360ED20(a1, 96279, v509);
        // label LABEL_434:
        v265 = env;
        if (Object.class == 0) {
            // goto LABEL_484;
        }
        v512 = NativeSupport.raw(a1, 3, Object.class, 0, v466);
        v512[0] = v748;
        if (Long.class == 0) {
            // goto LABEL_232;
        }
        if (Long.class == 0) {
            // goto LABEL_232;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_232;
        }
        v518 = Long.valueOf();
        v512[1] = v518;
        if (NativeSupport.hasException()) {
            // goto LABEL_232;
        }
        v519 = Long.valueOf();
        v512[2] = v519;
        if (NativeSupport.hasException()) {
            // goto LABEL_232;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_232;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_232;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_232;
        }
        v329 = InternalUtil.invokeSpread();
        v279 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_228;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_232;
        }
        // label LABEL_445:
        if (((int)(NativeSupport.raw(96281, v747))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_573;
            }
            if (lookup == 0) {
                // goto LABEL_573;
            }
            v525 = Object.lookup();
            // goto LABEL_573;
            v527 = env;
            if (Class.class == 0) {
                // goto LABEL_574;
            }
            v528 = NativeSupport.raw(a1, 3, Class.class, 0);
            v527 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_574;
            }
            NativeSupport.raw(a1, v528, 0, MethodHandles.Lookup.class);
            v527 = env;
            if (String.class == 0) {
                // goto LABEL_574;
            }
            NativeSupport.raw(a1, v528, 1, String.class);
            v527 = env;
            if (MethodType.class == 0) {
                // goto LABEL_574;
            }
            NativeSupport.raw(a1, v528, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_573;
            }
            v534 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_573;
            }
            // goto LABEL_573;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_573;
            }
            v536 = env;
            if (self.findStatic == 0) {
                // goto LABEL_575;
            }
            v737 = NativeSupport.raw(a1, "c");
            v749 = v525.findStatic();
            // goto LABEL_573;
            v527 = env;
            if (Class.class == 0) {
                // goto LABEL_574;
            }
            v540 = NativeSupport.raw(a1, 2, Class.class, 0, v737, v534);
            if (Long.class == 0) {
                // goto LABEL_573;
            }
            v544 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_576;
            }
            v546 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v540[0] = v546;
            v540[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_573;
            }
            v549 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_573;
            }
            v527 = env;
            if (Object.class == 0) {
                // goto LABEL_574;
            }
            v551 = NativeSupport.raw(a1, 3, Object.class, 0, v540);
            v551[0] = v525;
            v551[1] = "X";
            v551[2] = v549;
            if (InternalUtil.class == 0) {
                // goto LABEL_573;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_573;
            }
            v747 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_573;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_573;
            }
            v747 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_573;
            }
            v557 = NewGlobalRef(v747);
            v747 = sub_46EF4360ED20(a1, 96281, v557);
        }
        v527 = env;
        if (Object.class == 0) {
            // goto LABEL_574;
        }
        v559 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_573;
        }
        if (Long.class == 0) {
            // goto LABEL_573;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_573;
        }
        v565 = Long.valueOf();
        v559[0] = v565;
        if (NativeSupport.hasException()) {
            // goto LABEL_573;
        }
        v566 = Long.valueOf();
        v559[1] = v566;
        if (NativeSupport.hasException()) {
            // goto LABEL_573;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_573;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_573;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_573;
        }
        v749 = InternalUtil.invokeSpread();
        v571 = env;
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_573;
        }
        if (((int)(NativeSupport.raw(96282, v747))) != 0) {
            // goto LABEL_560;
        }
        if (Object.class == 0) {
            // goto LABEL_573;
        }
        if (lookup == 0) {
            // goto LABEL_573;
        }
        v622 = Object.lookup();
        // goto LABEL_573;
        v527 = env;
        if (Class.class == 0) {
            // goto LABEL_574;
        }
        v624 = NativeSupport.raw(a1, 3, Class.class, 0);
        v527 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_574;
        }
        NativeSupport.raw(a1, v624, 0, MethodHandles.Lookup.class);
        v527 = env;
        if (String.class == 0) {
            // goto LABEL_574;
        }
        NativeSupport.raw(a1, v624, 1, String.class);
        v527 = env;
        if (MethodType.class == 0) {
            // goto LABEL_574;
        }
        NativeSupport.raw(a1, v624, 2, MethodType.class);
        // label LABEL_573:
        v572 = NativeSupport.exceptionOccurred();
        // goto LABEL_577;
        v536 = env;
        NativeSupport.raw(a1, "c");
        v750 = v622.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_573;
        }
        if (Boolean.class == 0) {
            // goto LABEL_573;
        }
        v544 = env;
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v527 = env;
        if (Class.class == 0) {
            // goto LABEL_574;
        }
        v638 = NativeSupport.raw(a1, 4, Class.class, 0);
        v527 = env;
        if (Object.class == 0) {
            // goto LABEL_574;
        }
        NativeSupport.raw(a1, v638, 0, Object.class);
        v638[1] = Object.class;
        if (Long.class == 0) {
            // goto LABEL_573;
        }
        v544 = env;
        v645 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v638[2] = v645;
        v638[3] = Long.TYPE;
        v648 = MethodType.class.method();
        v527 = env;
        if (Object.class == 0) {
            // goto LABEL_574;
        }
        v650 = NativeSupport.raw(a1, 3, Object.class, 0, v638, v630);
        v650[0] = v622;
        v650[1] = "\u00cf";
        v650[2] = v648;
        v747 = InternalUtil.invokeMethodHandle();
        v747 = InternalUtil.spreadOf();
        v656 = NewGlobalRef(v747);
        v747 = sub_46EF4360ED20(a1, 96282, v656);
        // label LABEL_560:
        v527 = env;
        v659 = NativeSupport.raw(a1, 4, Object.class, 0, v559);
        v659[0] = v329;
        v659[1] = v749;
        v665 = Long.valueOf();
        v659[2] = v665;
        v666 = Long.valueOf();
        v659[3] = v666;
        v670 = InternalUtil.invokeSpread();
        v670.booleanValue();
        return false;
        // goto LABEL_573;
        // label LABEL_574:
        v572 = NativeSupport.raw(a1);
        // goto LABEL_577;
        // goto LABEL_573;
        // label LABEL_576:
        v572 = NativeSupport.raw(a1);
        // goto LABEL_577;
        // label LABEL_575:
        v572 = NativeSupport.raw(a1);
        // goto LABEL_577;
        // label LABEL_528:
        v281 = NativeSupport.raw(a1);
        // label LABEL_485:
        v263 = env;
        if ((NativeSupport.raw(a1, v281, Pl.class)) != 0) {
            // goto LABEL_487;
        }
        // label LABEL_623:
        Throw(v281);
        // label LABEL_622:
        NativeSupport.raw(a1);
        // goto LABEL_623;
        // goto LABEL_321;
        // goto LABEL_321;
        // goto LABEL_324;
        // label LABEL_317:
        v196 = NativeSupport.exceptionOccurred();
        // goto LABEL_318;
        // goto LABEL_324;
        // label LABEL_323:
        v196 = NativeSupport.raw(a1);
        // goto LABEL_318;
        // label LABEL_324:
        v196 = NativeSupport.raw(a1);
        // label LABEL_318:
        v384 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_623;
        }
        if ((NativeSupport.raw(a1, v196, Pl.class)) != 0) {
            // goto LABEL_217;
        }
        v325 = env;
        // label LABEL_270:
        if ((NativeSupport.raw(a1, v196, Pl.class)) == 0) {
            // goto LABEL_623;
        }
        // label LABEL_487:
        if (((int)(NativeSupport.raw(96280, v747))) == 0) {
            v587 = Object.lookup();
            return false;
            v589 = new Class[3];
            v589[0] = MethodHandles.Lookup.class;
            v589[1] = String.class;
            v589[2] = MethodType.class;
            v596 = MethodType.methodType();
            return false;
            v587.findStatic();
            return false;
            v601 = new Class[3];
            v604 = env;
            NativeSupport.raw(a1, v601, 0, Object.class);
            v601[1] = Long.TYPE;
            v601[2] = Long.TYPE;
            v612 = MethodType.methodType();
            v614 = new Object[3];
            v614[0] = v587;
            v614[1] = "\u00df";
            v614[2] = v612;
            v747 = InternalUtil.invokeMethodHandle();
            v747 = InternalUtil.spreadOf();
            v620 = NewGlobalRef(v747);
            v747 = sub_46EF4360ED20(a1, 96280, v620);
        }
        v575 = new Object[3];
        v575[0] = v196;
        v581 = Long.valueOf();
        v575[1] = v581;
        v582 = Long.valueOf();
        v575[2] = v582;
        v315 = InternalUtil.invokeSpread();
        if (v315 != 0) {
            // goto LABEL_498;
        }
        // goto LABEL_618;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef361d7720  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef361d7730  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x2F95;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (BA.d == 0) {
            // goto LABEL_206;
        }
        v158 = BA.d.get(v9);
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
        if (BA.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= BA.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(BA.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(BA.b, v40, 2);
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
        if (BA.e == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = BA.e.get(v158);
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
            if (((int)(NativeSupport.raw(96087, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 96087, v119);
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
            if (((int)(NativeSupport.raw(96088, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 96088, v125);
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
                        if (((int)(NativeSupport.raw(96090, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x410042002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 96090, v155);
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
            if (BA.class == 0) {
                // goto LABEL_185;
            }
            if (BA.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (BA.e == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, BA.class, BA.e);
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
        if (BA.d == 0) {
            // goto LABEL_206;
        }
        v158 = BA.d.putIfAbsent(v9);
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

    // native EA: 0x46ef361d9a10  ((IJIIJ)I)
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

    // native EA: 0x46ef361d9b10  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = BA.a(v73);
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

    // native EA: 0x46ef361da710  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (BA.class == 0) {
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
        if (((int)(NativeSupport.raw(96093, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 96093, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(96094, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 96094, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(96095, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 96095, v86);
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

    // native EA: 0x46ef361db980  ((JJ)I)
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
        if (BA.class == 0) {
            // goto LABEL_138;
        }
        if (BA.k == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (BA.k == 0) {
            // goto LABEL_135;
        }
        if (v6 >= BA.k.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (BA.k[0] != 0) {
            // goto LABEL_7;
        }
        if (BA.class == 0) {
            // goto LABEL_138;
        }
        if (BA.j == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (BA.j == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= BA.j.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((BA.j[0] != 0) && ((BA.j[0] instanceof String) != 0)) {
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
                    v62 = ((-52) + ((v5 >> 35) & 0x7F)) + ((((-52) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = BA.j[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (BA.j[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = BA.j[0].toCharArray();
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
                        if (BA.class == 0) {
                            break;
                        }
                        if (BA.k == 0) {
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
                        if (BA.k == 0) {
                            // goto LABEL_135;
                        }
                        BA.k[(int)v6] = v50;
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

    // native EA: 0x46ef361dc840  (()V)
    // lift confidence: low
    private static void b() {
            long v41;
            long v43;
            long v45;
            long v47;
            long v49;
            long v51;
            long v52;
            long v54;
            long v55;
            long v57;
            long v58;
            long v60;
            long v61;
            long v63;
            long v64;
            long v66;
            long v67;
            long v69;
            long v70;
            long v72;
            long v73;
            long v75;
            long v76;
            long v78;
            long v79;
            long v81;
            long v82;
            long v84;
            long v85;
            long v87;
            long v88;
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
            long v204;
            long v206;
            long v208;
            long v210;
            long v212;
            long v214;
            long v216;
            long v218;
            long v220;
            long v222;
            long v224;
            long v226;
            long v228;
            long v230;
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
            long v242;
            long v243;
            long v244;
            long v245;
            long v246;
            long v247;
            long v248;
            long v249;
            long v250;
            long v251;
            long v252;
            long v253;
            long v254;
            long v255;
            long v256;
            long v257;
            long v258;
            long v259;
            long v260;
            long v261;
            long v262;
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
            Object[] v357 = new Object[2];
            Object[] v359 = new Object[3];
            Object[] v361 = new Object[4];
            Object[] v363 = new Object[4];
            Object[] v365 = new Object[5];
            Object[] v368 = new Object[5];
            Object[] v371 = new Object[5];
            Object[] v374 = new Object[5];
            Object[] v377 = new Object[5];
            Object[] v380 = new Object[5];
            Object[] v383 = new Object[5];
            Object[] v386 = new Object[5];
            Object[] v388 = new Object[5];
            Object[] v390 = new Object[8];
            Object[] v393 = new Object[8];
            Object[] v396 = new Object[4];
            Object[] v397 = new Object[7];
            Object[] v399 = new Object[8];
            Object[] v401 = new Object[7];
            Object[] v403 = new Object[6];
            Object[] v404 = new Object[6];
            Object[] v405 = new Object[6];
            Object[] v406 = new Object[6];
            Object[] v407 = new Object[6];
            Object[] v408 = new Object[6];
            Object[] v409 = new Object[6];
            Object[] v410 = new Object[6];
            Object[] v411 = new Object[6];
            Object[] v412 = new Object[6];
            Object[] v413 = new Object[6];
            Object[] v414 = new Object[11];

        if (((int)(NativeSupport.raw(96098, v282))) != 0) {
            if (BA.j != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&0xA00340000003C);
            v282 = v45.intern();
            v47 = NewGlobalRef(v282);
            v282 = sub_46EF4360ED20(env, 96098, v47);
            if (BA.j != 0) {
                // label LABEL_7:
                BA.j[0] = v282;
                BA.j[1] = Integer.TYPE;
                if (((int)(NativeSupport.raw(96099, v281))) != 0) {
                    if (BA.k != 0) {
                        // goto LABEL_17;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v49 = NativeSupport.newString(stack);
                    v281 = v49.intern();
                    v51 = NewGlobalRef(v281);
                    v281 = sub_46EF4360ED20(env, 96099, v51);
                    if (BA.k != 0) {
                        // label LABEL_17:
                        BA.k[1] = v281;
                        if (((int)(NativeSupport.raw(96100, v280))) != 0) {
                        } else {
                            __rdtsc();
                            v52 = NativeSupport.newString(&0x7D00760014000F);
                            v280 = v52.intern();
                            v54 = NewGlobalRef(v280);
                            v280 = sub_46EF4360ED20(env, 96100, v54);
                        }
                        BA.j[2] = v280;
                        if (((int)(NativeSupport.raw(96101, v279))) != 0) {
                        } else {
                            __rdtsc();
                            v55 = NativeSupport.newString(&0x17006900290055);
                            v279 = v55.intern();
                            v57 = NewGlobalRef(v279);
                            v279 = sub_46EF4360ED20(env, 96101, v57);
                        }
                        BA.j[3] = v279;
                        if (((int)(NativeSupport.raw(96102, v278))) != 0) {
                        } else {
                            __rdtsc();
                            v58 = NativeSupport.newString(&0x13000A00030071);
                            v278 = v58.intern();
                            v60 = NewGlobalRef(v278);
                            v278 = sub_46EF4360ED20(env, 96102, v60);
                        }
                        BA.j[4] = v278;
                        if (((int)(NativeSupport.raw(96103, v277))) != 0) {
                        } else {
                            __rdtsc();
                            v61 = NativeSupport.newString(&0x47001200280059);
                            v277 = v61.intern();
                            v63 = NewGlobalRef(v277);
                            v277 = sub_46EF4360ED20(env, 96103, v63);
                        }
                        BA.j[5] = v277;
                        if (((int)(NativeSupport.raw(96104, v276))) != 0) {
                        } else {
                            __rdtsc();
                            v64 = NativeSupport.newString(&0x4E002A003D007A);
                            v276 = v64.intern();
                            v66 = NewGlobalRef(v276);
                            v276 = sub_46EF4360ED20(env, 96104, v66);
                        }
                        BA.j[6] = v276;
                        if (((int)(NativeSupport.raw(96105, v275))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v67 = NativeSupport.newString(&0x21005700600038);
                            v275 = v67.intern();
                            v69 = NewGlobalRef(v275);
                            v275 = sub_46EF4360ED20(env, 96105, v69);
                        }
                        BA.j[7] = v275;
                        if (((int)(NativeSupport.raw(96106, v274))) != 0) {
                        } else {
                            __rdtsc();
                            v70 = NativeSupport.newString(&0x6C0030006A0041);
                            v274 = v70.intern();
                            v72 = NewGlobalRef(v274);
                            v274 = sub_46EF4360ED20(env, 96106, v72);
                        }
                        BA.j[8] = v274;
                        if (((int)(NativeSupport.raw(96107, v273))) != 0) {
                        } else {
                            __rdtsc();
                            v73 = NativeSupport.newString(&0x5700350053001C);
                            v273 = v73.intern();
                            v75 = NewGlobalRef(v273);
                            v273 = sub_46EF4360ED20(env, 96107, v75);
                        }
                        BA.j[9] = v273;
                        BA.j[10] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(96108, v272))) != 0) {
                            if (BA.k != 0) {
                                // label LABEL_51:
                                BA.k[10] = v272;
                                if (((int)(NativeSupport.raw(96109, v271))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v79 = NativeSupport.newString(&0x39004400550004);
                                    v271 = v79.intern();
                                    v81 = NewGlobalRef(v271);
                                    v271 = sub_46EF4360ED20(env, 96109, v81);
                                }
                                BA.j[11] = v271;
                                if (((int)(NativeSupport.raw(96110, v270))) != 0) {
                                } else {
                                    __rdtsc();
                                    v82 = NativeSupport.newString(&0x670047004C0044);
                                    v270 = v82.intern();
                                    v84 = NewGlobalRef(v270);
                                    v270 = sub_46EF4360ED20(env, 96110, v84);
                                }
                                BA.j[12] = v270;
                                if (((int)(NativeSupport.raw(96111, v269))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v85 = NativeSupport.newString(stack);
                                    v269 = v85.intern();
                                    v87 = NewGlobalRef(v269);
                                    v269 = sub_46EF4360ED20(env, 96111, v87);
                                }
                                BA.j[13] = v269;
                                BA.j[14] = Void.TYPE;
                                if (((int)(NativeSupport.raw(96112, v268))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v41 = NativeSupport.newString(stack);
                                    v268 = v41.intern();
                                    v43 = NewGlobalRef(v268);
                                    v268 = sub_46EF4360ED20(env, 96112, v43);
                                }
                                if (BA.k != 0) {
                                    BA.k[14] = v268;
                                    if (((int)(NativeSupport.raw(96113, v267))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v88 = NativeSupport.newString(&0xF003500600071);
                                        v267 = v88.intern();
                                        v90 = NewGlobalRef(v267);
                                        v267 = sub_46EF4360ED20(env, 96113, v90);
                                    }
                                    BA.j[15] = v267;
                                    if (((int)(NativeSupport.raw(96115, v266))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v92 = NativeSupport.newString(&0x50064004E0059);
                                        v266 = v92.intern();
                                        v94 = NewGlobalRef(v266);
                                        v266 = sub_46EF4360ED20(env, 96115, v94);
                                    }
                                    BA.j[16] = v266;
                                    if (((int)(NativeSupport.raw(96116, v265))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v96 = NativeSupport.newString(&0x53003400180049);
                                        v265 = v96.intern();
                                        v98 = NewGlobalRef(v265);
                                        v265 = sub_46EF4360ED20(env, 96116, v98);
                                    }
                                    BA.j[17] = v265;
                                    if (((int)(NativeSupport.raw(96117, v264))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v100 = NativeSupport.newString(&0x22007300780059);
                                        v264 = v100.intern();
                                        v102 = NewGlobalRef(v264);
                                        v264 = sub_46EF4360ED20(env, 96117, v102);
                                    }
                                    BA.j[18] = v264;
                                    if (((int)(NativeSupport.raw(96118, v263))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v104 = NativeSupport.newString(&0x2C000A001C0014);
                                        v263 = v104.intern();
                                        v106 = NewGlobalRef(v263);
                                        v263 = sub_46EF4360ED20(env, 96118, v106);
                                    }
                                    BA.j[19] = v263;
                                    if (((int)(NativeSupport.raw(96119, v262))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v108 = NativeSupport.newString(&0x57001600420072);
                                        v262 = v108.intern();
                                        v110 = NewGlobalRef(v262);
                                        v262 = sub_46EF4360ED20(env, 96119, v110);
                                    }
                                    BA.j[20] = v262;
                                    if (((int)(NativeSupport.raw(96120, v261))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v112 = NativeSupport.newString(&0x47007D005B0055);
                                        v261 = v112.intern();
                                        v114 = NewGlobalRef(v261);
                                        v261 = sub_46EF4360ED20(env, 96120, v114);
                                    }
                                    BA.j[21] = v261;
                                    if (((int)(NativeSupport.raw(96121, v260))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        v116 = NativeSupport.newString(&0x15000600020025);
                                        v260 = v116.intern();
                                        v118 = NewGlobalRef(v260);
                                        v260 = sub_46EF4360ED20(env, 96121, v118);
                                    }
                                    BA.j[22] = v260;
                                    if (((int)(NativeSupport.raw(96122, v259))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v120 = NativeSupport.newString(&0x4F0068004D007C);
                                        v259 = v120.intern();
                                        v122 = NewGlobalRef(v259);
                                        v259 = sub_46EF4360ED20(env, 96122, v122);
                                    }
                                    BA.j[23] = v259;
                                    if (((int)(NativeSupport.raw(96123, v258))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v124 = NativeSupport.newString(stack);
                                        v258 = v124.intern();
                                        v126 = NewGlobalRef(v258);
                                        v258 = sub_46EF4360ED20(env, 96123, v126);
                                    }
                                    BA.j[24] = v258;
                                    if (((int)(NativeSupport.raw(96124, v257))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v128 = NativeSupport.newString(stack);
                                        v257 = v128.intern();
                                        v130 = NewGlobalRef(v257);
                                        v257 = sub_46EF4360ED20(env, 96124, v130);
                                    }
                                    BA.j[25] = v257;
                                    if (((int)(NativeSupport.raw(96126, v256))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v132 = NativeSupport.newString(stack);
                                        v256 = v132.intern();
                                        v134 = NewGlobalRef(v256);
                                        v256 = sub_46EF4360ED20(env, 96126, v134);
                                    }
                                    BA.j[26] = v256;
                                    if (((int)(NativeSupport.raw(96127, v255))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v136 = NativeSupport.newString(stack);
                                        v255 = v136.intern();
                                        v138 = NewGlobalRef(v255);
                                        v255 = sub_46EF4360ED20(env, 96127, v138);
                                    }
                                    BA.j[27] = v255;
                                    if (((int)(NativeSupport.raw(96128, v254))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v140 = NativeSupport.newString(stack);
                                        v254 = v140.intern();
                                        v142 = NewGlobalRef(v254);
                                        v254 = sub_46EF4360ED20(env, 96128, v142);
                                    }
                                    BA.j[28] = v254;
                                    if (((int)(NativeSupport.raw(96129, v253))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v144 = NativeSupport.newString(stack);
                                        v253 = v144.intern();
                                        v146 = NewGlobalRef(v253);
                                        v253 = sub_46EF4360ED20(env, 96129, v146);
                                    }
                                    BA.j[29] = v253;
                                    if (((int)(NativeSupport.raw(96131, v252))) != 0) {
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
                                        v148 = NativeSupport.newString(stack);
                                        v252 = v148.intern();
                                        v150 = NewGlobalRef(v252);
                                        v252 = sub_46EF4360ED20(env, 96131, v150);
                                    }
                                    BA.j[30] = v252;
                                    if (((int)(NativeSupport.raw(96133, v251))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v152 = NativeSupport.newString(stack);
                                        v251 = v152.intern();
                                        v154 = NewGlobalRef(v251);
                                        v251 = sub_46EF4360ED20(env, 96133, v154);
                                    }
                                    BA.j[31] = v251;
                                    if (((int)(NativeSupport.raw(96134, v250))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v156 = NativeSupport.newString(stack);
                                        v250 = v156.intern();
                                        v158 = NewGlobalRef(v250);
                                        v250 = sub_46EF4360ED20(env, 96134, v158);
                                    }
                                    BA.j[32] = v250;
                                    if (((int)(NativeSupport.raw(96135, v249))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v160 = NativeSupport.newString(stack);
                                        v249 = v160.intern();
                                        v162 = NewGlobalRef(v249);
                                        v249 = sub_46EF4360ED20(env, 96135, v162);
                                    }
                                    BA.j[33] = v249;
                                    if (((int)(NativeSupport.raw(96136, v248))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v164 = NativeSupport.newString(stack);
                                        v248 = v164.intern();
                                        v166 = NewGlobalRef(v248);
                                        v248 = sub_46EF4360ED20(env, 96136, v166);
                                    }
                                    BA.j[34] = v248;
                                    if (((int)(NativeSupport.raw(96137, v247))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v168 = NativeSupport.newString(stack);
                                        v247 = v168.intern();
                                        v170 = NewGlobalRef(v247);
                                        v247 = sub_46EF4360ED20(env, 96137, v170);
                                    }
                                    BA.j[35] = v247;
                                    if (((int)(NativeSupport.raw(96138, v246))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v172 = NativeSupport.newString(stack);
                                        v246 = v172.intern();
                                        v174 = NewGlobalRef(v246);
                                        v246 = sub_46EF4360ED20(env, 96138, v174);
                                    }
                                    BA.j[36] = v246;
                                    if (((int)(NativeSupport.raw(96139, v245))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v176 = NativeSupport.newString(stack);
                                        v245 = v176.intern();
                                        v178 = NewGlobalRef(v245);
                                        v245 = sub_46EF4360ED20(env, 96139, v178);
                                    }
                                    BA.j[37] = v245;
                                    if (((int)(NativeSupport.raw(96140, v244))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v180 = NativeSupport.newString(stack);
                                        v244 = v180.intern();
                                        v182 = NewGlobalRef(v244);
                                        v244 = sub_46EF4360ED20(env, 96140, v182);
                                    }
                                    BA.j[38] = v244;
                                    if (((int)(NativeSupport.raw(96141, v243))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v184 = NativeSupport.newString(stack);
                                        v243 = v184.intern();
                                        v186 = NewGlobalRef(v243);
                                        v243 = sub_46EF4360ED20(env, 96141, v186);
                                    }
                                    BA.j[39] = v243;
                                    if (((int)(NativeSupport.raw(96142, v242))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v188 = NativeSupport.newString(stack);
                                        v242 = v188.intern();
                                        v190 = NewGlobalRef(v242);
                                        v242 = sub_46EF4360ED20(env, 96142, v190);
                                    }
                                    BA.j[40] = v242;
                                    if (((int)(NativeSupport.raw(96143, v241))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v192 = NativeSupport.newString(stack);
                                        v241 = v192.intern();
                                        v194 = NewGlobalRef(v241);
                                        v241 = sub_46EF4360ED20(env, 96143, v194);
                                    }
                                    BA.j[41] = v241;
                                    if (((int)(NativeSupport.raw(96144, v240))) != 0) {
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
                                        v196 = NativeSupport.newString(stack);
                                        v240 = v196.intern();
                                        v198 = NewGlobalRef(v240);
                                        v240 = sub_46EF4360ED20(env, 96144, v198);
                                    }
                                    BA.j[42] = v240;
                                    if (((int)(NativeSupport.raw(96145, v239))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v200 = NativeSupport.newString(stack);
                                        v239 = v200.intern();
                                        v202 = NewGlobalRef(v239);
                                        v239 = sub_46EF4360ED20(env, 96145, v202);
                                    }
                                    BA.j[43] = v239;
                                    if (((int)(NativeSupport.raw(96147, v238))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v204 = NativeSupport.newString(stack);
                                        v238 = v204.intern();
                                        v206 = NewGlobalRef(v238);
                                        v238 = sub_46EF4360ED20(env, 96147, v206);
                                    }
                                    BA.j[44] = v238;
                                    if (((int)(NativeSupport.raw(96148, v237))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v208 = NativeSupport.newString(stack);
                                        v237 = v208.intern();
                                        v210 = NewGlobalRef(v237);
                                        v237 = sub_46EF4360ED20(env, 96148, v210);
                                    }
                                    BA.j[45] = v237;
                                    if (((int)(NativeSupport.raw(96149, v236))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v212 = NativeSupport.newString(stack);
                                        v236 = v212.intern();
                                        v214 = NewGlobalRef(v236);
                                        v236 = sub_46EF4360ED20(env, 96149, v214);
                                    }
                                    BA.j[46] = v236;
                                    if (((int)(NativeSupport.raw(96150, v235))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v216 = NativeSupport.newString(stack);
                                        v235 = v216.intern();
                                        v218 = NewGlobalRef(v235);
                                        v235 = sub_46EF4360ED20(env, 96150, v218);
                                    }
                                    BA.j[47] = v235;
                                    if (((int)(NativeSupport.raw(96151, v234))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v220 = NativeSupport.newString(stack);
                                        v234 = v220.intern();
                                        v222 = NewGlobalRef(v234);
                                        v234 = sub_46EF4360ED20(env, 96151, v222);
                                    }
                                    BA.j[48] = v234;
                                    if (((int)(NativeSupport.raw(96152, v233))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v224 = NativeSupport.newString(stack);
                                        v233 = v224.intern();
                                        v226 = NewGlobalRef(v233);
                                        v233 = sub_46EF4360ED20(env, 96152, v226);
                                    }
                                    BA.j[49] = v233;
                                    if (((int)(NativeSupport.raw(96153, v232))) != 0) {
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
                                        v228 = NativeSupport.newString(stack);
                                        v232 = v228.intern();
                                        v230 = NewGlobalRef(v232);
                                        v232 = sub_46EF4360ED20(env, 96153, v230);
                                    }
                                    BA.j[50] = v232;
                                    return;
                                }
                                // label LABEL_140:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v76 = NativeSupport.newString(stack);
                            v272 = v76.intern();
                            v78 = NewGlobalRef(v272);
                            v272 = sub_46EF4360ED20(env, 96108, v78);
                            if (BA.k != 0) {
                                // goto LABEL_51;
                            }
                        }
                        // goto LABEL_140;
                    }
                }
                // goto LABEL_140;
            }
        }
        // goto LABEL_140;
    }

    // native EA: 0x46ef361e1a00  ((JJ)Ljava/lang/Class;)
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

        v53 = BA.e(arg0);
        v54 = v53;
        if (BA.j == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= BA.j.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((BA.j[0] == 0) || (v15 = BA.j[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((BA.j[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (BA.class == 0) {
            // goto LABEL_41;
        }
        if (BA.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (BA.k == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, BA.class, BA.k);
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
        if (BA.class == 0) {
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
        if (BA.class == 0) {
            // goto LABEL_41;
        }
        if (BA.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, BA.class, BA.j);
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

    // native EA: 0x46ef361e21e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef361e2660  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field d(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (BA.class == 0) {
            // goto LABEL_4;
        }
        if (BA.c == 0) {
            // goto LABEL_4;
        }
        v30 = BA.c(arg0);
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
                if (BA.class == 0) {
                    // goto LABEL_4;
                }
                if (BA.d == 0) {
                    // goto LABEL_4;
                }
                v30 = BA.d(v30);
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

    // native EA: 0x46ef361e2a40  ((JJ)Ljava/lang/reflect/Field;)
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

        if (BA.class == 0) {
            // goto LABEL_4;
        }
        if (BA.e == 0) {
            // goto LABEL_4;
        }
        v150 = BA.e(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (BA.j == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (BA.j == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= BA.j.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (BA.j[0] != 0) {
            v16 = BA.j[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (BA.k == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (BA.k == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < BA.k.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (BA.k[0] != 0) {
                        v150 = BA.k[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (BA.k[0] != 0) {
                            v150 = BA.k[0].substring(v151);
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
                            if (BA.class == 0) {
                                // goto LABEL_4;
                            }
                            if (BA.f == 0) {
                                // goto LABEL_4;
                            }
                            v150 = BA.f(v150);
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
                            if (BA.k[0] != 0) {
                                v150 = BA.k[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (BA.k[0] != 0) {
                                    v150 = BA.k[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (BA.k[0] != 0) {
                                        v150 = BA.k[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = BA.f(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (BA.c == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = BA.c(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (BA.j == 0) {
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
                                                if (BA.j == 0) {
                                                    // goto LABEL_182;
                                                }
                                                BA.j[(int)v151] = v124;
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
                                                        if (BA.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (BA.d == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = BA.d(v150);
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
                                            if (BA.k[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = BA.k[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(96156, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 96156, v94);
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
                                                if (((int)(NativeSupport.raw(96157, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 96157, v148);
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
                                            if (BA.k[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = BA.k[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = BA.k[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (BA.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (BA.f == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = BA.f(&0x63417E18AFA6B);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = BA.k[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (BA.class == 0) {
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
        v108 = BA.j[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (BA.j[0] == 0) {
            // goto LABEL_182;
        }
        v150 = BA.j[0].getKey();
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

    // native EA: 0x46ef361e4a20  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef361e51a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method d(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (BA.class == 0) {
            // goto LABEL_4;
        }
        if (BA.c == 0) {
            // goto LABEL_4;
        }
        v37 = BA.c(arg0);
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
                if (BA.class == 0) {
                    // goto LABEL_4;
                }
                if (BA.d == 0) {
                    // goto LABEL_4;
                }
                v37 = BA.d(v37);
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

    // native EA: 0x46ef361e5600  ((JJ)Ljava/lang/reflect/Method;)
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

        if (BA.class == 0) {
            // goto LABEL_4;
        }
        if (BA.e == 0) {
            // goto LABEL_4;
        }
        v315 = BA.e(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (BA.j == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (BA.j == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= BA.j.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((BA.j[0] == 0) || (v16 = BA.j[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = BA.j[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (BA.j[0] != 0) {
                v315 = BA.j[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.k == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.k == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.k.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.k[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.k[0].substring(v316);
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
        if (BA.class == 0) {
            // goto LABEL_4;
        }
        if (BA.f == 0) {
            // goto LABEL_4;
        }
        v315 = BA.f(v315);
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
        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.k[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.k[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.k[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.k[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.k[0].substring(v316);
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
                if (BA.class == 0) {
                    // goto LABEL_4;
                }
                if (BA.f == 0) {
                    // goto LABEL_4;
                }
                v315 = BA.f(v315);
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
        if (BA.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (BA.c == 0) {
                // goto LABEL_4;
            }
            v315 = BA.c(&AbstractMap.SimpleImmutableEntry.k[0]);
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
            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.k[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(96159, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 96159, v105);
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
            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.k[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = BA.f(&0x63417E18AFA6B);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.k[0].getInterfaces();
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
                            if (BA.class == 0) {
                                // goto LABEL_4;
                            }
                            if (BA.d == 0) {
                                // goto LABEL_4;
                            }
                            v315 = BA.d(v315);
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
                        if (BA.j == 0) {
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
                        if (BA.j == 0) {
                            // goto LABEL_289;
                        }
                        BA.j[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(96161, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 96161, v172);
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
                        if (((int)(NativeSupport.raw(96162, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 96162, v197);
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
                        if (BA.j[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = BA.j[0].getName();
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
                        if (BA.j[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = BA.j[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.k[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.k[0][0];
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
                                if (((int)(NativeSupport.raw(96163, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 96163, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.k[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.k[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.k[0].toString();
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
                        if (BA.class == 0) {
                            // goto LABEL_4;
                        }
                        if (BA.f == 0) {
                            // goto LABEL_4;
                        }
                        v315 = BA.f(&0x63417E18AFA6B);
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
            if (BA.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.j == 0) {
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
        if (Class.j == 0) {
            // goto LABEL_289;
        }
        Class.j[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef361e8b20  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
    // lift confidence: low
    private static MethodHandle b(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, long arg4, long arg5) {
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
        if ((((int)(v139 - 88)) > 0x21) || (, !(_bittest64(&0x204000001, (int)(v139 - 88))))) {
            if (((int)v139) != 232) {
                if (BA.class == 0) {
                    // goto LABEL_19;
                }
                if (BA.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (BA.h == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, BA.class, BA.h, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (BA.j == 0) {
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
                v139 = NativeSupport.raw(a1, BA.class, BA.j);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (BA.e == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, BA.class, BA.e, arg4);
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
                                    if (v139 == 223) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 207) {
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
        if (BA.class == 0) {
            // goto LABEL_19;
        }
        if (BA.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, BA.class, BA.g, arg4);
        v20 = env;
        if (BA.j == 0) {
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
        v139 = NativeSupport.raw(a1, BA.class, BA.j);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (BA.e == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, BA.class, BA.e, arg4);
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
                            case 'X':
                                // [stmt char_literal] 'X'
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 'y':
                                // [stmt char_literal] 'y'
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 'r':
                                // [stmt char_literal] 'r'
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
        if (((int)(NativeSupport.raw(96166, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 96166, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(96167, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 96167, v111);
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
        if (((int)(NativeSupport.raw(96168, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 96168, v114);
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

    // native EA: 0x46ef361ea930  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = BA.b(arg0);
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

    // native EA: 0x46ef361eafb0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (BA.class == 0) {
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
        if (BA.class == 0) {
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
        if (((int)(NativeSupport.raw(96170, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 96170, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(96172, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 96172, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(96173, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 96173, v79);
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
            super.<init>(v86, BA.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef361ec160  (()V)
    // lift confidence: low
    private static void _2e0031d5470b55c93499ace12eee9121() {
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
            int v59;
            long v66;
            long v71;
            long v73;
            long v74;
            long v76;
            long v83;
            long v84;
            long v86;
            long v90;
            long v92;
            long v94;
            long v96;
            long v98;
            long v100;
            long v102;
            long v104;
            long v106;
            int v107;
            int v114;
            int v119;
            int v121;
            int v123;
            long v125;
            int v126;
            long v128;
            int v129;
            long v131;
            int v132;
            long v134;
            int v135;
            int v137;
            int v141;
            long v142;
            int v143;
            long v144;
            int v145;
            long v146;
            int v147;
            long v148;
            int v149;
            long v150;
            int v151;
            long v152;
            int v153;
            long v154;
            int v155;
            long v156;
            int v157;
            long v164;
            long v169;
            long v171;
            long v175;
            long v176;
            long v178;
            long v181;
            long v183;
            long v185;
            long v187;
            long v189;
            long v191;
            long v193;
            long v195;
            int v198;
            long v207;
            long v214;
            long v215;
            long v216;
            long v217;
            long v231;
            long v232;
            long v233;
            long v235;
            long v236;
            long v237;
            long v238;
            long v239;
            long v240;
            int v269;
            Object[] v270 = new Object[2];
            Object[] v272 = new Object[2];
            Object[] v274 = new Object[4];
            Object[] v276 = new Object[4];
            Object[] v277 = new Object[19];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v214 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v214 == 0) {
            // goto LABEL_235;
        }
        v214 = v214.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Vz == 0) {
            // goto LABEL_4;
        }
        v214 = odd.Vz(v214);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (BA.class == 0) {
            // goto LABEL_4;
        }
        if (BA.a == 0) {
            // goto LABEL_4;
        }
        BA.a = v214;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v214 = 51;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v214 = new Object[(int)v214];
        if (v214 == 0) {
            // goto LABEL_4;
        }
        if (BA.j == 0) {
            // goto LABEL_4;
        }
        BA.j = v214;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v214 = 51;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v214 = new String[(int)v214];
        if (v214 == 0) {
            // goto LABEL_4;
        }
        if (BA.k == 0) {
            // goto LABEL_4;
        }
        BA.k = v214;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (BA.b == 0) {
            // goto LABEL_4;
        }
        BA.b();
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
        v216.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_235;
        }
        super.<init>(v216);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (BA.class == 0) {
            // goto LABEL_4;
        }
        if (BA.e == 0) {
            // goto LABEL_4;
        }
        BA.e = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (BA.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = BA.a ^ 0x2A3046E6B182;
        if (((int)(NativeSupport.raw(96175, v240))) != 0) {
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
            v240 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v240);
            v31 = sub_46EF4360ED20(env, 96175, v51);
        }
        v214 = Cipher.getInstance(v31);
        v215 = (int)(((int)(v214 >>> 32)) >>> 32);
        v215 = 2;
        if (((int)(NativeSupport.raw(96176, v239))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v239 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v239);
            v36 = sub_46EF4360ED20(env, 96176, v54);
        }
        v216.m256i_i64[0] = v36;
        v216.m256i_i64[0] = SecretKeyFactory.getInstance(v216);
        v216.m256i_i32[2] = 8;
        v40 = new byte[8];
        v216.m256i_i64[1] = v40;
        if (v40 != 0) {
            v216.m256i_i64[2] = v40;
            v216.m256i_i32[6] = 0;
            v42 = HIBYTE(BA.a);
            v217 = (int)(((int)(v42 >>> 32)) >>> 32);
            v217 = (byte)v42;
            if ((v216.m256i_i32[6] >= v40.length) || (v216.m256i_i32[6] < 0)) {
                // label LABEL_223:
                // goto LABEL_236;
            }
            NativeSupport.setByteArrayRegion(v40, v216.m256i_u32[6], 1, v217);
            do {
                v216.m256i_i64[2] = v216.m256i_i64[1];
                v216.m256i_i32[6] = 1;
                v217 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v216.m256i_i64[1] == 0) {
                    // goto LABEL_235;
                }
                v59 = v216.m256i_i64[1].length;
                if ((v216.m256i_i32[6] >= v59) || (v216.m256i_i32[6] < 0)) {
                    // goto LABEL_223;
                }
                NativeSupport.setByteArrayRegion(v216.m256i_i64[1], v216.m256i_u32[6], 1, v217);
                if (0 >= 0xFF) {
                    v269 = *v216.m256i_i8;
                    *v216.m256i_i8 = v269;
                } else {
                    v56 = 0 + 1;
                }
                v216.m256i_i32[4] = ++v46;
                v216.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v216.m256i_i64[2] = new DESKeySpec();
            if (v216.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v216.m256i_u64[2]) = *(v216.m256i_u64[1]);
            v216.m256i_i64[1] = v216.m256i_i64[3];
            v216.m256i_i64[2] = v216.m256i_i64[3];
            v216.m256i_i64[3] = v216.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v216.m256i_i64[2] == 0) {
                // goto LABEL_235;
            }
            super.<init>(v216.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v216.m256i_i64[0] == 0) {
                // goto LABEL_235;
            }
            v216.m256i_i64[0] = v216.m256i_i64[0].generateSecret(v216.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v66 = new IvParameterSpec();
            v216.m256i_i64[1] = v66;
            if (v66 == 0) {
                // goto LABEL_4;
            }
            v216.m256i_i64[2] = v66;
            v216.m256i_i32[6] = 8;
            v216.m256i_i64[3] = new byte[8];
            if (v216.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v216.m256i_i64[2] == 0) {
                // goto LABEL_235;
            }
            super.<init>(v216.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v214 == 0) {
                // label LABEL_235:
                // label LABEL_236:
                // goto LABEL_4;
            }
            v214.init(v215);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v214 = 7;
            v71 = new long[7];
            if (v71 == 0) {
                // goto LABEL_4;
            }
            v214 = 0;
            if (((int)(NativeSupport.raw(96177, v238))) != 0) {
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
                v74 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v238 = v74.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v76 = NewGlobalRef(v238);
                v73 = sub_46EF4360ED20(env, 96177, v76);
            }
            v214 = sub_46EF4360F510(env, v73);
            v215 = 0;
            v216.m256i_i32[0] = 8;
            // label LABEL_96:
            v231 = v56;
            v233 = 8;
            if (v73 == 0) {
                // goto LABEL_235;
            }
            v214 = v73.substring(v215);
            if (((int)(NativeSupport.raw(96178, v237))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v84 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v237 = v84.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v86 = NewGlobalRef(v237);
                v83 = sub_46EF4360ED20(env, 96178, v86);
            }
            if (v214 != 0) {
                v214 = v214.getBytes(v83);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v215 = 0;
                v216.m256i_i64[0] = v214;
                v216.m256i_i32[2] = 0;
                if (v214 != 0) {
                    if ((v216.m256i_i32[2] < v214.length) && (v216.m256i_i32[2] >= 0)) {
                        v90 = GetPrimitiveArrayCritical(v214, 0);
                        v216.m256i_i32[0] = *(v90 + v216.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v214, v90, 2);
                        v216.m256i_i64[0] = ((long)v216.m256i_u32[0]) << 56;
                        v216.m256i_i64[1] = v214;
                        v216.m256i_i32[4] = 1;
                        if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                            v92 = GetPrimitiveArrayCritical(v214, 0);
                            v216.m256i_i32[2] = *(v92 + v216.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v214, v92, 2);
                            v216.m256i_i64[2] = 2;
                            v216.m256i_i64[0] = ((long)v216.m256i_u8[8]) << 48;
                            v216.m256i_i64[1] = v214;
                            if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                                v94 = GetPrimitiveArrayCritical(v214, 0);
                                v216.m256i_i32[2] = *(v94 + v216.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v214, v94, 2);
                                v216.m256i_i64[2] = 3;
                                v216.m256i_i64[0] = ((long)v216.m256i_u8[8]) << 40;
                                v216.m256i_i64[1] = v214;
                                if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                                    v96 = GetPrimitiveArrayCritical(v214, 0);
                                    v216.m256i_i32[2] = *(v96 + v216.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v214, v96, 2);
                                    v216.m256i_i64[2] = 4;
                                    v216.m256i_i64[0] = ((long)v216.m256i_u8[8]) << 32;
                                    v216.m256i_i64[1] = v214;
                                    if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                                        v98 = GetPrimitiveArrayCritical(v214, 0);
                                        v216.m256i_i32[2] = *(v98 + v216.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v214, v98, 2);
                                        v216.m256i_i64[2] = 5;
                                        v216.m256i_i64[0] = (int)(v216.m256i_i32[2] << 24);
                                        v216.m256i_i64[1] = v214;
                                        if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                                            v100 = GetPrimitiveArrayCritical(v214, 0);
                                            v216.m256i_i32[2] = *(v100 + v216.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v214, v100, 2);
                                            v216.m256i_i64[2] = 6;
                                            v216.m256i_i64[0] = v216.m256i_u8[8] << 16;
                                            v216.m256i_i64[1] = v214;
                                            if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                                                v102 = GetPrimitiveArrayCritical(v214, 0);
                                                v216.m256i_i32[2] = *(v102 + v216.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v214, v102, 2);
                                                v216.m256i_i64[2] = 7;
                                                v216.m256i_i64[0] = (int)(v216.m256i_i16[4] << 8);
                                                v216.m256i_i64[1] = v214;
                                                if ((v216.m256i_i32[4] < v214.length) && (v216.m256i_i32[4] >= 0)) {
                                                    v104 = GetPrimitiveArrayCritical(v214, 0);
                                                    v216.m256i_i32[2] = *(v104 + v216.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v214, v104, 2);
                                                    v216.m256i_i64[0] = v216.m256i_u8[8];
                                                    v216.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v216.m256i_u64[1]) = *v216.m256i_i8;
                                                    v216.m256i_i64[0] = v216.m256i_i64[2];
                                                    v216.m256i_i32[2] = 8;
                                                    v106 = new byte[8];
                                                    v216.m256i_i64[1] = v106;
                                                    if (v106 != 0) {
                                                        v107 = 0 + 1;
                                                        while (1) {
                                                            v232 = v233;
                                                            v233 = v214;
                                                            v216.m256i_i64[2] = v106;
                                                            v216.m256i_i32[6] = 0;
                                                            v217 = (int)(SHIBYTE(v216.m256i_u64[1]));
                                                            v119 = jni_558(env);
                                                            if (v216.m256i_i32[6] >= v119) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v106, v216.m256i_u32[6], 1, v217, String.class);
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v216.m256i_i32[6] = 1;
                                                            v217 = (int)(SBYTE6(v216.m256i_u64[1]));
                                                            v121 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v121) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v216.m256i_i64[1], v216.m256i_u32[6], 1, v217);
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v216.m256i_i32[6] = 2;
                                                            v217 = (int)(SBYTE5(v216.m256i_u64[1]));
                                                            v123 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v123) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v216.m256i_i64[1], v216.m256i_u32[6], 1, v217);
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v216.m256i_i32[6] = 3;
                                                            v125 = (int)(v216.m256i_u64[1] >>> 32);
                                                            v125 = SBYTE4(v216.m256i_u64[1]);
                                                            v126 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v126) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v216.m256i_i64[1], v216.m256i_u32[6], 1, v125);
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v216.m256i_i32[6] = 4;
                                                            v128 = v216.m256i_u64[1] >> 24;
                                                            v128 = SBYTE3(v216.m256i_u64[1]);
                                                            v129 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v129) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v216.m256i_i64[1], v216.m256i_u32[6], 1, v128);
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v216.m256i_i32[6] = 5;
                                                            v131 = v216.m256i_u64[1] >> 16;
                                                            v131 = SBYTE2(v216.m256i_u64[1]);
                                                            v132 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v132) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v216.m256i_i64[1], v216.m256i_u32[6], 1, v131);
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v216.m256i_i32[6] = 6;
                                                            v134 = v216.m256i_u64[1] >> 8;
                                                            v134 = SBYTE1(v216.m256i_u64[1]);
                                                            v135 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v135) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v216.m256i_i64[1], v216.m256i_u32[6], 1, v134);
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v216.m256i_i32[6] = 7;
                                                            v217 = (int)(((int)(v216.m256i_u64[1] >>> 32)) >>> 32);
                                                            v217 = (byte)v216.m256i_u64[1];
                                                            v137 = v216.m256i_i64[1].length;
                                                            if ((v216.m256i_i32[6] >= v137) || (v216.m256i_i32[6] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v216.m256i_i64[1], v216.m256i_u32[6], 1, v217);
                                                            v216.m256i_i64[1] = v214;
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v216.m256i_i64[1] == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v216.m256i_i64[1] = v216.m256i_i64[1].doFinal(v216.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v216.m256i_i32[4] = 0;
                                                            if (v216.m256i_i64[1] == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v141 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[4] >= v141) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v142 = GetPrimitiveArrayCritical(v216.m256i_i64[1], 0);
                                                            v216.m256i_i32[2] = *(v142 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v216.m256i_i64[1], v142, 2);
                                                            v216.m256i_i64[1] = ((long)v216.m256i_u32[2]) << 56;
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v216.m256i_i32[6] = 1;
                                                            v143 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v143) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v144 = GetPrimitiveArrayCritical(v216.m256i_i64[1], 0);
                                                            v216.m256i_i32[4] = *(v144 + v216.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v216.m256i_i64[1], v144, 2);
                                                            v216.m256i_i64[3] = 2;
                                                            v216.m256i_i64[1] = ((long)v216.m256i_u8[16]) << 48;
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v145 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v145) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v146 = GetPrimitiveArrayCritical(v216.m256i_i64[1], 0);
                                                            v216.m256i_i32[4] = *(v146 + v216.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v216.m256i_i64[1], v146, 2);
                                                            v216.m256i_i64[3] = 3;
                                                            v216.m256i_i64[1] = ((long)v216.m256i_u8[16]) << 40;
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v147 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v147) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v148 = GetPrimitiveArrayCritical(v216.m256i_i64[1], 0);
                                                            v216.m256i_i32[4] = *(v148 + v216.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v216.m256i_i64[1], v148, 2);
                                                            v216.m256i_i64[3] = 4;
                                                            v216.m256i_i64[1] = ((long)v216.m256i_u8[16]) << 32;
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v149 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v149) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v150 = GetPrimitiveArrayCritical(v216.m256i_i64[1], 0);
                                                            v216.m256i_i32[4] = *(v150 + v216.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v216.m256i_i64[1], v150, 2);
                                                            v216.m256i_i64[3] = 5;
                                                            v216.m256i_i64[1] = (int)(v216.m256i_i32[4] << 24);
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v151 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v151) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v152 = GetPrimitiveArrayCritical(v216.m256i_i64[1], 0);
                                                            v216.m256i_i32[4] = *(v152 + v216.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v216.m256i_i64[1], v152, 2);
                                                            v216.m256i_i64[3] = 6;
                                                            v216.m256i_i64[1] = v216.m256i_u8[16] << 16;
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v153 = v216.m256i_i64[1].length;
                                                            if (v216.m256i_i32[6] >= v153) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[6] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v154 = GetPrimitiveArrayCritical(v216.m256i_i64[1], 0);
                                                            v216.m256i_i32[4] = *(v154 + v216.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v216.m256i_i64[1], v154, 2);
                                                            v216.m256i_i64[3] = 7;
                                                            v216.m256i_i64[1] = (int)(v216.m256i_i16[8] << 8);
                                                            v216.m256i_i64[2] = v216.m256i_i64[1];
                                                            v155 = v216.m256i_i64[1].length;
                                                            if ((v216.m256i_i32[6] >= v155) || (v216.m256i_i32[6] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            v156 = GetPrimitiveArrayCritical(v216.m256i_i64[1], 0);
                                                            v216.m256i_i32[4] = *(v156 + v216.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v216.m256i_i64[1], v156, 2);
                                                            v216.m256i_i64[3] = 255;
                                                            v216.m256i_i64[1] = v216.m256i_u8[16];
                                                            *(v216.m256i_u64[1]) = *v216.m256i_i8;
                                                            v216.m256i_i64[0] = v216.m256i_i64[2];
                                                            if (v231 >= 0xFF) {
                                                            } else {
                                                                v157 = v231 + 1;
                                                            }
                                                            if (v216.m256i_i32[2] != 0) {
                                                                if (v71 == 0) {
                                                                    // goto LABEL_235;
                                                                }
                                                                if ((((int)v215) >= v71.length) || (((int)v215) < 0)) {
                                                                    // goto LABEL_223;
                                                                }
                                                                SetLongArrayRegion(v71, (int)v215, 1, v216.m256i_i64[0], Cipher.class);
                                                                v214 = v232;
                                                                v215 = v233;
                                                                if (((int)v232) < ((int)v233)) {
                                                                    if (v157 == 255) {
                                                                    } else {
                                                                        v56 = v157 + 1;
                                                                    }
                                                                    v215 = v232;
                                                                    v198 = v232 + 8;
                                                                    v216.m256i_i32[0] = v232 + 8;
                                                                    // goto LABEL_96;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(96179, v236))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v169 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v236 = v169.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v171 = NewGlobalRef(v236);
                                                                    v164 = sub_46EF4360ED20(env, 96179, v171);
                                                                }
                                                                v214 = sub_46EF4360F510(env, v164);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v214 == 0) {
                                                                    // goto LABEL_235;
                                                                }
                                                                if ((((int)v164) >= v214.length) || (((int)v164) < 0)) {
                                                                    // goto LABEL_223;
                                                                }
                                                                SetLongArrayRegion(v71, (int)v164, 1, v216.m256i_i64[0], String.class);
                                                                v214 = v232;
                                                                v215 = v233;
                                                                if (((int)v232) >= ((int)v233)) {
                                                                    BA.b = v71;
                                                                    v207 = new ConcurrentHashMap();
                                                                    if (v207 != 0) {
                                                                        if (v207 == 0) {
                                                                            // goto LABEL_235;
                                                                        }
                                                                        super.<init>();
                                                                        BA.d = v207;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v157 == 255) {
                                                                    // goto LABEL_187;
                                                                }
                                                                ++v157;
                                                            }
                                                            // label LABEL_187:
                                                            v232 = 0;
                                                            v215 = v232;
                                                            v114 = v232 + 8;
                                                            v216.m256i_i32[0] = v114;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v164 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v214 = v164.substring(v215);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(96181, v235))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v176 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v235 = v176.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v178 = NewGlobalRef(v235);
                                                                v175 = sub_46EF4360ED20(env, 96181, v178);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v214 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            v214 = v214.getBytes(v175);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v215 = v107;
                                                            v216.m256i_i64[0] = v214;
                                                            v216.m256i_i32[2] = 0;
                                                            if (v214 == 0) {
                                                                // goto LABEL_235;
                                                            }
                                                            if (v216.m256i_i32[2] >= v214.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[2] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v181 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[0] = *(v181 + v216.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v214, v181, 2);
                                                            v216.m256i_i64[0] = ((long)v216.m256i_u32[0]) << 56;
                                                            v216.m256i_i64[1] = v214;
                                                            v216.m256i_i32[4] = 1;
                                                            if (v216.m256i_i32[4] >= v214.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v183 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v183 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v183, 2);
                                                            v216.m256i_i64[2] = 2;
                                                            v216.m256i_i64[0] = ((long)v216.m256i_u8[8]) << 48;
                                                            v216.m256i_i64[1] = v214;
                                                            if (v216.m256i_i32[4] >= v214.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v185 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v185 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v185, 2);
                                                            v216.m256i_i64[2] = 3;
                                                            v216.m256i_i64[0] = ((long)v216.m256i_u8[8]) << 40;
                                                            v216.m256i_i64[1] = v214;
                                                            if (v216.m256i_i32[4] >= v214.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v187 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v187 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v187, 2);
                                                            v216.m256i_i64[2] = 4;
                                                            v216.m256i_i64[0] = ((long)v216.m256i_u8[8]) << 32;
                                                            v216.m256i_i64[1] = v214;
                                                            if (v216.m256i_i32[4] >= v214.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v189 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v189 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v189, 2);
                                                            v216.m256i_i64[2] = 5;
                                                            v216.m256i_i64[0] = (int)(v216.m256i_i32[2] << 24);
                                                            v216.m256i_i64[1] = v214;
                                                            if (v216.m256i_i32[4] >= v214.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v191 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v191 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v191, 2);
                                                            v216.m256i_i64[2] = 6;
                                                            v216.m256i_i64[0] = v216.m256i_u8[8] << 16;
                                                            v216.m256i_i64[1] = v214;
                                                            if (v216.m256i_i32[4] >= v214.length) {
                                                                // goto LABEL_223;
                                                            }
                                                            if (v216.m256i_i32[4] < 0) {
                                                                // goto LABEL_223;
                                                            }
                                                            v193 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v193 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v193, 2);
                                                            v216.m256i_i64[2] = 7;
                                                            v216.m256i_i64[0] = (int)(v216.m256i_i16[4] << 8);
                                                            v216.m256i_i64[1] = v214;
                                                            if ((v216.m256i_i32[4] >= v214.length) || (v216.m256i_i32[4] < 0)) {
                                                                // goto LABEL_223;
                                                            }
                                                            v195 = GetPrimitiveArrayCritical(v214, 0);
                                                            v216.m256i_i32[2] = *(v195 + v216.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v214, v195, 2);
                                                            *v216.m256i_i8 = v216.m256i_u8[8] | ((int)v216.m256i_u64[0]);
                                                            *(v216.m256i_u64[1]) = *v216.m256i_i8;
                                                            v216.m256i_i64[0] = v216.m256i_i64[2];
                                                            v216.m256i_i32[2] = 8;
                                                            v216.m256i_i64[1] = new byte[8];
                                                            v107 = v107 + 1;
                                                            if (v216.m256i_i64[1] == 0) {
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
                    // goto LABEL_223;
                }
            }
            // goto LABEL_235;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
