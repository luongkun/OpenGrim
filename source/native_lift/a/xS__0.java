package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/xS  (readable: NoFriendDamage)
// module: No Friend Damage
public class xS extends xC {

    private static long a; // J
    private static long b; // J
    private static Object[] c; // [Ljava/lang/Object;
    private static String[] d; // [Ljava/lang/String;

    public xS() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef42be5020  ((La/JL;)V)
    // lift confidence: low
    public void b(JL arg0) {
            long v9;
            long v14;
            long v15;
            long v19;
            long v21;
            long v26;
            long v27;
            long v31;
            long v36;
            long v37;
            long v43;
            long v44;
            long v48;
            long v50;
            long v52;
            long v54;
            long v56;
            long v63;
            long v68;
            long v74;
            long v77;
            long v79;
            long v85;
            long v87;
            long v89;
            long v92;
            long v97;
            long v103;
            long v106;
            long v114;
            long v116;
            long v120;
            long v121;
            long v123;
            long v126;
            long v127;
            long v133;
            long v134;
            long v138;
            long v140;
            long v141;
            long v147;
            long v149;
            long v151;
            long v157;
            long v158;
            long v162;
            long v163;
            long v166;
            long v171;
            long v173;
            long v175;
            long v182;
            long v187;
            long v190;
            long v198;
            long v200;
            long v206;
            long v208;
            long v210;
            long v211;
            long v218;
            long v222;
            long v225;
            long v229;
            long v232;
            long v235;
            long v237;
            long v243;
            long v245;
            long v248;
            long v252;
            long v254;
            long v259;
            long v260;
            long v265;
            long v267;
            long v271;
            long v272;
            long v275;
            long v281;
            long v282;
            long v286;
            long v288;
            long v290;
            long v297;
            long v302;
            long v305;
            long v313;
            long v315;
            long v321;
            long v324;
            long v330;
            long v331;
            long v335;
            byte v337;
            long v339;
            long v344;
            long v350;
            long v351;
            long v357;
            long v359;
            long v365;
            long v375;
            long v378;
            long v383;
            long v387;
            long v389;
            long v395;
            long v397;
            long v399;
            long v405;
            long v408;
            long v410;
            long v413;
            long v416;
            long v424;
            long v429;
            long v434;
            long v437;
            long v439;
            long v445;
            long v454;
            long v455;
            long v463;
            long v464;
            long v465;
            long v467;

        if (((int)(NativeSupport.raw(5228, v463))) == 0) {
            v54 = Object.lookup();
            return;
            v56 = new Class[3];
            v56[0] = MethodHandles.Lookup.class;
            v56[1] = String.class;
            v56[2] = MethodType.class;
            v63 = MethodType.methodType();
            v464 = v54.findStatic();
            return;
            v68 = new Class[2];
            v74 = GetStaticObjectField(Long.class);
            v68[0] = v74;
            v68[1] = Long.TYPE;
            v77 = MethodType.methodType();
            v79 = new Object[3];
            v79[0] = v54;
            v79[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
            v79[2] = v77;
            v463 = InternalUtil.invokeMethodHandle();
            v463 = InternalUtil.spreadOf();
            v85 = NewGlobalRef(v463);
            v463 = sub_46EF4360ED20(a1, 5228, v85);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(5229, v463))) == 0) {
            v87 = Object.lookup();
            return;
            v89 = new Class[3];
            v92 = env;
            NativeSupport.raw(a1, v89, 0, MethodHandles.Lookup.class);
            v89[1] = String.class;
            v89[2] = MethodType.class;
            v97 = MethodType.methodType();
            v87.findStatic();
            return;
            v103 = new Class[3];
            v106 = env;
            NativeSupport.raw(a1, v103, 0, Object.class);
            v103[1] = Long.TYPE;
            v103[2] = Long.TYPE;
            v114 = MethodType.methodType();
            v116 = new Object[3];
            v116[0] = v87;
            v116[1] = "K";
            v116[2] = v114;
            v463 = InternalUtil.invokeMethodHandle();
            v463 = InternalUtil.spreadOf();
            v120 = NewGlobalRef(v463);
            v463 = sub_46EF4360ED20(a1, 5229, v120);
        }
        v21 = new Object[3];
        v21[0] = arg0;
        v26 = Long.valueOf();
        v21[1] = v26;
        v27 = Long.valueOf();
        v21[2] = v27;
        v31 = InternalUtil.invokeSpread();
        if (v19 == 0) {
            // label LABEL_29:
            if ((v31 instanceof CEs) == 0) {
                // label LABEL_111:
                // goto LABEL_112;
            }
            if (((int)(NativeSupport.raw(5232, v463))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_116;
                }
                if (lookup == 0) {
                    // goto LABEL_116;
                }
                v147 = Object.lookup();
                // goto LABEL_116;
                v210 = env;
                if (Class.class == 0) {
                    // goto LABEL_375;
                }
                v211 = NativeSupport.raw(a1, 3, Class.class, 0);
                v210 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_375;
                }
                NativeSupport.raw(a1, v211, 0, MethodHandles.Lookup.class);
                v210 = env;
                if (String.class == 0) {
                    // goto LABEL_375;
                }
                NativeSupport.raw(a1, v211, 1, String.class);
                v210 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_375;
                }
                NativeSupport.raw(a1, v211, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_116;
                }
                v218 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_116;
                }
                if (xS.class == 0) {
                    // goto LABEL_116;
                }
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_116;
                }
                v222 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_376;
                }
                v454 = NativeSupport.raw(a1, "a");
                v464 = v147.findStatic();
                // goto LABEL_116;
                v210 = env;
                if (Class.class == 0) {
                    // goto LABEL_375;
                }
                v225 = NativeSupport.raw(a1, 2, Class.class, 0, v454, v218);
                if (Long.class == 0) {
                    // goto LABEL_116;
                }
                v229 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_377;
                }
                v232 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v225[0] = v232;
                v225[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_116;
                }
                v235 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_116;
                }
                v210 = env;
                if (Object.class == 0) {
                    // goto LABEL_375;
                }
                v237 = NativeSupport.raw(a1, 3, Object.class, 0, v225);
                v237[0] = v147;
                v237[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                v237[2] = v235;
                if (InternalUtil.class == 0) {
                    // goto LABEL_116;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_116;
                }
                v463 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_116;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_116;
                }
                v463 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_116;
                }
                v243 = NewGlobalRef(v463);
                v463 = sub_46EF4360ED20(a1, 5232, v243);
            }
            v36 = env;
            if (Object.class == 0) {
                v121 = NativeSupport.raw(a1);
                v208 = env;
                if (Pl.class != 0) {
                    if ((NativeSupport.raw(a1, v121, Pl.class)) != 0) {
                        // goto LABEL_119;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v163 = env;
                // goto LABEL_196;
            }
            v37 = NativeSupport.raw(a1, 2, Object.class, 0, v21);
            if (Long.class == 0) {
                // goto LABEL_116;
            }
            if (Long.class == 0) {
                // goto LABEL_116;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_116;
            }
            v43 = Long.valueOf();
            v37[0] = v43;
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            v44 = Long.valueOf();
            v37[1] = v44;
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_116;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_116;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_116;
            }
            v48 = InternalUtil.invokeSpread();
            v50 = env;
            if (NativeSupport.hasException()) {
                // label LABEL_42:
                v52 = NativeSupport.raw(a1);
                // goto LABEL_117;
            }
            if ((NativeSupport.raw(a1)) != 0) {
                // goto LABEL_116;
            }
            if (((int)(NativeSupport.raw(5235, v463))) != 0) {
                // goto LABEL_263;
            }
            if (Object.class == 0) {
                // goto LABEL_116;
            }
            if (lookup == 0) {
                // goto LABEL_116;
            }
            v357 = Object.lookup();
            // goto LABEL_116;
            v210 = env;
            if (Class.class == 0) {
                // goto LABEL_375;
            }
            v359 = NativeSupport.raw(a1, 3, Class.class, 0);
            v210 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_375;
            }
            NativeSupport.raw(a1, v359, 0, MethodHandles.Lookup.class);
            v210 = env;
            if (String.class == 0) {
                // goto LABEL_375;
            }
            NativeSupport.raw(a1, v359, 1, String.class);
            v210 = env;
            if (MethodType.class == 0) {
                // goto LABEL_375;
            }
            NativeSupport.raw(a1, v359, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_116;
            }
            v365 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            if (xS.class == 0) {
                // goto LABEL_116;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_116;
            }
            v222 = env;
            if (self.findStatic == 0) {
                // goto LABEL_376;
            }
            NativeSupport.raw(a1, "a");
            v465 = v357.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            if (Boolean.class == 0) {
                // goto LABEL_116;
            }
            v229 = env;
            v467 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v210 = env;
            if (Class.class == 0) {
                // goto LABEL_375;
            }
            v375 = NativeSupport.raw(a1, 4, Class.class, 0);
            v210 = env;
            if (Object.class == 0) {
                // goto LABEL_375;
            }
            NativeSupport.raw(a1, v375, 0, Object.class);
            v378 = env;
            NativeSupport.raw(a1, v375, 1, Object.class);
            if (Long.class == 0) {
                // goto LABEL_116;
            }
            v229 = env;
            v383 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v375[2] = v383;
            v375[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_116;
            }
            v387 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            v210 = env;
            if (Object.class == 0) {
                // goto LABEL_375;
            }
            v389 = NativeSupport.raw(a1, 3, Object.class, 0, v375, v365);
            v389[0] = v357;
            v389[1] = "K";
            v389[2] = v387;
            if (InternalUtil.class == 0) {
                // goto LABEL_116;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_116;
            }
            v463 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_116;
            }
            v463 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            v395 = NewGlobalRef(v463);
            v463 = sub_46EF4360ED20(a1, 5235, v395);
            // label LABEL_263:
            v210 = env;
            if (Object.class == 0) {
                // goto LABEL_375;
            }
            v324 = NativeSupport.raw(a1, 4, Object.class, 0, v37);
            v324[0] = v48;
            v324[1] = v31;
            if (Long.class == 0) {
                // goto LABEL_116;
            }
            if (Long.class == 0) {
                // goto LABEL_116;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_116;
            }
            v330 = Long.valueOf();
            v324[2] = v330;
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            v331 = Long.valueOf();
            v324[3] = v331;
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_116;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_116;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_116;
            }
            v335 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            if (Boolean.class == 0) {
                // goto LABEL_116;
            }
            if (self.booleanValue == 0) {
                // goto LABEL_116;
            }
            v337 = v335.booleanValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            if (v337 == 0) {
                return;
            }
            if (((int)(NativeSupport.raw(5237, v463))) != 0) {
                // label LABEL_278:
                v210 = env;
                v339 = NativeSupport.raw(a1, 4, Object.class, 0);
                v339[0] = arg0;
                v344 = Boolean.valueOf();
                v339[1] = v344;
                v350 = Long.valueOf();
                v339[2] = v350;
                v351 = Long.valueOf();
                v339[3] = v351;
                InternalUtil.invokeSpread();
                v50 = env;
                if (NativeSupport.hasException()) {
                    // goto LABEL_42;
                }
                if ((NativeSupport.raw(a1)) == 0) {
                    return;
                }
                // goto LABEL_116;
                // goto LABEL_375;
            }
            // label LABEL_116:
            v52 = NativeSupport.exceptionOccurred();
            // goto LABEL_117;
            v210 = env;
            if (Class.class == 0) {
                // goto LABEL_375;
            }
            v410 = NativeSupport.raw(a1, 3, Class.class, 0);
            v210 = env;
            // label LABEL_375:
            v52 = NativeSupport.raw(a1);
            // goto LABEL_117;
            NativeSupport.raw(a1, v410, 2, v413);
            if (methodType == 0) {
                // goto LABEL_116;
            }
            v416 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            // goto LABEL_116;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_116;
            }
            v222 = env;
            NativeSupport.raw(a1, "a");
            v464 = v408.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            if (Void.class == 0) {
                // goto LABEL_116;
            }
            v229 = env;
            NativeSupport.raw(a1, Void.class, Void.TYPE);
            v210 = env;
            if (Class.class == 0) {
                // goto LABEL_375;
            }
            v424 = NativeSupport.raw(a1, 4, Class.class, 0);
            v210 = env;
            if (Object.class == 0) {
                // goto LABEL_375;
            }
            NativeSupport.raw(a1, v424, 0, Object.class);
            if (Boolean.class == 0) {
                // goto LABEL_116;
            }
            v229 = env;
            v429 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v424[1] = v429;
            if (Long.class == 0) {
                // goto LABEL_116;
            }
            v229 = env;
            v434 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v424[2] = v434;
            v424[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_116;
            }
            v437 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_116;
            }
            v210 = env;
            v439 = NativeSupport.raw(a1, 3, Object.class, 0, v424, v416);
            v439[0] = v408;
            v439[1] = "K";
            v439[2] = v437;
            v463 = InternalUtil.invokeMethodHandle();
            v463 = InternalUtil.spreadOf();
            v445 = NewGlobalRef(v463);
            v463 = sub_46EF4360ED20(a1, 5237, v445);
            // goto LABEL_278;
            // goto LABEL_116;
            // goto LABEL_375;
            // goto LABEL_377;
            // label LABEL_376:
            v52 = NativeSupport.raw(a1);
            // goto LABEL_117;
            // label LABEL_377:
            v52 = NativeSupport.raw(a1);
            // label LABEL_117:
            v149 = env;
            if ((NativeSupport.raw(a1, v52, Pl.class)) != 0) {
                // label LABEL_119:
                if (((int)(NativeSupport.raw(5239, v463))) == 0) {
                    v173 = Object.lookup();
                    return;
                    v175 = new Class[3];
                    v175[0] = MethodHandles.Lookup.class;
                    v175[1] = String.class;
                    v175[2] = MethodType.class;
                    v182 = MethodType.methodType();
                    return;
                    v173.findStatic();
                    return;
                    v187 = new Class[3];
                    v190 = env;
                    NativeSupport.raw(a1, v187, 0, Object.class);
                    v187[1] = Long.TYPE;
                    v187[2] = Long.TYPE;
                    v198 = MethodType.methodType();
                    v200 = new Object[3];
                    v200[0] = v173;
                    v200[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                    v200[2] = v198;
                    v463 = InternalUtil.invokeMethodHandle();
                    v463 = InternalUtil.spreadOf();
                    v206 = NewGlobalRef(v463);
                    v463 = sub_46EF4360ED20(a1, 5239, v206);
                }
                v151 = new Object[3];
                v151[0] = v52;
                v157 = Long.valueOf();
                v151[1] = v157;
                v158 = Long.valueOf();
                v151[2] = v158;
                v162 = InternalUtil.invokeSpread();
                if (v162 != 0) {
                    v163 = env;
                    // label LABEL_196:
                    NativeSupport.raw(a1, v162);
                    return;
                }
                // goto LABEL_111;
            }
            // label LABEL_232:
            Throw(v52);
            return;
            // label LABEL_231:
            NativeSupport.raw(a1);
            // goto LABEL_232;
        }
        if ((v31 == 0) || ((v31 instanceof CEs) == 0)) {
            return;
        }
        // goto LABEL_29;
        v121 = NativeSupport.exceptionOccurred();
        v123 = env;
        if (Pl.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_232;
        }
        if ((NativeSupport.raw(a1, v121, Pl.class)) == 0) {
            v166 = env;
            // goto LABEL_133;
        }
        if (((int)(NativeSupport.raw(5230, v463))) != 0) {
            // goto LABEL_99;
        }
        if (Object.class == 0) {
            // goto LABEL_138;
        }
        if (lookup == 0) {
            // goto LABEL_138;
        }
        v171 = Object.lookup();
        // goto LABEL_138;
        v126 = env;
        if (Class.class == 0) {
            // goto LABEL_216;
        }
        v245 = NativeSupport.raw(a1, 3, Class.class, 0);
        v126 = env;
        // label LABEL_216:
        v141 = NativeSupport.raw(a1);
        // goto LABEL_217;
        NativeSupport.raw(a1, v245, 2, v248);
        if (methodType == 0) {
            // goto LABEL_138;
        }
        v252 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        // goto LABEL_138;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_138;
        }
        v254 = env;
        if (self.findStatic == 0) {
            v141 = NativeSupport.raw(a1);
            // goto LABEL_217;
        }
        v455 = NativeSupport.raw(a1, "a");
        v171.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (Pl.class == 0) {
            v286 = NativeSupport.exceptionOccurred();
            // goto LABEL_230;
        }
        v259 = env;
        v260 = NativeSupport.raw(a1, 3, Class.class, 0, v455, v252);
        v259 = env;
        NativeSupport.raw(a1, v260, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_215;
        }
        v265 = env;
        if (Long.TYPE == 0) {
            v272 = NativeSupport.raw(a1);
            // goto LABEL_343;
        }
        v267 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v260[1] = v267;
        v260[2] = Long.TYPE;
        // label LABEL_215:
        // label LABEL_343:
        v166 = env;
        // label LABEL_133:
        if ((NativeSupport.raw(a1, v272, Pl.class)) == 0) {
            // goto LABEL_232;
        }
        // label LABEL_219:
        if (((int)(NativeSupport.raw(5231, v463))) == 0) {
            v288 = Object.lookup();
            return;
            v290 = new Class[3];
            v290[0] = MethodHandles.Lookup.class;
            v290[1] = String.class;
            v290[2] = MethodType.class;
            v297 = MethodType.methodType();
            return;
            v288.findStatic();
            return;
            v302 = new Class[3];
            v305 = env;
            NativeSupport.raw(a1, v302, 0, Object.class);
            v302[1] = Long.TYPE;
            v302[2] = Long.TYPE;
            v313 = MethodType.methodType();
            v315 = new Object[3];
            v315[0] = v288;
            v315[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
            v315[2] = v313;
            v463 = InternalUtil.invokeMethodHandle();
            v463 = InternalUtil.spreadOf();
            v321 = NewGlobalRef(v463);
            v463 = sub_46EF4360ED20(a1, 5231, v321);
        }
        v275 = new Object[3];
        v275[0] = v272;
        v281 = Long.valueOf();
        v275[1] = v281;
        v282 = Long.valueOf();
        v275[2] = v282;
        v286 = InternalUtil.invokeSpread();
        if (v286 == 0) {
            // label LABEL_112:
            return;
        }
        // label LABEL_230:
        Throw(v286);
        return;
        v259 = env;
        v399 = NativeSupport.raw(a1, 3, Object.class, 0, v260);
        v399[0] = v171;
        v399[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
        v399[2] = v271;
        v463 = InternalUtil.invokeMethodHandle();
        v463 = InternalUtil.spreadOf();
        v405 = NewGlobalRef(v463);
        v463 = sub_46EF4360ED20(a1, 5230, v405);
        // label LABEL_99:
        v126 = env;
        v127 = NativeSupport.raw(a1, 3, Object.class, 0, v21);
        v127[0] = v272;
        v133 = Long.valueOf();
        v127[1] = v133;
        v134 = Long.valueOf();
        v127[2] = v134;
        v138 = InternalUtil.invokeSpread();
        v140 = env;
        if (NativeSupport.hasException()) {
            v141 = NativeSupport.raw(a1);
            // label LABEL_217:
            v149 = env;
            if (Pl.class == 0) {
                // goto LABEL_231;
            }
            if ((NativeSupport.raw(a1, v141, Pl.class)) == 0) {
                // goto LABEL_232;
            }
            // goto LABEL_219;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (v138 != 0) {
                Throw(v138);
            } else {
                v397 = env;
                if (NullPointerException.class == 0) {
                    v141 = NativeSupport.raw(a1);
                    // goto LABEL_217;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_138:
        v141 = NativeSupport.exceptionOccurred();
        // goto LABEL_217;
        // goto LABEL_216;
        // goto LABEL_215;
        v272 = NativeSupport.raw(a1);
        // goto LABEL_343;
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef42be9c00  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef42be9c10  ((JJ)I)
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
        if (xS.class == 0) {
            // goto LABEL_138;
        }
        if (xS.d == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (xS.d == 0) {
            // goto LABEL_135;
        }
        if (v6 >= xS.d.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (xS.d[0] != 0) {
            // goto LABEL_7;
        }
        if (xS.class == 0) {
            // goto LABEL_138;
        }
        if (xS.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (xS.c == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= xS.c.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((xS.c[0] != 0) && ((xS.c[0] instanceof String) != 0)) {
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
                        v26 = xS.c[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (xS.c[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = xS.c[0].toCharArray();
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
                        if (xS.class == 0) {
                            break;
                        }
                        if (xS.d == 0) {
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
                        if (xS.d == 0) {
                            // goto LABEL_135;
                        }
                        xS.d[(int)v6] = v50;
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

    // native EA: 0x46ef42beac30  (()V)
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
            long v94;
            long v95;
            long v96;
            long v97;
            long v98;
            long v99;
            long v100;
            long v101;
            long v102;
            long v103;
            long v104;
            long v105;
            long v106;
            long v107;
            long v108;
            long v109;
            long v110;
            Object[] v138 = new Object[3];
            Object[] v140 = new Object[4];
            Object[] v142 = new Object[5];
            Object[] v144 = new Object[8];
            Object[] v147 = new Object[8];
            Object[] v150 = new Object[4];
            Object[] v151 = new Object[4];
            Object[] v152 = new Object[8];
            Object[] v154 = new Object[6];
            Object[] v155 = new Object[11];

        if (((int)(NativeSupport.raw(5244, v110))) != 0) {
            if (xS.c == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x7D007800530009);
            v110 = v35.intern();
            v37 = NewGlobalRef(v110);
            v110 = sub_46EF4360ED20(env, 5244, v37);
            if (xS.c == 0) {
                // goto LABEL_70;
            }
        }
        xS.c[0] = v110;
        if (((int)(NativeSupport.raw(5245, v109))) != 0) {
        } else {
            __rdtsc();
            v39 = NativeSupport.newString(&0x5F001000420055);
            v109 = v39.intern();
            v41 = NewGlobalRef(v109);
            v109 = sub_46EF4360ED20(env, 5245, v41);
        }
        xS.c[1] = v109;
        if (((int)(NativeSupport.raw(5246, v108))) != 0) {
        } else {
            __rdtsc();
            v42 = NativeSupport.newString(&0x10056004F0067);
            v108 = v42.intern();
            v44 = NewGlobalRef(v108);
            v108 = sub_46EF4360ED20(env, 5246, v44);
        }
        xS.c[2] = v108;
        if (((int)(NativeSupport.raw(5247, v107))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v45 = NativeSupport.newString(stack);
            v107 = v45.intern();
            v47 = NewGlobalRef(v107);
            v107 = sub_46EF4360ED20(env, 5247, v47);
        }
        xS.c[3] = v107;
        xS.c[4] = Boolean.TYPE;
        if (((int)(NativeSupport.raw(5248, v106))) != 0) {
            if (xS.d == 0) {
                // goto LABEL_70;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v48 = NativeSupport.newString(stack);
            v106 = v48.intern();
            v50 = NewGlobalRef(v106);
            v106 = sub_46EF4360ED20(env, 5248, v50);
            if (xS.d == 0) {
                // goto LABEL_70;
            }
        }
        xS.d[4] = v106;
        xS.c[5] = Void.TYPE;
        if (((int)(NativeSupport.raw(5249, v105))) != 0) {
            if (xS.d != 0) {
                // goto LABEL_36;
            }
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v51 = NativeSupport.newString(stack);
            v105 = v51.intern();
            v53 = NewGlobalRef(v105);
            v105 = sub_46EF4360ED20(env, 5249, v53);
            if (xS.d != 0) {
                // label LABEL_36:
                xS.d[5] = v105;
                if (((int)(NativeSupport.raw(5250, v104))) != 0) {
                } else {
                    __rdtsc();
                    v54 = NativeSupport.newString(&0x62000B005F0035);
                    v104 = v54.intern();
                    v56 = NewGlobalRef(v104);
                    v104 = sub_46EF4360ED20(env, 5250, v56);
                }
                xS.c[6] = v104;
                if (((int)(NativeSupport.raw(5251, v103))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v57 = NativeSupport.newString(&0x1C002500150069);
                    v103 = v57.intern();
                    v59 = NewGlobalRef(v103);
                    v103 = sub_46EF4360ED20(env, 5251, v59);
                }
                xS.c[7] = v103;
                if (((int)(NativeSupport.raw(5252, v102))) != 0) {
                } else {
                    __rdtsc();
                    v60 = NativeSupport.newString(&0x10001900640046);
                    v102 = v60.intern();
                    v62 = NewGlobalRef(v102);
                    v102 = sub_46EF4360ED20(env, 5252, v62);
                }
                xS.c[8] = v102;
                if (((int)(NativeSupport.raw(5253, v101))) != 0) {
                } else {
                    __rdtsc();
                    v63 = NativeSupport.newString(&0x400630075002F);
                    v101 = v63.intern();
                    v65 = NewGlobalRef(v101);
                    v101 = sub_46EF4360ED20(env, 5253, v65);
                }
                xS.c[9] = v101;
                if (((int)(NativeSupport.raw(5254, v100))) != 0) {
                } else {
                    __rdtsc();
                    v66 = NativeSupport.newString(&0x74002D007C0026);
                    v100 = v66.intern();
                    v68 = NewGlobalRef(v100);
                    v100 = sub_46EF4360ED20(env, 5254, v68);
                }
                xS.c[10] = v100;
                if (((int)(NativeSupport.raw(5255, v99))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v69 = NativeSupport.newString(stack);
                    v99 = v69.intern();
                    v71 = NewGlobalRef(v99);
                    v99 = sub_46EF4360ED20(env, 5255, v71);
                }
                xS.c[11] = v99;
                if (((int)(NativeSupport.raw(5256, v98))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v72 = NativeSupport.newString(stack);
                    v98 = v72.intern();
                    v74 = NewGlobalRef(v98);
                    v98 = sub_46EF4360ED20(env, 5256, v74);
                }
                xS.c[12] = v98;
                if (((int)(NativeSupport.raw(5257, v97))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v75 = NativeSupport.newString(stack);
                    v97 = v75.intern();
                    v77 = NewGlobalRef(v97);
                    v97 = sub_46EF4360ED20(env, 5257, v77);
                }
                xS.c[13] = v97;
                if (((int)(NativeSupport.raw(5260, v96))) != 0) {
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
                    v78 = NativeSupport.newString(stack);
                    v96 = v78.intern();
                    v80 = NewGlobalRef(v96);
                    v96 = sub_46EF4360ED20(env, 5260, v80);
                }
                xS.c[14] = v96;
                if (((int)(NativeSupport.raw(5261, v95))) != 0) {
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
                    v81 = NativeSupport.newString(stack);
                    v95 = v81.intern();
                    v83 = NewGlobalRef(v95);
                    v95 = sub_46EF4360ED20(env, 5261, v83);
                }
                xS.c[15] = v95;
                if (((int)(NativeSupport.raw(5262, v94))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v85 = NativeSupport.newString(stack);
                    v94 = v85.intern();
                    v87 = NewGlobalRef(v94);
                    v94 = sub_46EF4360ED20(env, 5262, v87);
                }
                xS.c[16] = v94;
                if (((int)(NativeSupport.raw(5263, v93))) != 0) {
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
                    v89 = NativeSupport.newString(stack);
                    v93 = v89.intern();
                    v91 = NewGlobalRef(v93);
                    v93 = sub_46EF4360ED20(env, 5263, v91);
                }
                xS.c[17] = v93;
                return;
            }
        }
        // label LABEL_70:
    }

    // native EA: 0x46ef42beca10  ((JJ)Ljava/lang/Class;)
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

        v53 = xS.a(arg0);
        v54 = v53;
        if (xS.c == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= xS.c.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((xS.c[0] == 0) || (v15 = xS.c[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((xS.c[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (xS.class == 0) {
            // goto LABEL_41;
        }
        if (xS.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (xS.d == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, xS.class, xS.d);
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
        if (xS.class == 0) {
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
        if (xS.class == 0) {
            // goto LABEL_41;
        }
        if (xS.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, xS.class, xS.c);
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

    // native EA: 0x46ef42bed1f0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef42bed670  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (xS.class == 0) {
            // goto LABEL_4;
        }
        if (xS.a == 0) {
            // goto LABEL_4;
        }
        v30 = xS.a(arg0);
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
                if (xS.class == 0) {
                    // goto LABEL_4;
                }
                if (xS.b == 0) {
                    // goto LABEL_4;
                }
                v30 = xS.b(v30);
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

    // native EA: 0x46ef42beda50  ((JJ)Ljava/lang/reflect/Field;)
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

        if (xS.class == 0) {
            // goto LABEL_4;
        }
        if (xS.a == 0) {
            // goto LABEL_4;
        }
        v150 = xS.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (xS.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (xS.c == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= xS.c.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (xS.c[0] != 0) {
            v16 = xS.c[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (xS.d == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (xS.d == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < xS.d.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (xS.d[0] != 0) {
                        v150 = xS.d[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (xS.d[0] != 0) {
                            v150 = xS.d[0].substring(v151);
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
                            if (xS.class == 0) {
                                // goto LABEL_4;
                            }
                            if (xS.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = xS.b(v150);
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
                            if (xS.d[0] != 0) {
                                v150 = xS.d[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (xS.d[0] != 0) {
                                    v150 = xS.d[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (xS.d[0] != 0) {
                                        v150 = xS.d[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = xS.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (xS.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = xS.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (xS.c == 0) {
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
                                                if (xS.c == 0) {
                                                    // goto LABEL_182;
                                                }
                                                xS.c[(int)v151] = v124;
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
                                                        if (xS.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (xS.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = xS.b(v150);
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
                                            if (xS.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = xS.d[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(5258, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 5258, v94);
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
                                                if (((int)(NativeSupport.raw(5259, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 5259, v148);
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
                                            if (xS.d[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = xS.d[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = xS.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (xS.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (xS.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = xS.b(&0x2F3C65F101895);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = xS.d[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (xS.class == 0) {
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
        v108 = xS.c[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (xS.c[0] == 0) {
            // goto LABEL_182;
        }
        v150 = xS.c[0].getKey();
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

    // native EA: 0x46ef42befa60  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef42bf01e0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (xS.class == 0) {
            // goto LABEL_4;
        }
        if (xS.a == 0) {
            // goto LABEL_4;
        }
        v37 = xS.a(arg0);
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
                if (xS.class == 0) {
                    // goto LABEL_4;
                }
                if (xS.b == 0) {
                    // goto LABEL_4;
                }
                v37 = xS.b(v37);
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

    // native EA: 0x46ef42bf0640  ((JJ)Ljava/lang/reflect/Method;)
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

        if (xS.class == 0) {
            // goto LABEL_4;
        }
        if (xS.a == 0) {
            // goto LABEL_4;
        }
        v315 = xS.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (xS.c == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (xS.c == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= xS.c.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((xS.c[0] == 0) || (v16 = xS.c[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = xS.c[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (xS.c[0] != 0) {
                v315 = xS.c[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.d == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.d == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.d.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].substring(v316);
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
        if (xS.class == 0) {
            // goto LABEL_4;
        }
        if (xS.b == 0) {
            // goto LABEL_4;
        }
        v315 = xS.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.d[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.d[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.d[0].substring(v316);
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
                if (xS.class == 0) {
                    // goto LABEL_4;
                }
                if (xS.b == 0) {
                    // goto LABEL_4;
                }
                v315 = xS.b(v315);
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
        if (xS.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (xS.a == 0) {
                // goto LABEL_4;
            }
            v315 = xS.a(&AbstractMap.SimpleImmutableEntry.d[0]);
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
            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.d[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(5264, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 5264, v105);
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
            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.d[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = xS.b(&0x2F3C65F101895);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.d[0].getInterfaces();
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
                            if (xS.class == 0) {
                                // goto LABEL_4;
                            }
                            if (xS.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = xS.b(v315);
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
                        if (xS.c == 0) {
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
                        if (xS.c == 0) {
                            // goto LABEL_289;
                        }
                        xS.c[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(5265, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 5265, v172);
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
                        if (((int)(NativeSupport.raw(5266, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 5266, v197);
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
                        if (xS.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = xS.c[0].getName();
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
                        if (xS.c[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = xS.c[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.d[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.d[0][0];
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
                                if (((int)(NativeSupport.raw(5267, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 5267, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.d[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.d[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.d[0].toString();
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
                        if (xS.class == 0) {
                            // goto LABEL_4;
                        }
                        if (xS.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = xS.b(&0x2F3C65F101895);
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
            if (xS.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.c == 0) {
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
        if (Class.c == 0) {
            // goto LABEL_289;
        }
        Class.c[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef42bf3b60  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 216) {
            if ((((int)v138) != 84) && (((int)v138) != 103)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 220) || (((int)v138) == 217)) {
            // label LABEL_11:
            if (xS.class == 0) {
                // goto LABEL_22;
            }
            if (xS.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (xS.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, xS.class, xS.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (xS.c == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, xS.class, xS.c);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (xS.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, xS.class, xS.a, arg4);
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
                        case 103:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 220:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 217:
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
        if (xS.class == 0) {
            // goto LABEL_22;
        }
        if (xS.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, xS.class, xS.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (xS.c == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, xS.class, xS.c);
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
        if (xS.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, xS.class, xS.a, arg4);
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
                                if (v138 == 105) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 75) {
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
        if (((int)(NativeSupport.raw(5271, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 5271, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(5272, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 5272, v110);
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
        if (((int)(NativeSupport.raw(5273, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 5273, v113);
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

    // native EA: 0x46ef42bf59b0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = xS.a(arg0);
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

    // native EA: 0x46ef42bf6060  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (xS.class == 0) {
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
        if (xS.class == 0) {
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
        if (((int)(NativeSupport.raw(5268, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 5268, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(5269, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 5269, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(5270, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 5270, v79);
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
            super.<init>(v86, xS.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef42bf7210  (()V)
    // lift confidence: low
    private static void _3b1c21e700bd90fc9aa946b6aeb3a25f() {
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
            long v113;
            byte v121;
            byte v122;
            byte v123;
            long v127;
            long v128;
            long v134;
            int v135;
            Object[] v137 = new Object[4];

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
            // goto LABEL_121;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.qy == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (xS.class == 0) {
            // goto LABEL_4;
        }
        if (xS.a == 0) {
            // goto LABEL_4;
        }
        xS.a = odd.qy(Object.lookup().lookupClass());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (xS.c == 0) {
            // goto LABEL_4;
        }
        xS.c = new Object[(int)18];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        // goto LABEL_4;
        if (xS.d == 0) {
            // goto LABEL_4;
        }
        xS.d = new String[(int)18];
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (xS.a == 0) {
            // goto LABEL_4;
        }
        xS.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (xS.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v23 = xS.a ^ 0x636F783C02CD;
        if (((int)(NativeSupport.raw(5274, v128))) != 0) {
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
            v128 = v41.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v43 = NewGlobalRef(v128);
            v24 = sub_46EF4360ED20(env, 5274, v43);
        }
        v28 = Cipher.getInstance(v24);
        if (((int)(NativeSupport.raw(5275, v127))) != 0) {
        } else {
            __rdtsc();
            v44 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v127 = v44.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v46 = NewGlobalRef(v127);
            v29 = sub_46EF4360ED20(env, 5275, v46);
        }
        v33 = new byte[8];
        if (v33 != 0) {
            v35 = HIBYTE(xS.a);
            v113 = (int)(((int)(v35 >>> 32)) >>> 32);
            v113 = (byte)v35;
            if ((((int)0) >= v33.length) || (((int)0) < 0)) {
                // label LABEL_124:
                // label LABEL_122:
                // goto LABEL_4;
            }
            NativeSupport.setByteArrayRegion(v33, (int)0, 1, v113);
            while (1) {
                v113 = (int)((byte)(((long)(v23 << 8)) >> 56));
                if (v33 == 0) {
                    break;
                }
                if ((((int)1) >= v33.length) || (((int)1) < 0)) {
                    // goto LABEL_124;
                }
                NativeSupport.setByteArrayRegion(v33, (int)1, 1, v113);
                if (0 >= 0xFF) {
                    v134 = Cipher.getInstance(v24);
                    v135 = SecretKeyFactory.getInstance(v29);
                    SecretKeyFactory.getInstance(v29) = v135;
                } else {
                    v48 = 0 + 1;
                }
                if (8 == 64) {
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v33 == 0) {
                        break;
                    }
                    super.<init>(v33);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.generateSecret == 0) {
                        // goto LABEL_4;
                    }
                    if ((SecretKeyFactory.getInstance(v29)) == 0) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v58 = new IvParameterSpec();
                    if (v58 == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v58 == 0) {
                        break;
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
                    if (v134 == 0) {
                        break;
                    }
                    v134.init(2, SecretKeyFactory.getInstance(v29).generateSecret(v33), v58);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v64 = new byte[8];
                    if (v64 == 0) {
                        // goto LABEL_4;
                    }
                    if (((int)0) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)0) < 0) {
                        // goto LABEL_124;
                    }
                    v123 = (int)(SHIBYTE(0xB5831ECDD6F20230));
                    NativeSupport.setByteArrayRegion(v64, (int)0, 1, v123, Cipher.class);
                    if (((int)1) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)1) < 0) {
                        // goto LABEL_124;
                    }
                    v122 = (int)(SBYTE6(0xB5831ECDD6F20230));
                    NativeSupport.setByteArrayRegion(v64, (int)1, 1, v122);
                    if (((int)2) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)2) < 0) {
                        // goto LABEL_124;
                    }
                    v121 = (int)(SBYTE5(0xB5831ECDD6F20230));
                    NativeSupport.setByteArrayRegion(v64, (int)2, 1, v121);
                    v72 = (int)(0xB5831ECDD6F20230 >>> 32);
                    v72 = SBYTE4(0xB5831ECDD6F20230);
                    if (((int)3) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)3) < 0) {
                        // goto LABEL_124;
                    }
                    NativeSupport.setByteArrayRegion(v64, (int)3, 1, v72);
                    v75 = 0xB5831ECDD6F20230 >> 24;
                    v75 = SBYTE3(0xB5831ECDD6F20230);
                    if (((int)4) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)4) < 0) {
                        // goto LABEL_124;
                    }
                    NativeSupport.setByteArrayRegion(v64, (int)4, 1, v75);
                    v78 = 0xB5831ECDD6F20230 >> 16;
                    v78 = SBYTE2(0xB5831ECDD6F20230);
                    if (((int)5) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)5) < 0) {
                        // goto LABEL_124;
                    }
                    NativeSupport.setByteArrayRegion(v64, (int)5, 1, v78);
                    v81 = 0xB5831ECDD6F20230 >> 8;
                    v81 = SBYTE1(0xB5831ECDD6F20230);
                    if (((int)6) >= v64.length) {
                        // goto LABEL_124;
                    }
                    if (((int)6) < 0) {
                        // goto LABEL_124;
                    }
                    NativeSupport.setByteArrayRegion(v64, (int)6, 1, v81);
                    if ((((int)7) >= v64.length) || (((int)7) < 0)) {
                        // goto LABEL_124;
                    }
                    NativeSupport.setByteArrayRegion(v64, (int)7, 1, &0xB5831ECDD6F20230);
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.doFinal == 0) {
                        // goto LABEL_4;
                    }
                    if (v28 == 0) {
                        break;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v87 = v28.doFinal(v64);
                    if ((v28.doFinal(v64)) == 0) {
                        break;
                    }
                    v88 = v28.doFinal(v64).length;
                    if ((((int)0) < v88) && (((int)0) >= 0)) {
                        v89 = GetPrimitiveArrayCritical(v87, 0);
                        ReleasePrimitiveArrayCritical(v87, v89, 2);
                        if ((((int)1) < v87.length) && (((int)1) >= 0)) {
                            v91 = GetPrimitiveArrayCritical(v87, 0);
                            ReleasePrimitiveArrayCritical(v87, v91, 2);
                            if ((((int)2) < v87.length) && (((int)2) >= 0)) {
                                v93 = GetPrimitiveArrayCritical(v87, 0);
                                ReleasePrimitiveArrayCritical(v87, v93, 2);
                                if ((((int)3) < v87.length) && (((int)3) >= 0)) {
                                    v95 = GetPrimitiveArrayCritical(v87, 0);
                                    ReleasePrimitiveArrayCritical(v87, v95, 2);
                                    if ((((int)4) < v87.length) && (((int)4) >= 0)) {
                                        v97 = GetPrimitiveArrayCritical(v87, 0);
                                        ReleasePrimitiveArrayCritical(v87, v97, 2);
                                        if ((((int)5) < v87.length) && (((int)5) >= 0)) {
                                            v99 = GetPrimitiveArrayCritical(v87, 0);
                                            ReleasePrimitiveArrayCritical(v87, v99, 2);
                                            if ((((int)6) < v87.length) && (((int)6) >= 0)) {
                                                v101 = GetPrimitiveArrayCritical(v87, 0);
                                                ReleasePrimitiveArrayCritical(v87, v101, 2);
                                                if ((((int)7) < v87.length) && (((int)7) >= 0)) {
                                                    v103 = GetPrimitiveArrayCritical(v87, 0);
                                                    ReleasePrimitiveArrayCritical(v87, v103, 2);
                                                    if ((v48 - 255) <= 0xFFFFFEFF) {
                                                    }
                                                    xS.b = 0xB5831ECDD6F20230;
                                                    // goto LABEL_4;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_124;
                }
            }
            // label LABEL_121:
            // goto LABEL_122;
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
