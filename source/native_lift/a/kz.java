package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/kz
public class kz {

    private static Map S; // Ljava/util/Map;
    private static Map A; // Ljava/util/Map;
    private static long a; // J
    private static String[] b; // [Ljava/lang/String;
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static Object[] e; // [Ljava/lang/Object;
    private static String[] f; // [Ljava/lang/String;

    public kz() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3bcef860  (([Ljava/lang/Object;)V)
    // lift confidence: low
    static void C(Object[] arg0) {
            byte v13;
            long v20;
            long v22;
            long v27;
            long v28;
            long v32;
            long v34;
            byte v37;
            long v45;
            long v46;
            long v47;
            long v49;
            byte v50;
            long v53;
            long v55;
            long v58;
            long v64;
            long v67;
            long v73;
            long v76;
            long v78;
            long v84;
            long v91;
            long v93;
            long v97;
            long v102;
            long v104;
            long v106;
            long v111;
            long v112;
            long v116;
            long v119;
            long v121;
            long v128;
            long v133;
            long v142;
            long v144;
            long v150;
            long v156;
            long v157;
            long v161;
            long v162;
            long v163;
            long v164;
            long v172;
            long v178;
            long v185;
            long v195;
            long v197;
            long v203;
            long v205;
            long v209;
            long v213;
            long v217;
            int v220;
            long v229;
            long v235;
            long v240;
            long v250;
            long v252;
            long v258;
            long v260;
            long v264;
            long v268;
            long v272;
            int v275;
            long v285;
            long v291;
            long v297;
            long v307;
            long v309;
            long v315;
            long v317;
            long v321;
            long v325;
            long v329;
            int v332;
            long v342;
            long v349;
            long v355;
            long v365;
            long v367;
            long v373;
            long v375;
            long v379;
            long v383;
            long v387;
            int v390;
            long v400;
            long v407;
            long v413;
            long v423;
            long v425;
            long v431;
            long v433;
            long v437;
            long v441;
            long v445;
            int v448;
            long v463;
            long v470;
            long v472;
            long v473;
            long v476;
            long v480;
            long v482;
            long v488;
            long v490;
            long v495;
            long v498;
            long v500;
            long v506;
            long v508;
            long v514;
            long v515;
            long v519;
            long v521;
            long v524;
            long v529;
            long v530;
            long v534;
            long v536;
            long v538;
            long v545;
            long v550;
            long v559;
            long v561;
            long v567;
            long v569;
            long v570;
            long v571;
            long v576;
            long v578;
            long v580;
            byte v582;
            long v584;
            long v586;
            long v593;
            long v601;
            long v613;
            long v615;
            long v621;
            long v623;
            long v627;
            long v632;
            long v633;
            long v639;
            long v641;
            long v642;
            long v649;
            long v651;
            long v654;
            long v659;
            long v660;
            long v665;
            long v667;
            long v670;
            long v672;
            long v678;
            long v680;
            long v682;
            long v688;
            long v689;
            long v693;
            long v694;
            long v696;
            long v699;
            long v701;
            long v708;
            long v713;
            long v722;
            long v724;
            long v730;
            long v732;
            long v737;
            long v738;
            long v754;
            long v760;
            long v761;
            long v762;
            long v763;
            long v764;
            long v766;
            long v767;
            long v768;
            long v771;

        v762.m512i_i64[0] = arg0;
        v762.m512i_i32[2] = 0;
        if (arg0 == 0) {
            // goto LABEL_51;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_51;
        }
        v762.m512i_i64[0] = arg0[0];
        if ((arg0[0] instanceof Identifier) == 0) {
            // goto LABEL_49;
        }
        v762.m512i_i64[0] = arg0;
        v762.m512i_i32[2] = 3;
        if (arg0.length <= 3) {
            // goto LABEL_6;
        }
        v762.m512i_i64[0] = arg0[3];
        if ((arg0[3] instanceof String) == 0) {
            // label LABEL_49:
            // label LABEL_50:
            // label LABEL_51:
            return;
        }
        v762.m512i_i64[0] = arg0;
        v762.m512i_i32[2] = 1;
        if (arg0.length <= 1) {
            // goto LABEL_6;
        }
        v762.m512i_i64[0] = arg0[1];
        v13 = arg0[1] instanceof Long;
        if (v13 == 0) {
            // goto LABEL_50;
        }
        if (v762.m512i_i64[0] == 0) {
            // goto LABEL_123;
        }
        v762.m512i_i64[0] = v762.m512i_i64[0].longValue();
        v20 = kz.a ^ v762.m512i_i64[0];
        v762.m512i_i64[1] = 0x626B89C81A4D;
        v762.m512i_i64[0] = v20;
        if (((int)(NativeSupport.raw(31510, v760))) == 0) {
            v53 = Object.lookup();
            return;
            v55 = new Class[3];
            v58 = env;
            NativeSupport.raw(a1, v55, 0, MethodHandles.Lookup.class);
            v55[1] = String.class;
            v55[2] = MethodType.class;
            v64 = MethodType.methodType();
            v766 = v53.findStatic();
            return;
            v67 = new Class[2];
            v73 = GetStaticObjectField(Long.class);
            v67[0] = v73;
            v67[1] = Long.TYPE;
            v76 = MethodType.methodType();
            v78 = new Object[3];
            v78[0] = v53;
            v78[1] = "v";
            v78[2] = v76;
            v760 = InternalUtil.invokeMethodHandle();
            v760 = InternalUtil.spreadOf();
            v84 = NewGlobalRef(v760);
            v760 = sub_46EF4360ED20(a1, 31510, v84);
        }
        v22 = new Object[2];
        v27 = Long.valueOf();
        v22[0] = v27;
        v28 = Long.valueOf();
        v22[1] = v28;
        v32 = InternalUtil.invokeSpread();
        v34 = new DI();
        v762.m512i_i64[0] = v34;
        if (v34 == 0) {
            return;
        }
        v762.m512i_i64[1] = v34;
        v762.m512i_i64[2] = arg0[0];
        v762.m512i_i64[3] = arg0;
        v762.m512i_i32[8] = 2;
        if ((v762.m512i_i32[8] >= arg0.length) || (v762.m512i_i32[8] < 0)) {
            // goto LABEL_124;
        }
        v762.m512i_i64[3] = arg0[length];
        v37 = v762.m512i_i64[3] instanceof ShaderType;
        if (v37 == 0) {
            // goto LABEL_124;
        }
        if (v762.m512i_i64[1] == 0) {
            // label LABEL_123:
            // label LABEL_124:
            return;
        }
        super.<init>(v762.m512i_u64[2]);
        if (kz.class == 0) {
            v47 = NativeSupport.exceptionOccurred();
            v49 = env;
            if (IllegalStateException.class == 0) {
                // label LABEL_85:
                NativeSupport.raw(a1);
                // goto LABEL_86;
            }
            if ((NativeSupport.raw(a1, v47, IllegalStateException.class)) == 0) {
                // goto LABEL_86;
            }
            // goto LABEL_110;
        }
        if (kz.class == 0) {
            // goto LABEL_106;
        }
        v45 = env;
        if (kz.S == 0) {
            // goto LABEL_107;
        }
        v761 = NativeSupport.raw(a1, kz.class, kz.S);
        if (NativeSupport.hasException()) {
            // goto LABEL_44;
        }
        v762.m512i_i64[0] = v762.m512i_i64[0];
        if (Map.class == 0) {
            // goto LABEL_106;
        }
        if (self.containsKey == 0) {
            // goto LABEL_106;
        }
        if (v761 == 0) {
            v45 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_106:
            v102 = NativeSupport.exceptionOccurred();
            // label LABEL_108:
            v104 = env;
            if (IllegalStateException.class == 0) {
                // goto LABEL_740;
            }
            if ((NativeSupport.raw(a1, v102, IllegalStateException.class)) == 0) {
                // goto LABEL_86;
            }
            // label LABEL_110:
            // label LABEL_111:
            v762.m512i_i64[0] = 0x8456DAC9D7054521;
            v762.m512i_i64[1] = v20;
            if (((int)(NativeSupport.raw(31511, v760))) == 0) {
                v119 = Object.lookup();
                return;
                v121 = new Class[3];
                v121[0] = MethodHandles.Lookup.class;
                v121[1] = String.class;
                v121[2] = MethodType.class;
                v128 = MethodType.methodType();
                return;
                v119.findStatic();
                return;
                v133 = new Class[3];
                v133[0] = Object.class;
                v133[1] = Long.TYPE;
                v133[2] = Long.TYPE;
                v142 = MethodType.methodType();
                v144 = new Object[3];
                v144[0] = v119;
                v144[1] = "v";
                v144[2] = v142;
                v760 = InternalUtil.invokeMethodHandle();
                v760 = InternalUtil.spreadOf();
                v150 = NewGlobalRef(v760);
                v760 = sub_46EF4360ED20(a1, 31511, v150);
            }
            v106 = new Object[3];
            v106[0] = v102;
            v111 = Long.valueOf();
            v106[1] = v111;
            v112 = Long.valueOf();
            v106[2] = v112;
            v116 = InternalUtil.invokeSpread();
            if (v116 != 0) {
                // goto LABEL_122;
            }
            // goto LABEL_123;
            // label LABEL_107:
            v102 = NativeSupport.raw(a1);
            // goto LABEL_108;
        }
        v761 = v116.containsKey(v762);
        if (NativeSupport.hasException()) {
            // goto LABEL_44;
        }
        if (((int)v761) != 0) {
            v91 = env;
            if (IllegalStateException.class == 0) {
                v163 = NativeSupport.raw(a1);
                // goto LABEL_168;
            }
            v93 = NativeSupport.raw(a1, IllegalStateException.class);
            if (v93 != 0) {
                v762.m512i_i64[0] = v93;
                v762.m512i_i64[1] = arg0[0];
                if (String.class == 0) {
                    // goto LABEL_44;
                }
                if (String.class == 0) {
                    // goto LABEL_44;
                }
                v97 = env;
                if (String.valueOf == 0) {
                    v46 = NativeSupport.raw(a1);
                    // label LABEL_45:
                    v49 = env;
                    v50 = NativeSupport.raw(a1, v46, IllegalStateException.class);
                    // goto LABEL_47;
                    // goto LABEL_85;
                }
                v762.m512i_i64[1] = NativeSupport.raw(a1, String.class, String.valueOf, v762.m512i_u64[1]);
                if (NativeSupport.hasException()) {
                    // label LABEL_44:
                    v46 = NativeSupport.exceptionOccurred();
                    // goto LABEL_45;
                }
                v762.m512i_i64[1] = 0;
                if (v762.m512i_i64[0] != 0) {
                    super.<init>(v762.m512i_u64[1]);
                    Throw(v93);
                } else {
                    v569 = env;
                    if (NullPointerException.class == 0) {
                        v570 = NativeSupport.raw(a1);
                        // goto LABEL_566;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                v570 = NativeSupport.exceptionOccurred();
                // label LABEL_566:
                v571 = env;
                v50 = NativeSupport.raw(a1, v570);
                // label LABEL_47:
                if (v50 == 0) {
                    // goto LABEL_86;
                }
                // goto LABEL_110;
                NativeSupport.raw(a1);
                // label LABEL_86:
                Throw(v570);
                return;
                v163 = NativeSupport.exceptionOccurred();
                // label LABEL_168:
                // goto LABEL_86;
            }
            v164 = NativeSupport.exceptionOccurred();
            if ((v164 instanceof IllegalStateException) != 0) {
                // goto LABEL_111;
            }
            // label LABEL_171:
            Throw(v164);
            return;
        }
        v761 = CNE.r(arg0[3]);
        v762.m512i_i64[0] = v32;
        if ((v32 != 0) && (v761 == 0)) {
            v156 = env;
            if (IllegalArgumentException.class != 0) {
                v157 = NativeSupport.raw(a1, IllegalArgumentException.class);
                if (v157 == 0) {
                    // goto LABEL_166;
                }
                v762.m512i_i64[0] = v157;
                v762.m512i_i64[1] = arg0[0];
                if (String.class == 0) {
                    // goto LABEL_166;
                }
                if (String.class == 0) {
                    // goto LABEL_166;
                }
                v161 = env;
                if (String.valueOf != 0) {
                    v762.m512i_i64[1] = NativeSupport.raw(a1, String.class, String.valueOf, v762.m512i_u64[1]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_166;
                    }
                    v762.m512i_i64[1] = 0;
                    if (IllegalArgumentException.class == 0) {
                        // goto LABEL_166;
                    }
                    if (IllegalArgumentException.class == 0) {
                        // goto LABEL_166;
                    }
                    if (self. >= init>) {
                        // goto LABEL_166;
                    }
                    if (v762.m512i_i64[0] != 0) {
                        super.<init>(v762.m512i_u64[1]);
                        Throw(v157);
                        // goto LABEL_166;
                    }
                    v576 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_166:
                    v162 = NativeSupport.exceptionOccurred();
                    // goto LABEL_522;
                    v162 = NativeSupport.raw(a1);
                } else {
                    v162 = NativeSupport.raw(a1);
                }
            } else {
                v162 = NativeSupport.raw(a1);
            }
            // label LABEL_522:
            v104 = env;
            if ((NativeSupport.raw(a1, v162, IllegalStateException.class)) == 0) {
                // goto LABEL_86;
            }
            v762.m512i_i64[0] = 0x8456DAC9D7054521;
            v762.m512i_i64[1] = v20;
            if (((int)(NativeSupport.raw(31513, v760))) == 0) {
                v536 = Object.lookup();
                return;
                v538 = new Class[3];
                v538[0] = MethodHandles.Lookup.class;
                v538[1] = String.class;
                v538[2] = MethodType.class;
                v545 = MethodType.methodType();
                return;
                v536.findStatic();
                return;
                v550 = new Class[3];
                v550[0] = Object.class;
                v550[1] = Long.TYPE;
                v550[2] = Long.TYPE;
                v559 = MethodType.methodType();
                v561 = new Object[3];
                v561[0] = v536;
                v561[1] = "v";
                v561[2] = v559;
                v760 = InternalUtil.invokeMethodHandle();
                v760 = InternalUtil.spreadOf();
                v567 = NewGlobalRef(v760);
                v760 = sub_46EF4360ED20(a1, 31513, v567);
            }
            v524 = new Object[3];
            v524[0] = v162;
            v529 = Long.valueOf();
            v524[1] = v529;
            v530 = Long.valueOf();
            v524[2] = v530;
            v534 = InternalUtil.invokeSpread();
            // label LABEL_737:
            if (v534 != 0) {
                // label LABEL_122:
                Throw();
                return;
            }
            // label LABEL_742:
            return;
            // label LABEL_740:
            NativeSupport.raw(a1);
            // goto LABEL_86;
        }
        v761 = e0.i(v534);
        if (v761 == 0) {
            // goto LABEL_742;
        }
        v761 = v761.e();
        if (arg0[0] == 0) {
            // goto LABEL_742;
        }
        v761 = arg0[0].toDebugFileName();
        v762.m512i_i64[0] = v761;
        v762.m512i_i32[2] = 12792;
        v762.m512i_i64[3] = v20;
        v762.m512i_i64[2] = v20 ^ 0x54DF37CCD1596843;
        if (((int)(NativeSupport.raw(31514, v760))) == 0) {
            v767 = Object.lookup();
            return;
            v172 = new Class[3];
            v172[0] = MethodHandles.Lookup.class;
            v172[1] = String.class;
            v172[2] = MethodType.class;
            v178 = MethodType.methodType();
            v767 = v767.findStatic();
            return;
            v185 = new Class[2];
            v185[0] = Integer.TYPE;
            v185[1] = Long.TYPE;
            v195 = MethodType.methodType();
            v197 = new Object[3];
            v197[0] = v767;
            v197[1] = aWd;
            v197[2] = v195;
            v760 = InternalUtil.invokeMethodHandle();
            v760 = InternalUtil.spreadOf();
            v203 = NewGlobalRef(v760);
            v760 = sub_46EF4360ED20(a1, 31514, v203);
        }
        v205 = new Object[2];
        v209 = Integer.valueOf();
        v205[0] = v209;
        v213 = Long.valueOf();
        v205[1] = v213;
        v217 = InternalUtil.invokeSpread();
        v762.m512i_i64[1] = v217;
        if (v762.m512i_i64[0] == 0) {
            // goto LABEL_742;
        }
        v762.m512i_i64[0] = v762.m512i_i64[0].R(v762.m512i_u64[1]);
        v767 = v20 ^ 0x626B89C81A4D;
        v762.m512i_i64[1] = v20 ^ 0x626B89C81A4D;
        *(v762.m512i_u64[1]) = *v762.m512i_i8;
        v762.m512i_i64[0] = v762.m512i_i64[2];
        v762.m512i_i32[4] = 2;
        v762.m512i_i64[2] = new Object[v762.m512i_u32[4]];
        if (v762.m512i_i64[2] == 0) {
            return;
        }
        *(v762.m512i_u64[2]) = *(v762.m512i_u64[1]);
        v220 = *(v762.m512i_u64[2]);
        v762.m512i_i64[1] = v762.m512i_i64[3];
        v762.m512i_i64[2] = v762.m512i_i64[3];
        v762.m512i_i32[8] = 1;
        v762.m512i_i64[3] = v762.m512i_i64[4];
        v762.m512i_i64[4] = v220;
        if (v762.m512i_i64[1] == 0) {
            // goto LABEL_742;
        }
        *((v220) + 1)[0] = /*value unresolved*/ null;
        *(v762.m512i_u64[1]) = *v762.m512i_i8;
        v762.m512i_i64[0] = v762.m512i_i64[2];
        *(v762.m512i_u64[2]) = *(v762.m512i_u64[1]);
        v762.m512i_i64[1] = v762.m512i_i64[3];
        v762.m512i_i64[2] = Long.valueOf(v762.m512i_u64[2]);
        v762.m512i_i32[6] = 0;
        v762.m512i_i64[2] = v762.m512i_i64[3];
        v762.m512i_i64[3] = v762.m512i_i64[2];
        v762.m512i_i64[1][0] = /*value unresolved*/ null;
        v762.m512i_i64[0] = kz.s(v762);
        v762.m512i_i64[1] = v761;
        v762.m512i_i32[4] = 9478;
        v762.m512i_i64[4] = v20;
        v762.m512i_i64[3] = v20 ^ 0x7C923C7A67DEFCBE;
        if (((int)(NativeSupport.raw(31515, v760))) == 0) {
            v771 = Object.lookup();
            return;
            v229 = new Class[3];
            v229[0] = MethodHandles.Lookup.class;
            v229[1] = String.class;
            v229[2] = MethodType.class;
            v235 = MethodType.methodType();
            v764 = v771.findStatic();
            return;
            v240 = new Class[2];
            v240[0] = Integer.TYPE;
            v240[1] = Long.TYPE;
            v250 = MethodType.methodType();
            v252 = new Object[3];
            v252[0] = v771;
            v252[1] = aWd;
            v252[2] = v250;
            v760 = InternalUtil.invokeMethodHandle();
            v760 = InternalUtil.spreadOf();
            v258 = NewGlobalRef(v760);
            v760 = sub_46EF4360ED20(a1, 31515, v258);
        }
        v260 = new Object[2];
        v264 = Integer.valueOf();
        v260[0] = v264;
        v268 = Long.valueOf();
        v260[1] = v268;
        v272 = InternalUtil.invokeSpread();
        v762.m512i_i64[2] = v272;
        if (v762.m512i_i64[1] == 0) {
            // goto LABEL_742;
        }
        v762.m512i_i64[1] = v762.m512i_i64[1].R(v762.m512i_u64[2]);
        v762.m512i_i64[2] = v767;
        *(v762.m512i_u64[2]) = *(v762.m512i_u64[1]);
        v762.m512i_i64[1] = v762.m512i_i64[3];
        v762.m512i_i32[6] = 2;
        v762.m512i_i64[3] = new Object[v762.m512i_u32[6]];
        if (v762.m512i_i64[3] == 0) {
            return;
        }
        *(v762.m512i_u64[3]) = *(v762.m512i_u64[2]);
        v275 = *(v762.m512i_u64[3]);
        v762.m512i_i64[2] = v762.m512i_i64[4];
        v762.m512i_i64[3] = v762.m512i_i64[4];
        v762.m512i_i32[10] = 1;
        v762.m512i_i64[4] = v762.m512i_i64[5];
        v762.m512i_i64[5] = v275;
        if (v762.m512i_i64[2] == 0) {
            // goto LABEL_742;
        }
        *((v275) + 1)[0] = /*value unresolved*/ null;
        *(v762.m512i_u64[2]) = *(v762.m512i_u64[1]);
        v762.m512i_i64[1] = v762.m512i_i64[3];
        *(v762.m512i_u64[3]) = *(v762.m512i_u64[2]);
        v762.m512i_i64[2] = v762.m512i_i64[4];
        v762.m512i_i64[3] = Long.valueOf(v762.m512i_u64[3]);
        v762.m512i_i32[8] = 0;
        v762.m512i_i64[3] = v762.m512i_i64[4];
        v762.m512i_i64[4] = v762.m512i_i64[3];
        v762.m512i_i64[2][0] = /*value unresolved*/ null;
        v762.m512i_i64[1] = kz.s(v762.m512i_u64[1]);
        v762.m512i_i64[2] = v761;
        v762.m512i_i32[6] = 14177;
        v762.m512i_i64[5] = v20;
        v762.m512i_i64[4] = v20 ^ 0x3FA6E3AEFF82EEDB;
        if (((int)(NativeSupport.raw(31516, v760))) == 0) {
            v764 = Object.lookup();
            return;
            v285 = new Class[3];
            v285[0] = MethodHandles.Lookup.class;
            v285[1] = String.class;
            v285[2] = MethodType.class;
            v291 = MethodType.methodType();
            v764 = v764.findStatic();
            return;
            v297 = new Class[2];
            v297[0] = Integer.TYPE;
            v297[1] = Long.TYPE;
            v307 = MethodType.methodType();
            v309 = new Object[3];
            v309[0] = v764;
            v309[1] = aWd;
            v309[2] = v307;
            v760 = InternalUtil.invokeMethodHandle();
            v760 = InternalUtil.spreadOf();
            v315 = NewGlobalRef(v760);
            v760 = sub_46EF4360ED20(a1, 31516, v315);
        }
        v317 = new Object[2];
        v321 = Integer.valueOf();
        v317[0] = v321;
        v325 = Long.valueOf();
        v317[1] = v325;
        v329 = InternalUtil.invokeSpread();
        v762.m512i_i64[3] = v329;
        if (v762.m512i_i64[2] == 0) {
            // goto LABEL_742;
        }
        v762.m512i_i64[2] = v762.m512i_i64[2].R(v762.m512i_u64[3]);
        v762.m512i_i64[3] = v20 ^ 0x1C460A2FE802;
        *(v762.m512i_u64[3]) = *(v762.m512i_u64[2]);
        v762.m512i_i64[2] = v762.m512i_i64[4];
        v762.m512i_i32[8] = 2;
        v762.m512i_i64[4] = new Object[v762.m512i_u32[8]];
        if (v762.m512i_i64[4] == 0) {
            return;
        }
        *(v762.m512i_u64[4]) = *(v762.m512i_u64[3]);
        v332 = *(v762.m512i_u64[4]);
        v762.m512i_i64[3] = v762.m512i_i64[5];
        v762.m512i_i64[4] = v762.m512i_i64[5];
        v762.m512i_i32[12] = 1;
        v762.m512i_i64[5] = v762.m512i_i64[6];
        v762.m512i_i64[6] = v332;
        if (v762.m512i_i64[3] == 0) {
            // goto LABEL_742;
        }
        *((v332) + 1)[0] = /*value unresolved*/ null;
        *(v762.m512i_u64[3]) = *(v762.m512i_u64[2]);
        v762.m512i_i64[2] = v762.m512i_i64[4];
        *(v762.m512i_u64[4]) = *(v762.m512i_u64[3]);
        v762.m512i_i64[3] = v762.m512i_i64[5];
        v762.m512i_i64[4] = Long.valueOf(v762.m512i_u64[4]);
        v762.m512i_i32[10] = 0;
        v762.m512i_i64[4] = v762.m512i_i64[5];
        v762.m512i_i64[5] = v762.m512i_i64[4];
        v762.m512i_i64[3][0] = /*value unresolved*/ null;
        v762.m512i_i64[2] = kz.Z(v762.m512i_u64[2]);
        v762.m512i_i64[3] = v761;
        v762.m512i_i32[8] = 10529;
        v762.m512i_i64[6] = v20;
        v762.m512i_i64[5] = v20 ^ 0x62055E29CAFF098;
        if (((int)(NativeSupport.raw(31517, v760))) == 0) {
            v764 = Object.lookup();
            return;
            v342 = new Class[3];
            v342[0] = MethodHandles.Lookup.class;
            v342[1] = String.class;
            v342[2] = MethodType.class;
            v349 = MethodType.methodType();
            v764 = v764.findStatic();
            return;
            v355 = new Class[2];
            v355[0] = Integer.TYPE;
            v355[1] = Long.TYPE;
            v365 = MethodType.methodType();
            v367 = new Object[3];
            v367[0] = v764;
            v367[1] = aWd;
            v367[2] = v365;
            v760 = InternalUtil.invokeMethodHandle();
            v760 = InternalUtil.spreadOf();
            v373 = NewGlobalRef(v760);
            v760 = sub_46EF4360ED20(a1, 31517, v373);
        }
        v375 = new Object[2];
        v379 = Integer.valueOf();
        v375[0] = v379;
        v383 = Long.valueOf();
        v375[1] = v383;
        v387 = InternalUtil.invokeSpread();
        v762.m512i_i64[4] = v387;
        if (v762.m512i_i64[3] == 0) {
            // goto LABEL_742;
        }
        v762.m512i_i64[3] = v762.m512i_i64[3].R(v762.m512i_u64[4]);
        v762.m512i_i64[4] = v767;
        *(v762.m512i_u64[4]) = *(v762.m512i_u64[3]);
        v762.m512i_i64[3] = v762.m512i_i64[5];
        v762.m512i_i32[10] = 2;
        v762.m512i_i64[5] = new Object[v762.m512i_u32[10]];
        if (v762.m512i_i64[5] == 0) {
            return;
        }
        *(v762.m512i_u64[5]) = *(v762.m512i_u64[4]);
        v390 = *(v762.m512i_u64[5]);
        v762.m512i_i64[4] = v762.m512i_i64[6];
        v762.m512i_i64[5] = v762.m512i_i64[6];
        v762.m512i_i32[14] = 1;
        v762.m512i_i64[6] = v762.m512i_i64[7];
        v762.m512i_i64[7] = v390;
        if (v762.m512i_i64[4] == 0) {
            // goto LABEL_742;
        }
        *((v390) + 1)[0] = /*value unresolved*/ null;
        *(v762.m512i_u64[4]) = *(v762.m512i_u64[3]);
        v762.m512i_i64[3] = v762.m512i_i64[5];
        *(v762.m512i_u64[5]) = *(v762.m512i_u64[4]);
        v762.m512i_i64[4] = v762.m512i_i64[6];
        v762.m512i_i64[5] = Long.valueOf(v762.m512i_u64[5]);
        v762.m512i_i32[12] = 0;
        v762.m512i_i64[5] = v762.m512i_i64[6];
        v762.m512i_i64[6] = v762.m512i_i64[5];
        v762.m512i_i64[4][0] = /*value unresolved*/ null;
        v762.m512i_i64[3] = kz.s(v762.m512i_u64[3]);
        v762.m512i_i64[4] = v761;
        v762.m512i_i32[10] = 4714;
        v762.m512i_i64[7] = v20;
        v762.m512i_i64[6] = v20 ^ 0x5012E3F5D9C54BD4;
        if (((int)(NativeSupport.raw(31518, v760))) == 0) {
            v768 = Object.lookup();
            return;
            v400 = new Class[3];
            v400[0] = MethodHandles.Lookup.class;
            v400[1] = String.class;
            v400[2] = MethodType.class;
            v407 = MethodType.methodType();
            v768 = v768.findStatic();
            return;
            v413 = new Class[2];
            v413[0] = Integer.TYPE;
            v413[1] = Long.TYPE;
            v423 = MethodType.methodType();
            v425 = new Object[3];
            v425[0] = v768;
            v425[1] = aWd;
            v425[2] = v423;
            v760 = InternalUtil.invokeMethodHandle();
            v760 = InternalUtil.spreadOf();
            v431 = NewGlobalRef(v760);
            v760 = sub_46EF4360ED20(a1, 31518, v431);
        }
        v433 = new Object[2];
        v437 = Integer.valueOf();
        v433[0] = v437;
        v441 = Long.valueOf();
        v433[1] = v441;
        v445 = InternalUtil.invokeSpread();
        v762.m512i_i64[5] = v445;
        if (v762.m512i_i64[4] == 0) {
            // goto LABEL_742;
        }
        v762.m512i_i64[4] = v762.m512i_i64[4].R(v762.m512i_u64[5]);
        v762.m512i_i64[5] = v767;
        *(v762.m512i_u64[5]) = *(v762.m512i_u64[4]);
        v762.m512i_i64[4] = v762.m512i_i64[6];
        v762.m512i_i32[12] = 2;
        v762.m512i_i64[6] = new Object[v762.m512i_u32[12]];
        if (v762.m512i_i64[6] == 0) {
            return;
        }
        *(v762.m512i_u64[6]) = *(v762.m512i_u64[5]);
        v448 = *(v762.m512i_u64[6]);
        v762.m512i_i64[5] = v762.m512i_i64[7];
        v762.m512i_i64[6] = v762.m512i_i64[7];
        v763 = 1;
        v762.m512i_i64[7] = v763;
        if (v762.m512i_i64[5] == 0) {
            // goto LABEL_742;
        }
        *((v448) + 1)[0] = /*value unresolved*/ null;
        *(v762.m512i_u64[5]) = *(v762.m512i_u64[4]);
        v762.m512i_i64[4] = v762.m512i_i64[6];
        *(v762.m512i_u64[6]) = *(v762.m512i_u64[5]);
        v762.m512i_i64[5] = v762.m512i_i64[7];
        v762.m512i_i64[6] = Long.valueOf(v762.m512i_u64[6]);
        v762.m512i_i32[14] = 0;
        v762.m512i_i64[6] = v762.m512i_i64[7];
        v762.m512i_i64[7] = v762.m512i_i64[6];
        v762.m512i_i64[5][0] = /*value unresolved*/ null;
        v762.m512i_i64[4] = kz.s(v762.m512i_u64[4]);
        v761 = CE6.C(v761);
        if (kz.class == 0) {
            // goto LABEL_582;
        }
        if (kz.class == 0) {
            // goto LABEL_582;
        }
        v463 = env;
        if (kz.S == 0) {
            // goto LABEL_632;
        }
        v761 = NativeSupport.raw(a1, kz.class, kz.S);
        if (NativeSupport.hasException()) {
            // goto LABEL_582;
        }
        v762.m512i_i64[0] = v762.m512i_i64[0];
        v762.m512i_i64[1] = v761;
        if (Map.class == 0) {
            // goto LABEL_582;
        }
        if (self.put == 0) {
            // goto LABEL_582;
        }
        if (v761 == 0) {
            // goto LABEL_580;
        }
        v761 = v761.put(v762);
        if (NativeSupport.hasException()) {
            // goto LABEL_582;
        }
        if (kz.class == 0) {
            // goto LABEL_582;
        }
        if (kz.class == 0) {
            // goto LABEL_582;
        }
        v463 = env;
        if (kz.A == 0) {
            // goto LABEL_632;
        }
        v761 = NativeSupport.raw(a1, kz.class, kz.A);
        if (NativeSupport.hasException()) {
            // label LABEL_582:
            v578 = NativeSupport.exceptionOccurred();
            // label LABEL_633:
            v104 = env;
            if (IllegalStateException.class == 0) {
                // goto LABEL_740;
            }
            if ((NativeSupport.raw(a1, v578, IllegalStateException.class)) == 0) {
                // goto LABEL_86;
            }
            // goto LABEL_635;
        }
        v762.m512i_i64[0] = v761;
        v762.m512i_i64[1] = arg0[3];
        if (v761 == 0) {
            // label LABEL_580:
            v463 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_582;
            // label LABEL_632:
            v578 = NativeSupport.raw(a1);
            // goto LABEL_633;
        }
        v761 = v761.put(v762);
        if (NativeSupport.hasException()) {
            // goto LABEL_582;
        }
        if (v32 != 0) {
            return;
        }
        v762.m512i_i64[0] = v20;
        if (((int)(NativeSupport.raw(31519, v760))) != 0) {
            // goto LABEL_507;
        }
        if (Object.class == 0) {
            // goto LABEL_520;
        }
        if (lookup == 0) {
            // goto LABEL_520;
        }
        v470 = Object.lookup();
        // goto LABEL_520;
        v472 = env;
        if (Class.class == 0) {
            // goto LABEL_585;
        }
        v473 = NativeSupport.raw(a1, 3, Class.class, 0);
        v472 = env;
        // label LABEL_585:
        v521 = NativeSupport.raw(a1);
        // goto LABEL_586;
        NativeSupport.raw(a1, v473, 2, v476);
        if (methodType == 0) {
            // goto LABEL_520;
        }
        v480 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_520;
        }
        // goto LABEL_520;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_520;
        }
        v482 = env;
        if (self.findStatic == 0) {
            v521 = NativeSupport.raw(a1);
            // goto LABEL_586;
        }
        NativeSupport.raw(a1, aBxes);
        v470.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_520;
        }
        if (Boolean.class == 0) {
            // goto LABEL_520;
        }
        v488 = env;
        if (Boolean.TYPE == 0) {
            // label LABEL_584:
            v521 = NativeSupport.raw(a1);
            // goto LABEL_586;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v472 = env;
        if (Class.class == 0) {
            // goto LABEL_585;
        }
        v490 = NativeSupport.raw(a1, 2, Class.class, 0);
        if (Long.class == 0) {
            // label LABEL_520:
            v521 = NativeSupport.exceptionOccurred();
            // label LABEL_586:
            v580 = env;
            if (IllegalStateException.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_672;
            }
            if ((NativeSupport.raw(a1, v521, IllegalStateException.class)) == 0) {
                v582 = v521 instanceof IllegalStateException;
                // label LABEL_655:
                if (v582 == 0) {
                    // goto LABEL_86;
                }
                // label LABEL_699:
                // label LABEL_700:
                v762.m512i_i64[0] = 0x8456DAC9D7054521;
                v762.m512i_i64[1] = v20;
                if (((int)(NativeSupport.raw(31521, v760))) == 0) {
                    v699 = Object.lookup();
                    return;
                    v701 = new Class[3];
                    v701[0] = MethodHandles.Lookup.class;
                    v701[1] = String.class;
                    v701[2] = MethodType.class;
                    v708 = MethodType.methodType();
                    return;
                    v699.findStatic();
                    return;
                    v713 = new Class[3];
                    v713[0] = Object.class;
                    v713[1] = Long.TYPE;
                    v713[2] = Long.TYPE;
                    v722 = MethodType.methodType();
                    v724 = new Object[3];
                    v724[0] = v699;
                    v724[1] = "v";
                    v724[2] = v722;
                    v760 = InternalUtil.invokeMethodHandle();
                    v760 = InternalUtil.spreadOf();
                    v730 = NewGlobalRef(v760);
                    v760 = sub_46EF4360ED20(a1, 31521, v730);
                }
                v732 = new Object[3];
                v732[0] = v521;
                v737 = Long.valueOf();
                v732[1] = v737;
                v738 = Long.valueOf();
                v732[2] = v738;
                v534 = InternalUtil.invokeSpread();
                // goto LABEL_737;
            }
            // label LABEL_635:
            v762.m512i_i64[0] = 0x8456DAC9D7054521;
            v762.m512i_i64[1] = v20;
            if (((int)(NativeSupport.raw(31520, v760))) != 0) {
                // goto LABEL_678;
            }
            if (Object.class == 0) {
                // goto LABEL_695;
            }
            if (lookup == 0) {
                // goto LABEL_695;
            }
            v639 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_650;
            }
            // goto LABEL_695;
            v641 = env;
            if (Class.class == 0) {
                // goto LABEL_692;
            }
            v642 = NativeSupport.raw(a1, 3, Class.class, 0);
            v641 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_692;
            }
            NativeSupport.raw(a1, v642, 0, MethodHandles.Lookup.class);
            v641 = env;
            if (String.class == 0) {
                // goto LABEL_692;
            }
            NativeSupport.raw(a1, v642, 1, String.class);
            v641 = env;
            if (MethodType.class == 0) {
                // goto LABEL_692;
            }
            NativeSupport.raw(a1, v642, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // label LABEL_695:
                v694 = NativeSupport.exceptionOccurred();
                // goto LABEL_697;
            }
            v649 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_650;
            }
            // goto LABEL_650;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_650;
            }
            v651 = env;
            if (self.findStatic == 0) {
                v654 = NativeSupport.raw(a1);
                // goto LABEL_653;
            }
            v754 = NativeSupport.raw(a1, aBxes);
            v639.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_650:
                v654 = NativeSupport.exceptionOccurred();
                // label LABEL_653:
                v104 = env;
                if (IllegalStateException.class == 0) {
                    // goto LABEL_740;
                }
                v582 = NativeSupport.raw(a1, v654, IllegalStateException.class);
                // goto LABEL_655;
            }
            v659 = env;
            v660 = NativeSupport.raw(a1, 3, Class.class, 0, v754, v649, MethodHandles.Lookup.class);
            v659 = env;
            NativeSupport.raw(a1, v660, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_670;
            }
            v665 = env;
            if (Long.TYPE == 0) {
                v678 = NativeSupport.raw(a1);
                // goto LABEL_675;
            }
            v667 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v660[1] = v667;
            v660[2] = Long.TYPE;
            // label LABEL_670:
            // label LABEL_675:
            if ((v678 instanceof IllegalStateException) == 0) {
                // goto LABEL_171;
            }
            // goto LABEL_700;
            v659 = env;
            v672 = NativeSupport.raw(a1, 3, Object.class, 0, v660);
            v672[0] = v639;
            v672[1] = "v";
            v672[2] = v670;
            if (InternalUtil.class == 0) {
                // goto LABEL_670;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_670;
            }
            v760 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_670;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_670;
            }
            v760 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_670;
            }
            v680 = NewGlobalRef(v760);
            v760 = sub_46EF4360ED20(a1, 31520, v680);
            // label LABEL_678:
            v641 = env;
            v682 = NativeSupport.raw(a1, 3, Object.class, 0);
            v682[0] = v678;
            v688 = Long.valueOf();
            v682[1] = v688;
            v689 = Long.valueOf();
            v682[2] = v689;
            v693 = InternalUtil.invokeSpread();
            if (v693 != 0) {
                Throw();
            } else {
                v696 = env;
                if (NullPointerException.class == 0) {
                    v694 = NativeSupport.raw(a1);
                    // goto LABEL_697;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_695;
            // label LABEL_692:
            v694 = NativeSupport.raw(a1);
            // label LABEL_697:
            v104 = env;
            if (IllegalStateException.class == 0) {
                // goto LABEL_740;
            }
            if ((NativeSupport.raw(a1, v694, IllegalStateException.class)) == 0) {
                // goto LABEL_86;
            }
            // goto LABEL_699;
            v678 = NativeSupport.raw(a1);
            // goto LABEL_675;
            v47 = NativeSupport.exceptionOccurred();
            // label LABEL_672:
            // goto LABEL_86;
        }
        v488 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_584;
        }
        v495 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v490[0] = v495;
        v490[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_520;
        }
        v498 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_520;
        }
        v472 = env;
        if (Object.class == 0) {
            // goto LABEL_585;
        }
        v500 = NativeSupport.raw(a1, 3, Object.class, 0, v490, v480);
        v500[0] = v470;
        v500[1] = "v";
        v500[2] = v498;
        if (InternalUtil.class == 0) {
            // goto LABEL_520;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_520;
        }
        v760 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_520;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_520;
        }
        v760 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_520;
        }
        v506 = NewGlobalRef(v760);
        v760 = sub_46EF4360ED20(a1, 31519, v506);
        // label LABEL_507:
        v472 = env;
        if (Object.class == 0) {
            // goto LABEL_585;
        }
        v508 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_520;
        }
        if (Long.class == 0) {
            // goto LABEL_520;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_520;
        }
        v514 = Long.valueOf();
        v508[0] = v514;
        if (NativeSupport.hasException()) {
            // goto LABEL_520;
        }
        v515 = Long.valueOf();
        v508[1] = v515;
        if (NativeSupport.hasException()) {
            // goto LABEL_520;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_520;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_520;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_520;
        }
        v519 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_520;
        }
        if (Boolean.class == 0) {
            // goto LABEL_520;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_520;
        }
        v761 = (int)(v519.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_520;
        }
        v761 = v761 == 0;
        v762.m512i_i64[0] = 0x84565F20E39936A0;
        v762.m512i_i64[1] = v20;
        if (((int)(NativeSupport.raw(31522, v760))) == 0) {
            v584 = Object.lookup();
            return;
            v586 = new Class[3];
            v586[0] = MethodHandles.Lookup.class;
            v586[1] = String.class;
            v586[2] = MethodType.class;
            v593 = MethodType.methodType();
            return;
            v584.findStatic();
            v601 = new Class[3];
            v601[0] = Boolean.TYPE;
            v601[1] = Long.TYPE;
            v601[2] = Long.TYPE;
            v613 = MethodType.methodType();
            v615 = new Object[3];
            v615[0] = v584;
            v615[1] = "v";
            v615[2] = v613;
            v760 = InternalUtil.invokeMethodHandle();
            v760 = InternalUtil.spreadOf();
            v621 = NewGlobalRef(v760);
            v760 = sub_46EF4360ED20(a1, 31522, v621);
        }
        v623 = new Object[3];
        v627 = Boolean.valueOf();
        v623[0] = v627;
        v632 = Long.valueOf();
        v623[1] = v632;
        v633 = Long.valueOf();
        v623[2] = v633;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3bcf8a30  (([Ljava/lang/Object;)Lcom/mojang/blaze3d/vulkan/glsl/IntermediaryShaderModule;)
    // lift confidence: low
    static IntermediaryShaderModule P(Object[] arg0) {
            byte v12;
            long v19;
            long v21;
            long v26;
            long v27;
            long v31;
            long v36;
            byte v39;
            byte v48;
            long v52;
            long v53;
            long v57;
            long v63;
            long v65;
            long v68;
            long v74;
            long v77;
            long v83;
            long v86;
            long v88;
            long v94;
            long v99;
            long v100;
            long v103;
            long v106;
            long v112;
            long v113;
            long v117;
            byte v118;
            long v120;
            long v121;
            long v123;
            long v130;
            long v136;
            long v137;
            long v142;
            long v144;
            long v147;
            long v149;
            long v155;
            long v157;
            long v159;
            long v164;
            long v165;
            long v169;
            long v170;
            long v174;
            long v176;
            long v183;
            long v188;
            long v197;
            long v199;
            long v205;
            long v207;
            long v210;
            long v212;
            long v216;
            long v217;
            long v218;
            long v219;
            long v220;

        v220 = 0;
        if (arg0 == 0) {
            // goto LABEL_170;
        }
        if (arg0.length <= 0) {
            // label LABEL_6:
            // goto LABEL_171;
        }
        if ((arg0[0] instanceof Identifier) == 0) {
            // label LABEL_68:
            // label LABEL_69:
            // goto LABEL_171;
        }
        v220 = 2;
        if (arg0.length <= 2) {
            // goto LABEL_6;
        }
        v12 = arg0[2] instanceof Long;
        if (v12 == 0) {
            // goto LABEL_70;
        }
        if (arg0[2] == 0) {
            // label LABEL_170:
            // label LABEL_171:
            return null;
        }
        v219 = arg0[2].longValue();
        v19 = kz.a ^ v219;
        if (((int)(NativeSupport.raw(31523, v217))) == 0) {
            v63 = Object.lookup();
            return null;
            v65 = new Class[3];
            v68 = env;
            NativeSupport.raw(a1, v65, 0, MethodHandles.Lookup.class);
            v65[1] = String.class;
            v65[2] = MethodType.class;
            v74 = MethodType.methodType();
            v216 = v63.findStatic();
            return null;
            v77 = new Class[2];
            v83 = GetStaticObjectField(Long.class);
            v77[0] = v83;
            v77[1] = Long.TYPE;
            v86 = MethodType.methodType();
            v88 = new Object[3];
            v88[0] = v63;
            v88[1] = "v";
            v88[2] = v86;
            v217 = InternalUtil.invokeMethodHandle();
            v217 = InternalUtil.spreadOf();
            v94 = NewGlobalRef(v217);
            v217 = sub_46EF4360ED20(a1, 31523, v94);
        }
        v21 = new Object[2];
        v26 = Long.valueOf();
        v21[0] = v26;
        v27 = Long.valueOf();
        v21[1] = v27;
        v31 = InternalUtil.invokeSpread();
        v36 = new DI();
        if (v36 == 0) {
            return null;
        }
        if ((1 >= arg0.length) || (1 < 0)) {
            // goto LABEL_6;
        }
        v39 = arg0[1] instanceof ShaderType;
        if (v39 == 0) {
            // label LABEL_70:
            // goto LABEL_69;
        }
        if (v36 == 0) {
            // goto LABEL_170;
        }
        super.<init>(arg0[0]);
        if (kz.S == 0) {
            // goto LABEL_170;
        }
        v219 = kz.S.get(v36);
        if ((v219 instanceof IntermediaryShaderModule) == 0) {
            // goto LABEL_68;
        }
        if ((v31 == 0) || (v219 == 0)) {
            return null;
        }
        v219 = 3;
        if ((((int)v219) >= arg0.length) || (((int)v219) < 0)) {
            // label LABEL_99:
            v99 = env;
            if (ArrayIndexOutOfBoundsException.class == 0) {
                v100 = NativeSupport.raw(a1);
                // label LABEL_103:
                v103 = env;
                if (IllegalStateException.class != 0) {
                    if ((NativeSupport.raw(a1, v100, IllegalStateException.class)) == 0) {
                        v118 = v100 instanceof IllegalStateException;
                        // goto LABEL_156;
                    }
                    if (((int)(NativeSupport.raw(31525, v217))) != 0) {
                        // label LABEL_106:
                        v57 = env;
                        v106 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v106[0] = v100;
                        if (Long.class == 0) {
                            // goto LABEL_125;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_125;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_125;
                        }
                        v112 = Long.valueOf();
                        v106[1] = v112;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_125;
                        }
                        v113 = Long.valueOf();
                        v106[2] = v113;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_125;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_125;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_125;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_125;
                        }
                        v117 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_125;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_125;
                        }
                        if (v117 != 0) {
                            // goto LABEL_118;
                        }
                        // label LABEL_206:
                        v207 = env;
                        if (NullPointerException.class == 0) {
                            v121 = NativeSupport.raw(a1);
                            // goto LABEL_154;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_125;
                        // label LABEL_153:
                        v121 = NativeSupport.raw(a1);
                        // goto LABEL_154;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_125;
                    }
                    if (lookup == 0) {
                        // goto LABEL_125;
                    }
                    v120 = Object.lookup();
                    // goto LABEL_125;
                    v57 = env;
                    if (Class.class == 0) {
                        // goto LABEL_153;
                    }
                    v123 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v57 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_153;
                    }
                    NativeSupport.raw(a1, v123, 0, MethodHandles.Lookup.class);
                    v57 = env;
                    if (String.class == 0) {
                        // goto LABEL_153;
                    }
                    NativeSupport.raw(a1, v123, 1, String.class);
                    v57 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_153;
                    }
                    NativeSupport.raw(a1, v123, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_125;
                    }
                    v130 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_125;
                    }
                    // goto LABEL_125;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_125;
                    }
                    v52 = env;
                    if (self.findStatic == 0) {
                        // label LABEL_205:
                        v121 = NativeSupport.raw(a1);
                        // goto LABEL_154;
                    }
                    v212 = NativeSupport.raw(a1, aBxes);
                    v120.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_125;
                    }
                    v136 = env;
                    v137 = NativeSupport.raw(a1, 3, Class.class, 0, v212, v130);
                    v136 = env;
                    NativeSupport.raw(a1, v137, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_152;
                    }
                    v142 = env;
                    if (Long.TYPE == 0) {
                        v155 = NativeSupport.raw(a1);
                        // goto LABEL_212;
                    }
                    v144 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v137[1] = v144;
                    v137[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_152;
                    }
                    v147 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_152;
                    }
                    v136 = env;
                    v149 = NativeSupport.raw(a1, 3, Object.class, 0, v137);
                    v149[0] = v120;
                    v149[1] = "v";
                    v149[2] = v147;
                    v217 = InternalUtil.invokeMethodHandle();
                    v217 = InternalUtil.spreadOf();
                    v210 = NewGlobalRef(v217);
                    v217 = sub_46EF4360ED20(a1, 31525, v210);
                    // goto LABEL_106;
                    // label LABEL_152:
                    v155 = NativeSupport.exceptionOccurred();
                    // label LABEL_212:
                    if ((v155 instanceof IllegalStateException) == 0) {
                        v170 = env;
                        // goto LABEL_204;
                    }
                    // goto LABEL_158;
                    v155 = NativeSupport.raw(a1);
                    // goto LABEL_212;
                    NativeSupport.exceptionOccurred();
                } else {
                    NativeSupport.raw(a1);
                }
                // label LABEL_203:
                v170 = env;
                // goto LABEL_204;
            }
            NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
            // label LABEL_101:
            v100 = NativeSupport.exceptionOccurred();
            // goto LABEL_103;
        }
        v218 = arg0[v219];
        if (ShaderDefines.class == 0) {
            // goto LABEL_101;
        }
        v48 = v218 instanceof ShaderDefines;
        if (v48 == 0) {
            // goto LABEL_99;
        }
        if (ShaderDefines.class == 0) {
            // goto LABEL_101;
        }
        if (self.isEmpty == 0) {
            // goto LABEL_101;
        }
        if (v218 == 0) {
            // goto LABEL_99;
        }
        v218 = (int)(v218.isEmpty());
        if (NativeSupport.hasException()) {
            // goto LABEL_101;
        }
        if (((int)v218) != 0) {
            return null;
        }
        v52 = env;
        if (IllegalArgumentException.class == 0) {
            // goto LABEL_205;
        }
        v53 = NativeSupport.raw(a1, IllegalArgumentException.class);
        if (v53 == 0) {
            // goto LABEL_125;
        }
        if (String.class == 0) {
            // goto LABEL_125;
        }
        if (String.class == 0) {
            // goto LABEL_125;
        }
        v57 = env;
        if (String.valueOf == 0) {
            // goto LABEL_153;
        }
        v220 = NativeSupport.raw(a1, String.class, String.valueOf, arg0[0]);
        if (IllegalArgumentException.class == 0) {
            // goto LABEL_125;
        }
        if (IllegalArgumentException.class == 0) {
            // goto LABEL_125;
        }
        if (self. >= init>) {
            // goto LABEL_125;
        }
        if (v53 == 0) {
            // goto LABEL_206;
        }
        super.<init>(&0);
        // label LABEL_118:
        Throw(v53);
        // label LABEL_125:
        v121 = NativeSupport.exceptionOccurred();
        // label LABEL_154:
        v157 = env;
        if (IllegalStateException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_203;
        }
        v118 = NativeSupport.raw(a1, v121, IllegalStateException.class);
        // label LABEL_156:
        if (v118 == 0) {
            // goto LABEL_203;
        }
        // label LABEL_158:
        if (((int)(NativeSupport.raw(31527, v217))) == 0) {
            v174 = Object.lookup();
            return null;
            v176 = new Class[3];
            v176[0] = MethodHandles.Lookup.class;
            v176[1] = String.class;
            v176[2] = MethodType.class;
            v183 = MethodType.methodType();
            return null;
            v174.findStatic();
            return null;
            v188 = new Class[3];
            v188[0] = Object.class;
            v188[1] = Long.TYPE;
            v188[2] = Long.TYPE;
            v197 = MethodType.methodType();
            v199 = new Object[3];
            v199[0] = v174;
            v199[1] = "v";
            v199[2] = v197;
            v217 = InternalUtil.invokeMethodHandle();
            v217 = InternalUtil.spreadOf();
            v205 = NewGlobalRef(v217);
            v217 = sub_46EF4360ED20(a1, 31527, v205);
        }
        v159 = new Object[3];
        v159[0] = v121;
        v164 = Long.valueOf();
        v159[1] = v164;
        v165 = Long.valueOf();
        v159[2] = v165;
        v169 = InternalUtil.invokeSpread();
        if (v169 != 0) {
            v170 = env;
            // label LABEL_204:
            NativeSupport.raw(a1);
            return null;
        }
        // goto LABEL_170;
    }

    // native EA: 0x46ef3bcfaf00  (([Ljava/lang/Object;)Ljava/lang/String;)
    // lift confidence: medium
    static String Q(Object[] arg0) {
            long v16;

        if (arg0 == 0) {
            // goto LABEL_13;
        }
        if (arg0.length <= 0) {
            // goto LABEL_15;
        }
        if (kz.A != 0) {
            v16 = kz.A.get(arg0[0]);
            if ((String.class == 0) || ((v16 instanceof String) != 0)) {
                return null;
            }
            // label LABEL_15:
            return null;
        }
        // label LABEL_13:
        // goto LABEL_15;
    }

    // native EA: 0x46ef3bcfb130  (([Ljava/lang/Object;)V)
    // lift confidence: medium
    static void m(Object[] arg0) {
        if (kz.S == 0) {
            // goto LABEL_16;
        }
        kz.S.clear();
        if (kz.A != 0) {
            kz.A.clear();
            CNE.P();
        } else {
            // label LABEL_16:
        }
    }

    // native EA: 0x46ef3bcfb400  (([Ljava/lang/Object;)Ljava/util/List;)
    // lift confidence: low
    private static List s(Object[] arg0) {
            byte v7;
            long v18;
            long v20;
            long v25;
            long v26;
            long v30;
            long v33;
            int v38;
            int v40;
            long v53;
            long v55;
            long v58;
            long v64;
            long v67;
            long v73;
            long v76;
            long v78;
            long v84;
            long v86;
            long v87;
            long v90;
            long v92;
            long v97;
            long v98;
            long v102;
            long v105;
            long v107;
            long v114;
            long v119;
            long v128;
            long v130;
            long v136;
            long v143;
            long v144;
            long v145;
            long v147;
            long v148;

        v145 = 0;
        if (arg0 == 0) {
            // label LABEL_107:
            // label LABEL_108:
            // goto LABEL_110;
        }
        if (arg0.length <= 0) {
            // goto LABEL_60;
        }
        if (Long.class == 0) {
            // goto LABEL_110;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_62:
            // goto LABEL_108;
        }
        if (Long.class == 0) {
            // goto LABEL_110;
        }
        if (self.longValue == 0) {
            // goto LABEL_110;
        }
        if (arg0[0] == 0) {
            // goto LABEL_107;
        }
        v144 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        v145 = 1;
        if (arg0 == 0) {
            // goto LABEL_107;
        }
        if ((((int)v145) >= arg0.length) || (((int)v145) < 0)) {
            // label LABEL_60:
            // goto LABEL_108;
        }
        v144 = arg0[v145];
        if (CJG.class == 0) {
            // goto LABEL_110;
        }
        if ((v144 instanceof CJG) == 0) {
            // goto LABEL_62;
        }
        if (kz.class == 0) {
            // goto LABEL_110;
        }
        if (kz.a == 0) {
            // goto LABEL_110;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        v18 = kz.a ^ v144;
        if (((int)(NativeSupport.raw(31529, v147))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_110;
            }
            if (lookup == 0) {
                // goto LABEL_110;
            }
            v53 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
            // goto LABEL_110;
            if (Class.class == 0) {
                // goto LABEL_110;
            }
            v55 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_110;
            }
            v58 = env;
            NativeSupport.raw(a1, v55, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_110;
            }
            v55[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_110;
            }
            v55[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_110;
            }
            v64 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_110;
            }
            if (self.findStatic == 0) {
                // goto LABEL_110;
            }
            v148 = v53.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
            // goto LABEL_110;
            if (Class.class == 0) {
                // goto LABEL_110;
            }
            v67 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_110;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_110;
            }
            v73 = GetStaticObjectField(Long.class);
            v67[0] = v73;
            v67[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_110;
            }
            v76 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
            if (Object.class == 0) {
                // goto LABEL_110;
            }
            v78 = new Object[3];
            v78[0] = v53;
            v78[1] = "v";
            v78[2] = v76;
            if (InternalUtil.class == 0) {
                // goto LABEL_110;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_110;
            }
            v147 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_110;
            }
            v147 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
            v84 = NewGlobalRef(v147);
            v147 = sub_46EF4360ED20(a1, 31529, v84);
        }
        if (Object.class == 0) {
            // goto LABEL_110;
        }
        v20 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_110;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_110;
        }
        v25 = Long.valueOf();
        v20[0] = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        v26 = Long.valueOf();
        v20[1] = v26;
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_110;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_110;
        }
        v30 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        if (ArrayList.class == 0) {
            // goto LABEL_110;
        }
        v33 = new ArrayList();
        if (v33 == 0) {
            // goto LABEL_110;
        }
        if (CJG.class == 0) {
            // goto LABEL_110;
        }
        if (self.G == 0) {
            // goto LABEL_110;
        }
        if (v144 == 0) {
            // goto LABEL_107;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        if (self. >= init>) {
            // goto LABEL_110;
        }
        if (v33 == 0) {
            // goto LABEL_107;
        }
        super.<init>(v144.G());
        if (NativeSupport.hasException()) {
            // goto LABEL_110;
        }
        v143 = 0;
        if (CJG.class == 0) {
            // goto LABEL_110;
        }
        while (1) {
            if (self.G == 0) {
                // goto LABEL_110;
            }
            if (v144 == 0) {
                // goto LABEL_107;
            }
            v144 = v144.G();
            if (NativeSupport.hasException()) {
                // goto LABEL_110;
            }
            if (((int)v143) >= ((int)v144)) {
                if (List.class == 0) {
                    // goto LABEL_110;
                }
                if (List.copyOf == 0) {
                    // goto LABEL_110;
                }
                v143 = List.copyOf(v33);
                if (NativeSupport.hasException()) {
                    // goto LABEL_110;
                }
                // label LABEL_146:
                if (0 != 0) {
                    PopLocalFrame(v143);
                }
                return null;
            }
            if (v30 == 0) {
                // goto LABEL_146;
            }
            v145 = 1 - 1;
            if (CJG.class == 0) {
                // goto LABEL_92;
            }
            if (self.F == 0) {
                // goto LABEL_92;
            }
            if (v144 == 0) {
                break;
            }
            v144 = v144.F(v145);
            if (NativeSupport.hasException()) {
                // goto LABEL_92;
            }
            if (CJQ.class == 0) {
                // goto LABEL_92;
            }
            if (self.s == 0) {
                // goto LABEL_92;
            }
            if (v144 == 0) {
                break;
            }
            v144 = v144.s();
            if (NativeSupport.hasException()) {
                // goto LABEL_92;
            }
            if (List.class == 0) {
                // goto LABEL_92;
            }
            if (self.add == 0) {
                // goto LABEL_92;
            }
            if (v33 == 0) {
                break;
            }
            v143 = v33.add(v144);
            if (NativeSupport.hasException()) {
                // goto LABEL_92;
            }
            if (0 >= 0xFF) {
            } else {
                ++v40;
            }
            v143 = 1;
            v38 = 1 + 1;
            if (CJG.class == 0) {
                // goto LABEL_110;
            }
        }
        v86 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_92:
            v87 = NativeSupport.exceptionOccurred();
        } else {
            v87 = NativeSupport.raw(a1);
        }
        v90 = env;
        if (IllegalStateException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_114;
        }
        if ((NativeSupport.raw(a1, v87, IllegalStateException.class)) == 0) {
            // label LABEL_114:
            Throw(v87);
            // goto LABEL_110;
        }
        if (((int)(NativeSupport.raw(31534, v147))) != 0) {
            // goto LABEL_96;
        }
        v105 = Object.lookup();
        v107 = new Class[3];
        v107[0] = MethodHandles.Lookup.class;
        v107[1] = String.class;
        v107[2] = MethodType.class;
        v114 = MethodType.methodType();
        v105.findStatic();
        v119 = new Class[3];
        v119[0] = Object.class;
        v119[1] = Long.TYPE;
        v119[2] = Long.TYPE;
        v128 = MethodType.methodType();
        v130 = new Object[3];
        v130[0] = v105;
        v130[1] = "v";
        v130[2] = v128;
        v147 = InternalUtil.invokeMethodHandle();
        v147 = InternalUtil.spreadOf();
        v136 = NewGlobalRef(v147);
        v147 = sub_46EF4360ED20(a1, 31534, v136);
        // label LABEL_96:
        v92 = new Object[3];
        v92[0] = v87;
        v97 = Long.valueOf();
        v92[1] = v97;
        v98 = Long.valueOf();
        v92[2] = v98;
        v102 = InternalUtil.invokeSpread();
        if (v102 == 0) {
            // goto LABEL_107;
        }
        Throw();
        // label LABEL_110:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3bcfce40  (([Ljava/lang/Object;)[I)
    // lift confidence: low
    private static int[] Z(Object[] arg0) {
            byte v7;
            long v16;
            long v18;
            long v23;
            long v24;
            long v28;
            long v30;
            int v32;
            int v37;
            int v44;
            long v52;
            long v55;
            long v60;
            long v64;
            long v70;
            long v73;
            long v75;
            long v81;
            long v89;
            long v90;
            long v93;
            long v95;
            long v100;
            long v101;
            long v105;
            long v107;
            long v109;
            long v116;
            long v121;
            long v124;
            long v133;
            long v135;
            long v141;
            Object[] v145 = new Object[4];
            long v152;
            long v155;
            long v156;
            long v157;
            long v158;
            long v159;

        v159 = 0;
        if (arg0 == 0) {
            // label LABEL_55:
            // goto LABEL_59;
        }
        if (arg0.length <= 0) {
            // goto LABEL_56;
        }
        if (Long.class == 0) {
            // goto LABEL_61;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_58:
            // label LABEL_59:
            // goto LABEL_61;
        }
        if (Long.class == 0) {
            // goto LABEL_61;
        }
        if (self.longValue == 0) {
            // goto LABEL_61;
        }
        if (arg0[0] == 0) {
            // goto LABEL_55;
        }
        v158 = arg0[0].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_61;
        }
        v159 = 1;
        if (arg0 == 0) {
            // goto LABEL_55;
        }
        if (((int)v159) >= arg0.length) {
            // label LABEL_56:
            // goto LABEL_59;
        }
        v158 = arg0[v159];
        if (CJG.class == 0) {
            // goto LABEL_61;
        }
        if ((v158 instanceof CJG) == 0) {
            // goto LABEL_58;
        }
        if (kz.class == 0) {
            // goto LABEL_61;
        }
        if (kz.a == 0) {
            // goto LABEL_61;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_61;
        }
        v16 = kz.a ^ v158;
        if (((int)(NativeSupport.raw(31536, v156))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_61;
            }
            if (lookup == 0) {
                // goto LABEL_61;
            }
            v155 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_61;
            }
            // goto LABEL_61;
            if (Class.class == 0) {
                // goto LABEL_61;
            }
            v52 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_61;
            }
            v55 = env;
            NativeSupport.raw(a1, v52, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_61;
            }
            v52[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_61;
            }
            v52[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_61;
            }
            v60 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_61;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_61;
            }
            if (self.findStatic == 0) {
                // goto LABEL_61;
            }
            v155 = v155.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_61;
            }
            // goto LABEL_61;
            if (Class.class == 0) {
                // goto LABEL_61;
            }
            v64 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_61;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_61;
            }
            v70 = GetStaticObjectField(Long.class);
            v64[0] = v70;
            v64[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_61;
            }
            v73 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_61;
            }
            if (Object.class == 0) {
                // goto LABEL_61;
            }
            v75 = new Object[3];
            v75[0] = v155;
            v75[1] = "v";
            v75[2] = v73;
            if (InternalUtil.class == 0) {
                // goto LABEL_61;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_61;
            }
            v156 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_61;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_61;
            }
            v156 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_61;
            }
            v81 = NewGlobalRef(v156);
            v156 = sub_46EF4360ED20(a1, 31536, v81);
        }
        if (Object.class == 0) {
            // goto LABEL_61;
        }
        v18 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_61;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_61;
        }
        v23 = Long.valueOf();
        v18[0] = v23;
        if (NativeSupport.hasException()) {
            // goto LABEL_61;
        }
        v24 = Long.valueOf();
        v18[1] = v24;
        if (NativeSupport.hasException()) {
            // goto LABEL_61;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_61;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_61;
        }
        v28 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_61;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_61;
        }
        if (CJG.class == 0) {
            // goto LABEL_61;
        }
        if (self.G == 0) {
            // goto LABEL_61;
        }
        if (v158 == 0) {
            // goto LABEL_55;
        }
        v158 = v158.G();
        if (NativeSupport.hasException()) {
            // goto LABEL_61;
        }
        if (((int)v158) < 0) {
            sub_46EF43746ED0(stack, (int)v158);
            if (v145[3] >= 0x10) {
            }
            NativeSupport.raw(stack);
            // goto LABEL_61;
        }
        v30 = new int[0];
        if (v30 == 0) {
            // goto LABEL_61;
        }
        v157 = 0;
        v32 = -(v16 != 1);
        if (v16 <= 0) {
        }
        v152 = 1;
        while (1) {
            v155 = 0;
            v158 = v30.length;
            if (((int)v157) >= ((int)v158)) {
                // label LABEL_97:
                if (0 != 0) {
                    PopLocalFrame(v30);
                }
                return null;
            }
            v158 = (int)v152;
            if (v16 <= 0) {
                // goto LABEL_51;
            }
            if (v28 == 0) {
                // goto LABEL_97;
            }
            v158 = 0;
            if (CJG.class == 0) {
                // goto LABEL_103;
            }
            if (self.F == 0) {
                // goto LABEL_103;
            }
            if (v158 == 0) {
                // goto LABEL_95;
            }
            v159 = v158.F(0);
            if (NativeSupport.hasException()) {
                // goto LABEL_103;
            }
            if (CJQ.class == 0) {
                // goto LABEL_103;
            }
            if (self.Q == 0) {
                // goto LABEL_103;
            }
            if (v159 == 0) {
                // goto LABEL_95;
            }
            v159 = v159.Q();
            if (NativeSupport.hasException()) {
                // goto LABEL_103;
            }
            if (v30 == 0) {
                // label LABEL_95:
                // goto LABEL_101;
            }
            if ((((int)v158) >= v30.length) || (((int)v158) < 0)) {
                break;
            }
            NativeSupport.setIntArrayRegion(v30, (int)v158, 1, v159);
            ++v37;
            // label LABEL_51:
            v44 = v155 + 1;
            if (((int)(v155 + 1)) >= 0x100) {
        }
            v157 = 0;
            if (v30 == 0) {
                // goto LABEL_55;
            }
        }
        // label LABEL_101:
        v89 = env;
        if (ArrayIndexOutOfBoundsException.class != 0) {
            NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
            // label LABEL_103:
            v90 = NativeSupport.exceptionOccurred();
        } else {
            v90 = NativeSupport.raw(a1);
        }
        v93 = env;
        if (IllegalStateException.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_119;
        }
        if ((NativeSupport.raw(a1, v90, IllegalStateException.class)) == 0) {
            // label LABEL_119:
            Throw(v90);
            // goto LABEL_61;
        }
        if (((int)(NativeSupport.raw(31537, v156))) != 0) {
            // goto LABEL_107;
        }
        v107 = Object.lookup();
        v109 = new Class[3];
        v109[0] = MethodHandles.Lookup.class;
        v109[1] = String.class;
        v109[2] = MethodType.class;
        v116 = MethodType.methodType();
        v107.findStatic();
        v121 = new Class[3];
        v124 = env;
        NativeSupport.raw(a1, v121, 0, Object.class);
        v121[1] = Long.TYPE;
        v121[2] = Long.TYPE;
        v133 = MethodType.methodType();
        v135 = new Object[3];
        v135[0] = v107;
        v135[1] = "v";
        v135[2] = v133;
        v156 = InternalUtil.invokeMethodHandle();
        v156 = InternalUtil.spreadOf();
        v141 = NewGlobalRef(v156);
        v156 = sub_46EF4360ED20(a1, 31537, v141);
        // label LABEL_107:
        v95 = new Object[3];
        v95[0] = v90;
        v100 = Long.valueOf();
        v95[1] = v100;
        v101 = Long.valueOf();
        v95[2] = v101;
        v105 = InternalUtil.invokeSpread();
        if (v105 == 0) {
            // goto LABEL_55;
        }
        Throw();
        // label LABEL_61:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3bcfe690  ((Ljava/lang/IllegalStateException;)Ljava/lang/IllegalStateException;)
    // lift confidence: high
    private static IllegalStateException a(IllegalStateException arg0) {
        return arg0;
    }

    // native EA: 0x46ef3bcfe6a0  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3bcfee30  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x5DEE;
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
        if (kz.class == 0) {
            // goto LABEL_186;
        }
        if (kz.c == 0) {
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
        if (kz.c == 0) {
            // goto LABEL_183;
        }
        v129 = kz.c.get(v9);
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
        if (kz.class == 0) {
            // goto LABEL_23;
        }
        if (kz.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (kz.d == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, kz.class, kz.d);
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
        if (((int)(NativeSupport.raw(31541, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 31541, v84);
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
        if (((int)(NativeSupport.raw(31542, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 31542, v108);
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
                    v129 = NativeSupport.raw(a1, kz.class, kz.d);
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
                                    if (kz.b == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= kz.b.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(31544, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 31544, v112);
                                    }
                                    if (kz.b[0] == 0) {
                                        break;
                                    }
                                    v129 = kz.b[0].getBytes(v106);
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
                                    v129 = kz.a(v129);
                                    if (kz.c == 0) {
                                        break;
                                    }
                                    v129 = kz.c.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(31543, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x7A006B002F0061);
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
                v30 = sub_46EF4360ED20(a1, 31543, v58);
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

    // native EA: 0x46ef3bd00b30  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef3bd00c30  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = kz.a(v67);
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

    // native EA: 0x46ef3bd01770  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (kz.class == 0) {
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
        if (kz.class == 0) {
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
        if (((int)(NativeSupport.raw(31545, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 31545, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(31546, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 31546, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(31547, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 31547, v82);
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
            super.<init>(v89, kz.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef3bd02920  ((JJ)I)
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
        if (kz.class == 0) {
            // goto LABEL_138;
        }
        if (kz.f == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (kz.f == 0) {
            // goto LABEL_135;
        }
        if (v6 >= kz.f.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (kz.f[0] != 0) {
            // goto LABEL_7;
        }
        if (kz.class == 0) {
            // goto LABEL_138;
        }
        if (kz.e == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (kz.e == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= kz.e.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((kz.e[0] != 0) && ((kz.e[0] instanceof String) != 0)) {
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
                    v62 = ((-6) + ((v5 >> 35) & 0x7F)) + ((((-6) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = kz.e[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (kz.e[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = kz.e[0].toCharArray();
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
                        if (kz.class == 0) {
                            break;
                        }
                        if (kz.f == 0) {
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
                        if (kz.f == 0) {
                            // goto LABEL_135;
                        }
                        kz.f[(int)v6] = v50;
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

    // native EA: 0x46ef3bd037e0  (()V)
    // lift confidence: low
    private static void a() {
            long v31;
            long v33;
            long v35;
            long v37;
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
            long v69;
            long v70;
            long v71;
            long v72;
            long v73;
            long v74;
            long v75;
            long v76;
            long v77;
            long v78;
            long v79;
            long v80;
            Object[] v81 = new Object[13];
            Object[] v85 = new Object[3];
            Object[] v87 = new Object[4];
            Object[] v89 = new Object[5];
            Object[] v91 = new Object[7];
            Object[] v94 = new Object[8];
            Object[] v97 = new Object[4];
            Object[] v98 = new Object[6];
            Object[] v99 = new Object[13];

        if (((int)(NativeSupport.raw(31548, v80))) != 0) {
            if (kz.e == 0) {
                // goto LABEL_59;
            }
        } else {
            __rdtsc();
            v31 = NativeSupport.newString(&0x140068004E0004);
            v80 = v31.intern();
            v33 = NewGlobalRef(v80);
            v80 = sub_46EF4360ED20(env, 31548, v33);
            if (kz.e == 0) {
                // goto LABEL_59;
            }
        }
        kz.e[0] = v80;
        kz.e[1] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(31549, v79))) != 0) {
            if (kz.f == 0) {
                // goto LABEL_59;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v35 = NativeSupport.newString(stack);
            v79 = v35.intern();
            v37 = NewGlobalRef(v79);
            v79 = sub_46EF4360ED20(env, 31549, v37);
            if (kz.f == 0) {
                // goto LABEL_59;
            }
        }
        kz.f[1] = v79;
        kz.e[2] = Void.TYPE;
        if (((int)(NativeSupport.raw(31550, v78))) != 0) {
            if (kz.f != 0) {
                // goto LABEL_27;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v38 = NativeSupport.newString(stack);
            v78 = v38.intern();
            v40 = NewGlobalRef(v78);
            v78 = sub_46EF4360ED20(env, 31550, v40);
            if (kz.f != 0) {
                // label LABEL_27:
                kz.f[2] = v78;
                if (((int)(NativeSupport.raw(31551, v77))) != 0) {
                } else {
                    __rdtsc();
                    v41 = NativeSupport.newString(&0x7100330025005F);
                    v77 = v41.intern();
                    v43 = NewGlobalRef(v77);
                    v77 = sub_46EF4360ED20(env, 31551, v43);
                }
                kz.e[3] = v77;
                if (((int)(NativeSupport.raw(31552, v76))) != 0) {
                } else {
                    __rdtsc();
                    v44 = NativeSupport.newString(stack);
                    v76 = v44.intern();
                    v46 = NewGlobalRef(v76);
                    v76 = sub_46EF4360ED20(env, 31552, v46);
                }
                kz.e[4] = v76;
                if (((int)(NativeSupport.raw(31553, v75))) != 0) {
                } else {
                    __rdtsc();
                    v47 = NativeSupport.newString(&0x150078000C006B);
                    v75 = v47.intern();
                    v49 = NewGlobalRef(v75);
                    v75 = sub_46EF4360ED20(env, 31553, v49);
                }
                kz.e[5] = v75;
                if (((int)(NativeSupport.raw(31554, v74))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v50 = NativeSupport.newString(stack);
                    v74 = v50.intern();
                    v52 = NewGlobalRef(v74);
                    v74 = sub_46EF4360ED20(env, 31554, v52);
                }
                kz.e[6] = v74;
                if (((int)(NativeSupport.raw(31555, v73))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v53 = NativeSupport.newString(stack);
                    v73 = v53.intern();
                    v55 = NewGlobalRef(v73);
                    v73 = sub_46EF4360ED20(env, 31555, v55);
                }
                kz.e[7] = v73;
                if (((int)(NativeSupport.raw(31556, v72))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v56 = NativeSupport.newString(stack);
                    v72 = v56.intern();
                    v58 = NewGlobalRef(v72);
                    v72 = sub_46EF4360ED20(env, 31556, v58);
                }
                kz.e[8] = v72;
                if (((int)(NativeSupport.raw(31557, v71))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v59 = NativeSupport.newString(stack);
                    v71 = v59.intern();
                    v61 = NewGlobalRef(v71);
                    v71 = sub_46EF4360ED20(env, 31557, v61);
                }
                kz.e[9] = v71;
                if (((int)(NativeSupport.raw(31558, v70))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v62 = NativeSupport.newString(stack);
                    v70 = v62.intern();
                    v64 = NewGlobalRef(v70);
                    v70 = sub_46EF4360ED20(env, 31558, v64);
                }
                kz.e[10] = v70;
                if (((int)(NativeSupport.raw(31559, v69))) != 0) {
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
                    v65 = NativeSupport.newString(stack);
                    v69 = v65.intern();
                    v67 = NewGlobalRef(v69);
                    v69 = sub_46EF4360ED20(env, 31559, v67);
                }
                kz.e[11] = v69;
                return;
            }
        }
        // label LABEL_59:
    }

    // native EA: 0x46ef3bd04d40  ((JJ)Ljava/lang/Class;)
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

        v53 = kz.a(arg0);
        v54 = v53;
        if (kz.e == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= kz.e.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((kz.e[0] == 0) || (v15 = kz.e[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((kz.e[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (kz.class == 0) {
            // goto LABEL_41;
        }
        if (kz.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (kz.f == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, kz.class, kz.f);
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
        if (kz.class == 0) {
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
        if (kz.class == 0) {
            // goto LABEL_41;
        }
        if (kz.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, kz.class, kz.e);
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

    // native EA: 0x46ef3bd05520  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3bd059a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (kz.class == 0) {
            // goto LABEL_4;
        }
        if (kz.a == 0) {
            // goto LABEL_4;
        }
        v30 = kz.a(arg0);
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
                if (kz.class == 0) {
                    // goto LABEL_4;
                }
                if (kz.b == 0) {
                    // goto LABEL_4;
                }
                v30 = kz.b(v30);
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

    // native EA: 0x46ef3bd06500  ((JJ)Ljava/lang/reflect/Field;)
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

        if (kz.class == 0) {
            // goto LABEL_4;
        }
        if (kz.a == 0) {
            // goto LABEL_4;
        }
        v150 = kz.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (kz.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (kz.e == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= kz.e.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (kz.e[0] != 0) {
            v16 = kz.e[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (kz.f == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (kz.f == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < kz.f.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (kz.f[0] != 0) {
                        v150 = kz.f[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (kz.f[0] != 0) {
                            v150 = kz.f[0].substring(v151);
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
                            if (kz.class == 0) {
                                // goto LABEL_4;
                            }
                            if (kz.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = kz.b(v150);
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
                            if (kz.f[0] != 0) {
                                v150 = kz.f[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (kz.f[0] != 0) {
                                    v150 = kz.f[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (kz.f[0] != 0) {
                                        v150 = kz.f[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = kz.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (kz.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = kz.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (kz.e == 0) {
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
                                                if (kz.e == 0) {
                                                    // goto LABEL_182;
                                                }
                                                kz.e[(int)v151] = v124;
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
                                                        if (kz.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (kz.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = kz.b(v150);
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
                                            if (kz.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = kz.f[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(31560, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 31560, v94);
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
                                                if (((int)(NativeSupport.raw(31562, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 31562, v148);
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
                                            if (kz.f[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = kz.f[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = kz.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (kz.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (kz.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = kz.b(&0x1FED8CA76D1B2);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = kz.f[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (kz.class == 0) {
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
        v108 = kz.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (kz.e[0] == 0) {
            // goto LABEL_182;
        }
        v150 = kz.e[0].getKey();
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

    // native EA: 0x46ef3bd05d80  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3bd084e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (kz.class == 0) {
            // goto LABEL_4;
        }
        if (kz.a == 0) {
            // goto LABEL_4;
        }
        v37 = kz.a(arg0);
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
                if (kz.class == 0) {
                    // goto LABEL_4;
                }
                if (kz.b == 0) {
                    // goto LABEL_4;
                }
                v37 = kz.b(v37);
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

    // native EA: 0x46ef3bd08940  ((JJ)Ljava/lang/reflect/Method;)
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

        if (kz.class == 0) {
            // goto LABEL_4;
        }
        if (kz.a == 0) {
            // goto LABEL_4;
        }
        v315 = kz.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (kz.e == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (kz.e == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= kz.e.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((kz.e[0] == 0) || (v16 = kz.e[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = kz.e[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (kz.e[0] != 0) {
                v315 = kz.e[0].getKey();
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
        if (kz.class == 0) {
            // goto LABEL_4;
        }
        if (kz.b == 0) {
            // goto LABEL_4;
        }
        v315 = kz.b(v315);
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
                if (kz.class == 0) {
                    // goto LABEL_4;
                }
                if (kz.b == 0) {
                    // goto LABEL_4;
                }
                v315 = kz.b(v315);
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
        if (kz.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (kz.a == 0) {
                // goto LABEL_4;
            }
            v315 = kz.a(&AbstractMap.SimpleImmutableEntry.f[0]);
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
            if (((int)(NativeSupport.raw(31561, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 31561, v105);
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
                v315 = kz.b(&0x1FED8CA76D1B2);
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
                            if (kz.class == 0) {
                                // goto LABEL_4;
                            }
                            if (kz.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = kz.b(v315);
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
                        if (kz.e == 0) {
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
                        if (kz.e == 0) {
                            // goto LABEL_289;
                        }
                        kz.e[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(31563, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 31563, v172);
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
                        if (((int)(NativeSupport.raw(31564, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 31564, v197);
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
                        if (kz.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = kz.e[0].getName();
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
                        if (kz.e[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = kz.e[0].getName();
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
                                if (((int)(NativeSupport.raw(31565, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 31565, v223);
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
                        if (kz.class == 0) {
                            // goto LABEL_4;
                        }
                        if (kz.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = kz.b(&0x1FED8CA76D1B2);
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
            if (kz.class == 0) {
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

    // native EA: 0x46ef3bd0be60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 199) {
            if ((((int)v138) != 84) && (((int)v138) != 113)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 226) || (((int)v138) == 200)) {
            // label LABEL_11:
            if (kz.class == 0) {
                // goto LABEL_22;
            }
            if (kz.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (kz.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, kz.class, kz.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (kz.e == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, kz.class, kz.e);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (kz.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, kz.class, kz.a, arg4);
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
                        case 113:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 200:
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
        if (kz.class == 0) {
            // goto LABEL_22;
        }
        if (kz.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, kz.class, kz.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (kz.e == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, kz.class, kz.e);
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
        if (kz.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, kz.class, kz.a, arg4);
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
                                if (v138 == 118) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 100) {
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
        if (((int)(NativeSupport.raw(31569, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 31569, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(31570, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 31570, v110);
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
        if (((int)(NativeSupport.raw(31571, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 31571, v113);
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

    // native EA: 0x46ef3bd0dc70  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = kz.a(arg0);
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

    // native EA: 0x46ef3bd0e2f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (kz.class == 0) {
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
        if (kz.class == 0) {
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
        if (((int)(NativeSupport.raw(31566, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 31566, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(31567, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 31567, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(31568, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 31568, v79);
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
            super.<init>(v86, kz.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3bd0f4a0  (()V)
    // lift confidence: low
    private static void _6780144bea5a14b4ba6f341747e22901() {
            long v22;
            long v30;
            long v31;
            long v36;
            long v40;
            long v42;
            int v45;
            long v48;
            long v50;
            long v51;
            long v53;
            int v55;
            int v58;
            long v68;
            long v75;
            long v77;
            long v78;
            long v80;
            int v85;
            int v88;
            int v93;
            long v94;
            long v104;
            long v105;
            long v107;
            long v116;
            int v118;
            long v120;
            int v126;
            long v127;
            long v129;
            int v133;
            long v134;
            int v139;
            long v146;
            long v153;
            long v160;
            long v168;
            long v169;
            long v170;
            long v171;
            long v182;
            long v183;
            long v184;
            long v185;
            long v186;
            int v210;
            Object[] v211 = new Object[2];
            Object[] v213 = new Object[8];
            Object[] v215 = new Object[6];
            Object[] v216 = new Object[24];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v168 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v168 == 0) {
            // goto LABEL_185;
        }
        v168 = v168.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.rt == 0) {
            // goto LABEL_4;
        }
        v168 = odd.rt(v168);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (kz.class == 0) {
            // goto LABEL_4;
        }
        if (kz.a == 0) {
            // goto LABEL_4;
        }
        kz.a = v168;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v168 = 12;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v168 = new Object[(int)v168];
        if (v168 == 0) {
            // goto LABEL_4;
        }
        if (kz.e == 0) {
            // goto LABEL_4;
        }
        kz.e = v168;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v168 = 12;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v168 = new String[(int)v168];
        if (v168 == 0) {
            // goto LABEL_4;
        }
        if (kz.f == 0) {
            // goto LABEL_4;
        }
        kz.f = v168;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (kz.a == 0) {
            // goto LABEL_4;
        }
        kz.a();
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
        v170.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_185;
        }
        super.<init>(v170);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (kz.class == 0) {
            // goto LABEL_4;
        }
        if (kz.d == 0) {
            // goto LABEL_4;
        }
        kz.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (kz.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = kz.a ^ 0x2E6B5FB22DB1;
        if (((int)(NativeSupport.raw(31572, v186))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v48 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v186 = v48.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v50 = NewGlobalRef(v186);
            v31 = sub_46EF4360ED20(env, 31572, v50);
        }
        v168 = Cipher.getInstance(v31);
        v169 = (int)(((int)(v168 >>> 32)) >>> 32);
        v169 = 2;
        if (((int)(NativeSupport.raw(31573, v185))) != 0) {
        } else {
            __rdtsc();
            v51 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v185 = v51.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v53 = NewGlobalRef(v185);
            v36 = sub_46EF4360ED20(env, 31573, v53);
        }
        v170.m256i_i64[0] = v36;
        v170.m256i_i64[0] = SecretKeyFactory.getInstance(v170);
        v170.m256i_i32[2] = 8;
        v40 = new byte[8];
        v170.m256i_i64[1] = v40;
        if (v40 != 0) {
            v170.m256i_i64[2] = v40;
            v170.m256i_i32[6] = 0;
            v42 = HIBYTE(kz.a);
            v171 = (int)(((int)(v42 >>> 32)) >>> 32);
            v171 = (byte)v42;
            if ((v170.m256i_i32[6] >= v40.length) || (v170.m256i_i32[6] < 0)) {
                // label LABEL_66:
                // goto LABEL_186;
            }
            NativeSupport.setByteArrayRegion(v40, v170.m256i_u32[6], 1, v171);
            while (1) {
                v170.m256i_i64[2] = v170.m256i_i64[1];
                v170.m256i_i32[6] = 1;
                v171 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v170.m256i_i64[1] == 0) {
                    break;
                }
                v58 = v170.m256i_i64[1].length;
                if ((v170.m256i_i32[6] >= v58) || (v170.m256i_i32[6] < 0)) {
                    // goto LABEL_66;
                }
                NativeSupport.setByteArrayRegion(v170.m256i_i64[1], v170.m256i_u32[6], 1, v171);
                if (0 >= 0xFF) {
                    v210 = *v170.m256i_i8;
                    *v170.m256i_i8 = v210;
                } else {
                    v55 = 0 + 1;
                }
                v170.m256i_i32[4] = ++v45;
                v170.m256i_i32[6] = 8;
                if (8 == 64) {
                    v170.m256i_i64[2] = new DESKeySpec();
                    if (v170.m256i_i64[2] != 0) {
                        *(v170.m256i_u64[2]) = *(v170.m256i_u64[1]);
                        v170.m256i_i64[1] = v170.m256i_i64[3];
                        v170.m256i_i64[2] = v170.m256i_i64[3];
                        v170.m256i_i64[3] = v170.m256i_i64[2];
                        if (v170.m256i_i64[2] == 0) {
                            break;
                        }
                        super.<init>(v170.m256i_u64[3]);
                        if (v170.m256i_i64[0] == 0) {
                            break;
                        }
                        v170.m256i_i64[0] = v170.m256i_i64[0].generateSecret(v170.m256i_u64[1]);
                        v68 = new IvParameterSpec();
                        v170.m256i_i64[1] = v68;
                        if (v68 != 0) {
                            v170.m256i_i64[2] = v68;
                            v170.m256i_i32[6] = 8;
                            v170.m256i_i64[3] = new byte[8];
                            if (v170.m256i_i64[3] != 0) {
                                if (v170.m256i_i64[2] == 0) {
                                    break;
                                }
                                super.<init>(v170.m256i_u64[3]);
                                if (v168 == 0) {
                                    break;
                                }
                                v168.init(v169);
                                v168 = 5;
                                v75 = new String[(int)v168];
                                if (v75 != 0) {
                                    v168 = 0;
                                    if (((int)(NativeSupport.raw(31574, v184))) != 0) {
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
                                        v78 = NativeSupport.newString(stack);
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v184 = v78.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v80 = NewGlobalRef(v184);
                                        v77 = sub_46EF4360ED20(env, 31574, v80);
                                    }
                                    v168 = sub_46EF4360F510(env, v77);
                                    // label LABEL_96:
                                    v93 = (-1) + 1;
                                    v169 = (-1) + 1;
                                    v94 = (int)(((int)(v169 >>> 32)) >>> 32);
                                    v170.m256i_i32[2] = 48;
                                    v94 = (48 + (-1)) + 1;
                                    v170.m256i_i64[0] = v94;
                                    if (v77 == 0) {
                                        break;
                                    }
                                    v168 = v77.substring(v169);
                                    while (1) {
                                        v169 = -1;
                                        if (((int)(NativeSupport.raw(31587, v182))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v105 = NativeSupport.newString(stack);
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.intern == 0) {
                                                // goto LABEL_4;
                                            }
                                            v182 = v105.intern();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v107 = NewGlobalRef(v182);
                                            v104 = sub_46EF4360ED20(env, 31587, v107);
                                        }
                                        v170.m256i_i64[0] = v104;
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.getBytes == 0) {
                                            break;
                                        }
                                        if (v168 == 0) {
                                            // goto LABEL_185;
                                        }
                                        v169 = v168.getBytes(v170);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        v170.m256i_i64[0] = v169;
                                        if (Cipher.class == 0) {
                                            break;
                                        }
                                        if (self.doFinal == 0) {
                                            break;
                                        }
                                        if (v168 == 0) {
                                            // goto LABEL_185;
                                        }
                                        v169 = v168.doFinal(v170);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (kz.class == 0) {
                                            break;
                                        }
                                        if (kz.a == 0) {
                                            break;
                                        }
                                        v169 = kz.a(v169);
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (String.class == 0) {
                                            break;
                                        }
                                        if (self.intern == 0) {
                                            break;
                                        }
                                        if (v169 == 0) {
                                            // goto LABEL_185;
                                        }
                                        v169 = v169.intern();
                                        if (NativeSupport.hasException()) {
                                            break;
                                        }
                                        if (v55 >= 0xFF) {
                                            v116 = v169;
                                        } else {
                                            v118 = v55 + 1;
                                        }
                                        v170.m256i_i32[0] = 0;
                                        v170.m256i_i64[0] = v169;
                                        if (((int)v116) != 0) {
                                            if (v75 == 0) {
                                                // goto LABEL_185;
                                            }
                                            v75[0] = /*value unresolved*/ null;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v168 = v93 + 48;
                                            v169 = __PAIR64__((int)(v168 >>> 32), v168);
                                            if ((v93 + 48) < v168) {
                                                v169 = v93 + 48;
                                                if (v77 == 0) {
                                                    // goto LABEL_185;
                                                }
                                                v168 = v77.charAt(v169);
                                                v139 = 0 + 1;
                                                v85 = v118 + 1;
                                                v88 = 0 + 1;
                                                if (v118 == 255) {
                                                }
                                                // goto LABEL_96;
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(31577, v183))) != 0) {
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
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.intern == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v183 = v127.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v129 = NewGlobalRef(v183);
                                                v120 = sub_46EF4360ED20(env, 31577, v129);
                                            }
                                            v168 = sub_46EF4360F510(env, v120);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                        } else {
                                            if (v75 == 0) {
                                                // goto LABEL_185;
                                            }
                                            v75[0] = /*value unresolved*/ null;
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v168 = v93 + 48;
                                            v169 = __PAIR64__((int)(v168 >>> 32), v168);
                                            if ((v93 + 48) >= v168) {
                                                kz.b = v75;
                                                v146 = new ConcurrentHashMap();
                                                if (v146 != 0) {
                                                    if (v146 == 0) {
                                                        // goto LABEL_185;
                                                    }
                                                    super.<init>();
                                                    kz.c = v146;
                                                    v153 = new HashMap();
                                                    if (v153 != 0) {
                                                        if (v153 == 0) {
                                                            // goto LABEL_185;
                                                        }
                                                        super.<init>();
                                                        kz.S = v153;
                                                        v160 = new IdentityHashMap();
                                                        if (v160 != 0) {
                                                            if (v160 == 0) {
                                                                // goto LABEL_185;
                                                            }
                                                            super.<init>();
                                                            kz.A = v160;
                                                        }
                                                    }
                                                }
                                                // goto LABEL_4;
                                            }
                                            v169 = v93 + 48;
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.charAt == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (v77 == 0) {
                                                // goto LABEL_185;
                                            }
                                            v168 = v77.charAt(v169);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v118 == 255) {
                                            } else {
                                                v126 = v118 + 1;
                                            }
                                        }
                                        v133 = v160 + 1;
                                        v169 = v133;
                                        v134 = (int)(((int)(v169 >>> 32)) >>> 32);
                                        v170.m256i_i32[2] = v168;
                                        v134 = v168 + v133;
                                        v170.m256i_i64[0] = v134;
                                        if (v77 == 0) {
                                            // goto LABEL_185;
                                        }
                                        v168 = v77.substring(v169);
                                        v88 = 0 + 1;
                                        continue;
                                        // goto LABEL_4;
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_185:
            // label LABEL_186:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
