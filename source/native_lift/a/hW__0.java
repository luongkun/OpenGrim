package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/hW  (readable: AutoDoubleHand)
// module: Auto Double Hand
public class hW extends xC {

    private bA I; // La/bA;
    private bN g; // La/bN;
    private bu b; // La/bu;
    private rR R; // La/rR;
    private rR p; // La/rR;
    private rR O; // La/rR;
    private rR J; // La/rR;
    private rR r; // La/rR;
    private AQ n; // La/AQ;
    private AQ M; // La/AQ;
    private bN v; // La/bN;
    private boolean G; // Z
    private static long a; // J
    private static String[] c; // [Ljava/lang/String;
    private static ConcurrentMap d; // Ljava/util/concurrent/ConcurrentMap;
    private static Map f; // Ljava/util/Map;
    private static long[] h; // [J
    private static ConcurrentMap j; // Ljava/util/concurrent/ConcurrentMap;
    private static Map k; // Ljava/util/Map;
    private static Object[] l; // [Ljava/lang/Object;
    private static String[] o; // [Ljava/lang/String;

    public hW() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3ae46370  ((La/Y5;)V)
    // lift confidence: low
    public void Z(Y5 arg0) {
        // assembly fallback; JNI calls observed: GetStaticLongField, ExceptionCheck, NewObjectArray, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, NewObjectArray, SetObjectArrayElement, SetObjectArrayElement, ExceptionCheck, SetObjectArrayElement, ExceptionCheck, ExceptionCheck, ExceptionCheck, NewObjectArray, CallStaticObjectMethodA, ExceptionCheck
        return;
    }

    // native EA: 0x46ef3ae66250  (([Ljava/lang/Object;)La/CNH;)
    // lift confidence: low
    private CNH t(Object[] arg0) {
            byte v8;
            long v15;
            long v18;
            long v23;
            long v24;
            long v28;
            long v35;
            long v38;
            long v43;
            long v44;
            long v48;
            long v57;
            long v59;
            long v66;
            long v71;
            long v74;
            long v83;
            long v85;
            long v91;
            long v93;
            long v97;
            long v111;
            long v113;
            long v115;
            long v120;
            long v123;
            long v130;
            long v136;
            long v140;
            long v144;
            long v146;
            long v148;
            long v155;
            long v167;
            long v169;
            long v173;
            long v176;
            long v179;
            long v184;
            long v185;
            long v186;
            long v187;
            long v188;
            long v189;
            long v190;
            long v191;

        v190 = 0;
        if (arg0 == 0) {
            // goto LABEL_60;
        }
        if (arg0.length <= 0) {
            // goto LABEL_64;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_63:
            // label LABEL_64:
            return null;
        }
        if (arg0[0] == 0) {
            // goto LABEL_60;
        }
        v189 = arg0[0].longValue();
        v15 = hW.a ^ v189;
        if (((int)(NativeSupport.raw(41941, v184))) == 0) {
            v57 = Object.lookup();
            return null;
            v59 = new Class[3];
            v59[0] = MethodHandles.Lookup.class;
            v59[1] = String.class;
            v59[2] = MethodType.class;
            v66 = MethodType.methodType();
            return null;
            v57.findStatic();
            return null;
            v71 = new Class[3];
            v74 = env;
            NativeSupport.raw(a1, v71, 0, Object.class);
            v71[1] = Long.TYPE;
            v71[2] = Long.TYPE;
            v83 = MethodType.methodType();
            v85 = new Object[3];
            v85[0] = v57;
            v85[1] = "r";
            v85[2] = v83;
            v184 = InternalUtil.invokeMethodHandle();
            v184 = InternalUtil.spreadOf();
            v91 = NewGlobalRef(v184);
            v184 = sub_46EF4360ED20(a1, 41941, v91);
        }
        v18 = new Object[3];
        v18[0] = self.I;
        v23 = Long.valueOf();
        v18[1] = v23;
        v24 = Long.valueOf();
        v18[2] = v24;
        v28 = InternalUtil.invokeSpread();
        if (v28 == 0) {
            // goto LABEL_60;
        }
        v188 = v28.stream();
        if (v188 == 0) {
            // goto LABEL_60;
        }
        v188 = v188.findFirst();
        if (((int)(NativeSupport.raw(41976, v184))) == 0) {
            v93 = Object.lookup();
            v97 = new Class[1];
            v97[0] = Object.class;
            v187 = MethodType.methodType();
            v185 = new Class[0];
            v176 = (int)(((int)(v185 >>> 32)) >>> 32);
            v111 = MethodType.methodType();
            return null;
            v176 = 5;
            v113 = MethodHandleNatives.linkMethodHandleConstant();
            v115 = new Class[1];
            v115[0] = jW.class;
            v191 = MethodType.methodType();
            v120 = new Class[6];
            v123 = env;
            NativeSupport.raw(a1, v120, 0, MethodHandles.Lookup.class);
            v120[1] = String.class;
            v120[2] = MethodType.class;
            v120[3] = MethodType.class;
            v120[4] = MethodHandle.class;
            v120[5] = MethodType.class;
            v130 = MethodType.methodType();
            v186 = v93.findStatic();
            return null;
            v179 = new Class[0];
            v136 = MethodType.methodType();
            v140 = new Object[6];
            v140[0] = v93;
            v140[1] = "apply";
            v140[2] = v136;
            v140[3] = v187;
            v140[4] = v113;
            v140[5] = v191;
            v184 = InternalUtil.invokeMethodHandle();
            v184 = InternalUtil.spreadOf();
            v144 = NewGlobalRef(v184);
            v184 = sub_46EF4360ED20(a1, 41976, v144);
        }
        new Object[0];
        v35 = InternalUtil.invokeSpread();
        if (v188 == 0) {
            // goto LABEL_60;
        }
        v188 = v188.map(v35);
        if (((int)(NativeSupport.raw(42000, v184))) == 0) {
            v146 = Object.lookup();
            return null;
            v148 = new Class[3];
            v148[0] = MethodHandles.Lookup.class;
            v148[1] = String.class;
            v148[2] = MethodType.class;
            v155 = MethodType.methodType();
            return null;
            v146.findStatic();
            return null;
            v187 = new Class[2];
            v187[0] = Long.TYPE;
            v187[1] = Long.TYPE;
            v167 = MethodType.methodType();
            v169 = new Object[3];
            v169[0] = v146;
            v169[1] = "\u00db";
            v169[2] = v167;
            v184 = InternalUtil.invokeMethodHandle();
            v184 = InternalUtil.spreadOf();
            v173 = NewGlobalRef(v184);
            v184 = sub_46EF4360ED20(a1, 42000, v173);
        }
        v38 = new Object[2];
        v43 = Long.valueOf();
        v38[0] = v43;
        v44 = Long.valueOf();
        v38[1] = v44;
        v48 = InternalUtil.invokeSpread();
        if (v188 != 0) {
            v188 = v188.orElse(v48);
            if ((CNH.class == 0) || ((v188 instanceof CNH) != 0)) {
                return null;
            }
            // goto LABEL_63;
        }
        // label LABEL_60:
        // goto LABEL_64;
    }

    // native EA: 0x46ef3ae683b0  ((La/Yo;)V)
    // lift confidence: low
    public void Q(Yo arg0) {
            long v10;
            long v15;
            long v16;
            long v20;
            long v22;
            long v23;
            long v25;
            long v27;
            long v32;
            long v33;
            long v37;
            byte v39;
            long v41;
            long v46;
            long v47;
            long v51;
            long v55;
            long v56;
            long v61;
            long v62;
            long v67;
            long v69;
            long v71;
            long v73;
            long v80;
            long v84;
            long v90;
            long v93;
            long v95;
            long v101;
            long v103;
            long v104;
            long v106;
            long v107;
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
            long v165;
            long v166;
            long v172;
            long v174;
            long v179;
            long v181;
            long v186;
            long v190;
            long v192;
            long v197;
            long v199;
            long v201;
            long v204;
            long v209;
            long v216;
            long v219;
            long v227;
            long v229;
            long v235;
            long v241;
            long v244;
            long v245;
            long v251;
            long v252;
            long v256;
            long v258;
            long v259;
            long v261;
            long v262;
            long v267;
            long v268;
            long v273;
            long v276;
            long v278;
            long v279;
            long v282;
            long v285;
            long v287;
            long v290;
            long v294;
            long v296;
            long v299;
            long v301;
            long v307;
            long v309;
            long v314;
            long v315;
            long v319;
            long v321;
            long v323;
            long v326;
            long v328;
            long v331;
            long v332;
            long v336;
            long v337;
            long v343;
            long v344;
            long v348;
            long v350;
            long v351;
            long v353;
            long v355;
            long v356;
            long v364;
            long v368;
            long v371;
            long v375;
            long v377;
            long v380;
            long v382;
            long v388;
            long v389;
            byte v392;
            long v394;
            long v400;
            long v404;
            long v410;
            long v413;
            long v415;
            long v421;
            long v423;
            long v426;
            long v430;
            long v432;
            long v439;
            long v440;
            long v445;
            long v447;
            long v450;
            long v452;
            long v458;
            long v460;
            long v462;
            long v464;
            long v471;
            long v477;
            long v486;
            long v488;
            long v495;
            long v502;
            long v504;
            long v510;
            long v511;
            long v516;
            long v518;
            long v521;
            long v523;
            long v529;
            long v532;
            long v538;
            long v539;
            long v543;
            long v546;
            long v548;
            long v555;
            long v561;
            long v570;
            long v572;
            long v578;
            long v581;
            long v587;
            long v594;
            long v600;
            long v603;
            long v605;
            long v611;
            long v614;
            long v619;
            long v620;
            long v627;
            long v633;
            long v640;
            long v647;
            long v650;
            long v652;
            long v658;
            long v661;
            long v667;
            long v668;
            long v675;
            long v681;
            long v686;
            long v691;
            long v694;
            long v696;
            long v702;
            long v704;
            long v709;
            long v710;
            long v716;
            long v718;
            long v724;
            long v726;
            long v729;
            long v734;
            long v736;
            long v739;
            long v741;
            long v747;
            long v750;
            long v755;
            long v756;
            long v760;
            long v762;
            long v763;
            byte v764;
            long v766;
            long v768;
            byte v769;
            long v771;
            long v773;
            long v779;
            long v787;
            long v792;
            long v794;
            long v796;
            long v802;
            long v804;
            long v808;
            long v812;
            long v816;
            int v818;
            long v823;
            long v829;
            long v830;
            long v835;
            long v837;
            long v844;
            long v850;
            long v859;
            long v861;
            long v867;
            long v869;
            long v871;
            long v881;
            long v883;
            long v884;
            long v885;
            long v888;
            long v891;
            long v893;
            long v896;
            long v899;
            long v908;
            long v909;
            long v910;
            long v911;
            long v912;
            long v913;

        if (((int)(NativeSupport.raw(41945, v908))) == 0) {
            v71 = Object.lookup();
            return;
            v73 = new Class[3];
            v73[0] = MethodHandles.Lookup.class;
            v73[1] = String.class;
            v73[2] = MethodType.class;
            v80 = MethodType.methodType();
            v909 = v71.findStatic();
            return;
            v84 = new Class[2];
            v90 = GetStaticObjectField(Long.class);
            v84[0] = v90;
            v84[1] = Long.TYPE;
            v93 = MethodType.methodType();
            v95 = new Object[3];
            v95[0] = v71;
            v95[1] = "\u00c6";
            v95[2] = v93;
            v908 = InternalUtil.invokeMethodHandle();
            v908 = InternalUtil.spreadOf();
            v101 = NewGlobalRef(v908);
            v908 = sub_46EF4360ED20(a1, 41945, v101);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        if (self == 0) {
            v22 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_92;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_88;
            }
        }
        if (hW.class == 0) {
            // goto LABEL_93;
        }
        v22 = env;
        v23 = NativeSupport.raw(a1, self, self.R);
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        if (((int)(NativeSupport.raw(41946, v908))) != 0) {
            // goto LABEL_20;
        }
        if (Object.class == 0) {
            // goto LABEL_88;
        }
        if (lookup == 0) {
            // goto LABEL_88;
        }
        v909 = Object.lookup();
        // goto LABEL_88;
        v165 = env;
        v166 = NativeSupport.raw(a1, 3, Class.class, 0);
        v165 = env;
        NativeSupport.raw(a1, v166, 0, MethodHandles.Lookup.class);
        v165 = env;
        NativeSupport.raw(a1, v166, 1, String.class);
        v165 = env;
        NativeSupport.raw(a1, v166, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_88;
        }
        v172 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        // goto LABEL_88;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_88;
        }
        v174 = env;
        if (self.findStatic == 0) {
            v103 = NativeSupport.raw(a1);
            // goto LABEL_89;
        }
        NativeSupport.raw(a1, "c");
        v911 = v909.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        if (Boolean.class == 0) {
            // goto LABEL_88;
        }
        v179 = env;
        if (Boolean.TYPE == 0) {
            // goto LABEL_197;
        }
        v913 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v165 = env;
        if (Class.class == 0) {
            // goto LABEL_167;
        }
        v181 = NativeSupport.raw(a1, 3, Class.class, 0);
        v165 = env;
        if (Object.class == 0) {
            // goto LABEL_167;
        }
        NativeSupport.raw(a1, v181, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_88;
        }
        v179 = env;
        if (Long.TYPE == 0) {
            // label LABEL_197:
            v103 = NativeSupport.raw(a1);
            // goto LABEL_89;
        }
        v186 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v181[1] = v186;
        v181[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_88;
        }
        v190 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        v165 = env;
        v192 = NativeSupport.raw(a1, 3, Object.class, 0, v181, v172);
        v192[0] = v909;
        v192[1] = "r";
        v192[2] = v190;
        if (InternalUtil.class == 0) {
            // goto LABEL_88;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_88;
        }
        v908 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_88;
        }
        v908 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        v197 = NewGlobalRef(v908);
        v908 = sub_46EF4360ED20(a1, 41946, v197);
        // label LABEL_20:
        v25 = env;
        if (Object.class == 0) {
            v107 = NativeSupport.raw(a1);
            // goto LABEL_94;
        }
        v27 = NativeSupport.raw(a1, 3, Object.class, 0);
        v27[0] = v23;
        if (Long.class == 0) {
            // goto LABEL_93;
        }
        if (Long.class == 0) {
            // goto LABEL_93;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_93;
        }
        v32 = Long.valueOf();
        v27[1] = v32;
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        v33 = Long.valueOf();
        v27[2] = v33;
        if (NativeSupport.hasException()) {
            // goto LABEL_88;
        }
        v37 = InternalUtil.invokeSpread();
        v39 = v37.booleanValue();
        if (v39 == 0) {
            return;
        }
        if (((int)(NativeSupport.raw(41949, v908))) == 0) {
            v199 = Object.lookup();
            return;
            v201 = new Class[3];
            v204 = env;
            NativeSupport.raw(a1, v201, 0, MethodHandles.Lookup.class);
            v201[1] = String.class;
            v201[2] = MethodType.class;
            v209 = MethodType.methodType();
            v910 = v199.findStatic();
            return;
            v216 = new Class[3];
            v219 = env;
            NativeSupport.raw(a1, v216, 0, Object.class);
            v216[1] = Long.TYPE;
            v216[2] = Long.TYPE;
            v227 = MethodType.methodType();
            v229 = new Object[3];
            v229[0] = v199;
            v229[1] = "r";
            v229[2] = v227;
            v908 = InternalUtil.invokeMethodHandle();
            v908 = InternalUtil.spreadOf();
            v235 = NewGlobalRef(v908);
            v908 = sub_46EF4360ED20(a1, 41949, v235);
        }
        v41 = new Object[3];
        v41[0] = arg0;
        v46 = Long.valueOf();
        v41[1] = v46;
        v47 = Long.valueOf();
        v41[2] = v47;
        v51 = InternalUtil.invokeSpread();
        if (v20 != 0) {
            // label LABEL_45:
            if ((v51 instanceof vx) == 0) {
                // goto LABEL_464;
            }
            if (v20 != 0) {
                // goto LABEL_48;
            }
            if (((int)(NativeSupport.raw(41954, v908))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_281;
                }
                if (lookup == 0) {
                    // goto LABEL_281;
                }
                v326 = Object.lookup();
                // goto LABEL_281;
                v278 = env;
                if (Class.class == 0) {
                    // goto LABEL_365;
                }
                v394 = NativeSupport.raw(a1, 3, Class.class, 0);
                v278 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_365;
                }
                NativeSupport.raw(a1, v394, 0, MethodHandles.Lookup.class);
                v278 = env;
                if (String.class == 0) {
                    // goto LABEL_365;
                }
                NativeSupport.raw(a1, v394, 1, String.class);
                v278 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_365;
                }
                NativeSupport.raw(a1, v394, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_281;
                }
                v400 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_281;
                }
                // goto LABEL_281;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_281;
                }
                v287 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_659;
                }
                v884 = NativeSupport.raw(a1, "c");
                v910 = v326.findStatic();
                // goto LABEL_281;
                v278 = env;
                if (Class.class == 0) {
                    // goto LABEL_365;
                }
                v404 = NativeSupport.raw(a1, 3, Class.class, 0, v884, v400, MethodHandles.Lookup.class);
                v278 = env;
                if (Object.class == 0) {
                    // goto LABEL_365;
                }
                NativeSupport.raw(a1, v404, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_281;
                }
                v294 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_664;
                }
                v410 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v404[1] = v410;
                v404[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_281;
                }
                v413 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_281;
                }
                v278 = env;
                if (Object.class == 0) {
                    // goto LABEL_365;
                }
                v415 = NativeSupport.raw(a1, 3, Object.class, 0, v404);
                v415[0] = v326;
                v415[1] = "r";
                v415[2] = v413;
                if (InternalUtil.class == 0) {
                    // goto LABEL_281;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_281;
                }
                v908 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_281;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_281;
                }
                v908 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_281;
                }
                v421 = NewGlobalRef(v908);
                v908 = sub_46EF4360ED20(a1, 41954, v421);
            }
            v261 = env;
            if (Object.class == 0) {
                // goto LABEL_294;
            }
            v262 = NativeSupport.raw(a1, 3, Object.class, 0, v41);
            v262[0] = v51;
            if (Long.class == 0) {
                // goto LABEL_292;
            }
            if (Long.class == 0) {
                // goto LABEL_292;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_292;
            }
            v267 = Long.valueOf();
            v262[1] = v267;
            if (NativeSupport.hasException()) {
                // goto LABEL_281;
            }
            v268 = Long.valueOf();
            v262[2] = v268;
            if (NativeSupport.hasException()) {
                // goto LABEL_281;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_292;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_292;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_292;
            }
            v909 = InternalUtil.invokeSpread();
            v273 = env;
            if (NativeSupport.hasException()) {
                // label LABEL_267:
                v321 = NativeSupport.raw(a1);
                // goto LABEL_282;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_281;
            }
            if (((int)(NativeSupport.raw(41957, v908))) != 0) {
                // label LABEL_257:
                v261 = env;
                v309 = NativeSupport.raw(a1, 2, Object.class, 0, v262);
                v314 = Long.valueOf();
                v309[0] = v314;
                v315 = Long.valueOf();
                v309[1] = v315;
                v319 = InternalUtil.invokeSpread();
                v273 = env;
                if (NativeSupport.hasException()) {
                    // goto LABEL_267;
                }
                v764 = NativeSupport.raw(a1);
                v294 = env;
                if (v764 == 0) {
                    if ((NativeSupport.raw(a1, v909, v319)) == 0) {
                        return;
                    }
                    // label LABEL_48:
                    if (((int)(NativeSupport.raw(41962, v908))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_271;
                        }
                        if (lookup == 0) {
                            // goto LABEL_271;
                        }
                        v323 = Object.lookup();
                        // goto LABEL_271;
                        v355 = env;
                        if (Class.class == 0) {
                            // goto LABEL_656;
                        }
                        v356 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v355 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_656;
                        }
                        NativeSupport.raw(a1, v356, 0, MethodHandles.Lookup.class);
                        v355 = env;
                        if (String.class == 0) {
                            // goto LABEL_656;
                        }
                        NativeSupport.raw(a1, v356, 1, String.class);
                        v355 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_656;
                        }
                        NativeSupport.raw(a1, v356, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_271;
                        }
                        v364 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_271;
                        }
                        if (hW.class == 0) {
                            // goto LABEL_271;
                        }
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_271;
                        }
                        v368 = env;
                        if (self.findStatic == 0) {
                            // label LABEL_657:
                            v69 = NativeSupport.raw(a1);
                            // goto LABEL_272;
                        }
                        v883 = NativeSupport.raw(a1, "c");
                        v909 = v323.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_271;
                        }
                        if (mx.class == 0) {
                            // goto LABEL_271;
                        }
                        v355 = env;
                        if (Class.class == 0) {
                            // goto LABEL_656;
                        }
                        v371 = NativeSupport.raw(a1, 2, Class.class, 0, v883, v364, MethodHandles.Lookup.class);
                        if (Long.class == 0) {
                            // goto LABEL_271;
                        }
                        v375 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_658;
                        }
                        v377 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v371[0] = v377;
                        v371[1] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_271;
                        }
                        v380 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_271;
                        }
                        v355 = env;
                        if (Object.class == 0) {
                            // goto LABEL_656;
                        }
                        v382 = NativeSupport.raw(a1, 3, Object.class, 0, v371);
                        v382[0] = v323;
                        v382[1] = "\u00db";
                        v382[2] = v380;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_271;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_271;
                        }
                        v908 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_271;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_271;
                        }
                        v908 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_271;
                        }
                        v388 = NewGlobalRef(v908);
                        v908 = sub_46EF4360ED20(a1, 41962, v388);
                    }
                    v55 = env;
                    if (Object.class == 0) {
                        // goto LABEL_735;
                    }
                    v56 = NativeSupport.raw(a1, 2, Object.class, 0);
                    if (Long.class == 0) {
                        // goto LABEL_734;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_734;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_734;
                    }
                    v61 = Long.valueOf();
                    v56[0] = v61;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_271;
                    }
                    v62 = Long.valueOf();
                    v56[1] = v62;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_271;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_734;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_734;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_734;
                    }
                    v909 = InternalUtil.invokeSpread();
                    v67 = env;
                    if (NativeSupport.hasException()) {
                        // label LABEL_59:
                        v69 = NativeSupport.raw(a1);
                        // goto LABEL_272;
                    }
                    if ((NativeSupport.raw(a1)) != 0) {
                        // goto LABEL_271;
                    }
                    if (((int)(NativeSupport.raw(41964, v908))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_271;
                        }
                        if (lookup == 0) {
                            // goto LABEL_271;
                        }
                        v910 = Object.lookup();
                        // goto LABEL_271;
                        v355 = env;
                        if (Class.class == 0) {
                            // goto LABEL_656;
                        }
                        v581 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v355 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_656;
                        }
                        NativeSupport.raw(a1, v581, 0, MethodHandles.Lookup.class);
                        v355 = env;
                        if (String.class == 0) {
                            // goto LABEL_656;
                        }
                        NativeSupport.raw(a1, v581, 1, String.class);
                        v355 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_656;
                        }
                        NativeSupport.raw(a1, v581, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_271;
                        }
                        v587 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_271;
                        }
                        if (hW.class == 0) {
                            // goto LABEL_271;
                        }
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_271;
                        }
                        v368 = env;
                        if (self.findStatic == 0) {
                            // goto LABEL_657;
                        }
                        v891 = NativeSupport.raw(a1, "c");
                        v910 = v910.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_271;
                        }
                        if (CE2.class == 0) {
                            // goto LABEL_271;
                        }
                        v355 = env;
                        if (Class.class == 0) {
                            // goto LABEL_656;
                        }
                        v594 = NativeSupport.raw(a1, 3, Class.class, 0, v891, v587, MethodHandles.Lookup.class);
                        v355 = env;
                        if (Object.class == 0) {
                            // goto LABEL_656;
                        }
                        NativeSupport.raw(a1, v594, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_271;
                        }
                        v375 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_658;
                        }
                        v600 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v594[1] = v600;
                        v594[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_271;
                        }
                        v603 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_271;
                        }
                        v355 = env;
                        if (Object.class == 0) {
                            // goto LABEL_656;
                        }
                        v605 = NativeSupport.raw(a1, 3, Object.class, 0, v594);
                        v605[0] = v910;
                        v605[1] = "r";
                        v605[2] = v603;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_271;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_271;
                        }
                        v908 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_271;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_271;
                        }
                        v908 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_271;
                        }
                        v611 = NewGlobalRef(v908);
                        v908 = sub_46EF4360ED20(a1, 41964, v611);
                    }
                    v55 = env;
                    if (Object.class == 0) {
                        // goto LABEL_735;
                    }
                    v614 = NativeSupport.raw(a1, 3, Object.class, 0, v56);
                    v614[0] = v909;
                    if (Long.class == 0) {
                        // goto LABEL_734;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_734;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_734;
                    }
                    v619 = Long.valueOf();
                    v614[1] = v619;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_271;
                    }
                    v620 = Long.valueOf();
                    v614[2] = v620;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_271;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_734;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_734;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_734;
                    }
                    v909 = InternalUtil.invokeSpread();
                    v67 = env;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_59;
                    }
                    if ((NativeSupport.raw(a1)) != 0) {
                        // goto LABEL_271;
                    }
                    if (((int)(NativeSupport.raw(41966, v908))) != 0) {
                        // goto LABEL_566;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_271;
                    }
                    if (lookup == 0) {
                        // goto LABEL_271;
                    }
                    v910 = Object.lookup();
                    // goto LABEL_271;
                    v355 = env;
                    if (Class.class == 0) {
                        // goto LABEL_656;
                    }
                    v627 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v355 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_656;
                    }
                    NativeSupport.raw(a1, v627, 0, MethodHandles.Lookup.class);
                    v355 = env;
                    if (String.class == 0) {
                        // goto LABEL_656;
                    }
                    NativeSupport.raw(a1, v627, 1, String.class);
                    v355 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_656;
                    }
                    NativeSupport.raw(a1, v627, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_271;
                    }
                    v633 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_271;
                    }
                    if (hW.class == 0) {
                        // goto LABEL_271;
                    }
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_271;
                    }
                    v368 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_657;
                    }
                    v893 = NativeSupport.raw(a1, "c");
                    v910 = v910.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_271;
                    }
                    if (SI.class == 0) {
                        // goto LABEL_271;
                    }
                    v355 = env;
                    if (Class.class == 0) {
                        // goto LABEL_656;
                    }
                    v640 = NativeSupport.raw(a1, 4, Class.class, 0, v893, v633, MethodHandles.Lookup.class);
                    v355 = env;
                    if (Object.class == 0) {
                        // goto LABEL_656;
                    }
                    NativeSupport.raw(a1, v640, 0, Object.class);
                    v640[1] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_271;
                    }
                    v375 = env;
                    v647 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v640[2] = v647;
                    v640[3] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_271;
                    }
                    v650 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_271;
                    }
                    v355 = env;
                    if (Object.class == 0) {
                        // goto LABEL_656;
                    }
                    v652 = NativeSupport.raw(a1, 3, Object.class, 0, v640);
                    v652[0] = v910;
                    v652[1] = "r";
                    v652[2] = v650;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_271;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_271;
                    }
                    v908 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_271;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_271;
                    }
                    v908 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_271;
                    }
                    v658 = NewGlobalRef(v908);
                    v908 = sub_46EF4360ED20(a1, 41966, v658);
                    // label LABEL_566:
                    v55 = env;
                    if (Object.class == 0) {
                        // goto LABEL_735;
                    }
                    v661 = NativeSupport.raw(a1, 4, Object.class, 0, v614);
                    v661[0] = v51;
                    v661[1] = v909;
                    if (Long.class == 0) {
                        // goto LABEL_734;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_734;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_734;
                    }
                    v667 = Long.valueOf();
                    v661[2] = v667;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_271;
                    }
                    v668 = Long.valueOf();
                    v661[3] = v668;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_271;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_734;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_734;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_734;
                    }
                    v909 = InternalUtil.invokeSpread();
                    v67 = env;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_59;
                    }
                    if ((NativeSupport.raw(a1)) != 0) {
                        // goto LABEL_271;
                    }
                    if (((int)(NativeSupport.raw(41968, v908))) != 0) {
                        // goto LABEL_605;
                    }
                    // label LABEL_271:
                    v69 = NativeSupport.exceptionOccurred();
                    // goto LABEL_272;
                    v355 = env;
                    if (Class.class == 0) {
                        // goto LABEL_656;
                    }
                    v675 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v355 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_656;
                    }
                    NativeSupport.raw(a1, v675, 0, MethodHandles.Lookup.class);
                    v355 = env;
                    if (String.class == 0) {
                        // goto LABEL_656;
                    }
                    NativeSupport.raw(a1, v675, 1, String.class);
                    v355 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_656;
                    }
                    NativeSupport.raw(a1, v675, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_271;
                    }
                    v681 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_271;
                    }
                    // goto LABEL_271;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_271;
                    }
                    v368 = env;
                    v896 = NativeSupport.raw(a1, "c");
                    v910 = v910.findStatic();
                    // goto LABEL_271;
                    v355 = env;
                    v686 = NativeSupport.raw(a1, 2, Class.class, 0, v896, v681, MethodHandles.Lookup.class);
                    if (Long.class == 0) {
                        // goto LABEL_271;
                    }
                    v375 = env;
                    v691 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v686[0] = v691;
                    v686[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_271;
                    }
                    v694 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_271;
                    }
                    v355 = env;
                    v696 = NativeSupport.raw(a1, 3, Object.class, 0, v686);
                    v696[0] = v910;
                    v696[1] = "\u00db";
                    v696[2] = v694;
                    v908 = InternalUtil.invokeMethodHandle();
                    v908 = InternalUtil.spreadOf();
                    v702 = NewGlobalRef(v908);
                    v908 = sub_46EF4360ED20(a1, 41968, v702);
                    // label LABEL_605:
                    v55 = env;
                    if (Object.class == 0) {
                        // goto LABEL_735;
                    }
                    v704 = NativeSupport.raw(a1, 2, Object.class, 0, v661);
                    if (Long.class == 0) {
                        // goto LABEL_734;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_734;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_734;
                    }
                    v709 = Long.valueOf();
                    v704[0] = v709;
                    v710 = Long.valueOf();
                    v704[1] = v710;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_734;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_734;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_734;
                    }
                    v910 = InternalUtil.invokeSpread();
                    v67 = env;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_59;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        if (((int)(NativeSupport.raw(41970, v908))) != 0) {
                            // label LABEL_645:
                            v55 = env;
                            if (Object.class == 0) {
                                // goto LABEL_735;
                            }
                            v750 = NativeSupport.raw(a1, 3, Object.class, 0, v704);
                            v750[0] = v910;
                            if (Long.class == 0) {
                                // goto LABEL_734;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_734;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_734;
                            }
                            v755 = Long.valueOf();
                            v750[1] = v755;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_734;
                            }
                            v756 = Long.valueOf();
                            v750[2] = v756;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_734;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_734;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_734;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_734;
                            }
                            v760 = InternalUtil.invokeSpread();
                            v762 = env;
                            if (NativeSupport.hasException()) {
                                v763 = NativeSupport.raw(a1);
                                // goto LABEL_736;
                            }
                            v769 = NativeSupport.raw(a1);
                            v734 = env;
                            if (v769 != 0) {
                                // goto LABEL_789;
                            }
                            if ((NativeSupport.raw(a1, v909, v760)) == 0) {
                                return;
                            }
                            if (((int)(NativeSupport.raw(41972, v908))) != 0) {
                                // label LABEL_712:
                                v55 = env;
                                v804 = NativeSupport.raw(a1, 2, Object.class, 0, v750);
                                if (Integer.class == 0) {
                                    // goto LABEL_734;
                                }
                                if (Integer.class == 0) {
                                    // goto LABEL_734;
                                }
                                if (Integer.valueOf == 0) {
                                    // goto LABEL_734;
                                }
                                v808 = Integer.valueOf();
                                v804[0] = v808;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_734;
                                }
                                if (Long.class == 0) {
                                    // goto LABEL_734;
                                }
                                if (Long.class == 0) {
                                    // goto LABEL_734;
                                }
                                if (Long.valueOf == 0) {
                                    // goto LABEL_734;
                                }
                                v812 = Long.valueOf();
                                v804[1] = v812;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_734;
                                }
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_734;
                                }
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_734;
                                }
                                if (InternalUtil.invokeSpread == 0) {
                                    // goto LABEL_734;
                                }
                                v816 = InternalUtil.invokeSpread();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_734;
                                }
                                if (Integer.class == 0) {
                                    // goto LABEL_734;
                                }
                                if (self.intValue == 0) {
                                    // goto LABEL_734;
                                }
                                v818 = v816.intValue();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_734;
                                }
                                // label LABEL_731:
                                self.G = v818;
                                return;
                                // goto LABEL_734;
                                v734 = env;
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                // goto LABEL_731;
                                // label LABEL_734:
                                v763 = NativeSupport.exceptionOccurred();
                                // goto LABEL_736;
                                // goto LABEL_789;
                                // label LABEL_735:
                                v763 = NativeSupport.raw(a1);
                                // goto LABEL_736;
                            }
                            if (Object.class == 0) {
                                // goto LABEL_734;
                            }
                            if (lookup == 0) {
                                // goto LABEL_734;
                            }
                            v771 = Object.lookup();
                            // goto LABEL_734;
                            v55 = env;
                            if (Class.class == 0) {
                                // goto LABEL_735;
                            }
                            v773 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v55 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_735;
                            }
                            NativeSupport.raw(a1, v773, 0, MethodHandles.Lookup.class);
                            v55 = env;
                            if (String.class == 0) {
                                // goto LABEL_735;
                            }
                            NativeSupport.raw(a1, v773, 1, String.class);
                            v55 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_735;
                            }
                            NativeSupport.raw(a1, v773, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_734;
                            }
                            v779 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_734;
                            }
                            // goto LABEL_734;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_734;
                            }
                            v726 = env;
                            NativeSupport.raw(a1, aBxes);
                            v909 = v771.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_734;
                            }
                            if (Integer.class == 0) {
                                // goto LABEL_734;
                            }
                            v734 = env;
                            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                            v55 = env;
                            if (Class.class == 0) {
                                // goto LABEL_735;
                            }
                            v787 = NativeSupport.raw(a1, 2, Class.class, 0);
                            v787[0] = Integer.TYPE;
                            if (Long.class == 0) {
                                // goto LABEL_734;
                            }
                            v734 = env;
                            v792 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v787[1] = v792;
                            if (MethodType.class == 0) {
                                // goto LABEL_734;
                            }
                            v794 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_734;
                            }
                            v55 = env;
                            if (Object.class == 0) {
                                // goto LABEL_735;
                            }
                            v796 = NativeSupport.raw(a1, 3, Object.class, 0, v787, v779);
                            v796[0] = v771;
                            v796[1] = "l";
                            v796[2] = v794;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_734;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_734;
                            }
                            v908 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_734;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_734;
                            }
                            v908 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_734;
                            }
                            v802 = NewGlobalRef(v908);
                            v908 = sub_46EF4360ED20(a1, 41972, v802);
                            // goto LABEL_712;
                            // label LABEL_789:
                            v763 = NativeSupport.raw(a1);
                            // label LABEL_736:
                            v109 = env;
                            if ((NativeSupport.raw(a1, v763, Pl.class)) != 0) {
                                // goto LABEL_738;
                            }
                            // label LABEL_752:
                            v123 = env;
                            // goto LABEL_753;
                            // label LABEL_751:
                            NativeSupport.raw(a1);
                            // goto LABEL_752;
                            // label LABEL_788:
                            v763 = NativeSupport.raw(a1);
                            // goto LABEL_736;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_734;
                        }
                        if (lookup == 0) {
                            // goto LABEL_734;
                        }
                        v716 = Object.lookup();
                        // goto LABEL_734;
                        v55 = env;
                        if (Class.class == 0) {
                            // goto LABEL_735;
                        }
                        v718 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v55 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_735;
                        }
                        NativeSupport.raw(a1, v718, 0, MethodHandles.Lookup.class);
                        v55 = env;
                        if (String.class == 0) {
                            // goto LABEL_735;
                        }
                        NativeSupport.raw(a1, v718, 1, String.class);
                        v55 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_735;
                        }
                        NativeSupport.raw(a1, v718, 2, MethodType.class);
                        if (MethodType.methodType == 0) {
                            // goto LABEL_734;
                        }
                        v724 = MethodType.methodType();
                        // goto LABEL_734;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_734;
                        }
                        v726 = env;
                        if (self.findStatic == 0) {
                            // goto LABEL_788;
                        }
                        v899 = NativeSupport.raw(a1, "c");
                        v911 = v716.findStatic();
                        // goto LABEL_734;
                        v55 = env;
                        if (Class.class == 0) {
                            // goto LABEL_735;
                        }
                        v729 = NativeSupport.raw(a1, 3, Class.class, 0, v899, v724, MethodHandles.Lookup.class);
                        v55 = env;
                        if (Object.class == 0) {
                            // goto LABEL_735;
                        }
                        NativeSupport.raw(a1, v729, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_734;
                        }
                        v734 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_789;
                        }
                        v736 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v729[1] = v736;
                        v729[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_734;
                        }
                        v739 = MethodType.methodType();
                        v55 = env;
                        if (Object.class == 0) {
                            // goto LABEL_735;
                        }
                        v741 = NativeSupport.raw(a1, 3, Object.class, 0, v729);
                        v741[0] = v716;
                        v741[1] = "r";
                        v741[2] = v739;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_734;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_734;
                        }
                        v908 = InternalUtil.invokeMethodHandle();
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_734;
                        }
                        v908 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_734;
                        }
                        v747 = NewGlobalRef(v908);
                        v908 = sub_46EF4360ED20(a1, 41970, v747);
                        // goto LABEL_645;
                    }
                    // goto LABEL_271;
                    // goto LABEL_271;
                    // goto LABEL_656;
                    // goto LABEL_658;
                    // label LABEL_656:
                    v69 = NativeSupport.raw(a1);
                    // goto LABEL_272;
                    // goto LABEL_657;
                    // label LABEL_658:
                    v69 = NativeSupport.raw(a1);
                    // label LABEL_272:
                    v106 = env;
                    if ((NativeSupport.raw(a1, v69, Pl.class)) == 0) {
                        // goto LABEL_276;
                    }
                    // label LABEL_738:
                    if (((int)(NativeSupport.raw(41973, v908))) == 0) {
                        v835 = Object.lookup();
                        return;
                        v837 = new Class[3];
                        v837[0] = MethodHandles.Lookup.class;
                        v837[1] = String.class;
                        v837[2] = MethodType.class;
                        v844 = MethodType.methodType();
                        return;
                        v912 = v835.findStatic();
                        return;
                        v850 = new Class[3];
                        v850[0] = Object.class;
                        v850[1] = Long.TYPE;
                        v850[2] = Long.TYPE;
                        v859 = MethodType.methodType();
                        v861 = new Object[3];
                        v861[0] = v835;
                        v861[1] = "\u00c6";
                        v861[2] = v859;
                        v908 = InternalUtil.invokeMethodHandle();
                        v908 = InternalUtil.spreadOf();
                        v867 = NewGlobalRef(v908);
                        v908 = sub_46EF4360ED20(a1, 41973, v867);
                    }
                    v823 = new Object[3];
                    v823[0] = v69;
                    v829 = Long.valueOf();
                    v823[1] = v829;
                    v830 = Long.valueOf();
                    v823[2] = v830;
                    v122 = InternalUtil.invokeSpread();
                    if (v122 == 0) {
                        // label LABEL_465:
                        return;
                    }
                    // goto LABEL_107;
                    // goto LABEL_275;
                }
                // goto LABEL_664;
                // goto LABEL_292;
                // label LABEL_281:
                v321 = NativeSupport.exceptionOccurred();
                // goto LABEL_282;
                // label LABEL_292:
                v332 = NativeSupport.exceptionOccurred();
                // goto LABEL_295;
                // label LABEL_294:
                v332 = NativeSupport.raw(a1);
                // label LABEL_295:
                v328 = env;
                if ((NativeSupport.raw(a1, v332, Pl.class)) == 0) {
                    v389 = env;
                    // label LABEL_339:
                    v392 = NativeSupport.raw(a1, v332, Pl.class);
                    // goto LABEL_451;
                }
                // label LABEL_297:
                if (((int)(NativeSupport.raw(41959, v908))) != 0) {
                    // goto LABEL_298;
                }
                if (Object.class == 0) {
                    // goto LABEL_312;
                }
                if (lookup == 0) {
                    // goto LABEL_312;
                }
                v353 = Object.lookup();
                // goto LABEL_312;
                v336 = env;
                if (Class.class == 0) {
                    // goto LABEL_448;
                }
                v495 = NativeSupport.raw(a1, 3, Class.class, 0);
                v336 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_448;
                }
                NativeSupport.raw(a1, v495, 0, MethodHandles.Lookup.class);
                v336 = env;
                if (String.class == 0) {
                    // goto LABEL_448;
                }
                NativeSupport.raw(a1, v495, 1, String.class);
                v336 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_448;
                }
                NativeSupport.raw(a1, v495, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_312;
                }
                v502 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_312;
                }
                // goto LABEL_312;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_312;
                }
                v504 = env;
                if (self.findStatic == 0) {
                    v351 = NativeSupport.raw(a1);
                    // goto LABEL_449;
                }
                v888 = NativeSupport.raw(a1, "c");
                v912 = v353.findStatic();
                if (NativeSupport.hasException()) {
                    // label LABEL_312:
                    v351 = NativeSupport.exceptionOccurred();
                    // goto LABEL_449;
                }
                v510 = env;
                v511 = NativeSupport.raw(a1, 3, Class.class, 0, v888, v502, MethodHandles.Lookup.class);
                v510 = env;
                NativeSupport.raw(a1, v511, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_447;
                }
                v516 = env;
                if (Long.TYPE == 0) {
                    v529 = NativeSupport.raw(a1);
                    // goto LABEL_679;
                }
                v518 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v511[1] = v518;
                v511[2] = Long.TYPE;
                // label LABEL_447:
                // label LABEL_679:
                v389 = env;
                // goto LABEL_339;
                v510 = env;
                v523 = NativeSupport.raw(a1, 3, Object.class, 0, v511);
                v523[0] = v353;
                v523[1] = "\u00c6";
                v523[2] = v521;
                v908 = InternalUtil.invokeMethodHandle();
                v908 = InternalUtil.spreadOf();
                v768 = NewGlobalRef(v908);
                v908 = sub_46EF4360ED20(a1, 41959, v768);
                // label LABEL_298:
                v336 = env;
                v337 = NativeSupport.raw(a1, 3, Object.class, 0);
                v337[0] = v529;
                if (Long.class == 0) {
                    // goto LABEL_312;
                }
                if (Long.class == 0) {
                    // goto LABEL_312;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_312;
                }
                v343 = Long.valueOf();
                v337[1] = v343;
                if (NativeSupport.hasException()) {
                    // goto LABEL_312;
                }
                v344 = Long.valueOf();
                v337[2] = v344;
                if (NativeSupport.hasException()) {
                    // goto LABEL_312;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_312;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_312;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_312;
                }
                v348 = InternalUtil.invokeSpread();
                v350 = env;
                if (NativeSupport.hasException()) {
                    v351 = NativeSupport.raw(a1);
                    // goto LABEL_449;
                }
                if ((NativeSupport.raw(a1)) != 0) {
                    // goto LABEL_312;
                }
                if (v348 != 0) {
                    Throw(v348);
                    // goto LABEL_312;
                }
                v871 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_312;
                v351 = NativeSupport.raw(a1);
                // label LABEL_449:
                v460 = env;
                v392 = NativeSupport.raw(a1, v351, Pl.class);
                // label LABEL_451:
                if (v392 == 0) {
                    // goto LABEL_276;
                }
                // goto LABEL_452;
                // label LABEL_466:
                NativeSupport.raw(a1);
                // goto LABEL_276;
                // label LABEL_448:
                v351 = NativeSupport.raw(a1);
                // goto LABEL_449;
                // goto LABEL_447;
                v529 = NativeSupport.raw(a1);
                // goto LABEL_679;
                // label LABEL_675:
                v543 = NativeSupport.exceptionOccurred();
                // goto LABEL_676;
                // label LABEL_293:
                NativeSupport.raw(a1);
                // goto LABEL_276;
            }
            if (Object.class == 0) {
                // goto LABEL_281;
            }
            if (lookup == 0) {
                // goto LABEL_281;
            }
            v276 = Object.lookup();
            // goto LABEL_281;
            v278 = env;
            if (Class.class == 0) {
                // goto LABEL_365;
            }
            v279 = NativeSupport.raw(a1, 3, Class.class, 0);
            v278 = env;
            // label LABEL_365:
            v321 = NativeSupport.raw(a1);
            // goto LABEL_282;
            NativeSupport.raw(a1, v279, 2, v282);
            if (methodType == 0) {
                // goto LABEL_281;
            }
            v285 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_281;
            }
            // goto LABEL_281;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_281;
            }
            v287 = env;
            v881 = NativeSupport.raw(a1, "c");
            v910 = v276.findStatic();
            // goto LABEL_281;
            v278 = env;
            if (Class.class == 0) {
                // goto LABEL_365;
            }
            v290 = NativeSupport.raw(a1, 2, Class.class, 0, v881, v285, MethodHandles.Lookup.class);
            if (Long.class == 0) {
                // goto LABEL_281;
            }
            v294 = env;
            v296 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v290[0] = v296;
            v290[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_281;
            }
            v299 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_281;
            }
            v278 = env;
            v301 = NativeSupport.raw(a1, 3, Object.class, 0, v290);
            v301[0] = v276;
            v301[1] = "\u00db";
            v301[2] = v299;
            if (InternalUtil.class == 0) {
                // goto LABEL_281;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_281;
            }
            v908 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_281;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_281;
            }
            v908 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_281;
            }
            v307 = NewGlobalRef(v908);
            v908 = sub_46EF4360ED20(a1, 41957, v307);
            // goto LABEL_257;
            // goto LABEL_365;
            // label LABEL_664:
            v321 = NativeSupport.raw(a1);
            // label LABEL_282:
            v328 = env;
            if ((NativeSupport.raw(a1, v321, Pl.class)) == 0) {
                if ((v321 instanceof Pl) == 0) {
                    // goto LABEL_276;
                }
                // label LABEL_452:
                if (((int)(NativeSupport.raw(41961, v908))) == 0) {
                    v546 = Object.lookup();
                    return;
                    v548 = new Class[3];
                    v548[0] = MethodHandles.Lookup.class;
                    v548[1] = String.class;
                    v548[2] = MethodType.class;
                    v555 = MethodType.methodType();
                    return;
                    v912 = v546.findStatic();
                    return;
                    v561 = new Class[3];
                    v561[0] = Object.class;
                    v561[1] = Long.TYPE;
                    v561[2] = Long.TYPE;
                    v570 = MethodType.methodType();
                    v572 = new Object[3];
                    v572[0] = v546;
                    v572[1] = "\u00c6";
                    v572[2] = v570;
                    v908 = InternalUtil.invokeMethodHandle();
                    v908 = InternalUtil.spreadOf();
                    v578 = NewGlobalRef(v908);
                    v908 = sub_46EF4360ED20(a1, 41961, v578);
                }
                v532 = new Object[3];
                v532[0] = v321;
                v538 = Long.valueOf();
                v532[1] = v538;
                v539 = Long.valueOf();
                v532[2] = v539;
                v543 = InternalUtil.invokeSpread();
                if (v543 == 0) {
                    // label LABEL_463:
                    // label LABEL_464:
                    // goto LABEL_465;
                }
                // label LABEL_676:
                Throw(v543);
                return;
            }
            // goto LABEL_297;
            // goto LABEL_293;
            // label LABEL_659:
            v321 = NativeSupport.raw(a1);
            // goto LABEL_282;
        }
        if ((v51 == 0) || ((v51 instanceof vx) == 0)) {
            return;
        }
        // goto LABEL_45;
        v104 = NativeSupport.exceptionOccurred();
        v241 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_752;
        }
        if ((NativeSupport.raw(a1, v104, Pl.class)) == 0) {
            if ((v104 instanceof Pl) == 0) {
                // goto LABEL_752;
            }
            // goto LABEL_394;
        }
        if (((int)(NativeSupport.raw(41951, v908))) != 0) {
            // goto LABEL_206;
        }
        if (Object.class == 0) {
            // goto LABEL_291;
        }
        if (lookup == 0) {
            // goto LABEL_291;
        }
        v331 = Object.lookup();
        // goto LABEL_291;
        v244 = env;
        if (Class.class == 0) {
            // goto LABEL_391;
        }
        v423 = NativeSupport.raw(a1, 3, Class.class, 0);
        v244 = env;
        // label LABEL_391:
        v259 = NativeSupport.raw(a1);
        // goto LABEL_392;
        NativeSupport.raw(a1, v423, 2, v426);
        if (methodType == 0) {
            // goto LABEL_291;
        }
        v430 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_291;
        }
        // goto LABEL_291;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_291;
        }
        v432 = env;
        if (self.findStatic == 0) {
            v259 = NativeSupport.raw(a1);
            // goto LABEL_392;
        }
        v885 = NativeSupport.raw(a1, "c");
        v912 = v331.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_291;
        }
        if (Pl.class == 0) {
            // goto LABEL_675;
        }
        v439 = env;
        v440 = NativeSupport.raw(a1, 3, Class.class, 0, v885, v430, MethodHandles.Lookup.class);
        v439 = env;
        NativeSupport.raw(a1, v440, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_390;
        }
        v445 = env;
        if (Long.TYPE == 0) {
            v458 = NativeSupport.raw(a1);
            // goto LABEL_671;
        }
        v447 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v440[1] = v447;
        v440[2] = Long.TYPE;
        // label LABEL_390:
        // goto LABEL_671;
        v439 = env;
        v452 = NativeSupport.raw(a1, 3, Object.class, 0, v440);
        v452[0] = v331;
        v452[1] = "\u00c6";
        v452[2] = v450;
        v908 = InternalUtil.invokeMethodHandle();
        v908 = InternalUtil.spreadOf();
        v766 = NewGlobalRef(v908);
        v908 = sub_46EF4360ED20(a1, 41951, v766);
        // label LABEL_206:
        v244 = env;
        v245 = NativeSupport.raw(a1, 3, Object.class, 0, v41);
        v245[0] = v104;
        v251 = Long.valueOf();
        v245[1] = v251;
        v252 = Long.valueOf();
        v245[2] = v252;
        v256 = InternalUtil.invokeSpread();
        v258 = env;
        if (NativeSupport.hasException()) {
            v259 = NativeSupport.raw(a1);
            // label LABEL_392:
            v460 = env;
            if (Pl.class == 0) {
                // goto LABEL_466;
            }
            if ((NativeSupport.raw(a1, v259, Pl.class)) == 0) {
                // goto LABEL_276;
            }
            // goto LABEL_394;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (v256 != 0) {
                Throw(v256);
            } else {
                v869 = env;
                if (NullPointerException.class == 0) {
                    v259 = NativeSupport.raw(a1);
                    // goto LABEL_392;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_291:
        v259 = NativeSupport.exceptionOccurred();
        // goto LABEL_392;
        // goto LABEL_391;
        // goto LABEL_390;
        v458 = NativeSupport.raw(a1);
        // label LABEL_671:
        if ((v458 instanceof Pl) == 0) {
            // goto LABEL_276;
        }
        // label LABEL_394:
        if (((int)(NativeSupport.raw(41953, v908))) != 0) {
            // goto LABEL_97;
        }
        v462 = Object.lookup();
        return;
        v464 = new Class[3];
        v464[0] = MethodHandles.Lookup.class;
        v464[1] = String.class;
        v464[2] = MethodType.class;
        v471 = MethodType.methodType();
        return;
        v912 = v462.findStatic();
        return;
        v477 = new Class[3];
        v477[0] = Object.class;
        v477[1] = Long.TYPE;
        v477[2] = Long.TYPE;
        v486 = MethodType.methodType();
        v488 = new Object[3];
        v488[0] = v462;
        v488[1] = "\u00c6";
        v488[2] = v486;
        v908 = InternalUtil.invokeMethodHandle();
        v908 = InternalUtil.spreadOf();
        v160 = NewGlobalRef(v908);
        // goto LABEL_136;
        // goto LABEL_88;
        // goto LABEL_93;
        // label LABEL_88:
        v103 = NativeSupport.exceptionOccurred();
        // label LABEL_89:
        v106 = env;
        if ((NativeSupport.raw(a1, v103, Pl.class)) == 0) {
            // goto LABEL_276;
        }
        // label LABEL_96:
        if (((int)(NativeSupport.raw(41948, v908))) != 0) {
            // label LABEL_97:
            v111 = new Object[3];
            v111[0] = v103;
            v117 = Long.valueOf();
            v111[1] = v117;
            v118 = Long.valueOf();
            v111[2] = v118;
            v122 = InternalUtil.invokeSpread();
            if (v122 != 0) {
                // label LABEL_107:
                v123 = env;
                // label LABEL_753:
                NativeSupport.raw(a1, v122);
                return;
            }
            // goto LABEL_463;
        }
        v127 = Object.lookup();
        return;
        v129 = new Class[3];
        v129[0] = MethodHandles.Lookup.class;
        v129[1] = String.class;
        v129[2] = MethodType.class;
        v136 = MethodType.methodType();
        return;
        v127.findStatic();
        return;
        v141 = new Class[3];
        v144 = env;
        NativeSupport.raw(a1, v141, 0, Object.class);
        v141[1] = Long.TYPE;
        v141[2] = Long.TYPE;
        v152 = MethodType.methodType();
        v154 = new Object[3];
        v154[0] = v127;
        v154[1] = "\u00c6";
        v154[2] = v152;
        v908 = InternalUtil.invokeMethodHandle();
        v908 = InternalUtil.spreadOf();
        v160 = NewGlobalRef(v908);
        // label LABEL_136:
        v908 = sub_46EF4360ED20(a1, 41948, v160);
        // goto LABEL_97;
        // label LABEL_93:
        v107 = NativeSupport.exceptionOccurred();
        // goto LABEL_94;
        // label LABEL_167:
        v103 = NativeSupport.raw(a1);
        // goto LABEL_89;
        // label LABEL_92:
        v107 = NativeSupport.raw(a1);
        // label LABEL_94:
        v109 = env;
        if (Pl.class == 0) {
            // goto LABEL_751;
        }
        if ((NativeSupport.raw(a1, v107, Pl.class)) == 0) {
            // goto LABEL_752;
        }
        // goto LABEL_96;
    }

    // native EA: 0x46ef3ae71f10  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void u(Object[] arg0) {
            byte v7;
            long v14;
            long v20;
            long v25;
            long v26;
            long v30;
            long v36;
            long v41;
            long v42;
            long v46;
            long v49;
            long v54;
            long v55;
            long v59;
            long v61;
            long v66;
            long v67;
            long v70;
            long v72;
            long v74;
            long v79;
            long v80;
            long v84;
            long v93;
            long v95;
            long v99;
            long v101;
            long v106;
            long v107;
            long v110;
            long v112;
            long v114;
            long v119;
            long v120;
            long v124;
            long v137;
            long v139;
            long v143;
            long v145;
            long v149;
            long v154;
            long v155;
            long v159;
            int v166;
            int v167;
            int v171;
            long v173;
            long v181;
            long v184;
            long v186;
            long v187;
            long v194;
            long v196;
            long v202;
            long v206;
            long v208;
            long v211;
            long v213;
            long v219;
            long v221;
            long v222;
            long v227;
            long v228;
            long v232;
            byte v234;
            long v241;
            long v247;
            long v249;
            long v256;
            long v261;
            long v269;
            long v271;
            long v277;
            long v279;
            long v284;
            long v285;
            long v288;
            long v290;
            long v292;
            long v299;
            long v303;
            long v312;
            long v314;
            long v318;
            long v320;
            long v325;
            long v326;
            long v329;
            long v331;
            long v333;
            long v340;
            long v345;
            long v353;
            long v355;
            long v359;
            long v361;
            long v366;
            long v367;
            long v370;
            long v372;
            long v374;
            long v381;
            long v385;
            long v394;
            long v396;
            long v400;
            long v402;
            long v407;
            long v408;
            long v411;
            long v413;
            long v415;
            long v422;
            long v426;
            long v435;
            long v437;
            long v441;
            long v443;
            long v448;
            long v449;
            long v453;
            long v459;
            long v461;
            long v462;
            long v469;
            long v471;
            long v475;
            long v479;
            long v481;
            long v484;
            long v486;
            long v492;
            long v494;
            long v495;
            long v500;
            long v501;
            long v505;
            long v507;
            long v509;
            long v516;
            long v520;
            long v526;
            long v529;
            long v531;
            long v537;
            long v539;
            long v544;
            long v545;
            long v549;
            long v551;
            long v553;
            long v560;
            long v567;
            long v568;
            long v572;
            long v577;
            long v580;
            long v582;
            long v588;
            long v590;
            long v594;
            long v599;
            long v600;
            long v604;
            int v606;
            byte v612;
            long v614;
            long v616;
            long v617;
            long v624;
            long v626;
            long v631;
            long v634;
            long v639;
            long v641;
            long v643;
            long v649;
            long v651;
            long v655;
            long v659;
            long v663;
            long v675;
            long v677;
            long v684;
            long v689;
            long v697;
            long v699;
            long v705;
            long v707;
            long v709;
            long v716;
            long v721;
            long v727;
            long v730;
            long v732;
            long v738;
            long v740;
            long v742;
            long v748;
            long v752;
            long v753;
            long v759;
            long v761;
            long v765;
            long v766;
            long v767;
            long v770;
            long v772;
            long v775;
            long v777;
            long v778;
            long v781;
            long v785;
            long v787;
            long v793;
            long v794;
            long v799;
            long v801;
            long v804;
            long v806;
            long v812;
            long v814;
            long v816;
            long v822;
            long v826;
            long v835;
            long v837;
            long v841;
            long v842;
            long v845;
            long v846;
            long v854;
            long v856;
            long v857;
            long v860;
            long v862;
            long v868;
            long v869;
            long v873;
            long v877;
            long v879;
            long v880;
            long v883;
            long v887;
            long v889;
            long v895;
            long v896;
            long v901;
            long v903;
            long v906;
            long v908;
            long v914;
            long v918;
            long v920;
            long v927;
            long v932;
            long v941;
            long v943;
            long v949;
            long v951;
            long v956;
            long v957;
            long v961;
            long v964;
            long v967;
            long v969;
            long v976;
            long v981;
            long v990;
            long v992;
            long v998;
            byte v1001;
            long v1002;
            long v1006;
            long v1008;
            long v1015;
            long v1020;
            long v1029;
            long v1031;
            long v1038;
            long v1043;
            long v1044;
            long v1048;
            long v1049;
            long v1052;
            long v1054;
            long v1060;
            long v1061;
            long v1065;
            long v1067;
            long v1074;
            long v1088;
            long v1090;
            long v1096;
            long v1100;
            long v1109;
            long v1110;
            Object[] v1111 = new Object[5];
            long v1112;
            long v1113;
            double v1114;
            long v1116;
            long v1119;
            int v1125;
            long v1132;
            long v1133;

        v1111 = arg0;
        if (arg0 == 0.0) {
            // goto LABEL_986;
        }
        if (arg0.length <= 0) {
            // goto LABEL_987;
        }
        v1111 = arg0[0];
        if (Long.class == 0) {
            // goto LABEL_989;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_626:
            // goto LABEL_987;
        }
        if (Long.class == 0) {
            // goto LABEL_989;
        }
        if (self.longValue == 0) {
            // goto LABEL_989;
        }
        if (v1111 == 0) {
            // goto LABEL_986;
        }
        v1111 = v1111.longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_989;
        }
        if (hW.class == 0) {
            // goto LABEL_989;
        }
        if (hW.a == 0) {
            // goto LABEL_989;
        }
        arg0 = COERCE_DOUBLE(hW.a);
        if (NativeSupport.hasException()) {
            // goto LABEL_989;
        }
        v14 = arg0 ^ v1111[0];
        v1110 = (int)(((int)(v14 >>> 32)) >>> 32);
        v1111 = 0x75228C053B4D;
        v1114 = v14;
        v1133 = v14 ^ 0x75228C053B4D;
        v1111 = v14 ^ 0x75228C053B4D;
        v1110 = 1086324736;
        if (Kq.class == 0) {
            // goto LABEL_989;
        }
        if (Kq.s == 0) {
            // goto LABEL_989;
        }
        v1110 = Kq.s(v1110);
        if (NativeSupport.hasException()) {
            // goto LABEL_989;
        }
        v1110 = 3.1711999854985635e-73;
        if (((int)(NativeSupport.raw(41985, v1109))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_989;
            }
            if (lookup == 0) {
                // goto LABEL_989;
            }
            v675 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            // goto LABEL_989;
            if (Class.class == 0) {
                // goto LABEL_989;
            }
            v677 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_989;
            }
            v677[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_989;
            }
            v677[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_989;
            }
            v677[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_989;
            }
            v684 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            // goto LABEL_989;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_989;
            }
            if (self.findStatic == 0) {
                // goto LABEL_989;
            }
            v1113 = COERCE_DOUBLE(v675.findStatic());
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            // goto LABEL_989;
            if (Class.class == 0) {
                // goto LABEL_989;
            }
            v689 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_989;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_989;
            }
            v689[0] = Long.TYPE;
            v689[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_989;
            }
            v697 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            if (Object.class == 0) {
                // goto LABEL_989;
            }
            v699 = new Object[3];
            v699[0] = v675;
            v699[1] = "\u00c6";
            v699[2] = v697;
            if (InternalUtil.class == 0) {
                // goto LABEL_989;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_989;
            }
            v1109 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_989;
            }
            v1109 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            v705 = NewGlobalRef(v1109);
            v1109 = sub_46EF4360ED20(a1, 41985, v705);
        }
        if (Object.class == 0) {
            // goto LABEL_989;
        }
        v20 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_989;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_989;
        }
        v25 = Long.valueOf();
        v20[0] = v25;
        if (NativeSupport.hasException()) {
            // goto LABEL_989;
        }
        v26 = Long.valueOf();
        v20[1] = v26;
        if (NativeSupport.hasException()) {
            // goto LABEL_989;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_989;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_989;
        }
        v30 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        if (NativeSupport.hasException()) {
            // goto LABEL_989;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_989;
        }
        if (SI.class == 0) {
            // goto LABEL_989;
        }
        v1111 = SI.class;
        if (eC.class == 0) {
            // goto LABEL_989;
        }
        if (eC.y == 0) {
            // goto LABEL_989;
        }
        v1111 = eC.y(v1114);
        if (NativeSupport.hasException()) {
            // goto LABEL_989;
        }
        if (((int)(NativeSupport.raw(41990, v1109))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_989;
            }
            if (lookup == 0) {
                // goto LABEL_989;
            }
            v707 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            // goto LABEL_989;
            if (Class.class == 0) {
                // goto LABEL_989;
            }
            v709 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_989;
            }
            v709[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_989;
            }
            v709[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_989;
            }
            v709[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_989;
            }
            v716 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            // goto LABEL_989;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_989;
            }
            if (self.findStatic == 0) {
                // goto LABEL_989;
            }
            v1113 = COERCE_DOUBLE(v707.findStatic());
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            // goto LABEL_989;
            if (Class.class == 0) {
                // goto LABEL_989;
            }
            v721 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_989;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_989;
            }
            v727 = GetStaticObjectField(Long.class);
            v721[0] = v727;
            v721[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_989;
            }
            v730 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            if (Object.class == 0) {
                // goto LABEL_989;
            }
            v732 = new Object[3];
            v732[0] = v707;
            v732[1] = "\u00db";
            v732[2] = v730;
            if (InternalUtil.class == 0) {
                // goto LABEL_989;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_989;
            }
            v1109 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_989;
            }
            v1109 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            v738 = NewGlobalRef(v1109);
            v1109 = sub_46EF4360ED20(a1, 41990, v738);
        }
        if (Object.class == 0) {
            // goto LABEL_989;
        }
        v36 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_989;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_989;
        }
        v41 = Long.valueOf();
        v36[0] = v41;
        if (NativeSupport.hasException()) {
            // goto LABEL_989;
        }
        v42 = Long.valueOf();
        v36[1] = v42;
        if (NativeSupport.hasException()) {
            // goto LABEL_989;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_989;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_989;
        }
        v46 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_989;
        }
        v1111 = v46;
        if (NativeSupport.hasException()) {
            // goto LABEL_989;
        }
        if (eC.class == 0) {
            // goto LABEL_989;
        }
        if (self.D == 0) {
            // goto LABEL_989;
        }
        if (v1111 == 0) {
            // goto LABEL_986;
        }
        v1111 = v1111.D(4.123019107154809e-73);
        if (NativeSupport.hasException()) {
            // goto LABEL_989;
        }
        if (((int)(NativeSupport.raw(41991, v1109))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_989;
            }
            if (lookup == 0) {
                // goto LABEL_989;
            }
            v740 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            // goto LABEL_989;
            if (Class.class == 0) {
                // goto LABEL_989;
            }
            v742 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_989;
            }
            v742[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_989;
            }
            v742[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_989;
            }
            v742[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_989;
            }
            v748 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            // goto LABEL_989;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_989;
            }
            if (self.findStatic == 0) {
                // goto LABEL_989;
            }
            v1116 = v740.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            // goto LABEL_989;
            if (Class.class == 0) {
                // goto LABEL_989;
            }
            v752 = new Class[2];
            v753 = COERCE_DOUBLE(Long.class);
            if (v753 == 0.0) {
                // goto LABEL_989;
            }
            if (TYPE == 0) {
                // goto LABEL_989;
            }
            v752[0] = Object.TYPE;
            v752[1] = Object.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_989;
            }
            v759 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            if (Object.class == 0) {
                // goto LABEL_989;
            }
            v761 = new Object[3];
            v761[0] = v740;
            v761[1] = "\u00db";
            v761[2] = v759;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_989;
            }
            v1109 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_989;
            }
            v1109 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            v765 = NewGlobalRef(v1109);
            v1109 = sub_46EF4360ED20(a1, 41991, v765);
        }
        if (Object.class == 0) {
            // goto LABEL_989;
        }
        v49 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_989;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_989;
        }
        v54 = Long.valueOf();
        v49[0] = v54;
        if (NativeSupport.hasException()) {
            // goto LABEL_989;
        }
        v55 = Long.valueOf();
        v49[1] = v55;
        if (NativeSupport.hasException()) {
            // goto LABEL_989;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_989;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_989;
        }
        v59 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_989;
        }
        v1111 = v59;
        if (NativeSupport.hasException()) {
            // goto LABEL_989;
        }
        if (((int)(NativeSupport.raw(41992, v1109))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_989;
            }
            if (lookup == 0) {
                // goto LABEL_989;
            }
            v814 = COERCE_DOUBLE(Object.lookup());
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            // goto LABEL_989;
            if (Class.class == 0) {
                // goto LABEL_989;
            }
            v816 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_989;
            }
            v816[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_989;
            }
            v816[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_989;
            }
            v816[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_989;
            }
            v822 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            // goto LABEL_989;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_989;
            }
            if (self.findStatic == 0) {
                // goto LABEL_989;
            }
            MethodType.methodType = COERCE_DOUBLE(v814.findStatic());
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            // goto LABEL_989;
            if (Class.class == 0) {
                // goto LABEL_989;
            }
            v826 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_989;
            }
            v826[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_989;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_989;
            }
            v826[1] = Long.TYPE;
            v826[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_989;
            }
            v835 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            if (Object.class == 0) {
                // goto LABEL_989;
            }
            v837 = new Object[3];
            v837[0] = COERCE_DOUBLE(v814);
            v837[1] = "r";
            v837[2] = v835;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_989;
            }
            v1109 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_989;
            }
            v1109 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            v841 = NewGlobalRef(v1109);
            v1109 = sub_46EF4360ED20(a1, 41992, v841);
        }
        if (Object.class == 0) {
            // goto LABEL_989;
        }
        v61 = new Object[3];
        v61[0] = v1111;
        if (Long.class == 0) {
            // goto LABEL_989;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_989;
        }
        v66 = Long.valueOf();
        v61[1] = v66;
        if (NativeSupport.hasException()) {
            // goto LABEL_989;
        }
        v67 = Long.valueOf();
        v61[2] = v67;
        if (NativeSupport.hasException()) {
            // goto LABEL_989;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_989;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_989;
        }
        v70 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_989;
        }
        v1111 = v70;
        if (NativeSupport.hasException()) {
            // goto LABEL_989;
        }
        if (((int)(NativeSupport.raw(41993, v1109))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_989;
            }
            if (lookup == 0) {
                // goto LABEL_989;
            }
            v72 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            // goto LABEL_989;
            if (Class.class == 0) {
                // goto LABEL_989;
            }
            v74 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_989;
            }
            v74[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_989;
            }
            v74[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_989;
            }
            v74[2] = MethodType.class;
            v79 = COERCE_DOUBLE(MethodType.methodType);
            if (v79 == 0.0) {
                // goto LABEL_989;
            }
            v80 = MethodType.class.method();
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            // goto LABEL_989;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_989;
            }
            if (self.findStatic == 0) {
                // goto LABEL_989;
            }
            v1116 = v72.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            // goto LABEL_989;
            if (Class.class == 0) {
                // goto LABEL_989;
            }
            v84 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_989;
            }
            v84[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_989;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_989;
            }
            v84[1] = Long.TYPE;
            v84[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_989;
            }
            v93 = MethodType.class.method();
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            if (Object.class == 0) {
                // goto LABEL_989;
            }
            v95 = new Object[3];
            v95[0] = v72;
            v95[1] = "r";
            v95[2] = v93;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_989;
            }
            v1109 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_989;
            }
            v1109 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            v99 = NewGlobalRef(v1109);
            v1109 = sub_46EF4360ED20(a1, 41993, v99);
        }
        if (Object.class == 0) {
            // goto LABEL_989;
        }
        v101 = new Object[3];
        v101[0] = v1111;
        if (Long.class == 0) {
            // goto LABEL_989;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_989;
        }
        v106 = Long.valueOf();
        v101[1] = v106;
        if (NativeSupport.hasException()) {
            // goto LABEL_989;
        }
        v107 = Long.valueOf();
        v101[2] = v107;
        if (NativeSupport.hasException()) {
            // goto LABEL_989;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_989;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_989;
        }
        v110 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_989;
        }
        v1111 = v110;
        if (NativeSupport.hasException()) {
            // goto LABEL_989;
        }
        if (((int)(NativeSupport.raw(41995, v1109))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_989;
            }
            if (lookup == 0) {
                // goto LABEL_989;
            }
            v112 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            // goto LABEL_989;
            if (Class.class == 0) {
                // goto LABEL_989;
            }
            v114 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_989;
            }
            v114[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_989;
            }
            v114[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_989;
            }
            v114[2] = MethodType.class;
            v119 = COERCE_DOUBLE(MethodType.methodType);
            if (v119 == 0.0) {
                // goto LABEL_989;
            }
            v120 = MethodType.class.method();
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            // goto LABEL_989;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_989;
            }
            if (self.findStatic == 0) {
                // goto LABEL_989;
            }
            v1116 = v112.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            // goto LABEL_989;
            if (Class.class == 0) {
                // goto LABEL_989;
            }
            v124 = new Class[4];
            if (Object.class == 0) {
                // goto LABEL_989;
            }
            v124[0] = Object.class;
            if (Double.class == 0) {
                // goto LABEL_989;
            }
            if (Double.TYPE == 0) {
                // goto LABEL_989;
            }
            v124[1] = Double.TYPE;
            if (Long.class == 0) {
                // goto LABEL_989;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_989;
            }
            v124[2] = Long.TYPE;
            v124[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_989;
            }
            v137 = MethodType.class.method();
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            if (Object.class == 0) {
                // goto LABEL_989;
            }
            v139 = new Object[3];
            v139[0] = v112;
            v139[1] = "r";
            v139[2] = v137;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_989;
            }
            v1109 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_989;
            }
            v1109 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            v143 = NewGlobalRef(v1109);
            v1109 = sub_46EF4360ED20(a1, 41995, v143);
        }
        if (Object.class == 0) {
            // goto LABEL_989;
        }
        v145 = new Object[4];
        v145[0] = v1111;
        if (Double.class == 0) {
            // goto LABEL_989;
        }
        if (Double.valueOf == 0) {
            // goto LABEL_989;
        }
        v149 = Double.valueOf();
        v145[1] = v149;
        if (NativeSupport.hasException()) {
            // goto LABEL_989;
        }
        if (Long.class == 0) {
            // goto LABEL_989;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_989;
        }
        v154 = Long.valueOf();
        v145[2] = v154;
        if (NativeSupport.hasException()) {
            // goto LABEL_989;
        }
        v155 = Long.valueOf();
        v145[3] = v155;
        if (NativeSupport.hasException()) {
            // goto LABEL_989;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_989;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_989;
        }
        v159 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_989;
        }
        v1111 = v159;
        if (NativeSupport.hasException()) {
            // goto LABEL_989;
        }
        if (eC.class == 0) {
            // goto LABEL_989;
        }
        if (self.T == 0) {
            // goto LABEL_989;
        }
        if (v1111 == 0) {
            // goto LABEL_986;
        }
        v1111 = v1111.T(3.973753721422134e-73);
        if (NativeSupport.hasException()) {
            // goto LABEL_989;
        }
        if (self.j == 0) {
            // goto LABEL_989;
        }
        if (v1111 == 0) {
            // goto LABEL_986;
        }
        v1111 = v1111.j();
        if (NativeSupport.hasException()) {
            // goto LABEL_989;
        }
        if (List.class == 0) {
            // goto LABEL_989;
        }
        if (self.iterator == 0) {
            // goto LABEL_989;
        }
        if (v1111 == 0) {
            // label LABEL_986:
            // label LABEL_987:
            // goto LABEL_989;
        }
        v1111 = v1111.iterator();
        if (NativeSupport.hasException()) {
            // goto LABEL_989;
        }
        if (Iterator.class == 0) {
            // goto LABEL_989;
        }
        v1125 = -(v1114 != 1);
        if (v1114 > 0) {
            v166 = -(v1114 != 1);
        }
        v167 = -(v1114 != 0xBDE9FE8A691F73EA);
        if (v1114 >= 0xBDE9FE8A691F73EB) {
        }
        v1132 = v1114 ^ 0x2981BBCBEA505368;
        // label LABEL_159:
        v173 = v1114;
        if (v1111 == 0.0) {
            // goto LABEL_986;
        }
        v1110 = (int)(v1111.hasNext());
        if (NativeSupport.hasException()) {
            // goto LABEL_989;
        }
        if (((int)v1110) == 0) {
            // goto LABEL_989;
        }
        if (self.next == 0) {
            // goto LABEL_989;
        }
        if (v173 == 0.0) {
            // goto LABEL_986;
        }
        v173 = COERCE_DOUBLE(v173.next());
        if (NativeSupport.hasException()) {
            // goto LABEL_989;
        }
        if (SI.class == 0) {
            // goto LABEL_989;
        }
        if ((v173 instanceof SI) == 0) {
            // goto LABEL_626;
        }
        while (1) {
            if (v1114 <= 0) {
                // goto LABEL_223;
            }
            v1111 = v30;
            if (v30 != 0.0) {
                // goto LABEL_223;
            }
            if (self == 0.0) {
                v181 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_824;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_795;
                }
            }
            if (hW.class == 0) {
                // goto LABEL_794;
            }
            if (self.n == 0) {
                // goto LABEL_794;
            }
            self = COERCE_DOUBLE(self.n);
            if (NativeSupport.hasException()) {
                // goto LABEL_795;
            }
            if (((int)(NativeSupport.raw(41998, v1109))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_795;
                }
                if (lookup == 0) {
                    // goto LABEL_795;
                }
                v184 = Object.lookup();
                // goto LABEL_795;
                v186 = env;
                if (Class.class == 0) {
                    // goto LABEL_788;
                }
                v187 = NativeSupport.raw(a1, 3, Class.class, 0);
                v186 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_788;
                }
                NativeSupport.raw(a1, v187, 0, MethodHandles.Lookup.class);
                v186 = env;
                if (String.class == 0) {
                    // goto LABEL_788;
                }
                NativeSupport.raw(a1, v187, 1, String.class);
                v186 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_788;
                }
                NativeSupport.raw(a1, v187, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_795;
                }
                v194 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_795;
                }
                // goto LABEL_795;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_795;
                }
                v196 = env;
                if (self.findStatic != 0) {
                    v1074 = NativeSupport.raw(a1, "c");
                    v1112 = v184.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_795;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_795;
                    }
                    v186 = env;
                    if (Class.class == 0) {
                        // goto LABEL_788;
                    }
                    v202 = NativeSupport.raw(a1, 3, Class.class, 0, v1074, v194, MethodHandles.Lookup.class);
                    v202[0] = Object.class;
                    if (Long.class != 0) {
                        v206 = env;
                        if (Long.TYPE != 0) {
                            v208 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v202[1] = v208;
                            v202[2] = Long.TYPE;
                            if (MethodType.class == 0) {
                                // goto LABEL_795;
                            }
                            v211 = MethodType.methodType();
                            v186 = env;
                            v213 = NativeSupport.raw(a1, 3, Object.class, 0, v202);
                            v213[0] = v184;
                            v213[1] = "r";
                            v213[2] = v211;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_795;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_795;
                            }
                            v1109 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_795;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_795;
                            }
                            v1109 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_795;
                            }
                            v219 = NewGlobalRef(v1109);
                            v1109 = sub_46EF4360ED20(a1, 41998, v219);
                            // goto LABEL_204;
                            // label LABEL_788:
                            v845 = NativeSupport.raw(a1);
                        } else {
                            v845 = NativeSupport.raw(a1);
                        }
                    } else {
                        // label LABEL_795:
                        v845 = NativeSupport.exceptionOccurred();
                    }
                } else {
                    v845 = NativeSupport.raw(a1);
                }
                v772 = env;
                if (Pl.class == 0) {
                    // goto LABEL_856;
                }
                if ((NativeSupport.raw(a1, v845, Pl.class)) == 0) {
                    if ((v845 instanceof Pl) == 0) {
                        // goto LABEL_1018;
                    }
                    // label LABEL_1016:
                    // goto LABEL_945;
                }
                // goto LABEL_827;
            }
            // label LABEL_204:
            v221 = env;
            if (Object.class == 0) {
                v846 = NativeSupport.raw(a1);
                // goto LABEL_825;
            }
            v222 = NativeSupport.raw(a1, 3, Object.class, 0);
            v222[0] = v845;
            if (Long.class == 0) {
                // goto LABEL_794;
            }
            if (Long.class == 0) {
                // goto LABEL_794;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_794;
            }
            v227 = Long.valueOf();
            v222[1] = v227;
            if (NativeSupport.hasException()) {
                // goto LABEL_795;
            }
            v228 = Long.valueOf();
            v222[2] = v228;
            if (NativeSupport.hasException()) {
                // goto LABEL_795;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_794;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_794;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_794;
            }
            v232 = COERCE_DOUBLE(InternalUtil.invokeSpread());
            if (NativeSupport.hasException()) {
                // goto LABEL_795;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_795;
            }
            if (Boolean.class == 0) {
                // goto LABEL_794;
            }
            v234 = v232 instanceof Boolean;
            if (v234 == 0) {
                // goto LABEL_792;
            }
            if (Boolean.class == 0) {
                // goto LABEL_794;
            }
            if (self.booleanValue == 0) {
                // goto LABEL_794;
            }
            if (v232 == 0.0) {
                // label LABEL_792:
                v181 = env;
                if (NullPointerException.class != 0) {
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // label LABEL_794:
                    v846 = NativeSupport.exceptionOccurred();
                } else {
                    // label LABEL_824:
                    v846 = NativeSupport.raw(a1);
                }
                // label LABEL_825:
                v772 = env;
                if (Pl.class == 0) {
                    // goto LABEL_856;
                }
                if ((NativeSupport.raw(a1, v846, Pl.class)) == 0) {
                    v1001 = v846 instanceof Pl;
                    // label LABEL_1015:
                    if (v1001 == 0) {
                        // goto LABEL_1018;
                    }
                    // goto LABEL_1016;
                }
                // label LABEL_827:
                if (((int)(NativeSupport.raw(42003, v1109))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_1011;
                    }
                    if (lookup == 0) {
                        // goto LABEL_1011;
                    }
                    v877 = Object.lookup();
                    // goto LABEL_1011;
                    v879 = env;
                    if (Class.class == 0) {
                        // goto LABEL_1008;
                    }
                    v880 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v879 = env;
                    // label LABEL_1008:
                    v1002 = NativeSupport.raw(a1);
                    // goto LABEL_1013;
                    NativeSupport.raw(a1, v880, 2, v883);
                    if (methodType == 0) {
                        // goto LABEL_1011;
                    }
                    v887 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_1011;
                    }
                    // goto LABEL_1011;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_1011;
                    }
                    v889 = env;
                    if (self.findStatic == 0) {
                        v1002 = NativeSupport.raw(a1);
                        // label LABEL_1013:
                        v770 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_1017;
                        }
                        v1001 = NativeSupport.raw(a1, v1002, Pl.class);
                        // goto LABEL_1015;
                    }
                    v1100 = NativeSupport.raw(a1, "c");
                    v877.findStatic();
                    if (NativeSupport.hasException()) {
                        // label LABEL_1011:
                        v1002 = NativeSupport.exceptionOccurred();
                        // goto LABEL_1013;
                    }
                    if (Pl.class == 0) {
                        // label LABEL_858:
                        NativeSupport.exceptionOccurred();
                        // goto LABEL_859;
                    }
                    v895 = env;
                    if (Class.class == 0) {
                        // goto LABEL_857;
                    }
                    v896 = NativeSupport.raw(a1, 3, Class.class, 0, v1100, v887, MethodHandles.Lookup.class);
                    v895 = env;
                    if (Object.class == 0) {
                        // goto LABEL_857;
                    }
                    NativeSupport.raw(a1, v896, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_855;
                    }
                    v901 = env;
                    if (Long.TYPE == 0) {
                        v914 = NativeSupport.raw(a1);
                        // goto LABEL_943;
                    }
                    v903 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v896[1] = v903;
                    v896[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_855;
                    }
                    v906 = Object.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_855;
                    }
                    v895 = env;
                    if (Object.class == 0) {
                        // label LABEL_857:
                        v914 = NativeSupport.raw(a1);
                        // goto LABEL_943;
                    }
                    v908 = NativeSupport.raw(a1, 3, Object.class, 0, v896);
                    v908[0] = v877;
                    v908[1] = "\u00c6";
                    v908[2] = v906;
                    // label LABEL_855:
                    v914 = NativeSupport.exceptionOccurred();
                    // label LABEL_943:
                    if ((v914 instanceof Pl) == 0) {
                        // goto LABEL_992;
                    }
                    // label LABEL_945:
                    if (((int)(NativeSupport.raw(42005, v1109))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_989;
                        }
                        if (lookup == 0) {
                            // goto LABEL_989;
                        }
                        v1006 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_989;
                        }
                        // goto LABEL_989;
                        if (Class.class == 0) {
                            // goto LABEL_989;
                        }
                        v1008 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_989;
                        }
                        v1008[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_989;
                        }
                        v1008[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_989;
                        }
                        v1008[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_989;
                        }
                        v1015 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_989;
                        }
                        // goto LABEL_989;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_989;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_989;
                        }
                        v1006.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_989;
                        }
                        // goto LABEL_989;
                        if (Class.class == 0) {
                            // goto LABEL_989;
                        }
                        v1020 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_989;
                        }
                        v1020[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_989;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_989;
                        }
                        v1020[1] = Long.TYPE;
                        v1020[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_989;
                        }
                        v1029 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_989;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_989;
                        }
                        v1031 = new Object[3];
                        v1031[0] = v1006;
                        v1031[1] = "\u00c6";
                        v1031[2] = v1029;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_989;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_989;
                        }
                        v1109 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_989;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_989;
                        }
                        v1109 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_989;
                        }
                        v998 = NewGlobalRef(v1109);
                        // label LABEL_974:
                        v1109 = sub_46EF4360ED20(a1, 42005, v998);
                    }
                    // label LABEL_975:
                    if (Object.class == 0) {
                        // goto LABEL_989;
                    }
                    v1038 = new Object[3];
                    v1038[0] = v914;
                    if (Long.class == 0) {
                        // goto LABEL_989;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_989;
                    }
                    v1043 = Long.valueOf();
                    v1038[1] = v1043;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_989;
                    }
                    v1044 = Long.valueOf();
                    v1038[2] = v1044;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_989;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_989;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_989;
                    }
                    v1048 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                    if (NativeSupport.hasException()) {
                        // goto LABEL_989;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_989;
                    }
                    if (v1048 == 0.0) {
                        // goto LABEL_986;
                    }
                    // goto LABEL_985;
                    v1052 = NewGlobalRef(v1109);
                    v1109 = sub_46EF4360ED20(a1, 42003, v1052);
                }
                v879 = env;
                v1054 = NativeSupport.raw(a1, 3, Object.class, 0);
                v1054[0] = v1048;
                v1060 = Long.valueOf();
                v1054[1] = v1060;
                v1061 = Long.valueOf();
                v1054[2] = v1061;
                v1065 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                if (v1065 == 0.0) {
                    v1067 = env;
                    if (NullPointerException.class == 0) {
                        v1002 = NativeSupport.raw(a1);
                        // goto LABEL_1013;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                } else {
                    Throw();
                }
                // goto LABEL_1011;
                // goto LABEL_1008;
            }
            v1110 = (int)(v1065.booleanValue());
            if (NativeSupport.hasException()) {
                // goto LABEL_795;
            }
            if (((int)v1110) == 0) {
                // goto LABEL_238;
            }
            // label LABEL_223:
            v1111 = v1133;
            if (Object.class == 0) {
                // goto LABEL_803;
            }
            v1111 = new Object[(int)2];
            if (v1111 == 0) {
                // goto LABEL_803;
            }
            if (Long.class == 0) {
                // goto LABEL_803;
            }
            if (Long.class == 0) {
                // goto LABEL_803;
            }
            v241 = env;
            if (Long.valueOf == 0) {
                v854 = NativeSupport.raw(a1);
                // goto LABEL_861;
            }
            v1111 = NativeSupport.raw(a1, Long.class, Long.valueOf, stack+3);
            if (NativeSupport.hasException()) {
                // goto LABEL_803;
            }
            v1111[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_803;
            }
            if (v1111 == 0) {
                break;
            }
            COERCE_DOUBLE(v173)[0] = /*value unresolved*/ null;
            if (NativeSupport.hasException()) {
                // goto LABEL_803;
            }
            if (hW.class == 0) {
                // goto LABEL_803;
            }
            if (self.I == 0) {
                // goto LABEL_803;
            }
            if (self == 0.0) {
                break;
            }
            v1110 = self.I(v173);
            if (NativeSupport.hasException()) {
                // goto LABEL_803;
            }
            if (((int)v1110) == 0) {
                if (v30 == 0.0) {
                    v606 = 0 + 1;
                    if ((0 + 1) < 0x100) {
                        // label LABEL_619:
                        // goto LABEL_622;
                    }
                    // label LABEL_621:
                    // label LABEL_622:
                    // goto LABEL_159;
                    // goto LABEL_989;
                }
            }
            // label LABEL_238:
            v173 = 3.973753721422134e-73;
            if (((int)(NativeSupport.raw(42010, v1109))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_989;
                }
                if (lookup == 0) {
                    // goto LABEL_989;
                }
                v247 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_989;
                }
                // goto LABEL_989;
                if (Class.class == 0) {
                    // goto LABEL_989;
                }
                v249 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_989;
                }
                v249[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_989;
                }
                v249[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_989;
                }
                v249[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_989;
                }
                v256 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_989;
                }
                // goto LABEL_989;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_989;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_989;
                }
                v1112 = v247.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_989;
                }
                // goto LABEL_989;
                if (Class.class == 0) {
                    // goto LABEL_989;
                }
                v261 = new Class[2];
                if (Long.class == 0) {
                    // goto LABEL_989;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_989;
                }
                v261[0] = Long.TYPE;
                v261[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_989;
                }
                v269 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_989;
                }
                if (Object.class == 0) {
                    // goto LABEL_989;
                }
                v271 = new Object[3];
                v271[0] = v247;
                v271[1] = "\u00db";
                v271[2] = v269;
                if (InternalUtil.class == 0) {
                    // goto LABEL_989;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_989;
                }
                v1109 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_989;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_989;
                }
                v1109 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_989;
                }
                v277 = NewGlobalRef(v1109);
                v1109 = sub_46EF4360ED20(a1, 42010, v277);
            }
            if (Object.class == 0) {
                // goto LABEL_989;
            }
            v279 = new Object[2];
            if (Long.class == 0) {
                // goto LABEL_989;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_989;
            }
            v284 = Long.valueOf();
            v279[0] = v284;
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            v285 = Long.valueOf();
            v279[1] = v285;
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_989;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_989;
            }
            v288 = COERCE_DOUBLE(InternalUtil.invokeSpread());
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            if (((int)(NativeSupport.raw(42013, v1109))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_989;
                }
                if (lookup == 0) {
                    // goto LABEL_989;
                }
                v290 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_989;
                }
                // goto LABEL_989;
                if (Class.class == 0) {
                    // goto LABEL_989;
                }
                v292 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_989;
                }
                v292[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_989;
                }
                v292[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_989;
                }
                v292[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_989;
                }
                v299 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_989;
                }
                // goto LABEL_989;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_989;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_989;
                }
                v1119 = v290.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_989;
                }
                // goto LABEL_989;
                if (Class.class == 0) {
                    // goto LABEL_989;
                }
                v303 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_989;
                }
                v303[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_989;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_989;
                }
                v303[1] = Long.TYPE;
                v303[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_989;
                }
                v312 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_989;
                }
                if (Object.class == 0) {
                    // goto LABEL_989;
                }
                v314 = new Object[3];
                v314[0] = v290;
                v314[1] = "r";
                v314[2] = v312;
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_989;
                }
                v1109 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_989;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_989;
                }
                v1109 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_989;
                }
                v318 = NewGlobalRef(v1109);
                v1109 = sub_46EF4360ED20(a1, 42013, v318);
            }
            if (Object.class == 0) {
                // goto LABEL_989;
            }
            v320 = new Object[3];
            v320[0] = v288;
            if (Long.class == 0) {
                // goto LABEL_989;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_989;
            }
            v325 = Long.valueOf();
            v320[1] = v325;
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            v326 = Long.valueOf();
            v320[2] = v326;
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_989;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_989;
            }
            v329 = COERCE_DOUBLE(InternalUtil.invokeSpread());
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            if (((int)(NativeSupport.raw(42015, v1109))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_989;
                }
                if (lookup == 0) {
                    // goto LABEL_989;
                }
                v331 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_989;
                }
                // goto LABEL_989;
                if (Class.class == 0) {
                    // goto LABEL_989;
                }
                v333 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_989;
                }
                v333[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_989;
                }
                v333[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_989;
                }
                v333[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_989;
                }
                v340 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_989;
                }
                // goto LABEL_989;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_989;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_989;
                }
                v1119 = v331.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_989;
                }
                // goto LABEL_989;
                if (Class.class == 0) {
                    // goto LABEL_989;
                }
                v345 = new Class[2];
                if (Long.class == 0) {
                    // goto LABEL_989;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_989;
                }
                v345[0] = Long.TYPE;
                v345[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_989;
                }
                v353 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_989;
                }
                if (Object.class == 0) {
                    // goto LABEL_989;
                }
                v355 = new Object[3];
                v355[0] = v331;
                v355[1] = "\u00db";
                v355[2] = v353;
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_989;
                }
                v1109 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_989;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_989;
                }
                v1109 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_989;
                }
                v359 = NewGlobalRef(v1109);
                v1109 = sub_46EF4360ED20(a1, 42015, v359);
            }
            if (Object.class == 0) {
                // goto LABEL_989;
            }
            v361 = new Object[2];
            if (Long.class == 0) {
                // goto LABEL_989;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_989;
            }
            v366 = Long.valueOf();
            v361[0] = v366;
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            v367 = Long.valueOf();
            v361[1] = v367;
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_989;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_989;
            }
            v370 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            v1111 = v370;
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            if (((int)(NativeSupport.raw(42017, v1109))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_989;
                }
                if (lookup == 0) {
                    // goto LABEL_989;
                }
                v372 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_989;
                }
                // goto LABEL_989;
                if (Class.class == 0) {
                    // goto LABEL_989;
                }
                v374 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_989;
                }
                v374[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_989;
                }
                v374[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_989;
                }
                v374[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_989;
                }
                v381 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_989;
                }
                // goto LABEL_989;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_989;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_989;
                }
                v1119 = v372.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_989;
                }
                // goto LABEL_989;
                if (Class.class == 0) {
                    // goto LABEL_989;
                }
                v385 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_989;
                }
                v385[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_989;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_989;
                }
                v385[1] = Long.TYPE;
                v385[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_989;
                }
                v394 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_989;
                }
                if (Object.class == 0) {
                    // goto LABEL_989;
                }
                v396 = new Object[3];
                v396[0] = v372;
                v396[1] = "r";
                v396[2] = v394;
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_989;
                }
                v1109 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_989;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_989;
                }
                v1109 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_989;
                }
                v400 = NewGlobalRef(v1109);
                v1109 = sub_46EF4360ED20(a1, 42017, v400);
            }
            if (Object.class == 0) {
                // goto LABEL_989;
            }
            v402 = new Object[3];
            v402[0] = v1111;
            if (Long.class == 0) {
                // goto LABEL_989;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_989;
            }
            v407 = Long.valueOf();
            v402[1] = v407;
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            v408 = Long.valueOf();
            v402[2] = v408;
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_989;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_989;
            }
            v411 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            v1111 = v411;
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            if (((int)(NativeSupport.raw(42019, v1109))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_989;
                }
                if (lookup == 0) {
                    // goto LABEL_989;
                }
                v413 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_989;
                }
                // goto LABEL_989;
                if (Class.class == 0) {
                    // goto LABEL_989;
                }
                v415 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_989;
                }
                v415[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_989;
                }
                v415[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_989;
                }
                v415[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_989;
                }
                v422 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_989;
                }
                // goto LABEL_989;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_989;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_989;
                }
                v1119 = v413.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_989;
                }
                // goto LABEL_989;
                if (Class.class == 0) {
                    // goto LABEL_989;
                }
                v426 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_989;
                }
                v426[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_989;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_989;
                }
                v426[1] = Long.TYPE;
                v426[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_989;
                }
                v435 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_989;
                }
                if (Object.class == 0) {
                    // goto LABEL_989;
                }
                v437 = new Object[3];
                v437[0] = v413;
                v437[1] = "r";
                v437[2] = v435;
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_989;
                }
                v1109 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_989;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_989;
                }
                v1109 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_989;
                }
                v441 = NewGlobalRef(v1109);
                v1109 = sub_46EF4360ED20(a1, 42019, v441);
            }
            if (Object.class == 0) {
                // goto LABEL_989;
            }
            v443 = new Object[3];
            v443[0] = v1111;
            if (Long.class == 0) {
                // goto LABEL_989;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_989;
            }
            v448 = Long.valueOf();
            v443[1] = v448;
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            v449 = Long.valueOf();
            v443[2] = v449;
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_989;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_989;
            }
            v453 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            v1111 = v453;
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            if (Kq.class == 0) {
                // goto LABEL_989;
            }
            if (Kq.n == 0) {
                // goto LABEL_989;
            }
            v1110 = Kq.n(v329);
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            if ((v1114 > 0) && (v30 == 0.0)) {
                v1110 = 3.973753721422134e-73;
                if (((int)(NativeSupport.raw(42021, v1109))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_707;
                    }
                    if (lookup == 0) {
                        // goto LABEL_707;
                    }
                    v459 = Object.lookup();
                    // goto LABEL_707;
                    v461 = env;
                    if (Class.class == 0) {
                        // goto LABEL_712;
                    }
                    v462 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v461 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_712;
                    }
                    NativeSupport.raw(a1, v462, 0, MethodHandles.Lookup.class);
                    v461 = env;
                    if (String.class == 0) {
                        // goto LABEL_712;
                    }
                    NativeSupport.raw(a1, v462, 1, String.class);
                    v461 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_712;
                    }
                    NativeSupport.raw(a1, v462, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_707;
                    }
                    v469 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_707;
                    }
                    // goto LABEL_707;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_707;
                    }
                    v471 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_780;
                    }
                    v1088 = NativeSupport.raw(a1, "c");
                    v1112 = v459.findStatic();
                    // goto LABEL_707;
                    v461 = env;
                    if (Class.class == 0) {
                        // goto LABEL_712;
                    }
                    v475 = NativeSupport.raw(a1, 2, Class.class, 0, v1088, v469, MethodHandles.Lookup.class);
                    if (Long.class == 0) {
                        // goto LABEL_707;
                    }
                    v479 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_779;
                    }
                    v481 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v475[0] = v481;
                    v475[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_707;
                    }
                    v484 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_707;
                    }
                    v461 = env;
                    if (Object.class == 0) {
                        // goto LABEL_712;
                    }
                    v486 = NativeSupport.raw(a1, 3, Object.class, 0, v475);
                    v486[0] = v459;
                    v486[1] = "\u00db";
                    v486[2] = v484;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_707;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_707;
                    }
                    v1109 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_707;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_707;
                    }
                    v1109 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_707;
                    }
                    v492 = NewGlobalRef(v1109);
                    v1109 = sub_46EF4360ED20(a1, 42021, v492);
                }
                v494 = env;
                if (Object.class == 0) {
                    // goto LABEL_781;
                }
                v495 = NativeSupport.raw(a1, 2, Object.class, 0);
                if (Long.class == 0) {
                    // goto LABEL_773;
                }
                if (Long.class == 0) {
                    // goto LABEL_773;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_773;
                }
                v500 = Long.valueOf();
                v495[0] = v500;
                if (NativeSupport.hasException()) {
                    // goto LABEL_707;
                }
                v501 = Long.valueOf();
                v495[1] = v501;
                if (NativeSupport.hasException()) {
                    // goto LABEL_707;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_773;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_773;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_773;
                }
                v505 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                if (NativeSupport.hasException()) {
                    // goto LABEL_707;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_707;
                }
                if (((int)(NativeSupport.raw(42023, v1109))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_707;
                    }
                    if (lookup == 0) {
                        // goto LABEL_707;
                    }
                    v507 = Object.lookup();
                    // goto LABEL_707;
                    v461 = env;
                    if (Class.class == 0) {
                        // goto LABEL_712;
                    }
                    v509 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v461 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_712;
                    }
                    NativeSupport.raw(a1, v509, 0, MethodHandles.Lookup.class);
                    v461 = env;
                    if (String.class == 0) {
                        // goto LABEL_712;
                    }
                    NativeSupport.raw(a1, v509, 1, String.class);
                    v461 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_712;
                    }
                    NativeSupport.raw(a1, v509, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_707;
                    }
                    v516 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_707;
                    }
                    // goto LABEL_707;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_707;
                    }
                    v471 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_780;
                    }
                    v1090 = NativeSupport.raw(a1, "c");
                    v1112 = v507.findStatic();
                    // goto LABEL_707;
                    v461 = env;
                    if (Class.class == 0) {
                        // goto LABEL_712;
                    }
                    v520 = NativeSupport.raw(a1, 3, Class.class, 0, v1090, v516, MethodHandles.Lookup.class);
                    v461 = env;
                    if (Object.class == 0) {
                        // goto LABEL_712;
                    }
                    NativeSupport.raw(a1, v520, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_707;
                    }
                    v479 = env;
                    if (Long.TYPE == 0) {
                        // label LABEL_779:
                        v766 = NativeSupport.raw(a1);
                        // goto LABEL_713;
                    }
                    v526 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v520[1] = v526;
                    v520[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_707;
                    }
                    v529 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_707;
                    }
                    v461 = env;
                    if (Object.class == 0) {
                        // goto LABEL_712;
                    }
                    v531 = NativeSupport.raw(a1, 3, Object.class, 0, v520);
                    v531[0] = v507;
                    v531[1] = "r";
                    v531[2] = v529;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_707;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_707;
                    }
                    v1109 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_707;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_707;
                    }
                    v1109 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_707;
                    }
                    v537 = NewGlobalRef(v1109);
                    v1109 = sub_46EF4360ED20(a1, 42023, v537);
                }
                v494 = env;
                if (Object.class == 0) {
                    // goto LABEL_781;
                }
                v539 = NativeSupport.raw(a1, 3, Object.class, 0, v495);
                v539[0] = v505;
                if (Long.class == 0) {
                    // goto LABEL_773;
                }
                if (Long.class == 0) {
                    // goto LABEL_773;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_773;
                }
                v544 = Long.valueOf();
                v539[1] = v544;
                if (NativeSupport.hasException()) {
                    // goto LABEL_707;
                }
                v545 = Long.valueOf();
                v539[2] = v545;
                if (NativeSupport.hasException()) {
                    // goto LABEL_707;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_773;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_773;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_773;
                }
                v549 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                if (NativeSupport.hasException()) {
                    // goto LABEL_707;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_707;
                }
                if (((int)(NativeSupport.raw(42027, v1109))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_707;
                    }
                    if (lookup == 0) {
                        // goto LABEL_707;
                    }
                    v551 = Object.lookup();
                    // goto LABEL_707;
                    v461 = env;
                    if (Class.class == 0) {
                        // goto LABEL_712;
                    }
                    v553 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v461 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_712;
                    }
                    NativeSupport.raw(a1, v553, 0, MethodHandles.Lookup.class);
                    v461 = env;
                    if (String.class == 0) {
                        // goto LABEL_712;
                    }
                    NativeSupport.raw(a1, v553, 1, String.class);
                    v461 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_712;
                    }
                    NativeSupport.raw(a1, v553, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_707;
                    }
                    v560 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_707;
                    }
                    // goto LABEL_707;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_707;
                    }
                    v471 = env;
                    if (self.findStatic == 0) {
                        // label LABEL_780:
                        v766 = NativeSupport.raw(a1);
                        // label LABEL_713:
                        v772 = env;
                        if ((NativeSupport.raw(a1, v766, Pl.class)) == 0) {
                            if ((v766 instanceof Pl) != 0) {
                                // label LABEL_745:
                                // label LABEL_911:
                                if (((int)(NativeSupport.raw(42042, v1109))) != 0) {
                                    // goto LABEL_975;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_989;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_989;
                                }
                                v967 = Object.lookup();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_989;
                                }
                                // goto LABEL_989;
                                if (Class.class == 0) {
                                    // goto LABEL_989;
                                }
                                v969 = new Class[3];
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_989;
                                }
                                v969[0] = MethodHandles.Lookup.class;
                                if (String.class == 0) {
                                    // goto LABEL_989;
                                }
                                v969[1] = String.class;
                                if (MethodType.class == 0) {
                                    // goto LABEL_989;
                                }
                                v969[2] = MethodType.class;
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_989;
                                }
                                v976 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_989;
                                }
                                // goto LABEL_989;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_989;
                                }
                                if (self.findStatic == 0) {
                                    // goto LABEL_989;
                                }
                                v967.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_989;
                                }
                                // goto LABEL_989;
                                if (Class.class == 0) {
                                    // goto LABEL_989;
                                }
                                v981 = new Class[3];
                                if (Object.class == 0) {
                                    // goto LABEL_989;
                                }
                                v981[0] = Object.class;
                                if (Long.class == 0) {
                                    // goto LABEL_989;
                                }
                                if (Long.TYPE == 0) {
                                    // goto LABEL_989;
                                }
                                v981[1] = Long.TYPE;
                                v981[2] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_989;
                                }
                                v990 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_989;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_989;
                                }
                                v992 = new Object[3];
                                v992[0] = v967;
                                v992[1] = "\u00c6";
                                v992[2] = v990;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_989;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_989;
                                }
                                v1109 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_989;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_989;
                                }
                                v1109 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_989;
                                }
                                v998 = NewGlobalRef(v1109);
                                // goto LABEL_974;
                            }
                            // goto LABEL_1018;
                        }
                        // label LABEL_715:
                        if (((int)(NativeSupport.raw(42033, v1109))) != 0) {
                            // goto LABEL_810;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_907;
                        }
                        if (lookup == 0) {
                            // goto LABEL_907;
                        }
                        v775 = Object.lookup();
                        // goto LABEL_907;
                        v777 = env;
                        if (Class.class == 0) {
                            // goto LABEL_823;
                        }
                        v778 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v777 = env;
                        // label LABEL_823:
                        v857 = NativeSupport.raw(a1);
                        // goto LABEL_908;
                        NativeSupport.raw(a1, v778, 2, v781);
                        if (methodType == 0) {
                            // goto LABEL_907;
                        }
                        v785 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_907;
                        }
                        // goto LABEL_907;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_907;
                        }
                        v787 = env;
                        if (self.findStatic == 0) {
                            v857 = NativeSupport.raw(a1);
                            // goto LABEL_908;
                        }
                        v1096 = NativeSupport.raw(a1, "c");
                        v775.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_907;
                        }
                        v793 = env;
                        v794 = NativeSupport.raw(a1, 3, Class.class, 0, v1096, v785, MethodHandles.Lookup.class);
                        v793 = env;
                        NativeSupport.raw(a1, v794, 0, Object.class);
                        if (Long.class == 0) {
                            // label LABEL_743:
                            v812 = NativeSupport.exceptionOccurred();
                            // goto LABEL_807;
                        }
                        v799 = env;
                        if (Long.TYPE == 0) {
                            v812 = NativeSupport.raw(a1);
                            // label LABEL_807:
                            if ((v812 instanceof Pl) != 0) {
                                // goto LABEL_911;
                            }
                            // label LABEL_992:
                            v1049 = env;
                            // goto LABEL_1019;
                        }
                        v801 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v794[1] = v801;
                        v794[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_743;
                        }
                        v804 = Object.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_743;
                        }
                        v793 = env;
                        v806 = NativeSupport.raw(a1, 3, Object.class, 0, v794);
                        v806[0] = v775;
                        v806[1] = "\u00c6";
                        v806[2] = v804;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_743;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_743;
                        }
                        v1109 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_743;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_743;
                        }
                        v1109 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_743;
                        }
                        v860 = NewGlobalRef(v1109);
                        v1109 = sub_46EF4360ED20(a1, 42033, v860);
                        // label LABEL_810:
                        v777 = env;
                        v862 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v862[0] = v812;
                        v868 = Long.valueOf();
                        v862[1] = v868;
                        v869 = Long.valueOf();
                        v862[2] = v869;
                        v873 = COERCE_DOUBLE(InternalUtil.invokeSpread());
                        if (v873 == 0.0) {
                            v964 = env;
                            if (NullPointerException.class == 0) {
                                v857 = NativeSupport.raw(a1);
                                // label LABEL_908:
                                v770 = env;
                                if ((NativeSupport.raw(a1, v857, Pl.class)) != 0) {
                                    // label LABEL_910:
                                    // goto LABEL_911;
                                }
                                // label LABEL_1018:
                                v1049 = env;
                                // goto LABEL_1019;
                                // label LABEL_1017:
                                NativeSupport.raw(a1);
                                // goto LABEL_1018;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        } else {
                            Throw();
                        }
                        // label LABEL_907:
                        v857 = NativeSupport.exceptionOccurred();
                        // goto LABEL_908;
                        // goto LABEL_823;
                        v812 = NativeSupport.raw(a1);
                        // goto LABEL_807;
                        // goto LABEL_858;
                        // label LABEL_856:
                        NativeSupport.raw(a1);
                        // label LABEL_859:
                        // goto LABEL_1018;
                    }
                    NativeSupport.raw(a1, "c");
                    v1112 = v551.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_707;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_707;
                    }
                    v479 = env;
                    if (Boolean.TYPE == 0) {
                        // goto LABEL_779;
                    }
                    NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                    v461 = env;
                    // label LABEL_712:
                    v766 = NativeSupport.raw(a1);
                    // goto LABEL_713;
                    NativeSupport.raw(a1, v567, 0, v568);
                    if (Float.class == 0) {
                        // goto LABEL_707;
                    }
                    v479 = env;
                    if (Float.TYPE == 0) {
                        // goto LABEL_779;
                    }
                    v572 = NativeSupport.raw(a1, Float.class, Float.TYPE);
                    v567[1] = v572;
                    if (Long.class == 0) {
                        // goto LABEL_707;
                    }
                    v479 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_779;
                    }
                    v577 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v567[2] = v577;
                    v567[3] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_707;
                    }
                    v580 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_707;
                    }
                    v461 = env;
                    if (Object.class == 0) {
                        // goto LABEL_712;
                    }
                    v582 = NativeSupport.raw(a1, 3, Object.class, 0, v567, v560);
                    v582[0] = v551;
                    v582[1] = "\u00c6";
                    v582[2] = v580;
                    // label LABEL_707:
                    v766 = NativeSupport.exceptionOccurred();
                    // goto LABEL_713;
                    v588 = NewGlobalRef(v1109);
                    v1109 = sub_46EF4360ED20(a1, 42027, v588);
                }
                v494 = env;
                if (Object.class != 0) {
                    v590 = NativeSupport.raw(a1, 4, Object.class, 0, v539);
                    v590[0] = v857;
                    v594 = Float.valueOf();
                    v590[1] = v594;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_707;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_707;
                    }
                    v599 = Long.valueOf();
                    v590[2] = v599;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_707;
                    }
                    v600 = Long.valueOf();
                    v590[3] = v600;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_707;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_707;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_707;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_707;
                    }
                    v604 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_707;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_707;
                    }
                    if (self.booleanValue == 0) {
                        // goto LABEL_707;
                    }
                    v1110 = (int)(v604.booleanValue());
                    if (NativeSupport.hasException()) {
                        // goto LABEL_707;
                    }
                    if (((int)v1110) != 0) {
                        v1111 = v1132;
                        v612 = NativeSupport.raw(42039, v1109);
                        if (v612 == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_708;
                            }
                            if (lookup == 0) {
                                // goto LABEL_708;
                            }
                            v614 = Object.lookup();
                            // goto LABEL_708;
                            v616 = env;
                            if (Class.class == 0) {
                                // goto LABEL_778;
                            }
                            v617 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v616 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_778;
                            }
                            NativeSupport.raw(a1, v617, 0, MethodHandles.Lookup.class);
                            v616 = env;
                            if (String.class == 0) {
                                // goto LABEL_778;
                            }
                            NativeSupport.raw(a1, v617, 1, String.class);
                            v616 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_778;
                            }
                            NativeSupport.raw(a1, v617, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_708;
                            }
                            v624 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_708;
                            }
                            // goto LABEL_708;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_708;
                            }
                            v626 = env;
                            if (self.findStatic == 0) {
                                v767 = NativeSupport.raw(a1);
                                // label LABEL_709:
                                v770 = env;
                                if ((NativeSupport.raw(a1, v767, Pl.class)) == 0) {
                                    // goto LABEL_1018;
                                }
                                // goto LABEL_745;
                                // goto LABEL_1017;
                            }
                            NativeSupport.raw(a1, aBxes);
                            v30 = COERCE_DOUBLE(v614.findStatic());
                            if (NativeSupport.hasException()) {
                                // goto LABEL_708;
                            }
                            if (Integer.class == 0) {
                                // goto LABEL_708;
                            }
                            v631 = env;
                            if (Integer.TYPE == 0) {
                                // label LABEL_782:
                                v767 = NativeSupport.raw(a1);
                                // goto LABEL_709;
                            }
                            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                            v616 = env;
                            if (Class.class == 0) {
                                // goto LABEL_778;
                            }
                            v634 = NativeSupport.raw(a1, 2, Class.class, 0);
                            v634[0] = Integer.TYPE;
                            if (Long.class == 0) {
                                // goto LABEL_708;
                            }
                            v631 = env;
                            if (Long.TYPE == 0) {
                                // goto LABEL_782;
                            }
                            v639 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v634[1] = v639;
                            if (MethodType.class == 0) {
                                // goto LABEL_708;
                            }
                            v641 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_708;
                            }
                            v616 = env;
                            if (Object.class == 0) {
                                // label LABEL_778:
                                v767 = NativeSupport.raw(a1);
                                // goto LABEL_709;
                            }
                            v643 = NativeSupport.raw(a1, 3, Object.class, 0, v634, v624);
                            v643[0] = v614;
                            v643[1] = "l";
                            v643[2] = v641;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_708;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_708;
                            }
                            v1109 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_708;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_708;
                            }
                            v1109 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_708;
                            }
                            v649 = NewGlobalRef(v1109);
                            v1109 = sub_46EF4360ED20(a1, 42039, v649);
                        }
                        v616 = env;
                        v651 = NativeSupport.raw(a1, 2, Object.class, 0);
                        if (Integer.class == 0) {
                            // goto LABEL_708;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_708;
                        }
                        if (Integer.valueOf == 0) {
                            // goto LABEL_708;
                        }
                        v655 = Integer.valueOf();
                        v651[0] = v655;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_708;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_708;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_708;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_708;
                        }
                        v659 = Long.valueOf();
                        v651[1] = v659;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_708;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_708;
                        }
                        if (InternalUtil.class == 0) {
                            // goto LABEL_708;
                        }
                        if (InternalUtil.invokeSpread == 0) {
                            // goto LABEL_708;
                        }
                        v663 = InternalUtil.invokeSpread();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_708;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_708;
                        }
                        if (self.intValue == 0) {
                            // goto LABEL_708;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_708;
                        }
                        if (self != 0.0) {
                            // label LABEL_614:
                            self.G = LOBYTE(v663.intValue());
                            self = 0.0;
                            v1111 = v1125;
                            if (v166 < 0) {
                                // goto LABEL_989;
                            }
                            // label LABEL_618:
                            v606 = 0 + 1;
                            if ((0 + 1) < 0x100) {
                                // goto LABEL_619;
                            }
                            // goto LABEL_621;
                            // goto LABEL_708;
                        }
                        v631 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_614;
                        // label LABEL_708:
                        v767 = NativeSupport.exceptionOccurred();
                        // goto LABEL_709;
                        // goto LABEL_782;
                        // goto LABEL_778;
                    }
                    // goto LABEL_559;
                    // label LABEL_773:
                    v842 = NativeSupport.exceptionOccurred();
                } else {
                    // label LABEL_781:
                    v842 = NativeSupport.raw(a1);
                }
                v772 = env;
                if ((NativeSupport.raw(a1, v842, Pl.class)) == 0) {
                    if ((v842 instanceof Pl) == 0) {
                        // goto LABEL_1018;
                    }
                    // goto LABEL_910;
                }
                // goto LABEL_715;
                // goto LABEL_856;
            }
            v1111 = (int)v166;
            if (v166 < 0) {
                if (v30 == 0.0) {
                    // goto LABEL_989;
                }
                // label LABEL_559:
            }
            if (v30 == 0.0) {
                // goto LABEL_618;
            }
            v30 = COERCE_DOUBLE(__PAIR64__((int)(v1114 >>> 32), 1));
            if (v1114 > 0xBDE9FE8A691F73E9) {
                // goto LABEL_989;
            }
            v171 = 0 + 1;
            if (0 >= 0xFF) {
            }
        }
        v856 = env;
        if (NullPointerException.class != 0) {
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_803:
            v854 = NativeSupport.exceptionOccurred();
        } else {
            v854 = NativeSupport.raw(a1);
        }
        // label LABEL_861:
        v770 = env;
        if (Pl.class == 0) {
            // goto LABEL_1017;
        }
        if ((NativeSupport.raw(a1, v854, Pl.class)) == 0) {
            // goto LABEL_1018;
        }
        if (((int)(NativeSupport.raw(42008, v1109))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_989;
            }
            if (lookup == 0) {
                // goto LABEL_989;
            }
            v918 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            // goto LABEL_989;
            if (Class.class == 0) {
                // goto LABEL_989;
            }
            v920 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_989;
            }
            v920[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_989;
            }
            v920[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_989;
            }
            v920[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_989;
            }
            v927 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            // goto LABEL_989;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_989;
            }
            if (self.findStatic == 0) {
                // goto LABEL_989;
            }
            v918.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            // goto LABEL_989;
            if (Class.class == 0) {
                // goto LABEL_989;
            }
            v932 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_989;
            }
            v932[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_989;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_989;
            }
            v932[1] = Long.TYPE;
            v932[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_989;
            }
            v941 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            if (Object.class == 0) {
                // goto LABEL_989;
            }
            v943 = new Object[3];
            v943[0] = v918;
            v943[1] = "\u00c6";
            v943[2] = v941;
            if (InternalUtil.class == 0) {
                // goto LABEL_989;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_989;
            }
            v1109 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_989;
            }
            v1109 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_989;
            }
            v949 = NewGlobalRef(v1109);
            v1109 = sub_46EF4360ED20(a1, 42008, v949);
        }
        if (Object.class == 0) {
            // goto LABEL_989;
        }
        v951 = new Object[3];
        v951[0] = v854;
        if (Long.class == 0) {
            // goto LABEL_989;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_989;
        }
        v956 = Long.valueOf();
        v951[1] = v956;
        if (NativeSupport.hasException()) {
            // goto LABEL_989;
        }
        v957 = Long.valueOf();
        v951[2] = v957;
        if (NativeSupport.hasException()) {
            // goto LABEL_989;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_989;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_989;
        }
        v961 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        if (NativeSupport.hasException()) {
            // goto LABEL_989;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_989;
        }
        if (v961 == 0.0) {
            if (NullPointerException.class == 0) {
                // goto LABEL_989;
            }
            if (0 == 0) {
                return;
            }
            // label LABEL_990:
            PopLocalFrame(0);
            return;
        }
        // label LABEL_985:
        v1049 = env;
        // label LABEL_1019:
        NativeSupport.raw(a1);
        if (0 != 0) {
            // goto LABEL_990;
        }
    }

    // native EA: 0x46ef3ae7ee30  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void r(Object[] arg0) {
            long v5;
            byte v7;
            long v14;
            long v20;
            long v25;
            long v26;
            long v30;
            long v32;
            long v37;
            long v38;
            long v42;
            long v44;
            long v49;
            long v50;
            long v54;
            long v56;
            long v60;
            long v65;
            long v66;
            long v70;
            long v72;
            long v74;
            long v81;
            long v86;
            long v95;
            long v97;
            long v101;
            long v103;
            long v108;
            long v109;
            long v112;
            long v118;
            long v120;
            long v132;
            long v136;
            long v137;
            long v139;
            long v141;
            long v143;
            long v151;
            long v157;
            long v160;
            long v164;
            long v167;
            long v175;
            long v188;
            long v196;
            long v201;
            long v203;
            long v205;
            long v213;
            long v219;
            long v225;
            long v229;
            long v233;
            long v235;
            long v239;
            long v242;
            long v250;
            long v263;
            long v275;
            long v280;
            long v282;
            long v284;
            long v292;
            long v298;
            long v308;
            long v312;
            long v316;
            long v318;
            long v322;
            long v326;
            long v330;
            long v333;
            long v335;
            long v336;
            long v343;
            long v345;
            long v351;
            long v354;
            long v359;
            long v361;
            long v363;
            long v369;
            long v371;
            long v375;
            long v379;
            long v383;
            long v387;
            long v392;
            long v394;
            long v401;
            long v406;
            long v414;
            long v416;
            long v422;
            long v424;
            long v426;
            long v433;
            long v438;
            long v441;
            long v450;
            long v452;
            long v456;
            long v458;
            long v460;
            long v467;
            long v472;
            long v475;
            long v484;
            long v486;
            long v490;
            long v492;
            long v494;
            long v501;
            long v506;
            long v519;
            long v521;
            long v525;
            long v528;
            long v530;
            long v532;
            long v539;
            long v544;
            long v553;
            long v555;
            long v561;
            long v563;
            long v568;
            long v569;
            long v573;
            long v574;
            long v583;
            long v585;
            long v604;
            long v605;
            long v606;
            double v607;
            long v608;
            long v609;
            long v611;
            long v612;
            long v613;
            long v614;
            long v615;
            long v616;

        v608 = 0;
        if (arg0 == 0.0) {
            // goto LABEL_334;
        }
        if (arg0.length <= 0) {
            // goto LABEL_334;
        }
        v5 = COERCE_DOUBLE(arg0[0]);
        v7 = v5 instanceof Long;
        if (v7 == 0) {
            // label LABEL_334:
            return;
        }
        if (v5 == 0.0) {
            // goto LABEL_491;
        }
        v607 = COERCE_DOUBLE(v5.longValue());
        v14 = hW.a ^ v607;
        v606 = (int)(((int)(v14 >>> 32)) >>> 32);
        v607 = v14 ^ 0x5BBC7F58ED68;
        v609 = 16;
        v614 = (v14 ^ 0x5BBC7F58ED68) & 0xFFFFFFFFFFFF;
        v606 = 1084227584;
        v606 = Kq.s(v606);
        if (((int)(NativeSupport.raw(42006, v604))) == 0) {
            v392 = Object.lookup();
            return;
            v394 = new Class[3];
            v394[0] = MethodHandles.Lookup.class;
            v394[1] = String.class;
            v394[2] = MethodType.class;
            v401 = MethodType.methodType();
            return;
            v392.findStatic();
            return;
            v406 = new Class[2];
            v406[0] = Long.TYPE;
            v406[1] = Long.TYPE;
            v414 = MethodType.methodType();
            v416 = new Object[3];
            v416[0] = v392;
            v416[1] = "\u00db";
            v416[2] = v414;
            v604 = InternalUtil.invokeMethodHandle();
            v604 = InternalUtil.spreadOf();
            v422 = NewGlobalRef(v604);
            v604 = sub_46EF4360ED20(a1, 42006, v422);
        }
        v20 = new Object[2];
        v25 = Long.valueOf();
        v20[0] = v25;
        v26 = Long.valueOf();
        v20[1] = v26;
        v30 = InternalUtil.invokeSpread();
        v607 = -4.027215161076951e-105;
        if (((int)(NativeSupport.raw(42007, v604))) == 0) {
            v424 = Object.lookup();
            return;
            v426 = new Class[3];
            v426[0] = MethodHandles.Lookup.class;
            v426[1] = String.class;
            v426[2] = MethodType.class;
            v433 = MethodType.methodType();
            return;
            v424.findStatic();
            return;
            v438 = new Class[3];
            v441 = env;
            NativeSupport.raw(a1, v438, 0, Object.class);
            v438[1] = Long.TYPE;
            v438[2] = Long.TYPE;
            v450 = MethodType.methodType();
            v452 = new Object[3];
            v452[0] = v424;
            v452[1] = "r";
            v452[2] = v450;
            v604 = InternalUtil.invokeMethodHandle();
            v604 = InternalUtil.spreadOf();
            v456 = NewGlobalRef(v604);
            v604 = sub_46EF4360ED20(a1, 42007, v456);
        }
        v32 = new Object[3];
        v32[0] = v30;
        v37 = Long.valueOf();
        v32[1] = v37;
        v38 = Long.valueOf();
        v32[2] = v38;
        v42 = InternalUtil.invokeSpread();
        v607 = -4.854781823189297e-105;
        if (((int)(NativeSupport.raw(42009, v604))) == 0) {
            v458 = Object.lookup();
            return;
            v460 = new Class[3];
            v460[0] = MethodHandles.Lookup.class;
            v460[1] = String.class;
            v460[2] = MethodType.class;
            v467 = MethodType.methodType();
            return;
            v458.findStatic();
            return;
            v472 = new Class[3];
            v475 = env;
            NativeSupport.raw(a1, v472, 0, Object.class);
            v472[1] = Long.TYPE;
            v472[2] = Long.TYPE;
            v484 = MethodType.methodType();
            v486 = new Object[3];
            v486[0] = v458;
            v486[1] = "r";
            v486[2] = v484;
            v604 = InternalUtil.invokeMethodHandle();
            v604 = InternalUtil.spreadOf();
            v490 = NewGlobalRef(v604);
            v604 = sub_46EF4360ED20(a1, 42009, v490);
        }
        v44 = new Object[3];
        v44[0] = v42;
        v49 = Long.valueOf();
        v44[1] = v49;
        v50 = Long.valueOf();
        v44[2] = v50;
        v54 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(42012, v604))) == 0) {
            v492 = Object.lookup();
            return;
            v494 = new Class[3];
            v494[0] = MethodHandles.Lookup.class;
            v494[1] = String.class;
            v494[2] = MethodType.class;
            v501 = MethodType.methodType();
            return;
            v605 = v492.findStatic();
            return;
            v506 = new Class[4];
            v506[0] = Object.class;
            v506[1] = Double.TYPE;
            v506[2] = Long.TYPE;
            v506[3] = Long.TYPE;
            v519 = MethodType.methodType();
            v521 = new Object[3];
            v521[0] = v492;
            v521[1] = "r";
            v521[2] = v519;
            v604 = InternalUtil.invokeMethodHandle();
            v604 = InternalUtil.spreadOf();
            v525 = NewGlobalRef(v604);
            v604 = sub_46EF4360ED20(a1, 42012, v525);
        }
        v56 = new Object[4];
        v56[0] = v54;
        v60 = Double.valueOf();
        v56[1] = v60;
        v65 = Long.valueOf();
        v56[2] = v65;
        v66 = Long.valueOf();
        v56[3] = v66;
        v70 = InternalUtil.invokeSpread();
        v607 = -5.8352730590949404e-105;
        if (((int)(NativeSupport.raw(42014, v604))) == 0) {
            v72 = Object.lookup();
            return;
            v74 = new Class[3];
            v74[0] = MethodHandles.Lookup.class;
            v74[1] = String.class;
            v74[2] = MethodType.class;
            v81 = MethodType.methodType();
            return;
            v605 = v72.findStatic();
            return;
            v86 = new Class[3];
            v86[0] = Object.class;
            v86[1] = Long.TYPE;
            v86[2] = Long.TYPE;
            v95 = MethodType.methodType();
            v97 = new Object[3];
            v97[0] = v72;
            v97[1] = "\u00c6";
            v97[2] = v95;
            v604 = InternalUtil.invokeMethodHandle();
            v604 = InternalUtil.spreadOf();
            v101 = NewGlobalRef(v604);
            v604 = sub_46EF4360ED20(a1, 42014, v101);
        }
        v103 = new Object[3];
        v103[0] = v70;
        v108 = Long.valueOf();
        v103[1] = v108;
        v109 = Long.valueOf();
        v103[2] = v109;
        v112 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(42016, v604))) == 0) {
            v616 = Object.lookup();
            v118 = env;
            NativeSupport.raw(a1, Boolean.class);
            v120 = new Class[1];
            v120[0] = Object.class;
            v615 = MethodType.methodType();
            v132 = new Class[1];
            v132[0] = wX.class;
            v583 = (int)(((int)(v132 >>> 32)) >>> 32);
            v136 = MethodType.methodType();
            return;
            v583 = 6;
            v137 = MethodHandleNatives.linkMethodHandleConstant();
            v139 = new Class[1];
            v139[0] = wX.class;
            v141 = MethodType.methodType();
            return;
            v143 = new Class[6];
            v143[0] = MethodHandles.Lookup.class;
            v143[1] = String.class;
            v143[2] = MethodType.class;
            v143[3] = MethodType.class;
            v143[4] = MethodHandle.class;
            v143[5] = MethodType.class;
            v151 = MethodType.methodType();
            return;
            v616.findStatic();
            return;
            v585 = new Class[0];
            v157 = MethodType.methodType();
            v160 = new Object[6];
            v160[0] = v616;
            v160[1] = "test";
            v160[2] = v157;
            v160[3] = v615;
            v160[4] = v137;
            v160[5] = v141;
            v604 = InternalUtil.invokeMethodHandle();
            v604 = InternalUtil.spreadOf();
            v164 = NewGlobalRef(v604);
            v604 = sub_46EF4360ED20(a1, 42016, v164);
        }
        new Object[0];
        v167 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        if (v112 == 0) {
            // goto LABEL_491;
        }
        v606 = v112.filter(v167);
        v167 = v14 ^ 0x2F7672ABEBC2;
        if (((int)(NativeSupport.raw(42020, v604))) == 0) {
            v612 = Object.lookup();
            v175 = new Class[1];
            v175[0] = Object.class;
            v611 = MethodType.methodType();
            v188 = new Class[2];
            v188[0] = Long.TYPE;
            v188[1] = wX.class;
            v196 = MethodType.methodType();
            v613 = MethodHandleNatives.linkMethodHandleConstant();
            v201 = new Class[1];
            v201[0] = wX.class;
            v203 = MethodType.methodType();
            return;
            v205 = new Class[6];
            v205[0] = MethodHandles.Lookup.class;
            v205[1] = String.class;
            v205[2] = MethodType.class;
            v205[3] = MethodType.class;
            v205[4] = MethodHandle.class;
            v205[5] = MethodType.class;
            v213 = MethodType.methodType();
            return;
            v612.findStatic();
            return;
            v219 = new Class[1];
            v219[0] = Long.TYPE;
            v225 = MethodType.methodType();
            v229 = new Object[6];
            v229[0] = v612;
            v229[1] = "test";
            v229[2] = v225;
            v229[3] = v611;
            v229[4] = v613;
            v229[5] = v203;
            v604 = InternalUtil.invokeMethodHandle();
            v604 = InternalUtil.spreadOf();
            v233 = NewGlobalRef(v604);
            v604 = sub_46EF4360ED20(a1, 42020, v233);
        }
        v235 = new Object[1];
        v239 = Long.valueOf();
        v235[0] = v239;
        v242 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        if (v606 == 0) {
            // goto LABEL_491;
        }
        v606 = v606.filter(v242);
        v607 = v14 >> 48;
        if (((int)(NativeSupport.raw(42022, v604))) == 0) {
            v611 = Object.lookup();
            v250 = new Class[1];
            v250[0] = Object.class;
            v614 = MethodType.methodType();
            v263 = new Class[3];
            v263[0] = Short.TYPE;
            v263[1] = Long.TYPE;
            v263[2] = wX.class;
            v275 = MethodType.methodType();
            v612 = MethodHandleNatives.linkMethodHandleConstant();
            v280 = new Class[1];
            v280[0] = wX.class;
            v282 = MethodType.methodType();
            return;
            v284 = new Class[6];
            v284[0] = MethodHandles.Lookup.class;
            v284[1] = String.class;
            v284[2] = MethodType.class;
            v284[3] = MethodType.class;
            v284[4] = MethodHandle.class;
            v284[5] = MethodType.class;
            v292 = MethodType.methodType();
            return;
            v611.findStatic();
            return;
            v298 = new Class[2];
            v298[0] = Short.TYPE;
            v298[1] = Long.TYPE;
            v308 = MethodType.methodType();
            v312 = new Object[6];
            v312[0] = v611;
            v312[1] = "test";
            v312[2] = v308;
            v312[3] = v614;
            v312[4] = v612;
            v312[5] = v282;
            v604 = InternalUtil.invokeMethodHandle();
            v604 = InternalUtil.spreadOf();
            v316 = NewGlobalRef(v604);
            v604 = sub_46EF4360ED20(a1, 42022, v316);
        }
        v318 = new Object[2];
        v322 = Short.valueOf();
        v318[0] = v322;
        v326 = Long.valueOf();
        v318[1] = v326;
        v330 = COERCE_DOUBLE(InternalUtil.invokeSpread());
        if (v606 == 0) {
            // label LABEL_491:
            return;
        }
        v606 = v606.anyMatch(v330);
        return;
        v607 = 21037;
        v608 = v14 ^ 0x2981D8813751C9C8;
        if (((int)(NativeSupport.raw(42028, v604))) != 0) {
            // goto LABEL_308;
        }
        if (Object.class == 0) {
            // goto LABEL_330;
        }
        if (lookup == 0) {
            // goto LABEL_330;
        }
        v333 = Object.lookup();
        // goto LABEL_330;
        v335 = env;
        if (Class.class == 0) {
            // goto LABEL_446;
        }
        v336 = NativeSupport.raw(a1, 3, Class.class, 0);
        v335 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_446;
        }
        NativeSupport.raw(a1, v336, 0, MethodHandles.Lookup.class);
        v335 = env;
        if (String.class == 0) {
            // goto LABEL_446;
        }
        NativeSupport.raw(a1, v336, 1, String.class);
        v335 = env;
        if (MethodType.class == 0) {
            // goto LABEL_446;
        }
        NativeSupport.raw(a1, v336, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_330;
        }
        v343 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_330;
        }
        // goto LABEL_330;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_330;
        }
        v345 = env;
        if (self.findStatic == 0) {
            v387 = NativeSupport.raw(a1);
            // goto LABEL_449;
        }
        NativeSupport.raw(a1, aBxes);
        v333.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_330;
        }
        if (Integer.class == 0) {
            // goto LABEL_330;
        }
        v351 = env;
        NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v335 = env;
        if (Class.class == 0) {
            // goto LABEL_446;
        }
        v354 = NativeSupport.raw(a1, 2, Class.class, 0);
        v354[0] = Integer.TYPE;
        if (Long.class == 0) {
            // goto LABEL_330;
        }
        v351 = env;
        if (Long.TYPE == 0) {
            // goto LABEL_448;
        }
        v359 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v354[1] = v359;
        if (MethodType.class == 0) {
            // goto LABEL_330;
        }
        v361 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_330;
        }
        v335 = env;
        if (Object.class == 0) {
            // goto LABEL_446;
        }
        v363 = NativeSupport.raw(a1, 3, Object.class, 0, v354, v343);
        v363[0] = v333;
        v363[1] = "l";
        v363[2] = v361;
        if (InternalUtil.class == 0) {
            // goto LABEL_330;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_330;
        }
        v604 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_330;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_330;
        }
        v604 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_330;
        }
        v369 = NewGlobalRef(v604);
        v604 = sub_46EF4360ED20(a1, 42028, v369);
        // label LABEL_308:
        v335 = env;
        v371 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_330;
        }
        if (Integer.class == 0) {
            // goto LABEL_330;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_330;
        }
        v375 = Integer.valueOf();
        v371[0] = v375;
        if (NativeSupport.hasException()) {
            // goto LABEL_330;
        }
        if (Long.class == 0) {
            // goto LABEL_330;
        }
        if (Long.class == 0) {
            // goto LABEL_330;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_330;
        }
        v379 = Long.valueOf();
        v371[1] = v379;
        if (NativeSupport.hasException()) {
            // goto LABEL_330;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_330;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_330;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_330;
        }
        v383 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_330;
        }
        if (Integer.class == 0) {
            // goto LABEL_330;
        }
        if (self.intValue == 0) {
            // goto LABEL_330;
        }
        v607 = v383.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_330;
        }
        // label LABEL_327:
        self.G = LOBYTE(v607);
        return;
        // goto LABEL_330;
        v351 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_327;
        // label LABEL_330:
        v387 = NativeSupport.exceptionOccurred();
        // goto LABEL_449;
        // goto LABEL_448;
        // label LABEL_446:
        v387 = NativeSupport.raw(a1);
        // goto LABEL_449;
        // label LABEL_448:
        v387 = NativeSupport.raw(a1);
        // label LABEL_449:
        v528 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_495;
        }
        if ((NativeSupport.raw(a1, v387, Pl.class)) == 0) {
            // label LABEL_495:
            v574 = env;
            // goto LABEL_496;
        }
        v607 = -4.27133680494163e-105;
        if (((int)(NativeSupport.raw(42032, v604))) == 0) {
            v530 = Object.lookup();
            return;
            v532 = new Class[3];
            v532[0] = MethodHandles.Lookup.class;
            v532[1] = String.class;
            v532[2] = MethodType.class;
            v539 = MethodType.methodType();
            return;
            v530.findStatic();
            return;
            v544 = new Class[3];
            v544[0] = Object.class;
            v544[1] = Long.TYPE;
            v544[2] = Long.TYPE;
            v553 = MethodType.methodType();
            v555 = new Object[3];
            v555[0] = v530;
            v555[1] = "\u00c6";
            v555[2] = v553;
            v604 = InternalUtil.invokeMethodHandle();
            v604 = InternalUtil.spreadOf();
            v561 = NewGlobalRef(v604);
            v604 = sub_46EF4360ED20(a1, 42032, v561);
        }
        v563 = new Object[3];
        v563[0] = v387;
        v568 = Long.valueOf();
        v563[1] = v568;
        v569 = Long.valueOf();
        v563[2] = v569;
        v573 = InternalUtil.invokeSpread();
        if (v573 != 0) {
            v574 = env;
            // label LABEL_496:
            NativeSupport.raw(a1);
            return;
        }
        // goto LABEL_491;
    }

    // native EA: 0x46ef3ae85920  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void y(Object[] arg0) {
            byte v7;
            long v19;
            long v24;
            long v25;
            long v29;
            long v31;
            long v36;
            long v37;
            long v41;
            long v43;
            long v48;
            long v49;
            long v53;
            long v56;
            long v61;
            long v62;
            long v66;
            byte v68;
            long v71;
            long v73;
            long v80;
            long v85;
            long v98;
            long v100;
            long v106;
            long v108;
            long v112;
            long v117;
            long v118;
            long v121;
            long v129;
            long v141;
            long v151;
            long v156;
            long v158;
            long v160;
            long v168;
            long v174;
            long v182;
            long v186;
            long v190;
            long v192;
            long v197;
            long v198;
            long v201;
            long v205;
            long v207;
            long v214;
            long v219;
            long v227;
            long v229;
            long v233;
            long v235;
            long v240;
            long v241;
            long v245;
            int v249;
            int v254;
            long v262;
            long v264;
            long v271;
            long v276;
            long v284;
            long v286;
            long v292;
            long v294;
            long v299;
            long v300;
            long v303;
            long v305;
            long v307;
            long v314;
            long v319;
            long v328;
            long v330;
            long v334;
            long v336;
            long v341;
            long v342;
            long v346;
            long v352;
            long v354;
            long v355;
            long v362;
            long v364;
            long v368;
            long v372;
            long v374;
            long v377;
            long v379;
            long v385;
            long v387;
            long v388;
            long v394;
            long v395;
            long v399;
            long v401;
            long v403;
            long v410;
            long v415;
            long v421;
            long v424;
            long v426;
            long v432;
            long v434;
            long v440;
            long v441;
            long v445;
            long v447;
            long v449;
            long v456;
            long v464;
            long v465;
            long v469;
            long v474;
            long v477;
            long v479;
            long v485;
            long v487;
            long v491;
            long v497;
            long v498;
            long v502;
            long v505;
            long v507;
            long v508;
            long v515;
            long v517;
            long v523;
            long v526;
            long v531;
            long v533;
            long v535;
            long v541;
            long v543;
            long v547;
            long v551;
            long v555;
            int v560;
            long v572;
            long v574;
            long v581;
            long v586;
            long v594;
            long v596;
            long v602;
            long v604;
            long v606;
            long v613;
            long v618;
            long v621;
            long v629;
            long v631;
            long v635;
            long v637;
            long v639;
            long v646;
            long v651;
            long v654;
            long v662;
            long v664;
            long v668;
            long v671;
            long v673;
            long v680;
            long v687;
            long v695;
            long v696;
            long v702;
            long v703;
            long v704;
            long v705;
            long v707;
            long v709;
            long v712;
            long v714;
            long v715;
            long v722;
            long v724;
            long v730;
            long v731;
            long v736;
            long v738;
            long v741;
            long v743;
            long v749;
            long v750;
            long v753;
            long v756;
            long v758;
            long v764;
            long v765;
            long v769;
            long v770;
            long v774;
            long v777;
            long v779;
            long v786;
            long v791;
            long v800;
            long v802;
            long v808;
            long v810;
            long v815;
            long v816;
            long v820;
            long v832;
            long v835;
            long v846;
            long v853;
            long v854;
            long v855;
            long v856;
            long v857;
            long v859;
            long v861;
            long v862;
            long v863;
            long v866;
            long v877;

        v856 = 0;
        if (arg0 == 0) {
            // goto LABEL_741;
        }
        if (arg0.length <= 0) {
            // goto LABEL_742;
        }
        if (Long.class == 0) {
            // goto LABEL_744;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_508:
            // label LABEL_509:
            // goto LABEL_742;
        }
        if (Long.class == 0) {
            // goto LABEL_744;
        }
        if (self.longValue == 0) {
            // goto LABEL_744;
        }
        if (arg0[0] == 0) {
            // goto LABEL_741;
        }
        v855 = arg0[0].longValue();
        v855 = v855 ^ 0x49E853977647;
        v857 = 32;
        v863 = v855 ^ 0x49E853977647;
        v861 = v855 ^ 0x53977647;
        v856 = ((int)v855) ^ 0x53977647;
        v854 = eC.y(CEs.class);
        if (((int)(NativeSupport.raw(42024, v853))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_744;
            }
            if (lookup == 0) {
                // goto LABEL_744;
            }
            v572 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_744;
            }
            // goto LABEL_744;
            if (Class.class == 0) {
                // goto LABEL_744;
            }
            v574 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_744;
            }
            v574[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_744;
            }
            v574[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_744;
            }
            v574[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_744;
            }
            v581 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_744;
            }
            // goto LABEL_744;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_744;
            }
            if (self.findStatic == 0) {
                // goto LABEL_744;
            }
            v859 = v572.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_744;
            }
            // goto LABEL_744;
            if (Class.class == 0) {
                // goto LABEL_744;
            }
            v586 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_744;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_744;
            }
            v586[0] = Long.TYPE;
            v586[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_744;
            }
            v594 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_744;
            }
            if (Object.class == 0) {
                // goto LABEL_744;
            }
            v596 = new Object[3];
            v596[0] = v572;
            v596[1] = "\u00db";
            v596[2] = v594;
            if (InternalUtil.class == 0) {
                // goto LABEL_744;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_744;
            }
            v853 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_744;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_744;
            }
            v853 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_744;
            }
            v602 = NewGlobalRef(v853);
            v853 = sub_46EF4360ED20(a1, 42024, v602);
        }
        v19 = new Object[2];
        v24 = Long.valueOf();
        v19[0] = v24;
        v25 = Long.valueOf();
        v19[1] = v25;
        v29 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(42025, v853))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_744;
            }
            if (lookup == 0) {
                // goto LABEL_744;
            }
            v604 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_744;
            }
            // goto LABEL_744;
            if (Class.class == 0) {
                // goto LABEL_744;
            }
            v606 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_744;
            }
            v606[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_744;
            }
            v606[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_744;
            }
            v606[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_744;
            }
            v613 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_744;
            }
            // goto LABEL_744;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_744;
            }
            if (self.findStatic == 0) {
                // goto LABEL_744;
            }
            v604.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_744;
            }
            // goto LABEL_744;
            if (Class.class == 0) {
                // goto LABEL_744;
            }
            v618 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_744;
            }
            v621 = env;
            NativeSupport.raw(a1, v618, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_744;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_744;
            }
            v618[1] = Long.TYPE;
            v618[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_744;
            }
            v629 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_744;
            }
            if (Object.class == 0) {
                // goto LABEL_744;
            }
            v631 = new Object[3];
            v631[0] = v604;
            v631[1] = "r";
            v631[2] = v629;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_744;
            }
            v853 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_744;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_744;
            }
            v853 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_744;
            }
            v635 = NewGlobalRef(v853);
            v853 = sub_46EF4360ED20(a1, 42025, v635);
        }
        v31 = new Object[3];
        v31[0] = v29;
        v36 = Long.valueOf();
        v31[1] = v36;
        v37 = Long.valueOf();
        v31[2] = v37;
        v41 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(42026, v853))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_744;
            }
            if (lookup == 0) {
                // goto LABEL_744;
            }
            v637 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_744;
            }
            // goto LABEL_744;
            if (Class.class == 0) {
                // goto LABEL_744;
            }
            v639 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_744;
            }
            v639[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_744;
            }
            v639[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_744;
            }
            v639[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_744;
            }
            v646 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_744;
            }
            // goto LABEL_744;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_744;
            }
            if (self.findStatic == 0) {
                // goto LABEL_744;
            }
            v637.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_744;
            }
            // goto LABEL_744;
            if (Class.class == 0) {
                // goto LABEL_744;
            }
            v651 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_744;
            }
            v654 = env;
            NativeSupport.raw(a1, v651, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_744;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_744;
            }
            v651[1] = Long.TYPE;
            v651[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_744;
            }
            v662 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_744;
            }
            if (Object.class == 0) {
                // goto LABEL_744;
            }
            v664 = new Object[3];
            v664[0] = v637;
            v664[1] = "r";
            v664[2] = v662;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_744;
            }
            v853 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_744;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_744;
            }
            v853 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_744;
            }
            v668 = NewGlobalRef(v853);
            v853 = sub_46EF4360ED20(a1, 42026, v668);
        }
        v43 = new Object[3];
        v43[0] = v41;
        v48 = Long.valueOf();
        v43[1] = v48;
        v49 = Long.valueOf();
        v43[2] = v49;
        v53 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(42029, v853))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_744;
            }
            if (lookup == 0) {
                // goto LABEL_744;
            }
            v671 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_744;
            }
            // goto LABEL_744;
            if (Class.class == 0) {
                // goto LABEL_744;
            }
            v673 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_744;
            }
            v673[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_744;
            }
            v673[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_744;
            }
            v673[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_744;
            }
            v680 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_744;
            }
            // goto LABEL_744;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_744;
            }
            if (self.findStatic == 0) {
                // goto LABEL_744;
            }
            v859 = v671.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_744;
            }
            if (Object.class == 0) {
                // goto LABEL_744;
            }
            if (Class.class == 0) {
                // goto LABEL_744;
            }
            v687 = new Class[3];
            v687[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_744;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_744;
            }
            v687[1] = Long.TYPE;
            v687[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_744;
            }
            v695 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_744;
            }
            v696 = new Object[3];
            v696[0] = v671;
            v696[1] = "r";
            v696[2] = v695;
            if (InternalUtil.class == 0) {
                // goto LABEL_744;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_744;
            }
            v853 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_744;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_744;
            }
            v853 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_744;
            }
            v702 = NewGlobalRef(v853);
            v853 = sub_46EF4360ED20(a1, 42029, v702);
        }
        if (Object.class == 0) {
            // goto LABEL_744;
        }
        v56 = new Object[3];
        v56[0] = self.g;
        if (Long.class == 0) {
            // goto LABEL_744;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_744;
        }
        v61 = Long.valueOf();
        v56[1] = v61;
        if (NativeSupport.hasException()) {
            // goto LABEL_744;
        }
        v62 = Long.valueOf();
        v56[2] = v62;
        if (NativeSupport.hasException()) {
            // goto LABEL_744;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_744;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_744;
        }
        v66 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_744;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_744;
        }
        if (Double.class == 0) {
            // goto LABEL_744;
        }
        v68 = v66 instanceof Double;
        if (v68 != 0) {
            if (Double.class == 0) {
                // goto LABEL_744;
            }
            if (self.doubleValue == 0) {
                // goto LABEL_744;
            }
            if (v66 != 0) {
                v856 = v66.doubleValue();
                if (NativeSupport.hasException()) {
                    // goto LABEL_744;
                }
                if (((int)(NativeSupport.raw(42030, v853))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_744;
                    }
                    if (lookup == 0) {
                        // goto LABEL_744;
                    }
                    v71 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_744;
                    }
                    // goto LABEL_744;
                    if (Class.class == 0) {
                        // goto LABEL_744;
                    }
                    v73 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_744;
                    }
                    v73[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_744;
                    }
                    v73[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_744;
                    }
                    v73[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_744;
                    }
                    v80 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_744;
                    }
                    // goto LABEL_744;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_744;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_744;
                    }
                    v859 = v71.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_744;
                    }
                    // goto LABEL_744;
                    if (Class.class == 0) {
                        // goto LABEL_744;
                    }
                    v85 = new Class[4];
                    if (Object.class == 0) {
                        // goto LABEL_744;
                    }
                    v85[0] = Object.class;
                    if (Double.class == 0) {
                        // goto LABEL_744;
                    }
                    if (Double.TYPE == 0) {
                        // goto LABEL_744;
                    }
                    v85[1] = Double.TYPE;
                    if (Long.class == 0) {
                        // goto LABEL_744;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_744;
                    }
                    v85[2] = Long.TYPE;
                    v85[3] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_744;
                    }
                    v98 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_744;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_744;
                    }
                    v100 = new Object[3];
                    v100[0] = v71;
                    v100[1] = "r";
                    v100[2] = v98;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_744;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_744;
                    }
                    v853 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_744;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_744;
                    }
                    v853 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_744;
                    }
                    v106 = NewGlobalRef(v853);
                    v853 = sub_46EF4360ED20(a1, 42030, v106);
                }
                if (Object.class == 0) {
                    // goto LABEL_744;
                }
                v108 = new Object[4];
                v108[0] = v53;
                if (Double.class == 0) {
                    // goto LABEL_744;
                }
                if (Double.valueOf == 0) {
                    // goto LABEL_744;
                }
                v112 = Double.valueOf();
                v108[1] = v112;
                if (NativeSupport.hasException()) {
                    // goto LABEL_744;
                }
                if (Long.class == 0) {
                    // goto LABEL_744;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_744;
                }
                v117 = Long.valueOf();
                v108[2] = v117;
                if (NativeSupport.hasException()) {
                    // goto LABEL_744;
                }
                v118 = Long.valueOf();
                v108[3] = v118;
                if (NativeSupport.hasException()) {
                    // goto LABEL_744;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_744;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_744;
                }
                v121 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_744;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_744;
                }
                if (eC.class == 0) {
                    // goto LABEL_744;
                }
                if (self.T == 0) {
                    // goto LABEL_744;
                }
                if (v854 != 0) {
                    v854 = v854.T(v121);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_744;
                    }
                    v855 = (int)(v863 >>> 32);
                    v856 = v861;
                    if (((int)(NativeSupport.raw(42031, v853))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_744;
                        }
                        if (lookup == 0) {
                            // goto LABEL_744;
                        }
                        v862 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_744;
                        }
                        if (Boolean.class == 0) {
                            // goto LABEL_744;
                        }
                        if (Boolean.TYPE == 0) {
                            // goto LABEL_744;
                        }
                        if (Class.class == 0) {
                            // goto LABEL_744;
                        }
                        v129 = new Class[1];
                        if (Object.class == 0) {
                            // goto LABEL_744;
                        }
                        v129[0] = Object.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_744;
                        }
                        if (MethodType.methodType == 0) {
                            // goto LABEL_744;
                        }
                        v863 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_744;
                        }
                        if (hW.class == 0) {
                            // goto LABEL_744;
                        }
                        if (MethodHandleNatives.class == 0) {
                            // goto LABEL_744;
                        }
                        if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                            // goto LABEL_744;
                        }
                        if (Class.class == 0) {
                            // goto LABEL_744;
                        }
                        v141 = new Class[3];
                        if (Integer.class == 0) {
                            // goto LABEL_744;
                        }
                        if (Integer.TYPE == 0) {
                            // goto LABEL_744;
                        }
                        v141[0] = Integer.TYPE;
                        v141[1] = Integer.TYPE;
                        if (CEs.class == 0) {
                            // goto LABEL_744;
                        }
                        v141[2] = CEs.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_744;
                        }
                        v151 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_744;
                        }
                        v866 = MethodHandleNatives.linkMethodHandleConstant();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_744;
                        }
                        if (Boolean.class == 0) {
                            // goto LABEL_744;
                        }
                        if (Boolean.TYPE == 0) {
                            // goto LABEL_744;
                        }
                        if (Class.class == 0) {
                            // goto LABEL_744;
                        }
                        v156 = new Class[1];
                        v156[0] = CEs.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_744;
                        }
                        v158 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_744;
                        }
                        // goto LABEL_744;
                        if (Class.class == 0) {
                            // goto LABEL_744;
                        }
                        v160 = new Class[6];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_744;
                        }
                        v160[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_744;
                        }
                        v160[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_744;
                        }
                        v160[2] = MethodType.class;
                        v160[3] = MethodType.class;
                        if (MethodHandle.class == 0) {
                            // goto LABEL_744;
                        }
                        v160[4] = MethodHandle.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_744;
                        }
                        v160[5] = MethodType.class;
                        v168 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_744;
                        }
                        // goto LABEL_744;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_744;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_744;
                        }
                        v862 = v862.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_744;
                        }
                        // goto LABEL_744;
                        if (Class.class == 0) {
                            // goto LABEL_744;
                        }
                        v174 = new Class[2];
                        if (Integer.class == 0) {
                            // goto LABEL_744;
                        }
                        if (Integer.TYPE == 0) {
                            // goto LABEL_744;
                        }
                        v174[0] = Integer.TYPE;
                        v174[1] = Integer.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_744;
                        }
                        v182 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_744;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_744;
                        }
                        v186 = new Object[6];
                        v186[0] = v862;
                        v186[1] = "test";
                        v186[2] = v182;
                        v186[3] = v863;
                        v186[4] = v866;
                        v186[5] = v158;
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_744;
                        }
                        v853 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_744;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_744;
                        }
                        v853 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_744;
                        }
                        v190 = NewGlobalRef(v853);
                        v853 = sub_46EF4360ED20(a1, 42031, v190);
                    }
                    if (Object.class == 0) {
                        // goto LABEL_744;
                    }
                    v192 = new Object[2];
                    if (Integer.class == 0) {
                        // goto LABEL_744;
                    }
                    if (Integer.valueOf == 0) {
                        // goto LABEL_744;
                    }
                    v197 = Integer.valueOf();
                    v192[0] = v197;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_744;
                    }
                    v198 = Integer.valueOf();
                    v192[1] = v198;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_744;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_744;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_744;
                    }
                    v201 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_744;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_744;
                    }
                    if (eC.class == 0) {
                        // goto LABEL_744;
                    }
                    if (self.O == 0) {
                        // goto LABEL_744;
                    }
                    if (v854 != 0) {
                        v854 = v854.O(v201);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_744;
                        }
                        if (self.j == 0) {
                            // goto LABEL_744;
                        }
                        if (v854 != 0) {
                            v854 = v854.j();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_744;
                            }
                            if (((int)(NativeSupport.raw(42034, v853))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_744;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_744;
                                }
                                v205 = Object.lookup();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_744;
                                }
                                // goto LABEL_744;
                                if (Class.class == 0) {
                                    // goto LABEL_744;
                                }
                                v207 = new Class[3];
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_744;
                                }
                                v207[0] = MethodHandles.Lookup.class;
                                if (String.class == 0) {
                                    // goto LABEL_744;
                                }
                                v207[1] = String.class;
                                if (MethodType.class == 0) {
                                    // goto LABEL_744;
                                }
                                v207[2] = MethodType.class;
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_744;
                                }
                                v214 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_744;
                                }
                                // goto LABEL_744;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_744;
                                }
                                if (self.findStatic == 0) {
                                    // goto LABEL_744;
                                }
                                v859 = v205.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_744;
                                }
                                // goto LABEL_744;
                                if (Class.class == 0) {
                                    // goto LABEL_744;
                                }
                                v219 = new Class[2];
                                if (Long.class == 0) {
                                    // goto LABEL_744;
                                }
                                if (Long.TYPE == 0) {
                                    // goto LABEL_744;
                                }
                                v219[0] = Long.TYPE;
                                v219[1] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_744;
                                }
                                v227 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_744;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_744;
                                }
                                v229 = new Object[3];
                                v229[0] = v205;
                                v229[1] = "\u00c6";
                                v229[2] = v227;
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_744;
                                }
                                v853 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_744;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_744;
                                }
                                v853 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_744;
                                }
                                v233 = NewGlobalRef(v853);
                                v853 = sub_46EF4360ED20(a1, 42034, v233);
                            }
                            if (Object.class == 0) {
                                // goto LABEL_744;
                            }
                            v235 = new Object[2];
                            if (Long.class == 0) {
                                // goto LABEL_744;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_744;
                            }
                            v240 = Long.valueOf();
                            v235[0] = v240;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_744;
                            }
                            v241 = Long.valueOf();
                            v235[1] = v241;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_744;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_744;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_744;
                            }
                            v245 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_744;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_744;
                            }
                            if (List.class == 0) {
                                // goto LABEL_744;
                            }
                            if (self.iterator == 0) {
                                // goto LABEL_744;
                            }
                            if (v854 != 0) {
                                v855 = v854.iterator();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_744;
                                }
                                if (Iterator.class == 0) {
                                    // goto LABEL_744;
                                }
                                v249 = -(v855 != 0);
                                if (v855 < 0) {
                                }
                                if (v855 > 0) {
                                }
                                v877 = v855 ^ 0x2981B7446361B206;
                                // label LABEL_225:
                                if (self.hasNext == 0) {
                                    // goto LABEL_744;
                                }
                                if (v855 != 0) {
                                    v854 = (int)(v855.hasNext());
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_744;
                                    }
                                    if (((int)v854) == 0) {
                                        // goto LABEL_744;
                                    }
                                    if (self.next == 0) {
                                        // goto LABEL_744;
                                    }
                                    if (v855 != 0) {
                                        v854 = v855.next();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_744;
                                        }
                                        if (CEs.class == 0) {
                                            // goto LABEL_744;
                                        }
                                        if ((v854 instanceof CEs) != 0) {
                                            while (1) {
                                                if (((int)(NativeSupport.raw(42037, v853))) == 0) {
                                                    if (Object.class == 0) {
                                                        // goto LABEL_744;
                                                    }
                                                    if (lookup == 0) {
                                                        // goto LABEL_744;
                                                    }
                                                    v262 = Object.lookup();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_744;
                                                    }
                                                    // goto LABEL_744;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_744;
                                                    }
                                                    v264 = new Class[3];
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_744;
                                                    }
                                                    v264[0] = MethodHandles.Lookup.class;
                                                    if (String.class == 0) {
                                                        // goto LABEL_744;
                                                    }
                                                    v264[1] = String.class;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_744;
                                                    }
                                                    v264[2] = MethodType.class;
                                                    if (MethodType.methodType == 0) {
                                                        // goto LABEL_744;
                                                    }
                                                    v271 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_744;
                                                    }
                                                    // goto LABEL_744;
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_744;
                                                    }
                                                    if (self.findStatic == 0) {
                                                        // goto LABEL_744;
                                                    }
                                                    v262.findStatic();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_744;
                                                    }
                                                    // goto LABEL_744;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_744;
                                                    }
                                                    v276 = new Class[2];
                                                    if (Long.class == 0) {
                                                        // goto LABEL_744;
                                                    }
                                                    if (Long.TYPE == 0) {
                                                        // goto LABEL_744;
                                                    }
                                                    v276[0] = Long.TYPE;
                                                    v276[1] = Long.TYPE;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_744;
                                                    }
                                                    v284 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_744;
                                                    }
                                                    if (Object.class == 0) {
                                                        // goto LABEL_744;
                                                    }
                                                    v286 = new Object[3];
                                                    v286[0] = v262;
                                                    v286[1] = "\u00db";
                                                    v286[2] = v284;
                                                    if (InternalUtil.class == 0) {
                                                        // goto LABEL_744;
                                                    }
                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                        // goto LABEL_744;
                                                    }
                                                    v853 = InternalUtil.invokeMethodHandle();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_744;
                                                    }
                                                    if (InternalUtil.spreadOf == 0) {
                                                        // goto LABEL_744;
                                                    }
                                                    v853 = InternalUtil.spreadOf();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_744;
                                                    }
                                                    v292 = NewGlobalRef(v853);
                                                    v853 = sub_46EF4360ED20(a1, 42037, v292);
                                                }
                                                if (Object.class == 0) {
                                                    // goto LABEL_744;
                                                }
                                                v294 = new Object[2];
                                                if (Long.class == 0) {
                                                    // goto LABEL_744;
                                                }
                                                if (Long.valueOf == 0) {
                                                    // goto LABEL_744;
                                                }
                                                v299 = Long.valueOf();
                                                v294[0] = v299;
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_744;
                                                }
                                                v300 = Long.valueOf();
                                                v294[1] = v300;
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_744;
                                                }
                                                if (InternalUtil.class == 0) {
                                                    // goto LABEL_744;
                                                }
                                                if (InternalUtil.invokeSpread == 0) {
                                                    // goto LABEL_744;
                                                }
                                                v303 = InternalUtil.invokeSpread();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_744;
                                                }
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_744;
                                                }
                                                if (((int)(NativeSupport.raw(42038, v853))) == 0) {
                                                    if (Object.class == 0) {
                                                        // goto LABEL_744;
                                                    }
                                                    if (lookup == 0) {
                                                        // goto LABEL_744;
                                                    }
                                                    v305 = Object.lookup();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_744;
                                                    }
                                                    // goto LABEL_744;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_744;
                                                    }
                                                    v307 = new Class[3];
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_744;
                                                    }
                                                    v307[0] = MethodHandles.Lookup.class;
                                                    if (String.class == 0) {
                                                        // goto LABEL_744;
                                                    }
                                                    v307[1] = String.class;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_744;
                                                    }
                                                    v307[2] = MethodType.class;
                                                    if (MethodType.methodType == 0) {
                                                        // goto LABEL_744;
                                                    }
                                                    v314 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_744;
                                                    }
                                                    // goto LABEL_744;
                                                    if (MethodHandles.Lookup.class == 0) {
                                                        // goto LABEL_744;
                                                    }
                                                    if (self.findStatic == 0) {
                                                        // goto LABEL_744;
                                                    }
                                                    v305.findStatic();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_744;
                                                    }
                                                    // goto LABEL_744;
                                                    if (Class.class == 0) {
                                                        // goto LABEL_744;
                                                    }
                                                    v319 = new Class[3];
                                                    if (Object.class == 0) {
                                                        // goto LABEL_744;
                                                    }
                                                    v319[0] = Object.class;
                                                    if (Long.class == 0) {
                                                        // goto LABEL_744;
                                                    }
                                                    if (Long.TYPE == 0) {
                                                        // goto LABEL_744;
                                                    }
                                                    v319[1] = Long.TYPE;
                                                    v319[2] = Long.TYPE;
                                                    if (MethodType.class == 0) {
                                                        // goto LABEL_744;
                                                    }
                                                    v328 = MethodType.methodType();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_744;
                                                    }
                                                    if (Object.class == 0) {
                                                        // goto LABEL_744;
                                                    }
                                                    v330 = new Object[3];
                                                    v330[0] = v305;
                                                    v330[1] = "r";
                                                    v330[2] = v328;
                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                        // goto LABEL_744;
                                                    }
                                                    v853 = InternalUtil.invokeMethodHandle();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_744;
                                                    }
                                                    if (InternalUtil.spreadOf == 0) {
                                                        // goto LABEL_744;
                                                    }
                                                    v853 = InternalUtil.spreadOf();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_744;
                                                    }
                                                    v334 = NewGlobalRef(v853);
                                                    v853 = sub_46EF4360ED20(a1, 42038, v334);
                                                }
                                                if (Object.class == 0) {
                                                    // goto LABEL_744;
                                                }
                                                v336 = new Object[3];
                                                v336[0] = v303;
                                                if (Long.class == 0) {
                                                    // goto LABEL_744;
                                                }
                                                if (Long.valueOf == 0) {
                                                    // goto LABEL_744;
                                                }
                                                v341 = Long.valueOf();
                                                v336[1] = v341;
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_744;
                                                }
                                                v342 = Long.valueOf();
                                                v336[2] = v342;
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_744;
                                                }
                                                if (InternalUtil.class == 0) {
                                                    // goto LABEL_744;
                                                }
                                                if (InternalUtil.invokeSpread == 0) {
                                                    // goto LABEL_744;
                                                }
                                                v346 = InternalUtil.invokeSpread();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_744;
                                                }
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_744;
                                                }
                                                if (l4.class == 0) {
                                                    // goto LABEL_744;
                                                }
                                                if (l4.c == 0) {
                                                    // goto LABEL_744;
                                                }
                                                v855 = l4.c(v854);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_744;
                                                }
                                                if (v855 >= 2) {
                                                    if (v245 == 0) {
                                                        if (((int)(NativeSupport.raw(42054, v853))) == 0) {
                                                            if (Object.class == 0) {
                                                                // goto LABEL_620;
                                                            }
                                                            if (lookup == 0) {
                                                                // goto LABEL_620;
                                                            }
                                                            v352 = Object.lookup();
                                                            // goto LABEL_620;
                                                            v354 = env;
                                                            if (Class.class == 0) {
                                                                // goto LABEL_625;
                                                            }
                                                            v355 = NativeSupport.raw(a1, 3, Class.class, 0);
                                                            v354 = env;
                                                            if (MethodHandles.Lookup.class == 0) {
                                                                // goto LABEL_625;
                                                            }
                                                            NativeSupport.raw(a1, v355, 0, MethodHandles.Lookup.class);
                                                            v354 = env;
                                                            if (String.class == 0) {
                                                                // goto LABEL_625;
                                                            }
                                                            NativeSupport.raw(a1, v355, 1, String.class);
                                                            v354 = env;
                                                            if (MethodType.class == 0) {
                                                                // goto LABEL_625;
                                                            }
                                                            NativeSupport.raw(a1, v355, 2, MethodType.class);
                                                            if (MethodType.methodType == 0) {
                                                                // goto LABEL_620;
                                                            }
                                                            v362 = MethodType.methodType();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_620;
                                                            }
                                                            // goto LABEL_620;
                                                            if (MethodHandles.Lookup.class == 0) {
                                                                // goto LABEL_620;
                                                            }
                                                            v364 = env;
                                                            if (self.findStatic == 0) {
                                                                // goto LABEL_666;
                                                            }
                                                            v832 = NativeSupport.raw(a1, "c");
                                                            v352.findStatic();
                                                            // goto LABEL_620;
                                                            v354 = env;
                                                            if (Class.class == 0) {
                                                                // goto LABEL_625;
                                                            }
                                                            v368 = NativeSupport.raw(a1, 2, Class.class, 0, v832, v362);
                                                            if (Long.class == 0) {
                                                                // goto LABEL_620;
                                                            }
                                                            v372 = env;
                                                            if (Long.TYPE == 0) {
                                                                // goto LABEL_665;
                                                            }
                                                            v374 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                                            v368[0] = v374;
                                                            v368[1] = Long.TYPE;
                                                            if (MethodType.class == 0) {
                                                                // goto LABEL_620;
                                                            }
                                                            v377 = MethodType.methodType();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_620;
                                                            }
                                                            v354 = env;
                                                            if (Object.class == 0) {
                                                                // goto LABEL_625;
                                                            }
                                                            v379 = NativeSupport.raw(a1, 3, Object.class, 0, v368);
                                                            v379[0] = v352;
                                                            v379[1] = "\u00db";
                                                            v379[2] = v377;
                                                            if (InternalUtil.class == 0) {
                                                                // goto LABEL_620;
                                                            }
                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                // goto LABEL_620;
                                                            }
                                                            v853 = InternalUtil.invokeMethodHandle();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_620;
                                                            }
                                                            if (InternalUtil.spreadOf == 0) {
                                                                // goto LABEL_620;
                                                            }
                                                            v853 = InternalUtil.spreadOf();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_620;
                                                            }
                                                            v385 = NewGlobalRef(v853);
                                                            v853 = sub_46EF4360ED20(a1, 42054, v385);
                                                        }
                                                        v387 = env;
                                                        if (Object.class == 0) {
                                                            // goto LABEL_667;
                                                        }
                                                        v388 = NativeSupport.raw(a1, 2, Object.class, 0);
                                                        if (Long.class == 0) {
                                                            // goto LABEL_659;
                                                        }
                                                        if (Long.class == 0) {
                                                            // goto LABEL_659;
                                                        }
                                                        if (Long.valueOf == 0) {
                                                            // goto LABEL_659;
                                                        }
                                                        v394 = Long.valueOf();
                                                        v388[0] = v394;
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_620;
                                                        }
                                                        v395 = Long.valueOf();
                                                        v388[1] = v395;
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_620;
                                                        }
                                                        if (InternalUtil.class == 0) {
                                                            // goto LABEL_659;
                                                        }
                                                        if (InternalUtil.class == 0) {
                                                            // goto LABEL_659;
                                                        }
                                                        if (InternalUtil.invokeSpread == 0) {
                                                            // goto LABEL_659;
                                                        }
                                                        v399 = InternalUtil.invokeSpread();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_620;
                                                        }
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_620;
                                                        }
                                                        if (((int)(NativeSupport.raw(42056, v853))) == 0) {
                                                            if (Object.class == 0) {
                                                                // goto LABEL_620;
                                                            }
                                                            if (lookup == 0) {
                                                                // goto LABEL_620;
                                                            }
                                                            v401 = Object.lookup();
                                                            // goto LABEL_620;
                                                            v354 = env;
                                                            if (Class.class == 0) {
                                                                // goto LABEL_625;
                                                            }
                                                            v403 = NativeSupport.raw(a1, 3, Class.class, 0);
                                                            v354 = env;
                                                            if (MethodHandles.Lookup.class == 0) {
                                                                // goto LABEL_625;
                                                            }
                                                            NativeSupport.raw(a1, v403, 0, MethodHandles.Lookup.class);
                                                            v354 = env;
                                                            if (String.class == 0) {
                                                                // goto LABEL_625;
                                                            }
                                                            NativeSupport.raw(a1, v403, 1, String.class);
                                                            v354 = env;
                                                            if (MethodType.class == 0) {
                                                                // goto LABEL_625;
                                                            }
                                                            NativeSupport.raw(a1, v403, 2, MethodType.class);
                                                            if (MethodType.methodType == 0) {
                                                                // goto LABEL_620;
                                                            }
                                                            v410 = MethodType.methodType();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_620;
                                                            }
                                                            // goto LABEL_620;
                                                            if (MethodHandles.Lookup.class == 0) {
                                                                // goto LABEL_620;
                                                            }
                                                            v364 = env;
                                                            if (self.findStatic == 0) {
                                                                // goto LABEL_666;
                                                            }
                                                            v835 = NativeSupport.raw(a1, "c");
                                                            v401.findStatic();
                                                            // goto LABEL_620;
                                                            v354 = env;
                                                            if (Class.class == 0) {
                                                                // goto LABEL_625;
                                                            }
                                                            v415 = NativeSupport.raw(a1, 3, Class.class, 0, v835, v410);
                                                            v354 = env;
                                                            if (Object.class == 0) {
                                                                // goto LABEL_625;
                                                            }
                                                            NativeSupport.raw(a1, v415, 0, Object.class);
                                                            if (Long.class == 0) {
                                                                // goto LABEL_620;
                                                            }
                                                            v372 = env;
                                                            if (Long.TYPE == 0) {
                                                                // label LABEL_665:
                                                                v703 = NativeSupport.raw(a1);
                                                                // goto LABEL_626;
                                                            }
                                                            v421 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                                            v415[1] = v421;
                                                            v415[2] = Long.TYPE;
                                                            if (MethodType.class == 0) {
                                                                // goto LABEL_620;
                                                            }
                                                            v424 = MethodType.methodType();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_620;
                                                            }
                                                            v354 = env;
                                                            if (Object.class == 0) {
                                                                // goto LABEL_625;
                                                            }
                                                            v426 = NativeSupport.raw(a1, 3, Object.class, 0, v415);
                                                            v426[0] = v401;
                                                            v426[1] = "r";
                                                            v426[2] = v424;
                                                            if (InternalUtil.class == 0) {
                                                                // goto LABEL_620;
                                                            }
                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                // goto LABEL_620;
                                                            }
                                                            v853 = InternalUtil.invokeMethodHandle();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_620;
                                                            }
                                                            if (InternalUtil.spreadOf == 0) {
                                                                // goto LABEL_620;
                                                            }
                                                            v853 = InternalUtil.spreadOf();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_620;
                                                            }
                                                            v432 = NewGlobalRef(v853);
                                                            v853 = sub_46EF4360ED20(a1, 42056, v432);
                                                        }
                                                        v387 = env;
                                                        if (Object.class == 0) {
                                                            // goto LABEL_667;
                                                        }
                                                        v434 = NativeSupport.raw(a1, 3, Object.class, 0, v388);
                                                        v434[0] = v399;
                                                        if (Long.class == 0) {
                                                            // goto LABEL_659;
                                                        }
                                                        if (Long.class == 0) {
                                                            // goto LABEL_659;
                                                        }
                                                        if (Long.valueOf == 0) {
                                                            // goto LABEL_659;
                                                        }
                                                        v440 = Long.valueOf();
                                                        v434[1] = v440;
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_620;
                                                        }
                                                        v441 = Long.valueOf();
                                                        v434[2] = v441;
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_620;
                                                        }
                                                        if (InternalUtil.class == 0) {
                                                            // goto LABEL_659;
                                                        }
                                                        if (InternalUtil.class == 0) {
                                                            // goto LABEL_659;
                                                        }
                                                        if (InternalUtil.invokeSpread == 0) {
                                                            // goto LABEL_659;
                                                        }
                                                        v445 = InternalUtil.invokeSpread();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_620;
                                                        }
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_620;
                                                        }
                                                        v855 = v855;
                                                        if (((int)(NativeSupport.raw(42058, v853))) == 0) {
                                                            if (Object.class == 0) {
                                                                // goto LABEL_620;
                                                            }
                                                            if (lookup == 0) {
                                                                // goto LABEL_620;
                                                            }
                                                            v447 = Object.lookup();
                                                            // goto LABEL_620;
                                                            v354 = env;
                                                            if (Class.class == 0) {
                                                                // goto LABEL_625;
                                                            }
                                                            v449 = NativeSupport.raw(a1, 3, Class.class, 0);
                                                            v354 = env;
                                                            if (MethodHandles.Lookup.class == 0) {
                                                                // goto LABEL_625;
                                                            }
                                                            NativeSupport.raw(a1, v449, 0, MethodHandles.Lookup.class);
                                                            v354 = env;
                                                            if (String.class == 0) {
                                                                // goto LABEL_625;
                                                            }
                                                            NativeSupport.raw(a1, v449, 1, String.class);
                                                            v354 = env;
                                                            if (MethodType.class == 0) {
                                                                // goto LABEL_625;
                                                            }
                                                            NativeSupport.raw(a1, v449, 2, MethodType.class);
                                                            if (MethodType.methodType == 0) {
                                                                // goto LABEL_620;
                                                            }
                                                            v456 = MethodType.methodType();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_620;
                                                            }
                                                            // goto LABEL_620;
                                                            if (MethodHandles.Lookup.class == 0) {
                                                                // goto LABEL_620;
                                                            }
                                                            v364 = env;
                                                            if (self.findStatic == 0) {
                                                                // label LABEL_666:
                                                                v703 = NativeSupport.raw(a1);
                                                                // label LABEL_626:
                                                                v709 = env;
                                                                if ((NativeSupport.raw(a1, v703, Pl.class)) != 0) {
                                                                    // goto LABEL_628;
                                                                }
                                                                if ((v703 instanceof Pl) != 0) {
                                                                    // label LABEL_658:
                                                                    // goto LABEL_701;
                                                                }
                                                                // label LABEL_748:
                                                                v770 = env;
                                                                // label LABEL_749:
                                                                NativeSupport.raw(a1, v703);
                                                                if (0 != 0) {
                                                                    // goto LABEL_745;
                                                                }
                                                                return;
                                                                // label LABEL_670:
                                                                NativeSupport.raw(a1);
                                                                // label LABEL_675:
                                                                // goto LABEL_748;
                                                            }
                                                            NativeSupport.raw(a1, "c");
                                                            v447.findStatic();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_620;
                                                            }
                                                            if (Boolean.class == 0) {
                                                                // goto LABEL_620;
                                                            }
                                                            v372 = env;
                                                            if (Boolean.TYPE == 0) {
                                                                // goto LABEL_665;
                                                            }
                                                            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                                                            v354 = env;
                                                            // label LABEL_625:
                                                            v703 = NativeSupport.raw(a1);
                                                            // goto LABEL_626;
                                                            NativeSupport.raw(a1, v464, 0, v465);
                                                            if (Float.class == 0) {
                                                                // goto LABEL_620;
                                                            }
                                                            v372 = env;
                                                            if (Float.TYPE == 0) {
                                                                // goto LABEL_665;
                                                            }
                                                            v469 = NativeSupport.raw(a1, Float.class, Float.TYPE);
                                                            v464[1] = v469;
                                                            if (Long.class == 0) {
                                                                // goto LABEL_620;
                                                            }
                                                            v372 = env;
                                                            if (Long.TYPE == 0) {
                                                                // goto LABEL_665;
                                                            }
                                                            v474 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                                            v464[2] = v474;
                                                            v464[3] = Long.TYPE;
                                                            if (MethodType.class == 0) {
                                                                // goto LABEL_620;
                                                            }
                                                            v477 = MethodType.methodType();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_620;
                                                            }
                                                            v354 = env;
                                                            if (Object.class == 0) {
                                                                // goto LABEL_625;
                                                            }
                                                            v479 = NativeSupport.raw(a1, 3, Object.class, 0, v464, v456);
                                                            v479[0] = v447;
                                                            v479[1] = "\u00c6";
                                                            v479[2] = v477;
                                                            // label LABEL_620:
                                                            v703 = NativeSupport.exceptionOccurred();
                                                            // goto LABEL_626;
                                                            v485 = NewGlobalRef(v853);
                                                            v853 = sub_46EF4360ED20(a1, 42058, v485);
                                                        }
                                                        v387 = env;
                                                        if (Object.class == 0) {
                                                            // label LABEL_667:
                                                            v750 = NativeSupport.raw(a1);
                                                            // label LABEL_660:
                                                            v709 = env;
                                                            if (Pl.class == 0) {
                                                                // goto LABEL_670;
                                                            }
                                                            if ((NativeSupport.raw(a1, v750, Pl.class)) == 0) {
                                                                if ((v750 instanceof Pl) == 0) {
                                                                    // goto LABEL_748;
                                                                }
                                                                // label LABEL_700:
                                                                // label LABEL_701:
                                                                if (((int)(NativeSupport.raw(42068, v853))) == 0) {
                                                                    if (Object.class == 0) {
                                                                        // goto LABEL_744;
                                                                    }
                                                                    if (lookup == 0) {
                                                                        // goto LABEL_744;
                                                                    }
                                                                    v777 = Object.lookup();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_744;
                                                                    }
                                                                    // goto LABEL_744;
                                                                    if (Class.class == 0) {
                                                                        // goto LABEL_744;
                                                                    }
                                                                    v779 = new Class[3];
                                                                    if (MethodHandles.Lookup.class == 0) {
                                                                        // goto LABEL_744;
                                                                    }
                                                                    v779[0] = MethodHandles.Lookup.class;
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_744;
                                                                    }
                                                                    v779[1] = String.class;
                                                                    if (MethodType.class == 0) {
                                                                        // goto LABEL_744;
                                                                    }
                                                                    v779[2] = MethodType.class;
                                                                    if (MethodType.methodType == 0) {
                                                                        // goto LABEL_744;
                                                                    }
                                                                    v786 = MethodType.methodType();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_744;
                                                                    }
                                                                    // goto LABEL_744;
                                                                    if (MethodHandles.Lookup.class == 0) {
                                                                        // goto LABEL_744;
                                                                    }
                                                                    if (self.findStatic == 0) {
                                                                        // goto LABEL_744;
                                                                    }
                                                                    v777.findStatic();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_744;
                                                                    }
                                                                    // goto LABEL_744;
                                                                    if (Class.class == 0) {
                                                                        // goto LABEL_744;
                                                                    }
                                                                    v791 = new Class[3];
                                                                    if (Object.class == 0) {
                                                                        // goto LABEL_744;
                                                                    }
                                                                    v791[0] = Object.class;
                                                                    if (Long.class == 0) {
                                                                        // goto LABEL_744;
                                                                    }
                                                                    if (Long.TYPE == 0) {
                                                                        // goto LABEL_744;
                                                                    }
                                                                    v791[1] = Long.TYPE;
                                                                    v791[2] = Long.TYPE;
                                                                    if (MethodType.class == 0) {
                                                                        // goto LABEL_744;
                                                                    }
                                                                    v800 = MethodType.methodType();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_744;
                                                                    }
                                                                    if (Object.class == 0) {
                                                                        // goto LABEL_744;
                                                                    }
                                                                    v802 = new Object[3];
                                                                    v802[0] = v777;
                                                                    v802[1] = "\u00c6";
                                                                    v802[2] = v800;
                                                                    if (InternalUtil.class == 0) {
                                                                        // goto LABEL_744;
                                                                    }
                                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                                        // goto LABEL_744;
                                                                    }
                                                                    v853 = InternalUtil.invokeMethodHandle();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_744;
                                                                    }
                                                                    if (InternalUtil.spreadOf == 0) {
                                                                        // goto LABEL_744;
                                                                    }
                                                                    v853 = InternalUtil.spreadOf();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_744;
                                                                    }
                                                                    v808 = NewGlobalRef(v853);
                                                                    v853 = sub_46EF4360ED20(a1, 42068, v808);
                                                                }
                                                                if (Object.class == 0) {
                                                                    // goto LABEL_744;
                                                                }
                                                                v810 = new Object[3];
                                                                v810[0] = v750;
                                                                if (Long.class == 0) {
                                                                    // goto LABEL_744;
                                                                }
                                                                if (Long.valueOf == 0) {
                                                                    // goto LABEL_744;
                                                                }
                                                                v815 = Long.valueOf();
                                                                v810[1] = v815;
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_744;
                                                                }
                                                                v816 = Long.valueOf();
                                                                v810[2] = v816;
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_744;
                                                                }
                                                                if (InternalUtil.class == 0) {
                                                                    // goto LABEL_744;
                                                                }
                                                                if (InternalUtil.invokeSpread == 0) {
                                                                    // goto LABEL_744;
                                                                }
                                                                v820 = InternalUtil.invokeSpread();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_744;
                                                                }
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_744;
                                                                }
                                                                if (v820 == 0) {
                                                                    // goto LABEL_741;
                                                                }
                                                                v770 = env;
                                                                // goto LABEL_749;
                                                            }
                                                            // label LABEL_628:
                                                            if (((int)(NativeSupport.raw(42061, v853))) != 0) {
                                                                // goto LABEL_680;
                                                            }
                                                            if (Object.class == 0) {
                                                                // goto LABEL_697;
                                                            }
                                                            if (lookup == 0) {
                                                                // goto LABEL_697;
                                                            }
                                                            v712 = Object.lookup();
                                                            // goto LABEL_697;
                                                            v714 = env;
                                                            if (Class.class == 0) {
                                                                // goto LABEL_693;
                                                            }
                                                            v715 = NativeSupport.raw(a1, 3, Class.class, 0);
                                                            v714 = env;
                                                            if (MethodHandles.Lookup.class == 0) {
                                                                // goto LABEL_693;
                                                            }
                                                            NativeSupport.raw(a1, v715, 0, MethodHandles.Lookup.class);
                                                            v714 = env;
                                                            if (String.class == 0) {
                                                                // goto LABEL_693;
                                                            }
                                                            NativeSupport.raw(a1, v715, 1, String.class);
                                                            v714 = env;
                                                            if (MethodType.class == 0) {
                                                                // goto LABEL_693;
                                                            }
                                                            NativeSupport.raw(a1, v715, 2, MethodType.class);
                                                            if (MethodType.methodType == 0) {
                                                                // goto LABEL_697;
                                                            }
                                                            v722 = MethodType.methodType();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_697;
                                                            }
                                                            // goto LABEL_697;
                                                            if (MethodHandles.Lookup.class == 0) {
                                                                // goto LABEL_697;
                                                            }
                                                            v724 = env;
                                                            if (self.findStatic == 0) {
                                                                v753 = NativeSupport.raw(a1);
                                                                // goto LABEL_698;
                                                            }
                                                            v846 = NativeSupport.raw(a1, "c");
                                                            v712.findStatic();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_697;
                                                            }
                                                            if (Pl.class == 0) {
                                                                v705 = NativeSupport.exceptionOccurred();
                                                                // goto LABEL_675;
                                                            }
                                                            v730 = env;
                                                            if (Class.class == 0) {
                                                                // goto LABEL_669;
                                                            }
                                                            v731 = NativeSupport.raw(a1, 3, Class.class, 0, v846, v722);
                                                            v730 = env;
                                                            if (Object.class == 0) {
                                                                // goto LABEL_669;
                                                            }
                                                            NativeSupport.raw(a1, v731, 0, Object.class);
                                                            if (Long.class == 0) {
                                                                // goto LABEL_656;
                                                            }
                                                            v736 = env;
                                                            if (Long.TYPE != 0) {
                                                                v738 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                                                v731[1] = v738;
                                                                v731[2] = Long.TYPE;
                                                                if ((MethodType.class == 0) || (, v741 = MethodType.methodType(), NativeSupport.hasException())) {
                                                                    // label LABEL_656:
                                                                } else {
                                                                    v730 = env;
                                                                    v743 = NativeSupport.raw(a1, 3, Object.class, 0, v731);
                                                                    v743[0] = v712;
                                                                    v743[1] = "\u00c6";
                                                                    v743[2] = v741;
                                                                    if (InternalUtil.class == 0) {
                                                                        // goto LABEL_656;
                                                                    }
                                                                    if (InternalUtil.invokeMethodHandle == 0) {
                                                                        // goto LABEL_656;
                                                                    }
                                                                    v853 = InternalUtil.invokeMethodHandle();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_656;
                                                                    }
                                                                    if (InternalUtil.spreadOf == 0) {
                                                                        // goto LABEL_656;
                                                                    }
                                                                    v853 = InternalUtil.spreadOf();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_656;
                                                                    }
                                                                    v756 = NewGlobalRef(v853);
                                                                    v853 = sub_46EF4360ED20(a1, 42061, v756);
                                                                    // label LABEL_680:
                                                                    v714 = env;
                                                                    v758 = NativeSupport.raw(a1, 3, Object.class, 0);
                                                                    v758[0] = v750;
                                                                    v764 = Long.valueOf();
                                                                    v758[1] = v764;
                                                                    v765 = Long.valueOf();
                                                                    v758[2] = v765;
                                                                    v769 = InternalUtil.invokeSpread();
                                                                    if (v769 != 0) {
                                                                        Throw();
                                                                        // goto LABEL_697;
                                                                    }
                                                                    v774 = env;
                                                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                                                    // goto LABEL_697;
                                                                    v753 = NativeSupport.raw(a1);
                                                                    // label LABEL_698:
                                                                    v707 = env;
                                                                    if ((NativeSupport.raw(a1, v753, Pl.class)) == 0) {
                                                                        // goto LABEL_748;
                                                                    }
                                                                    // goto LABEL_700;
                                                                    // label LABEL_747:
                                                                    NativeSupport.raw(a1);
                                                                    // goto LABEL_748;
                                                                    // label LABEL_697:
                                                                    v753 = NativeSupport.exceptionOccurred();
                                                                    // goto LABEL_698;
                                                                    // label LABEL_693:
                                                                    v753 = NativeSupport.raw(a1);
                                                                    // goto LABEL_698;
                                                                    // label LABEL_669:
                                                                    v749 = NativeSupport.raw(a1);
                                                                }
                                                            } else {
                                                                v749 = NativeSupport.raw(a1);
                                                            }
                                                            if ((v749 instanceof Pl) == 0) {
                                                                v770 = env;
                                                                // goto LABEL_749;
                                                            }
                                                            // goto LABEL_701;
                                                        }
                                                        v487 = NativeSupport.raw(a1, 4, Object.class, 0, v434);
                                                        v487[0] = v749;
                                                        if (Float.class == 0) {
                                                            // goto LABEL_659;
                                                        }
                                                        if (Float.class == 0) {
                                                            // goto LABEL_659;
                                                        }
                                                        if (Float.valueOf == 0) {
                                                            // goto LABEL_659;
                                                        }
                                                        v491 = Float.valueOf();
                                                        v487[1] = v491;
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_620;
                                                        }
                                                        // label LABEL_659:
                                                        v750 = NativeSupport.exceptionOccurred();
                                                        // goto LABEL_660;
                                                        if (Float.valueOf == 0) {
                                                            // goto LABEL_620;
                                                        }
                                                        v497 = Float.valueOf();
                                                        v487[2] = v497;
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_620;
                                                        }
                                                        v498 = Float.valueOf();
                                                        v487[3] = v498;
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_620;
                                                        }
                                                        if (InternalUtil.class == 0) {
                                                            // goto LABEL_620;
                                                        }
                                                        if (InternalUtil.class == 0) {
                                                            // goto LABEL_620;
                                                        }
                                                        if (InternalUtil.invokeSpread == 0) {
                                                            // goto LABEL_620;
                                                        }
                                                        v502 = InternalUtil.invokeSpread();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_620;
                                                        }
                                                        if (Boolean.class == 0) {
                                                            // goto LABEL_620;
                                                        }
                                                        if (self.booleanValue == 0) {
                                                            // goto LABEL_620;
                                                        }
                                                        v854 = (int)(v502.booleanValue());
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_620;
                                                        }
                                                        if (((int)v854) == 0) {
                                                            // goto LABEL_497;
                                                        }
                                                        v855 = 21037;
                                                        if (((int)(NativeSupport.raw(42064, v853))) == 0) {
                                                            if (Object.class == 0) {
                                                                // goto LABEL_621;
                                                            }
                                                            if (lookup == 0) {
                                                                // goto LABEL_621;
                                                            }
                                                            v505 = Object.lookup();
                                                            // goto LABEL_621;
                                                            v507 = env;
                                                            if (Class.class == 0) {
                                                                // goto LABEL_664;
                                                            }
                                                            v508 = NativeSupport.raw(a1, 3, Class.class, 0);
                                                            v507 = env;
                                                            if (MethodHandles.Lookup.class == 0) {
                                                                // goto LABEL_664;
                                                            }
                                                            NativeSupport.raw(a1, v508, 0, MethodHandles.Lookup.class);
                                                            v507 = env;
                                                            if (String.class == 0) {
                                                                // goto LABEL_664;
                                                            }
                                                            NativeSupport.raw(a1, v508, 1, String.class);
                                                            v507 = env;
                                                            if (MethodType.class == 0) {
                                                                // goto LABEL_664;
                                                            }
                                                            NativeSupport.raw(a1, v508, 2, MethodType.class);
                                                            if (MethodType.methodType == 0) {
                                                                // goto LABEL_621;
                                                            }
                                                            v515 = MethodType.methodType();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_621;
                                                            }
                                                            // goto LABEL_621;
                                                            if (MethodHandles.Lookup.class == 0) {
                                                                // goto LABEL_621;
                                                            }
                                                            v517 = env;
                                                            if (self.findStatic == 0) {
                                                                v704 = NativeSupport.raw(a1);
                                                                // label LABEL_622:
                                                                v707 = env;
                                                                if ((NativeSupport.raw(a1, v704, Pl.class)) != 0) {
                                                                    // goto LABEL_658;
                                                                }
                                                                // goto LABEL_748;
                                                                // goto LABEL_747;
                                                            }
                                                            NativeSupport.raw(a1, aBxes);
                                                            v505.findStatic();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_621;
                                                            }
                                                            if (Integer.class == 0) {
                                                                // goto LABEL_621;
                                                            }
                                                            v523 = env;
                                                            if (Integer.TYPE == 0) {
                                                                // goto LABEL_668;
                                                            }
                                                            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                                                            v507 = env;
                                                            if (Class.class == 0) {
                                                                // label LABEL_664:
                                                                v704 = NativeSupport.raw(a1);
                                                                // goto LABEL_622;
                                                            }
                                                            v526 = NativeSupport.raw(a1, 2, Class.class, 0);
                                                            v526[0] = Integer.TYPE;
                                                            if (Long.class == 0) {
                                                                // goto LABEL_621;
                                                            }
                                                            v523 = env;
                                                            if (Long.TYPE == 0) {
                                                                // label LABEL_668:
                                                                v704 = NativeSupport.raw(a1);
                                                                // goto LABEL_622;
                                                            }
                                                            v531 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                                            v526[1] = v531;
                                                            if (MethodType.class == 0) {
                                                                // goto LABEL_621;
                                                            }
                                                            v533 = MethodType.methodType();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_621;
                                                            }
                                                            v507 = env;
                                                            if (Object.class == 0) {
                                                                // goto LABEL_664;
                                                            }
                                                            v535 = NativeSupport.raw(a1, 3, Object.class, 0, v526, v515);
                                                            v535[0] = v505;
                                                            v535[1] = "l";
                                                            v535[2] = v533;
                                                            if (InternalUtil.class == 0) {
                                                                // goto LABEL_621;
                                                            }
                                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                                // goto LABEL_621;
                                                            }
                                                            v853 = InternalUtil.invokeMethodHandle();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_621;
                                                            }
                                                            if (InternalUtil.spreadOf == 0) {
                                                                // goto LABEL_621;
                                                            }
                                                            v853 = InternalUtil.spreadOf();
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_621;
                                                            }
                                                            v541 = NewGlobalRef(v853);
                                                            v853 = sub_46EF4360ED20(a1, 42064, v541);
                                                        }
                                                        v507 = env;
                                                        if (Object.class == 0) {
                                                            // goto LABEL_664;
                                                        }
                                                        v543 = NativeSupport.raw(a1, 2, Object.class, 0);
                                                        if (Integer.class == 0) {
                                                            // goto LABEL_621;
                                                        }
                                                        if (Integer.class == 0) {
                                                            // goto LABEL_621;
                                                        }
                                                        if (Integer.valueOf == 0) {
                                                            // goto LABEL_621;
                                                        }
                                                        v547 = Integer.valueOf();
                                                        v543[0] = v547;
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_621;
                                                        }
                                                        if (Long.class == 0) {
                                                            // goto LABEL_621;
                                                        }
                                                        if (Long.class == 0) {
                                                            // goto LABEL_621;
                                                        }
                                                        if (Long.valueOf == 0) {
                                                            // goto LABEL_621;
                                                        }
                                                        v551 = Long.valueOf();
                                                        v543[1] = v551;
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_621;
                                                        }
                                                        if (InternalUtil.class == 0) {
                                                            // goto LABEL_621;
                                                        }
                                                        if (InternalUtil.class == 0) {
                                                            // goto LABEL_621;
                                                        }
                                                        if (InternalUtil.invokeSpread == 0) {
                                                            // goto LABEL_621;
                                                        }
                                                        v555 = InternalUtil.invokeSpread();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_621;
                                                        }
                                                        if (Integer.class == 0) {
                                                            // goto LABEL_621;
                                                        }
                                                        if (self.intValue == 0) {
                                                            // goto LABEL_621;
                                                        }
                                                        v855 = v555.intValue();
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_621;
                                                        }
                                                        if (self == 0) {
                                                            v523 = env;
                                                            if (NullPointerException.class == 0) {
                                                                // goto LABEL_668;
                                                            }
                                                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_621;
                                                            }
                                                        }
                                                        // label LABEL_621:
                                                        v704 = NativeSupport.exceptionOccurred();
                                                        // goto LABEL_622;
                                                    }
                                                }
                                                if (1 < 0) {
                                                    if (v245 == 0) {
                                                        // goto LABEL_744;
                                                    }
                                                    // label LABEL_497:
                                                }
                                                if (v245 == 0) {
                                                    v560 = 0 + 1;
                                                    if ((0 + 1) >= 0x100) {
        }
                                                    // goto LABEL_225;
                                                    // goto LABEL_744;
                                                }
                                                v854 = __PAIR64__((int)(v855 >>> 32), 1);
                                                if (v855 > 0) {
                                                    // goto LABEL_744;
                                                }
                                                v254 = 0 + 1;
                                                if (0 >= 0xFF) {
                                                }
                                            }
                                        }
                                        // goto LABEL_509;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            // label LABEL_741:
            // label LABEL_742:
            // goto LABEL_744;
        }
        // goto LABEL_508;
        // label LABEL_744:
        if (0 != 0) {
            // label LABEL_745:
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3ae8f460  (([Ljava/lang/Object;)V)
    // lift confidence: low
    private void Q(Object[] arg0) {
            byte v7;
            long v14;
            long v20;
            long v25;
            long v26;
            long v30;
            long v33;
            long v37;
            long v41;
            long v44;
            long v48;
            long v52;
            long v55;
            long v56;
            long v60;
            long v64;
            long v68;
            long v71;
            long v77;
            long v79;
            long v86;
            long v91;
            long v99;
            long v101;
            long v107;
            long v114;
            long v124;
            long v131;
            long v133;
            long v135;
            long v140;
            long v143;
            long v151;
            long v157;
            long v163;
            long v167;
            long v171;
            long v178;
            long v188;
            long v195;
            long v197;
            long v203;
            long v206;
            long v214;
            long v220;
            long v226;
            long v231;
            long v235;
            long v237;
            long v239;
            long v246;
            long v248;
            long v256;
            long v261;
            long v263;
            long v265;
            long v271;
            long v274;
            long v276;
            long v281;
            long v282;
            long v286;
            long v287;
            long v291;
            long v293;
            long v300;
            long v305;
            long v314;
            long v316;
            long v322;
            long v323;
            long v336;
            long v337;
            long v338;
            long v339;
            long v341;
            long v342;
            long v343;
            long v346;

        v339 = 0;
        if (arg0 == 0) {
            // goto LABEL_84;
        }
        if (arg0.length <= 0) {
            // goto LABEL_84;
        }
        v7 = arg0[0] instanceof Long;
        if (v7 == 0) {
            // label LABEL_84:
            return;
        }
        if (arg0[0] == 0) {
            // goto LABEL_256;
        }
        v338 = arg0[0].longValue();
        v14 = v338 ^ 0x40158D4C02E9;
        v338 = v338 ^ 0x40158D4C02E9;
        v337 = eC.b(ff.class);
        if (((int)(NativeSupport.raw(42035, v336))) == 0) {
            v77 = Object.lookup();
            return;
            v79 = new Class[3];
            v79[0] = MethodHandles.Lookup.class;
            v79[1] = String.class;
            v79[2] = MethodType.class;
            v86 = MethodType.methodType();
            return;
            v341 = v77.findStatic();
            return;
            v91 = new Class[2];
            v91[0] = Long.TYPE;
            v91[1] = Long.TYPE;
            v99 = MethodType.methodType();
            v101 = new Object[3];
            v101[0] = v77;
            v101[1] = "\u00db";
            v101[2] = v99;
            v336 = InternalUtil.invokeMethodHandle();
            v336 = InternalUtil.spreadOf();
            v107 = NewGlobalRef(v336);
            v336 = sub_46EF4360ED20(a1, 42035, v107);
        }
        v20 = new Object[2];
        v25 = Long.valueOf();
        v20[0] = v25;
        v26 = Long.valueOf();
        v20[1] = v26;
        v30 = InternalUtil.invokeSpread();
        if (v337 == 0) {
            // goto LABEL_256;
        }
        v337 = v337.D(v30);
        if (((int)(NativeSupport.raw(42036, v336))) == 0) {
            v341 = Object.lookup();
            v114 = new Class[1];
            v114[0] = Object.class;
            v346 = MethodType.methodType();
            v124 = new Class[2];
            v124[0] = Long.TYPE;
            v131 = env;
            NativeSupport.raw(a1, v124, 1);
            v133 = MethodType.methodType();
            v135 = MethodHandleNatives.linkMethodHandleConstant();
            v140 = new Class[1];
            v140[0] = ff.class;
            v343 = MethodType.methodType();
            return;
            v143 = new Class[6];
            v143[0] = MethodHandles.Lookup.class;
            v143[1] = String.class;
            v143[2] = MethodType.class;
            v143[3] = MethodType.class;
            v143[4] = MethodHandle.class;
            v143[5] = MethodType.class;
            v151 = MethodType.methodType();
            v341 = v341.findStatic();
            return;
            v157 = new Class[1];
            v157[0] = Long.TYPE;
            v163 = MethodType.methodType();
            v167 = new Object[6];
            v167[0] = v341;
            v167[1] = "test";
            v167[2] = v163;
            v167[3] = v346;
            v167[4] = v135;
            v167[5] = v343;
            v336 = InternalUtil.invokeMethodHandle();
            v336 = InternalUtil.spreadOf();
            v171 = NewGlobalRef(v336);
            v336 = sub_46EF4360ED20(a1, 42036, v171);
        }
        v33 = new Object[1];
        v37 = Long.valueOf();
        v33[0] = v37;
        v41 = InternalUtil.invokeSpread();
        if (v337 == 0) {
            // goto LABEL_256;
        }
        v337 = v337.O(v41);
        v339 = v338 ^ 0x11A6AB5B066F;
        if (((int)(NativeSupport.raw(42040, v336))) == 0) {
            v341 = Object.lookup();
            v178 = new Class[1];
            v178[0] = Object.class;
            v346 = MethodType.methodType();
            v188 = new Class[2];
            v188[0] = Long.TYPE;
            v195 = env;
            NativeSupport.raw(a1, v188, 1);
            v197 = MethodType.methodType();
            v343 = MethodHandleNatives.linkMethodHandleConstant();
            v203 = new Class[1];
            v203[0] = ff.class;
            v342 = MethodType.methodType();
            return;
            v206 = new Class[6];
            v206[0] = MethodHandles.Lookup.class;
            v206[1] = String.class;
            v206[2] = MethodType.class;
            v206[3] = MethodType.class;
            v206[4] = MethodHandle.class;
            v206[5] = MethodType.class;
            v214 = MethodType.methodType();
            return;
            v341 = v341.findStatic();
            return;
            v220 = new Class[2];
            v220[0] = hW.class;
            v220[1] = Long.TYPE;
            v226 = MethodType.methodType();
            v231 = new Object[6];
            v231[0] = v341;
            v231[1] = "test";
            v231[2] = v226;
            v231[3] = v346;
            v231[4] = v343;
            v231[5] = v342;
            v336 = InternalUtil.invokeMethodHandle();
            v336 = InternalUtil.spreadOf();
            v235 = NewGlobalRef(v336);
            v336 = sub_46EF4360ED20(a1, 42040, v235);
        }
        v44 = new Object[2];
        v44[0] = self;
        v48 = Long.valueOf();
        v44[1] = v48;
        v52 = InternalUtil.invokeSpread();
        if (v337 == 0) {
            // goto LABEL_256;
        }
        v337 = v337.f(v52);
        v338 = 21037;
        v339 = v338 ^ 0x2981DD0DF9C03279;
        if (((int)(NativeSupport.raw(42041, v336))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_238;
            }
            if (lookup == 0) {
                // goto LABEL_238;
            }
            v237 = Object.lookup();
            // goto LABEL_238;
            v55 = env;
            if (Class.class == 0) {
                // goto LABEL_239;
            }
            v239 = NativeSupport.raw(a1, 3, Class.class, 0);
            v55 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_239;
            }
            NativeSupport.raw(a1, v239, 0, MethodHandles.Lookup.class);
            v55 = env;
            if (String.class == 0) {
                // goto LABEL_239;
            }
            NativeSupport.raw(a1, v239, 1, String.class);
            v55 = env;
            if (MethodType.class == 0) {
                // goto LABEL_239;
            }
            NativeSupport.raw(a1, v239, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_238;
            }
            v246 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_238;
            }
            // goto LABEL_238;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_238;
            }
            v248 = env;
            if (self.findStatic == 0) {
                v271 = NativeSupport.raw(a1);
                // goto LABEL_242;
            }
            NativeSupport.raw(a1, aBxes);
            v237.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_238;
            }
            if (Integer.class == 0) {
                // goto LABEL_238;
            }
            v71 = env;
            if (Integer.TYPE == 0) {
                // label LABEL_241:
                v271 = NativeSupport.raw(a1);
                // label LABEL_242:
                v274 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v271, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(42044, v336))) == 0) {
                            v291 = Object.lookup();
                            return;
                            v293 = new Class[3];
                            v293[0] = MethodHandles.Lookup.class;
                            v293[1] = String.class;
                            v293[2] = MethodType.class;
                            v300 = MethodType.methodType();
                            return;
                            v291.findStatic();
                            return;
                            v305 = new Class[3];
                            v305[0] = Object.class;
                            v305[1] = Long.TYPE;
                            v305[2] = Long.TYPE;
                            v314 = MethodType.methodType();
                            v316 = new Object[3];
                            v316[0] = v291;
                            v316[1] = "\u00c6";
                            v316[2] = v314;
                            v336 = InternalUtil.invokeMethodHandle();
                            v336 = InternalUtil.spreadOf();
                            v322 = NewGlobalRef(v336);
                            v336 = sub_46EF4360ED20(a1, 42044, v322);
                        }
                        v276 = new Object[3];
                        v276[0] = v271;
                        v281 = Long.valueOf();
                        v276[1] = v281;
                        v282 = Long.valueOf();
                        v276[2] = v282;
                        v286 = InternalUtil.invokeSpread();
                        if (v286 != 0) {
                            v287 = env;
                            // label LABEL_289:
                            NativeSupport.raw(a1);
                            return;
                        }
                        // label LABEL_256:
                        return;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v287 = env;
                // goto LABEL_289;
            }
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v55 = env;
            if (Class.class == 0) {
                // goto LABEL_239;
            }
            v256 = NativeSupport.raw(a1, 2, Class.class, 0);
            v256[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_238;
            }
            v71 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_241;
            }
            v261 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v256[1] = v261;
            if (MethodType.class == 0) {
                // goto LABEL_238;
            }
            v263 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_238;
            }
            v55 = env;
            if (Object.class == 0) {
                // label LABEL_239:
                v271 = NativeSupport.raw(a1);
                // goto LABEL_242;
            }
            v265 = NativeSupport.raw(a1, 3, Object.class, 0, v256, v246);
            v265[0] = v237;
            v265[1] = "l";
            v265[2] = v263;
            if (InternalUtil.class == 0) {
                // goto LABEL_238;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_238;
            }
            v336 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_238;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_238;
            }
            v336 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_238;
            }
            v323 = NewGlobalRef(v336);
            v336 = sub_46EF4360ED20(a1, 42041, v323);
        }
        v55 = env;
        v56 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_238;
        }
        if (Integer.class == 0) {
            // goto LABEL_238;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_238;
        }
        v60 = Integer.valueOf();
        v56[0] = v60;
        if (NativeSupport.hasException()) {
            // goto LABEL_238;
        }
        if (Long.class == 0) {
            // goto LABEL_238;
        }
        if (Long.class == 0) {
            // goto LABEL_238;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_238;
        }
        v64 = Long.valueOf();
        v56[1] = v64;
        if (NativeSupport.hasException()) {
            // goto LABEL_238;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_238;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_238;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_238;
        }
        v68 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_238;
        }
        if (Integer.class == 0) {
            // goto LABEL_238;
        }
        if (self.intValue == 0) {
            // goto LABEL_238;
        }
        v338 = v68.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_238;
        }
        if (v286 != 0) {
            // label LABEL_77:
            v286.G = (int)v338;
            return;
            // goto LABEL_238;
        }
        v71 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_77;
        // label LABEL_238:
        v271 = NativeSupport.exceptionOccurred();
        // goto LABEL_242;
        // goto LABEL_241;
        // goto LABEL_239;
    }

    // native EA: 0x46ef3ae930e0  (([Ljava/lang/Object;)Z)
    // lift confidence: low
    private boolean I(Object[] arg0) {
            byte v11;
            long v18;
            long v20;
            long v25;
            long v26;
            long v30;
            int v39;
            byte v49;
            long v54;
            int v55;
            long v57;
            long v59;
            long v62;
            long v68;
            long v71;
            long v77;
            long v80;
            long v82;
            long v88;
            long v93;
            long v94;
            long v95;
            long v97;
            long v99;
            long v100;
            long v106;
            long v107;
            long v111;
            long v113;
            long v114;
            long v116;
            long v123;
            long v125;
            long v130;
            long v131;
            long v136;
            long v138;
            long v142;
            long v143;
            long v146;
            long v151;
            long v152;
            long v156;
            long v159;
            long v161;
            long v168;
            long v173;
            long v182;
            long v184;
            long v190;
            long v192;
            long v194;
            long v200;
            long v204;
            long v208;
            long v209;
            long v210;
            long v211;
            long v212;
            long v215;

        v212 = 1;
        if (arg0 == 0) {
            // goto LABEL_165;
        }
        if (arg0.length <= 1) {
            // goto LABEL_166;
        }
        if (Long.class == 0) {
            // goto LABEL_168;
        }
        v11 = arg0[1] instanceof Long;
        if (v11 == 0) {
            // label LABEL_69:
            // goto LABEL_166;
        }
        if (Long.class == 0) {
            // goto LABEL_168;
        }
        if (self.longValue == 0) {
            // goto LABEL_168;
        }
        if (arg0[1] == 0) {
            // goto LABEL_165;
        }
        v211 = arg0[1].longValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_168;
        }
        if (hW.class == 0) {
            // goto LABEL_168;
        }
        if (hW.a == 0) {
            // goto LABEL_168;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_168;
        }
        v18 = hW.a ^ v211;
        if (((int)(NativeSupport.raw(42046, v209))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_168;
            }
            if (lookup == 0) {
                // goto LABEL_168;
            }
            v57 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_168;
            }
            // goto LABEL_168;
            if (Class.class == 0) {
                // goto LABEL_168;
            }
            v59 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_168;
            }
            v62 = env;
            NativeSupport.raw(a1, v59, 0, MethodHandles.Lookup.class);
            if (String.class == 0) {
                // goto LABEL_168;
            }
            v59[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_168;
            }
            v59[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_168;
            }
            v68 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_168;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_168;
            }
            if (self.findStatic == 0) {
                // goto LABEL_168;
            }
            v208 = v57.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_168;
            }
            // goto LABEL_168;
            if (Class.class == 0) {
                // goto LABEL_168;
            }
            v71 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_168;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_168;
            }
            v77 = GetStaticObjectField(Long.class);
            v71[0] = v77;
            v71[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_168;
            }
            v80 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_168;
            }
            if (Object.class == 0) {
                // goto LABEL_168;
            }
            v82 = new Object[3];
            v82[0] = v57;
            v82[1] = "\u00c6";
            v82[2] = v80;
            if (InternalUtil.class == 0) {
                // goto LABEL_168;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_168;
            }
            v209 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_168;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_168;
            }
            v209 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_168;
            }
            v88 = NewGlobalRef(v209);
            v209 = sub_46EF4360ED20(a1, 42046, v88);
        }
        v20 = new Object[2];
        v25 = Long.valueOf();
        v20[0] = v25;
        v26 = Long.valueOf();
        v20[1] = v26;
        v30 = InternalUtil.invokeSpread();
        v211 = eC.b(CEs.class);
        if (v211 != 0) {
            v211 = v211.j();
            if (NativeSupport.hasException()) {
                // goto LABEL_168;
            }
            if (List.class == 0) {
                // goto LABEL_168;
            }
            if (self.iterator == 0) {
                // goto LABEL_168;
            }
            if (v211 != 0) {
                v211 = v211.iterator();
                if (v18 < 2) {
                    v39 = -(v18 != 1);
                }
                v215 = v39;
                while (1) {
                    if (self.hasNext == 0) {
                        // goto LABEL_168;
                    }
                    if (v211 == 0) {
                        // goto LABEL_165;
                    }
                    v210 = (int)(v211.hasNext());
                    if (NativeSupport.hasException()) {
                        // goto LABEL_168;
                    }
                    if (((int)v210) == 0) {
                        v210 = 0;
                        // label LABEL_127:
                        if (0 != 0) {
                            PopLocalFrame(0);
                        }
                        return false;
                    }
                    if (self.next == 0) {
                        // goto LABEL_168;
                    }
                    if (v211 == 0) {
                        // goto LABEL_165;
                    }
                    v210 = v211.next();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_168;
                    }
                    if (CEs.class == 0) {
                        // goto LABEL_168;
                    }
                    if ((v210 instanceof CEs) == 0) {
                        // goto LABEL_69;
                    }
                    v212 = 0;
                    if (arg0 == 0) {
                        // goto LABEL_101;
                    }
                    if ((((int)v212) >= arg0.length) || ((v212 & 0x80000000) != 0)) {
                        // goto LABEL_101;
                    }
                    v211 = arg0[v212];
                    if (SI.class == 0) {
                        // goto LABEL_103;
                    }
                    v49 = v211 instanceof SI;
                    if (v49 == 0) {
                        break;
                    }
                    if (F7.class == 0) {
                        // goto LABEL_103;
                    }
                    if (F7.class == 0) {
                        // goto LABEL_103;
                    }
                    v54 = env;
                    if (F7.Q == 0) {
                        v94 = NativeSupport.raw(a1);
                        // goto LABEL_104;
                    }
                    v210 = NativeSupport.raw(a1, F7.class, F7.Q, v210);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_103;
                    }
                    v212 = __PAIR64__((int)(v18 >>> 32), v215);
                    if (v18 <= 0) {
                        if (v30 != 0) {
                            // goto LABEL_127;
                        }
                        if (((int)v210) != 0) {
                            // label LABEL_126:
                            v210 = 1;
                            // goto LABEL_127;
                        }
                    } else {
                        if (v30 != 0) {
                            // goto LABEL_127;
                        }
                        if (0 != 0) {
                            // goto LABEL_126;
                        }
                    }
                    if (0 >= 0xFF) {
                    } else {
                        v55 = 0 + 1;
                    }
                    if (Iterator.class == 0) {
                        // goto LABEL_168;
                    }
                }
                // label LABEL_101:
                v93 = env;
                if (ClassCastException.class != 0) {
                    NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
                    // label LABEL_103:
                    v94 = NativeSupport.exceptionOccurred();
                } else {
                    v94 = NativeSupport.raw(a1);
                }
                // label LABEL_104:
                v97 = env;
                if (Pl.class == 0) {
                    // goto LABEL_171;
                }
                if ((NativeSupport.raw(a1, v94, Pl.class)) == 0) {
                    // goto LABEL_172;
                }
                if (((int)(NativeSupport.raw(42057, v209))) != 0) {
                    // goto LABEL_107;
                }
                if (Object.class == 0) {
                    // goto LABEL_123;
                }
                if (lookup == 0) {
                    // goto LABEL_123;
                }
                v113 = Object.lookup();
                // goto LABEL_123;
                v99 = env;
                if (Class.class == 0) {
                    // goto LABEL_149;
                }
                v116 = NativeSupport.raw(a1, 3, Class.class, 0);
                v99 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_149;
                }
                NativeSupport.raw(a1, v116, 0, MethodHandles.Lookup.class);
                v99 = env;
                if (String.class == 0) {
                    // goto LABEL_149;
                }
                NativeSupport.raw(a1, v116, 1, String.class);
                v99 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_149;
                }
                NativeSupport.raw(a1, v116, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_123;
                }
                v123 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_123;
                }
                // goto LABEL_123;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_123;
                }
                v125 = env;
                if (self.findStatic == 0) {
                    v114 = NativeSupport.raw(a1);
                    // goto LABEL_150;
                }
                v204 = NativeSupport.raw(a1, "c");
                v113.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_123;
                }
                if (Pl.class == 0) {
                    v95 = NativeSupport.exceptionOccurred();
                    // goto LABEL_172;
                }
                v130 = env;
                v131 = NativeSupport.raw(a1, 3, Class.class, 0, v204, v123);
                v130 = env;
                NativeSupport.raw(a1, v131, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_148;
                }
                v136 = env;
                if (Long.TYPE == 0) {
                    v143 = NativeSupport.raw(a1);
                    // label LABEL_215:
                    if ((v143 instanceof Pl) == 0) {
                        Throw(v143);
                        // goto LABEL_168;
                    }
                    // label LABEL_153:
                    if (((int)(NativeSupport.raw(42059, v209))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_168;
                        }
                        if (lookup == 0) {
                            // goto LABEL_168;
                        }
                        v159 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_168;
                        }
                        // goto LABEL_168;
                        if (Class.class == 0) {
                            // goto LABEL_168;
                        }
                        v161 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_168;
                        }
                        v161[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_168;
                        }
                        v161[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_168;
                        }
                        v161[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_168;
                        }
                        v168 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_168;
                        }
                        // goto LABEL_168;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_168;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_168;
                        }
                        v159.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_168;
                        }
                        // goto LABEL_168;
                        if (Class.class == 0) {
                            // goto LABEL_168;
                        }
                        v173 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_168;
                        }
                        v173[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_168;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_168;
                        }
                        v173[1] = Long.TYPE;
                        v173[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_168;
                        }
                        v182 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_168;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_168;
                        }
                        v184 = new Object[3];
                        v184[0] = v159;
                        v184[1] = "\u00c6";
                        v184[2] = v182;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_168;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_168;
                        }
                        v209 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_168;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_168;
                        }
                        v209 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_168;
                        }
                        v190 = NewGlobalRef(v209);
                        v209 = sub_46EF4360ED20(a1, 42059, v190);
                    }
                    v146 = new Object[3];
                    v146[0] = v143;
                    v151 = Long.valueOf();
                    v146[1] = v151;
                    v152 = Long.valueOf();
                    v146[2] = v152;
                    v156 = InternalUtil.invokeSpread();
                    if (v156 == 0) {
                        // goto LABEL_165;
                    }
                    Throw();
                    // goto LABEL_168;
                }
                v138 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v131[1] = v138;
                v131[2] = Long.TYPE;
                // label LABEL_148:
                // goto LABEL_215;
                v130 = env;
                v194 = NativeSupport.raw(a1, 3, Object.class, 0, v131);
                v194[0] = v113;
                v194[1] = "\u00c6";
                v194[2] = v142;
                if (InternalUtil.class == 0) {
                    // goto LABEL_148;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_148;
                }
                v209 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_148;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_148;
                }
                v209 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_148;
                }
                v200 = NewGlobalRef(v209);
                v209 = sub_46EF4360ED20(a1, 42057, v200);
                // label LABEL_107:
                v99 = env;
                v100 = NativeSupport.raw(a1, 3, Object.class, 0);
                v100[0] = v156;
                v106 = Long.valueOf();
                v100[1] = v106;
                v107 = Long.valueOf();
                v100[2] = v107;
                v111 = InternalUtil.invokeSpread();
                if (v111 != 0) {
                    Throw();
                    // goto LABEL_123;
                }
                v192 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_123;
                v114 = NativeSupport.raw(a1);
                // label LABEL_150:
                v97 = env;
                if ((NativeSupport.raw(a1, v114, Pl.class)) != 0) {
                    // goto LABEL_153;
                }
                // label LABEL_172:
                Throw(v114);
                // goto LABEL_168;
                // label LABEL_171:
                NativeSupport.raw(a1);
                // goto LABEL_172;
                // label LABEL_123:
                v114 = NativeSupport.exceptionOccurred();
                // goto LABEL_150;
                // label LABEL_149:
                v114 = NativeSupport.raw(a1);
                // goto LABEL_150;
                v143 = NativeSupport.raw(a1);
                // goto LABEL_215;
                // goto LABEL_168;
            }
        }
        // label LABEL_165:
        // label LABEL_166:
        // label LABEL_168:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3ae95520  ((JLa/ff;)Z)
    // lift confidence: low
    private boolean lambda$pearlCheck$1(long arg0, ff arg1) {
            long v11;
            long v16;
            long v17;
            long v21;
            byte v22;
            long v24;
            long v30;
            long v31;
            long v35;
            long v37;
            long v42;
            long v43;
            long v45;
            long v48;
            long v54;
            long v56;
            long v59;
            long v65;
            long v68;
            long v70;
            long v76;
            long v78;
            long v80;
            long v83;
            long v88;
            long v94;
            long v97;
            long v105;
            long v107;
            long v111;
            long v113;
            long v115;
            long v118;
            long v123;
            long v129;
            long v135;
            long v138;
            long v140;
            long v144;
            long v148;
            long v151;
            long v156;
            long v157;
            long v161;
            long v163;
            long v168;
            long v169;
            long v175;
            long v181;
            long v188;
            long v198;
            long v200;
            long v204;
            long v208;
            long v213;
            long v214;
            long v218;
            long v220;
            long v226;
            long v231;
            long v240;
            long v242;
            long v246;
            long v249;
            long v254;
            long v255;
            long v260;
            long v262;
            long v263;
            long v269;
            long v271;
            long v275;
            long v279;
            long v281;
            long v284;
            long v286;
            long v292;
            long v294;
            long v295;
            long v301;
            long v302;
            long v307;
            long v310;
            long v312;
            long v318;
            long v322;
            long v328;
            long v331;
            long v333;
            long v339;
            long v342;
            long v348;
            long v349;
            long v355;
            long v357;
            long v363;
            long v367;
            long v373;
            long v376;
            long v378;
            long v384;
            long v387;
            long v393;
            long v394;
            long v399;
            long v402;
            long v405;
            long v410;
            long v413;
            long v416;
            long v425;
            long v427;
            long v431;
            long v433;
            long v435;
            long v438;
            long v443;
            long v449;
            long v457;
            long v459;
            long v463;
            long v465;
            long v467;
            long v473;
            long v481;
            long v488;
            long v491;
            long v493;
            long v499;
            long v503;
            long v509;
            long v510;
            long v514;
            long v517;
            long v520;
            long v522;
            long v529;
            long v536;
            long v541;
            long v544;
            long v546;
            long v554;
            long v555;
            long v558;
            long v564;
            long v565;
            long v569;
            long v571;
            long v572;
            byte v574;
            long v646;
            long v649;
            long v651;
            long v658;
            long v664;
            long v665;
            long v666;
            long v667;

        if (((int)(NativeSupport.raw(42045, v664))) == 0) {
            v45 = Object.lookup();
            v48 = new Class[3];
            v48[0] = MethodHandles.Lookup.class;
            v48[1] = String.class;
            v54 = env;
            NativeSupport.raw(a1, v48, 2, MethodType.class);
            v56 = MethodType.methodType();
            v666 = v45.findStatic();
            return false;
            v59 = new Class[2];
            v65 = GetStaticObjectField(Long.class);
            v59[0] = v65;
            v59[1] = Long.TYPE;
            v68 = MethodType.methodType();
            v70 = new Object[3];
            v70[0] = v45;
            v70[1] = "\u00c6";
            v70[2] = v68;
            v664 = InternalUtil.invokeMethodHandle();
            v664 = InternalUtil.spreadOf();
            v76 = NewGlobalRef(v664);
            v664 = sub_46EF4360ED20(a1, 42045, v76);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        v22 = NativeSupport.raw(42047, v664);
        if (v22 == 0) {
            v78 = Object.lookup();
            return false;
            v80 = new Class[3];
            v83 = env;
            NativeSupport.raw(a1, v80, 0, MethodHandles.Lookup.class);
            v80[1] = String.class;
            v80[2] = MethodType.class;
            v88 = MethodType.methodType();
            v78.findStatic();
            v94 = new Class[3];
            v97 = env;
            NativeSupport.raw(a1, v94, 0, Object.class);
            v94[1] = Long.TYPE;
            v94[2] = Long.TYPE;
            v105 = MethodType.methodType();
            v107 = new Object[3];
            v107[0] = v78;
            v107[1] = "\u00c6";
            v107[2] = v105;
            v664 = InternalUtil.invokeMethodHandle();
            v664 = InternalUtil.spreadOf();
            v111 = NewGlobalRef(v664);
            v664 = sub_46EF4360ED20(a1, 42047, v111);
        }
        v24 = new Object[3];
        v24[0] = arg1;
        v30 = Long.valueOf();
        v24[1] = v30;
        v31 = Long.valueOf();
        v24[2] = v31;
        v35 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(42048, v664))) == 0) {
            v113 = Object.lookup();
            return false;
            v115 = new Class[3];
            v118 = env;
            NativeSupport.raw(a1, v115, 0, MethodHandles.Lookup.class);
            v115[1] = String.class;
            v115[2] = MethodType.class;
            v123 = MethodType.methodType();
            v113.findStatic();
            v129 = new Class[2];
            v135 = GetStaticObjectField(Long.class);
            v129[0] = v135;
            v129[1] = Long.TYPE;
            v138 = MethodType.methodType();
            v140 = new Object[3];
            v140[0] = v113;
            v140[1] = "\u00db";
            v140[2] = v138;
            v664 = InternalUtil.invokeMethodHandle();
            v664 = InternalUtil.spreadOf();
            v144 = NewGlobalRef(v664);
            v664 = sub_46EF4360ED20(a1, 42048, v144);
        }
        v37 = new Object[2];
        v42 = Long.valueOf();
        v37[0] = v42;
        v43 = Long.valueOf();
        v37[1] = v43;
        v148 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(42049, v664))) == 0) {
            v666 = Object.lookup();
            return false;
            v402 = new Class[3];
            v405 = env;
            NativeSupport.raw(a1, v402, 0, MethodHandles.Lookup.class);
            v402[1] = String.class;
            v402[2] = MethodType.class;
            v410 = MethodType.methodType();
            return false;
            v667 = v666.findStatic();
            v413 = new Class[4];
            v413[0] = Object.class;
            v416 = env;
            NativeSupport.raw(a1, v413, 1, Object.class);
            v413[2] = Long.TYPE;
            v413[3] = Long.TYPE;
            v425 = MethodType.methodType();
            v427 = new Object[3];
            v427[0] = v666;
            v427[1] = "r";
            v427[2] = v425;
            v664 = InternalUtil.invokeMethodHandle();
            v664 = InternalUtil.spreadOf();
            v431 = NewGlobalRef(v664);
            v664 = sub_46EF4360ED20(a1, 42049, v431);
        }
        v151 = new Object[4];
        v151[0] = v35;
        v151[1] = v148;
        v156 = Long.valueOf();
        v151[2] = v156;
        v157 = Long.valueOf();
        v151[3] = v157;
        v161 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(42050, v664))) == 0) {
            v433 = Object.lookup();
            return false;
            v435 = new Class[3];
            v438 = env;
            NativeSupport.raw(a1, v435, 0, MethodHandles.Lookup.class);
            v435[1] = String.class;
            v435[2] = MethodType.class;
            v443 = MethodType.methodType();
            v665 = v433.findStatic();
            v449 = new Class[2];
            v449[0] = Long.TYPE;
            v449[1] = Long.TYPE;
            v457 = MethodType.methodType();
            v459 = new Object[3];
            v459[0] = v433;
            v459[1] = "\u00db";
            v459[2] = v457;
            v664 = InternalUtil.invokeMethodHandle();
            v664 = InternalUtil.spreadOf();
            v463 = NewGlobalRef(v664);
            v664 = sub_46EF4360ED20(a1, 42050, v463);
        }
        v163 = new Object[2];
        v168 = Long.valueOf();
        v163[0] = v168;
        v169 = Long.valueOf();
        v163[1] = v169;
        v666 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(42051, v664))) == 0) {
            v665 = Object.lookup();
            return false;
            v175 = new Class[3];
            v175[0] = MethodHandles.Lookup.class;
            v175[1] = String.class;
            v175[2] = MethodType.class;
            v181 = MethodType.methodType();
            v665 = v665.findStatic();
            v188 = new Class[4];
            v188[0] = Object.class;
            v188[1] = Object.class;
            v188[2] = Long.TYPE;
            v188[3] = Long.TYPE;
            v198 = MethodType.methodType();
            v200 = new Object[3];
            v200[0] = v665;
            v200[1] = "r";
            v200[2] = v198;
            v664 = InternalUtil.invokeMethodHandle();
            v664 = InternalUtil.spreadOf();
            v204 = NewGlobalRef(v664);
            v664 = sub_46EF4360ED20(a1, 42051, v204);
        }
        v208 = new Object[4];
        v208[0] = v161;
        v208[1] = v666;
        v213 = Long.valueOf();
        v208[2] = v213;
        v214 = Long.valueOf();
        v208[3] = v214;
        v665 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(42052, v664))) == 0) {
            v218 = Object.lookup();
            return false;
            v220 = new Class[3];
            v220[0] = MethodHandles.Lookup.class;
            v220[1] = String.class;
            v220[2] = MethodType.class;
            v226 = MethodType.methodType();
            return false;
            v667 = v218.findStatic();
            return false;
            v231 = new Class[3];
            v231[0] = Object.class;
            v231[1] = Long.TYPE;
            v231[2] = Long.TYPE;
            v240 = MethodType.methodType();
            v242 = new Object[3];
            v242[0] = v218;
            v242[1] = "\u00c6";
            v242[2] = v240;
            v664 = InternalUtil.invokeMethodHandle();
            v664 = InternalUtil.spreadOf();
            v246 = NewGlobalRef(v664);
            v664 = sub_46EF4360ED20(a1, 42052, v246);
        }
        v249 = new Object[3];
        v249[0] = v665;
        v254 = Long.valueOf();
        v249[1] = v254;
        v255 = Long.valueOf();
        v249[2] = v255;
        v666 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(42053, v664))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_461;
            }
            if (lookup == 0) {
                // goto LABEL_461;
            }
            v260 = Object.lookup();
            // goto LABEL_461;
            v262 = env;
            if (Class.class == 0) {
                // goto LABEL_452;
            }
            v263 = NativeSupport.raw(a1, 3, Class.class, 0);
            v262 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_452;
            }
            NativeSupport.raw(a1, v263, 0, MethodHandles.Lookup.class);
            v262 = env;
            if (String.class == 0) {
                // goto LABEL_452;
            }
            NativeSupport.raw(a1, v263, 1, String.class);
            v262 = env;
            if (MethodType.class == 0) {
                // goto LABEL_452;
            }
            NativeSupport.raw(a1, v263, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_461;
            }
            v269 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_461;
            }
            // goto LABEL_461;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_461;
            }
            v271 = env;
            if (self.findStatic == 0) {
                // goto LABEL_453;
            }
            v646 = NativeSupport.raw(a1, "c");
            v665 = v260.findStatic();
            // goto LABEL_461;
            v262 = env;
            if (Class.class == 0) {
                // goto LABEL_452;
            }
            v275 = NativeSupport.raw(a1, 2, Class.class, 0, v646, v269, MethodHandles.Lookup.class);
            if (Long.class == 0) {
                // goto LABEL_461;
            }
            v279 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_455;
            }
            v281 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v275[0] = v281;
            v275[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_461;
            }
            v284 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_461;
            }
            v262 = env;
            if (Object.class == 0) {
                // goto LABEL_452;
            }
            v286 = NativeSupport.raw(a1, 3, Object.class, 0, v275);
            v286[0] = v260;
            v286[1] = "\u00db";
            v286[2] = v284;
            if (InternalUtil.class == 0) {
                // goto LABEL_461;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_461;
            }
            v664 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_461;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_461;
            }
            v664 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_461;
            }
            v292 = NewGlobalRef(v664);
            v664 = sub_46EF4360ED20(a1, 42053, v292);
        }
        v294 = env;
        if (Object.class == 0) {
            // goto LABEL_479;
        }
        v295 = NativeSupport.raw(a1, 2, Object.class, 0, v249);
        if (Long.class == 0) {
            // goto LABEL_492;
        }
        if (Long.class == 0) {
            // goto LABEL_492;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_492;
        }
        v301 = Long.valueOf();
        v295[0] = v301;
        if (NativeSupport.hasException()) {
            // goto LABEL_461;
        }
        v302 = Long.valueOf();
        v295[1] = v302;
        if (NativeSupport.hasException()) {
            // goto LABEL_461;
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
        v665 = InternalUtil.invokeSpread();
        v307 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_327;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_461;
        }
        if (((int)(NativeSupport.raw(42055, v664))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_461;
            }
            if (lookup == 0) {
                // goto LABEL_461;
            }
            v310 = Object.lookup();
            // goto LABEL_461;
            v262 = env;
            if (Class.class == 0) {
                // goto LABEL_452;
            }
            v312 = NativeSupport.raw(a1, 3, Class.class, 0);
            v262 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_452;
            }
            NativeSupport.raw(a1, v312, 0, MethodHandles.Lookup.class);
            v262 = env;
            if (String.class == 0) {
                // goto LABEL_452;
            }
            NativeSupport.raw(a1, v312, 1, String.class);
            v262 = env;
            if (MethodType.class == 0) {
                // goto LABEL_452;
            }
            NativeSupport.raw(a1, v312, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_461;
            }
            v318 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_461;
            }
            // goto LABEL_461;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_461;
            }
            v271 = env;
            if (self.findStatic == 0) {
                // goto LABEL_453;
            }
            v649 = NativeSupport.raw(a1, "c");
            v667 = v310.findStatic();
            // goto LABEL_461;
            v262 = env;
            if (Class.class == 0) {
                // goto LABEL_452;
            }
            v322 = NativeSupport.raw(a1, 3, Class.class, 0, v649, v318, MethodHandles.Lookup.class);
            v262 = env;
            if (Object.class == 0) {
                // goto LABEL_452;
            }
            NativeSupport.raw(a1, v322, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_461;
            }
            v279 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_455;
            }
            v328 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v322[1] = v328;
            v322[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_461;
            }
            v331 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_461;
            }
            v262 = env;
            if (Object.class == 0) {
                // goto LABEL_452;
            }
            v333 = NativeSupport.raw(a1, 3, Object.class, 0, v322);
            v333[0] = v310;
            v333[1] = "r";
            v333[2] = v331;
            if (InternalUtil.class == 0) {
                // goto LABEL_461;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_461;
            }
            v664 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_461;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_461;
            }
            v664 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_461;
            }
            v339 = NewGlobalRef(v664);
            v664 = sub_46EF4360ED20(a1, 42055, v339);
        }
        v294 = env;
        if (Object.class == 0) {
            // goto LABEL_479;
        }
        v342 = NativeSupport.raw(a1, 3, Object.class, 0, v295);
        v342[0] = v665;
        if (Long.class == 0) {
            // goto LABEL_492;
        }
        if (Long.class == 0) {
            // goto LABEL_492;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_492;
        }
        v348 = Long.valueOf();
        v342[1] = v348;
        if (NativeSupport.hasException()) {
            // goto LABEL_461;
        }
        v349 = Long.valueOf();
        v342[2] = v349;
        if (NativeSupport.hasException()) {
            // goto LABEL_461;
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
        v665 = InternalUtil.invokeSpread();
        v307 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_327:
            v399 = NativeSupport.raw(a1);
            // label LABEL_462:
            v554 = env;
            if ((NativeSupport.raw(a1, v399, Pl.class)) == 0) {
                // goto LABEL_466;
            }
            // goto LABEL_496;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_461;
        }
        if (((int)(NativeSupport.raw(42060, v664))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_461;
            }
            if (lookup == 0) {
                // goto LABEL_461;
            }
            v355 = Object.lookup();
            // goto LABEL_461;
            v262 = env;
            if (Class.class == 0) {
                // goto LABEL_452;
            }
            v357 = NativeSupport.raw(a1, 3, Class.class, 0);
            v262 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_452;
            }
            NativeSupport.raw(a1, v357, 0, MethodHandles.Lookup.class);
            v262 = env;
            if (String.class == 0) {
                // goto LABEL_452;
            }
            NativeSupport.raw(a1, v357, 1, String.class);
            v262 = env;
            if (MethodType.class == 0) {
                // goto LABEL_452;
            }
            NativeSupport.raw(a1, v357, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_461;
            }
            v363 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_461;
            }
            // goto LABEL_461;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_461;
            }
            v271 = env;
            if (self.findStatic == 0) {
                // goto LABEL_453;
            }
            v651 = NativeSupport.raw(a1, "c");
            v667 = v355.findStatic();
            // goto LABEL_461;
            v262 = env;
            if (Class.class == 0) {
                // goto LABEL_452;
            }
            v367 = NativeSupport.raw(a1, 3, Class.class, 0, v651, v363, MethodHandles.Lookup.class);
            v262 = env;
            if (Object.class == 0) {
                // goto LABEL_452;
            }
            NativeSupport.raw(a1, v367, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_461;
            }
            v279 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_455;
            }
            v373 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v367[1] = v373;
            v367[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_461;
            }
            v376 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_461;
            }
            v262 = env;
            if (Object.class == 0) {
                // goto LABEL_452;
            }
            v378 = NativeSupport.raw(a1, 3, Object.class, 0, v367);
            v378[0] = v355;
            v378[1] = "r";
            v378[2] = v376;
            if (InternalUtil.class == 0) {
                // goto LABEL_461;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_461;
            }
            v664 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_461;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_461;
            }
            v664 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_461;
            }
            v384 = NewGlobalRef(v664);
            v664 = sub_46EF4360ED20(a1, 42060, v384);
        }
        v294 = env;
        if (Object.class == 0) {
            // goto LABEL_479;
        }
        v387 = NativeSupport.raw(a1, 3, Object.class, 0, v342);
        v387[0] = v665;
        if (Long.class == 0) {
            // goto LABEL_492;
        }
        if (Long.class == 0) {
            // goto LABEL_492;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_492;
        }
        v393 = Long.valueOf();
        v387[1] = v393;
        if (NativeSupport.hasException()) {
            // goto LABEL_461;
        }
        v394 = Long.valueOf();
        v387[2] = v394;
        if (NativeSupport.hasException()) {
            // goto LABEL_461;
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
        v665 = InternalUtil.invokeSpread();
        v307 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_327;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_461;
        }
        if (((int)(NativeSupport.raw(42063, v664))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_461;
            }
            if (lookup == 0) {
                // goto LABEL_461;
            }
            v465 = Object.lookup();
            // goto LABEL_461;
            v262 = env;
            if (Class.class == 0) {
                // goto LABEL_452;
            }
            v467 = NativeSupport.raw(a1, 3, Class.class, 0);
            v262 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_452;
            }
            NativeSupport.raw(a1, v467, 0, MethodHandles.Lookup.class);
            v262 = env;
            if (String.class == 0) {
                // goto LABEL_452;
            }
            NativeSupport.raw(a1, v467, 1, String.class);
            v262 = env;
            if (MethodType.class == 0) {
                // goto LABEL_452;
            }
            NativeSupport.raw(a1, v467, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_461;
            }
            v473 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_461;
            }
            // goto LABEL_461;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_461;
            }
            v271 = env;
            if (self.findStatic == 0) {
                // goto LABEL_453;
            }
            NativeSupport.raw(a1, "c");
            v667 = v465.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_461;
            }
            if (Double.class == 0) {
                // goto LABEL_461;
            }
            v279 = env;
            if (Double.TYPE == 0) {
                // goto LABEL_455;
            }
            NativeSupport.raw(a1, Double.class, Double.TYPE);
            v262 = env;
            if (Class.class == 0) {
                // goto LABEL_452;
            }
            v481 = NativeSupport.raw(a1, 4, Class.class, 0);
            v262 = env;
            if (Object.class == 0) {
                // goto LABEL_452;
            }
            NativeSupport.raw(a1, v481, 0, Object.class);
            v481[1] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_461;
            }
            v279 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_455;
            }
            v488 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v481[2] = v488;
            v481[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_461;
            }
            v491 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_461;
            }
            v262 = env;
            if (Object.class == 0) {
                // goto LABEL_452;
            }
            v493 = NativeSupport.raw(a1, 3, Object.class, 0, v481, v473);
            v493[0] = v465;
            v493[1] = "\u00c6";
            v493[2] = v491;
            if (InternalUtil.class == 0) {
                // goto LABEL_461;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_461;
            }
            v664 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_461;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_461;
            }
            v664 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_461;
            }
            v499 = NewGlobalRef(v664);
            v664 = sub_46EF4360ED20(a1, 42063, v499);
        }
        v294 = env;
        if (Object.class == 0) {
            // goto LABEL_479;
        }
        v503 = NativeSupport.raw(a1, 4, Object.class, 0, v387);
        v503[0] = v666;
        v503[1] = v665;
        if (Long.class == 0) {
            // goto LABEL_492;
        }
        if (Long.class == 0) {
            // goto LABEL_492;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_492;
        }
        v509 = Long.valueOf();
        v503[2] = v509;
        if (NativeSupport.hasException()) {
            // goto LABEL_461;
        }
        v510 = Long.valueOf();
        v503[3] = v510;
        if (NativeSupport.hasException()) {
            // goto LABEL_461;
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
        v514 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_461;
        }
        if (Double.class == 0) {
            // goto LABEL_492;
        }
        if (self.doubleValue == 0) {
            // goto LABEL_492;
        }
        v514.doubleValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_461;
        }
        if (self == 0) {
            v517 = env;
            if (NullPointerException.class == 0) {
                // goto LABEL_493;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            if (NativeSupport.hasException()) {
                // goto LABEL_461;
            }
        }
        if (hW.class == 0) {
            // label LABEL_492:
            v572 = NativeSupport.exceptionOccurred();
            // goto LABEL_494;
        }
        v517 = env;
        v666 = NativeSupport.raw(a1, self, self.g);
        if (NativeSupport.hasException()) {
            // goto LABEL_461;
        }
        if (((int)(NativeSupport.raw(42067, v664))) != 0) {
            // goto LABEL_468;
        }
        if (Object.class == 0) {
            // goto LABEL_492;
        }
        if (lookup == 0) {
            // goto LABEL_492;
        }
        v520 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_461;
        }
        // goto LABEL_492;
        v294 = env;
        if (Class.class == 0) {
            // goto LABEL_479;
        }
        v522 = NativeSupport.raw(a1, 3, Class.class, 0);
        v262 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_452;
        }
        NativeSupport.raw(a1, v522, 0, MethodHandles.Lookup.class);
        v262 = env;
        if (String.class == 0) {
            // goto LABEL_452;
        }
        NativeSupport.raw(a1, v522, 1, String.class);
        v262 = env;
        if (MethodType.class == 0) {
            // goto LABEL_452;
        }
        NativeSupport.raw(a1, v522, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_461;
        }
        v529 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_461;
        }
        // goto LABEL_461;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_461;
        }
        v271 = env;
        v658 = NativeSupport.raw(a1, "c");
        v665 = v520.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_461;
        }
        if (Object.class == 0) {
            // goto LABEL_461;
        }
        v262 = env;
        if (Class.class == 0) {
            // goto LABEL_452;
        }
        v536 = NativeSupport.raw(a1, 3, Class.class, 0, v658, v529, MethodHandles.Lookup.class);
        v536[0] = Object.class;
        if (Long.class == 0) {
            // goto LABEL_461;
        }
        v279 = env;
        v541 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v536[1] = v541;
        v536[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_461;
        }
        v544 = MethodType.methodType();
        v262 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_452:
            v399 = NativeSupport.raw(a1);
            // goto LABEL_462;
        }
        v546 = NativeSupport.raw(a1, 3, Object.class, 0, v536);
        v546[0] = v520;
        v546[1] = "r";
        v546[2] = v544;
        // label LABEL_461:
        v399 = NativeSupport.exceptionOccurred();
        // goto LABEL_462;
        v555 = NewGlobalRef(v664);
        v664 = sub_46EF4360ED20(a1, 42067, v555);
        // label LABEL_468:
        v294 = env;
        v558 = NativeSupport.raw(a1, 3, Object.class, 0);
        v558[0] = v666;
        if (Long.class == 0) {
            // goto LABEL_492;
        }
        if (Long.class == 0) {
            // goto LABEL_492;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_492;
        }
        v564 = Long.valueOf();
        v558[1] = v564;
        if (NativeSupport.hasException()) {
            // goto LABEL_492;
        }
        v565 = Long.valueOf();
        v558[2] = v565;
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
        v569 = InternalUtil.invokeSpread();
        v571 = env;
        if (NativeSupport.hasException()) {
            v572 = NativeSupport.raw(a1);
            // goto LABEL_494;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_492;
        }
        v517 = env;
        v574 = NativeSupport.raw(a1, v569, Double.class);
        if (v574 != 0) {
            if (Double.class == 0) {
                // goto LABEL_492;
            }
            if (self.doubleValue == 0) {
                // goto LABEL_492;
            }
            if (v569 != 0) {
                v569.doubleValue();
                return false;
                // goto LABEL_492;
            }
        }
        v517 = env;
        NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
        // goto LABEL_492;
        // goto LABEL_493;
        // label LABEL_479:
        v572 = NativeSupport.raw(a1);
        // goto LABEL_494;
        // label LABEL_455:
        v399 = NativeSupport.raw(a1);
        // goto LABEL_462;
        // label LABEL_453:
        v399 = NativeSupport.raw(a1);
        // goto LABEL_462;
    }

    // native EA: 0x46ef3ae9c760  ((JLa/ff;)Z)
    // lift confidence: low
    private static boolean lambda$pearlCheck$0(long arg0, ff arg1) {
            long v10;
            long v15;
            long v16;
            long v20;
            long v22;
            long v28;
            long v29;
            long v33;
            byte v35;
            long v39;
            long v42;
            long v50;
            long v54;
            long v60;
            long v63;
            long v65;
            long v71;
            long v73;
            long v75;
            long v78;
            long v83;
            long v89;
            long v92;
            long v100;
            long v102;
            long v106;
            long v112;
            long v114;
            long v117;
            long v118;
            long v124;
            long v125;
            long v129;
            long v131;
            long v132;
            long v134;
            long v136;
            long v142;
            long v143;
            long v147;
            long v148;
            byte v152;
            long v154;
            long v156;
            long v158;
            long v165;
            long v170;
            long v173;
            long v181;
            long v183;
            long v189;
            long v191;
            long v194;
            long v198;
            long v200;
            long v205;
            long v206;
            long v211;
            long v213;
            long v217;
            long v218;
            long v221;
            long v227;
            long v228;
            long v232;
            long v236;
            long v238;
            long v245;
            long v250;
            long v253;
            long v261;
            long v263;
            long v269;
            long v271;
            long v273;
            long v279;
            long v288;
            long v293;
            long v295;

        if (((int)(NativeSupport.raw(42062, v293))) == 0) {
            v39 = Object.lookup();
            v42 = new Class[3];
            v42[0] = MethodHandles.Lookup.class;
            v42[1] = String.class;
            v42[2] = MethodType.class;
            v50 = MethodType.methodType();
            v295 = v39.findStatic();
            return false;
            v54 = new Class[2];
            v60 = GetStaticObjectField(Long.class);
            v54[0] = v60;
            v54[1] = Long.TYPE;
            v63 = MethodType.methodType();
            v65 = new Object[3];
            v65[0] = v39;
            v65[1] = "\u00c6";
            v65[2] = v63;
            v293 = InternalUtil.invokeMethodHandle();
            v293 = InternalUtil.spreadOf();
            v71 = NewGlobalRef(v293);
            v293 = sub_46EF4360ED20(a1, 42062, v71);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        v20 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(42065, v293))) == 0) {
            v73 = Object.lookup();
            return false;
            v75 = new Class[3];
            v78 = env;
            NativeSupport.raw(a1, v75, 0, MethodHandles.Lookup.class);
            v75[1] = String.class;
            v75[2] = MethodType.class;
            v83 = MethodType.methodType();
            v73.findStatic();
            return false;
            v89 = new Class[3];
            v92 = env;
            NativeSupport.raw(a1, v89, 0, Object.class);
            v89[1] = Long.TYPE;
            v89[2] = Long.TYPE;
            v100 = MethodType.methodType();
            v102 = new Object[3];
            v102[0] = v73;
            v102[1] = "r";
            v102[2] = v100;
            v293 = InternalUtil.invokeMethodHandle();
            v293 = InternalUtil.spreadOf();
            v106 = NewGlobalRef(v293);
            v293 = sub_46EF4360ED20(a1, 42065, v106);
        }
        v22 = new Object[3];
        v22[0] = arg1;
        v28 = Long.valueOf();
        v22[1] = v28;
        v29 = Long.valueOf();
        v22[2] = v29;
        v33 = InternalUtil.invokeSpread();
        if (v20 != 0) {
            // goto LABEL_26;
        }
        if ((v33 == 0) || ((v33 instanceof CEs) == 0)) {
            return false;
        }
        // label LABEL_26:
        v35 = v33 instanceof CEs;
        if (v35 != 0) {
            if (v33 != 0) {
                v33 instanceof z1;
            }
            return false;
            v112 = NativeSupport.exceptionOccurred();
            v134 = env;
            if ((NativeSupport.raw(a1, v112, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(42072, v293))) == 0) {
                    v156 = Object.lookup();
                    return false;
                    v158 = new Class[3];
                    v158[0] = MethodHandles.Lookup.class;
                    v158[1] = String.class;
                    v158[2] = MethodType.class;
                    v165 = MethodType.methodType();
                    return false;
                    v156.findStatic();
                    return false;
                    v170 = new Class[3];
                    v173 = env;
                    NativeSupport.raw(a1, v170, 0, Object.class);
                    v170[1] = Long.TYPE;
                    v170[2] = Long.TYPE;
                    v181 = MethodType.methodType();
                    v183 = new Object[3];
                    v183[0] = v156;
                    v183[1] = "\u00c6";
                    v183[2] = v181;
                    v293 = InternalUtil.invokeMethodHandle();
                    v293 = InternalUtil.spreadOf();
                    v189 = NewGlobalRef(v293);
                    v293 = sub_46EF4360ED20(a1, 42072, v189);
                }
                v136 = new Object[3];
                v136[0] = v112;
                v142 = Long.valueOf();
                v136[1] = v142;
                v143 = Long.valueOf();
                v136[2] = v143;
                v147 = InternalUtil.invokeSpread();
                if (v147 != 0) {
                    // goto LABEL_224;
                }
                // label LABEL_90:
                return false;
            }
            // label LABEL_190:
            v232 = env;
            // label LABEL_191:
            NativeSupport.raw(a1, v112);
            return false;
            // label LABEL_189:
            NativeSupport.raw(a1);
            // goto LABEL_190;
        }
        // label LABEL_89:
        // goto LABEL_90;
        v112 = NativeSupport.exceptionOccurred();
        v114 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_190;
        }
        if ((NativeSupport.raw(a1, v112, Pl.class)) == 0) {
            v148 = env;
            // label LABEL_121:
            v152 = NativeSupport.raw(a1, v112, Pl.class);
            // label LABEL_176:
            if (v152 == 0) {
                // goto LABEL_190;
            }
            if (((int)(NativeSupport.raw(42069, v293))) == 0) {
                v236 = Object.lookup();
                return false;
                v238 = new Class[3];
                v238[0] = MethodHandles.Lookup.class;
                v238[1] = String.class;
                v238[2] = MethodType.class;
                v245 = MethodType.methodType();
                return false;
                v236.findStatic();
                return false;
                v250 = new Class[3];
                v253 = env;
                NativeSupport.raw(a1, v250, 0, Object.class);
                v250[1] = Long.TYPE;
                v250[2] = Long.TYPE;
                v261 = MethodType.methodType();
                v263 = new Object[3];
                v263[0] = v236;
                v263[1] = "\u00c6";
                v263[2] = v261;
                v293 = InternalUtil.invokeMethodHandle();
                v293 = InternalUtil.spreadOf();
                v269 = NewGlobalRef(v293);
                v293 = sub_46EF4360ED20(a1, 42069, v269);
            }
            v221 = new Object[3];
            v221[0] = v112;
            v227 = Long.valueOf();
            v221[1] = v227;
            v228 = Long.valueOf();
            v221[2] = v228;
            v147 = InternalUtil.invokeSpread();
            if (v147 != 0) {
                // goto LABEL_224;
            }
            // goto LABEL_89;
        }
        if (((int)(NativeSupport.raw(42066, v293))) != 0) {
            // goto LABEL_94;
        }
        if (Object.class == 0) {
            // goto LABEL_125;
        }
        if (lookup == 0) {
            // goto LABEL_125;
        }
        v154 = Object.lookup();
        // goto LABEL_125;
        v117 = env;
        if (Class.class == 0) {
            // goto LABEL_173;
        }
        v191 = NativeSupport.raw(a1, 3, Class.class, 0);
        v117 = env;
        // label LABEL_173:
        v132 = NativeSupport.raw(a1);
        // goto LABEL_174;
        NativeSupport.raw(a1, v191, 2, v194);
        if (methodType == 0) {
            // goto LABEL_125;
        }
        v198 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_125;
        }
        // goto LABEL_125;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_125;
        }
        v200 = env;
        if (self.findStatic == 0) {
            v132 = NativeSupport.raw(a1);
            // goto LABEL_174;
        }
        v288 = NativeSupport.raw(a1, "c");
        v154.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_125;
        }
        if (Pl.class == 0) {
            v147 = NativeSupport.exceptionOccurred();
            // label LABEL_224:
            v232 = env;
            // goto LABEL_191;
        }
        v205 = env;
        v206 = NativeSupport.raw(a1, 3, Class.class, 0, v288, v198);
        v205 = env;
        NativeSupport.raw(a1, v206, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_172;
        }
        v211 = env;
        if (Long.TYPE == 0) {
            v218 = NativeSupport.raw(a1);
            // goto LABEL_241;
        }
        v213 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v206[1] = v213;
        v206[2] = Long.TYPE;
        // label LABEL_172:
        // label LABEL_241:
        v148 = env;
        // goto LABEL_121;
        v205 = env;
        v273 = NativeSupport.raw(a1, 3, Object.class, 0, v206);
        v273[0] = v154;
        v273[1] = "\u00c6";
        v273[2] = v217;
        v293 = InternalUtil.invokeMethodHandle();
        v293 = InternalUtil.spreadOf();
        v279 = NewGlobalRef(v293);
        v293 = sub_46EF4360ED20(a1, 42066, v279);
        // label LABEL_94:
        v117 = env;
        v118 = NativeSupport.raw(a1, 3, Object.class, 0, v22);
        v118[0] = v218;
        v124 = Long.valueOf();
        v118[1] = v124;
        v125 = Long.valueOf();
        v118[2] = v125;
        v129 = InternalUtil.invokeSpread();
        v131 = env;
        if (NativeSupport.hasException()) {
            v132 = NativeSupport.raw(a1);
            // label LABEL_174:
            v134 = env;
            if (Pl.class == 0) {
                // goto LABEL_189;
            }
            v152 = NativeSupport.raw(a1, v132, Pl.class);
            // goto LABEL_176;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (v129 != 0) {
                Throw(v129);
            } else {
                v271 = env;
                if (NullPointerException.class == 0) {
                    v132 = NativeSupport.raw(a1);
                    // goto LABEL_174;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_125:
        v132 = NativeSupport.exceptionOccurred();
        // goto LABEL_174;
        // goto LABEL_173;
        // goto LABEL_172;
        v218 = NativeSupport.raw(a1);
        // goto LABEL_241;
    }

    // native EA: 0x46ef3ae9f5b0  ((IILa/CEs;)Z)
    // lift confidence: low
    private static boolean lambda$swordCheck$0(int arg0, int arg1, CEs arg2) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v24;
            long v25;
            long v31;
            long v32;
            long v36;
            long v38;
            long v44;
            long v45;
            long v49;
            long v54;
            long v56;
            long v63;
            long v68;
            long v74;
            long v77;
            long v79;
            long v85;
            long v87;
            long v88;
            long v90;
            long v92;
            long v95;
            long v96;
            long v102;
            long v103;
            long v107;
            long v109;
            long v116;
            long v118;
            long v122;
            long v126;
            long v129;
            long v132;
            long v134;
            long v140;
            long v142;
            long v143;
            long v145;
            long v148;
            long v152;
            long v154;
            long v159;
            long v160;
            long v165;
            long v167;
            long v171;
            long v172;
            long v174;
            long v176;
            long v178;
            long v185;
            long v190;
            long v199;
            long v201;
            long v207;
            long v211;
            long v213;
            long v220;
            long v225;
            long v230;
            long v234;
            long v236;
            long v242;
            long v246;
            long v251;
            long v252;
            long v256;
            long v257;
            long v260;
            long v262;
            long v269;
            long v274;
            long v283;
            long v285;
            long v293;
            long v295;
            long v301;
            long v307;
            long v308;
            long v311;
            long v315;
            long v316;
            long v318;
            long v320;

        v318 = 32;
        v316 = arg1 | (((long)arg0) << 32);
        v9 = v316 ^ hW.a;
        if (((int)(NativeSupport.raw(42073, v315))) == 0) {
            v54 = Object.lookup();
            return false;
            v56 = new Class[3];
            v56[0] = MethodHandles.Lookup.class;
            v56[1] = String.class;
            v56[2] = MethodType.class;
            v63 = MethodType.methodType();
            v54.findStatic();
            return false;
            v68 = new Class[2];
            v74 = GetStaticObjectField(Long.class);
            v68[0] = v74;
            v68[1] = Long.TYPE;
            v77 = MethodType.methodType();
            v79 = new Object[3];
            v79[0] = v54;
            v79[1] = "\u00c6";
            v79[2] = v77;
            v315 = InternalUtil.invokeMethodHandle();
            v315 = InternalUtil.spreadOf();
            v85 = NewGlobalRef(v315);
            v315 = sub_46EF4360ED20(a1, 42073, v85);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (v21 != 0) {
            // label LABEL_16:
            if (((int)(NativeSupport.raw(42084, v315))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_74;
                }
                if (lookup == 0) {
                    // goto LABEL_74;
                }
                v87 = Object.lookup();
                // goto LABEL_74;
                v24 = env;
                if (Class.class == 0) {
                    // goto LABEL_207;
                }
                v109 = NativeSupport.raw(a1, 3, Class.class, 0);
                v24 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_207;
                }
                NativeSupport.raw(a1, v109, 0, MethodHandles.Lookup.class);
                v24 = env;
                if (String.class == 0) {
                    // goto LABEL_207;
                }
                NativeSupport.raw(a1, v109, 1, String.class);
                v24 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_207;
                }
                NativeSupport.raw(a1, v109, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_74;
                }
                v116 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_74;
                }
                // goto LABEL_74;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_74;
                }
                v118 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_254;
                }
                v307 = NativeSupport.raw(a1, "c");
                v320 = v87.findStatic();
                // goto LABEL_74;
                v24 = env;
                if (Class.class == 0) {
                    // goto LABEL_207;
                }
                v122 = NativeSupport.raw(a1, 2, Class.class, 0, v307, v116, MethodHandles.Lookup.class, v315);
                if (Long.class == 0) {
                    // goto LABEL_74;
                }
                v126 = env;
                if (Long.TYPE == 0) {
                    // label LABEL_258:
                    v88 = NativeSupport.raw(a1);
                    // label LABEL_208:
                    v174 = env;
                    if ((NativeSupport.raw(a1, v88, Pl.class)) != 0) {
                        if (((int)(NativeSupport.raw(42089, v315))) == 0) {
                            v260 = Object.lookup();
                            return false;
                            v262 = new Class[3];
                            v262[0] = MethodHandles.Lookup.class;
                            v262[1] = String.class;
                            v262[2] = MethodType.class;
                            v269 = MethodType.methodType();
                            return false;
                            v260.findStatic();
                            return false;
                            v274 = new Class[3];
                            v274[0] = Object.class;
                            v274[1] = Long.TYPE;
                            v274[2] = Long.TYPE;
                            v283 = MethodType.methodType();
                            v285 = new Object[3];
                            v285[0] = v260;
                            v285[1] = "\u00c6";
                            v285[2] = v283;
                            v315 = InternalUtil.invokeMethodHandle();
                            v315 = InternalUtil.spreadOf();
                            v207 = NewGlobalRef(v315);
                            // label LABEL_253:
                            v315 = sub_46EF4360ED20(a1, 42089, v207);
                        }
                        // label LABEL_211:
                        v246 = new Object[3];
                        v246[0] = v88;
                        v251 = Long.valueOf();
                        v246[1] = v251;
                        v252 = Long.valueOf();
                        v246[2] = v252;
                        v256 = InternalUtil.invokeSpread();
                        if (v256 == 0) {
                            return false;
                        }
                        v257 = env;
                        // label LABEL_224:
                        NativeSupport.raw(a1);
                        return false;
                    }
                    // label LABEL_223:
                    v257 = env;
                    // goto LABEL_224;
                    // label LABEL_222:
                    NativeSupport.raw(a1);
                    // goto LABEL_223;
                }
                v129 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v122[0] = v129;
                v122[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_74;
                }
                v132 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_74;
                }
                v24 = env;
                if (Object.class == 0) {
                    // goto LABEL_207;
                }
                v134 = NativeSupport.raw(a1, 3, Object.class, 0, v122);
                v134[0] = v87;
                v134[1] = "\u00db";
                v134[2] = v132;
                if (InternalUtil.class == 0) {
                    // goto LABEL_74;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_74;
                }
                v315 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_74;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_74;
                }
                v315 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_74;
                }
                v140 = NewGlobalRef(v315);
                v315 = sub_46EF4360ED20(a1, 42084, v140);
            }
            v24 = env;
            if (Object.class == 0) {
                // goto LABEL_207;
            }
            v25 = NativeSupport.raw(a1, 2, Object.class, 0, v11);
            if (Long.class == 0) {
                // goto LABEL_74;
            }
            if (Long.class == 0) {
                // goto LABEL_74;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_74;
            }
            v31 = Long.valueOf();
            v25[0] = v31;
            if (NativeSupport.hasException()) {
                // goto LABEL_74;
            }
            v32 = Long.valueOf();
            v25[1] = v32;
            if (NativeSupport.hasException()) {
                // goto LABEL_74;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_74;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_74;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_74;
            }
            v36 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_74;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_74;
            }
            if (((int)(NativeSupport.raw(42088, v315))) != 0) {
                // goto LABEL_29;
            }
            if (Object.class == 0) {
                // goto LABEL_74;
            }
            if (lookup == 0) {
                // goto LABEL_74;
            }
            v211 = Object.lookup();
            // goto LABEL_74;
            v24 = env;
            if (Class.class == 0) {
                // goto LABEL_207;
            }
            v213 = NativeSupport.raw(a1, 3, Class.class, 0);
            v24 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_207;
            }
            NativeSupport.raw(a1, v213, 0, MethodHandles.Lookup.class);
            v24 = env;
            if (String.class == 0) {
                // goto LABEL_207;
            }
            NativeSupport.raw(a1, v213, 1, String.class);
            v24 = env;
            if (MethodType.class == 0) {
                // goto LABEL_207;
            }
            NativeSupport.raw(a1, v213, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_74;
            }
            v220 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_74;
            }
            // goto LABEL_74;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_74;
            }
            v118 = env;
            v311 = NativeSupport.raw(a1, "c");
            v211.findStatic();
            // goto LABEL_74;
            v24 = env;
            if (Class.class == 0) {
                // goto LABEL_207;
            }
            v225 = NativeSupport.raw(a1, 3, Class.class, 0, v311, v220, MethodHandles.Lookup.class);
            v24 = env;
            if (Object.class == 0) {
                // goto LABEL_207;
            }
            NativeSupport.raw(a1, v225, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_74;
            }
            v126 = env;
            v230 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v225[1] = v230;
            v225[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_74;
            }
            v234 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_74;
            }
            v24 = env;
            if (Object.class == 0) {
                // goto LABEL_207;
            }
            v236 = NativeSupport.raw(a1, 3, Object.class, 0, v225);
            v236[0] = v211;
            v236[1] = "r";
            v236[2] = v234;
            if (InternalUtil.class == 0) {
                // goto LABEL_74;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_74;
            }
            v315 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_74;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_74;
            }
            v315 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_74;
            }
            v242 = NewGlobalRef(v315);
            v315 = sub_46EF4360ED20(a1, 42088, v242);
            // label LABEL_29:
            v24 = env;
            v38 = NativeSupport.raw(a1, 3, Object.class, 0, v25);
            v38[0] = v36;
            v44 = Long.valueOf();
            v38[1] = v44;
            v45 = Long.valueOf();
            v38[2] = v45;
            v49 = InternalUtil.invokeSpread();
            v24 = env;
            v316 = NativeSupport.raw(a1, F7.class, F7.Q, v256);
            return false;
            // goto LABEL_74;
            // goto LABEL_207;
            // label LABEL_74:
            v88 = NativeSupport.exceptionOccurred();
            // goto LABEL_208;
            // label LABEL_207:
            v88 = NativeSupport.raw(a1);
            // goto LABEL_208;
            // goto LABEL_258;
            // label LABEL_254:
            v88 = NativeSupport.raw(a1);
            // goto LABEL_208;
        }
        if ((v316 != 0) && ((v316 instanceof z1) != 0)) {
            return false;
        }
        // goto LABEL_16;
        v90 = NativeSupport.exceptionOccurred();
        v92 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v90, Pl.class)) == 0) {
                if ((v90 instanceof Pl) == 0) {
                    // goto LABEL_223;
                }
                // label LABEL_149:
                // label LABEL_150:
                if (((int)(NativeSupport.raw(42081, v315))) != 0) {
                    // goto LABEL_211;
                }
                v176 = Object.lookup();
                return false;
                v178 = new Class[3];
                v178[0] = MethodHandles.Lookup.class;
                v178[1] = String.class;
                v178[2] = MethodType.class;
                v185 = MethodType.methodType();
                return false;
                v176.findStatic();
                return false;
                v190 = new Class[3];
                v190[0] = Object.class;
                v190[1] = Long.TYPE;
                v190[2] = Long.TYPE;
                v199 = MethodType.methodType();
                v201 = new Object[3];
                v201[0] = v176;
                v201[1] = "\u00c6";
                v201[2] = v199;
                v315 = InternalUtil.invokeMethodHandle();
                v315 = InternalUtil.spreadOf();
                v207 = NewGlobalRef(v315);
                // goto LABEL_253;
            }
            if (((int)(NativeSupport.raw(42076, v315))) != 0) {
                // label LABEL_82:
                v95 = env;
                v96 = NativeSupport.raw(a1, 3, Object.class, 0, v11);
                v96[0] = v90;
                v102 = Long.valueOf();
                v96[1] = v102;
                v103 = Long.valueOf();
                v96[2] = v103;
                v107 = InternalUtil.invokeSpread();
                if (v107 != 0) {
                    Throw();
                } else {
                    v293 = env;
                    if (NullPointerException.class == 0) {
                        v143 = NativeSupport.raw(a1);
                        // goto LABEL_147;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                }
                // goto LABEL_126;
                // goto LABEL_146;
            }
            // label LABEL_126:
            v143 = NativeSupport.exceptionOccurred();
            // label LABEL_147:
            v174 = env;
            if (Pl.class == 0) {
                // goto LABEL_222;
            }
            if ((NativeSupport.raw(a1, v143, Pl.class)) == 0) {
                // goto LABEL_223;
            }
            // goto LABEL_149;
            v95 = env;
            if (Class.class == 0) {
                // goto LABEL_146;
            }
            v145 = NativeSupport.raw(a1, 3, Class.class, 0);
            v95 = env;
            // label LABEL_146:
            v143 = NativeSupport.raw(a1);
            // goto LABEL_147;
            NativeSupport.raw(a1, v145, 2, v148);
            if (methodType == 0) {
                // goto LABEL_126;
            }
            v152 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            // goto LABEL_126;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_126;
            }
            v154 = env;
            if (self.findStatic == 0) {
                v143 = NativeSupport.raw(a1);
                // goto LABEL_147;
            }
            v308 = NativeSupport.raw(a1, "c");
            v142.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_126;
            }
            v159 = env;
            v160 = NativeSupport.raw(a1, 3, Class.class, 0, v308, v152, MethodHandles.Lookup.class, v315);
            v159 = env;
            NativeSupport.raw(a1, v160, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_145;
            }
            v165 = env;
            if (Long.TYPE == 0) {
                v172 = NativeSupport.raw(a1);
                // goto LABEL_272;
            }
            v167 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v160[1] = v167;
            v160[2] = Long.TYPE;
            // label LABEL_145:
            // label LABEL_272:
            if ((v172 instanceof Pl) == 0) {
                v257 = env;
                // goto LABEL_224;
            }
            // goto LABEL_150;
            v159 = env;
            v295 = NativeSupport.raw(a1, 3, Object.class, 0, v160);
            v295[0] = v142;
            v295[1] = "\u00c6";
            v295[2] = v171;
            v315 = InternalUtil.invokeMethodHandle();
            v315 = InternalUtil.spreadOf();
            v301 = NewGlobalRef(v315);
            v315 = sub_46EF4360ED20(a1, 42076, v301);
            // goto LABEL_82;
            // goto LABEL_145;
            v172 = NativeSupport.raw(a1);
            // goto LABEL_272;
            NativeSupport.exceptionOccurred();
        } else {
            NativeSupport.raw(a1);
        }
        // goto LABEL_223;
    }

    // native EA: 0x46ef3aea2b80  ((SJLa/wX;)Z)
    // lift confidence: low
    private static boolean lambda$anchorCheck$1(short arg0, long arg1, wX arg2) {
            long v9;
            long v11;
            long v16;
            long v17;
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
            long v67;
            long v69;
            long v76;
            long v81;
            long v87;
            long v90;
            long v92;
            long v98;
            long v100;
            long v102;
            long v108;
            long v113;
            long v116;
            long v124;
            long v126;
            long v130;
            long v132;
            long v134;
            long v140;
            long v145;
            long v151;
            long v154;
            long v156;
            long v160;
            long v162;
            long v164;
            long v170;
            long v175;
            long v178;
            long v186;
            long v188;
            long v192;
            long v194;
            long v196;
            long v203;
            long v209;
            long v217;
            long v219;
            long v223;
            long v227;
            long v229;
            long v231;
            long v237;
            long v242;
            long v251;
            long v253;
            long v257;
            long v259;
            long v264;
            long v265;
            long v268;
            long v270;
            long v272;
            long v279;
            long v284;
            long v293;
            long v295;
            long v299;
            long v301;
            long v306;
            long v307;
            long v311;
            long v316;
            long v318;
            long v325;
            long v333;
            long v346;
            long v348;
            long v354;
            long v356;
            long v360;
            long v365;
            long v366;
            long v370;
            long v389;
            long v390;
            long v391;
            long v392;
            long v393;
            long v394;

        v394 = 16;
        v393 = arg1 & 0xFFFFFFFFFFFF;
        v392 = (((long)arg0) << 48) | (arg1 & 0xFFFFFFFFFFFF);
        v9 = v392 ^ hW.a;
        if (((int)(NativeSupport.raw(42074, v389))) == 0) {
            v67 = Object.lookup();
            return false;
            v69 = new Class[3];
            v69[0] = MethodHandles.Lookup.class;
            v69[1] = String.class;
            v69[2] = MethodType.class;
            v76 = MethodType.methodType();
            v390 = v67.findStatic();
            return false;
            v81 = new Class[2];
            v87 = GetStaticObjectField(Long.class);
            v81[0] = v87;
            v81[1] = Long.TYPE;
            v90 = MethodType.methodType();
            v92 = new Object[3];
            v92[0] = v67;
            v92[1] = "\u00db";
            v92[2] = v90;
            v389 = InternalUtil.invokeMethodHandle();
            v389 = InternalUtil.spreadOf();
            v98 = NewGlobalRef(v389);
            v389 = sub_46EF4360ED20(a1, 42074, v98);
        }
        v11 = new Object[2];
        v16 = Long.valueOf();
        v11[0] = v16;
        v17 = Long.valueOf();
        v11[1] = v17;
        v21 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(42075, v389))) == 0) {
            v100 = Object.lookup();
            return false;
            v102 = new Class[3];
            v102[0] = MethodHandles.Lookup.class;
            v102[1] = String.class;
            v102[2] = MethodType.class;
            v108 = MethodType.methodType();
            return false;
            v100.findStatic();
            return false;
            v113 = new Class[3];
            v116 = env;
            NativeSupport.raw(a1, v113, 0, Object.class);
            v113[1] = Long.TYPE;
            v113[2] = Long.TYPE;
            v124 = MethodType.methodType();
            v126 = new Object[3];
            v126[0] = v100;
            v126[1] = "r";
            v126[2] = v124;
            v389 = InternalUtil.invokeMethodHandle();
            v389 = InternalUtil.spreadOf();
            v130 = NewGlobalRef(v389);
            v389 = sub_46EF4360ED20(a1, 42075, v130);
        }
        v23 = new Object[3];
        v23[0] = v21;
        v28 = Long.valueOf();
        v23[1] = v28;
        v29 = Long.valueOf();
        v23[2] = v29;
        v33 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(42077, v389))) == 0) {
            v132 = Object.lookup();
            return false;
            v134 = new Class[3];
            v134[0] = MethodHandles.Lookup.class;
            v134[1] = String.class;
            v134[2] = MethodType.class;
            v140 = MethodType.methodType();
            return false;
            v391 = v132.findStatic();
            return false;
            v145 = new Class[2];
            v151 = GetStaticObjectField(Long.class);
            v145[0] = v151;
            v145[1] = Long.TYPE;
            v154 = MethodType.methodType();
            v156 = new Object[3];
            v156[0] = v132;
            v156[1] = "\u00db";
            v156[2] = v154;
            v389 = InternalUtil.invokeMethodHandle();
            v389 = InternalUtil.spreadOf();
            v160 = NewGlobalRef(v389);
            v389 = sub_46EF4360ED20(a1, 42077, v160);
        }
        v35 = new Object[2];
        v40 = Long.valueOf();
        v35[0] = v40;
        v41 = Long.valueOf();
        v35[1] = v41;
        v45 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(42078, v389))) == 0) {
            v162 = Object.lookup();
            return false;
            v164 = new Class[3];
            v164[0] = MethodHandles.Lookup.class;
            v164[1] = String.class;
            v164[2] = MethodType.class;
            v170 = MethodType.methodType();
            return false;
            v162.findStatic();
            return false;
            v175 = new Class[3];
            v178 = env;
            NativeSupport.raw(a1, v175, 0, Object.class);
            v175[1] = Long.TYPE;
            v175[2] = Long.TYPE;
            v186 = MethodType.methodType();
            v188 = new Object[3];
            v188[0] = v162;
            v188[1] = "r";
            v188[2] = v186;
            v389 = InternalUtil.invokeMethodHandle();
            v389 = InternalUtil.spreadOf();
            v192 = NewGlobalRef(v389);
            v389 = sub_46EF4360ED20(a1, 42078, v192);
        }
        v47 = new Object[3];
        v47[0] = v45;
        v52 = Long.valueOf();
        v47[1] = v52;
        v53 = Long.valueOf();
        v47[2] = v53;
        v57 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(42079, v389))) == 0) {
            v194 = Object.lookup();
            return false;
            v196 = new Class[3];
            v196[0] = MethodHandles.Lookup.class;
            v196[1] = String.class;
            v196[2] = MethodType.class;
            v203 = MethodType.methodType();
            return false;
            v390 = v194.findStatic();
            return false;
            v209 = new Class[2];
            v209[0] = Long.TYPE;
            v209[1] = Long.TYPE;
            v217 = MethodType.methodType();
            v219 = new Object[3];
            v219[0] = v194;
            v219[1] = "\u00db";
            v219[2] = v217;
            v389 = InternalUtil.invokeMethodHandle();
            v389 = InternalUtil.spreadOf();
            v223 = NewGlobalRef(v389);
            v389 = sub_46EF4360ED20(a1, 42079, v223);
        }
        v59 = new Object[2];
        v64 = Long.valueOf();
        v59[0] = v64;
        v65 = Long.valueOf();
        v59[1] = v65;
        v227 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(42080, v389))) == 0) {
            v229 = Object.lookup();
            return false;
            v231 = new Class[3];
            v231[0] = MethodHandles.Lookup.class;
            v231[1] = String.class;
            v231[2] = MethodType.class;
            v237 = MethodType.methodType();
            return false;
            v390 = v229.findStatic();
            return false;
            v242 = new Class[3];
            v242[0] = Object.class;
            v242[1] = Long.TYPE;
            v242[2] = Long.TYPE;
            v251 = MethodType.methodType();
            v253 = new Object[3];
            v253[0] = v229;
            v253[1] = "r";
            v253[2] = v251;
            v389 = InternalUtil.invokeMethodHandle();
            v389 = InternalUtil.spreadOf();
            v257 = NewGlobalRef(v389);
            v389 = sub_46EF4360ED20(a1, 42080, v257);
        }
        v259 = new Object[3];
        v259[0] = v227;
        v264 = Long.valueOf();
        v259[1] = v264;
        v265 = Long.valueOf();
        v259[2] = v265;
        v268 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(42083, v389))) == 0) {
            v270 = Object.lookup();
            return false;
            v272 = new Class[3];
            v272[0] = MethodHandles.Lookup.class;
            v272[1] = String.class;
            v272[2] = MethodType.class;
            v279 = MethodType.methodType();
            return false;
            v391 = v270.findStatic();
            return false;
            v284 = new Class[3];
            v284[0] = Object.class;
            v284[1] = Long.TYPE;
            v284[2] = Long.TYPE;
            v293 = MethodType.methodType();
            v295 = new Object[3];
            v295[0] = v270;
            v295[1] = "\u00c6";
            v295[2] = v293;
            v389 = InternalUtil.invokeMethodHandle();
            v389 = InternalUtil.spreadOf();
            v299 = NewGlobalRef(v389);
            v389 = sub_46EF4360ED20(a1, 42083, v299);
        }
        v301 = new Object[3];
        v301[0] = arg2;
        v306 = Long.valueOf();
        v301[1] = v306;
        v307 = Long.valueOf();
        v301[2] = v307;
        v311 = InternalUtil.invokeSpread();
        v393 = Kq.w(v57);
        if (((int)(NativeSupport.raw(42086, v389))) == 0) {
            v316 = Object.lookup();
            return false;
            v318 = new Class[3];
            v318[0] = MethodHandles.Lookup.class;
            v318[1] = String.class;
            v318[2] = MethodType.class;
            v325 = MethodType.methodType();
            return false;
            v316.findStatic();
            v333 = new Class[4];
            v333[0] = Object.class;
            v333[1] = Float.TYPE;
            v333[2] = Long.TYPE;
            v333[3] = Long.TYPE;
            v346 = MethodType.methodType();
            v348 = new Object[3];
            v348[0] = v316;
            v348[1] = "\u00c6";
            v348[2] = v346;
            v389 = InternalUtil.invokeMethodHandle();
            v389 = InternalUtil.spreadOf();
            v354 = NewGlobalRef(v389);
            v389 = sub_46EF4360ED20(a1, 42086, v354);
        }
        v356 = new Object[4];
        v356[0] = v33;
        v360 = Float.valueOf();
        v356[1] = v360;
        v365 = Long.valueOf();
        v356[2] = v365;
        v366 = Long.valueOf();
        v356[3] = v366;
        v370 = InternalUtil.invokeSpread();
        v392 = (int)(v370.booleanValue());
    }

    // native EA: 0x46ef3aea7070  ((JLa/wX;)Z)
    // lift confidence: low
    private static boolean lambda$anchorCheck$0(long arg0, wX arg1) {
            long v10;
            long v15;
            long v16;
            long v21;
            long v22;
            long v28;
            long v29;
            long v33;
            long v35;
            long v37;
            long v39;
            long v42;
            long v50;
            long v54;
            long v60;
            long v63;
            long v65;
            long v71;
            long v73;
            long v75;
            long v82;
            long v86;
            long v89;
            long v93;
            long v96;
            long v99;
            long v101;
            long v107;
            long v110;
            long v116;
            long v117;
            long v121;
            long v125;
            long v131;
            long v132;
            long v136;
            long v139;
            long v141;
            long v147;
            long v153;
            long v158;
            long v162;
            long v164;
            long v170;
            long v172;
            long v174;
            long v177;
            long v180;
            long v190;
            long v193;
            long v198;
            long v202;
            long v204;
            long v210;
            long v213;
            long v215;
            long v221;
            long v222;
            long v226;
            long v227;
            long v231;
            long v233;
            long v240;
            long v245;
            long v248;
            long v256;
            long v258;
            long v264;
            long v269;
            long v271;
            long v278;
            long v279;
            long v280;
            long v282;

        if (((int)(NativeSupport.raw(42082, v278))) == 0) {
            v39 = Object.lookup();
            v42 = new Class[3];
            v42[0] = MethodHandles.Lookup.class;
            v42[1] = String.class;
            v42[2] = MethodType.class;
            v50 = MethodType.methodType();
            v280 = v39.findStatic();
            return false;
            v54 = new Class[2];
            v60 = GetStaticObjectField(Long.class);
            v54[0] = v60;
            v54[1] = Long.TYPE;
            v63 = MethodType.methodType();
            v65 = new Object[3];
            v65[0] = v39;
            v65[1] = "\u00c6";
            v65[2] = v63;
            v278 = InternalUtil.invokeMethodHandle();
            v278 = InternalUtil.spreadOf();
            v71 = NewGlobalRef(v278);
            v278 = sub_46EF4360ED20(a1, 42082, v71);
        }
        v10 = new Object[2];
        v15 = Long.valueOf();
        v10[0] = v15;
        v16 = Long.valueOf();
        v10[1] = v16;
        InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(42085, v278))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_56;
            }
            if (lookup == 0) {
                // goto LABEL_56;
            }
            v73 = Object.lookup();
            // goto LABEL_56;
            v21 = env;
            if (Class.class == 0) {
                // goto LABEL_166;
            }
            v75 = NativeSupport.raw(a1, 3, Class.class, 0);
            v21 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_166;
            }
            NativeSupport.raw(a1, v75, 0, MethodHandles.Lookup.class);
            v21 = env;
            if (String.class == 0) {
                // goto LABEL_166;
            }
            NativeSupport.raw(a1, v75, 1, String.class);
            v21 = env;
            if (MethodType.class == 0) {
                // goto LABEL_166;
            }
            NativeSupport.raw(a1, v75, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_56;
            }
            v82 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_56;
            }
            if (hW.class == 0) {
                // goto LABEL_56;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_56;
            }
            v86 = env;
            if (self.findStatic == 0) {
                // goto LABEL_212;
            }
            v269 = NativeSupport.raw(a1, "c");
            v279 = v73.findStatic();
            // goto LABEL_56;
            v21 = env;
            if (Class.class == 0) {
                // goto LABEL_166;
            }
            v89 = NativeSupport.raw(a1, 2, Class.class, 0, v269, v82);
            if (Long.class == 0) {
                // goto LABEL_56;
            }
            v93 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_215;
            }
            v96 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v89[0] = v96;
            v89[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_56;
            }
            v99 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_56;
            }
            v21 = env;
            if (Object.class == 0) {
                // goto LABEL_166;
            }
            v101 = NativeSupport.raw(a1, 3, Object.class, 0, v89);
            v101[0] = v73;
            v101[1] = "\u00db";
            v101[2] = v99;
            if (InternalUtil.class == 0) {
                // goto LABEL_56;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_56;
            }
            v278 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_56;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_56;
            }
            v278 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_56;
            }
            v107 = NewGlobalRef(v278);
            v278 = sub_46EF4360ED20(a1, 42085, v107);
        }
        v21 = env;
        if (Object.class == 0) {
            // goto LABEL_166;
        }
        v22 = NativeSupport.raw(a1, 2, Object.class, 0, v10);
        if (Long.class == 0) {
            // goto LABEL_56;
        }
        if (Long.class == 0) {
            // goto LABEL_56;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_56;
        }
        v28 = Long.valueOf();
        v22[0] = v28;
        if (NativeSupport.hasException()) {
            // goto LABEL_56;
        }
        v29 = Long.valueOf();
        v22[1] = v29;
        if (NativeSupport.hasException()) {
            // goto LABEL_56;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_56;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_56;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_56;
        }
        v33 = InternalUtil.invokeSpread();
        v35 = env;
        if (NativeSupport.hasException()) {
            // label LABEL_26:
            v37 = NativeSupport.raw(a1);
            // goto LABEL_167;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_56;
        }
        if (((int)(NativeSupport.raw(42087, v278))) != 0) {
            // goto LABEL_83;
        }
        if (Object.class == 0) {
            // goto LABEL_56;
        }
        if (lookup == 0) {
            // goto LABEL_56;
        }
        v139 = Object.lookup();
        // goto LABEL_56;
        v21 = env;
        if (Class.class == 0) {
            // goto LABEL_166;
        }
        v141 = NativeSupport.raw(a1, 3, Class.class, 0);
        v21 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_166;
        }
        NativeSupport.raw(a1, v141, 0, MethodHandles.Lookup.class);
        v21 = env;
        if (String.class == 0) {
            // goto LABEL_166;
        }
        NativeSupport.raw(a1, v141, 1, String.class);
        v21 = env;
        if (MethodType.class == 0) {
            // goto LABEL_166;
        }
        NativeSupport.raw(a1, v141, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_56;
        }
        v147 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_56;
        }
        if (hW.class == 0) {
            // goto LABEL_56;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_56;
        }
        v86 = env;
        if (self.findStatic == 0) {
            // goto LABEL_212;
        }
        v271 = NativeSupport.raw(a1, "c");
        v139.findStatic();
        // goto LABEL_56;
        v21 = env;
        if (Class.class == 0) {
            // goto LABEL_166;
        }
        v153 = NativeSupport.raw(a1, 3, Class.class, 0, v271, v147);
        v21 = env;
        if (Object.class == 0) {
            // goto LABEL_166;
        }
        NativeSupport.raw(a1, v153, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_56;
        }
        v93 = env;
        v158 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v153[1] = v158;
        v153[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_56;
        }
        v162 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_56;
        }
        v21 = env;
        if (Object.class == 0) {
            // goto LABEL_166;
        }
        v164 = NativeSupport.raw(a1, 3, Object.class, 0, v153);
        v164[0] = v139;
        v164[1] = "r";
        v164[2] = v162;
        if (InternalUtil.class == 0) {
            // goto LABEL_56;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_56;
        }
        v278 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_56;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_56;
        }
        v278 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_56;
        }
        v170 = NewGlobalRef(v278);
        v278 = sub_46EF4360ED20(a1, 42087, v170);
        // label LABEL_83:
        v21 = env;
        if (Object.class == 0) {
            // goto LABEL_166;
        }
        v110 = NativeSupport.raw(a1, 3, Object.class, 0, v22);
        v110[0] = v33;
        if (Long.class == 0) {
            // goto LABEL_56;
        }
        if (Long.class == 0) {
            // goto LABEL_56;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_56;
        }
        v116 = Long.valueOf();
        v110[1] = v116;
        if (NativeSupport.hasException()) {
            // goto LABEL_56;
        }
        v117 = Long.valueOf();
        v110[2] = v117;
        if (NativeSupport.hasException()) {
            // goto LABEL_56;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_56;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_56;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_56;
        }
        v121 = InternalUtil.invokeSpread();
        v35 = env;
        if (NativeSupport.hasException()) {
            // goto LABEL_26;
        }
        if ((NativeSupport.raw(a1)) != 0) {
            // goto LABEL_56;
        }
        if (((int)(NativeSupport.raw(42090, v278))) != 0) {
            // label LABEL_95:
            v21 = env;
            v125 = NativeSupport.raw(a1, 4, Object.class, 0, v110);
            v125[0] = v121;
            v125[1] = arg1;
            v131 = Long.valueOf();
            v125[2] = v131;
            v132 = Long.valueOf();
            v125[3] = v132;
            v136 = InternalUtil.invokeSpread();
            v136.booleanValue();
            return false;
            // goto LABEL_56;
            // goto LABEL_166;
        }
        // label LABEL_56:
        v37 = NativeSupport.exceptionOccurred();
        // goto LABEL_167;
        v21 = env;
        if (Class.class == 0) {
            // goto LABEL_166;
        }
        v174 = NativeSupport.raw(a1, 3, Class.class, 0);
        v21 = env;
        // label LABEL_166:
        v37 = NativeSupport.raw(a1);
        // goto LABEL_167;
        NativeSupport.raw(a1, MethodType.methodType, 2, v177);
        if (methodType == 0) {
            // goto LABEL_56;
        }
        v180 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_56;
        }
        if (hW.class == 0) {
            // goto LABEL_56;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_56;
        }
        v86 = env;
        NativeSupport.raw(a1, "c");
        v280 = v172.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_56;
        }
        if (Boolean.class == 0) {
            // goto LABEL_56;
        }
        v93 = env;
        v282 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v21 = env;
        if (Class.class == 0) {
            // goto LABEL_166;
        }
        v190 = NativeSupport.raw(a1, 4, Class.class, 0);
        v21 = env;
        if (Object.class == 0) {
            // goto LABEL_166;
        }
        NativeSupport.raw(a1, v190, 0, Object.class);
        v193 = env;
        NativeSupport.raw(a1, v190, 1, Object.class);
        if (Long.class == 0) {
            // goto LABEL_56;
        }
        v93 = env;
        v198 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v190[2] = v198;
        v190[3] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_56;
        }
        v202 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_56;
        }
        v21 = env;
        v204 = NativeSupport.raw(a1, 3, Object.class, 0, v190, v180);
        v204[0] = v172;
        v204[1] = "r";
        v204[2] = v202;
        v278 = InternalUtil.invokeMethodHandle();
        v278 = InternalUtil.spreadOf();
        v210 = NewGlobalRef(v278);
        v278 = sub_46EF4360ED20(a1, 42090, v210);
        // goto LABEL_95;
        // goto LABEL_56;
        // goto LABEL_166;
        // goto LABEL_215;
        // label LABEL_212:
        v37 = NativeSupport.raw(a1);
        // goto LABEL_167;
        // label LABEL_215:
        v37 = NativeSupport.raw(a1);
        // label LABEL_167:
        v213 = env;
        if (Pl.class != 0) {
            if ((NativeSupport.raw(a1, v37, Pl.class)) != 0) {
                if (((int)(NativeSupport.raw(42091, v278))) == 0) {
                    v231 = Object.lookup();
                    return false;
                    v233 = new Class[3];
                    v233[0] = MethodHandles.Lookup.class;
                    v233[1] = String.class;
                    v233[2] = MethodType.class;
                    v240 = MethodType.methodType();
                    return false;
                    v231.findStatic();
                    return false;
                    v245 = new Class[3];
                    v248 = env;
                    NativeSupport.raw(a1, v245, 0, Object.class);
                    v245[1] = Long.TYPE;
                    v245[2] = Long.TYPE;
                    v256 = MethodType.methodType();
                    v258 = new Object[3];
                    v258[0] = v231;
                    v258[1] = "\u00c6";
                    v258[2] = v256;
                    v278 = InternalUtil.invokeMethodHandle();
                    v278 = InternalUtil.spreadOf();
                    v264 = NewGlobalRef(v278);
                    v278 = sub_46EF4360ED20(a1, 42091, v264);
                }
                v215 = new Object[3];
                v215[0] = v37;
                v221 = Long.valueOf();
                v215[1] = v221;
                v222 = Long.valueOf();
                v215[2] = v222;
                v226 = InternalUtil.invokeSpread();
                if (v226 == 0) {
                    return false;
                }
                v227 = env;
                // label LABEL_183:
                NativeSupport.raw(a1, v226);
                return false;
            }
        } else {
            NativeSupport.raw(a1);
        }
        v227 = env;
        // goto LABEL_183;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3aea9d80  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3aea9d90  (([B)Ljava/lang/String;)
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

    // native EA: 0x46ef3aeaa520  ((IJ)Ljava/lang/String;)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x2F02;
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
        if (hW.class == 0) {
            // goto LABEL_186;
        }
        if (hW.d == 0) {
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
        if (hW.d == 0) {
            // goto LABEL_183;
        }
        v129 = hW.d.get(v9);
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
        if (hW.class == 0) {
            // goto LABEL_23;
        }
        if (hW.class == 0) {
            // goto LABEL_23;
        }
        v41 = env;
        if (hW.f == 0) {
            // goto LABEL_109;
        }
        v129 = NativeSupport.raw(a1, hW.class, hW.f);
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
        if (((int)(NativeSupport.raw(42092, v142))) != 0) {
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
            v71 = sub_46EF4360ED20(a1, 42092, v84);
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
        if (((int)(NativeSupport.raw(42096, v141))) != 0) {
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
            v73 = sub_46EF4360ED20(a1, 42096, v108);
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
                    v129 = NativeSupport.raw(a1, hW.class, hW.f);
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
                                    if (hW.c == 0) {
                                        break;
                                    }
                                    if ((((int)v130) >= hW.c.length) || (((int)v130) < 0)) {
                                        // goto LABEL_191;
                                    }
                                    if (((int)(NativeSupport.raw(42108, v139))) != 0) {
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
                                        v106 = sub_46EF4360ED20(a1, 42108, v112);
                                    }
                                    if (hW.c[0] == 0) {
                                        break;
                                    }
                                    v129 = hW.c[0].getBytes(v106);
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
                                    v129 = hW.a(v129);
                                    if (hW.d == 0) {
                                        break;
                                    }
                                    v129 = hW.d.putIfAbsent(v9);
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
            if (((int)(NativeSupport.raw(42103, v140))) != 0) {
            } else {
                __rdtsc();
                v56 = NativeSupport.newString(&0x570068002F0061);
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
                v30 = sub_46EF4360ED20(a1, 42103, v58);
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

    // native EA: 0x46ef3aeac220  ((IJLjava/lang/String;IJ)Ljava/lang/String;)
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

    // native EA: 0x46ef3aeac320  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;)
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
        v67 = hW.a(v67);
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

    // native EA: 0x46ef3aeace60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (hW.class == 0) {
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
        if (hW.class == 0) {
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
        if (((int)(NativeSupport.raw(42093, v96))) != 0) {
        } else {
            __rdtsc();
            v60 = NativeSupport.newString(stack);
            v96 = v60.intern();
            v62 = NewGlobalRef(v96);
            v43 = sub_46EF4360ED20(a1, 42093, v62);
        }
        if (v41 == 0) {
            // goto LABEL_62;
        }
        v89 = v41.append(v43);
        if (((int)(NativeSupport.raw(42094, v95))) != 0) {
        } else {
            __rdtsc();
            v75 = NativeSupport.newString(&3801120);
            v95 = v75.intern();
            v77 = NewGlobalRef(v95);
            v45 = sub_46EF4360ED20(a1, 42094, v77);
        }
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(v45);
        if (v89 == 0) {
            // goto LABEL_62;
        }
        v89 = v89.append(arg1);
        if (((int)(NativeSupport.raw(42095, v94))) != 0) {
        } else {
            __rdtsc();
            v80 = NativeSupport.newString(&3801120);
            v94 = v80.intern();
            v82 = NewGlobalRef(v94);
            v48 = sub_46EF4360ED20(a1, 42095, v82);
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
            super.<init>(v89, hW.class, v84, v30);
            v57 = env;
            // goto LABEL_99;
        }
        // goto LABEL_62;
    }

    // native EA: 0x46ef3aeae010  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x3198;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (hW.j == 0) {
            // goto LABEL_206;
        }
        v158 = hW.j.get(v9);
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
        if (hW.h == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= hW.h.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(hW.h, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(hW.h, v40, 2);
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
        if (hW.k == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = hW.k.get(v158);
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
            if (((int)(NativeSupport.raw(42097, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 42097, v119);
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
            if (((int)(NativeSupport.raw(42100, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 42100, v125);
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
                        if (((int)(NativeSupport.raw(42102, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x570068002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 42102, v155);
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
            if (hW.class == 0) {
                // goto LABEL_185;
            }
            if (hW.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (hW.k == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, hW.class, hW.k);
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
        if (hW.j == 0) {
            // goto LABEL_206;
        }
        v158 = hW.j.putIfAbsent(v9);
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

    // native EA: 0x46ef3aeb02f0  ((IJIIJ)I)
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

    // native EA: 0x46ef3aeb03c0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = hW.b(v73);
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

    // native EA: 0x46ef3aeb0fc0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (hW.class == 0) {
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
        if (((int)(NativeSupport.raw(42098, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 42098, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(42099, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 42099, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(42101, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 42101, v86);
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

    // native EA: 0x46ef3aeb2230  ((JJ)I)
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
        if (hW.class == 0) {
            // goto LABEL_138;
        }
        if (hW.o == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hW.o == 0) {
            // goto LABEL_135;
        }
        if (v6 >= hW.o.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (hW.o[0] != 0) {
            // goto LABEL_7;
        }
        if (hW.class == 0) {
            // goto LABEL_138;
        }
        if (hW.l == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hW.l == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= hW.l.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((hW.l[0] != 0) && ((hW.l[0] instanceof String) != 0)) {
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
                    v62 = ((-58) + ((v5 >> 35) & 0x7F)) + ((((-58) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = hW.l[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (hW.l[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = hW.l[0].toCharArray();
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
                        if (hW.class == 0) {
                            break;
                        }
                        if (hW.o == 0) {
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
                        if (hW.o == 0) {
                            // goto LABEL_135;
                        }
                        hW.o[(int)v6] = v50;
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

    // native EA: 0x46ef3aeb30f0  (()V)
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
            long v594;
            long v595;
            long v596;
            long v597;
            long v598;
            long v599;
            Object[] v770 = new Object[3];
            Object[] v773 = new Object[3];
            Object[] v775 = new Object[4];
            Object[] v777 = new Object[4];
            Object[] v779 = new Object[5];
            Object[] v782 = new Object[5];
            Object[] v785 = new Object[5];
            Object[] v788 = new Object[5];
            Object[] v791 = new Object[5];
            Object[] v794 = new Object[5];
            Object[] v797 = new Object[5];
            Object[] v800 = new Object[5];
            Object[] v803 = new Object[6];
            Object[] v805 = new Object[5];
            Object[] v807 = new Object[8];
            Object[] v810 = new Object[8];
            Object[] v823 = new Object[8];
            Object[] v836 = new Object[8];
            Object[] v879 = new Object[8];
            Object[] v882 = new Object[8];
            Object[] v905 = new Object[8];
            Object[] v928 = new Object[4];
            Object[] v929 = new Object[4];
            Object[] v930 = new Object[4];
            Object[] v931 = new Object[9];
            Object[] v933 = new Object[6];
            Object[] v934 = new Object[6];
            Object[] v935 = new Object[6];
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
            Object[] v956 = new Object[9];
            Object[] v958 = new Object[11];
            Object[] v960 = new Object[11];
            Object[] v962 = new Object[10];
            Object[] v963 = new Object[10];
            Object[] v964 = new Object[13];

        if (((int)(NativeSupport.raw(42104, v599))) != 0) {
            if (hW.l != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x79005000030045);
            v599 = v35.intern();
            v37 = NewGlobalRef(v599);
            v599 = sub_46EF4360ED20(env, 42104, v37);
            if (hW.l != 0) {
                // label LABEL_7:
                hW.l[0] = v599;
                if (((int)(NativeSupport.raw(42105, v598))) != 0) {
                } else {
                    __rdtsc();
                    v39 = NativeSupport.newString(&0x5900420075000A);
                    v598 = v39.intern();
                    v41 = NewGlobalRef(v598);
                    v598 = sub_46EF4360ED20(env, 42105, v41);
                }
                hW.l[1] = v598;
                if (((int)(NativeSupport.raw(42106, v597))) != 0) {
                } else {
                    __rdtsc();
                    v42 = NativeSupport.newString(&5636135);
                    v597 = v42.intern();
                    v44 = NewGlobalRef(v597);
                    v597 = sub_46EF4360ED20(env, 42106, v44);
                }
                hW.l[2] = v597;
                if (((int)(NativeSupport.raw(42107, v596))) != 0) {
                } else {
                    __rdtsc();
                    v45 = NativeSupport.newString(&0x230009005B0011);
                    v596 = v45.intern();
                    v47 = NewGlobalRef(v596);
                    v596 = sub_46EF4360ED20(env, 42107, v47);
                }
                hW.l[3] = v596;
                hW.l[4] = Float.TYPE;
                if (((int)(NativeSupport.raw(42109, v595))) != 0) {
                    if (hW.o != 0) {
                        // goto LABEL_26;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v48 = NativeSupport.newString(stack);
                    v595 = v48.intern();
                    v50 = NewGlobalRef(v595);
                    v595 = sub_46EF4360ED20(env, 42109, v50);
                    if (hW.o != 0) {
                        // label LABEL_26:
                        hW.o[4] = v595;
                        hW.l[5] = Boolean.TYPE;
                        if (((int)(NativeSupport.raw(42110, v594))) != 0) {
                            if (hW.o != 0) {
                                // label LABEL_36:
                                hW.o[5] = v594;
                                if (((int)(NativeSupport.raw(42111, v593))) != 0) {
                                } else {
                                    __rdtsc();
                                    v54 = NativeSupport.newString(&0xE00460033000C);
                                    v593 = v54.intern();
                                    v56 = NewGlobalRef(v593);
                                    v593 = sub_46EF4360ED20(env, 42111, v56);
                                }
                                hW.l[6] = v593;
                                if (((int)(NativeSupport.raw(42112, v592))) != 0) {
                                } else {
                                    __rdtsc();
                                    v57 = NativeSupport.newString(&0x670048003A0005);
                                    v592 = v57.intern();
                                    v59 = NewGlobalRef(v592);
                                    v592 = sub_46EF4360ED20(env, 42112, v59);
                                }
                                hW.l[7] = v592;
                                if (((int)(NativeSupport.raw(42113, v591))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v60 = NativeSupport.newString(&0x71003D0017005E);
                                    v591 = v60.intern();
                                    v62 = NewGlobalRef(v591);
                                    v591 = sub_46EF4360ED20(env, 42113, v62);
                                }
                                hW.l[8] = v591;
                                if (((int)(NativeSupport.raw(42114, v590))) != 0) {
                                } else {
                                    __rdtsc();
                                    v63 = NativeSupport.newString(&0x16004500180000);
                                    v590 = v63.intern();
                                    v65 = NewGlobalRef(v590);
                                    v590 = sub_46EF4360ED20(env, 42114, v65);
                                }
                                hW.l[9] = v590;
                                if (((int)(NativeSupport.raw(42115, v589))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v66 = NativeSupport.newString(&0x170005007B004F);
                                    v589 = v66.intern();
                                    v68 = NewGlobalRef(v589);
                                    v589 = sub_46EF4360ED20(env, 42115, v68);
                                }
                                hW.l[10] = v589;
                                if (((int)(NativeSupport.raw(42116, v588))) != 0) {
                                } else {
                                    __rdtsc();
                                    v69 = NativeSupport.newString(&0x68005200650059);
                                    v588 = v69.intern();
                                    v71 = NewGlobalRef(v588);
                                    v588 = sub_46EF4360ED20(env, 42116, v71);
                                }
                                hW.l[11] = v588;
                                if (((int)(NativeSupport.raw(42117, v587))) != 0) {
                                } else {
                                    __rdtsc();
                                    v72 = NativeSupport.newString(&0x3F00080011005C);
                                    v587 = v72.intern();
                                    v74 = NewGlobalRef(v587);
                                    v587 = sub_46EF4360ED20(env, 42117, v74);
                                }
                                hW.l[12] = v587;
                                if (((int)(NativeSupport.raw(42119, v586))) != 0) {
                                } else {
                                    __rdtsc();
                                    v75 = NativeSupport.newString(&0x170077006B004A);
                                    v586 = v75.intern();
                                    v77 = NewGlobalRef(v586);
                                    v586 = sub_46EF4360ED20(env, 42119, v77);
                                }
                                hW.l[13] = v586;
                                if (((int)(NativeSupport.raw(42120, v585))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v78 = NativeSupport.newString(stack);
                                    v585 = v78.intern();
                                    v80 = NewGlobalRef(v585);
                                    v585 = sub_46EF4360ED20(env, 42120, v80);
                                }
                                hW.l[14] = v585;
                                if (((int)(NativeSupport.raw(42121, v584))) != 0) {
                                } else {
                                    __rdtsc();
                                    v81 = NativeSupport.newString(&0x5E000E0044000B);
                                    v584 = v81.intern();
                                    v83 = NewGlobalRef(v584);
                                    v584 = sub_46EF4360ED20(env, 42121, v83);
                                }
                                hW.l[15] = v584;
                                if (((int)(NativeSupport.raw(42122, v583))) != 0) {
                                } else {
                                    __rdtsc();
                                    v85 = NativeSupport.newString(&0x68003800550035);
                                    v583 = v85.intern();
                                    v87 = NewGlobalRef(v583);
                                    v583 = sub_46EF4360ED20(env, 42122, v87);
                                }
                                hW.l[16] = v583;
                                hW.l[17] = Double.TYPE;
                                if (((int)(NativeSupport.raw(42124, v582))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v96 = NativeSupport.newString(stack);
                                    v582 = v96.intern();
                                    v98 = NewGlobalRef(v582);
                                    v582 = sub_46EF4360ED20(env, 42124, v98);
                                }
                                if (hW.o != 0) {
                                    hW.o[17] = v582;
                                    if (((int)(NativeSupport.raw(42125, v581))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v100 = NativeSupport.newString(&0x76002200330064);
                                        v581 = v100.intern();
                                        v102 = NewGlobalRef(v581);
                                        v581 = sub_46EF4360ED20(env, 42125, v102);
                                    }
                                    hW.l[18] = v581;
                                    if (((int)(NativeSupport.raw(42126, v580))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v104 = NativeSupport.newString(&3604576);
                                        v580 = v104.intern();
                                        v106 = NewGlobalRef(v580);
                                        v580 = sub_46EF4360ED20(env, 42126, v106);
                                    }
                                    hW.l[19] = v580;
                                    if (((int)(NativeSupport.raw(42127, v579))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v108 = NativeSupport.newString(&0x62002E007E007A);
                                        v579 = v108.intern();
                                        v110 = NewGlobalRef(v579);
                                        v579 = sub_46EF4360ED20(env, 42127, v110);
                                    }
                                    hW.l[20] = v579;
                                    if (((int)(NativeSupport.raw(42128, v578))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v112 = NativeSupport.newString(&0x5E0066006B005D);
                                        v578 = v112.intern();
                                        v114 = NewGlobalRef(v578);
                                        v578 = sub_46EF4360ED20(env, 42128, v114);
                                    }
                                    hW.l[21] = v578;
                                    if (((int)(NativeSupport.raw(42129, v577))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v116 = NativeSupport.newString(&0x4F005A005E0055);
                                        v577 = v116.intern();
                                        v118 = NewGlobalRef(v577);
                                        v577 = sub_46EF4360ED20(env, 42129, v118);
                                    }
                                    hW.l[22] = v577;
                                    if (((int)(NativeSupport.raw(42130, v576))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v120 = NativeSupport.newString(&0x48006B0029007A);
                                        v576 = v120.intern();
                                        v122 = NewGlobalRef(v576);
                                        v576 = sub_46EF4360ED20(env, 42130, v122);
                                    }
                                    hW.l[23] = v576;
                                    if (((int)(NativeSupport.raw(42131, v575))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v124 = NativeSupport.newString(&0x4C005600620025);
                                        v575 = v124.intern();
                                        v126 = NewGlobalRef(v575);
                                        v575 = sub_46EF4360ED20(env, 42131, v126);
                                    }
                                    hW.l[24] = v575;
                                    if (((int)(NativeSupport.raw(42132, v574))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v128 = NativeSupport.newString(&0x1A002500140001);
                                        v574 = v128.intern();
                                        v130 = NewGlobalRef(v574);
                                        v574 = sub_46EF4360ED20(env, 42132, v130);
                                    }
                                    hW.l[25] = v574;
                                    if (((int)(NativeSupport.raw(42133, v573))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v132 = NativeSupport.newString(&0x6006C002D001F);
                                        v573 = v132.intern();
                                        v134 = NewGlobalRef(v573);
                                        v573 = sub_46EF4360ED20(env, 42133, v134);
                                    }
                                    hW.l[26] = v573;
                                    if (((int)(NativeSupport.raw(42134, v572))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v136 = NativeSupport.newString(&0x1B002900740055);
                                        v572 = v136.intern();
                                        v138 = NewGlobalRef(v572);
                                        v572 = sub_46EF4360ED20(env, 42134, v138);
                                    }
                                    hW.l[27] = v572;
                                    if (((int)(NativeSupport.raw(42135, v571))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v140 = NativeSupport.newString(&0x14001200740062);
                                        v571 = v140.intern();
                                        v142 = NewGlobalRef(v571);
                                        v571 = sub_46EF4360ED20(env, 42135, v142);
                                    }
                                    hW.l[28] = v571;
                                    hW.l[29] = Integer.TYPE;
                                    if (((int)(NativeSupport.raw(42136, v570))) == 0) {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v151 = NativeSupport.newString(stack);
                                        v570 = v151.intern();
                                        v153 = NewGlobalRef(v570);
                                        v570 = sub_46EF4360ED20(env, 42136, v153);
                                    }
                                    if (hW.o != 0) {
                                        hW.o[29] = v570;
                                        if (((int)(NativeSupport.raw(42137, v569))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v155 = NativeSupport.newString(&0x72004500380052);
                                            v569 = v155.intern();
                                            v157 = NewGlobalRef(v569);
                                            v569 = sub_46EF4360ED20(env, 42137, v157);
                                        }
                                        hW.l[30] = v569;
                                        if (((int)(NativeSupport.raw(42138, v568))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v159 = NativeSupport.newString(&0xE003300010017);
                                            v568 = v159.intern();
                                            v161 = NewGlobalRef(v568);
                                            v568 = sub_46EF4360ED20(env, 42138, v161);
                                        }
                                        hW.l[31] = v568;
                                        if (((int)(NativeSupport.raw(42139, v567))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v163 = NativeSupport.newString(&0x4800110000006D);
                                            v567 = v163.intern();
                                            v165 = NewGlobalRef(v567);
                                            v567 = sub_46EF4360ED20(env, 42139, v165);
                                        }
                                        hW.l[32] = v567;
                                        if (((int)(NativeSupport.raw(42140, v566))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v167 = NativeSupport.newString(&0x61001C006F003C);
                                            v566 = v167.intern();
                                            v169 = NewGlobalRef(v566);
                                            v566 = sub_46EF4360ED20(env, 42140, v169);
                                        }
                                        hW.l[33] = v566;
                                        if (((int)(NativeSupport.raw(42141, v565))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v171 = NativeSupport.newString(&0x5800090028006A);
                                            v565 = v171.intern();
                                            v173 = NewGlobalRef(v565);
                                            v565 = sub_46EF4360ED20(env, 42141, v173);
                                        }
                                        hW.l[34] = v565;
                                        if (((int)(NativeSupport.raw(42142, v564))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v175 = NativeSupport.newString(&0x4F005B000F0005);
                                            v564 = v175.intern();
                                            v177 = NewGlobalRef(v564);
                                            v564 = sub_46EF4360ED20(env, 42142, v177);
                                        }
                                        hW.l[35] = v564;
                                        if (((int)(NativeSupport.raw(42143, v563))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v179 = NativeSupport.newString(&0x10070005F0019);
                                            v563 = v179.intern();
                                            v181 = NewGlobalRef(v563);
                                            v563 = sub_46EF4360ED20(env, 42143, v181);
                                        }
                                        hW.l[36] = v563;
                                        if (((int)(NativeSupport.raw(42144, v562))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v183 = NativeSupport.newString(&0x64006B0054004D);
                                            v562 = v183.intern();
                                            v185 = NewGlobalRef(v562);
                                            v562 = sub_46EF4360ED20(env, 42144, v185);
                                        }
                                        hW.l[37] = v562;
                                        if (((int)(NativeSupport.raw(42145, v561))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v187 = NativeSupport.newString(&0x74000A00040028);
                                            v561 = v187.intern();
                                            v189 = NewGlobalRef(v561);
                                            v561 = sub_46EF4360ED20(env, 42145, v189);
                                        }
                                        hW.l[38] = v561;
                                        if (((int)(NativeSupport.raw(42146, v560))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v191 = NativeSupport.newString(&0x6C002D003C007B);
                                            v560 = v191.intern();
                                            v193 = NewGlobalRef(v560);
                                            v560 = sub_46EF4360ED20(env, 42146, v193);
                                        }
                                        hW.l[39] = v560;
                                        if (((int)(NativeSupport.raw(42147, v559))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v195 = NativeSupport.newString(&0x4E003700620036);
                                            v559 = v195.intern();
                                            v197 = NewGlobalRef(v559);
                                            v559 = sub_46EF4360ED20(env, 42147, v197);
                                        }
                                        hW.l[40] = v559;
                                        if (((int)(NativeSupport.raw(42148, v558))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v199 = NativeSupport.newString(&0x29003600400030);
                                            v558 = v199.intern();
                                            v201 = NewGlobalRef(v558);
                                            v558 = sub_46EF4360ED20(env, 42148, v201);
                                        }
                                        hW.l[41] = v558;
                                        if (((int)(NativeSupport.raw(42149, v557))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v203 = NativeSupport.newString(&0x47007800240045);
                                            v557 = v203.intern();
                                            v205 = NewGlobalRef(v557);
                                            v557 = sub_46EF4360ED20(env, 42149, v205);
                                        }
                                        hW.l[42] = v557;
                                        if (((int)(NativeSupport.raw(42150, v556))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v207 = NativeSupport.newString(stack);
                                            v556 = v207.intern();
                                            v209 = NewGlobalRef(v556);
                                            v556 = sub_46EF4360ED20(env, 42150, v209);
                                        }
                                        hW.l[43] = v556;
                                        if (((int)(NativeSupport.raw(42151, v555))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v211 = NativeSupport.newString(&0x6D0050001C005C);
                                            v555 = v211.intern();
                                            v213 = NewGlobalRef(v555);
                                            v555 = sub_46EF4360ED20(env, 42151, v213);
                                        }
                                        hW.l[44] = v555;
                                        if (((int)(NativeSupport.raw(42152, v554))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v215 = NativeSupport.newString(&0x9007200420047);
                                            v554 = v215.intern();
                                            v217 = NewGlobalRef(v554);
                                            v554 = sub_46EF4360ED20(env, 42152, v217);
                                        }
                                        hW.l[45] = v554;
                                        if (((int)(NativeSupport.raw(42153, v553))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v219 = NativeSupport.newString(&0xB005C0074006A);
                                            v553 = v219.intern();
                                            v221 = NewGlobalRef(v553);
                                            v553 = sub_46EF4360ED20(env, 42153, v221);
                                        }
                                        hW.l[46] = v553;
                                        if (((int)(NativeSupport.raw(42154, v552))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v223 = NativeSupport.newString(&0x1C00480038000B);
                                            v552 = v223.intern();
                                            v225 = NewGlobalRef(v552);
                                            v552 = sub_46EF4360ED20(env, 42154, v225);
                                        }
                                        hW.l[47] = v552;
                                        if (((int)(NativeSupport.raw(42155, v551))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v227 = NativeSupport.newString(&0x2000000600028);
                                            v551 = v227.intern();
                                            v229 = NewGlobalRef(v551);
                                            v551 = sub_46EF4360ED20(env, 42155, v229);
                                        }
                                        hW.l[48] = v551;
                                        if (((int)(NativeSupport.raw(42156, v550))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v231 = NativeSupport.newString(&0x70027005A0002);
                                            v550 = v231.intern();
                                            v233 = NewGlobalRef(v550);
                                            v550 = sub_46EF4360ED20(env, 42156, v233);
                                        }
                                        hW.l[49] = v550;
                                        if (((int)(NativeSupport.raw(42158, v549))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v235 = NativeSupport.newString(stack);
                                            v549 = v235.intern();
                                            v237 = NewGlobalRef(v549);
                                            v549 = sub_46EF4360ED20(env, 42158, v237);
                                        }
                                        hW.l[50] = v549;
                                        if (((int)(NativeSupport.raw(42159, v548))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v239 = NativeSupport.newString(&0x7C0074005C001A);
                                            v548 = v239.intern();
                                            v241 = NewGlobalRef(v548);
                                            v548 = sub_46EF4360ED20(env, 42159, v241);
                                        }
                                        hW.l[51] = v548;
                                        if (((int)(NativeSupport.raw(42160, v547))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            v243 = NativeSupport.newString(&0x69002E001C000A);
                                            v547 = v243.intern();
                                            v245 = NewGlobalRef(v547);
                                            v547 = sub_46EF4360ED20(env, 42160, v245);
                                        }
                                        hW.l[52] = v547;
                                        if (((int)(NativeSupport.raw(42161, v546))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v247 = NativeSupport.newString(&0x2A006D002C0006);
                                            v546 = v247.intern();
                                            v249 = NewGlobalRef(v546);
                                            v546 = sub_46EF4360ED20(env, 42161, v249);
                                        }
                                        hW.l[53] = v546;
                                        if (((int)(NativeSupport.raw(42162, v545))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v251 = NativeSupport.newString(stack);
                                            v545 = v251.intern();
                                            v253 = NewGlobalRef(v545);
                                            v545 = sub_46EF4360ED20(env, 42162, v253);
                                        }
                                        hW.l[54] = v545;
                                        if (((int)(NativeSupport.raw(42164, v544))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v255 = NativeSupport.newString(&0x51007F00370058);
                                            v544 = v255.intern();
                                            v257 = NewGlobalRef(v544);
                                            v544 = sub_46EF4360ED20(env, 42164, v257);
                                        }
                                        hW.l[55] = v544;
                                        if (((int)(NativeSupport.raw(42165, v543))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v259 = NativeSupport.newString(&1572945);
                                            v543 = v259.intern();
                                            v261 = NewGlobalRef(v543);
                                            v543 = sub_46EF4360ED20(env, 42165, v261);
                                        }
                                        hW.l[56] = v543;
                                        if (((int)(NativeSupport.raw(42167, v542))) != 0) {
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
                                            v263 = NativeSupport.newString(&0x3A0014005B006B);
                                            v542 = v263.intern();
                                            v265 = NewGlobalRef(v542);
                                            v542 = sub_46EF4360ED20(env, 42167, v265);
                                        }
                                        hW.l[57] = v542;
                                        if (((int)(NativeSupport.raw(42168, v541))) != 0) {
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
                                            v267 = NativeSupport.newString(&0x7D00330079007F);
                                            v541 = v267.intern();
                                            v269 = NewGlobalRef(v541);
                                            v541 = sub_46EF4360ED20(env, 42168, v269);
                                        }
                                        hW.l[58] = v541;
                                        if (((int)(NativeSupport.raw(42170, v540))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v271 = NativeSupport.newString(stack);
                                            v540 = v271.intern();
                                            v273 = NewGlobalRef(v540);
                                            v540 = sub_46EF4360ED20(env, 42170, v273);
                                        }
                                        hW.l[59] = v540;
                                        if (((int)(NativeSupport.raw(42171, v539))) != 0) {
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
                                            v275 = NativeSupport.newString(stack);
                                            v539 = v275.intern();
                                            v277 = NewGlobalRef(v539);
                                            v539 = sub_46EF4360ED20(env, 42171, v277);
                                        }
                                        hW.l[60] = v539;
                                        if (((int)(NativeSupport.raw(42172, v538))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v279 = NativeSupport.newString(stack);
                                            v538 = v279.intern();
                                            v281 = NewGlobalRef(v538);
                                            v538 = sub_46EF4360ED20(env, 42172, v281);
                                        }
                                        hW.l[61] = v538;
                                        if (((int)(NativeSupport.raw(42173, v537))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v283 = NativeSupport.newString(stack);
                                            v537 = v283.intern();
                                            v285 = NewGlobalRef(v537);
                                            v537 = sub_46EF4360ED20(env, 42173, v285);
                                        }
                                        hW.l[62] = v537;
                                        if (((int)(NativeSupport.raw(42174, v536))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v287 = NativeSupport.newString(stack);
                                            v536 = v287.intern();
                                            v289 = NewGlobalRef(v536);
                                            v536 = sub_46EF4360ED20(env, 42174, v289);
                                        }
                                        hW.l[63] = v536;
                                        if (((int)(NativeSupport.raw(42175, v535))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v291 = NativeSupport.newString(stack);
                                            v535 = v291.intern();
                                            v293 = NewGlobalRef(v535);
                                            v535 = sub_46EF4360ED20(env, 42175, v293);
                                        }
                                        hW.l[64] = v535;
                                        if (((int)(NativeSupport.raw(42176, v534))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v295 = NativeSupport.newString(stack);
                                            v534 = v295.intern();
                                            v297 = NewGlobalRef(v534);
                                            v534 = sub_46EF4360ED20(env, 42176, v297);
                                        }
                                        hW.l[65] = v534;
                                        if (((int)(NativeSupport.raw(42179, v533))) != 0) {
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
                                            v299 = NativeSupport.newString(stack);
                                            v533 = v299.intern();
                                            v301 = NewGlobalRef(v533);
                                            v533 = sub_46EF4360ED20(env, 42179, v301);
                                        }
                                        hW.l[66] = v533;
                                        if (((int)(NativeSupport.raw(42181, v532))) != 0) {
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
                                            v303 = NativeSupport.newString(&0x54004700670019);
                                            v532 = v303.intern();
                                            v305 = NewGlobalRef(v532);
                                            v532 = sub_46EF4360ED20(env, 42181, v305);
                                        }
                                        hW.l[67] = v532;
                                        if (((int)(NativeSupport.raw(42182, v531))) != 0) {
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
                                            v307 = NativeSupport.newString(stack);
                                            v531 = v307.intern();
                                            v309 = NewGlobalRef(v531);
                                            v531 = sub_46EF4360ED20(env, 42182, v309);
                                        }
                                        hW.l[68] = v531;
                                        if (((int)(NativeSupport.raw(42183, v530))) != 0) {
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
                                            v311 = NativeSupport.newString(&0x2A00190060003B);
                                            v530 = v311.intern();
                                            v313 = NewGlobalRef(v530);
                                            v530 = sub_46EF4360ED20(env, 42183, v313);
                                        }
                                        hW.l[69] = v530;
                                        if (((int)(NativeSupport.raw(42184, v529))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v315 = NativeSupport.newString(stack);
                                            v529 = v315.intern();
                                            v317 = NewGlobalRef(v529);
                                            v529 = sub_46EF4360ED20(env, 42184, v317);
                                        }
                                        hW.l[70] = v529;
                                        if (((int)(NativeSupport.raw(42185, v528))) != 0) {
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
                                            v319 = NativeSupport.newString(stack);
                                            v528 = v319.intern();
                                            v321 = NewGlobalRef(v528);
                                            v528 = sub_46EF4360ED20(env, 42185, v321);
                                        }
                                        hW.l[71] = v528;
                                        if (((int)(NativeSupport.raw(42186, v527))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v323 = NativeSupport.newString(stack);
                                            v527 = v323.intern();
                                            v325 = NewGlobalRef(v527);
                                            v527 = sub_46EF4360ED20(env, 42186, v325);
                                        }
                                        hW.l[72] = v527;
                                        if (((int)(NativeSupport.raw(42187, v526))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v327 = NativeSupport.newString(stack);
                                            v526 = v327.intern();
                                            v329 = NewGlobalRef(v526);
                                            v526 = sub_46EF4360ED20(env, 42187, v329);
                                        }
                                        hW.l[73] = v526;
                                        if (((int)(NativeSupport.raw(42188, v525))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v331 = NativeSupport.newString(stack);
                                            v525 = v331.intern();
                                            v333 = NewGlobalRef(v525);
                                            v525 = sub_46EF4360ED20(env, 42188, v333);
                                        }
                                        hW.l[74] = v525;
                                        if (((int)(NativeSupport.raw(42189, v524))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v335 = NativeSupport.newString(stack);
                                            v524 = v335.intern();
                                            v337 = NewGlobalRef(v524);
                                            v524 = sub_46EF4360ED20(env, 42189, v337);
                                        }
                                        hW.l[75] = v524;
                                        if (((int)(NativeSupport.raw(42191, v523))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v339 = NativeSupport.newString(stack);
                                            v523 = v339.intern();
                                            v341 = NewGlobalRef(v523);
                                            v523 = sub_46EF4360ED20(env, 42191, v341);
                                        }
                                        hW.l[76] = v523;
                                        if (((int)(NativeSupport.raw(42193, v522))) != 0) {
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
                                            v343 = NativeSupport.newString(stack);
                                            v522 = v343.intern();
                                            v345 = NewGlobalRef(v522);
                                            v522 = sub_46EF4360ED20(env, 42193, v345);
                                        }
                                        hW.l[77] = v522;
                                        if (((int)(NativeSupport.raw(42195, v521))) != 0) {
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
                                            v347 = NativeSupport.newString(stack);
                                            v521 = v347.intern();
                                            v349 = NewGlobalRef(v521);
                                            v521 = sub_46EF4360ED20(env, 42195, v349);
                                        }
                                        hW.l[78] = v521;
                                        if (((int)(NativeSupport.raw(42197, v520))) != 0) {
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
                                            v351 = NativeSupport.newString(&0x790026000D0029);
                                            v520 = v351.intern();
                                            v353 = NewGlobalRef(v520);
                                            v520 = sub_46EF4360ED20(env, 42197, v353);
                                        }
                                        hW.l[79] = v520;
                                        if (((int)(NativeSupport.raw(42199, v519))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v355 = NativeSupport.newString(stack);
                                            v519 = v355.intern();
                                            v357 = NewGlobalRef(v519);
                                            v519 = sub_46EF4360ED20(env, 42199, v357);
                                        }
                                        hW.l[80] = v519;
                                        if (((int)(NativeSupport.raw(42201, v518))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v359 = NativeSupport.newString(stack);
                                            v518 = v359.intern();
                                            v361 = NewGlobalRef(v518);
                                            v518 = sub_46EF4360ED20(env, 42201, v361);
                                        }
                                        hW.l[81] = v518;
                                        if (((int)(NativeSupport.raw(42203, v517))) != 0) {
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
                                            v363 = NativeSupport.newString(&0x74005000150078);
                                            v517 = v363.intern();
                                            v365 = NewGlobalRef(v517);
                                            v517 = sub_46EF4360ED20(env, 42203, v365);
                                        }
                                        hW.l[82] = v517;
                                        if (((int)(NativeSupport.raw(42204, v516))) != 0) {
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
                                            v367 = NativeSupport.newString(stack);
                                            v516 = v367.intern();
                                            v369 = NewGlobalRef(v516);
                                            v516 = sub_46EF4360ED20(env, 42204, v369);
                                        }
                                        hW.l[83] = v516;
                                        if (((int)(NativeSupport.raw(42205, v515))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v371 = NativeSupport.newString(stack);
                                            v515 = v371.intern();
                                            v373 = NewGlobalRef(v515);
                                            v515 = sub_46EF4360ED20(env, 42205, v373);
                                        }
                                        hW.l[84] = v515;
                                        if (((int)(NativeSupport.raw(42206, v514))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v375 = NativeSupport.newString(stack);
                                            v514 = v375.intern();
                                            v377 = NewGlobalRef(v514);
                                            v514 = sub_46EF4360ED20(env, 42206, v377);
                                        }
                                        hW.l[85] = v514;
                                        if (((int)(NativeSupport.raw(42207, v513))) != 0) {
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
                                            v379 = NativeSupport.newString(&0x2C0036004B001A);
                                            v513 = v379.intern();
                                            v381 = NewGlobalRef(v513);
                                            v513 = sub_46EF4360ED20(env, 42207, v381);
                                        }
                                        hW.l[86] = v513;
                                        if (((int)(NativeSupport.raw(42208, v512))) != 0) {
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
                                            v383 = NativeSupport.newString(&0x22003100530020);
                                            v512 = v383.intern();
                                            v385 = NewGlobalRef(v512);
                                            v512 = sub_46EF4360ED20(env, 42208, v385);
                                        }
                                        hW.l[87] = v512;
                                        if (((int)(NativeSupport.raw(42209, v511))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v387 = NativeSupport.newString(stack);
                                            v511 = v387.intern();
                                            v389 = NewGlobalRef(v511);
                                            v511 = sub_46EF4360ED20(env, 42209, v389);
                                        }
                                        hW.l[88] = v511;
                                        if (((int)(NativeSupport.raw(42210, v510))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v391 = NativeSupport.newString(stack);
                                            v510 = v391.intern();
                                            v393 = NewGlobalRef(v510);
                                            v510 = sub_46EF4360ED20(env, 42210, v393);
                                        }
                                        hW.l[89] = v510;
                                        if (((int)(NativeSupport.raw(42211, v509))) != 0) {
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
                                            v395 = NativeSupport.newString(stack);
                                            v509 = v395.intern();
                                            v397 = NewGlobalRef(v509);
                                            v509 = sub_46EF4360ED20(env, 42211, v397);
                                        }
                                        hW.l[90] = v509;
                                        if (((int)(NativeSupport.raw(42212, v508))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v399 = NativeSupport.newString(stack);
                                            v508 = v399.intern();
                                            v401 = NewGlobalRef(v508);
                                            v508 = sub_46EF4360ED20(env, 42212, v401);
                                        }
                                        hW.l[91] = v508;
                                        if (((int)(NativeSupport.raw(42214, v507))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v403 = NativeSupport.newString(stack);
                                            v507 = v403.intern();
                                            v405 = NewGlobalRef(v507);
                                            v507 = sub_46EF4360ED20(env, 42214, v405);
                                        }
                                        hW.l[92] = v507;
                                        if (((int)(NativeSupport.raw(42215, v506))) != 0) {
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
                                            v407 = NativeSupport.newString(&0x8003100100006);
                                            v506 = v407.intern();
                                            v409 = NewGlobalRef(v506);
                                            v506 = sub_46EF4360ED20(env, 42215, v409);
                                        }
                                        hW.l[93] = v506;
                                        if (((int)(NativeSupport.raw(42217, v505))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v411 = NativeSupport.newString(stack);
                                            v505 = v411.intern();
                                            v413 = NewGlobalRef(v505);
                                            v505 = sub_46EF4360ED20(env, 42217, v413);
                                        }
                                        hW.l[94] = v505;
                                        if (((int)(NativeSupport.raw(42219, v504))) != 0) {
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
                                            v415 = NativeSupport.newString(stack);
                                            v504 = v415.intern();
                                            v417 = NewGlobalRef(v504);
                                            v504 = sub_46EF4360ED20(env, 42219, v417);
                                        }
                                        hW.l[95] = v504;
                                        if (((int)(NativeSupport.raw(42221, v503))) != 0) {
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
                                            v419 = NativeSupport.newString(stack);
                                            v503 = v419.intern();
                                            v421 = NewGlobalRef(v503);
                                            v503 = sub_46EF4360ED20(env, 42221, v421);
                                        }
                                        hW.l[96] = v503;
                                        if (((int)(NativeSupport.raw(42223, v502))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v423 = NativeSupport.newString(stack);
                                            v502 = v423.intern();
                                            v425 = NewGlobalRef(v502);
                                            v502 = sub_46EF4360ED20(env, 42223, v425);
                                        }
                                        hW.l[97] = v502;
                                        if (((int)(NativeSupport.raw(42225, v501))) != 0) {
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
                                            v427 = NativeSupport.newString(stack);
                                            v501 = v427.intern();
                                            v429 = NewGlobalRef(v501);
                                            v501 = sub_46EF4360ED20(env, 42225, v429);
                                        }
                                        hW.l[98] = v501;
                                        if (((int)(NativeSupport.raw(42226, v500))) != 0) {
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
                                            v431 = NativeSupport.newString(stack);
                                            v500 = v431.intern();
                                            v433 = NewGlobalRef(v500);
                                            v500 = sub_46EF4360ED20(env, 42226, v433);
                                        }
                                        hW.l[99] = v500;
                                        if (((int)(NativeSupport.raw(42227, v499))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v435 = NativeSupport.newString(stack);
                                            v499 = v435.intern();
                                            v437 = NewGlobalRef(v499);
                                            v499 = sub_46EF4360ED20(env, 42227, v437);
                                        }
                                        hW.l[100] = v499;
                                        if (((int)(NativeSupport.raw(42230, v498))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v439 = NativeSupport.newString(stack);
                                            v498 = v439.intern();
                                            v441 = NewGlobalRef(v498);
                                            v498 = sub_46EF4360ED20(env, 42230, v441);
                                        }
                                        hW.l[101] = v498;
                                        if (((int)(NativeSupport.raw(42233, v497))) != 0) {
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
                                            v443 = NativeSupport.newString(&0x6005100200039);
                                            v497 = v443.intern();
                                            v445 = NewGlobalRef(v497);
                                            v497 = sub_46EF4360ED20(env, 42233, v445);
                                        }
                                        hW.l[102] = v497;
                                        if (((int)(NativeSupport.raw(42235, v496))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v447 = NativeSupport.newString(stack);
                                            v496 = v447.intern();
                                            v449 = NewGlobalRef(v496);
                                            v496 = sub_46EF4360ED20(env, 42235, v449);
                                        }
                                        hW.l[103] = v496;
                                        if (((int)(NativeSupport.raw(42237, v495))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v451 = NativeSupport.newString(stack);
                                            v495 = v451.intern();
                                            v453 = NewGlobalRef(v495);
                                            v495 = sub_46EF4360ED20(env, 42237, v453);
                                        }
                                        hW.l[104] = v495;
                                        if (((int)(NativeSupport.raw(42239, v494))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v455 = NativeSupport.newString(stack);
                                            v494 = v455.intern();
                                            v457 = NewGlobalRef(v494);
                                            v494 = sub_46EF4360ED20(env, 42239, v457);
                                        }
                                        hW.l[105] = v494;
                                        if (((int)(NativeSupport.raw(42242, v493))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v459 = NativeSupport.newString(stack);
                                            v493 = v459.intern();
                                            v461 = NewGlobalRef(v493);
                                            v493 = sub_46EF4360ED20(env, 42242, v461);
                                        }
                                        hW.l[106] = v493;
                                        if (((int)(NativeSupport.raw(42244, v492))) != 0) {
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
                                            v463 = NativeSupport.newString(stack);
                                            v492 = v463.intern();
                                            v465 = NewGlobalRef(v492);
                                            v492 = sub_46EF4360ED20(env, 42244, v465);
                                        }
                                        hW.l[107] = v492;
                                        if (((int)(NativeSupport.raw(42245, v491))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v467 = NativeSupport.newString(stack);
                                            v491 = v467.intern();
                                            v469 = NewGlobalRef(v491);
                                            v491 = sub_46EF4360ED20(env, 42245, v469);
                                        }
                                        hW.l[108] = v491;
                                        if (((int)(NativeSupport.raw(42246, v490))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v471 = NativeSupport.newString(stack);
                                            v490 = v471.intern();
                                            v473 = NewGlobalRef(v490);
                                            v490 = sub_46EF4360ED20(env, 42246, v473);
                                        }
                                        hW.l[109] = v490;
                                        if (((int)(NativeSupport.raw(42249, v489))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v475 = NativeSupport.newString(stack);
                                            v489 = v475.intern();
                                            v477 = NewGlobalRef(v489);
                                            v489 = sub_46EF4360ED20(env, 42249, v477);
                                        }
                                        hW.l[110] = v489;
                                        if (((int)(NativeSupport.raw(42252, v488))) != 0) {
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
                                            v479 = NativeSupport.newString(stack);
                                            v488 = v479.intern();
                                            v481 = NewGlobalRef(v488);
                                            v488 = sub_46EF4360ED20(env, 42252, v481);
                                        }
                                        hW.l[111] = v488;
                                        if (((int)(NativeSupport.raw(42255, v487))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v483 = NativeSupport.newString(stack);
                                            v487 = v483.intern();
                                            v485 = NewGlobalRef(v487);
                                            v487 = sub_46EF4360ED20(env, 42255, v485);
                                        }
                                        hW.l[112] = v487;
                                        return;
                                    }
        }
                                // label LABEL_254:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v51 = NativeSupport.newString(stack);
                            v594 = v51.intern();
                            v53 = NewGlobalRef(v594);
                            v594 = sub_46EF4360ED20(env, 42110, v53);
                            if (hW.o != 0) {
                                // goto LABEL_36;
                            }
                        }
                        // goto LABEL_254;
                    }
                }
                // goto LABEL_254;
            }
        }
        // goto LABEL_254;
    }

    // native EA: 0x46ef3aebe3c0  ((JJ)Ljava/lang/Class;)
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

        v53 = hW.a(arg0);
        v54 = v53;
        if (hW.l == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= hW.l.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((hW.l[0] == 0) || (v15 = hW.l[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((hW.l[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (hW.class == 0) {
            // goto LABEL_41;
        }
        if (hW.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (hW.o == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, hW.class, hW.o);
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
        if (hW.class == 0) {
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
        if (hW.class == 0) {
            // goto LABEL_41;
        }
        if (hW.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, hW.class, hW.l);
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

    // native EA: 0x46ef3aebeba0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef3aebf020  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (hW.class == 0) {
            // goto LABEL_4;
        }
        if (hW.a == 0) {
            // goto LABEL_4;
        }
        v30 = hW.a(arg0);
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
                if (hW.class == 0) {
                    // goto LABEL_4;
                }
                if (hW.b == 0) {
                    // goto LABEL_4;
                }
                v30 = hW.b(v30);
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

    // native EA: 0x46ef3aebf400  ((JJ)Ljava/lang/reflect/Field;)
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

        if (hW.class == 0) {
            // goto LABEL_4;
        }
        if (hW.a == 0) {
            // goto LABEL_4;
        }
        v150 = hW.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hW.l == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (hW.l == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= hW.l.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (hW.l[0] != 0) {
            v16 = hW.l[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (hW.o == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (hW.o == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < hW.o.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (hW.o[0] != 0) {
                        v150 = hW.o[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (hW.o[0] != 0) {
                            v150 = hW.o[0].substring(v151);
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
                            if (hW.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hW.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = hW.b(v150);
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
                            if (hW.o[0] != 0) {
                                v150 = hW.o[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (hW.o[0] != 0) {
                                    v150 = hW.o[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (hW.o[0] != 0) {
                                        v150 = hW.o[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = hW.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (hW.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = hW.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (hW.l == 0) {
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
                                                if (hW.l == 0) {
                                                    // goto LABEL_182;
                                                }
                                                hW.l[(int)v151] = v124;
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
                                                        if (hW.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (hW.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = hW.b(v150);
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
                                            if (hW.o[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hW.o[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(42118, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 42118, v94);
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
                                                if (((int)(NativeSupport.raw(42123, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 42123, v148);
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
                                            if (hW.o[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hW.o[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = hW.o[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (hW.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (hW.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = hW.b(&0x3A503AB8BB003);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = hW.o[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (hW.class == 0) {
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
        v108 = hW.l[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (hW.l[0] == 0) {
            // goto LABEL_182;
        }
        v150 = hW.l[0].getKey();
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

    // native EA: 0x46ef3aec13e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef3aec1b60  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (hW.class == 0) {
            // goto LABEL_4;
        }
        if (hW.a == 0) {
            // goto LABEL_4;
        }
        v37 = hW.a(arg0);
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
                if (hW.class == 0) {
                    // goto LABEL_4;
                }
                if (hW.b == 0) {
                    // goto LABEL_4;
                }
                v37 = hW.b(v37);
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

    // native EA: 0x46ef3aec3de0  ((JJ)Ljava/lang/reflect/Method;)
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

        if (hW.class == 0) {
            // goto LABEL_4;
        }
        if (hW.a == 0) {
            // goto LABEL_4;
        }
        v315 = hW.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hW.l == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (hW.l == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= hW.l.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((hW.l[0] == 0) || (v16 = hW.l[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = hW.l[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (hW.l[0] != 0) {
                v315 = hW.l[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.o == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.o == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.o.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.o[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.o[0].substring(v316);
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
        if (hW.class == 0) {
            // goto LABEL_4;
        }
        if (hW.b == 0) {
            // goto LABEL_4;
        }
        v315 = hW.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.o[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.o[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.o[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.o[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.o[0].substring(v316);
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
                if (hW.class == 0) {
                    // goto LABEL_4;
                }
                if (hW.b == 0) {
                    // goto LABEL_4;
                }
                v315 = hW.b(v315);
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
        if (hW.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (hW.a == 0) {
                // goto LABEL_4;
            }
            v315 = hW.a(&AbstractMap.SimpleImmutableEntry.o[0]);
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
            if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.o[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(42157, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 42157, v105);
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
            if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.o[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = hW.b(&0x3A503AB8BB003);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.o[0].getInterfaces();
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
                            if (hW.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hW.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = hW.b(v315);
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
                        if (hW.l == 0) {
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
                        if (hW.l == 0) {
                            // goto LABEL_289;
                        }
                        hW.l[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(42163, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 42163, v172);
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
                        if (((int)(NativeSupport.raw(42166, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 42166, v197);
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
                        if (hW.l[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hW.l[0].getName();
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
                        if (hW.l[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hW.l[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.o[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.o[0][0];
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
                                if (((int)(NativeSupport.raw(42169, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 42169, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.o[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.o[0].toString();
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
                        if (hW.class == 0) {
                            // goto LABEL_4;
                        }
                        if (hW.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = hW.b(&0x3A503AB8BB003);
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
            if (hW.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.l == 0) {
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
        if (Class.l == 0) {
            // goto LABEL_289;
        }
        Class.l[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3aec1fc0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 214)) > 0x22) || (, !(_bittest64(&0x400000021, (int)(v139 + 42))))) {
            if (((int)v139) != 163) {
                if (hW.class == 0) {
                    // goto LABEL_19;
                }
                if (hW.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (hW.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, hW.class, hW.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (hW.l == 0) {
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
                v139 = NativeSupport.raw(a1, hW.class, hW.l);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (hW.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, hW.class, hW.a, arg4);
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
                                    if (v139 == 198) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 114) {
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
        if (hW.class == 0) {
            // goto LABEL_19;
        }
        if (hW.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, hW.class, hW.c, arg4);
        v20 = env;
        if (hW.l == 0) {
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
        v139 = NativeSupport.raw(a1, hW.class, hW.l);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (hW.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, hW.class, hW.a, arg4);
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
                            case 248:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 219:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 163:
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
        if (((int)(NativeSupport.raw(42220, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 42220, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(42222, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 42222, v111);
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
        if (((int)(NativeSupport.raw(42224, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 42224, v114);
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

    // native EA: 0x46ef3aec7300  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = hW.a(arg0);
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

    // native EA: 0x46ef3aec7980  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (hW.class == 0) {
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
        if (hW.class == 0) {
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
        if (((int)(NativeSupport.raw(42177, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 42177, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(42178, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 42178, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(42180, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 42180, v79);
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
            super.<init>(v86, hW.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3aec8b30  (()V)
    // lift confidence: low
    private static void _bee64a762bbfb51dc85cf4fa48456dbe() {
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
            long v156;
            int v157;
            long v167;
            long v172;
            long v174;
            long v175;
            long v177;
            long v191;
            long v192;
            long v194;
            long v198;
            long v200;
            long v202;
            long v204;
            long v206;
            long v208;
            long v210;
            long v212;
            long v214;
            int v230;
            int v232;
            long v234;
            int v235;
            long v237;
            int v238;
            long v240;
            int v241;
            long v243;
            int v244;
            int v246;
            int v250;
            long v251;
            int v252;
            long v253;
            int v254;
            long v255;
            int v256;
            long v257;
            int v258;
            long v259;
            int v260;
            long v261;
            int v262;
            long v263;
            int v264;
            long v265;
            int v266;
            int v275;
            long v279;
            long v286;
            long v288;
            long v290;
            long v291;
            long v293;
            long v296;
            long v298;
            long v300;
            long v302;
            long v304;
            long v306;
            long v308;
            long v310;
            int v317;
            int v321;
            long v330;
            long v337;
            long v338;
            long v339;
            long v340;
            long v344;
            long v345;
            long v347;
            long v348;
            long v349;
            long v362;
            int v363;
            long v364;
            long v365;
            long v366;
            long v367;
            long v368;
            long v369;
            long v370;
            long v371;
            long v372;
            long v373;
            int v435;
            int v438;
            Object[] v439 = new Object[2];
            Object[] v441 = new Object[2];
            Object[] v443 = new Object[2];
            Object[] v445 = new Object[4];
            Object[] v447 = new Object[4];
            Object[] v448 = new Object[8];
            Object[] v450 = new Object[6];
            Object[] v451 = new Object[97];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v337 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v337 == 0) {
            // goto LABEL_351;
        }
        v337 = v337.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.sz == 0) {
            // goto LABEL_4;
        }
        v337 = odd.sz(v337);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hW.class == 0) {
            // goto LABEL_4;
        }
        if (hW.a == 0) {
            // goto LABEL_4;
        }
        hW.a = v337;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v337 = 113;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v337 = new Object[(int)v337];
        if (v337 == 0) {
            // goto LABEL_4;
        }
        if (hW.l == 0) {
            // goto LABEL_4;
        }
        hW.l = v337;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v337 = 113;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v337 = new String[(int)v337];
        if (v337 == 0) {
            // goto LABEL_4;
        }
        if (hW.o == 0) {
            // goto LABEL_4;
        }
        hW.o = v337;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hW.a == 0) {
            // goto LABEL_4;
        }
        hW.a();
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
        v339.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_351;
        }
        super.<init>(v339);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hW.class == 0) {
            // goto LABEL_4;
        }
        if (hW.f == 0) {
            // goto LABEL_4;
        }
        hW.f = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hW.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v30 = hW.a ^ 0x52293052AD88;
        if (((int)(NativeSupport.raw(42190, v373))) != 0) {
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
            v373 = v49.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v51 = NewGlobalRef(v373);
            v31 = sub_46EF4360ED20(env, 42190, v51);
        }
        v337 = Cipher.getInstance(v31);
        v338 = (int)(((int)(v337 >>> 32)) >>> 32);
        v338 = 2;
        if (((int)(NativeSupport.raw(42192, v372))) != 0) {
        } else {
            __rdtsc();
            v52 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v372 = v52.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v54 = NewGlobalRef(v372);
            v36 = sub_46EF4360ED20(env, 42192, v54);
        }
        v339.m256i_i64[0] = v36;
        v339.m256i_i64[0] = SecretKeyFactory.getInstance(v339);
        v339.m256i_i32[2] = 8;
        v40 = new byte[8];
        v339.m256i_i64[1] = v40;
        if (v40 != 0) {
            v339.m256i_i64[2] = v40;
            v339.m256i_i32[6] = 0;
            v42 = HIBYTE(hW.a);
            v340 = (int)(((int)(v42 >>> 32)) >>> 32);
            v349 = (byte)v42;
            v340 = (byte)v42;
            if ((v339.m256i_i32[6] >= v40.length) || (v339.m256i_i32[6] < 0)) {
                // goto LABEL_339;
            }
            NativeSupport.setByteArrayRegion(v40, v339.m256i_u32[6], 1, v340);
            do {
                v339.m256i_i64[2] = v339.m256i_i64[1];
                v339.m256i_i32[6] = 1;
                v340 = (int)((byte)(((long)(v30 << 8)) >> 56));
                if (v339.m256i_i64[1] == 0) {
                    // goto LABEL_351;
                }
                v58 = v339.m256i_i64[1].length;
                if ((v339.m256i_i32[6] >= v58) || (v339.m256i_i32[6] < 0)) {
                    // goto LABEL_339;
                }
                NativeSupport.setByteArrayRegion(v339.m256i_i64[1], v339.m256i_u32[6], 1, v340);
                if (0 >= 0xFF) {
                    v438 = *v339.m256i_i8;
                    *v339.m256i_i8 = v438;
                } else {
                    v56 = 0 + 1;
                }
                v339.m256i_i32[4] = ++v46;
                v339.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v339.m256i_i64[2] = new DESKeySpec();
            if (v339.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v339.m256i_u64[2]) = *(v339.m256i_u64[1]);
            v339.m256i_i64[1] = v339.m256i_i64[3];
            v339.m256i_i64[2] = v339.m256i_i64[3];
            v339.m256i_i64[3] = v339.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v339.m256i_i64[2] == 0) {
                // goto LABEL_351;
            }
            super.<init>(v339.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v339.m256i_i64[0] == 0) {
                // goto LABEL_351;
            }
            v339.m256i_i64[0] = v339.m256i_i64[0].generateSecret(v339.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v65 = new IvParameterSpec();
            v339.m256i_i64[1] = v65;
            if (v65 == 0) {
                // goto LABEL_4;
            }
            v339.m256i_i64[2] = v65;
            v339.m256i_i32[6] = 8;
            v339.m256i_i64[3] = new byte[8];
            if (v339.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v339.m256i_i64[2] == 0) {
                // goto LABEL_351;
            }
            super.<init>(v339.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v337 == 0) {
                // goto LABEL_351;
            }
            v337.init(v338);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v337 = 2;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v72 = new String[(int)v337];
            if (v72 == 0) {
                // goto LABEL_4;
            }
            v337 = 0;
            if (((int)(NativeSupport.raw(42194, v371))) != 0) {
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
                v371 = v75.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v77 = NewGlobalRef(v371);
                v74 = sub_46EF4360ED20(env, 42194, v77);
            }
            v337 = sub_46EF4360F510(env, v74);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v362 = v337;
            while (1) {
                v345 = v56;
                v347 = 0;
                v83 = (-1) + 1;
                v338 = (-1) + 1;
                v84 = (int)(((int)(v338 >>> 32)) >>> 32);
                v339.m256i_i32[2] = 16;
                v84 = (16 + (-1)) + 1;
                v339.m256i_i64[0] = v84;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (v74 == 0) {
                    // goto LABEL_351;
                }
                v337 = v74.substring(v338);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v338 = -1;
                if (((int)(NativeSupport.raw(42196, v370))) != 0) {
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
                    v370 = v88.intern();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v90 = NewGlobalRef(v370);
                    v87 = sub_46EF4360ED20(env, 42196, v90);
                }
                v339.m256i_i64[0] = v87;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.getBytes == 0) {
                    // goto LABEL_4;
                }
                if (v337 == 0) {
                    // goto LABEL_351;
                }
                v338 = v337.getBytes(v339);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v339.m256i_i64[0] = v338;
                if (Cipher.class == 0) {
                    // goto LABEL_4;
                }
                if (self.doFinal == 0) {
                    // goto LABEL_4;
                }
                if (v337 == 0) {
                    // goto LABEL_351;
                }
                v338 = v337.doFinal(v339);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (hW.class == 0) {
                    // goto LABEL_4;
                }
                if (hW.a == 0) {
                    // goto LABEL_4;
                }
                v338 = hW.a(v338);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                if (v338 == 0) {
                    // goto LABEL_351;
                }
                v338 = v338.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v345) < 0xFF) {
                    v104 = v345 + 1;
        }
                v344 = 0;
                v339.m256i_i32[0] = v347;
                v339.m256i_i64[0] = v338;
                if (v72 == 0) {
                    // goto LABEL_351;
                }
                v72[(int)v347] = v338;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v337 = 16 + v83;
                v338 = __PAIR64__((int)(v337 >>> 32), v362);
                if ((16 + v83) >= ((int)v362)) {
                    break;
                }
                v338 = 16 + v83;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.charAt == 0) {
                    // goto LABEL_4;
                }
                if (v74 == 0) {
                    // goto LABEL_351;
                }
                v337 = v74.charAt(v338);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v344) == 255) {
                } else {
                    v109 = v344 + 1;
                }
                v81 = v347 + 1;
            }
            if (hW.class == 0) {
                // goto LABEL_4;
            }
            if (hW.c == 0) {
                // goto LABEL_4;
            }
            hW.c = v72;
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
            if (hW.class == 0) {
                // goto LABEL_4;
            }
            if (hW.d == 0) {
                // goto LABEL_4;
            }
            hW.d = v116;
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
            v339.m256i_i32[0] = 13;
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v123 == 0) {
                // goto LABEL_351;
            }
            super.<init>(v339);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (hW.class == 0) {
                // goto LABEL_4;
            }
            if (hW.k == 0) {
                // goto LABEL_4;
            }
            hW.k = v123;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(42198, v369))) != 0) {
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
                v369 = v129.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v131 = NewGlobalRef(v369);
                v128 = sub_46EF4360ED20(env, 42198, v131);
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (Cipher.getInstance == 0) {
                // goto LABEL_4;
            }
            v337 = Cipher.getInstance(v128);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v338 = (int)(((int)(v337 >>> 32)) >>> 32);
            v338 = 2;
            if (((int)(NativeSupport.raw(42200, v368))) != 0) {
            } else {
                __rdtsc();
                v137 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v368 = v137.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v139 = NewGlobalRef(v368);
                v136 = sub_46EF4360ED20(env, 42200, v139);
            }
            v339.m256i_i64[0] = v136;
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.getInstance == 0) {
                // goto LABEL_4;
            }
            v339.m256i_i64[0] = SecretKeyFactory.getInstance(v339);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v339.m256i_i32[2] = 8;
            v143 = new byte[8];
            v339.m256i_i64[1] = v143;
            if (v143 == 0) {
                // goto LABEL_4;
            }
            v339.m256i_i64[2] = v143;
            v339.m256i_i32[6] = 0;
            v340 = __PAIR64__((int)(v42 >>> 32), v349);
            if ((v339.m256i_i32[6] >= v143.length) || (v339.m256i_i32[6] < 0)) {
                // label LABEL_339:
                // goto LABEL_352;
            }
            NativeSupport.setByteArrayRegion(v143, v339.m256i_u32[6], 1, v340);
            do {
                v339.m256i_i64[2] = v339.m256i_i64[1];
                v344 = 1;
                v339.m256i_i32[6] = 1;
                v156 = ((long)(v30 << 8)) >> 56;
                v340 = (int)(((int)(v156 >>> 32)) >>> 32);
                v340 = (byte)v156;
                if (v339.m256i_i64[1] == 0) {
                    // goto LABEL_351;
                }
                v157 = v339.m256i_i64[1].length;
                if ((v339.m256i_i32[6] >= v157) || (v339.m256i_i32[6] < 0)) {
                    // goto LABEL_339;
                }
                NativeSupport.setByteArrayRegion(v339.m256i_i64[1], v339.m256i_u32[6], 1, v340);
                if (v344 >= 0xFF) {
                    v435 = *v339.m256i_i8;
                    *v339.m256i_i8 = v435;
                } else {
                    ++v149;
                }
                v148 = v344 + 1;
                v339.m256i_i32[4] = v344 + 1;
                v339.m256i_i32[6] = 8;
                v147 = 8 + 8;
            } while (v147 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v339.m256i_i64[2] = new DESKeySpec();
            if (v339.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v339.m256i_u64[2]) = *(v339.m256i_u64[1]);
            v339.m256i_i64[1] = v339.m256i_i64[3];
            v339.m256i_i64[2] = v339.m256i_i64[3];
            v339.m256i_i64[3] = v339.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v339.m256i_i64[2] == 0) {
                // goto LABEL_351;
            }
            super.<init>(v339.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v339.m256i_i64[0] == 0) {
                // goto LABEL_351;
            }
            v339.m256i_i64[0] = v339.m256i_i64[0].generateSecret(v339.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v167 = new IvParameterSpec();
            v339.m256i_i64[1] = v167;
            if (v167 == 0) {
                // goto LABEL_4;
            }
            v339.m256i_i64[2] = v167;
            v339.m256i_i32[6] = 8;
            v339.m256i_i64[3] = new byte[8];
            if (v339.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v339.m256i_i64[2] == 0) {
                // goto LABEL_351;
            }
            super.<init>(v339.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v337 == 0) {
                // goto LABEL_351;
            }
            v337.init(v338);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v337 = 46;
            v172 = new long[46];
            if (v172 == 0) {
                // goto LABEL_4;
            }
            v337 = 0;
            if (((int)(NativeSupport.raw(42202, v367))) != 0) {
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
                v175 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v367 = v175.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v177 = NewGlobalRef(v367);
                v174 = sub_46EF4360ED20(env, 42202, v177);
            }
            v337 = sub_46EF4360F510(env, v174);
            v338 = 0;
            v339.m256i_i32[0] = 8;
            // label LABEL_212:
            v348 = v337;
            v344 = 8;
            if (v174 == 0) {
                // goto LABEL_351;
            }
            v337 = v174.substring(v338);
            if (((int)(NativeSupport.raw(42213, v366))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v192 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v366 = v192.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v194 = NewGlobalRef(v366);
                v191 = sub_46EF4360ED20(env, 42213, v194);
            }
            if (v337 != 0) {
                v337 = v337.getBytes(v191);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v338 = 0;
                v339.m256i_i64[0] = v337;
                v339.m256i_i32[2] = 0;
                if (v337 != 0) {
                    if ((v339.m256i_i32[2] < v337.length) && (v339.m256i_i32[2] >= 0)) {
                        v198 = GetPrimitiveArrayCritical(v337, 0);
                        v339.m256i_i32[0] = *(v198 + v339.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v337, v198, 2);
                        v339.m256i_i64[0] = ((long)v339.m256i_u32[0]) << 56;
                        v339.m256i_i64[1] = v337;
                        v339.m256i_i32[4] = 1;
                        if ((v339.m256i_i32[4] < v337.length) && (v339.m256i_i32[4] >= 0)) {
                            v200 = GetPrimitiveArrayCritical(v337, 0);
                            v339.m256i_i32[2] = *(v200 + v339.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v337, v200, 2);
                            v339.m256i_i64[2] = 2;
                            v339.m256i_i64[0] = ((long)v339.m256i_u8[8]) << 48;
                            v339.m256i_i64[1] = v337;
                            if ((v339.m256i_i32[4] < v337.length) && (v339.m256i_i32[4] >= 0)) {
                                v202 = GetPrimitiveArrayCritical(v337, 0);
                                v339.m256i_i32[2] = *(v202 + v339.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v337, v202, 2);
                                v339.m256i_i64[2] = 3;
                                v339.m256i_i64[0] = ((long)v339.m256i_u8[8]) << 40;
                                v339.m256i_i64[1] = v337;
                                if ((v339.m256i_i32[4] < v337.length) && (v339.m256i_i32[4] >= 0)) {
                                    v204 = GetPrimitiveArrayCritical(v337, 0);
                                    v339.m256i_i32[2] = *(v204 + v339.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v337, v204, 2);
                                    v339.m256i_i64[2] = 4;
                                    v339.m256i_i64[0] = ((long)v339.m256i_u8[8]) << 32;
                                    v339.m256i_i64[1] = v337;
                                    if ((v339.m256i_i32[4] < v337.length) && (v339.m256i_i32[4] >= 0)) {
                                        v206 = GetPrimitiveArrayCritical(v337, 0);
                                        v339.m256i_i32[2] = *(v206 + v339.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v337, v206, 2);
                                        v339.m256i_i64[2] = 5;
                                        v339.m256i_i64[0] = (int)(v339.m256i_i32[2] << 24);
                                        v339.m256i_i64[1] = v337;
                                        if ((v339.m256i_i32[4] < v337.length) && (v339.m256i_i32[4] >= 0)) {
                                            v208 = GetPrimitiveArrayCritical(v337, 0);
                                            v339.m256i_i32[2] = *(v208 + v339.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v337, v208, 2);
                                            v339.m256i_i64[2] = 6;
                                            v339.m256i_i64[0] = v339.m256i_u8[8] << 16;
                                            v339.m256i_i64[1] = v337;
                                            if ((v339.m256i_i32[4] < v337.length) && (v339.m256i_i32[4] >= 0)) {
                                                v210 = GetPrimitiveArrayCritical(v337, 0);
                                                v339.m256i_i32[2] = *(v210 + v339.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v337, v210, 2);
                                                v339.m256i_i64[2] = 7;
                                                v339.m256i_i64[0] = (int)(v339.m256i_i16[4] << 8);
                                                v339.m256i_i64[1] = v337;
                                                if ((v339.m256i_i32[4] < v337.length) && (v339.m256i_i32[4] >= 0)) {
                                                    v212 = GetPrimitiveArrayCritical(v337, 0);
                                                    v339.m256i_i32[2] = *(v212 + v339.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v337, v212, 2);
                                                    v339.m256i_i64[0] = v339.m256i_u8[8];
                                                    v339.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v339.m256i_u64[1]) = *v339.m256i_i8;
                                                    v339.m256i_i64[0] = v339.m256i_i64[2];
                                                    v339.m256i_i32[2] = 8;
                                                    v214 = new byte[8];
                                                    v339.m256i_i64[1] = v214;
                                                    if (v214 != 0) {
                                                        v363 = 0 + 1;
                                                        while (1) {
                                                            v349 = v344;
                                                            v348 = v348;
                                                            v339.m256i_i64[2] = v214;
                                                            v339.m256i_i32[6] = 0;
                                                            v340 = (int)(SHIBYTE(v339.m256i_i64[1]));
                                                            if (v339.m256i_i32[6] >= v214.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v214, v339.m256i_u32[6], 1, v340, String.class);
                                                            v339.m256i_i64[2] = v339.m256i_i64[1];
                                                            v339.m256i_i32[6] = 1;
                                                            v340 = (int)(SBYTE6(v339.m256i_i64[1]));
                                                            v230 = v339.m256i_i64[1].length;
                                                            if (v339.m256i_i32[6] >= v230) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v339.m256i_i64[1], v339.m256i_u32[6], 1, v340);
                                                            v339.m256i_i64[2] = v339.m256i_i64[1];
                                                            v339.m256i_i32[6] = 2;
                                                            v340 = (int)(SBYTE5(v339.m256i_i64[1]));
                                                            v232 = v339.m256i_i64[1].length;
                                                            if (v339.m256i_i32[6] >= v232) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v339.m256i_i64[1], v339.m256i_u32[6], 1, v340);
                                                            v339.m256i_i64[2] = v339.m256i_i64[1];
                                                            v339.m256i_i32[6] = 3;
                                                            v234 = (int)(v339.m256i_i64[1] >>> 32);
                                                            v234 = SBYTE4(v339.m256i_i64[1]);
                                                            v235 = v339.m256i_i64[1].length;
                                                            if (v339.m256i_i32[6] >= v235) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v339.m256i_i64[1], v339.m256i_u32[6], 1, v234);
                                                            v339.m256i_i64[2] = v339.m256i_i64[1];
                                                            v339.m256i_i32[6] = 4;
                                                            v237 = v339.m256i_i64[1] >> 24;
                                                            v237 = SBYTE3(v339.m256i_i64[1]);
                                                            v238 = v339.m256i_i64[1].length;
                                                            if (v339.m256i_i32[6] >= v238) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v339.m256i_i64[1], v339.m256i_u32[6], 1, v237);
                                                            v339.m256i_i64[2] = v339.m256i_i64[1];
                                                            v339.m256i_i32[6] = 5;
                                                            v240 = v339.m256i_i64[1] >> 16;
                                                            v240 = SBYTE2(v339.m256i_i64[1]);
                                                            v241 = v339.m256i_i64[1].length;
                                                            if (v339.m256i_i32[6] >= v241) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v339.m256i_i64[1], v339.m256i_u32[6], 1, v240);
                                                            v339.m256i_i64[2] = v339.m256i_i64[1];
                                                            v339.m256i_i32[6] = 6;
                                                            v243 = v339.m256i_i64[1] >> 8;
                                                            v243 = SBYTE1(v339.m256i_i64[1]);
                                                            v244 = v339.m256i_i64[1].length;
                                                            if (v339.m256i_i32[6] >= v244) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v339.m256i_i64[1], v339.m256i_u32[6], 1, v243);
                                                            v339.m256i_i64[2] = v339.m256i_i64[1];
                                                            v339.m256i_i32[6] = 7;
                                                            v340 = (int)(((int)(v339.m256i_i64[1] >>> 32)) >>> 32);
                                                            v340 = (byte)v339.m256i_i64[1];
                                                            v246 = v339.m256i_i64[1].length;
                                                            if ((v339.m256i_i32[6] >= v246) || (v339.m256i_i32[6] < 0)) {
                                                                // goto LABEL_339;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v339.m256i_i64[1], v339.m256i_u32[6], 1, v340);
                                                            v339.m256i_i64[1] = v337;
                                                            v339.m256i_i64[2] = v339.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v339.m256i_i64[1] == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            v339.m256i_i64[1] = v339.m256i_i64[1].doFinal(v339.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v339.m256i_i32[4] = 0;
                                                            if (v339.m256i_i64[1] == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            v250 = v339.m256i_i64[1].length;
                                                            if (v339.m256i_i32[4] >= v250) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v251 = GetPrimitiveArrayCritical(v339.m256i_i64[1], 0);
                                                            v339.m256i_i32[2] = *(v251 + v339.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v339.m256i_i64[1], v251, 2);
                                                            v339.m256i_i64[1] = ((long)v339.m256i_u32[2]) << 56;
                                                            v339.m256i_i64[2] = v339.m256i_i64[1];
                                                            v339.m256i_i32[6] = 1;
                                                            v252 = v339.m256i_i64[1].length;
                                                            if (v339.m256i_i32[6] >= v252) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v253 = GetPrimitiveArrayCritical(v339.m256i_i64[1], 0);
                                                            v339.m256i_i32[4] = *(v253 + v339.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v339.m256i_i64[1], v253, 2);
                                                            v339.m256i_i64[3] = 2;
                                                            v339.m256i_i64[1] = ((long)v339.m256i_u8[16]) << 48;
                                                            v339.m256i_i64[2] = v339.m256i_i64[1];
                                                            v254 = v339.m256i_i64[1].length;
                                                            if (v339.m256i_i32[6] >= v254) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v255 = GetPrimitiveArrayCritical(v339.m256i_i64[1], 0);
                                                            v339.m256i_i32[4] = *(v255 + v339.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v339.m256i_i64[1], v255, 2);
                                                            v339.m256i_i64[3] = 3;
                                                            v339.m256i_i64[1] = ((long)v339.m256i_u8[16]) << 40;
                                                            v339.m256i_i64[2] = v339.m256i_i64[1];
                                                            v256 = v339.m256i_i64[1].length;
                                                            if (v339.m256i_i32[6] >= v256) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v257 = GetPrimitiveArrayCritical(v339.m256i_i64[1], 0);
                                                            v339.m256i_i32[4] = *(v257 + v339.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v339.m256i_i64[1], v257, 2);
                                                            v339.m256i_i64[3] = 4;
                                                            v339.m256i_i64[1] = ((long)v339.m256i_u8[16]) << 32;
                                                            v339.m256i_i64[2] = v339.m256i_i64[1];
                                                            v258 = v339.m256i_i64[1].length;
                                                            if (v339.m256i_i32[6] >= v258) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v259 = GetPrimitiveArrayCritical(v339.m256i_i64[1], 0);
                                                            v339.m256i_i32[4] = *(v259 + v339.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v339.m256i_i64[1], v259, 2);
                                                            v339.m256i_i64[3] = 5;
                                                            v339.m256i_i64[1] = (int)(v339.m256i_i32[4] << 24);
                                                            v339.m256i_i64[2] = v339.m256i_i64[1];
                                                            v260 = v339.m256i_i64[1].length;
                                                            if (v339.m256i_i32[6] >= v260) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v261 = GetPrimitiveArrayCritical(v339.m256i_i64[1], 0);
                                                            v339.m256i_i32[4] = *(v261 + v339.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v339.m256i_i64[1], v261, 2);
                                                            v339.m256i_i64[3] = 6;
                                                            v339.m256i_i64[1] = v339.m256i_u8[16] << 16;
                                                            v339.m256i_i64[2] = v339.m256i_i64[1];
                                                            v262 = v339.m256i_i64[1].length;
                                                            if (v339.m256i_i32[6] >= v262) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[6] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v263 = GetPrimitiveArrayCritical(v339.m256i_i64[1], 0);
                                                            v339.m256i_i32[4] = *(v263 + v339.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v339.m256i_i64[1], v263, 2);
                                                            v339.m256i_i64[3] = 7;
                                                            v339.m256i_i64[1] = (int)(v339.m256i_i16[8] << 8);
                                                            v339.m256i_i64[2] = v339.m256i_i64[1];
                                                            v264 = v339.m256i_i64[1].length;
                                                            if ((v339.m256i_i32[6] >= v264) || (v339.m256i_i32[6] < 0)) {
                                                                // goto LABEL_339;
                                                            }
                                                            v265 = GetPrimitiveArrayCritical(v339.m256i_i64[1], 0);
                                                            v339.m256i_i32[4] = *(v265 + v339.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v339.m256i_i64[1], v265, 2);
                                                            v339.m256i_i64[3] = 255;
                                                            v339.m256i_i64[1] = v339.m256i_u8[16];
                                                            *(v339.m256i_u64[1]) = *v339.m256i_i8;
                                                            v339.m256i_i64[0] = v339.m256i_i64[2];
                                                            if (0 >= 0xFF) {
                                                            } else {
                                                                v266 = 0 + 1;
                                                            }
                                                            if (v339.m256i_i32[2] != 0) {
                                                                if (v172 == 0) {
                                                                    // goto LABEL_351;
                                                                }
                                                                if ((((int)v338) >= v172.length) || (((int)v338) < 0)) {
                                                                    // goto LABEL_339;
                                                                }
                                                                SetLongArrayRegion(v172, (int)v338, 1, v339.m256i_i64[0], Cipher.class);
                                                                v337 = v349;
                                                                v338 = v348;
                                                                if (((int)v349) < ((int)v348)) {
                                                                    if (v266 == 255) {
                                                                    } else {
                                                                        v317 = v266 + 1;
                                                                    }
                                                                    v338 = v349;
                                                                    v321 = v349 + 8;
                                                                    v339.m256i_i32[0] = v349 + 8;
                                                                    // goto LABEL_212;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(42216, v365))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v286 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v365 = v286.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v288 = NewGlobalRef(v365);
                                                                    v279 = sub_46EF4360ED20(env, 42216, v288);
                                                                }
                                                                v337 = sub_46EF4360F510(env, v279);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v337 == 0) {
                                                                    // goto LABEL_351;
                                                                }
                                                                if ((((int)v279) >= v337.length) || (((int)v279) < 0)) {
                                                                    // goto LABEL_339;
                                                                }
                                                                SetLongArrayRegion(v172, (int)v279, 1, v339.m256i_i64[0], String.class);
                                                                v337 = v349;
                                                                v338 = v348;
                                                                if (((int)v349) >= ((int)v348)) {
                                                                    hW.h = v172;
                                                                    v330 = new ConcurrentHashMap();
                                                                    if (v330 != 0) {
                                                                        if (v330 == 0) {
                                                                            // goto LABEL_351;
                                                                        }
                                                                        super.<init>();
                                                                        hW.j = v330;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v266 == 255) {
                                                                    // goto LABEL_303;
                                                                }
                                                                ++v275;
                                                            }
                                                            // label LABEL_303:
                                                            v345 = 0;
                                                            v349 = v348;
                                                            v338 = v349;
                                                            v347 = v349 + 8;
                                                            v339.m256i_i32[0] = v349 + 8;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v174 == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            v337 = v174.substring(v338);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(42218, v364))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v291 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v364 = v291.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v293 = NewGlobalRef(v364);
                                                                v290 = sub_46EF4360ED20(env, 42218, v293);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v337 == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            v337 = v337.getBytes(v290);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v338 = v363;
                                                            v339.m256i_i64[0] = v337;
                                                            v339.m256i_i32[2] = 0;
                                                            if (v337 == 0) {
                                                                // goto LABEL_351;
                                                            }
                                                            if (v339.m256i_i32[2] >= v337.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[2] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v296 = GetPrimitiveArrayCritical(v337, 0);
                                                            v339.m256i_i32[0] = *(v296 + v339.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v337, v296, 2);
                                                            v339.m256i_i64[0] = ((long)v339.m256i_u32[0]) << 56;
                                                            v339.m256i_i64[1] = v337;
                                                            v339.m256i_i32[4] = 1;
                                                            if (v339.m256i_i32[4] >= v337.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v298 = GetPrimitiveArrayCritical(v337, 0);
                                                            v339.m256i_i32[2] = *(v298 + v339.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v337, v298, 2);
                                                            v339.m256i_i64[2] = 2;
                                                            v339.m256i_i64[0] = ((long)v339.m256i_u8[8]) << 48;
                                                            v339.m256i_i64[1] = v337;
                                                            if (v339.m256i_i32[4] >= v337.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v300 = GetPrimitiveArrayCritical(v337, 0);
                                                            v339.m256i_i32[2] = *(v300 + v339.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v337, v300, 2);
                                                            v339.m256i_i64[2] = 3;
                                                            v339.m256i_i64[0] = ((long)v339.m256i_u8[8]) << 40;
                                                            v339.m256i_i64[1] = v337;
                                                            if (v339.m256i_i32[4] >= v337.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v302 = GetPrimitiveArrayCritical(v337, 0);
                                                            v339.m256i_i32[2] = *(v302 + v339.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v337, v302, 2);
                                                            v339.m256i_i64[2] = 4;
                                                            v339.m256i_i64[0] = ((long)v339.m256i_u8[8]) << 32;
                                                            v339.m256i_i64[1] = v337;
                                                            if (v339.m256i_i32[4] >= v337.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v304 = GetPrimitiveArrayCritical(v337, 0);
                                                            v339.m256i_i32[2] = *(v304 + v339.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v337, v304, 2);
                                                            v339.m256i_i64[2] = 5;
                                                            v339.m256i_i64[0] = (int)(v339.m256i_i32[2] << 24);
                                                            v339.m256i_i64[1] = v337;
                                                            if (v339.m256i_i32[4] >= v337.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v306 = GetPrimitiveArrayCritical(v337, 0);
                                                            v339.m256i_i32[2] = *(v306 + v339.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v337, v306, 2);
                                                            v339.m256i_i64[2] = 6;
                                                            v339.m256i_i64[0] = v339.m256i_u8[8] << 16;
                                                            v339.m256i_i64[1] = v337;
                                                            if (v339.m256i_i32[4] >= v337.length) {
                                                                // goto LABEL_339;
                                                            }
                                                            if (v339.m256i_i32[4] < 0) {
                                                                // goto LABEL_339;
                                                            }
                                                            v308 = GetPrimitiveArrayCritical(v337, 0);
                                                            v339.m256i_i32[2] = *(v308 + v339.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v337, v308, 2);
                                                            v339.m256i_i64[2] = 7;
                                                            v339.m256i_i64[0] = (int)(v339.m256i_i16[4] << 8);
                                                            v339.m256i_i64[1] = v337;
                                                            if ((v339.m256i_i32[4] >= v337.length) || (v339.m256i_i32[4] < 0)) {
                                                                // goto LABEL_339;
                                                            }
                                                            v310 = GetPrimitiveArrayCritical(v337, 0);
                                                            v339.m256i_i32[2] = *(v310 + v339.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v337, v310, 2);
                                                            *v339.m256i_i8 = v339.m256i_u8[8] | ((int)v339.m256i_u64[0]);
                                                            *(v339.m256i_u64[1]) = *v339.m256i_i8;
                                                            v339.m256i_i64[0] = v339.m256i_i64[2];
                                                            v339.m256i_i32[2] = 8;
                                                            v339.m256i_i64[1] = new byte[8];
                                                            ++v363;
                                                            if (v339.m256i_i64[1] == 0) {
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
