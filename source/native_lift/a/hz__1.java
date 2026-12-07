package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/hz  (readable: DoubleTap)
// module: Double Tap
public class hz extends xC {

     boolean o; // Z
     int g; // I
     aZ X; // La/aZ;
     NJ M; // La/NJ;
    private static long a; // J
    private static long[] b; // [J
    private static ConcurrentMap c; // Ljava/util/concurrent/ConcurrentMap;
    private static Map d; // Ljava/util/Map;
    private static long f; // J
    private static Object[] h; // [Ljava/lang/Object;
    private static String[] j; // [Ljava/lang/String;

    public hz() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3b0d7330  (()V)
    // lift confidence: medium
    public void W() {
            long v14;
            long v18;
            long v22;
            long v26;
            int v28;
            long v32;
            long v34;
            long v41;
            long v50;
            long v57;
            long v59;
            long v65;
            Object[] v68 = new Object[10];

        if (self == 0) {
            // goto LABEL_33;
        }
        super.W();
        if (self.M != 0) {
            self.M.a();
            if (((int)(NativeSupport.raw(34862, stack))) == 0) {
                v32 = Object.lookup();
                return;
                v34 = new Class[3];
                v34[0] = MethodHandles.Lookup.class;
                v34[1] = String.class;
                v34[2] = MethodType.class;
                v41 = MethodType.methodType();
                return;
                v32.findStatic();
                v50 = new Class[2];
                v50[0] = Integer.TYPE;
                v50[1] = Long.TYPE;
                v57 = MethodType.methodType();
                v59 = new Object[3];
                v59[0] = v32;
                v59[1] = "g";
                v59[2] = v57;
                v65 = NewGlobalRef(InternalUtil.spreadOf());
            }
            v14 = new Object[2];
            v18 = Integer.valueOf();
            v14[0] = v18;
            v22 = Long.valueOf();
            v14[1] = v22;
            v26 = InternalUtil.invokeSpread();
            v28 = v26.intValue();
            self.o = v28;
        } else {
            // label LABEL_33:
        }
    }

    // native EA: 0x46ef3b0d8050  ((La/Y4;)V)
    // lift confidence: low
    public void X(Y4 arg0) {
            long v7;
            long v9;
            long v14;
            long v15;
            long v19;
            long v22;
            long v23;
            long v29;
            long v30;
            long v34;
            long v37;
            long v38;
            long v44;
            long v45;
            long v49;
            long v51;
            long v57;
            long v58;
            long v62;
            long v64;
            long v66;
            long v67;
            long v74;
            long v76;
            long v80;
            long v84;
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
            long v115;
            long v122;
            long v127;
            long v133;
            long v136;
            long v138;
            long v144;
            long v146;
            long v147;
            long v153;
            long v154;
            long v156;
            long v158;
            long v159;
            long v161;
            long v163;
            long v170;
            long v178;
            long v186;
            long v188;
            long v194;
            long v196;
            long v197;
            long v198;
            long v200;
            long v201;
            long v203;
            long v205;
            long v210;
            long v211;
            long v215;
            long v217;
            long v219;
            long v226;
            long v231;
            long v240;
            long v242;
            long v248;
            long v252;
            long v259;
            long v261;
            long v267;
            long v269;
            long v275;
            long v278;
            long v280;
            long v286;
            long v288;
            long v293;
            long v295;
            long v302;
            long v307;
            long v312;
            long v315;
            long v317;
            long v323;
            long v325;
            long v328;
            long v330;
            long v337;
            long v342;
            long v351;
            long v353;
            long v361;
            long v363;
            long v370;
            long v375;
            long v381;
            long v385;
            long v387;
            long v393;
            long v395;
            long v398;
            long v400;
            long v401;
            long v404;
            long v408;
            long v410;
            long v414;
            long v417;
            long v421;
            long v423;
            long v424;
            long v431;
            long v433;
            long v439;
            long v441;
            long v447;
            long v450;
            long v452;
            long v458;
            long v460;
            long v461;
            long v467;
            long v468;
            long v469;
            long v473;
            long v474;
            long v479;
            long v481;
            long v484;
            long v486;
            long v492;
            long v495;
            long v499;
            long v505;
            long v507;
            long v508;
            long v514;
            long v515;
            long v519;
            long v521;
            long v523;
            long v524;
            long v531;
            long v533;
            long v537;
            long v541;
            long v543;
            long v546;
            long v548;
            long v554;
            long v556;
            long v562;
            long v563;
            long v567;
            long v569;
            long v571;
            long v574;
            long v578;
            long v583;
            long v589;
            long v592;
            long v594;
            long v600;
            long v602;
            long v608;
            long v609;
            long v613;
            long v614;
            long v621;
            long v624;
            long v626;
            long v627;
            long v630;
            long v634;
            long v636;
            long v642;
            long v643;
            long v648;
            long v650;
            long v653;
            long v655;
            long v661;
            long v662;
            long v664;
            long v666;
            long v667;
            long v674;
            long v676;
            long v680;
            long v685;
            long v687;
            long v690;
            long v692;
            long v698;
            long v700;
            long v706;
            long v707;
            long v711;
            long v713;
            long v715;
            long v722;
            long v730;
            long v736;
            long v739;
            long v741;
            long v747;
            long v749;
            long v755;
            long v756;
            long v760;
            long v762;
            long v765;
            long v767;
            long v774;
            long v779;
            long v788;
            long v790;
            long v796;
            long v798;
            long v803;
            long v804;
            long v808;
            long v810;
            long v812;
            long v813;
            long v819;
            long v820;
            long v824;
            long v831;
            long v834;
            long v836;
            long v843;
            long v848;
            long v857;
            long v859;
            long v865;
            long v867;
            long v872;
            long v873;
            long v877;
            long v880;
            long v882;
            long v885;
            long v887;
            long v889;
            long v891;
            long v893;
            long v894;
            long v896;
            long v905;
            long v906;
            long v907;
            long v908;
            long v910;
            long v911;
            long v912;

        v7 = hz.a ^ 0x5F458676524E;
        if (((int)(NativeSupport.raw(34863, v908))) == 0) {
            v161 = Object.lookup();
            return;
            v163 = new Class[3];
            v163[0] = MethodHandles.Lookup.class;
            v163[1] = String.class;
            v163[2] = MethodType.class;
            v170 = MethodType.methodType();
            v161.findStatic();
            v178 = new Class[2];
            v178[0] = Long.TYPE;
            v178[1] = Long.TYPE;
            v186 = MethodType.methodType();
            v188 = new Object[3];
            v188[0] = v161;
            v188[1] = aBxes;
            v188[2] = v186;
            v908 = InternalUtil.invokeMethodHandle();
            v908 = InternalUtil.spreadOf();
            v194 = NewGlobalRef(v908);
            v908 = sub_46EF4360ED20(a1, 34863, v194);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        v905 = (int)(v19.booleanValue());
        v912 = v905;
        if (((int)(NativeSupport.raw(34864, v908))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_167;
            }
            if (lookup == 0) {
                // goto LABEL_167;
            }
            v196 = Object.lookup();
            // goto LABEL_167;
            v37 = env;
            if (Class.class == 0) {
                // goto LABEL_348;
            }
            v252 = NativeSupport.raw(a1, 3, Class.class, 0);
            v37 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_348;
            }
            NativeSupport.raw(a1, v252, 0, MethodHandles.Lookup.class);
            v37 = env;
            if (String.class == 0) {
                // goto LABEL_348;
            }
            NativeSupport.raw(a1, v252, 1, String.class);
            v37 = env;
            if (MethodType.class == 0) {
                // goto LABEL_348;
            }
            NativeSupport.raw(a1, v252, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_167;
            }
            v259 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_167;
            }
            // goto LABEL_167;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_167;
            }
            v261 = env;
            if (self.findStatic == 0) {
                // goto LABEL_349;
            }
            NativeSupport.raw(a1, aBxes);
            v196.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_167;
            }
            if (Boolean.class == 0) {
                // goto LABEL_167;
            }
            v267 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_350;
            }
            v911 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v37 = env;
            if (Class.class == 0) {
                // goto LABEL_348;
            }
            v269 = NativeSupport.raw(a1, 3, Class.class, 0);
            v37 = env;
            if (Object.class == 0) {
                // goto LABEL_348;
            }
            NativeSupport.raw(a1, v269, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_167;
            }
            v267 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_350;
            }
            v275 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v269[1] = v275;
            v269[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_167;
            }
            v278 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_167;
            }
            v37 = env;
            if (Object.class == 0) {
                // goto LABEL_348;
            }
            v280 = NativeSupport.raw(a1, 3, Object.class, 0, v269, v259);
            v280[0] = v196;
            v280[1] = "\u00ff";
            v280[2] = v278;
            if (InternalUtil.class == 0) {
                // goto LABEL_167;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_167;
            }
            v908 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_167;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_167;
            }
            v908 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_167;
            }
            v286 = NewGlobalRef(v908);
            v908 = sub_46EF4360ED20(a1, 34864, v286);
        }
        v22 = env;
        if (Object.class == 0) {
            v201 = NativeSupport.raw(a1);
            // label LABEL_173:
            v203 = env;
            if (Pl.class == 0) {
                // label LABEL_318:
                NativeSupport.raw(a1);
                // goto LABEL_319;
            }
            if ((NativeSupport.raw(a1, v201, Pl.class)) == 0) {
                // label LABEL_319:
                Throw(v201);
                return;
            }
            // label LABEL_175:
            if (((int)(NativeSupport.raw(34867, v908))) != 0) {
                // label LABEL_176:
                v205 = new Object[3];
                v205[0] = v201;
                v210 = Long.valueOf();
                v205[1] = v210;
                v211 = Long.valueOf();
                v205[2] = v211;
                v215 = InternalUtil.invokeSpread();
                if (v215 == 0) {
                    // goto LABEL_243;
                }
                // goto LABEL_186;
            }
            v217 = Object.lookup();
            return;
            v219 = new Class[3];
            v219[0] = MethodHandles.Lookup.class;
            v219[1] = String.class;
            v219[2] = MethodType.class;
            v226 = MethodType.methodType();
            return;
            v217.findStatic();
            return;
            v231 = new Class[3];
            v231[0] = Object.class;
            v231[1] = Long.TYPE;
            v231[2] = Long.TYPE;
            v240 = MethodType.methodType();
            v242 = new Object[3];
            v242[0] = v217;
            v242[1] = aBxes;
            v242[2] = v240;
            v908 = InternalUtil.invokeMethodHandle();
            v908 = InternalUtil.spreadOf();
            v248 = NewGlobalRef(v908);
            // label LABEL_215:
            v908 = sub_46EF4360ED20(a1, 34867, v248);
            // goto LABEL_176;
        }
        v23 = NativeSupport.raw(a1, 3, Object.class, 0);
        v23[0] = v215;
        if (Long.class == 0) {
            // goto LABEL_171;
        }
        if (Long.class == 0) {
            // goto LABEL_171;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_171;
        }
        v29 = Long.valueOf();
        v23[1] = v29;
        if (NativeSupport.hasException()) {
            // goto LABEL_167;
        }
        v30 = Long.valueOf();
        v23[2] = v30;
        if (NativeSupport.hasException()) {
            // goto LABEL_167;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_171;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_171;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_171;
        }
        v34 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_167;
        }
        // label LABEL_171:
        v201 = NativeSupport.exceptionOccurred();
        // goto LABEL_173;
        v905 = (int)(v34.method());
        if (NativeSupport.hasException()) {
            // goto LABEL_167;
        }
        if (((int)v905) == 0) {
            // label LABEL_244:
            // goto LABEL_245;
        }
        if (((int)(NativeSupport.raw(34865, v908))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_167;
            }
            if (lookup == 0) {
                // goto LABEL_167;
            }
            v293 = Object.lookup();
            // goto LABEL_167;
            v37 = env;
            if (Class.class == 0) {
                // goto LABEL_348;
            }
            v295 = NativeSupport.raw(a1, 3, Class.class, 0);
            v37 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_348;
            }
            NativeSupport.raw(a1, v295, 0, MethodHandles.Lookup.class);
            v37 = env;
            if (String.class == 0) {
                // goto LABEL_348;
            }
            NativeSupport.raw(a1, v295, 1, String.class);
            v37 = env;
            if (MethodType.class == 0) {
                // goto LABEL_348;
            }
            NativeSupport.raw(a1, v295, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_167;
            }
            v302 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_167;
            }
            // goto LABEL_167;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_167;
            }
            v261 = env;
            if (self.findStatic == 0) {
                // goto LABEL_349;
            }
            v885 = NativeSupport.raw(a1, aBxes);
            v911 = v293.findStatic();
            // goto LABEL_167;
            v37 = env;
            if (Class.class == 0) {
                // goto LABEL_348;
            }
            v307 = NativeSupport.raw(a1, 2, Class.class, 0, v885, v302);
            if (Long.class == 0) {
                // goto LABEL_167;
            }
            v267 = env;
            v312 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v307[0] = v312;
            v307[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_167;
            }
            v315 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_167;
            }
            v37 = env;
            if (Object.class == 0) {
                // goto LABEL_348;
            }
            v317 = NativeSupport.raw(a1, 3, Object.class, 0, v307);
            v317[0] = v293;
            v317[1] = aBxes;
            v317[2] = v315;
            if (InternalUtil.class == 0) {
                // goto LABEL_167;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_167;
            }
            v908 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_167;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_167;
            }
            v908 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_167;
            }
            v323 = NewGlobalRef(v908);
            v908 = sub_46EF4360ED20(a1, 34865, v323);
            // goto LABEL_33;
            // label LABEL_350:
            v197 = NativeSupport.raw(a1);
            // label LABEL_168:
            v200 = env;
            if (Pl.class == 0) {
                // goto LABEL_836;
            }
            if ((NativeSupport.raw(a1, v197, Pl.class)) == 0) {
                // goto LABEL_319;
            }
            // goto LABEL_175;
        }
        // label LABEL_33:
        v37 = env;
        if (Object.class == 0) {
            // label LABEL_348:
            v197 = NativeSupport.raw(a1);
            // goto LABEL_168;
        }
        v38 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_167;
        }
        if (Long.class == 0) {
            // goto LABEL_167;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_167;
        }
        v44 = Long.valueOf();
        v38[0] = v44;
        if (NativeSupport.hasException()) {
            // goto LABEL_167;
        }
        v45 = Long.valueOf();
        v38[1] = v45;
        if (NativeSupport.hasException()) {
            // goto LABEL_167;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_167;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_167;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_167;
        }
        v49 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_167;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_167;
        }
        if (((int)(NativeSupport.raw(34866, v908))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_167;
            }
            if (lookup == 0) {
                // goto LABEL_167;
            }
            v361 = Object.lookup();
            // goto LABEL_167;
            v37 = env;
            if (Class.class == 0) {
                // goto LABEL_348;
            }
            v363 = NativeSupport.raw(a1, 3, Class.class, 0);
            v37 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_348;
            }
            NativeSupport.raw(a1, v363, 0, MethodHandles.Lookup.class);
            v37 = env;
            if (String.class == 0) {
                // goto LABEL_348;
            }
            NativeSupport.raw(a1, v363, 1, String.class);
            v37 = env;
            if (MethodType.class == 0) {
                // goto LABEL_348;
            }
            NativeSupport.raw(a1, v363, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_167;
            }
            v370 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_167;
            }
            // goto LABEL_167;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_167;
            }
            v261 = env;
            v887 = NativeSupport.raw(a1, aBxes);
            v361.findStatic();
            // goto LABEL_167;
            v37 = env;
            if (Class.class == 0) {
                // goto LABEL_348;
            }
            v375 = NativeSupport.raw(a1, 3, Class.class, 0, v887, v370);
            v37 = env;
            if (Object.class == 0) {
                // goto LABEL_348;
            }
            NativeSupport.raw(a1, v375, 0, Object.class);
            v267 = env;
            v381 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v375[1] = v381;
            v375[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_167;
            }
            v385 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_167;
            }
            v37 = env;
            if (Object.class == 0) {
                // goto LABEL_348;
            }
            v387 = NativeSupport.raw(a1, 3, Object.class, 0, v375);
            v387[0] = v361;
            v387[1] = "\u00ff";
            v387[2] = v385;
            if (InternalUtil.class == 0) {
                // goto LABEL_167;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_167;
            }
            v908 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_167;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_167;
            }
            v908 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_167;
            }
            v393 = NewGlobalRef(v908);
            v908 = sub_46EF4360ED20(a1, 34866, v393);
            // goto LABEL_45;
            // goto LABEL_350;
            // label LABEL_167:
            v197 = NativeSupport.exceptionOccurred();
            // goto LABEL_168;
            // label LABEL_349:
            v197 = NativeSupport.raw(a1);
            // goto LABEL_168;
        }
        // label LABEL_45:
        v37 = env;
        if (Object.class == 0) {
            // goto LABEL_348;
        }
        v51 = NativeSupport.raw(a1, 3, Object.class, 0, v38);
        v51[0] = v49;
        if (Long.class == 0) {
            // goto LABEL_167;
        }
        if (Long.class == 0) {
            // goto LABEL_167;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_167;
        }
        v57 = Long.valueOf();
        v51[1] = v57;
        if (NativeSupport.hasException()) {
            // goto LABEL_167;
        }
        v58 = Long.valueOf();
        v51[2] = v58;
        if (NativeSupport.hasException()) {
            // goto LABEL_167;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_167;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_167;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_167;
        }
        v62 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_167;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_167;
        }
        if (v62 == 0) {
            // goto LABEL_244;
        }
        if (((int)(NativeSupport.raw(34868, v908))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_136;
            }
            if (lookup == 0) {
                // goto LABEL_136;
            }
            v64 = Object.lookup();
            // goto LABEL_136;
            v66 = env;
            if (Class.class == 0) {
                // goto LABEL_351;
            }
            v67 = NativeSupport.raw(a1, 3, Class.class, 0);
            v66 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_351;
            }
            NativeSupport.raw(a1, v67, 0, MethodHandles.Lookup.class);
            v66 = env;
            if (String.class == 0) {
                // goto LABEL_351;
            }
            NativeSupport.raw(a1, v67, 1, String.class);
            v66 = env;
            if (MethodType.class == 0) {
                // goto LABEL_351;
            }
            NativeSupport.raw(a1, v67, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_136;
            }
            v74 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_136;
            }
            // goto LABEL_136;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_136;
            }
            v76 = env;
            if (self.findStatic == 0) {
                // label LABEL_380:
                v159 = NativeSupport.raw(a1);
                // goto LABEL_352;
            }
            v880 = NativeSupport.raw(a1, aBxes);
            v910 = v64.findStatic();
            // goto LABEL_136;
            v66 = env;
            if (Class.class == 0) {
                // goto LABEL_351;
            }
            v80 = NativeSupport.raw(a1, 2, Class.class, 0, v880, v74);
            if (Long.class == 0) {
                // label LABEL_136:
                v159 = NativeSupport.exceptionOccurred();
                // goto LABEL_352;
            }
            v84 = env;
            if (Long.TYPE == 0) {
                // label LABEL_381:
                v159 = NativeSupport.raw(a1);
                // label LABEL_352:
                v395 = env;
                if ((NativeSupport.raw(a1, v159, Pl.class)) != 0) {
                    // goto LABEL_354;
                }
                if ((v159 instanceof Pl) == 0) {
                    // goto LABEL_319;
                }
                // label LABEL_586:
                // goto LABEL_587;
                // label LABEL_458:
                NativeSupport.raw(a1);
                // label LABEL_753:
                // goto LABEL_319;
            }
            v86 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v80[0] = v86;
            v80[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_136;
            }
            v89 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_136;
            }
            v66 = env;
            if (Object.class == 0) {
                // label LABEL_351:
                v159 = NativeSupport.raw(a1);
                // goto LABEL_352;
            }
            v91 = NativeSupport.raw(a1, 3, Object.class, 0, v80);
            v91[0] = v64;
            v91[1] = "A";
            v91[2] = v89;
            if (InternalUtil.class == 0) {
                // goto LABEL_136;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_136;
            }
            v908 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_136;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_136;
            }
            v908 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_136;
            }
            v97 = NewGlobalRef(v908);
            v908 = sub_46EF4360ED20(a1, 34868, v97);
        }
        v99 = env;
        if (Object.class == 0) {
            v198 = NativeSupport.raw(a1);
            v395 = env;
            if (Pl.class == 0) {
                // goto LABEL_458;
            }
            if ((NativeSupport.raw(a1, v198, Pl.class)) == 0) {
                if ((v198 instanceof Pl) == 0) {
                    // goto LABEL_319;
                }
                // goto LABEL_580;
            }
            // goto LABEL_354;
        }
        v100 = NativeSupport.raw(a1, 2, Object.class, 0, v51);
        if (Long.class == 0) {
            // goto LABEL_374;
        }
        if (Long.class == 0) {
            // goto LABEL_374;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_374;
        }
        v106 = Long.valueOf();
        v100[0] = v106;
        if (NativeSupport.hasException()) {
            // goto LABEL_136;
        }
        v107 = Long.valueOf();
        v100[1] = v107;
        if (NativeSupport.hasException()) {
            // goto LABEL_136;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_374;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_374;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_374;
        }
        v111 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_136;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_136;
        }
        if (((int)(NativeSupport.raw(34869, v908))) != 0) {
            // goto LABEL_125;
        }
        if (Object.class == 0) {
            // goto LABEL_136;
        }
        if (lookup == 0) {
            // goto LABEL_136;
        }
        v113 = Object.lookup();
        // goto LABEL_136;
        v66 = env;
        if (Class.class == 0) {
            // goto LABEL_351;
        }
        v115 = NativeSupport.raw(a1, 3, Class.class, 0);
        v66 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_351;
        }
        NativeSupport.raw(a1, v115, 0, MethodHandles.Lookup.class);
        v66 = env;
        if (String.class == 0) {
            // goto LABEL_351;
        }
        NativeSupport.raw(a1, v115, 1, String.class);
        v66 = env;
        if (MethodType.class == 0) {
            // goto LABEL_351;
        }
        NativeSupport.raw(a1, v115, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_136;
        }
        v122 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_136;
        }
        // goto LABEL_136;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_136;
        }
        v76 = env;
        if (self.findStatic == 0) {
            // goto LABEL_380;
        }
        v882 = NativeSupport.raw(a1, aBxes);
        v910 = v113.findStatic();
        // goto LABEL_136;
        v66 = env;
        if (Class.class == 0) {
            // goto LABEL_351;
        }
        v127 = NativeSupport.raw(a1, 3, Class.class, 0, v882, v122);
        v66 = env;
        if (Object.class == 0) {
            // goto LABEL_351;
        }
        NativeSupport.raw(a1, v127, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_136;
        }
        v84 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_381;
        }
        v133 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v127[1] = v133;
        v127[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_136;
        }
        v136 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_136;
        }
        v66 = env;
        if (Object.class == 0) {
            // goto LABEL_351;
        }
        v138 = NativeSupport.raw(a1, 3, Object.class, 0, v127);
        v138[0] = v113;
        v138[1] = "\u00ff";
        v138[2] = v136;
        if (InternalUtil.class == 0) {
            // goto LABEL_136;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_136;
        }
        v908 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_136;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_136;
        }
        v908 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_136;
        }
        v144 = NewGlobalRef(v908);
        v908 = sub_46EF4360ED20(a1, 34869, v144);
        // label LABEL_125:
        v146 = env;
        if (Object.class == 0) {
            v414 = NativeSupport.raw(a1);
            // goto LABEL_375;
        }
        v147 = NativeSupport.raw(a1, 3, Object.class, 0, v100);
        v147[0] = v111;
        if (Long.class == 0) {
            // goto LABEL_374;
        }
        if (Long.class == 0) {
            // goto LABEL_374;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_374;
        }
        v153 = Long.valueOf();
        v147[1] = v153;
        if (NativeSupport.hasException()) {
            // goto LABEL_136;
        }
        v154 = Long.valueOf();
        v147[2] = v154;
        if (NativeSupport.hasException()) {
            // goto LABEL_136;
        }
        // label LABEL_374:
        v414 = NativeSupport.exceptionOccurred();
        // label LABEL_375:
        v395 = env;
        if (Pl.class == 0) {
            // label LABEL_568:
            NativeSupport.raw(a1);
            // goto LABEL_319;
        }
        if ((NativeSupport.raw(a1, v414, Pl.class)) == 0) {
            if ((v414 instanceof Pl) == 0) {
                // goto LABEL_319;
            }
            // goto LABEL_586;
        }
        // label LABEL_354:
        if (((int)(NativeSupport.raw(34872, v908))) != 0) {
            // goto LABEL_468;
        }
        if (Object.class == 0) {
            // goto LABEL_583;
        }
        if (lookup == 0) {
            // goto LABEL_583;
        }
        v398 = Object.lookup();
        // goto LABEL_583;
        v400 = env;
        if (Class.class == 0) {
            // goto LABEL_379;
        }
        v401 = NativeSupport.raw(a1, 3, Class.class, 0);
        v400 = env;
        // label LABEL_379:
        v417 = NativeSupport.raw(a1);
        // goto LABEL_584;
        NativeSupport.raw(a1, v401, 2, v404);
        if (methodType == 0) {
            // label LABEL_583:
            v417 = NativeSupport.exceptionOccurred();
            // goto LABEL_584;
        }
        v408 = Object.methodType();
        v410 = env;
        v889 = NativeSupport.raw(a1, aBxes);
        v398.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_369;
        }
        if (Pl.class == 0) {
            // label LABEL_752:
            v198 = NativeSupport.exceptionOccurred();
            // goto LABEL_753;
        }
        v473 = env;
        v474 = NativeSupport.raw(a1, 3, Class.class, 0, v889, v408);
        v473 = env;
        NativeSupport.raw(a1, v474, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_441;
        }
        v479 = env;
        if (Long.TYPE == 0) {
            v492 = NativeSupport.raw(a1);
            // goto LABEL_465;
        }
        v481 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v474[1] = v481;
        v474[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_441;
        }
        v484 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_441;
        }
        v473 = env;
        v486 = NativeSupport.raw(a1, 3, Object.class, 0, v474);
        v486[0] = v398;
        v486[1] = aBxes;
        v486[2] = v484;
        // label LABEL_441:
        v492 = NativeSupport.exceptionOccurred();
        // label LABEL_465:
        if ((v492 instanceof Pl) == 0) {
            // goto LABEL_757;
        }
        // label LABEL_587:
        if (((int)(NativeSupport.raw(34877, v908))) != 0) {
            // goto LABEL_759;
        }
        if (Object.class == 0) {
            // goto LABEL_792;
        }
        if (lookup == 0) {
            // goto LABEL_792;
        }
        v624 = Object.lookup();
        // goto LABEL_792;
        v626 = env;
        if (Class.class == 0) {
            // goto LABEL_616;
        }
        v627 = NativeSupport.raw(a1, 3, Class.class, 0);
        v626 = env;
        // label LABEL_616:
        v662 = NativeSupport.raw(a1);
        // goto LABEL_793;
        NativeSupport.raw(a1, v627, 2, v630);
        if (methodType == 0) {
            // goto LABEL_792;
        }
        v634 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_792;
        }
        // goto LABEL_792;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_792;
        }
        v636 = env;
        if (self.findStatic == 0) {
            v662 = NativeSupport.raw(a1);
            // goto LABEL_793;
        }
        v894 = NativeSupport.raw(a1, aBxes);
        v624.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_792;
        }
        v642 = env;
        v643 = NativeSupport.raw(a1, 3, Class.class, 0, v894, v634);
        v642 = env;
        NativeSupport.raw(a1, v643, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_615:
            v661 = NativeSupport.exceptionOccurred();
            // goto LABEL_755;
        }
        v648 = env;
        if (Long.TYPE == 0) {
            v661 = NativeSupport.raw(a1);
            // label LABEL_755:
            if ((v661 instanceof Pl) != 0) {
                // goto LABEL_796;
            }
            // label LABEL_757:
            Throw(v661);
            return;
        }
        v650 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v643[1] = v650;
        v643[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_615;
        }
        v653 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        v642 = env;
        v655 = NativeSupport.raw(a1, 3, Object.class, 0, v643);
        v655[0] = v624;
        v655[1] = aBxes;
        v655[2] = v653;
        if (InternalUtil.class == 0) {
            // goto LABEL_615;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_615;
        }
        v908 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_615;
        }
        v908 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_615;
        }
        v810 = NewGlobalRef(v908);
        v908 = sub_46EF4360ED20(a1, 34877, v810);
        // label LABEL_759:
        v812 = env;
        if (Object.class != 0) {
            v813 = NativeSupport.raw(a1, 3, Object.class, 0);
            v813[0] = v661;
            if (Long.class != 0) {
                if (Long.class != 0) {
                    if (Long.valueOf != 0) {
                        v819 = Long.valueOf();
                        v813[1] = v819;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_792;
                        }
                        v820 = Long.valueOf();
                        v813[2] = v820;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_792;
                        }
                        v824 = InternalUtil.invokeSpread();
                        if (v824 != 0) {
                            Throw();
                        } else {
                            v831 = env;
                            if (NullPointerException.class == 0) {
                                v662 = NativeSupport.raw(a1);
                                // label LABEL_793:
                                v200 = env;
                                if ((NativeSupport.raw(a1, v662, Pl.class)) == 0) {
                                    // goto LABEL_319;
                                }
                                // label LABEL_795:
                                // label LABEL_796:
                                if (((int)(NativeSupport.raw(34884, v908))) == 0) {
                                    v834 = Object.lookup();
                                    return;
                                    v836 = new Class[3];
                                    v836[0] = MethodHandles.Lookup.class;
                                    v836[1] = String.class;
                                    v836[2] = MethodType.class;
                                    v843 = MethodType.methodType();
                                    return;
                                    v834.findStatic();
                                    return;
                                    v848 = new Class[3];
                                    v848[0] = Object.class;
                                    v848[1] = Long.TYPE;
                                    v848[2] = Long.TYPE;
                                    v857 = MethodType.methodType();
                                    v859 = new Object[3];
                                    v859[0] = v834;
                                    v859[1] = aBxes;
                                    v859[2] = v857;
                                    v908 = InternalUtil.invokeMethodHandle();
                                    v908 = InternalUtil.spreadOf();
                                    v865 = NewGlobalRef(v908);
                                    v908 = sub_46EF4360ED20(a1, 34884, v865);
                                }
                                v867 = new Object[3];
                                v867[0] = v662;
                                v872 = Long.valueOf();
                                v867[1] = v872;
                                v873 = Long.valueOf();
                                v867[2] = v873;
                                v877 = InternalUtil.invokeSpread();
                                if (v877 != 0) {
                                    // goto LABEL_186;
                                }
                                // goto LABEL_838;
                                // goto LABEL_836;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                        // label LABEL_792:
                        v662 = NativeSupport.exceptionOccurred();
                        // goto LABEL_793;
                        v198 = NativeSupport.exceptionOccurred();
                        v200 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_836;
                        }
                        if ((NativeSupport.raw(a1, v198, Pl.class)) == 0) {
                            // goto LABEL_319;
                        }
                    } else {
                        v198 = NativeSupport.exceptionOccurred();
                        v200 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_836;
                        }
                        if ((NativeSupport.raw(a1, v198, Pl.class)) == 0) {
                            // goto LABEL_319;
                        }
                    }
                } else {
                    v198 = NativeSupport.exceptionOccurred();
                    v200 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_836;
                    }
                    if ((NativeSupport.raw(a1, v198, Pl.class)) == 0) {
                        // goto LABEL_319;
                    }
                }
            } else {
                v198 = NativeSupport.exceptionOccurred();
                v200 = env;
                if (Pl.class == 0) {
                    // goto LABEL_836;
                }
                if ((NativeSupport.raw(a1, v198, Pl.class)) == 0) {
                    // goto LABEL_319;
                }
            }
        } else {
            v198 = NativeSupport.raw(a1);
            v200 = env;
            if (Pl.class == 0) {
                // goto LABEL_836;
            }
            if ((NativeSupport.raw(a1, v198, Pl.class)) == 0) {
                // goto LABEL_319;
            }
        }
        // goto LABEL_796;
        v661 = NativeSupport.raw(a1);
        // goto LABEL_755;
        // goto LABEL_752;
        v505 = NewGlobalRef(v908);
        v908 = sub_46EF4360ED20(a1, 34872, v505);
        // label LABEL_468:
        v507 = env;
        if (Object.class != 0) {
            v508 = NativeSupport.raw(a1, 3, Object.class, 0);
            v508[0] = v198;
            if (Long.class != 0) {
                if (Long.class != 0) {
                    v514 = Long.valueOf();
                    v508[1] = v514;
                    v515 = Long.valueOf();
                    v508[2] = v515;
                    v519 = InternalUtil.invokeSpread();
                    if (v519 != 0) {
                        Throw();
                    } else {
                        v621 = env;
                        if (NullPointerException.class == 0) {
                            v417 = NativeSupport.raw(a1);
                            // goto LABEL_584;
                        }
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    }
                    // goto LABEL_583;
                    v198 = NativeSupport.exceptionOccurred();
                    v200 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_836;
                    }
                    if ((NativeSupport.raw(a1, v198, Pl.class)) == 0) {
                        // goto LABEL_319;
                    }
                } else {
                    v198 = NativeSupport.exceptionOccurred();
                    v200 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_836;
                    }
                    if ((NativeSupport.raw(a1, v198, Pl.class)) == 0) {
                        // goto LABEL_319;
                    }
                }
            } else {
                v198 = NativeSupport.exceptionOccurred();
                v200 = env;
                if (Pl.class == 0) {
                    // goto LABEL_836;
                }
                if ((NativeSupport.raw(a1, v198, Pl.class)) == 0) {
                    // goto LABEL_319;
                }
            }
        } else {
            v198 = NativeSupport.raw(a1);
            v200 = env;
            if (Pl.class == 0) {
                // goto LABEL_836;
            }
            if ((NativeSupport.raw(a1, v198, Pl.class)) == 0) {
                // goto LABEL_319;
            }
        }
        // label LABEL_580:
        // goto LABEL_587;
        v492 = NativeSupport.raw(a1);
        // goto LABEL_465;
        v417 = NativeSupport.raw(a1);
        // label LABEL_584:
        v200 = env;
        if (Pl.class == 0) {
            // goto LABEL_836;
        }
        if ((NativeSupport.raw(a1, v417, Pl.class)) == 0) {
            // goto LABEL_319;
        }
        // goto LABEL_586;
        // goto LABEL_583;
        // label LABEL_369:
        v198 = NativeSupport.exceptionOccurred();
        v200 = env;
        if (Pl.class == 0) {
            // goto LABEL_836;
        }
        if ((NativeSupport.raw(a1, v198, Pl.class)) == 0) {
            // goto LABEL_319;
        }
        // goto LABEL_586;
        v158 = v156.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_136;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_136;
        }
        if (((int)v912) != 0) {
            // goto LABEL_619;
        }
        if (((int)(NativeSupport.raw(34873, v908))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_424;
            }
            if (lookup == 0) {
                // goto LABEL_424;
            }
            v421 = Object.lookup();
            // goto LABEL_424;
            v423 = env;
            v424 = NativeSupport.raw(a1, 3, Class.class, 0);
            v423 = env;
            NativeSupport.raw(a1, v424, 0, MethodHandles.Lookup.class);
            v423 = env;
            NativeSupport.raw(a1, v424, 1, String.class);
            v423 = env;
            NativeSupport.raw(a1, v424, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_424;
            }
            v431 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_424;
            }
            // goto LABEL_424;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_424;
            }
            v433 = env;
            if (self.findStatic == 0) {
                v469 = NativeSupport.raw(a1);
                // label LABEL_445:
                v395 = env;
                if ((NativeSupport.raw(a1, v469, Pl.class)) == 0) {
                    if ((v469 instanceof Pl) == 0) {
                        // goto LABEL_319;
                    }
                    // goto LABEL_795;
                }
                // goto LABEL_586;
                // goto LABEL_458;
            }
            NativeSupport.raw(a1, aBxes);
            v910 = v421.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_424;
            }
            if (Boolean.class == 0) {
                // goto LABEL_424;
            }
            v439 = env;
            if (Boolean.TYPE == 0) {
                // label LABEL_426:
                v469 = NativeSupport.raw(a1);
                // goto LABEL_445;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v423 = env;
            v441 = NativeSupport.raw(a1, 3, Class.class, 0);
            v423 = env;
            NativeSupport.raw(a1, v441, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_424:
                v469 = NativeSupport.exceptionOccurred();
                // goto LABEL_445;
            }
            v439 = env;
            v447 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v441[1] = v447;
            v441[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_424;
            }
            v450 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_424;
            }
            v423 = env;
            v452 = NativeSupport.raw(a1, 3, Object.class, 0, v441, v431);
            v452[0] = v421;
            v452[1] = "\u00ff";
            v452[2] = v450;
            if (InternalUtil.class == 0) {
                // goto LABEL_424;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_424;
            }
            v908 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_424;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_424;
            }
            v908 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_424;
            }
            v458 = NewGlobalRef(v908);
            v908 = sub_46EF4360ED20(a1, 34873, v458);
            // goto LABEL_418;
            // goto LABEL_425;
            // goto LABEL_426;
            // label LABEL_425:
            v469 = NativeSupport.raw(a1);
            // goto LABEL_445;
        }
        // label LABEL_418:
        v460 = env;
        if (Object.class == 0) {
            v495 = NativeSupport.raw(a1);
            // goto LABEL_460;
        }
        v461 = NativeSupport.raw(a1, 3, Object.class, 0, v147);
        v461[0] = v158;
        if (Long.class == 0) {
            // goto LABEL_459;
        }
        if (Long.class == 0) {
            // goto LABEL_459;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_459;
        }
        v467 = Long.valueOf();
        v461[1] = v467;
        if (NativeSupport.hasException()) {
            // goto LABEL_424;
        }
        v468 = Long.valueOf();
        v461[2] = v468;
        if (NativeSupport.hasException()) {
            // goto LABEL_424;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_459;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_459;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_459;
        }
        v499 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_457;
        }
        // label LABEL_459:
        v495 = NativeSupport.exceptionOccurred();
        // label LABEL_460:
        v395 = env;
        // goto LABEL_461;
        // goto LABEL_568;
        v905 = (int)(v499.method());
        if (NativeSupport.hasException()) {
            // label LABEL_457:
            v198 = NativeSupport.exceptionOccurred();
            v395 = env;
            if (Pl.class == 0) {
                // goto LABEL_458;
            }
            // label LABEL_461:
            if ((NativeSupport.raw(a1, v198, Pl.class)) == 0) {
                if ((v198 instanceof Pl) == 0) {
                    // goto LABEL_319;
                }
                // goto LABEL_795;
            }
            // goto LABEL_586;
        }
        if (((int)v905) != 0) {
            if (((int)(NativeSupport.raw(34878, v908))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_561;
                }
                if (lookup == 0) {
                    // goto LABEL_561;
                }
                v521 = Object.lookup();
                // goto LABEL_561;
                v523 = env;
                if (Class.class == 0) {
                    // goto LABEL_562;
                }
                v524 = NativeSupport.raw(a1, 3, Class.class, 0);
                v523 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_562;
                }
                NativeSupport.raw(a1, v524, 0, MethodHandles.Lookup.class);
                v523 = env;
                if (String.class == 0) {
                    // goto LABEL_562;
                }
                NativeSupport.raw(a1, v524, 1, String.class);
                v523 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_562;
                }
                NativeSupport.raw(a1, v524, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_561;
                }
                v531 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_561;
                }
                // goto LABEL_561;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_561;
                }
                v533 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_566;
                }
                v891 = NativeSupport.raw(a1, aBxes);
                v910 = v521.findStatic();
                // goto LABEL_561;
                v523 = env;
                if (Class.class == 0) {
                    // goto LABEL_562;
                }
                v537 = NativeSupport.raw(a1, 2, Class.class, 0, v891, v531);
                if (Long.class == 0) {
                    // goto LABEL_561;
                }
                v541 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_567:
                    v614 = NativeSupport.raw(a1);
                    // label LABEL_563:
                    v200 = env;
                    if ((NativeSupport.raw(a1, v614, Pl.class)) == 0) {
                        // goto LABEL_319;
                    }
                    // goto LABEL_795;
                    // label LABEL_836:
                    NativeSupport.raw(a1);
                    // goto LABEL_319;
                }
                v543 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v537[0] = v543;
                v537[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_561;
                }
                v546 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_561;
                }
                v523 = env;
                if (Object.class == 0) {
                    // goto LABEL_562;
                }
                v548 = NativeSupport.raw(a1, 3, Object.class, 0, v537);
                v548[0] = v521;
                v548[1] = "A";
                v548[2] = v546;
                if (InternalUtil.class == 0) {
                    // goto LABEL_561;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_561;
                }
                v908 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_561;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_561;
                }
                v908 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_561;
                }
                v554 = NewGlobalRef(v908);
                v908 = sub_46EF4360ED20(a1, 34878, v554);
            }
            v523 = env;
            if (Object.class == 0) {
                // goto LABEL_562;
            }
            v556 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Long.class == 0) {
                // goto LABEL_561;
            }
            if (Long.class == 0) {
                // goto LABEL_561;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_561;
            }
            v562 = Long.valueOf();
            v556[0] = v562;
            if (NativeSupport.hasException()) {
                // goto LABEL_561;
            }
            v563 = Long.valueOf();
            v556[1] = v563;
            if (NativeSupport.hasException()) {
                // goto LABEL_561;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_561;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_561;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_561;
            }
            v567 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_561;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_561;
            }
            if (((int)(NativeSupport.raw(34880, v908))) != 0) {
                // goto LABEL_550;
            }
            if (Object.class == 0) {
                // goto LABEL_561;
            }
            if (lookup == 0) {
                // goto LABEL_561;
            }
            v569 = Object.lookup();
            // goto LABEL_561;
            v523 = env;
            if (Class.class == 0) {
                // goto LABEL_562;
            }
            v571 = NativeSupport.raw(a1, 3, Class.class, 0);
            v523 = env;
            // label LABEL_562:
            v614 = NativeSupport.raw(a1);
            // goto LABEL_563;
            NativeSupport.raw(a1, v571, 2, v574);
            if (methodType == 0) {
                // goto LABEL_561;
            }
            v578 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_561;
            }
            // goto LABEL_561;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_561;
            }
            v533 = env;
            v893 = NativeSupport.raw(a1, aBxes);
            v910 = v569.findStatic();
            // goto LABEL_561;
            v523 = env;
            if (Class.class == 0) {
                // goto LABEL_562;
            }
            v583 = NativeSupport.raw(a1, 3, Class.class, 0, v893, v578);
            v523 = env;
            if (Object.class == 0) {
                // goto LABEL_562;
            }
            NativeSupport.raw(a1, v583, 0, Object.class);
            v541 = env;
            v589 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v583[1] = v589;
            v583[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_561;
            }
            v592 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_561;
            }
            v523 = env;
            v594 = NativeSupport.raw(a1, 3, Object.class, 0, v583);
            v594[0] = v569;
            v594[1] = "\u00ff";
            v594[2] = v592;
            if (InternalUtil.class == 0) {
                // goto LABEL_561;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_561;
            }
            v908 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_561;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_561;
            }
            v908 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_561;
            }
            v600 = NewGlobalRef(v908);
            v908 = sub_46EF4360ED20(a1, 34880, v600);
            // label LABEL_550:
            v523 = env;
            v602 = NativeSupport.raw(a1, 3, Object.class, 0, v556);
            v602[0] = v567;
            if (Long.class == 0) {
                // goto LABEL_561;
            }
            if (Long.class == 0) {
                // goto LABEL_561;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_561;
            }
            v608 = Long.valueOf();
            v602[1] = v608;
            if (NativeSupport.hasException()) {
                // goto LABEL_561;
            }
            v609 = Long.valueOf();
            v602[2] = v609;
            if (NativeSupport.hasException()) {
                // goto LABEL_561;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_561;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_561;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_561;
            }
            v613 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_561;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_561;
            }
            // label LABEL_619:
            if (((int)(NativeSupport.raw(34885, v908))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_702;
                }
                if (lookup == 0) {
                    // goto LABEL_702;
                }
                v664 = Object.lookup();
                // goto LABEL_702;
                v666 = env;
                if (Class.class == 0) {
                    // goto LABEL_703;
                }
                v667 = NativeSupport.raw(a1, 3, Class.class, 0);
                v666 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_703;
                }
                NativeSupport.raw(a1, v667, 0, MethodHandles.Lookup.class);
                v666 = env;
                if (String.class == 0) {
                    // goto LABEL_703;
                }
                NativeSupport.raw(a1, v667, 1, String.class);
                v666 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_703;
                }
                NativeSupport.raw(a1, v667, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_702;
                }
                v674 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_702;
                }
                // goto LABEL_702;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_702;
                }
                v676 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_704;
                }
                v896 = NativeSupport.raw(a1, aBxes);
                v910 = v664.findStatic();
                // goto LABEL_702;
                v666 = env;
                if (Class.class == 0) {
                    // goto LABEL_703;
                }
                v680 = NativeSupport.raw(a1, 3, Class.class, 0, v896, v674);
                v666 = env;
                if (Object.class == 0) {
                    // goto LABEL_703;
                }
                NativeSupport.raw(a1, v680, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_702;
                }
                v685 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_705;
                }
                v687 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v680[1] = v687;
                v680[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_702;
                }
                v690 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_702;
                }
                v666 = env;
                if (Object.class == 0) {
                    // goto LABEL_703;
                }
                v692 = NativeSupport.raw(a1, 3, Object.class, 0, v680);
                v692[0] = v664;
                v692[1] = "\u00ff";
                v692[2] = v690;
                if (InternalUtil.class == 0) {
                    // goto LABEL_702;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_702;
                }
                v908 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_702;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_702;
                }
                v908 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_702;
                }
                v698 = NewGlobalRef(v908);
                v908 = sub_46EF4360ED20(a1, 34885, v698);
            }
            v666 = env;
            if (Object.class == 0) {
                // goto LABEL_703;
            }
            v700 = NativeSupport.raw(a1, 3, Object.class, 0);
            v700[0] = v613;
            if (Long.class == 0) {
                // goto LABEL_702;
            }
            if (Long.class == 0) {
                // goto LABEL_702;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_702;
            }
            v706 = Long.valueOf();
            v700[1] = v706;
            if (NativeSupport.hasException()) {
                // goto LABEL_702;
            }
            v707 = Long.valueOf();
            v700[2] = v707;
            if (NativeSupport.hasException()) {
                // goto LABEL_702;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_702;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_702;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_702;
            }
            v711 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_702;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_702;
            }
            if (((int)(NativeSupport.raw(34887, v908))) != 0) {
                // goto LABEL_689;
            }
            if (Object.class == 0) {
                // goto LABEL_702;
            }
            if (lookup == 0) {
                // goto LABEL_702;
            }
            v713 = Object.lookup();
            // goto LABEL_702;
            v666 = env;
            if (Class.class == 0) {
                // goto LABEL_703;
            }
            v715 = NativeSupport.raw(a1, 3, Class.class, 0);
            v666 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_703;
            }
            NativeSupport.raw(a1, v715, 0, MethodHandles.Lookup.class);
            v666 = env;
            if (String.class == 0) {
                // goto LABEL_703;
            }
            NativeSupport.raw(a1, v715, 1, String.class);
            v666 = env;
            if (MethodType.class == 0) {
                // goto LABEL_703;
            }
            NativeSupport.raw(a1, v715, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_702;
            }
            v722 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_702;
            }
            // goto LABEL_702;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_702;
            }
            v676 = env;
            NativeSupport.raw(a1, aBxes);
            v910 = v713.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_702;
            }
            if (Boolean.class == 0) {
                // goto LABEL_702;
            }
            v685 = env;
            if (Boolean.TYPE == 0) {
                // goto LABEL_705;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v666 = env;
            if (Class.class == 0) {
                // goto LABEL_703;
            }
            v730 = NativeSupport.raw(a1, 3, Class.class, 0);
            v666 = env;
            if (Object.class == 0) {
                // goto LABEL_703;
            }
            NativeSupport.raw(a1, v730, 0, Object.class);
            v685 = env;
            v736 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v730[1] = v736;
            v730[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_702;
            }
            v739 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_702;
            }
            v666 = env;
            if (Object.class == 0) {
                // goto LABEL_703;
            }
            v741 = NativeSupport.raw(a1, 3, Object.class, 0, v730, v722);
            v741[0] = v713;
            v741[1] = aBxes;
            v741[2] = v739;
            if (InternalUtil.class == 0) {
                // goto LABEL_702;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_702;
            }
            v908 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_702;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_702;
            }
            v908 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_702;
            }
            v747 = NewGlobalRef(v908);
            v908 = sub_46EF4360ED20(a1, 34887, v747);
            // label LABEL_689:
            v666 = env;
            v749 = NativeSupport.raw(a1, 3, Object.class, 0, v700);
            v749[0] = v711;
            if (Long.class == 0) {
                // goto LABEL_702;
            }
            if (Long.class == 0) {
                // goto LABEL_702;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_702;
            }
            v755 = Long.valueOf();
            v749[1] = v755;
            if (NativeSupport.hasException()) {
                // goto LABEL_702;
            }
            v756 = Long.valueOf();
            v749[2] = v756;
            if (NativeSupport.hasException()) {
                // goto LABEL_702;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_702;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_702;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_702;
            }
            v760 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_702;
            }
            if (Boolean.class == 0) {
                // goto LABEL_702;
            }
            if (self.booleanValue == 0) {
                // goto LABEL_702;
            }
            v905 = (int)(v760.booleanValue());
            if (NativeSupport.hasException()) {
                // goto LABEL_702;
            }
            v906 = v912;
            if (((int)v912) == 0) {
                v288 = v905 != 0;
            }
            // goto LABEL_774;
            // label LABEL_703:
            v762 = NativeSupport.raw(a1);
            // goto LABEL_706;
            // label LABEL_705:
            v762 = NativeSupport.raw(a1);
            // goto LABEL_706;
            // label LABEL_702:
            v762 = NativeSupport.exceptionOccurred();
            // label LABEL_706:
            v200 = env;
            if (Pl.class == 0) {
                // goto LABEL_836;
            }
            if ((NativeSupport.raw(a1, v762, Pl.class)) == 0) {
                // goto LABEL_319;
            }
            if (((int)(NativeSupport.raw(34889, v908))) == 0) {
                v765 = Object.lookup();
                return;
                v767 = new Class[3];
                v767[0] = MethodHandles.Lookup.class;
                v767[1] = String.class;
                v767[2] = MethodType.class;
                v774 = MethodType.methodType();
                return;
                v765.findStatic();
                return;
                v779 = new Class[3];
                v779[0] = Object.class;
                v779[1] = Long.TYPE;
                v779[2] = Long.TYPE;
                v788 = MethodType.methodType();
                v790 = new Object[3];
                v790[0] = v765;
                v790[1] = aBxes;
                v790[2] = v788;
                v908 = InternalUtil.invokeMethodHandle();
                v908 = InternalUtil.spreadOf();
                v796 = NewGlobalRef(v908);
                v908 = sub_46EF4360ED20(a1, 34889, v796);
            }
            v798 = new Object[3];
            v798[0] = v762;
            v803 = Long.valueOf();
            v798[1] = v803;
            v804 = Long.valueOf();
            v798[2] = v804;
            v808 = InternalUtil.invokeSpread();
            if (v808 == 0) {
                // label LABEL_243:
                return;
            }
            // label LABEL_186:
            Throw();
            return;
            // label LABEL_704:
            v762 = NativeSupport.raw(a1);
            // goto LABEL_706;
            // goto LABEL_562;
            // goto LABEL_562;
            // goto LABEL_567;
            // label LABEL_561:
            v614 = NativeSupport.exceptionOccurred();
            // goto LABEL_563;
            // label LABEL_566:
            v614 = NativeSupport.raw(a1);
            // goto LABEL_563;
        }
        // label LABEL_774:
        // label LABEL_245:
        // goto LABEL_246;
        v325 = env;
        if (NullPointerException.class == 0) {
            v198 = NativeSupport.raw(a1);
            v203 = env;
            if ((NativeSupport.raw(a1, v198, Pl.class)) == 0) {
                // goto LABEL_319;
            }
            // goto LABEL_286;
            // goto LABEL_318;
        }
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        if (NativeSupport.hasException()) {
            // label LABEL_284:
            v198 = NativeSupport.exceptionOccurred();
            v200 = env;
            if (Pl.class == 0) {
                // goto LABEL_836;
            }
            if ((NativeSupport.raw(a1, v198, Pl.class)) == 0) {
                // goto LABEL_319;
            }
            // label LABEL_286:
            if (((int)(NativeSupport.raw(34891, v908))) != 0) {
                // goto LABEL_176;
            }
            v328 = Object.lookup();
            return;
            v330 = new Class[3];
            v330[0] = MethodHandles.Lookup.class;
            v330[1] = String.class;
            v330[2] = MethodType.class;
            v337 = MethodType.methodType();
            return;
            v328.findStatic();
            return;
            v342 = new Class[3];
            v342[0] = Object.class;
            v342[1] = Long.TYPE;
            v342[2] = Long.TYPE;
            v351 = MethodType.methodType();
            v353 = new Object[3];
            v353[0] = v328;
            v353[1] = aBxes;
            v353[2] = v351;
            v908 = InternalUtil.invokeMethodHandle();
            v908 = InternalUtil.spreadOf();
            v248 = NewGlobalRef(v908);
            // goto LABEL_215;
        }
        // label LABEL_246:
        if (hz.class == 0) {
            // goto LABEL_284;
        }
        if (self.M == 0) {
            // goto LABEL_284;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_284;
        }
        if (!false) {
        }
        v907 = 0;
        if (v198.M != 0) {
            v198.M.T(&0);
            return;
        }
        // label LABEL_838:
        // goto LABEL_243;
    }

    // native EA: 0x46ef3b0e2360  ((La/JT;)V)
    // lift confidence: low
    public void U(JT arg0) {
            long v10;
            long v15;
            long v16;
            long v20;
            byte v22;
            long v24;
            long v25;
            long v30;
            long v31;
            long v35;
            byte v37;
            long v39;
            long v40;
            long v45;
            long v46;
            long v50;
            long v52;
            long v54;
            long v56;
            long v58;
            long v65;
            long v72;
            long v78;
            long v81;
            long v83;
            long v89;
            long v91;
            long v92;
            long v93;
            long v95;
            long v97;
            long v99;
            long v101;
            long v107;
            long v108;
            long v112;
            long v114;
            long v116;
            long v123;
            long v128;
            long v131;
            long v139;
            long v141;
            long v147;
            long v149;
            long v150;
            long v156;
            long v160;
            long v166;
            long v168;
            long v174;
            long v178;
            long v180;
            long v186;
            long v189;
            long v191;
            long v197;
            long v199;
            long v202;
            long v206;
            long v209;
            long v212;
            long v214;
            long v220;
            long v223;
            long v228;
            long v229;
            long v233;
            long v237;
            long v243;
            long v253;
            long v259;
            long v262;
            long v264;
            long v270;
            long v273;
            long v278;
            long v279;
            long v283;
            long v286;
            long v291;
            long v292;
            long v296;
            long v298;
            long v300;
            long v305;
            long v306;
            long v310;
            long v312;
            long v314;
            long v316;
            long v318;
            long v324;
            long v328;
            long v334;
            long v337;
            long v339;
            long v345;
            long v347;
            long v350;
            long v352;
            long v358;
            long v364;
            long v370;
            long v374;
            long v376;
            long v382;
            long v432;
            long v433;
            long v439;
            long v443;
            long v446;
            long v451;
            long v453;
            long v457;
            long v459;
            long v465;
            long v468;
            long v473;
            long v474;
            long v480;
            long v482;
            long v485;
            long v488;
            long v495;
            long v501;
            long v504;
            long v506;
            long v512;
            long v515;
            long v520;
            long v521;
            long v525;
            byte v527;
            long v530;
            long v536;
            long v541;
            long v549;
            long v551;
            long v557;
            long v559;
            long v564;
            long v565;
            long v572;
            long v574;
            long v585;
            long v588;
            long v590;
            long v592;
            long v595;
            long v603;
            long v608;
            long v612;
            long v616;
            long v618;
            long v621;
            long v623;
            long v629;
            long v633;
            long v643;
            long v645;
            long v649;
            long v653;
            long v658;
            long v659;
            long v663;
            long v666;
            long v668;
            long v670;
            long v676;
            long v680;
            long v689;
            long v691;
            long v697;
            long v699;
            long v704;
            long v705;
            long v709;
            long v711;
            long v717;
            long v721;
            long v729;
            long v731;
            long v735;
            long v737;
            long v742;
            long v743;
            long v751;
            long v753;
            long v762;
            long v771;
            long v777;
            long v780;
            long v788;
            long v793;
            long v800;
            long v804;
            long v808;
            long v811;
            long v815;
            long v819;
            long v821;
            long v827;
            long v835;
            long v845;
            long v847;
            long v851;
            long v855;
            long v861;
            long v862;
            long v866;
            long v918;
            long v924;
            long v931;
            long v937;
            long v940;
            long v942;
            long v948;
            long v954;
            long v961;
            long v965;
            long v972;
            long v974;
            long v989;
            long v998;
            long v999;
            long v1000;
            long v1001;
            long v1002;
            long v1005;
            long v1006;
            long v1007;
            long v1008;
            long v1009;

        if (((int)(NativeSupport.raw(34870, v998))) == 0) {
            v56 = Object.lookup();
            return;
            v58 = new Class[3];
            v58[0] = MethodHandles.Lookup.class;
            v58[1] = String.class;
            v58[2] = MethodType.class;
            v65 = MethodType.methodType();
            v56.findStatic();
            v72 = new Class[2];
            v78 = GetStaticObjectField(Long.class);
            v72[0] = v78;
            v72[1] = Long.TYPE;
            v81 = MethodType.methodType();
            v83 = new Object[3];
            v83[0] = v56;
            v83[1] = aBxes;
            v83[2] = v81;
            v998 = InternalUtil.invokeMethodHandle();
            v998 = InternalUtil.spreadOf();
            v89 = NewGlobalRef(v998);
            v998 = sub_46EF4360ED20(a1, 34870, v89);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        v22 = v20.booleanValue();
        if (((int)(NativeSupport.raw(34871, v998))) != 0) {
            // goto LABEL_18;
        }
        if (Object.class == 0) {
            // goto LABEL_75;
        }
        if (lookup == 0) {
            // goto LABEL_75;
        }
        v91 = Object.lookup();
        // goto LABEL_75;
        v149 = env;
        if (Class.class == 0) {
            // goto LABEL_152;
        }
        v150 = NativeSupport.raw(a1, 3, Class.class, 0);
        v149 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_152;
        }
        NativeSupport.raw(a1, v150, 0, MethodHandles.Lookup.class);
        v149 = env;
        if (String.class == 0) {
            // goto LABEL_152;
        }
        NativeSupport.raw(a1, v150, 1, String.class);
        v149 = env;
        if (MethodType.class == 0) {
            // goto LABEL_152;
        }
        NativeSupport.raw(a1, v150, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_75;
        }
        v156 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_75;
        }
        if (hz.class == 0) {
            // goto LABEL_75;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_75;
        }
        v160 = env;
        if (self.findStatic == 0) {
            v92 = NativeSupport.raw(a1);
            // goto LABEL_76;
        }
        NativeSupport.raw(a1, aBxes);
        v1000 = v91.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_75;
        }
        if (Boolean.class == 0) {
            // goto LABEL_75;
        }
        v166 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_156;
        }
        v1002 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v149 = env;
        if (Class.class == 0) {
            // goto LABEL_152;
        }
        v168 = NativeSupport.raw(a1, 3, Class.class, 0);
        v149 = env;
        if (Object.class == 0) {
            // goto LABEL_152;
        }
        NativeSupport.raw(a1, v168, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_75;
        }
        v166 = env;
        if (Long.TYPE == 0) {
            // label LABEL_156:
            v92 = NativeSupport.raw(a1);
            // goto LABEL_76;
        }
        v174 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v168[1] = v174;
        v168[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_75;
        }
        v178 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_75;
        }
        v149 = env;
        if (Object.class == 0) {
            // label LABEL_152:
            v92 = NativeSupport.raw(a1);
            // goto LABEL_76;
        }
        v180 = NativeSupport.raw(a1, 3, Object.class, 0, v168, v156);
        v180[0] = v91;
        v180[1] = "\u00ff";
        v180[2] = v178;
        if (InternalUtil.class == 0) {
            // goto LABEL_75;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_75;
        }
        v998 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_75;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_75;
        }
        v998 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_75;
        }
        v186 = NewGlobalRef(v998);
        v998 = sub_46EF4360ED20(a1, 34871, v186);
        // label LABEL_18:
        v24 = env;
        if (Object.class == 0) {
            v93 = NativeSupport.raw(a1);
            v99 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_771;
            }
            if ((NativeSupport.raw(a1, v93, Pl.class)) == 0) {
                // label LABEL_771:
                Throw(v93);
                return;
            }
            // goto LABEL_84;
        }
        v25 = NativeSupport.raw(a1, 3, Object.class, 0);
        v25[0] = self;
        if (Long.class == 0) {
            // goto LABEL_79;
        }
        if (Long.class == 0) {
            // goto LABEL_79;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_79;
        }
        v30 = Long.valueOf();
        v25[1] = v30;
        if (NativeSupport.hasException()) {
            // goto LABEL_75;
        }
        v31 = Long.valueOf();
        v25[2] = v31;
        if (NativeSupport.hasException()) {
            // goto LABEL_75;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_79;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_79;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_79;
        }
        v35 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_75:
            v92 = NativeSupport.exceptionOccurred();
            // label LABEL_76:
            v95 = env;
            if (Pl.class == 0) {
                // goto LABEL_341;
            }
            if ((NativeSupport.raw(a1, v92, Pl.class)) == 0) {
                // goto LABEL_771;
            }
            // goto LABEL_84;
        }
        // label LABEL_79:
        v93 = NativeSupport.exceptionOccurred();
        v97 = env;
        if (Pl.class == 0) {
            // goto LABEL_770;
        }
        if ((NativeSupport.raw(a1, v93, Pl.class)) == 0) {
            // goto LABEL_771;
        }
        // label LABEL_84:
        if (((int)(NativeSupport.raw(34874, v998))) == 0) {
            v114 = Object.lookup();
            return;
            v116 = new Class[3];
            v116[0] = MethodHandles.Lookup.class;
            v116[1] = String.class;
            v116[2] = MethodType.class;
            v123 = MethodType.methodType();
            return;
            v114.findStatic();
            return;
            v128 = new Class[3];
            v131 = env;
            NativeSupport.raw(a1, v128, 0, Object.class);
            v128[1] = Long.TYPE;
            v128[2] = Long.TYPE;
            v139 = MethodType.methodType();
            v141 = new Object[3];
            v141[0] = v114;
            v141[1] = aBxes;
            v141[2] = v139;
            v998 = InternalUtil.invokeMethodHandle();
            v998 = InternalUtil.spreadOf();
            v147 = NewGlobalRef(v998);
            v998 = sub_46EF4360ED20(a1, 34874, v147);
        }
        v101 = new Object[3];
        v101[0] = v93;
        v107 = Long.valueOf();
        v101[1] = v107;
        v108 = Long.valueOf();
        v101[2] = v108;
        v112 = InternalUtil.invokeSpread();
        if (v112 == 0) {
            // goto LABEL_833;
        }
        // goto LABEL_340;
        v37 = v35.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_75;
        }
        if (v22 == 0) {
            // goto LABEL_241;
        }
        if (v37 == 0) {
            return;
        }
        if (((int)(NativeSupport.raw(34875, v998))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_160;
            }
            if (lookup == 0) {
                // goto LABEL_160;
            }
            v189 = Object.lookup();
            // goto LABEL_160;
            v39 = env;
            if (Class.class == 0) {
                // goto LABEL_326;
            }
            v191 = NativeSupport.raw(a1, 3, Class.class, 0);
            v39 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_326;
            }
            NativeSupport.raw(a1, v191, 0, MethodHandles.Lookup.class);
            v39 = env;
            if (String.class == 0) {
                // goto LABEL_326;
            }
            NativeSupport.raw(a1, v191, 1, String.class);
            v39 = env;
            if (MethodType.class == 0) {
                // goto LABEL_326;
            }
            NativeSupport.raw(a1, v191, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_160;
            }
            v197 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_160;
            }
            // goto LABEL_160;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_160;
            }
            v199 = env;
            if (self.findStatic == 0) {
                // goto LABEL_371;
            }
            v954 = NativeSupport.raw(a1, aBxes);
            v1000 = v189.findStatic();
            // goto LABEL_160;
            v39 = env;
            if (Class.class == 0) {
                // goto LABEL_326;
            }
            v202 = NativeSupport.raw(a1, 2, Class.class, 0, v954, v197);
            if (Long.class == 0) {
                // goto LABEL_160;
            }
            v206 = env;
            v209 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v202[0] = v209;
            v202[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_160;
            }
            v212 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_160;
            }
            v39 = env;
            if (Object.class == 0) {
                // goto LABEL_326;
            }
            v214 = NativeSupport.raw(a1, 3, Object.class, 0, v202);
            v214[0] = v189;
            v214[1] = "A";
            v214[2] = v212;
            if (InternalUtil.class == 0) {
                // goto LABEL_160;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_160;
            }
            v998 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_160;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_160;
            }
            v998 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_160;
            }
            v220 = NewGlobalRef(v998);
            v998 = sub_46EF4360ED20(a1, 34875, v220);
        }
        v39 = env;
        if (Object.class == 0) {
            // label LABEL_326:
            v54 = NativeSupport.raw(a1);
            // goto LABEL_327;
        }
        v40 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_160;
        }
        if (Long.class == 0) {
            // goto LABEL_160;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_160;
        }
        v45 = Long.valueOf();
        v40[0] = v45;
        if (NativeSupport.hasException()) {
            // goto LABEL_160;
        }
        v46 = Long.valueOf();
        v40[1] = v46;
        if (NativeSupport.hasException()) {
            // goto LABEL_160;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_160;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_160;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_160;
        }
        v50 = InternalUtil.invokeSpread();
        v52 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_44:
            v54 = NativeSupport.raw(a1);
            // goto LABEL_327;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_160;
        }
        if (((int)(NativeSupport.raw(34876, v998))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_160;
            }
            if (lookup == 0) {
                // goto LABEL_160;
            }
            v350 = Object.lookup();
            // goto LABEL_160;
            v39 = env;
            if (Class.class == 0) {
                // goto LABEL_326;
            }
            v352 = NativeSupport.raw(a1, 3, Class.class, 0);
            v39 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_326;
            }
            NativeSupport.raw(a1, v352, 0, MethodHandles.Lookup.class);
            v39 = env;
            if (String.class == 0) {
                // goto LABEL_326;
            }
            NativeSupport.raw(a1, v352, 1, String.class);
            v39 = env;
            if (MethodType.class == 0) {
                // goto LABEL_326;
            }
            NativeSupport.raw(a1, v352, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_160;
            }
            v358 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_160;
            }
            if (hz.class == 0) {
                // goto LABEL_160;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_160;
            }
            v199 = env;
            v961 = NativeSupport.raw(a1, aBxes);
            v1000 = v350.findStatic();
            // goto LABEL_160;
            v39 = env;
            if (Class.class == 0) {
                // goto LABEL_326;
            }
            v364 = NativeSupport.raw(a1, 3, Class.class, 0, v961, v358);
            v39 = env;
            if (Object.class == 0) {
                // goto LABEL_326;
            }
            NativeSupport.raw(a1, v364, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_160;
            }
            v206 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_399;
            }
            v370 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v364[1] = v370;
            v364[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_160;
            }
            v374 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_160;
            }
            v39 = env;
            if (Object.class == 0) {
                // goto LABEL_326;
            }
            v376 = NativeSupport.raw(a1, 3, Object.class, 0, v364);
            v376[0] = v350;
            v376[1] = "\u00ff";
            v376[2] = v374;
            if (InternalUtil.class == 0) {
                // goto LABEL_160;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_160;
            }
            v998 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_160;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_160;
            }
            v998 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_160;
            }
            v382 = NewGlobalRef(v998);
            v998 = sub_46EF4360ED20(a1, 34876, v382);
            // goto LABEL_187;
            // label LABEL_371:
            v54 = NativeSupport.raw(a1);
            // goto LABEL_327;
        }
        // label LABEL_187:
        v39 = env;
        if (Object.class == 0) {
            // goto LABEL_326;
        }
        v223 = NativeSupport.raw(a1, 3, Object.class, 0, v40);
        v223[0] = v50;
        if (Long.class == 0) {
            // goto LABEL_160;
        }
        if (Long.class == 0) {
            // goto LABEL_160;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_160;
        }
        v228 = Long.valueOf();
        v223[1] = v228;
        if (NativeSupport.hasException()) {
            // goto LABEL_160;
        }
        v229 = Long.valueOf();
        v223[2] = v229;
        if (NativeSupport.hasException()) {
            // goto LABEL_160;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_160;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_160;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_160;
        }
        v233 = InternalUtil.invokeSpread();
        v52 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_44;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_160;
        }
        if (((int)(NativeSupport.raw(34879, v998))) != 0) {
            // goto LABEL_228;
        }
        if (Object.class == 0) {
            // goto LABEL_160;
        }
        if (lookup == 0) {
            // goto LABEL_160;
        }
        v999 = Object.lookup();
        // goto LABEL_160;
        v39 = env;
        if (Class.class == 0) {
            // goto LABEL_326;
        }
        v237 = NativeSupport.raw(a1, 3, Class.class, 0);
        v39 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_326;
        }
        NativeSupport.raw(a1, v237, 0, MethodHandles.Lookup.class);
        v39 = env;
        if (String.class == 0) {
            // goto LABEL_326;
        }
        NativeSupport.raw(a1, v237, 1, String.class);
        v39 = env;
        if (MethodType.class == 0) {
            // goto LABEL_326;
        }
        NativeSupport.raw(a1, v237, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_160;
        }
        v243 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_160;
        }
        if (hz.class == 0) {
            // goto LABEL_160;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_160;
        }
        v199 = env;
        if (self.findStatic == 0) {
            // goto LABEL_371;
        }
        NativeSupport.raw(a1, aBxes);
        v999 = v999.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_160;
        }
        if (Boolean.class == 0) {
            // goto LABEL_160;
        }
        v206 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_399;
        }
        v1001 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v39 = env;
        if (Class.class == 0) {
            // goto LABEL_326;
        }
        v253 = NativeSupport.raw(a1, 3, Class.class, 0);
        v39 = env;
        if (Object.class == 0) {
            // goto LABEL_326;
        }
        NativeSupport.raw(a1, v253, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_160:
            v54 = NativeSupport.exceptionOccurred();
            // goto LABEL_327;
        }
        v206 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_399;
        }
        v259 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v253[1] = v259;
        v253[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_160;
        }
        v262 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_160;
        }
        v39 = env;
        if (Object.class == 0) {
            // goto LABEL_326;
        }
        v264 = NativeSupport.raw(a1, 3, Object.class, 0, v253, v243);
        v264[0] = v999;
        v264[1] = "\u00ff";
        v264[2] = v262;
        if (InternalUtil.class == 0) {
            // goto LABEL_160;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_160;
        }
        v998 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_160;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_160;
        }
        v998 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_160;
        }
        v270 = NewGlobalRef(v998);
        v998 = sub_46EF4360ED20(a1, 34879, v270);
        // label LABEL_228:
        v39 = env;
        if (Object.class == 0) {
            // goto LABEL_326;
        }
        v273 = NativeSupport.raw(a1, 3, Object.class, 0, v223);
        v273[0] = v233;
        if (Long.class == 0) {
            // goto LABEL_160;
        }
        if (Long.class == 0) {
            // goto LABEL_160;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_160;
        }
        v278 = Long.valueOf();
        v273[1] = v278;
        if (NativeSupport.hasException()) {
            // goto LABEL_160;
        }
        v279 = Long.valueOf();
        v273[2] = v279;
        if (NativeSupport.hasException()) {
            // goto LABEL_160;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_160;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_160;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_160;
        }
        v283 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_160;
        }
        if (Boolean.class == 0) {
            // goto LABEL_160;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_160;
        }
        v37 = v283.booleanValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_160;
        }
        // label LABEL_241:
        if (v37 == 0) {
            return;
        }
        if (((int)(NativeSupport.raw(34882, v998))) == 0) {
            v316 = Object.lookup();
            return;
            v318 = new Class[3];
            v318[0] = MethodHandles.Lookup.class;
            v318[1] = String.class;
            v318[2] = MethodType.class;
            v324 = MethodType.methodType();
            return;
            v1000 = v316.findStatic();
            return;
            v328 = new Class[2];
            v334 = GetStaticObjectField(Long.class);
            v328[0] = v334;
            v328[1] = Long.TYPE;
            v337 = MethodType.methodType();
            v339 = new Object[3];
            v339[0] = v316;
            v339[1] = "A";
            v339[2] = v337;
            v998 = InternalUtil.invokeMethodHandle();
            v998 = InternalUtil.spreadOf();
            v345 = NewGlobalRef(v998);
            v998 = sub_46EF4360ED20(a1, 34882, v345);
        }
        v286 = new Object[2];
        v291 = Long.valueOf();
        v286[0] = v291;
        v292 = Long.valueOf();
        v286[1] = v292;
        v296 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(34883, v998))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_294;
            }
            if (lookup == 0) {
                // goto LABEL_294;
            }
            v347 = Object.lookup();
            // goto LABEL_294;
            v432 = env;
            if (Class.class == 0) {
                // goto LABEL_828;
            }
            v433 = NativeSupport.raw(a1, 3, Class.class, 0);
            v432 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_828;
            }
            NativeSupport.raw(a1, v433, 0, MethodHandles.Lookup.class);
            v432 = env;
            if (String.class == 0) {
                // goto LABEL_828;
            }
            NativeSupport.raw(a1, v433, 1, String.class);
            v432 = env;
            if (MethodType.class == 0) {
                // goto LABEL_828;
            }
            NativeSupport.raw(a1, v433, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_294;
            }
            v439 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_294;
            }
            if (hz.class == 0) {
                // goto LABEL_294;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_294;
            }
            v443 = env;
            if (self.findStatic == 0) {
                // goto LABEL_829;
            }
            v965 = NativeSupport.raw(a1, aBxes);
            v1000 = v347.findStatic();
            // goto LABEL_294;
            v432 = env;
            if (Class.class == 0) {
                // goto LABEL_828;
            }
            v446 = NativeSupport.raw(a1, 3, Class.class, 0, v965, v439);
            v432 = env;
            if (Object.class == 0) {
                // goto LABEL_828;
            }
            NativeSupport.raw(a1, v446, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_294;
            }
            v451 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_830;
            }
            v453 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v446[1] = v453;
            v446[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_294;
            }
            v457 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_294;
            }
            v432 = env;
            if (Object.class == 0) {
                // goto LABEL_828;
            }
            v459 = NativeSupport.raw(a1, 3, Object.class, 0, v446);
            v459[0] = v347;
            v459[1] = "\u00ff";
            v459[2] = v457;
            if (InternalUtil.class == 0) {
                // goto LABEL_294;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_294;
            }
            v998 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_294;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_294;
            }
            v998 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_294;
            }
            v465 = NewGlobalRef(v998);
            v998 = sub_46EF4360ED20(a1, 34883, v465);
        }
        v298 = env;
        if (Object.class == 0) {
            // label LABEL_755:
            v866 = NativeSupport.raw(a1);
            // label LABEL_756:
            v97 = env;
            if ((NativeSupport.raw(a1, v866, Pl.class)) == 0) {
                // goto LABEL_771;
            }
            // goto LABEL_758;
            // label LABEL_770:
            NativeSupport.raw(a1);
            // goto LABEL_771;
        }
        v300 = NativeSupport.raw(a1, 3, Object.class, 0, v286);
        v300[0] = v296;
        if (Long.class == 0) {
            // goto LABEL_754;
        }
        if (Long.class == 0) {
            // goto LABEL_754;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_754;
        }
        v305 = Long.valueOf();
        v300[1] = v305;
        if (NativeSupport.hasException()) {
            // goto LABEL_294;
        }
        v306 = Long.valueOf();
        v300[2] = v306;
        if (NativeSupport.hasException()) {
            // goto LABEL_294;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_754;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_754;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_754;
        }
        v310 = InternalUtil.invokeSpread();
        v312 = env;
        if ((NativeSupport.raw(a1)) != 0) {
            // label LABEL_294:
            v314 = NativeSupport.exceptionOccurred();
            // goto LABEL_295;
        }
        if (((int)(NativeSupport.raw(34886, v998))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_294;
            }
            if (lookup == 0) {
                // goto LABEL_294;
            }
            v999 = Object.lookup();
            // goto LABEL_294;
            v432 = env;
            if (Class.class == 0) {
                // goto LABEL_828;
            }
            v918 = NativeSupport.raw(a1, 3, Class.class, 0);
            v432 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_828;
            }
            NativeSupport.raw(a1, v918, 0, MethodHandles.Lookup.class);
            v432 = env;
            if (String.class == 0) {
                // goto LABEL_828;
            }
            NativeSupport.raw(a1, v918, 1, String.class);
            v432 = env;
            if (MethodType.class == 0) {
                // goto LABEL_828;
            }
            NativeSupport.raw(a1, v918, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_294;
            }
            v924 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_294;
            }
            if (hz.class == 0) {
                // goto LABEL_294;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_294;
            }
            v443 = env;
            if (self.findStatic == 0) {
                // goto LABEL_829;
            }
            v989 = NativeSupport.raw(a1, aBxes);
            v999 = v999.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_294;
            }
            if (Pg.class == 0) {
                // goto LABEL_294;
            }
            v432 = env;
            if (Class.class == 0) {
                // goto LABEL_828;
            }
            v931 = NativeSupport.raw(a1, 3, Class.class, 0, v989, v924);
            v432 = env;
            if (Object.class == 0) {
                // goto LABEL_828;
            }
            NativeSupport.raw(a1, v931, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_294;
            }
            v451 = env;
            v937 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v931[1] = v937;
            v931[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_294;
            }
            v940 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_294;
            }
            v432 = env;
            if (Object.class == 0) {
                // goto LABEL_828;
            }
            v942 = NativeSupport.raw(a1, 3, Object.class, 0, v931);
            v942[0] = v999;
            v942[1] = "\u00ff";
            v942[2] = v940;
            if (InternalUtil.class == 0) {
                // goto LABEL_294;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_294;
            }
            v998 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_294;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_294;
            }
            v998 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_294;
            }
            v948 = NewGlobalRef(v998);
            v998 = sub_46EF4360ED20(a1, 34886, v948);
            // goto LABEL_402;
            // label LABEL_830:
            v314 = NativeSupport.raw(a1);
            // goto LABEL_295;
        }
        // label LABEL_402:
        v298 = env;
        if (Object.class == 0) {
            // goto LABEL_755;
        }
        v468 = NativeSupport.raw(a1, 3, Object.class, 0, v300);
        v468[0] = v310;
        if (Long.class == 0) {
            // goto LABEL_754;
        }
        if (Long.class == 0) {
            // goto LABEL_754;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_754;
        }
        v473 = Long.valueOf();
        v468[1] = v473;
        if (NativeSupport.hasException()) {
            // goto LABEL_294;
        }
        v474 = Long.valueOf();
        v468[2] = v474;
        if (NativeSupport.hasException()) {
            // goto LABEL_294;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_754;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_754;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_754;
        }
        v999 = InternalUtil.invokeSpread();
        v312 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_263;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_294;
        }
        if (((int)(NativeSupport.raw(34888, v998))) != 0) {
            // goto LABEL_443;
        }
        if (Object.class == 0) {
            // goto LABEL_294;
        }
        if (lookup == 0) {
            // goto LABEL_294;
        }
        v480 = Object.lookup();
        // goto LABEL_294;
        v432 = env;
        if (Class.class == 0) {
            // goto LABEL_828;
        }
        v482 = NativeSupport.raw(a1, 3, Class.class, 0);
        v432 = env;
        // label LABEL_828:
        v314 = NativeSupport.raw(a1);
        // goto LABEL_295;
        NativeSupport.raw(a1, v482, 2, v485);
        if (methodType == 0) {
            // goto LABEL_294;
        }
        v488 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_294;
        }
        // goto LABEL_294;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_294;
        }
        v443 = env;
        if (self.findStatic == 0) {
            // label LABEL_829:
            v314 = NativeSupport.raw(a1);
            // goto LABEL_295;
        }
        NativeSupport.raw(a1, aBxes);
        v1000 = v480.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_294;
        }
        if (Boolean.class == 0) {
            // goto LABEL_294;
        }
        v451 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_830;
        }
        NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v432 = env;
        if (Class.class == 0) {
            // goto LABEL_828;
        }
        v495 = NativeSupport.raw(a1, 3, Class.class, 0);
        v432 = env;
        if (Object.class == 0) {
            // goto LABEL_828;
        }
        NativeSupport.raw(a1, v495, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_294;
        }
        v451 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_830;
        }
        v501 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v495[1] = v501;
        v495[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_294;
        }
        v504 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_294;
        }
        v432 = env;
        if (Object.class == 0) {
            // goto LABEL_828;
        }
        v506 = NativeSupport.raw(a1, 3, Object.class, 0, v495, v488);
        v506[0] = v480;
        v506[1] = aBxes;
        v506[2] = v504;
        if (InternalUtil.class == 0) {
            // goto LABEL_294;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_294;
        }
        v998 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_294;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_294;
        }
        v998 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_294;
        }
        v512 = NewGlobalRef(v998);
        v998 = sub_46EF4360ED20(a1, 34888, v512);
        // label LABEL_443:
        v298 = env;
        if (Object.class == 0) {
            // goto LABEL_755;
        }
        v515 = NativeSupport.raw(a1, 3, Object.class, 0, v468);
        v515[0] = v999;
        if (Long.class == 0) {
            // goto LABEL_754;
        }
        if (Long.class == 0) {
            // goto LABEL_754;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_754;
        }
        v520 = Long.valueOf();
        v515[1] = v520;
        if (NativeSupport.hasException()) {
            // goto LABEL_294;
        }
        v521 = Long.valueOf();
        v515[2] = v521;
        if (NativeSupport.hasException()) {
            // goto LABEL_294;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_754;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_754;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_754;
        }
        v525 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_294;
        }
        // label LABEL_754:
        v866 = NativeSupport.exceptionOccurred();
        // goto LABEL_756;
        v527 = v525.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_294;
        }
        if (v527 == 0) {
            return;
        }
        if (((int)(NativeSupport.raw(34892, v998))) == 0) {
            v999 = Object.lookup();
            return;
            v530 = new Class[3];
            v530[0] = MethodHandles.Lookup.class;
            v530[1] = String.class;
            v530[2] = MethodType.class;
            v536 = MethodType.methodType();
            return;
            v999 = v999.findStatic();
            return;
            v541 = new Class[2];
            v541[0] = Long.TYPE;
            v541[1] = Long.TYPE;
            v549 = MethodType.methodType();
            v551 = new Object[3];
            v551[0] = v999;
            v551[1] = aBxes;
            v551[2] = v549;
            v998 = InternalUtil.invokeMethodHandle();
            v998 = InternalUtil.spreadOf();
            v557 = NewGlobalRef(v998);
            v998 = sub_46EF4360ED20(a1, 34892, v557);
        }
        v559 = new Object[2];
        v564 = Long.valueOf();
        v559[0] = v564;
        v565 = Long.valueOf();
        v559[1] = v565;
        v1009 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(34893, v998))) == 0) {
            v1006 = Object.lookup();
            v572 = env;
            NativeSupport.raw(a1, Boolean.class);
            v574 = new Class[1];
            v574[0] = Object.class;
            v1008 = MethodType.methodType();
            v585 = new Class[1];
            v588 = env;
            NativeSupport.raw(a1, v585, 0);
            v972 = (int)(((int)(v585 >>> 32)) >>> 32);
            v590 = MethodType.methodType();
            return;
            v972 = 6;
            v1005 = MethodHandleNatives.linkMethodHandleConstant();
            v592 = new Class[1];
            v592[0] = Pg.class;
            v1002 = MethodType.methodType();
            return;
            v595 = new Class[6];
            v595[0] = MethodHandles.Lookup.class;
            v595[1] = String.class;
            v595[2] = MethodType.class;
            v595[3] = MethodType.class;
            v595[4] = MethodHandle.class;
            v595[5] = MethodType.class;
            v603 = MethodType.methodType();
            return;
            v1001 = v1006.findStatic();
            return;
            v974 = new Class[0];
            v608 = MethodType.methodType();
            v612 = new Object[6];
            v612[0] = v1006;
            v612[1] = "test";
            v612[2] = v608;
            v612[3] = v1008;
            v612[4] = v1005;
            v612[5] = v1002;
            v998 = InternalUtil.invokeMethodHandle();
            v998 = InternalUtil.spreadOf();
            v616 = NewGlobalRef(v998);
            v998 = sub_46EF4360ED20(a1, 34893, v616);
        }
        v618 = new Object[0];
        v1000 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(34894, v998))) == 0) {
            v621 = Object.lookup();
            return;
            v623 = new Class[3];
            v623[0] = MethodHandles.Lookup.class;
            v623[1] = String.class;
            v623[2] = MethodType.class;
            v629 = MethodType.methodType();
            return;
            v1002 = v621.findStatic();
            return;
            v633 = new Class[4];
            v633[0] = Object.class;
            v633[1] = Object.class;
            v633[2] = Long.TYPE;
            v633[3] = Long.TYPE;
            v643 = MethodType.methodType();
            v645 = new Object[3];
            v645[0] = v621;
            v645[1] = "\u00ff";
            v645[2] = v643;
            v998 = InternalUtil.invokeMethodHandle();
            v998 = InternalUtil.spreadOf();
            v649 = NewGlobalRef(v998);
            v998 = sub_46EF4360ED20(a1, 34894, v649);
        }
        v653 = new Object[4];
        v653[0] = v1009;
        v653[1] = v1000;
        v658 = Long.valueOf();
        v653[2] = v658;
        v659 = Long.valueOf();
        v653[3] = v659;
        v663 = InternalUtil.invokeSpread();
        v666 = env;
        if ((NativeSupport.raw(a1, v663, C01.class)) == 0) {
            // label LABEL_832:
            // goto LABEL_833;
        }
        if (v663 == 0) {
            return;
        }
        if (((int)(NativeSupport.raw(34896, v998))) == 0) {
            v668 = Object.lookup();
            return;
            v670 = new Class[3];
            v670[0] = MethodHandles.Lookup.class;
            v670[1] = String.class;
            v670[2] = MethodType.class;
            v676 = MethodType.methodType();
            return;
            v999 = v668.findStatic();
            return;
            v680 = new Class[3];
            v680[0] = Object.class;
            v680[1] = Long.TYPE;
            v680[2] = Long.TYPE;
            v689 = MethodType.methodType();
            v691 = new Object[3];
            v691[0] = v668;
            v691[1] = "\u00ff";
            v691[2] = v689;
            v998 = InternalUtil.invokeMethodHandle();
            v998 = InternalUtil.spreadOf();
            v697 = NewGlobalRef(v998);
            v998 = sub_46EF4360ED20(a1, 34896, v697);
        }
        v699 = new Object[3];
        v699[0] = arg0;
        v704 = Long.valueOf();
        v699[1] = v704;
        v705 = Long.valueOf();
        v699[2] = v705;
        v1009 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(34897, v998))) == 0) {
            v709 = Object.lookup();
            return;
            v711 = new Class[3];
            v711[0] = MethodHandles.Lookup.class;
            v711[1] = String.class;
            v711[2] = MethodType.class;
            v717 = MethodType.methodType();
            return;
            v1000 = v709.findStatic();
            return;
            v721 = new Class[2];
            v721[0] = Long.TYPE;
            v721[1] = Long.TYPE;
            v729 = MethodType.methodType();
            v731 = new Object[3];
            v731[0] = v709;
            v731[1] = "A";
            v731[2] = v729;
            v998 = InternalUtil.invokeMethodHandle();
            v998 = InternalUtil.spreadOf();
            v735 = NewGlobalRef(v998);
            v998 = sub_46EF4360ED20(a1, 34897, v735);
        }
        v737 = new Object[2];
        v742 = Long.valueOf();
        v737[0] = v742;
        v743 = Long.valueOf();
        v737[1] = v743;
        v1001 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(34899, v998))) == 0) {
            v1006 = Object.lookup();
            v751 = env;
            NativeSupport.raw(a1, Boolean.class);
            v753 = new Class[1];
            v753[0] = Object.class;
            v1007 = MethodType.methodType();
            v762 = new Class[3];
            v762[0] = SI.class;
            v762[1] = Long.TYPE;
            v762[2] = C01.class;
            v771 = MethodType.methodType();
            v1008 = MethodHandleNatives.linkMethodHandleConstant();
            v777 = new Class[1];
            v777[0] = C01.class;
            v1005 = MethodType.methodType();
            return;
            v780 = new Class[6];
            v780[0] = MethodHandles.Lookup.class;
            v780[1] = String.class;
            v780[2] = MethodType.class;
            v780[3] = MethodType.class;
            v780[4] = MethodHandle.class;
            v780[5] = MethodType.class;
            v788 = MethodType.methodType();
            return;
            v1006 = v1006.findStatic();
            return;
            v793 = new Class[3];
            v793[0] = hz.class;
            v793[1] = SI.class;
            v793[2] = Long.TYPE;
            v800 = MethodType.methodType();
            v804 = new Object[6];
            v804[0] = v1006;
            v804[1] = "test";
            v804[2] = v800;
            v804[3] = v1007;
            v804[4] = v1008;
            v804[5] = v1005;
            v998 = InternalUtil.invokeMethodHandle();
            v998 = InternalUtil.spreadOf();
            v808 = NewGlobalRef(v998);
            v998 = sub_46EF4360ED20(a1, 34899, v808);
        }
        v811 = new Object[3];
        v811[0] = self;
        v811[1] = v1009;
        v815 = Long.valueOf();
        v811[2] = v815;
        v999 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(34901, v998))) == 0) {
            v819 = Object.lookup();
            return;
            v821 = new Class[3];
            v821[0] = MethodHandles.Lookup.class;
            v821[1] = String.class;
            v821[2] = MethodType.class;
            v827 = MethodType.methodType();
            return;
            v1000 = v819.findStatic();
            v835 = new Class[6];
            v835[0] = Object.class;
            v835[1] = Object.class;
            v835[2] = Object.class;
            v835[3] = Object.class;
            v835[4] = Long.TYPE;
            v835[5] = Long.TYPE;
            v845 = MethodType.methodType();
            v847 = new Object[3];
            v847[0] = v819;
            v847[1] = "\u00ff";
            v847[2] = v845;
            v998 = InternalUtil.invokeMethodHandle();
            v998 = InternalUtil.spreadOf();
            v851 = NewGlobalRef(v998);
            v998 = sub_46EF4360ED20(a1, 34901, v851);
        }
        v855 = new Object[6];
        v855[0] = arg0;
        v855[1] = v1001;
        v855[2] = v663;
        v855[3] = v999;
        v861 = Long.valueOf();
        v855[4] = v861;
        v862 = Long.valueOf();
        v855[5] = v862;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef3b0ed510  ((La/Y5;)V)
    // lift confidence: low
    public void b(Y5 arg0) {
        // assembly fallback; JNI calls observed: GetStaticLongField, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, SetBooleanField, ExceptionCheck, ExceptionCheck, NewObjectArray
        return;
    }

    // native EA: 0x46ef3b0fed90  ((La/SI;JLa/C01;)Z)
    // lift confidence: low
    private boolean lambda$onAttackItem$0(SI arg0, long arg1, C01 arg2) {
            long v12;
            long v14;
            long v19;
            long v20;
            long v24;
            long v28;
            long v29;
            long v35;
            long v36;
            long v40;
            long v42;
            long v48;
            long v49;
            long v53;
            long v61;
            long v63;
            long v70;
            long v78;
            long v84;
            long v87;
            long v89;
            long v95;
            long v97;
            long v98;
            long v100;
            long v107;
            long v111;
            long v114;
            long v118;
            long v121;
            long v124;
            long v126;
            long v132;
            long v134;
            long v136;
            long v142;
            long v150;
            long v156;
            long v160;
            long v162;
            long v168;
            long v171;
            long v173;
            long v174;
            long v180;
            long v181;
            long v185;
            long v187;
            long v188;
            long v190;
            long v197;
            long v199;
            long v204;
            long v205;
            long v210;
            long v212;
            long v215;
            long v216;
            long v220;
            long v225;
            long v226;
            long v230;
            long v231;
            long v234;
            long v236;
            long v243;
            long v248;
            long v257;
            long v259;
            long v265;
            long v267;
            long v269;
            long v275;
            long v280;
            long v282;
            long v288;
            long v294;
            long v302;
            long v304;
            long v310;
            long v312;
            long v317;
            long v318;
            long v322;
            long v328;
            long v330;
            long v337;
            long v346;
            long v353;
            long v355;
            long v361;
            long v363;
            long v367;
            long v371;
            long v375;
            long v380;
            long v382;
            long v389;
            long v397;
            long v406;
            long v408;
            long v414;
            long v416;
            long v421;
            long v422;
            long v426;
            long v433;
            long v435;
            long v442;
            long v450;
            long v459;
            long v461;
            long v467;
            long v469;
            long v474;
            long v475;
            long v481;
            long v483;
            long v494;
            long v495;
            long v496;
            long v497;
            long v500;
            long v502;

        v12 = hz.a ^ arg1;
        if (((int)(NativeSupport.raw(34902, v494))) == 0) {
            v61 = Object.lookup();
            return false;
            v63 = new Class[3];
            v63[0] = MethodHandles.Lookup.class;
            v63[1] = String.class;
            v63[2] = MethodType.class;
            v70 = MethodType.methodType();
            v61.findStatic();
            v78 = new Class[2];
            v84 = GetStaticObjectField(Long.class);
            v78[0] = v84;
            v78[1] = Long.TYPE;
            v87 = MethodType.methodType();
            v89 = new Object[3];
            v89[0] = v61;
            v89[1] = aBxes;
            v89[2] = v87;
            v494 = InternalUtil.invokeMethodHandle();
            v494 = InternalUtil.spreadOf();
            v95 = NewGlobalRef(v494);
            v494 = sub_46EF4360ED20(a1, 34902, v95);
        }
        v14 = new Object[2];
        v19 = Long.valueOf();
        v14[0] = v19;
        v20 = Long.valueOf();
        v14[1] = v20;
        v24 = InternalUtil.invokeSpread();
        v495 = (int)(v24.booleanValue());
        if (((int)(NativeSupport.raw(34904, v494))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_87;
            }
            if (lookup == 0) {
                // goto LABEL_87;
            }
            v97 = Object.lookup();
            // goto LABEL_87;
            v28 = env;
            if (Class.class == 0) {
                // goto LABEL_141;
            }
            v100 = NativeSupport.raw(a1, 3, Class.class, 0);
            v28 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_141;
            }
            NativeSupport.raw(a1, v100, 0, MethodHandles.Lookup.class);
            v28 = env;
            if (String.class == 0) {
                // goto LABEL_141;
            }
            NativeSupport.raw(a1, v100, 1, String.class);
            v28 = env;
            if (MethodType.class == 0) {
                // goto LABEL_141;
            }
            NativeSupport.raw(a1, v100, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_87;
            }
            v107 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            if (hz.class == 0) {
                // goto LABEL_87;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_87;
            }
            v111 = env;
            if (self.findStatic == 0) {
                // goto LABEL_228;
            }
            v481 = NativeSupport.raw(a1, aBxes);
            v500 = v97.findStatic();
            // goto LABEL_87;
            v28 = env;
            if (Class.class == 0) {
                // goto LABEL_141;
            }
            v114 = NativeSupport.raw(a1, 2, Class.class, 0, v481, v107, MethodHandles.Lookup.class, v494);
            if (Long.class == 0) {
                // goto LABEL_87;
            }
            v118 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_248;
            }
            v121 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v114[0] = v121;
            v114[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_87;
            }
            v124 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            v28 = env;
            if (Object.class == 0) {
                // goto LABEL_141;
            }
            v126 = NativeSupport.raw(a1, 3, Object.class, 0, v114);
            v126[0] = v97;
            v126[1] = aBxes;
            v126[2] = v124;
            if (InternalUtil.class == 0) {
                // goto LABEL_87;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_87;
            }
            v494 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_87;
            }
            v494 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            v132 = NewGlobalRef(v494);
            v494 = sub_46EF4360ED20(a1, 34904, v132);
        }
        v28 = env;
        if (Object.class == 0) {
            // goto LABEL_141;
        }
        v29 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_87;
        }
        if (Long.class == 0) {
            // goto LABEL_87;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_87;
        }
        v35 = Long.valueOf();
        v29[0] = v35;
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        v36 = Long.valueOf();
        v29[1] = v36;
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_87;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_87;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_87;
        }
        v40 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        if (((int)(NativeSupport.raw(34906, v494))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_87;
            }
            if (lookup == 0) {
                // goto LABEL_87;
            }
            v134 = Object.lookup();
            // goto LABEL_87;
            v28 = env;
            if (Class.class == 0) {
                // goto LABEL_141;
            }
            v136 = NativeSupport.raw(a1, 3, Class.class, 0);
            v28 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_141;
            }
            NativeSupport.raw(a1, v136, 0, MethodHandles.Lookup.class);
            v28 = env;
            if (String.class == 0) {
                // goto LABEL_141;
            }
            NativeSupport.raw(a1, v136, 1, String.class);
            v28 = env;
            if (MethodType.class == 0) {
                // goto LABEL_141;
            }
            NativeSupport.raw(a1, v136, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_87;
            }
            v142 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            // goto LABEL_87;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_87;
            }
            v111 = env;
            NativeSupport.raw(a1, aBxes);
            v134.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            if (Integer.class == 0) {
                // goto LABEL_87;
            }
            v118 = env;
            if (Integer.TYPE == 0) {
                // label LABEL_248:
                v98 = NativeSupport.raw(a1);
                // label LABEL_142:
                v171 = env;
                if (Pl.class == 0) {
                    // goto LABEL_197;
                }
                if ((NativeSupport.raw(a1, v98, Pl.class)) == 0) {
                    // goto LABEL_198;
                }
                if (((int)(NativeSupport.raw(34910, v494))) != 0) {
                    // label LABEL_145:
                    v173 = env;
                    v174 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v174[0] = v98;
                    if (Long.class == 0) {
                        // goto LABEL_161;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_161;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_161;
                    }
                    v180 = Long.valueOf();
                    v174[1] = v180;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_161;
                    }
                    v181 = Long.valueOf();
                    v174[2] = v181;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_161;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_161;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_161;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_161;
                    }
                    v185 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_161;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_161;
                    }
                    if (v185 != 0) {
                        Throw();
                        // label LABEL_161:
                        v188 = NativeSupport.exceptionOccurred();
                        // goto LABEL_182;
                    }
                    v267 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_161;
                    v188 = NativeSupport.raw(a1);
                    // label LABEL_182:
                    v171 = env;
                    if ((NativeSupport.raw(a1, v188, Pl.class)) != 0) {
                        // label LABEL_185:
                        if (((int)(NativeSupport.raw(34912, v494))) == 0) {
                            v234 = Object.lookup();
                            return false;
                            v236 = new Class[3];
                            v236[0] = MethodHandles.Lookup.class;
                            v236[1] = String.class;
                            v236[2] = MethodType.class;
                            v243 = MethodType.methodType();
                            return false;
                            v234.findStatic();
                            return false;
                            v248 = new Class[3];
                            v248[0] = Object.class;
                            v248[1] = Long.TYPE;
                            v248[2] = Long.TYPE;
                            v257 = MethodType.methodType();
                            v259 = new Object[3];
                            v259[0] = v234;
                            v259[1] = aBxes;
                            v259[2] = v257;
                            v494 = InternalUtil.invokeMethodHandle();
                            v494 = InternalUtil.spreadOf();
                            v265 = NewGlobalRef(v494);
                            v494 = sub_46EF4360ED20(a1, 34912, v265);
                        }
                        v220 = new Object[3];
                        v220[0] = v188;
                        v225 = Long.valueOf();
                        v220[1] = v225;
                        v226 = Long.valueOf();
                        v220[2] = v226;
                        v230 = InternalUtil.invokeSpread();
                        if (v230 == 0) {
                            // goto LABEL_434;
                        }
                        v231 = env;
                        // label LABEL_199:
                        NativeSupport.raw(a1);
                        return false;
                    }
                    // label LABEL_198:
                    v231 = env;
                    // goto LABEL_199;
                    // label LABEL_197:
                    NativeSupport.raw(a1);
                    // goto LABEL_198;
                    // label LABEL_181:
                    v188 = NativeSupport.raw(a1);
                    // goto LABEL_182;
                }
                if (Object.class == 0) {
                    // goto LABEL_161;
                }
                if (lookup == 0) {
                    // goto LABEL_161;
                }
                v187 = Object.lookup();
                // goto LABEL_161;
                v173 = env;
                if (Class.class == 0) {
                    // goto LABEL_181;
                }
                v190 = NativeSupport.raw(a1, 3, Class.class, 0);
                v173 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_181;
                }
                NativeSupport.raw(a1, v190, 0, MethodHandles.Lookup.class);
                v173 = env;
                if (String.class == 0) {
                    // goto LABEL_181;
                }
                NativeSupport.raw(a1, v190, 1, String.class);
                v173 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_181;
                }
                NativeSupport.raw(a1, v190, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_161;
                }
                v197 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_161;
                }
                // goto LABEL_161;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_161;
                }
                v199 = env;
                if (self.findStatic == 0) {
                    v188 = NativeSupport.raw(a1);
                    // goto LABEL_182;
                }
                v483 = NativeSupport.raw(a1, aBxes);
                v187.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_161;
                }
                if (Pl.class == 0) {
                    NativeSupport.exceptionOccurred();
                    // goto LABEL_198;
                }
                v204 = env;
                v205 = NativeSupport.raw(a1, 3, Class.class, 0, v483, v197, MethodHandles.Lookup.class);
                v204 = env;
                NativeSupport.raw(a1, v205, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_180;
                }
                v210 = env;
                if (Long.TYPE == 0) {
                    v216 = NativeSupport.raw(a1);
                    // goto LABEL_243;
                }
                v212 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v205[1] = v212;
                v205[2] = Long.TYPE;
                // label LABEL_180:
                // label LABEL_243:
                if ((v216 instanceof Pl) == 0) {
                    v231 = env;
                    // goto LABEL_199;
                }
                // goto LABEL_185;
                v204 = env;
                v269 = NativeSupport.raw(a1, 3, Object.class, 0, v205);
                v269[0] = v187;
                v269[1] = aBxes;
                v269[2] = v215;
                v494 = InternalUtil.invokeMethodHandle();
                v494 = InternalUtil.spreadOf();
                v275 = NewGlobalRef(v494);
                v494 = sub_46EF4360ED20(a1, 34910, v275);
                // goto LABEL_145;
                // goto LABEL_180;
                v216 = NativeSupport.raw(a1);
                // goto LABEL_243;
            }
            v502 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v28 = env;
            v150 = NativeSupport.raw(a1, 3, Class.class, 0);
            v28 = env;
            NativeSupport.raw(a1, v150, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_87;
            }
            v118 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_248;
            }
            v156 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v150[1] = v156;
            v150[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_87;
            }
            v160 = MethodType.class.method();
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            v28 = env;
            v162 = NativeSupport.raw(a1, 3, Object.class, 0, v150, v142);
            v162[0] = v134;
            v162[1] = "\u00ff";
            v162[2] = v160;
            if (InternalUtil.class == 0) {
                // goto LABEL_87;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_87;
            }
            v494 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_87;
            }
            v494 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_87;
            }
            v168 = NewGlobalRef(v494);
            v494 = sub_46EF4360ED20(a1, 34906, v168);
            // goto LABEL_30;
            // label LABEL_141:
            v98 = NativeSupport.raw(a1);
            // goto LABEL_142;
            // label LABEL_228:
            v98 = NativeSupport.raw(a1);
            // goto LABEL_142;
        }
        // label LABEL_30:
        v28 = env;
        if (Object.class == 0) {
            // goto LABEL_141;
        }
        v42 = NativeSupport.raw(a1, 3, Object.class, 0, v29);
        v42[0] = v12;
        if (Long.class == 0) {
            // goto LABEL_87;
        }
        if (Long.class == 0) {
            // goto LABEL_87;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_87;
        }
        v48 = Long.valueOf();
        v42[1] = v48;
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        v49 = Long.valueOf();
        v42[2] = v49;
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_87;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_87;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_87;
        }
        v53 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        if (Integer.class == 0) {
            // goto LABEL_87;
        }
        if (self.intValue == 0) {
            // goto LABEL_87;
        }
        v497 = v53.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        if (CFG.class == 0) {
            // goto LABEL_87;
        }
        if (CFG.class == 0) {
            // goto LABEL_87;
        }
        v28 = env;
        if (CFG.Q == 0) {
            // goto LABEL_141;
        }
        v496 = NativeSupport.raw(a1, CFG.class, CFG.Q, &0x63255ACBBACF5DE8);
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        if (NR.class == 0) {
            // goto LABEL_87;
        }
        if (self.d == 0) {
            // goto LABEL_87;
        }
        if (v496 == 0) {
            // goto LABEL_246;
        }
        v496 = v496.d();
        if (NativeSupport.hasException()) {
            // goto LABEL_87;
        }
        if (jE.class == 0) {
            // goto LABEL_87;
        }
        if (self.W == 0) {
            // goto LABEL_87;
        }
        if (v216 == 0) {
            // label LABEL_246:
            v118 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_87;
            // goto LABEL_248;
        }
        v495 = v216.W(v496);
        if (NativeSupport.hasException()) {
            // label LABEL_87:
            v98 = NativeSupport.exceptionOccurred();
            // goto LABEL_142;
        }
        if ((v495 != 0) || (((int)v495) == 0)) {
            return false;
        }
        if (((int)(NativeSupport.raw(34914, v494))) == 0) {
            v280 = Object.lookup();
            return false;
            v282 = new Class[3];
            v282[0] = MethodHandles.Lookup.class;
            v282[1] = String.class;
            v282[2] = MethodType.class;
            v288 = MethodType.methodType();
            return false;
            v500 = v280.findStatic();
            return false;
            v294 = new Class[2];
            v294[0] = Long.TYPE;
            v294[1] = Long.TYPE;
            v302 = MethodType.methodType();
            v304 = new Object[3];
            v304[0] = v280;
            v304[1] = aBxes;
            v304[2] = v302;
            v494 = InternalUtil.invokeMethodHandle();
            v494 = InternalUtil.spreadOf();
            v310 = NewGlobalRef(v494);
            v494 = sub_46EF4360ED20(a1, 34914, v310);
        }
        v312 = new Object[2];
        v317 = Long.valueOf();
        v312[0] = v317;
        v318 = Long.valueOf();
        v312[1] = v318;
        v322 = InternalUtil.invokeSpread();
        if (v322 == 0) {
            // label LABEL_434:
            return false;
        }
        v495 = v322.W(&Lf.T);
        v496 = 11818;
        v497 = v12 ^ 0x70AF822A3A7BA73C;
        if (((int)(NativeSupport.raw(34919, v494))) == 0) {
            v328 = Object.lookup();
            return false;
            v330 = new Class[3];
            v330[0] = MethodHandles.Lookup.class;
            v330[1] = String.class;
            v330[2] = MethodType.class;
            v337 = MethodType.methodType();
            return false;
            v500 = v328.findStatic();
            v346 = new Class[2];
            v346[0] = Integer.TYPE;
            v346[1] = Long.TYPE;
            v353 = MethodType.methodType();
            v355 = new Object[3];
            v355[0] = v328;
            v355[1] = "g";
            v355[2] = v353;
            v494 = InternalUtil.invokeMethodHandle();
            v494 = InternalUtil.spreadOf();
            v361 = NewGlobalRef(v494);
            v494 = sub_46EF4360ED20(a1, 34919, v361);
        }
        v363 = new Object[2];
        v367 = Integer.valueOf();
        v363[0] = v367;
        v371 = Long.valueOf();
        v363[1] = v371;
        v375 = InternalUtil.invokeSpread();
        v496 = v375.intValue();
        self.o = (int)v496;
        if (((int)(NativeSupport.raw(34921, v494))) == 0) {
            v380 = Object.lookup();
            return false;
            v382 = new Class[3];
            v382[0] = MethodHandles.Lookup.class;
            v382[1] = String.class;
            v382[2] = MethodType.class;
            v389 = MethodType.methodType();
            return false;
            v500 = v380.findStatic();
            v397 = new Class[3];
            v397[0] = Object.class;
            v397[1] = Long.TYPE;
            v397[2] = Long.TYPE;
            v406 = MethodType.methodType();
            v408 = new Object[3];
            v408[0] = v380;
            v408[1] = "\u00ff";
            v408[2] = v406;
            v494 = InternalUtil.invokeMethodHandle();
            v494 = InternalUtil.spreadOf();
            v414 = NewGlobalRef(v494);
            v494 = sub_46EF4360ED20(a1, 34921, v414);
        }
        v416 = new Object[3];
        v416[0] = arg0;
        v421 = Long.valueOf();
        v416[1] = v421;
        v422 = Long.valueOf();
        v416[2] = v422;
        v426 = InternalUtil.invokeSpread();
        v496 = v426.intValue();
        self.g = (int)v496;
        if (((int)(NativeSupport.raw(34941, v494))) == 0) {
            v433 = Object.lookup();
            return false;
            v435 = new Class[3];
            v435[0] = MethodHandles.Lookup.class;
            v435[1] = String.class;
            v435[2] = MethodType.class;
            v442 = MethodType.methodType();
            return false;
            v433.findStatic();
            v450 = new Class[3];
            v450[0] = Object.class;
            v450[1] = Long.TYPE;
            v450[2] = Long.TYPE;
            v459 = MethodType.methodType();
            v461 = new Object[3];
            v461[0] = v433;
            v461[1] = "\u00ff";
            v461[2] = v459;
            v494 = InternalUtil.invokeMethodHandle();
            v494 = InternalUtil.spreadOf();
            v467 = NewGlobalRef(v494);
            v494 = sub_46EF4360ED20(a1, 34941, v467);
        }
        v469 = new Object[3];
        v469[0] = self.X;
        v474 = Long.valueOf();
        v469[1] = v474;
        v475 = Long.valueOf();
        v469[2] = v475;
        InternalUtil.invokeSpread();
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3b104610  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3b104620  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x6A3A;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (hz.c == 0) {
            // goto LABEL_206;
        }
        v158 = hz.c.get(v9);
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
        if (hz.b == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= hz.b.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(hz.b, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(hz.b, v40, 2);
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
        if (hz.d == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = hz.d.get(v158);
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
            if (((int)(NativeSupport.raw(34938, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 34938, v119);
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
            if (((int)(NativeSupport.raw(34939, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 34939, v125);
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
                        if (((int)(NativeSupport.raw(34940, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x7A0068002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 34940, v155);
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
            if (hz.class == 0) {
                // goto LABEL_185;
            }
            if (hz.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (hz.d == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, hz.class, hz.d);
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
        if (hz.c == 0) {
            // goto LABEL_206;
        }
        v158 = hz.c.putIfAbsent(v9);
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

    // native EA: 0x46ef3b106a90  ((IJIIJ)I)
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

    // native EA: 0x46ef3b106b60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = hz.a(v73);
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

    // native EA: 0x46ef3b107760  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (hz.class == 0) {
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
        if (((int)(NativeSupport.raw(34942, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 34942, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(34943, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 34943, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(34944, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 34944, v86);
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

    // native EA: 0x46ef3b1089d0  ((JJ)I)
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
        if (hz.class == 0) {
            // goto LABEL_138;
        }
        if (hz.j == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hz.j == 0) {
            // goto LABEL_135;
        }
        if (v6 >= hz.j.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (hz.j[0] != 0) {
            // goto LABEL_7;
        }
        if (hz.class == 0) {
            // goto LABEL_138;
        }
        if (hz.h == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hz.h == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= hz.h.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((hz.h[0] != 0) && ((hz.h[0] instanceof String) != 0)) {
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
                    v62 = ((-25) + ((v5 >> 35) & 0x7F)) + ((((-25) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = hz.h[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (hz.h[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = hz.h[0].toCharArray();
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
                        if (hz.class == 0) {
                            break;
                        }
                        if (hz.j == 0) {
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
                        if (hz.j == 0) {
                            // goto LABEL_135;
                        }
                        hz.j[(int)v6] = v50;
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

    // native EA: 0x46ef3b109890  (()V)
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
            long v100;
            long v102;
            long v104;
            long v106;
            long v108;
            long v110;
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
            Object[] v397 = new Object[2];
            Object[] v399 = new Object[3];
            Object[] v401 = new Object[3];
            Object[] v403 = new Object[4];
            Object[] v405 = new Object[4];
            Object[] v407 = new Object[5];
            Object[] v410 = new Object[5];
            Object[] v413 = new Object[5];
            Object[] v415 = new Object[8];
            Object[] v418 = new Object[8];
            Object[] v421 = new Object[8];
            Object[] v424 = new Object[8];
            Object[] v427 = new Object[4];
            Object[] v428 = new Object[6];
            Object[] v430 = new Object[6];
            Object[] v431 = new Object[6];
            Object[] v432 = new Object[6];
            Object[] v433 = new Object[6];
            Object[] v434 = new Object[6];
            Object[] v435 = new Object[6];
            Object[] v436 = new Object[6];
            Object[] v437 = new Object[6];
            Object[] v438 = new Object[6];
            Object[] v439 = new Object[6];
            Object[] v440 = new Object[6];
            Object[] v441 = new Object[6];
            Object[] v442 = new Object[6];
            Object[] v443 = new Object[6];
            Object[] v444 = new Object[6];
            Object[] v445 = new Object[6];
            Object[] v446 = new Object[6];
            Object[] v447 = new Object[8];
            Object[] v448 = new Object[14];

        if (((int)(NativeSupport.raw(34945, v314))) != 0) {
            if (hz.h != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x2C001000510004);
            v314 = v35.intern();
            v37 = NewGlobalRef(v314);
            v314 = sub_46EF4360ED20(env, 34945, v37);
            if (hz.h != 0) {
                // label LABEL_7:
                hz.h[0] = v314;
                if (((int)(NativeSupport.raw(34946, v313))) != 0) {
                } else {
                    __rdtsc();
                    v39 = NativeSupport.newString(&0x170038002B0032);
                    v313 = v39.intern();
                    v41 = NewGlobalRef(v313);
                    v313 = sub_46EF4360ED20(env, 34946, v41);
                }
                hz.h[1] = v313;
                if (((int)(NativeSupport.raw(34947, v312))) != 0) {
                } else {
                    __rdtsc();
                    v42 = NativeSupport.newString(&0x70004D00480071);
                    v312 = v42.intern();
                    v44 = NewGlobalRef(v312);
                    v312 = sub_46EF4360ED20(env, 34947, v44);
                }
                hz.h[2] = v312;
                if (((int)(NativeSupport.raw(34948, v311))) != 0) {
                } else {
                    __rdtsc();
                    v45 = NativeSupport.newString(&0x49005B007D0017);
                    v311 = v45.intern();
                    v47 = NewGlobalRef(v311);
                    v311 = sub_46EF4360ED20(env, 34948, v47);
                }
                hz.h[3] = v311;
                if (((int)(NativeSupport.raw(34949, v310))) != 0) {
                } else {
                    __rdtsc();
                    v48 = NativeSupport.newString(&0x4E005D0002007A);
                    v310 = v48.intern();
                    v50 = NewGlobalRef(v310);
                    v310 = sub_46EF4360ED20(env, 34949, v50);
                }
                hz.h[4] = v310;
                if (((int)(NativeSupport.raw(34950, v309))) != 0) {
                } else {
                    __rdtsc();
                    v51 = NativeSupport.newString(&0x20004C0052001F);
                    v309 = v51.intern();
                    v53 = NewGlobalRef(v309);
                    v309 = sub_46EF4360ED20(env, 34950, v53);
                }
                hz.h[5] = v309;
                if (((int)(NativeSupport.raw(34953, v308))) != 0) {
                } else {
                    __rdtsc();
                    v54 = NativeSupport.newString(&0x57004E00550077);
                    v308 = v54.intern();
                    v56 = NewGlobalRef(v308);
                    v308 = sub_46EF4360ED20(env, 34953, v56);
                }
                hz.h[6] = v308;
                hz.h[7] = Boolean.TYPE;
                if (((int)(NativeSupport.raw(34954, v307))) != 0) {
                    if (hz.j != 0) {
                        // goto LABEL_35;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v57 = NativeSupport.newString(stack);
                    v307 = v57.intern();
                    v59 = NewGlobalRef(v307);
                    v307 = sub_46EF4360ED20(env, 34954, v59);
                    if (hz.j != 0) {
                        // label LABEL_35:
                        hz.j[7] = v307;
                        if (((int)(NativeSupport.raw(34955, v306))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            v60 = NativeSupport.newString(&0x230040005D0058);
                            v306 = v60.intern();
                            v62 = NewGlobalRef(v306);
                            v306 = sub_46EF4360ED20(env, 34955, v62);
                        }
                        hz.h[8] = v306;
                        if (((int)(NativeSupport.raw(34956, v305))) != 0) {
                        } else {
                            __rdtsc();
                            v63 = NativeSupport.newString(&0x6A004900150046);
                            v305 = v63.intern();
                            v65 = NewGlobalRef(v305);
                            v305 = sub_46EF4360ED20(env, 34956, v65);
                        }
                        hz.h[9] = v305;
                        if (((int)(NativeSupport.raw(34957, v304))) != 0) {
                        } else {
                            __rdtsc();
                            v66 = NativeSupport.newString(&0x1600030002005E);
                            v304 = v66.intern();
                            v68 = NewGlobalRef(v304);
                            v304 = sub_46EF4360ED20(env, 34957, v68);
                        }
                        hz.h[10] = v304;
                        if (((int)(NativeSupport.raw(34958, v303))) != 0) {
                        } else {
                            __rdtsc();
                            v69 = NativeSupport.newString(&0x7D002B00410049);
                            v303 = v69.intern();
                            v71 = NewGlobalRef(v303);
                            v303 = sub_46EF4360ED20(env, 34958, v71);
                        }
                        hz.h[11] = v303;
                        if (((int)(NativeSupport.raw(34959, v302))) != 0) {
                        } else {
                            __rdtsc();
                            v72 = NativeSupport.newString(&0x7F00420029002C);
                            v302 = v72.intern();
                            v74 = NewGlobalRef(v302);
                            v302 = sub_46EF4360ED20(env, 34959, v74);
                        }
                        hz.h[12] = v302;
                        hz.h[13] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(34960, v301))) != 0) {
                            if (hz.j != 0) {
                                // label LABEL_60:
                                hz.j[13] = v301;
                                if (((int)(NativeSupport.raw(34961, v300))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v78 = NativeSupport.newString(&0x53002900280048);
                                    v300 = v78.intern();
                                    v80 = NewGlobalRef(v300);
                                    v300 = sub_46EF4360ED20(env, 34961, v80);
                                }
                                hz.h[14] = v300;
                                if (((int)(NativeSupport.raw(34962, v299))) != 0) {
                                } else {
                                    __rdtsc();
                                    v81 = NativeSupport.newString(&0xF002F007E0012);
                                    v299 = v81.intern();
                                    v83 = NewGlobalRef(v299);
                                    v299 = sub_46EF4360ED20(env, 34962, v83);
                                }
                                hz.h[15] = v299;
                                if (((int)(NativeSupport.raw(34963, v298))) != 0) {
                                } else {
                                    __rdtsc();
                                    v85 = NativeSupport.newString(&0x5600290047007C);
                                    v298 = v85.intern();
                                    v87 = NewGlobalRef(v298);
                                    v298 = sub_46EF4360ED20(env, 34963, v87);
                                }
                                hz.h[16] = v298;
                                if (((int)(NativeSupport.raw(34964, v297))) != 0) {
                                } else {
                                    __rdtsc();
                                    v89 = NativeSupport.newString(&0x7D0069000D001B);
                                    v297 = v89.intern();
                                    v91 = NewGlobalRef(v297);
                                    v297 = sub_46EF4360ED20(env, 34964, v91);
                                }
                                hz.h[17] = v297;
                                hz.h[18] = Void.TYPE;
                                if (((int)(NativeSupport.raw(34965, v296))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v100 = NativeSupport.newString(stack);
                                    v296 = v100.intern();
                                    v102 = NewGlobalRef(v296);
                                    v296 = sub_46EF4360ED20(env, 34965, v102);
                                }
                                if (hz.j != 0) {
                                    hz.j[18] = v296;
                                    if (((int)(NativeSupport.raw(34966, v295))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v104 = NativeSupport.newString(&0x21000A000C);
                                        v295 = v104.intern();
                                        v106 = NewGlobalRef(v295);
                                        v295 = sub_46EF4360ED20(env, 34966, v106);
                                    }
                                    hz.h[19] = v295;
                                    if (((int)(NativeSupport.raw(34967, v294))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v108 = NativeSupport.newString(&0x1200710053000E);
                                        v294 = v108.intern();
                                        v110 = NewGlobalRef(v294);
                                        v294 = sub_46EF4360ED20(env, 34967, v110);
                                    }
                                    hz.h[20] = v294;
                                    hz.h[21] = Long.TYPE;
                                    if (((int)(NativeSupport.raw(34968, v293))) == 0) {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v119 = NativeSupport.newString(stack);
                                        v293 = v119.intern();
                                        v121 = NewGlobalRef(v293);
                                        v293 = sub_46EF4360ED20(env, 34968, v121);
                                    }
                                    if (hz.j != 0) {
                                        hz.j[21] = v293;
                                        if (((int)(NativeSupport.raw(34969, v292))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v123 = NativeSupport.newString(&0x19001400110078);
                                            v292 = v123.intern();
                                            v125 = NewGlobalRef(v292);
                                            v292 = sub_46EF4360ED20(env, 34969, v125);
                                        }
                                        hz.h[22] = v292;
                                        if (((int)(NativeSupport.raw(34970, v291))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v127 = NativeSupport.newString(&0x610008003C0050);
                                            v291 = v127.intern();
                                            v129 = NewGlobalRef(v291);
                                            v291 = sub_46EF4360ED20(env, 34970, v129);
                                        }
                                        hz.h[23] = v291;
                                        if (((int)(NativeSupport.raw(34971, v290))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v131 = NativeSupport.newString(&0xE003E007D0035);
                                            v290 = v131.intern();
                                            v133 = NewGlobalRef(v290);
                                            v290 = sub_46EF4360ED20(env, 34971, v133);
                                        }
                                        hz.h[24] = v290;
                                        if (((int)(NativeSupport.raw(34972, v289))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v135 = NativeSupport.newString(stack);
                                            v289 = v135.intern();
                                            v137 = NewGlobalRef(v289);
                                            v289 = sub_46EF4360ED20(env, 34972, v137);
                                        }
                                        hz.h[25] = v289;
                                        if (((int)(NativeSupport.raw(34974, v288))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v139 = NativeSupport.newString(&0x7C002F000E0033);
                                            v288 = v139.intern();
                                            v141 = NewGlobalRef(v288);
                                            v288 = sub_46EF4360ED20(env, 34974, v141);
                                        }
                                        hz.h[26] = v288;
                                        if (((int)(NativeSupport.raw(34975, v287))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v143 = NativeSupport.newString(stack);
                                            v287 = v143.intern();
                                            v145 = NewGlobalRef(v287);
                                            v287 = sub_46EF4360ED20(env, 34975, v145);
                                        }
                                        hz.h[27] = v287;
                                        if (((int)(NativeSupport.raw(34977, v286))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v147 = NativeSupport.newString(&0x56003500460023);
                                            v286 = v147.intern();
                                            v149 = NewGlobalRef(v286);
                                            v286 = sub_46EF4360ED20(env, 34977, v149);
                                        }
                                        hz.h[28] = v286;
                                        if (((int)(NativeSupport.raw(34978, v285))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v151 = NativeSupport.newString(stack);
                                            v285 = v151.intern();
                                            v153 = NewGlobalRef(v285);
                                            v285 = sub_46EF4360ED20(env, 34978, v153);
                                        }
                                        hz.h[29] = v285;
                                        if (((int)(NativeSupport.raw(34979, v284))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v155 = NativeSupport.newString(stack);
                                            v284 = v155.intern();
                                            v157 = NewGlobalRef(v284);
                                            v284 = sub_46EF4360ED20(env, 34979, v157);
                                        }
                                        hz.h[30] = v284;
                                        if (((int)(NativeSupport.raw(34981, v283))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v159 = NativeSupport.newString(stack);
                                            v283 = v159.intern();
                                            v161 = NewGlobalRef(v283);
                                            v283 = sub_46EF4360ED20(env, 34981, v161);
                                        }
                                        hz.h[31] = v283;
                                        if (((int)(NativeSupport.raw(34982, v282))) != 0) {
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
                                            v163 = NativeSupport.newString(stack);
                                            v282 = v163.intern();
                                            v165 = NewGlobalRef(v282);
                                            v282 = sub_46EF4360ED20(env, 34982, v165);
                                        }
                                        hz.h[32] = v282;
                                        if (((int)(NativeSupport.raw(34984, v281))) != 0) {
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
                                            v167 = NativeSupport.newString(stack);
                                            v281 = v167.intern();
                                            v169 = NewGlobalRef(v281);
                                            v281 = sub_46EF4360ED20(env, 34984, v169);
                                        }
                                        hz.h[33] = v281;
                                        if (((int)(NativeSupport.raw(34985, v280))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v171 = NativeSupport.newString(stack);
                                            v280 = v171.intern();
                                            v173 = NewGlobalRef(v280);
                                            v280 = sub_46EF4360ED20(env, 34985, v173);
                                        }
                                        hz.h[34] = v280;
                                        if (((int)(NativeSupport.raw(34986, v279))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v175 = NativeSupport.newString(stack);
                                            v279 = v175.intern();
                                            v177 = NewGlobalRef(v279);
                                            v279 = sub_46EF4360ED20(env, 34986, v177);
                                        }
                                        hz.h[35] = v279;
                                        if (((int)(NativeSupport.raw(34987, v278))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v179 = NativeSupport.newString(stack);
                                            v278 = v179.intern();
                                            v181 = NewGlobalRef(v278);
                                            v278 = sub_46EF4360ED20(env, 34987, v181);
                                        }
                                        hz.h[36] = v278;
                                        if (((int)(NativeSupport.raw(34988, v277))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v183 = NativeSupport.newString(stack);
                                            v277 = v183.intern();
                                            v185 = NewGlobalRef(v277);
                                            v277 = sub_46EF4360ED20(env, 34988, v185);
                                        }
                                        hz.h[37] = v277;
                                        if (((int)(NativeSupport.raw(34989, v276))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v187 = NativeSupport.newString(stack);
                                            v276 = v187.intern();
                                            v189 = NewGlobalRef(v276);
                                            v276 = sub_46EF4360ED20(env, 34989, v189);
                                        }
                                        hz.h[38] = v276;
                                        if (((int)(NativeSupport.raw(34990, v275))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v191 = NativeSupport.newString(stack);
                                            v275 = v191.intern();
                                            v193 = NewGlobalRef(v275);
                                            v275 = sub_46EF4360ED20(env, 34990, v193);
                                        }
                                        hz.h[39] = v275;
                                        if (((int)(NativeSupport.raw(34991, v274))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v195 = NativeSupport.newString(stack);
                                            v274 = v195.intern();
                                            v197 = NewGlobalRef(v274);
                                            v274 = sub_46EF4360ED20(env, 34991, v197);
                                        }
                                        hz.h[40] = v274;
                                        if (((int)(NativeSupport.raw(34992, v273))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v199 = NativeSupport.newString(stack);
                                            v273 = v199.intern();
                                            v201 = NewGlobalRef(v273);
                                            v273 = sub_46EF4360ED20(env, 34992, v201);
                                        }
                                        hz.h[41] = v273;
                                        if (((int)(NativeSupport.raw(34993, v272))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v203 = NativeSupport.newString(stack);
                                            v272 = v203.intern();
                                            v205 = NewGlobalRef(v272);
                                            v272 = sub_46EF4360ED20(env, 34993, v205);
                                        }
                                        hz.h[42] = v272;
                                        if (((int)(NativeSupport.raw(35000, v271))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v207 = NativeSupport.newString(stack);
                                            v271 = v207.intern();
                                            v209 = NewGlobalRef(v271);
                                            v271 = sub_46EF4360ED20(env, 35000, v209);
                                        }
                                        hz.h[43] = v271;
                                        if (((int)(NativeSupport.raw(35001, v270))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v211 = NativeSupport.newString(stack);
                                            v270 = v211.intern();
                                            v213 = NewGlobalRef(v270);
                                            v270 = sub_46EF4360ED20(env, 35001, v213);
                                        }
                                        hz.h[44] = v270;
                                        if (((int)(NativeSupport.raw(35002, v269))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v215 = NativeSupport.newString(stack);
                                            v269 = v215.intern();
                                            v217 = NewGlobalRef(v269);
                                            v269 = sub_46EF4360ED20(env, 35002, v217);
                                        }
                                        hz.h[45] = v269;
                                        if (((int)(NativeSupport.raw(35003, v268))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v219 = NativeSupport.newString(stack);
                                            v268 = v219.intern();
                                            v221 = NewGlobalRef(v268);
                                            v268 = sub_46EF4360ED20(env, 35003, v221);
                                        }
                                        hz.h[46] = v268;
                                        if (((int)(NativeSupport.raw(35004, v267))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v223 = NativeSupport.newString(stack);
                                            v267 = v223.intern();
                                            v225 = NewGlobalRef(v267);
                                            v267 = sub_46EF4360ED20(env, 35004, v225);
                                        }
                                        hz.h[47] = v267;
                                        if (((int)(NativeSupport.raw(35005, v266))) != 0) {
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
                                            v227 = NativeSupport.newString(stack);
                                            v266 = v227.intern();
                                            v229 = NewGlobalRef(v266);
                                            v266 = sub_46EF4360ED20(env, 35005, v229);
                                        }
                                        hz.h[48] = v266;
                                        if (((int)(NativeSupport.raw(35006, v265))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v231 = NativeSupport.newString(stack);
                                            v265 = v231.intern();
                                            v233 = NewGlobalRef(v265);
                                            v265 = sub_46EF4360ED20(env, 35006, v233);
                                        }
                                        hz.h[49] = v265;
                                        if (((int)(NativeSupport.raw(35007, v264))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v235 = NativeSupport.newString(stack);
                                            v264 = v235.intern();
                                            v237 = NewGlobalRef(v264);
                                            v264 = sub_46EF4360ED20(env, 35007, v237);
                                        }
                                        hz.h[50] = v264;
                                        if (((int)(NativeSupport.raw(35008, v263))) != 0) {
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
                                            v239 = NativeSupport.newString(stack);
                                            v263 = v239.intern();
                                            v241 = NewGlobalRef(v263);
                                            v263 = sub_46EF4360ED20(env, 35008, v241);
                                        }
                                        hz.h[51] = v263;
                                        if (((int)(NativeSupport.raw(35013, v262))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v243 = NativeSupport.newString(stack);
                                            v262 = v243.intern();
                                            v245 = NewGlobalRef(v262);
                                            v262 = sub_46EF4360ED20(env, 35013, v245);
                                        }
                                        hz.h[52] = v262;
                                        if (((int)(NativeSupport.raw(35015, v261))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v247 = NativeSupport.newString(stack);
                                            v261 = v247.intern();
                                            v249 = NewGlobalRef(v261);
                                            v261 = sub_46EF4360ED20(env, 35015, v249);
                                        }
                                        hz.h[53] = v261;
                                        if (((int)(NativeSupport.raw(35017, v260))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v251 = NativeSupport.newString(stack);
                                            v260 = v251.intern();
                                            v253 = NewGlobalRef(v260);
                                            v260 = sub_46EF4360ED20(env, 35017, v253);
                                        }
                                        hz.h[54] = v260;
                                        if (((int)(NativeSupport.raw(35029, v259))) != 0) {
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
                                            v255 = NativeSupport.newString(stack);
                                            v259 = v255.intern();
                                            v257 = NewGlobalRef(v259);
                                            v259 = sub_46EF4360ED20(env, 35029, v257);
                                        }
                                        hz.h[55] = v259;
                                        return;
                                    }
        }
                                // label LABEL_198:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v75 = NativeSupport.newString(stack);
                            v301 = v75.intern();
                            v77 = NewGlobalRef(v301);
                            v301 = sub_46EF4360ED20(env, 34960, v77);
                            if (hz.j != 0) {
                                // goto LABEL_60;
                            }
                        }
                        // goto LABEL_198;
                    }
                }
                // goto LABEL_198;
            }
        }
        // goto LABEL_198;
    }

    // native EA: 0x46ef3b10f380  ((JJ)Ljava/lang/Class;)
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

        v53 = hz.a(arg0);
        v54 = v53;
        if (hz.h == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= hz.h.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((hz.h[0] == 0) || (v15 = hz.h[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((hz.h[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (hz.class == 0) {
            // goto LABEL_41;
        }
        if (hz.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (hz.j == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, hz.class, hz.j);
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
        if (hz.class == 0) {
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
        if (hz.class == 0) {
            // goto LABEL_41;
        }
        if (hz.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, hz.class, hz.h);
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

    // native EA: 0x46ef3b10fb60  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3b10ffe0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (hz.class == 0) {
            // goto LABEL_4;
        }
        if (hz.a == 0) {
            // goto LABEL_4;
        }
        v30 = hz.a(arg0);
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
                if (hz.class == 0) {
                    // goto LABEL_4;
                }
                if (hz.b == 0) {
                    // goto LABEL_4;
                }
                v30 = hz.b(v30);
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

    // native EA: 0x46ef3b1103c0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (hz.class == 0) {
            // goto LABEL_4;
        }
        if (hz.a == 0) {
            // goto LABEL_4;
        }
        v150 = hz.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hz.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (hz.h == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= hz.h.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (hz.h[0] != 0) {
            v16 = hz.h[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (hz.j == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (hz.j == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < hz.j.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (hz.j[0] != 0) {
                        v150 = hz.j[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (hz.j[0] != 0) {
                            v150 = hz.j[0].substring(v151);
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
                            if (hz.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hz.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = hz.b(v150);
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
                            if (hz.j[0] != 0) {
                                v150 = hz.j[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (hz.j[0] != 0) {
                                    v150 = hz.j[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (hz.j[0] != 0) {
                                        v150 = hz.j[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = hz.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (hz.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = hz.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (hz.h == 0) {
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
                                                if (hz.h == 0) {
                                                    // goto LABEL_182;
                                                }
                                                hz.h[(int)v151] = v124;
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
                                                        if (hz.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (hz.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = hz.b(v150);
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
                                            if (hz.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hz.j[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(34951, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 34951, v94);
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
                                                if (((int)(NativeSupport.raw(34952, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 34952, v148);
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
                                            if (hz.j[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hz.j[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = hz.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (hz.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (hz.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = hz.b(&0x75B80826185F5);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = hz.j[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (hz.class == 0) {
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
        v108 = hz.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (hz.h[0] == 0) {
            // goto LABEL_182;
        }
        v150 = hz.h[0].getKey();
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

    // native EA: 0x46ef3b1123a0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3b112b20  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (hz.class == 0) {
            // goto LABEL_4;
        }
        if (hz.a == 0) {
            // goto LABEL_4;
        }
        v37 = hz.a(arg0);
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
                if (hz.class == 0) {
                    // goto LABEL_4;
                }
                if (hz.b == 0) {
                    // goto LABEL_4;
                }
                v37 = hz.b(v37);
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

    // native EA: 0x46ef3b112f80  ((JJ)Ljava/lang/reflect/Method;)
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

        if (hz.class == 0) {
            // goto LABEL_4;
        }
        if (hz.a == 0) {
            // goto LABEL_4;
        }
        v315 = hz.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hz.h == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (hz.h == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= hz.h.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((hz.h[0] == 0) || (v16 = hz.h[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = hz.h[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (hz.h[0] != 0) {
                v315 = hz.h[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.j == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.j == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.j.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].substring(v316);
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
        if (hz.class == 0) {
            // goto LABEL_4;
        }
        if (hz.b == 0) {
            // goto LABEL_4;
        }
        v315 = hz.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.j[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.j[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.j[0].substring(v316);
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
                if (hz.class == 0) {
                    // goto LABEL_4;
                }
                if (hz.b == 0) {
                    // goto LABEL_4;
                }
                v315 = hz.b(v315);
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
        if (hz.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (hz.a == 0) {
                // goto LABEL_4;
            }
            v315 = hz.a(&AbstractMap.SimpleImmutableEntry.j[0]);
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
            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.j[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(34973, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 34973, v105);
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
            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.j[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = hz.b(&0x75B80826185F5);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.j[0].getInterfaces();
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
                            if (hz.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hz.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = hz.b(v315);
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
                        if (hz.h == 0) {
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
                        if (hz.h == 0) {
                            // goto LABEL_289;
                        }
                        hz.h[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(34976, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 34976, v172);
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
                        if (((int)(NativeSupport.raw(34980, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 34980, v197);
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
                        if (hz.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hz.h[0].getName();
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
                        if (hz.h[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hz.h[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.j[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.j[0][0];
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
                                if (((int)(NativeSupport.raw(34983, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 34983, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.j[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.j[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.j[0].toString();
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
                        if (hz.class == 0) {
                            // goto LABEL_4;
                        }
                        if (hz.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = hz.b(&0x75B80826185F5);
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
            if (hz.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.h == 0) {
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
        if (Class.h == 0) {
            // goto LABEL_289;
        }
        Class.h[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3b1164a0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 65)) > 0x2C) || (, !(_bittest64(&0x100000000801, (int)(v139 - 65))))) {
            if (((int)v139) != 233) {
                if (hz.class == 0) {
                    // goto LABEL_19;
                }
                if (hz.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (hz.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, hz.class, hz.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (hz.h == 0) {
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
                v139 = NativeSupport.raw(a1, hz.class, hz.h);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (hz.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, hz.class, hz.a, arg4);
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
                                    if (v139 == 98) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 255) {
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
        if (hz.class == 0) {
            // goto LABEL_19;
        }
        if (hz.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, hz.class, hz.c, arg4);
        v20 = env;
        if (hz.h == 0) {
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
        v139 = NativeSupport.raw(a1, hz.class, hz.h);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (hz.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, hz.class, hz.a, arg4);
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
                            case 65:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 109:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 233:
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
        if (((int)(NativeSupport.raw(34994, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 34994, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(34995, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 34995, v111);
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
        if (((int)(NativeSupport.raw(34996, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 34996, v114);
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

    // native EA: 0x46ef3b1182b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = hz.a(arg0);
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

    // native EA: 0x46ef3b118930  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (hz.class == 0) {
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
        if (hz.class == 0) {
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
        if (((int)(NativeSupport.raw(34997, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 34997, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(34998, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 34998, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(34999, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 34999, v79);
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
            super.<init>(v86, hz.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3b119ae0  (()V)
    // lift confidence: low
    private static void _c70366364982bbdc389a43186964635f() {
            long v22;
            long v30;
            long v31;
            long v35;
            long v36;
            long v40;
            long v42;
            long v49;
            long v51;
            long v52;
            long v54;
            int v56;
            long v66;
            long v71;
            long v73;
            long v74;
            long v76;
            int v78;
            long v81;
            long v82;
            long v84;
            long v86;
            long v88;
            long v90;
            long v92;
            long v94;
            long v96;
            long v98;
            long v100;
            long v102;
            long v103;
            long v104;
            long v112;
            long v115;
            long v118;
            long v121;
            long v127;
            int v128;
            long v129;
            long v131;
            long v133;
            long v135;
            long v137;
            long v139;
            long v141;
            long v143;
            int v144;
            int v154;
            long v160;
            long v165;
            long v166;
            long v168;
            long v172;
            long v173;
            long v174;
            long v176;
            long v180;
            long v183;
            int v184;
            int v185;
            long v202;
            long v208;
            long v216;
            long v219;
            long v222;
            long v225;
            long v231;
            int v232;
            long v233;
            long v235;
            long v237;
            long v239;
            long v241;
            long v243;
            long v245;
            long v247;
            long v257;
            byte v266;
            byte v267;
            byte v268;
            long v282;
            long v284;
            long v285;
            long v288;
            long v289;
            long v290;
            long v291;
            long v292;
            long v293;
            int v294;
            long v307;
            long v320;
            int v321;
            long v328;
            int v329;
            Object[] v330 = new Object[2];
            Object[] v332 = new Object[4];
            Object[] v334 = new Object[4];
            Object[] v336 = new Object[6];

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
            // goto LABEL_277;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Iz == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hz.class == 0) {
            // goto LABEL_4;
        }
        if (hz.a == 0) {
            // goto LABEL_4;
        }
        hz.a = odd.Iz(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (hz.h == 0) {
            // goto LABEL_4;
        }
        hz.h = new Object[(int)56];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (hz.j == 0) {
            // goto LABEL_4;
        }
        hz.j = new String[(int)56];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hz.a == 0) {
            // goto LABEL_4;
        }
        hz.a();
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
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_277;
        }
        super.<init>(13);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hz.class == 0) {
            // goto LABEL_4;
        }
        if (hz.d == 0) {
            // goto LABEL_4;
        }
        hz.d = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hz.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = hz.a ^ 0x2E0042B52659;
        if (((int)(NativeSupport.raw(35009, v293))) != 0) {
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
            v293 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v293);
            v31 = sub_46EF4360ED20(env, 35009, v51);
        }
        v35 = Cipher.getInstance(v31);
        if (((int)(NativeSupport.raw(35010, v292))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v292 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v292);
            v36 = sub_46EF4360ED20(env, 35010, v54);
        }
        v40 = new byte[8];
        if (v40 != 0) {
            v42 = HIBYTE(hz.a);
            v257 = (int)(((int)(v42 >>> 32)) >>> 32);
            v285 = (byte)v42;
            v257 = (byte)v42;
            if ((((int)0) >= v40.length) || (((int)0) < 0)) {
                // label LABEL_280:
                // label LABEL_278:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v40, (int)0, 1, v257);
            while (1) {
                v257 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v40 == 0) {
                    break;
                }
                if ((((int)1) >= v40.length) || (((int)1) < 0)) {
                    // goto LABEL_280;
                }
                NativeSupport.setByteArrayRegion(v40, (int)1, 1, v257);
                if (0 >= 0xFF) {
                    v328 = Cipher.getInstance(v31);
                    v329 = SecretKeyFactory.getInstance(v36);
                    SecretKeyFactory.getInstance(v36) = v329;
                } else {
                    v56 = 0 + 1;
                }
                if (8 == 64) {
                    if (v40 == 0) {
                        break;
                    }
                    super.<init>(v40);
                    if ((SecretKeyFactory.getInstance(v36)) == 0) {
                        break;
                    }
                    v66 = new IvParameterSpec();
                    if (v66 != 0) {
                        if (v66 == 0) {
                            break;
                        }
                        super.<init>(new byte[8]);
                        if (v328 == 0) {
                            break;
                        }
                        v328.init(2, SecretKeyFactory.getInstance(v36).generateSecret(v40), v66);
                        v71 = new long[3];
                        if (v71 != 0) {
                            if (((int)(NativeSupport.raw(35011, v291))) != 0) {
                            } else {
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
                                v291 = v74.intern();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v76 = NewGlobalRef(v291);
                                v73 = sub_46EF4360ED20(env, 35011, v76);
                            }
                            v294 = sub_46EF4360F510(env, v73);
                            while (1) {
                                v282 = v56;
                                if (self.substring == 0) {
                                    break;
                                }
                                if (v73 == 0) {
                                    // goto LABEL_277;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                if (((int)(NativeSupport.raw(35012, v290))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v82 = NativeSupport.newString(stack);
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v290 = v82.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v84 = NewGlobalRef(v290);
                                    v81 = sub_46EF4360ED20(env, 35012, v84);
                                }
                                if (self.getBytes == 0) {
                                    // goto LABEL_4;
                                }
                                if ((v73.substring(0, 8)) == 0) {
                                    // goto LABEL_277;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v86 = v73.substring(0, 8).getBytes(v81);
                                if (v86 == 0) {
                                    // goto LABEL_277;
                                }
                                if (((int)0) >= v86.length) {
                                    // goto LABEL_280;
                                }
                                if (((int)0) < 0) {
                                    // goto LABEL_280;
                                }
                                v88 = GetPrimitiveArrayCritical(v86, 0);
                                ReleasePrimitiveArrayCritical(v86, v88, 2);
                                if (((int)1) >= v86.length) {
                                    // goto LABEL_280;
                                }
                                if (((int)1) < 0) {
                                    // goto LABEL_280;
                                }
                                v90 = GetPrimitiveArrayCritical(v86, 0);
                                ReleasePrimitiveArrayCritical(v86, v90, 2);
                                if (((int)2) >= v86.length) {
                                    // goto LABEL_280;
                                }
                                if (((int)2) < 0) {
                                    // goto LABEL_280;
                                }
                                v92 = GetPrimitiveArrayCritical(v86, 0);
                                ReleasePrimitiveArrayCritical(v86, v92, 2);
                                if (((int)3) >= v86.length) {
                                    // goto LABEL_280;
                                }
                                if (((int)3) < 0) {
                                    // goto LABEL_280;
                                }
                                v94 = GetPrimitiveArrayCritical(v86, 0);
                                ReleasePrimitiveArrayCritical(v86, v94, 2);
                                if (((int)4) >= v86.length) {
                                    // goto LABEL_280;
                                }
                                if (((int)4) < 0) {
                                    // goto LABEL_280;
                                }
                                v96 = GetPrimitiveArrayCritical(v86, 0);
                                ReleasePrimitiveArrayCritical(v86, v96, 2);
                                if (((int)5) >= v86.length) {
                                    // goto LABEL_280;
                                }
                                if (((int)5) < 0) {
                                    // goto LABEL_280;
                                }
                                v98 = GetPrimitiveArrayCritical(v86, 0);
                                ReleasePrimitiveArrayCritical(v86, v98, 2);
                                if (((int)6) >= v86.length) {
                                    // goto LABEL_280;
                                }
                                if (((int)6) < 0) {
                                    // goto LABEL_280;
                                }
                                v100 = GetPrimitiveArrayCritical(v86, 0);
                                ReleasePrimitiveArrayCritical(v86, v100, 2);
                                if ((((int)7) >= v86.length) || (((int)7) < 0)) {
                                    // goto LABEL_280;
                                }
                                v102 = GetPrimitiveArrayCritical(v86, 0);
                                ReleasePrimitiveArrayCritical(v86, v102, 2);
                                v103 = LOBYTE(*(v102 + ((int)7)));
                                v104 = new byte[8];
                                if (v104 == 0) {
                                    // goto LABEL_4;
                                }
                                v257 = (int)(SHIBYTE(v103));
                                if (((int)0) >= v104.length) {
                                    // goto LABEL_280;
                                }
                                if (((int)0) < 0) {
                                    // goto LABEL_280;
                                }
                                NativeSupport.setByteArrayRegion(v104, (int)0, 1, v257, String.class);
                                v257 = (int)(SBYTE6(v103));
                                if (((int)1) >= v104.length) {
                                    // goto LABEL_280;
                                }
                                if (((int)1) < 0) {
                                    // goto LABEL_280;
                                }
                                NativeSupport.setByteArrayRegion(v104, (int)1, 1, v257);
                                v257 = (int)(SBYTE5(v103));
                                if (((int)2) >= v104.length) {
                                    // goto LABEL_280;
                                }
                                if (((int)2) < 0) {
                                    // goto LABEL_280;
                                }
                                NativeSupport.setByteArrayRegion(v104, (int)2, 1, v257);
                                v112 = (int)(v103 >>> 32);
                                v112 = SBYTE4(v103);
                                if (((int)3) >= v104.length) {
                                    // goto LABEL_280;
                                }
                                if (((int)3) < 0) {
                                    // goto LABEL_280;
                                }
                                NativeSupport.setByteArrayRegion(v104, (int)3, 1, v112);
                                v115 = v103 >> 24;
                                v115 = SBYTE3(v103);
                                if (((int)4) >= v104.length) {
                                    // goto LABEL_280;
                                }
                                if (((int)4) < 0) {
                                    // goto LABEL_280;
                                }
                                NativeSupport.setByteArrayRegion(v104, (int)4, 1, v115);
                                v118 = v103 >> 16;
                                v118 = SBYTE2(v103);
                                if (((int)5) >= v104.length) {
                                    // goto LABEL_280;
                                }
                                if (((int)5) < 0) {
                                    // goto LABEL_280;
                                }
                                NativeSupport.setByteArrayRegion(v104, (int)5, 1, v118);
                                v121 = v103 >> 8;
                                v121 = SBYTE1(v103);
                                if (((int)6) >= v104.length) {
                                    // goto LABEL_280;
                                }
                                if (((int)6) < 0) {
                                    // goto LABEL_280;
                                }
                                NativeSupport.setByteArrayRegion(v104, (int)6, 1, v121);
                                v257 = (int)(((int)(v103 >>> 32)) >>> 32);
                                v257 = (byte)v103;
                                if ((((int)7) >= v104.length) || (((int)7) < 0)) {
                                    // goto LABEL_280;
                                }
                                NativeSupport.setByteArrayRegion(v104, (int)7, 1, v257);
                                if (Cipher.class == 0) {
                                    break;
                                }
                                if (self.doFinal == 0) {
                                    break;
                                }
                                if (v35 == 0) {
                                    // goto LABEL_277;
                                }
                                if (NativeSupport.hasException()) {
                                    break;
                                }
                                v127 = v35.doFinal(v104);
                                if ((v35.doFinal(v104)) == 0) {
                                    // goto LABEL_277;
                                }
                                v128 = v35.doFinal(v104).length;
                                if (((int)0) >= v128) {
                                    // goto LABEL_280;
                                }
                                if (((int)0) < 0) {
                                    // goto LABEL_280;
                                }
                                v129 = GetPrimitiveArrayCritical(v127, 0);
                                ReleasePrimitiveArrayCritical(v127, v129, 2);
                                if (((int)1) >= v127.length) {
                                    // goto LABEL_280;
                                }
                                if (((int)1) < 0) {
                                    // goto LABEL_280;
                                }
                                v131 = GetPrimitiveArrayCritical(v127, 0);
                                ReleasePrimitiveArrayCritical(v127, v131, 2);
                                if (((int)2) >= v127.length) {
                                    // goto LABEL_280;
                                }
                                if (((int)2) < 0) {
                                    // goto LABEL_280;
                                }
                                v133 = GetPrimitiveArrayCritical(v127, 0);
                                ReleasePrimitiveArrayCritical(v127, v133, 2);
                                if (((int)3) >= v127.length) {
                                    // goto LABEL_280;
                                }
                                if (((int)3) < 0) {
                                    // goto LABEL_280;
                                }
                                v135 = GetPrimitiveArrayCritical(v127, 0);
                                ReleasePrimitiveArrayCritical(v127, v135, 2);
                                if (((int)4) >= v127.length) {
                                    // goto LABEL_280;
                                }
                                if (((int)4) < 0) {
                                    // goto LABEL_280;
                                }
                                v137 = GetPrimitiveArrayCritical(v127, 0);
                                ReleasePrimitiveArrayCritical(v127, v137, 2);
                                if (((int)5) >= v127.length) {
                                    // goto LABEL_280;
                                }
                                if (((int)5) < 0) {
                                    // goto LABEL_280;
                                }
                                v139 = GetPrimitiveArrayCritical(v127, 0);
                                ReleasePrimitiveArrayCritical(v127, v139, 2);
                                if (((int)6) >= v127.length) {
                                    // goto LABEL_280;
                                }
                                if (((int)6) < 0) {
                                    // goto LABEL_280;
                                }
                                v141 = GetPrimitiveArrayCritical(v127, 0);
                                ReleasePrimitiveArrayCritical(v127, v141, 2);
                                if ((((int)7) >= v127.length) || (((int)7) < 0)) {
                                    // goto LABEL_280;
                                }
                                v143 = GetPrimitiveArrayCritical(v127, 0);
                                ReleasePrimitiveArrayCritical(v127, v143, 2);
                                v144 = v282 + 1;
                                if (((int)(v282 + 1)) < 0x100) {
        }
                                v284 = 0;
                                if (v71 == 0) {
                                    // goto LABEL_277;
                                }
                                if ((((int)0) >= v71.length) || (((int)0) < 0)) {
                                    // goto LABEL_280;
                                }
                                v307 = LOBYTE(*(v102 + ((int)7)));
                                SetLongArrayRegion(v71, (int)0, 1, v307, Cipher.class);
                                if (8 >= v294) {
                                    if (hz.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (hz.b == 0) {
                                        // goto LABEL_4;
                                    }
                                    hz.b = v71;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (ConcurrentHashMap.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v160 = new ConcurrentHashMap();
                                    if (v160 == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self. >= init>) {
                                        // goto LABEL_4;
                                    }
                                    if (v160 == 0) {
                                        // goto LABEL_277;
                                    }
                                    super.<init>();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (hz.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (hz.c == 0) {
                                        // goto LABEL_4;
                                    }
                                    hz.c = v160;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (((int)(NativeSupport.raw(35014, v289))) != 0) {
                                    } else {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v166 = NativeSupport.newString(stack);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v289 = v166.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v168 = NewGlobalRef(v289);
                                        v165 = sub_46EF4360ED20(env, 35014, v168);
                                    }
                                    if (Cipher.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (Cipher.getInstance == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v172 = Cipher.getInstance(v165);
                                    if (((int)(NativeSupport.raw(35016, v288))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v174 = NativeSupport.newString(&4522052);
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.intern == 0) {
                                            // goto LABEL_4;
                                        }
                                        v288 = v174.intern();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v176 = NewGlobalRef(v288);
                                        v173 = sub_46EF4360ED20(env, 35016, v176);
                                    }
                                    if (SecretKeyFactory.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (SecretKeyFactory.getInstance == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v180 = new byte[8];
                                    if (v180 == 0) {
                                        // goto LABEL_4;
                                    }
                                    v257 = __PAIR64__((int)(v42 >>> 32), v285);
                                    if ((((int)0) >= v180.length) || (((int)0) < 0)) {
                                        // goto LABEL_280;
                                    }
                                    NativeSupport.setByteArrayRegion(v180, (int)0, 1, v257);
                                    while (1) {
                                        v284 = v284;
                                        v282 = 1;
                                        v257 = (int)((byte)(((long)(v30 << 8)) >> 56));
                                        if (v180 == 0) {
                                            // goto LABEL_277;
                                        }
                                        if ((((int)1) >= v180.length) || (((int)1) < 0)) {
                                            // goto LABEL_280;
                                        }
                                        NativeSupport.setByteArrayRegion(v180, (int)1, 1, v257);
                                        v185 = v284 + 1;
                                        if (((int)(v284 + 1)) >= 0x100) {
                                            v320 = Cipher.getInstance(v165);
                                            v321 = SecretKeyFactory.getInstance(v173);
                                            SecretKeyFactory.getInstance(v173) = v321;
        }
                                        v184 = v282 + 1;
                                        v183 = 8 + 8;
                                        if (v183 == 64) {
                                            if (DESKeySpec.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            // goto LABEL_4;
                                            if (self. >= init>) {
                                                // goto LABEL_4;
                                            }
                                            if (v180 == 0) {
                                                // goto LABEL_277;
                                            }
                                            super.<init>(v180);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (SecretKeyFactory.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.generateSecret == 0) {
                                                // goto LABEL_4;
                                            }
                                            if ((SecretKeyFactory.getInstance(v173)) == 0) {
                                                // goto LABEL_277;
                                            }
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (IvParameterSpec.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v202 = new IvParameterSpec();
                                            if (v202 == 0) {
                                                // goto LABEL_4;
                                            }
                                            // goto LABEL_4;
                                            if (IvParameterSpec.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self. >= init>) {
                                                // goto LABEL_4;
                                            }
                                            if (v202 == 0) {
                                                // goto LABEL_277;
                                            }
                                            super.<init>(new byte[8]);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (Cipher.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.init == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (v320 == 0) {
                                                // goto LABEL_277;
                                            }
                                            v320.init(2, SecretKeyFactory.getInstance(v173).generateSecret(v180), v202);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v208 = new byte[8];
                                            if (v208 == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)0) >= v208.length) {
                                                // goto LABEL_280;
                                            }
                                            if (((int)0) < 0) {
                                                // goto LABEL_280;
                                            }
                                            v268 = (int)(SHIBYTE(0xC1C685A7E19279AC));
                                            NativeSupport.setByteArrayRegion(v208, (int)0, 1, v268, Cipher.class);
                                            if (((int)1) >= v208.length) {
                                                // goto LABEL_280;
                                            }
                                            if (((int)1) < 0) {
                                                // goto LABEL_280;
                                            }
                                            v267 = (int)(SBYTE6(0xC1C685A7E19279AC));
                                            NativeSupport.setByteArrayRegion(v208, (int)1, 1, v267);
                                            if (((int)2) >= v208.length) {
                                                // goto LABEL_280;
                                            }
                                            if (((int)2) < 0) {
                                                // goto LABEL_280;
                                            }
                                            v266 = (int)(SBYTE5(0xC1C685A7E19279AC));
                                            NativeSupport.setByteArrayRegion(v208, (int)2, 1, v266);
                                            v216 = (int)(0xC1C685A7E19279AC >>> 32);
                                            v216 = SBYTE4(0xC1C685A7E19279AC);
                                            if (((int)3) >= v208.length) {
                                                // goto LABEL_280;
                                            }
                                            if (((int)3) < 0) {
                                                // goto LABEL_280;
                                            }
                                            NativeSupport.setByteArrayRegion(v208, (int)3, 1, v216);
                                            v219 = 0xC1C685A7E19279AC >> 24;
                                            v219 = SBYTE3(0xC1C685A7E19279AC);
                                            if (((int)4) >= v208.length) {
                                                // goto LABEL_280;
                                            }
                                            if (((int)4) < 0) {
                                                // goto LABEL_280;
                                            }
                                            NativeSupport.setByteArrayRegion(v208, (int)4, 1, v219);
                                            v222 = 0xC1C685A7E19279AC >> 16;
                                            v222 = SBYTE2(0xC1C685A7E19279AC);
                                            if (((int)5) >= v208.length) {
                                                // goto LABEL_280;
                                            }
                                            if (((int)5) < 0) {
                                                // goto LABEL_280;
                                            }
                                            NativeSupport.setByteArrayRegion(v208, (int)5, 1, v222);
                                            v225 = 0xC1C685A7E19279AC >> 8;
                                            v225 = SBYTE1(0xC1C685A7E19279AC);
                                            if (((int)6) >= v208.length) {
                                                // goto LABEL_280;
                                            }
                                            if (((int)6) < 0) {
                                                // goto LABEL_280;
                                            }
                                            NativeSupport.setByteArrayRegion(v208, (int)6, 1, v225);
                                            if ((((int)7) >= v208.length) || (((int)7) < 0)) {
                                                // goto LABEL_280;
                                            }
                                            NativeSupport.setByteArrayRegion(v208, (int)7, 1, &0xC1C685A7E19279AC);
                                            if (Cipher.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.doFinal == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (v172 == 0) {
                                                // goto LABEL_277;
                                            }
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v231 = v172.doFinal(v208);
                                            if ((v172.doFinal(v208)) == 0) {
                                                // goto LABEL_277;
                                            }
                                            v232 = v172.doFinal(v208).length;
                                            if ((((int)0) < v232) && (((int)0) >= 0)) {
                                                v233 = GetPrimitiveArrayCritical(v231, 0);
                                                ReleasePrimitiveArrayCritical(v231, v233, 2);
                                                if ((((int)1) < v231.length) && (((int)1) >= 0)) {
                                                    v235 = GetPrimitiveArrayCritical(v231, 0);
                                                    ReleasePrimitiveArrayCritical(v231, v235, 2);
                                                    if ((((int)2) < v231.length) && (((int)2) >= 0)) {
                                                        v237 = GetPrimitiveArrayCritical(v231, 0);
                                                        ReleasePrimitiveArrayCritical(v231, v237, 2);
                                                        if ((((int)3) < v231.length) && (((int)3) >= 0)) {
                                                            v239 = GetPrimitiveArrayCritical(v231, 0);
                                                            ReleasePrimitiveArrayCritical(v231, v239, 2);
                                                            if ((((int)4) < v231.length) && (((int)4) >= 0)) {
                                                                v241 = GetPrimitiveArrayCritical(v231, 0);
                                                                ReleasePrimitiveArrayCritical(v231, v241, 2);
                                                                if ((((int)5) < v231.length) && (((int)5) >= 0)) {
                                                                    v243 = GetPrimitiveArrayCritical(v231, 0);
                                                                    ReleasePrimitiveArrayCritical(v231, v243, 2);
                                                                    if ((((int)6) < v231.length) && (((int)6) >= 0)) {
                                                                        v245 = GetPrimitiveArrayCritical(v231, 0);
                                                                        ReleasePrimitiveArrayCritical(v231, v245, 2);
                                                                        if ((((int)7) < v231.length) && (((int)7) >= 0)) {
                                                                            v247 = GetPrimitiveArrayCritical(v231, 0);
                                                                            ReleasePrimitiveArrayCritical(v231, v247, 2);
                                                                            if ((0 - 255) <= 0xFFFFFEFF) {
                                                                            }
                                                                            hz.f = 0xC1C685A7E19279AC;
                                                                            // goto LABEL_4;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            // goto LABEL_280;
                                        }
                                    }
                                }
                                if (((int)v35) == 255) {
                                } else {
                                    v56 = v35 + 1;
                                }
                                v154 = 8 + 8;
                                v78 = 0 + 1;
                                if (String.class == 0) {
                                    // goto LABEL_4;
                                }
                            }
                        }
                    }
                    // goto LABEL_4;
                }
            }
            // label LABEL_277:
            // goto LABEL_278;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
