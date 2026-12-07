package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/D3
public class D3 {

    static int b; // I
    private boolean T; // Z
    private static long a; // J
    private static long[] c; // [J
    private static ConcurrentMap d; // Ljava/util/concurrent/ConcurrentMap;
    private static Map e; // Ljava/util/Map;
    private static Object[] f; // [Ljava/lang/Object;
    private static String[] g; // [Ljava/lang/String;

    public D3() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef37dbe010  (([Ljava/lang/Object;)Z)
    // lift confidence: low
     boolean f(Object[] arg0) {
            byte v8;
            long v11;
            long v17;
            long v22;
            long v23;
            long v24;
            long v28;
            long v33;
            long v35;
            long v38;
            long v43;
            long v47;
            long v53;
            long v56;
            long v58;
            long v64;
            byte v67;
            int v69;
            long v71;
            long v72;
            long v76;
            long v78;
            long v80;
            long v84;
            int v86;
            long v89;
            long v90;
            long v91;
            long v93;
            long v95;
            byte v99;
            long v101;
            long v107;
            long v109;
            long v115;
            long v118;
            long v124;
            long v126;
            long v128;
            long v134;
            long v138;
            long v139;
            long v145;
            long v146;
            long v150;
            long v152;
            long v153;
            long v155;
            long v157;
            long v160;
            long v164;
            long v166;
            long v171;
            long v172;
            long v177;
            long v179;
            long v183;
            long v184;
            long v186;
            long v188;
            long v189;
            long v195;
            long v196;
            long v200;
            long v202;
            long v203;
            long v205;
            byte v207;
            long v208;
            long v211;
            long v217;
            long v218;
            long v222;
            long v225;
            long v227;
            long v234;
            long v239;
            long v242;
            long v250;
            long v252;
            long v258;
            long v262;
            long v263;
            long v270;
            long v272;
            long v277;
            long v278;
            long v283;
            long v285;
            long v289;
            long v290;
            long v292;
            long v294;
            long v296;
            long v297;
            long v301;
            long v305;
            long v309;
            int v311;
            long v313;
            long v315;
            long v316;
            long v319;
            long v323;
            long v325;
            long v331;
            long v334;
            long v339;
            long v341;
            long v343;
            long v349;
            long v351;
            long v355;
            long v359;
            long v363;
            int v365;
            long v369;
            long v370;
            long v374;
            long v378;
            long v382;
            int v384;
            long v386;
            long v389;
            long v390;
            long v394;
            long v395;
            long v401;
            long v402;
            long v403;
            long v405;
            long v406;
            long v408;
            long v409;
            long v411;
            byte v417;
            long v419;
            long v425;
            long v429;
            long v431;
            long v438;
            long v444;
            long v453;
            long v455;
            long v462;
            long v463;
            long v471;
            long v475;
            long v480;
            long v483;
            long v488;
            long v490;
            long v492;
            long v498;
            long v500;
            long v506;
            long v509;
            long v516;
            long v518;
            long v526;
            long v531;
            long v533;
            long v535;
            long v541;
            long v544;
            long v548;
            long v555;
            long v562;
            long v563;
            long v568;
            long v570;
            long v573;
            long v575;
            long v581;
            long v585;
            long v587;
            long v589;
            long v591;
            long v594;
            long v598;
            long v602;
            long v609;
            long v610;
            long v611;

        if (arg0 == 0) {
            // goto LABEL_194;
        }
        if (arg0.length <= 0) {
            // label LABEL_23:
            // goto LABEL_195;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // goto LABEL_58;
        }
        if (arg0[0] == 0) {
            // goto LABEL_194;
        }
        v11 = arg0[0].longValue();
        if (((int)(NativeSupport.raw(86023, v609))) == 0) {
            v33 = Object.lookup();
            return false;
            v35 = new Class[3];
            v38 = env;
            NativeSupport.raw(a1, v35, 0, MethodHandles.Lookup.class);
            v35[1] = String.class;
            v35[2] = MethodType.class;
            v43 = MethodType.methodType();
            v610 = v33.findStatic();
            return false;
            v47 = new Class[2];
            v53 = GetStaticObjectField(Long.class);
            v47[0] = v53;
            v47[1] = Long.TYPE;
            v56 = MethodType.methodType();
            v58 = new Object[3];
            v58[0] = v33;
            v58[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
            v58[2] = v56;
            v609 = InternalUtil.invokeMethodHandle();
            v609 = InternalUtil.spreadOf();
            v64 = NewGlobalRef(v609);
            v609 = sub_46EF4360ED20(a1, 86023, v64);
        }
        v17 = new Object[2];
        v22 = Long.valueOf();
        v17[0] = v22;
        v23 = v11 ^ D3.a;
        v24 = Long.valueOf();
        v17[1] = v24;
        v28 = InternalUtil.invokeSpread();
        if (arg0.length <= 1) {
            // goto LABEL_23;
        }
        v67 = arg0[1] instanceof ST;
        if (v67 == 0) {
            // label LABEL_58:
            // goto LABEL_195;
        }
        if (arg0[1] == 0) {
            // label LABEL_194:
            // label LABEL_195:
            return false;
        }
        v69 = arg0[1].t();
        if (((int)(NativeSupport.raw(86027, v609))) != 0) {
            // goto LABEL_60;
        }
        if (Object.class == 0) {
            // goto LABEL_85;
        }
        if (lookup == 0) {
            // goto LABEL_85;
        }
        v89 = Object.lookup();
        // goto LABEL_85;
        v71 = env;
        if (Class.class == 0) {
            // goto LABEL_115;
        }
        v101 = NativeSupport.raw(a1, 3, Class.class, 0);
        v71 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_115;
        }
        NativeSupport.raw(a1, v101, 0, MethodHandles.Lookup.class);
        v71 = env;
        if (String.class == 0) {
            // goto LABEL_115;
        }
        NativeSupport.raw(a1, v101, 1, String.class);
        v71 = env;
        if (MethodType.class == 0) {
            // goto LABEL_115;
        }
        NativeSupport.raw(a1, v101, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_85;
        }
        v107 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_85;
        }
        // goto LABEL_85;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_85;
        }
        v109 = env;
        if (self.findStatic == 0) {
            v90 = NativeSupport.raw(a1);
            // goto LABEL_116;
        }
        NativeSupport.raw(a1, "a");
        v89.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_85;
        }
        if (Integer.class == 0) {
            // goto LABEL_85;
        }
        v115 = env;
        if (Integer.TYPE == 0) {
            // goto LABEL_257;
        }
        v611 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v71 = env;
        if (Class.class == 0) {
            // goto LABEL_115;
        }
        v118 = NativeSupport.raw(a1, 2, Class.class, 0);
        v118[0] = Integer.TYPE;
        if (Long.class == 0) {
            // goto LABEL_85;
        }
        v115 = env;
        if (Long.TYPE == 0) {
            // label LABEL_257:
            v90 = NativeSupport.raw(a1);
            // label LABEL_116:
            v93 = env;
            if (Pl.class == 0) {
                // goto LABEL_500;
            }
            if ((NativeSupport.raw(a1, v90, Pl.class)) == 0) {
                if ((v90 instanceof Pl) == 0) {
                    // goto LABEL_501;
                }
                // goto LABEL_159;
            }
            // goto LABEL_118;
        }
        v124 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v118[1] = v124;
        if (MethodType.class == 0) {
            // goto LABEL_85;
        }
        v126 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_85;
        }
        v71 = env;
        if (Object.class == 0) {
            // goto LABEL_115;
        }
        v128 = NativeSupport.raw(a1, 3, Object.class, 0, v118, v107);
        v128[0] = v89;
        v128[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
        v128[2] = v126;
        if (InternalUtil.class == 0) {
            // goto LABEL_85;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_85;
        }
        v609 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_85;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_85;
        }
        v609 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_85;
        }
        v134 = NewGlobalRef(v609);
        v609 = sub_46EF4360ED20(a1, 86027, v134);
        // label LABEL_60:
        v71 = env;
        if (Object.class == 0) {
            // label LABEL_115:
            v90 = NativeSupport.raw(a1);
            // goto LABEL_116;
        }
        v72 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_86;
        }
        if (Integer.class == 0) {
            // goto LABEL_86;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_86;
        }
        v76 = Integer.valueOf();
        v72[0] = v76;
        if (NativeSupport.hasException()) {
            // label LABEL_85:
            v90 = NativeSupport.exceptionOccurred();
            // goto LABEL_116;
        }
        // label LABEL_86:
        v91 = NativeSupport.exceptionOccurred();
        v93 = env;
        if (Pl.class == 0) {
            // goto LABEL_500;
        }
        if ((NativeSupport.raw(a1, v91, Pl.class)) == 0) {
            v95 = env;
            // label LABEL_89:
            v99 = NativeSupport.raw(a1, v91, Pl.class);
            // label LABEL_158:
            if (v99 == 0) {
                // goto LABEL_501;
            }
            // label LABEL_159:
            if (((int)(NativeSupport.raw(86039, v609))) != 0) {
                // goto LABEL_160;
            }
            if (Object.class == 0) {
                // goto LABEL_174;
            }
            if (lookup == 0) {
                // goto LABEL_174;
            }
            v205 = Object.lookup();
            // goto LABEL_174;
            v262 = env;
            v263 = NativeSupport.raw(a1, 3, Class.class, 0);
            v262 = env;
            NativeSupport.raw(a1, v263, 0, MethodHandles.Lookup.class);
            v262 = env;
            NativeSupport.raw(a1, v263, 1, String.class);
            v262 = env;
            NativeSupport.raw(a1, v263, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_174;
            }
            v270 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_174;
            }
            // goto LABEL_174;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_174;
            }
            v272 = env;
            if (self.findStatic == 0) {
                v203 = NativeSupport.raw(a1);
                // goto LABEL_175;
            }
            v598 = NativeSupport.raw(a1, aBxes);
            v205.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_174:
                v203 = NativeSupport.exceptionOccurred();
                // goto LABEL_175;
            }
            v277 = env;
            v278 = NativeSupport.raw(a1, 3, Class.class, 0, v598, v270, MethodHandles.Lookup.class);
            v277 = env;
            NativeSupport.raw(a1, v278, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_244;
            }
            v283 = env;
            if (Long.TYPE == 0) {
                v290 = NativeSupport.raw(a1);
                // goto LABEL_469;
            }
            v285 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v278[1] = v285;
            v278[2] = Long.TYPE;
            // label LABEL_244:
            // label LABEL_469:
            v207 = v290 instanceof Pl;
            // goto LABEL_177;
            v277 = env;
            v500 = NativeSupport.raw(a1, 3, Object.class, 0, v278);
            v500[0] = v205;
            v500[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
            v500[2] = v289;
            v609 = InternalUtil.invokeMethodHandle();
            v609 = InternalUtil.spreadOf();
            v506 = NewGlobalRef(v609);
            v609 = sub_46EF4360ED20(a1, 86039, v506);
            // label LABEL_160:
            v188 = env;
            if (Object.class != 0) {
                v189 = NativeSupport.raw(a1, 3, Object.class, 0);
                v189[0] = v290;
                v195 = Long.valueOf();
                v189[1] = v195;
                if (NativeSupport.hasException()) {
                    // goto LABEL_174;
                }
                v196 = Long.valueOf();
                v189[2] = v196;
                if (NativeSupport.hasException()) {
                    // goto LABEL_174;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_174;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_174;
                }
                v200 = InternalUtil.invokeSpread();
                v202 = env;
                if (NativeSupport.hasException()) {
                    v203 = NativeSupport.raw(a1);
                    // goto LABEL_175;
                }
                if ((NativeSupport.raw(a1)) != 0) {
                    // goto LABEL_174;
                }
                if (v200 != 0) {
                    Throw(v200);
                    // goto LABEL_174;
                }
                v294 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_174;
                v203 = NativeSupport.raw(a1);
                // label LABEL_175:
                v186 = env;
                v207 = NativeSupport.raw(a1, v203, Pl.class);
                // goto LABEL_177;
                // goto LABEL_435;
                v208 = NativeSupport.exceptionOccurred();
            } else {
                v208 = NativeSupport.raw(a1);
            }
            v186 = env;
            if ((NativeSupport.raw(a1, v208, Pl.class)) != 0) {
                // label LABEL_183:
                if (((int)(NativeSupport.raw(86043, v609))) != 0) {
                    // label LABEL_184:
                    v211 = new Object[3];
                    v211[0] = v208;
                    v217 = Long.valueOf();
                    v211[1] = v217;
                    v218 = Long.valueOf();
                    v211[2] = v218;
                    v222 = InternalUtil.invokeSpread();
                    if (v222 == 0) {
                        // goto LABEL_194;
                    }
                    // label LABEL_529:
                    v544 = env;
                    // goto LABEL_502;
                }
                v225 = Object.lookup();
                return false;
                v227 = new Class[3];
                v227[0] = MethodHandles.Lookup.class;
                v227[1] = String.class;
                v227[2] = MethodType.class;
                v234 = MethodType.methodType();
                return false;
                v225.findStatic();
                return false;
                v239 = new Class[3];
                v242 = env;
                NativeSupport.raw(a1, v239, 0, Object.class);
                v239[1] = Long.TYPE;
                v239[2] = Long.TYPE;
                v250 = MethodType.methodType();
                v252 = new Object[3];
                v252[0] = v225;
                v252[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
                v252[2] = v250;
                v609 = InternalUtil.invokeMethodHandle();
                v609 = InternalUtil.spreadOf();
                v258 = NewGlobalRef(v609);
                // label LABEL_434:
                v609 = sub_46EF4360ED20(a1, 86043, v258);
                // goto LABEL_184;
            }
            // label LABEL_501:
            v544 = env;
            // label LABEL_502:
            NativeSupport.raw(a1, v208);
            return false;
            // label LABEL_435:
            NativeSupport.raw(a1);
            // goto LABEL_501;
            // goto LABEL_244;
            v290 = NativeSupport.raw(a1);
            // goto LABEL_469;
            // label LABEL_528:
            v222 = NativeSupport.exceptionOccurred();
            // goto LABEL_529;
            v203 = NativeSupport.raw(a1);
            // goto LABEL_175;
        }
        // label LABEL_118:
        if (((int)(NativeSupport.raw(86030, v609))) != 0) {
            // goto LABEL_119;
        }
        if (Object.class == 0) {
            // goto LABEL_133;
        }
        if (lookup == 0) {
            // goto LABEL_133;
        }
        v155 = Object.lookup();
        // goto LABEL_133;
        v138 = env;
        if (Class.class == 0) {
            // goto LABEL_155;
        }
        v157 = NativeSupport.raw(a1, 3, Class.class, 0);
        v138 = env;
        // label LABEL_155:
        v153 = NativeSupport.raw(a1);
        // goto LABEL_156;
        NativeSupport.raw(a1, v157, 2, v160);
        if (methodType == 0) {
            // goto LABEL_133;
        }
        v164 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_133;
        }
        // goto LABEL_133;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_133;
        }
        v166 = env;
        if (self.findStatic == 0) {
            v153 = NativeSupport.raw(a1);
            // goto LABEL_156;
        }
        v594 = NativeSupport.raw(a1, aBxes);
        v155.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_133;
        }
        if (Pl.class == 0) {
            // goto LABEL_528;
        }
        v171 = env;
        v172 = NativeSupport.raw(a1, 3, Class.class, 0, v594, v164, MethodHandles.Lookup.class);
        v171 = env;
        NativeSupport.raw(a1, v172, 0, Object.class);
        if (Long.class == 0) {
            // goto LABEL_154;
        }
        v177 = env;
        if (Long.TYPE == 0) {
            v184 = NativeSupport.raw(a1);
            // goto LABEL_400;
        }
        v179 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v172[1] = v179;
        v172[2] = Long.TYPE;
        // label LABEL_154:
        // label LABEL_400:
        v95 = env;
        // goto LABEL_89;
        v171 = env;
        v419 = NativeSupport.raw(a1, 3, Object.class, 0, v172);
        v419[0] = v155;
        v419[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
        v419[2] = v183;
        v609 = InternalUtil.invokeMethodHandle();
        v609 = InternalUtil.spreadOf();
        v425 = NewGlobalRef(v609);
        v609 = sub_46EF4360ED20(a1, 86030, v425);
        // label LABEL_119:
        v138 = env;
        v139 = NativeSupport.raw(a1, 3, Object.class, 0);
        v139[0] = v184;
        v145 = Long.valueOf();
        v139[1] = v145;
        v146 = Long.valueOf();
        v139[2] = v146;
        v150 = InternalUtil.invokeSpread();
        v152 = env;
        if (NativeSupport.hasException()) {
            v153 = NativeSupport.raw(a1);
            // label LABEL_156:
            v186 = env;
            if (Pl.class == 0) {
                // goto LABEL_435;
            }
            v99 = NativeSupport.raw(a1, v153, Pl.class);
            // goto LABEL_158;
        }
        if ((NativeSupport.raw(a1)) == 0) {
            if (v150 != 0) {
                Throw(v150);
            } else {
                v292 = env;
                if (NullPointerException.class == 0) {
                    v153 = NativeSupport.raw(a1);
                    // goto LABEL_156;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
        }
        // label LABEL_133:
        v153 = NativeSupport.exceptionOccurred();
        // goto LABEL_156;
        // goto LABEL_155;
        // goto LABEL_154;
        v184 = NativeSupport.raw(a1);
        // goto LABEL_400;
        v80 = v78.method();
        v72[1] = v80;
        if (NativeSupport.hasException()) {
            // goto LABEL_85;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_86;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_86;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_86;
        }
        v84 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_85;
        }
        if (Integer.class == 0) {
            // goto LABEL_86;
        }
        if (self.intValue == 0) {
            // goto LABEL_86;
        }
        v86 = v84.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_85;
        }
        if (v69 < v86) {
            if (v23 > 0x658154A2471802FF) {
                // goto LABEL_78;
            }
            if (((int)(NativeSupport.raw(86033, v609))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_373;
                }
                if (lookup == 0) {
                    // goto LABEL_373;
                }
                v405 = Object.lookup();
                // goto LABEL_373;
                v369 = env;
                if (Class.class == 0) {
                    // goto LABEL_496;
                }
                v509 = NativeSupport.raw(a1, 3, Class.class, 0);
                v369 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_496;
                }
                NativeSupport.raw(a1, v509, 0, MethodHandles.Lookup.class);
                v369 = env;
                if (String.class == 0) {
                    // goto LABEL_496;
                }
                NativeSupport.raw(a1, v509, 1, String.class);
                v369 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_496;
                }
                NativeSupport.raw(a1, v509, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_373;
                }
                v516 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_373;
                }
                // goto LABEL_373;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_373;
                }
                v518 = env;
                if (self.findStatic == 0) {
                    v406 = NativeSupport.raw(a1);
                    // goto LABEL_497;
                }
                NativeSupport.raw(a1, "a");
                v610 = v405.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_373;
                }
                if (Integer.class == 0) {
                    // goto LABEL_373;
                }
                v386 = env;
                if (Integer.TYPE == 0) {
                    // label LABEL_540:
                    v406 = NativeSupport.raw(a1);
                    // label LABEL_497:
                    v93 = env;
                    if ((NativeSupport.raw(a1, v406, Pl.class)) == 0) {
                        v207 = v406 instanceof Pl;
                        // label LABEL_177:
                        if (v207 == 0) {
                            // goto LABEL_501;
                        }
                        // goto LABEL_183;
                    }
                    // goto LABEL_159;
                    // label LABEL_500:
                    NativeSupport.raw(a1);
                    // goto LABEL_501;
                }
                NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                v369 = env;
                if (Class.class == 0) {
                    // goto LABEL_496;
                }
                v526 = NativeSupport.raw(a1, 2, Class.class, 0);
                v526[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_373;
                }
                v386 = env;
                if (Long.TYPE == 0) {
                    // goto LABEL_540;
                }
                v531 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v526[1] = v531;
                if (MethodType.class == 0) {
                    // goto LABEL_373;
                }
                v533 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_373;
                }
                v369 = env;
                if (Object.class == 0) {
                    // label LABEL_496:
                    v406 = NativeSupport.raw(a1);
                    // goto LABEL_497;
                }
                v535 = NativeSupport.raw(a1, 3, Object.class, 0, v526, v516);
                v535[0] = v405;
                v535[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                v535[2] = v533;
                if (InternalUtil.class == 0) {
                    // goto LABEL_373;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_373;
                }
                v609 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_373;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_373;
                }
                v609 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_373;
                }
                v541 = NewGlobalRef(v609);
                v609 = sub_46EF4360ED20(a1, 86033, v541);
            }
            v369 = env;
            v370 = NativeSupport.raw(a1, 2, Object.class, 0);
            if (Integer.class == 0) {
                // goto LABEL_373;
            }
            if (Integer.class == 0) {
                // goto LABEL_373;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_373;
            }
            v374 = Integer.valueOf();
            v370[0] = v374;
            if (NativeSupport.hasException()) {
                // goto LABEL_373;
            }
            if (Long.class == 0) {
                // goto LABEL_373;
            }
            if (Long.class == 0) {
                // goto LABEL_373;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_373;
            }
            v378 = Long.valueOf();
            v370[1] = v378;
            if (NativeSupport.hasException()) {
                // goto LABEL_373;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_373;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_373;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_373;
            }
            v382 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_373;
            }
            if (Integer.class == 0) {
                // goto LABEL_373;
            }
            if (self.intValue == 0) {
                // goto LABEL_373;
            }
            v384 = v382.intValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_373;
            }
            // label LABEL_352:
            self.T = v384;
            // goto LABEL_78;
            // goto LABEL_373;
            v386 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_352;
            // label LABEL_373:
            v406 = NativeSupport.exceptionOccurred();
            // goto LABEL_497;
            // goto LABEL_540;
            // goto LABEL_496;
        }
        if (((int)(NativeSupport.raw(86044, v609))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_359;
            }
            if (lookup == 0) {
                // goto LABEL_359;
            }
            v389 = Object.lookup();
            // goto LABEL_359;
            v462 = env;
            v463 = NativeSupport.raw(a1, 3, Class.class, 0);
            v462 = env;
            NativeSupport.raw(a1, v463, 0, MethodHandles.Lookup.class);
            v462 = env;
            NativeSupport.raw(a1, v463, 1, String.class);
            v462 = env;
            NativeSupport.raw(a1, v463, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_359;
            }
            v471 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_359;
            }
            if (D3.class == 0) {
                // goto LABEL_359;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_359;
            }
            v475 = env;
            if (self.findStatic == 0) {
                v390 = NativeSupport.raw(a1);
                // goto LABEL_360;
            }
            NativeSupport.raw(a1, "a");
            v610 = v389.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_359;
            }
            if (Integer.class == 0) {
                // goto LABEL_359;
            }
            v480 = env;
            if (Integer.TYPE == 0) {
                // label LABEL_538:
                v390 = NativeSupport.raw(a1);
                // label LABEL_360:
                v93 = env;
                if (Pl.class == 0) {
                    // goto LABEL_500;
                }
                if ((NativeSupport.raw(a1, v390, Pl.class)) == 0) {
                    v411 = env;
                    // goto LABEL_383;
                }
                // label LABEL_362:
                if (((int)(NativeSupport.raw(86048, v609))) != 0) {
                    // goto LABEL_363;
                }
                if (Object.class == 0) {
                    // goto LABEL_377;
                }
                if (lookup == 0) {
                    // goto LABEL_377;
                }
                v408 = Object.lookup();
                // goto LABEL_377;
                v315 = env;
                if (Class.class == 0) {
                    // goto LABEL_530;
                }
                v548 = NativeSupport.raw(a1, 3, Class.class, 0);
                v315 = env;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_530;
                }
                NativeSupport.raw(a1, v548, 0, MethodHandles.Lookup.class);
                v315 = env;
                if (String.class == 0) {
                    // goto LABEL_530;
                }
                NativeSupport.raw(a1, v548, 1, String.class);
                v315 = env;
                if (MethodType.class == 0) {
                    // goto LABEL_530;
                }
                NativeSupport.raw(a1, v548, 2, MethodType.class);
                if (MethodType.methodType == 0) {
                    // goto LABEL_377;
                }
                v555 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_377;
                }
                // goto LABEL_377;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_377;
                }
                v325 = env;
                if (self.findStatic == 0) {
                    // goto LABEL_541;
                }
                v602 = NativeSupport.raw(a1, aBxes);
                v610 = v408.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_377;
                }
                if (Pl.class == 0) {
                    // goto LABEL_528;
                }
                v562 = env;
                v563 = NativeSupport.raw(a1, 3, Class.class, 0, v602, v555, MethodHandles.Lookup.class);
                v562 = env;
                NativeSupport.raw(a1, v563, 0, Object.class);
                if (Long.class == 0) {
                    // goto LABEL_527;
                }
                v568 = env;
                if (Long.TYPE == 0) {
                    v581 = NativeSupport.raw(a1);
                    // goto LABEL_544;
                }
                v570 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                v563[1] = v570;
                v563[2] = Long.TYPE;
                // label LABEL_527:
                // label LABEL_544:
                v411 = env;
                // label LABEL_383:
                if ((NativeSupport.raw(a1, v581, Pl.class)) == 0) {
                    // goto LABEL_501;
                }
                // goto LABEL_405;
                v562 = env;
                v575 = NativeSupport.raw(a1, 3, Object.class, 0, v563);
                v575[0] = v408;
                v575[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
                v575[2] = v573;
                v609 = InternalUtil.invokeMethodHandle();
                v609 = InternalUtil.spreadOf();
                v589 = NewGlobalRef(v609);
                v609 = sub_46EF4360ED20(a1, 86048, v589);
                // label LABEL_363:
                v394 = env;
                if (Object.class != 0) {
                    v395 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v395[0] = v581;
                    v401 = Long.valueOf();
                    v395[1] = v401;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_377;
                    }
                    v402 = Long.valueOf();
                    v395[2] = v402;
                    v585 = InternalUtil.invokeSpread();
                    v587 = env;
                    if (NativeSupport.hasException()) {
                        v403 = NativeSupport.raw(a1);
                        // goto LABEL_402;
                    }
                    if ((NativeSupport.raw(a1)) == 0) {
                        if (v585 != 0) {
                            Throw(v585);
                        } else {
                            v591 = env;
                            if (NullPointerException.class == 0) {
                                v403 = NativeSupport.raw(a1);
                                // goto LABEL_402;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        }
                    }
                    v403 = NativeSupport.exceptionOccurred();
                } else {
                    v403 = NativeSupport.raw(a1);
                }
                // label LABEL_402:
                v186 = env;
                if (Pl.class == 0) {
                    // goto LABEL_435;
                }
                v417 = NativeSupport.raw(a1, v403, Pl.class);
                // goto LABEL_404;
                // goto LABEL_527;
                v581 = NativeSupport.raw(a1);
                // goto LABEL_544;
            }
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v462 = env;
            v483 = NativeSupport.raw(a1, 2, Class.class, 0);
            v483[0] = Integer.TYPE;
            if (Long.class == 0) {
                // goto LABEL_359;
            }
            v480 = env;
            v488 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v483[1] = v488;
            if (MethodType.class == 0) {
                // goto LABEL_359;
            }
            v490 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_359;
            }
            v462 = env;
            v492 = NativeSupport.raw(a1, 3, Object.class, 0, v483, v471);
            v492[0] = v408;
            v492[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
            v492[2] = v490;
            v609 = InternalUtil.invokeMethodHandle();
            v609 = InternalUtil.spreadOf();
            v498 = NewGlobalRef(v609);
            v609 = sub_46EF4360ED20(a1, 86044, v498);
            // goto LABEL_262;
            // label LABEL_359:
            v390 = NativeSupport.exceptionOccurred();
            // goto LABEL_360;
            // goto LABEL_470;
            // goto LABEL_538;
            // label LABEL_470:
            v390 = NativeSupport.raw(a1);
            // goto LABEL_360;
        }
        // label LABEL_262:
        v296 = env;
        if (Object.class == 0) {
            v91 = NativeSupport.raw(a1);
            v93 = env;
            if (Pl.class == 0) {
                // goto LABEL_500;
            }
            if ((NativeSupport.raw(a1, v91, Pl.class)) == 0) {
                v417 = v91 instanceof Pl;
                // label LABEL_404:
                if (v417 == 0) {
                    // goto LABEL_501;
                }
                // goto LABEL_405;
            }
            // goto LABEL_362;
        }
        v297 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_359;
        }
        if (Integer.class == 0) {
            // goto LABEL_359;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_359;
        }
        v301 = Integer.valueOf();
        v297[0] = v301;
        if (NativeSupport.hasException()) {
            // goto LABEL_359;
        }
        if (Long.class == 0) {
            // goto LABEL_359;
        }
        if (Long.class == 0) {
            // goto LABEL_359;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_359;
        }
        v305 = Long.valueOf();
        v297[1] = v305;
        if (NativeSupport.hasException()) {
            // goto LABEL_359;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_359;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_359;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_359;
        }
        v309 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_359;
        }
        if (Integer.class == 0) {
            // goto LABEL_359;
        }
        if (self.intValue == 0) {
            // goto LABEL_359;
        }
        v311 = v309.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_359;
        }
        if (v69 < v311) {
            // goto LABEL_78;
        }
        if (((int)(NativeSupport.raw(86051, v609))) != 0) {
            // goto LABEL_308;
        }
        if (Object.class == 0) {
            // goto LABEL_377;
        }
        if (lookup == 0) {
            // goto LABEL_377;
        }
        v313 = Object.lookup();
        // goto LABEL_377;
        v315 = env;
        if (Class.class == 0) {
            // goto LABEL_530;
        }
        v316 = NativeSupport.raw(a1, 3, Class.class, 0);
        v315 = env;
        // label LABEL_530:
        v409 = NativeSupport.raw(a1);
        // goto LABEL_378;
        NativeSupport.raw(a1, v316, 2, v319);
        if (methodType == 0) {
            // goto LABEL_377;
        }
        v323 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_377;
        }
        // goto LABEL_377;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_377;
        }
        v325 = env;
        if (self.findStatic == 0) {
            // label LABEL_541:
            v409 = NativeSupport.raw(a1);
            // goto LABEL_378;
        }
        NativeSupport.raw(a1, "a");
        v610 = v313.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_377;
        }
        if (Integer.class == 0) {
            // goto LABEL_377;
        }
        v331 = env;
        if (Integer.TYPE == 0) {
            // goto LABEL_536;
        }
        NativeSupport.raw(a1, Integer.class, Integer.TYPE);
        v315 = env;
        if (Class.class == 0) {
            // goto LABEL_530;
        }
        v334 = NativeSupport.raw(a1, 2, Class.class, 0);
        v334[0] = Integer.TYPE;
        if (Long.class == 0) {
            // goto LABEL_377;
        }
        v331 = env;
        if (Long.TYPE == 0) {
            // label LABEL_536:
            v409 = NativeSupport.raw(a1);
            // goto LABEL_378;
        }
        v339 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v334[1] = v339;
        if (MethodType.class == 0) {
            // goto LABEL_377;
        }
        v341 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_377;
        }
        v315 = env;
        if (Object.class == 0) {
            // goto LABEL_530;
        }
        v343 = NativeSupport.raw(a1, 3, Object.class, 0, v334, v323);
        v343[0] = v313;
        v343[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
        v343[2] = v341;
        if (InternalUtil.class == 0) {
            // goto LABEL_377;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_377;
        }
        v609 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_377;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_377;
        }
        v609 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_377;
        }
        v349 = NewGlobalRef(v609);
        v609 = sub_46EF4360ED20(a1, 86051, v349);
        // label LABEL_308:
        v315 = env;
        if (Object.class == 0) {
            // goto LABEL_530;
        }
        v351 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_377;
        }
        if (Integer.class == 0) {
            // goto LABEL_377;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_377;
        }
        v355 = Integer.valueOf();
        v351[0] = v355;
        if (NativeSupport.hasException()) {
            // goto LABEL_377;
        }
        if (Long.class == 0) {
            // goto LABEL_377;
        }
        if (Long.class == 0) {
            // goto LABEL_377;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_377;
        }
        v359 = Long.valueOf();
        v351[1] = v359;
        if (NativeSupport.hasException()) {
            // goto LABEL_377;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_377;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_377;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_377;
        }
        v363 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_377;
        }
        if (Integer.class == 0) {
            // goto LABEL_377;
        }
        if (self.intValue == 0) {
            // goto LABEL_377;
        }
        v365 = v363.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_377;
        }
        if (self == 0) {
            v331 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_327;
            // label LABEL_377:
            v409 = NativeSupport.exceptionOccurred();
            // label LABEL_378:
            v186 = env;
            if (Pl.class == 0) {
                // goto LABEL_435;
            }
            if ((NativeSupport.raw(a1, v409, Pl.class)) == 0) {
                // goto LABEL_501;
            }
            // label LABEL_405:
            if (((int)(NativeSupport.raw(86054, v609))) != 0) {
                // goto LABEL_184;
            }
            v429 = Object.lookup();
            return false;
            v431 = new Class[3];
            v431[0] = MethodHandles.Lookup.class;
            v431[1] = String.class;
            v431[2] = MethodType.class;
            v438 = MethodType.methodType();
            return false;
            v610 = v429.findStatic();
            return false;
            v444 = new Class[3];
            v444[0] = Object.class;
            v444[1] = Long.TYPE;
            v444[2] = Long.TYPE;
            v453 = MethodType.methodType();
            v455 = new Object[3];
            v455[0] = v429;
            v455[1] = "hBH\u4470\u773b\u3b46\u7077\u773b\u3b50\u5348\u7000D\u4677\u7700p\u5077\u4800S\u6f62\u746f\u7473\u6172p\u6f74\u7453\u6972\u676e\u6800\u7361\u4368\u646fe\u7165\u6175\u736c\u4700\u3b47\u4a50\u743bM\u4747\u5000J\u4d74";
            v455[2] = v453;
            v609 = InternalUtil.invokeMethodHandle();
            v609 = InternalUtil.spreadOf();
            v258 = NewGlobalRef(v609);
            // goto LABEL_434;
            // goto LABEL_536;
        }
        // label LABEL_327:
        if (D3.class == 0) {
            // goto LABEL_377;
        }
        if (self.T == 0) {
            // goto LABEL_377;
        }
        self.T = v365;
        if (NativeSupport.hasException()) {
            // goto LABEL_377;
        }
        // label LABEL_78:
    }

    // native EA: 0x46ef37dc4580  (([Ljava/lang/Object;)V)
    // lift confidence: medium
     void j(Object[] arg0) {
            byte v8;
            long v15;
            long v19;
            long v23;
            long v27;
            int v29;
            long v36;
            long v38;
            long v41;
            long v46;
            long v54;
            long v61;
            long v63;
            long v69;
            long v73;
            long v76;

        if (arg0 == 0) {
            // goto LABEL_33;
        }
        if (arg0.length <= 0) {
            // goto LABEL_33;
        }
        v8 = arg0[0] instanceof Long;
        if (v8 == 0) {
            // label LABEL_33:
            return;
        }
        if (arg0[0] != 0) {
            arg0[0].longValue();
            if (((int)(NativeSupport.raw(86046, v73))) == 0) {
                v36 = Object.lookup();
                return;
                v38 = new Class[3];
                v41 = env;
                NativeSupport.raw(a1, v38, 0, MethodHandles.Lookup.class);
                v38[1] = String.class;
                v38[2] = MethodType.class;
                v46 = MethodType.methodType();
                v76 = v36.findStatic();
                v54 = new Class[2];
                v54[0] = Integer.TYPE;
                v54[1] = Long.TYPE;
                v61 = MethodType.methodType();
                v63 = new Object[3];
                v63[0] = v36;
                v63[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                v63[2] = v61;
                v73 = InternalUtil.invokeMethodHandle();
                v73 = InternalUtil.spreadOf();
                v69 = NewGlobalRef(v73);
                v73 = sub_46EF4360ED20(a1, 86046, v69);
            }
            v15 = new Object[2];
            v19 = Integer.valueOf();
            v15[0] = v19;
            v23 = Long.valueOf();
            v15[1] = v23;
            v27 = InternalUtil.invokeSpread();
            v29 = v27.intValue();
            self.T = v29;
        }
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef37dc51e0  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef37dc51f0  ((IJ)I)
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

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x79C6;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (D3.d == 0) {
            // goto LABEL_206;
        }
        v158 = D3.d.get(v9);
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
        if (D3.c == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= D3.c.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(D3.c, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(D3.c, v40, 2);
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
        if (D3.e == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = D3.e.get(v158);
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
            if (((int)(NativeSupport.raw(86057, v183))) != 0) {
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
                v114 = sub_46EF4360ED20(a1, 86057, v119);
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
            if (((int)(NativeSupport.raw(86060, v182))) != 0) {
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
                v122 = sub_46EF4360ED20(a1, 86060, v125);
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
                        if (((int)(NativeSupport.raw(86062, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x330044002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 86062, v155);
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
            if (D3.class == 0) {
                // goto LABEL_185;
            }
            if (D3.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (D3.e == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, D3.class, D3.e);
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
        if (D3.d == 0) {
            // goto LABEL_206;
        }
        v158 = D3.d.putIfAbsent(v9);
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

    // native EA: 0x46ef37dc7630  ((IJIIJ)I)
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

    // native EA: 0x46ef37dc7730  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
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
        v73 = D3.a(v73);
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

    // native EA: 0x46ef37dc8330  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (D3.class == 0) {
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
        if (((int)(NativeSupport.raw(86063, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 86063, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(86064, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 86064, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(86065, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 86065, v86);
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

    // native EA: 0x46ef37dc95a0  ((JJ)I)
    // lift confidence: low
    private static int a(long arg0, long arg1) {
            long v5;
            int v6;
            long v15;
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
        if (D3.class == 0) {
            // goto LABEL_137;
        }
        if (D3.g == 0) {
            // goto LABEL_137;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_137;
        }
        if (D3.g == 0) {
            // goto LABEL_134;
        }
        if (v6 >= D3.g.length) {
            // label LABEL_121:
            // goto LABEL_135;
        }
        if (D3.g[0] != 0) {
            // goto LABEL_7;
        }
        if (D3.class == 0) {
            // goto LABEL_137;
        }
        if (D3.f == 0) {
            // goto LABEL_137;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_137;
        }
        if (D3.f == 0) {
            // label LABEL_134:
            // label LABEL_135:
            // goto LABEL_137;
        }
        if (v6 >= D3.f.length) {
            // goto LABEL_121;
        }
        if (String.class == 0) {
            // goto LABEL_137;
        }
        if ((D3.f[0] != 0) && ((D3.f[0] instanceof String) != 0)) {
            if (((v5 >> 42) & 0x3F) == 0x3F) {
                v15 = -27;
            } else {
                v15 = (v5 >> 42) & 0x3F;
                switch (v15) {
                    case 0:
                        break;
                    case 1:
                        v15 = -39;
                        break;
                    case 2:
                        v15 = -4;
                        break;
                    case 3:
                        v15 = -8;
                        break;
                    case 4:
                        v15 = -9;
                        break;
                    case 5:
                        v15 = -34;
                        break;
                    case 6:
                        v15 = -45;
                        break;
                    case 7:
                        v15 = -35;
                        break;
                    case 8:
                        v15 = -23;
                        break;
                    case 9:
                        v15 = -52;
                        break;
                    case 10:
                        v15 = -46;
                        break;
                    case 11:
                        v15 = -6;
                        break;
                    case 12:
                        v15 = -43;
                        break;
                    case 13:
                        v15 = -13;
                        break;
                    case 14:
                        v15 = -14;
                        break;
                    case 15:
                        v15 = -58;
                        break;
                    case 16:
                        v15 = -40;
                        break;
                    case 17:
                        v15 = -53;
                        break;
                    case 18:
                        v15 = -37;
                        break;
                    case 19:
                        v15 = -16;
                        break;
                    case 20:
                        v15 = -36;
                        break;
                    case 21:
                        v15 = -47;
                        break;
                    case 22:
                        v15 = -55;
                        break;
                    case 23:
                        v15 = -1;
                        break;
                    case 24:
                        v15 = -2;
                        break;
                    case 25:
                        v15 = -25;
                        break;
                    case 26:
                        v15 = -29;
                        break;
                    case 27:
                        v15 = -30;
                        break;
                    case 28:
                        v15 = -50;
                        break;
                    case 29:
                        v15 = -28;
                        break;
                    case 30:
                        v15 = -31;
                        break;
                    case 31:
                        v15 = -22;
                        break;
                    case 32:
                        v15 = -48;
                        break;
                    case 33:
                        v15 = -44;
                        break;
                    case 34:
                        v15 = -62;
                        break;
                    case 35:
                        v15 = -54;
                        break;
                    case 36:
                        v15 = -5;
                        break;
                    case 37:
                        v15 = -24;
                        break;
                    case 38:
                        v15 = -19;
                        break;
                    case 39:
                        v15 = -3;
                        break;
                    case 40:
                        v15 = -12;
                        break;
                    case 41:
                        v15 = -49;
                        break;
                    case 42:
                        v15 = -10;
                        break;
                    case 43:
                        v15 = -20;
                        break;
                    case 44:
                        v15 = -41;
                        break;
                    case 45:
                        v15 = -56;
                        break;
                    case 46:
                        v15 = -60;
                        break;
                    case 47:
                        v15 = -42;
                        break;
                    case 48:
                        v15 = -51;
                        break;
                    case 49:
                        v15 = -63;
                        break;
                    case 50:
                        v15 = -32;
                        break;
                    case 51:
                        v15 = -26;
                        break;
                    case 52:
                        v15 = -11;
                        break;
                    case 53:
                        v15 = -21;
                        break;
                    case 54:
                        v15 = -17;
                        break;
                    case 55:
                        v15 = -38;
                        break;
                    case 56:
                        v15 = -33;
                        break;
                    case 57:
                        v15 = -7;
                        break;
                    case 58:
                        v15 = -61;
                        break;
                    case 59:
                        v15 = -18;
                        break;
                    case 60:
                        v15 = -57;
                        break;
                    case 61:
                        v15 = -15;
                        break;
                    case 62:
                        v15 = -59;
                        break;
                    default:
                        abort();
                }
            }
            v16 = new int[6];
            if (v16 != 0) {
                while (1) {
                    if (0 >= 0xFF) {
                    } else {
                        v22 = 0 + 1;
                    }
                    v62 = (v15 + ((v5 >> 35) & 0x7F)) + (((v15 + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
                    if (v16 == 0) {
                        // goto LABEL_134;
                    }
                    if ((0 >= v16.length) || (0 < 0)) {
                        // goto LABEL_121;
                    }
                    NativeSupport.setIntArrayRegion(v16, (int)(v19++), 1, v62);
                    if (7 == (-7)) {
                        if (String.class == 0) {
                            break;
                        }
                        v26 = D3.f[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_135;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (D3.f[0] == 0) {
                            // goto LABEL_134;
                        }
                        v55 = D3.f[0].toCharArray();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (v55 == 0) {
                            // goto LABEL_134;
                        }
                        if (v55.length > 0) {
                            while (1) {
                                if ((++v33) > 0xFF) {
                                    if (v16 == 0) {
                                        // goto LABEL_134;
                                    }
        }
                                if (v16.length == 0) {
                                    if (ArithmeticException.class == 0) {
                                        // goto LABEL_137;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_137;
                                    }
                                }
                                v38 = 0 == (-1) ? 0 : 0 % 0;
                                if (v16 == 0) {
                                    // goto LABEL_134;
                                }
                                if ((v38 >= v16.length) || (v38 < 0)) {
                                    // goto LABEL_121;
                                }
                                v40 = GetPrimitiveArrayCritical(v16, 0);
                                v57 = *(v40 + (4 * v38));
                                ReleasePrimitiveArrayCritical(v16, v40, 2);
                                if (v57 == 0) {
                                    // goto LABEL_124;
                                }
                                if (v55 == 0) {
                                    // goto LABEL_134;
                                }
                                if (0 >= v55.length) {
                                    // goto LABEL_121;
                                }
                                if (0 < 0) {
                                    // goto LABEL_121;
                                }
                                v41 = GetPrimitiveArrayCritical(v55, 0);
                                v63 = *(v41 + (2 * 0));
                                ReleasePrimitiveArrayCritical(v55, v41, 2);
                                v64 = v63 ^ v57;
                                if (0 >= v55.length) {
                                    // goto LABEL_121;
                                }
                                NativeSupport.setCharArrayRegion(v55, (int)(v32++), 1, v64);
                                if (0 >= v55.length) {
                                    // goto LABEL_124;
                                }
                            }
                        }
                        // label LABEL_124:
                        if (D3.class == 0) {
                            break;
                        }
                        if (D3.g == 0) {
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
                        if (D3.g == 0) {
                            // goto LABEL_134;
                        }
                        D3.g[(int)v6] = v50;
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        // goto LABEL_7;
                    }
                }
            }
            // label LABEL_137:
            if (0 == 0) {
                return 0;
            }
            // goto LABEL_138;
        }
        // label LABEL_7:
        if (0 == 0) {
            return 0;
        }
        // label LABEL_138:
        PopLocalFrame(0);
    }

    // native EA: 0x46ef37dca450  (()V)
    // lift confidence: low
    private static void a() {
            long v12;
            long v14;
            long v16;
            long v18;
            long v19;
            long v21;
            long v22;
            long v24;
            long v25;
            long v27;
            long v28;
            long v30;
            long v31;
            long v33;
            long v35;
            long v36;
            long v37;
            long v38;
            long v39;
            long v40;
            long v41;
            Object[] v52 = new Object[4];
            Object[] v55 = new Object[4];
            Object[] v56 = new Object[8];
            Object[] v58 = new Object[9];

        if (((int)(NativeSupport.raw(86066, v41))) != 0) {
            if (D3.f != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v12 = NativeSupport.newString(&0x51004A00310071);
            v41 = v12.intern();
            v14 = NewGlobalRef(v41);
            v41 = sub_46EF4360ED20(env, 86066, v14);
            if (D3.f != 0) {
                // label LABEL_7:
                D3.f[0] = v41;
                if (((int)(NativeSupport.raw(86067, v40))) != 0) {
                } else {
                    __rdtsc();
                    v16 = NativeSupport.newString(&0x6F002200710048);
                    v40 = v16.intern();
                    v18 = NewGlobalRef(v40);
                    v40 = sub_46EF4360ED20(env, 86067, v18);
                }
                D3.f[1] = v40;
                if (((int)(NativeSupport.raw(86068, v39))) != 0) {
                } else {
                    __rdtsc();
                    v19 = NativeSupport.newString(&0x7E00390073000E);
                    v39 = v19.intern();
                    v21 = NewGlobalRef(v39);
                    v39 = sub_46EF4360ED20(env, 86068, v21);
                }
                D3.f[2] = v39;
                if (((int)(NativeSupport.raw(86069, v38))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v22 = NativeSupport.newString(stack);
                    v38 = v22.intern();
                    v24 = NewGlobalRef(v38);
                    v38 = sub_46EF4360ED20(env, 86069, v24);
                }
                D3.f[3] = v38;
                if (((int)(NativeSupport.raw(86070, v37))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v25 = NativeSupport.newString(stack);
                    v37 = v25.intern();
                    v27 = NewGlobalRef(v37);
                    v37 = sub_46EF4360ED20(env, 86070, v27);
                }
                D3.f[4] = v37;
                if (((int)(NativeSupport.raw(86071, v36))) != 0) {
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
                    v28 = NativeSupport.newString(stack);
                    v36 = v28.intern();
                    v30 = NewGlobalRef(v36);
                    v36 = sub_46EF4360ED20(env, 86071, v30);
                }
                D3.f[5] = v36;
                if (((int)(NativeSupport.raw(86072, v35))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v31 = NativeSupport.newString(stack);
                    v35 = v31.intern();
                    v33 = NewGlobalRef(v35);
                    v35 = sub_46EF4360ED20(env, 86072, v33);
                }
                D3.f[6] = v35;
                return;
            }
        }
    }

    // native EA: 0x46ef37dcaf30  ((JJ)Ljava/lang/Class;)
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

        v53 = D3.a(arg0);
        v54 = v53;
        if (D3.f == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= D3.f.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((D3.f[0] == 0) || (v15 = D3.f[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((D3.f[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (D3.class == 0) {
            // goto LABEL_41;
        }
        if (D3.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (D3.g == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, D3.class, D3.g);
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
        if (D3.class == 0) {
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
        if (D3.class == 0) {
            // goto LABEL_41;
        }
        if (D3.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, D3.class, D3.f);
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

    // native EA: 0x46ef37dcb710  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef37dcbb90  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (D3.class == 0) {
            // goto LABEL_4;
        }
        if (D3.a == 0) {
            // goto LABEL_4;
        }
        v30 = D3.a(arg0);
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
                if (D3.class == 0) {
                    // goto LABEL_4;
                }
                if (D3.b == 0) {
                    // goto LABEL_4;
                }
                v30 = D3.b(v30);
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

    // native EA: 0x46ef37dcbf70  ((JJ)Ljava/lang/reflect/Field;)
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

        if (D3.class == 0) {
            // goto LABEL_4;
        }
        if (D3.a == 0) {
            // goto LABEL_4;
        }
        v150 = D3.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (D3.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (D3.f == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= D3.f.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (D3.f[0] != 0) {
            v16 = D3.f[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (D3.g == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (D3.g == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < D3.g.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (D3.g[0] != 0) {
                        v150 = D3.g[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (D3.g[0] != 0) {
                            v150 = D3.g[0].substring(v151);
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
                            if (D3.class == 0) {
                                // goto LABEL_4;
                            }
                            if (D3.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = D3.b(v150);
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
                            if (D3.g[0] != 0) {
                                v150 = D3.g[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (D3.g[0] != 0) {
                                    v150 = D3.g[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (D3.g[0] != 0) {
                                        v150 = D3.g[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = D3.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (D3.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = D3.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (D3.f == 0) {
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
                                                if (D3.f == 0) {
                                                    // goto LABEL_182;
                                                }
                                                D3.f[(int)v151] = v124;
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
                                                        if (D3.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (D3.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = D3.b(v150);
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
                                            if (D3.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = D3.g[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(86073, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 86073, v94);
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
                                                if (((int)(NativeSupport.raw(86074, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 86074, v148);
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
                                            if (D3.g[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = D3.g[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = D3.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (D3.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (D3.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = D3.b(&0x12D5CCB368674);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = D3.g[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (D3.class == 0) {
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
        v108 = D3.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (D3.f[0] == 0) {
            // goto LABEL_182;
        }
        v150 = D3.f[0].getKey();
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

    // native EA: 0x46ef37dcdf50  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef37dce6d0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (D3.class == 0) {
            // goto LABEL_4;
        }
        if (D3.a == 0) {
            // goto LABEL_4;
        }
        v37 = D3.a(arg0);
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
                if (D3.class == 0) {
                    // goto LABEL_4;
                }
                if (D3.b == 0) {
                    // goto LABEL_4;
                }
                v37 = D3.b(v37);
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

    // native EA: 0x46ef37dd0950  ((JJ)Ljava/lang/reflect/Method;)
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

        if (D3.class == 0) {
            // goto LABEL_4;
        }
        if (D3.a == 0) {
            // goto LABEL_4;
        }
        v315 = D3.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (D3.f == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (D3.f == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= D3.f.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((D3.f[0] == 0) || (v16 = D3.f[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = D3.f[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (D3.f[0] != 0) {
                v315 = D3.f[0].getKey();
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
        if (AbstractMap.SimpleImmutableEntry.g == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.g == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.g.length) || (((int)v316) < 0)) {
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
        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.g[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.g[0].substring(v316);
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
        if (D3.class == 0) {
            // goto LABEL_4;
        }
        if (D3.b == 0) {
            // goto LABEL_4;
        }
        v315 = D3.b(v315);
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
        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.g[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.g[0].substring(v316);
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
            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.g[0].indexOf(v316);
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
                if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.g[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.g[0].substring(v316);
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
                if (D3.class == 0) {
                    // goto LABEL_4;
                }
                if (D3.b == 0) {
                    // goto LABEL_4;
                }
                v315 = D3.b(v315);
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
        if (D3.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (D3.a == 0) {
                // goto LABEL_4;
            }
            v315 = D3.a(&AbstractMap.SimpleImmutableEntry.g[0]);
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
            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.g[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(86075, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 86075, v105);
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
            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.g[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = D3.b(&0x12D5CCB368674);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.g[0].getInterfaces();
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
                            if (D3.class == 0) {
                                // goto LABEL_4;
                            }
                            if (D3.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = D3.b(v315);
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
                        if (D3.f == 0) {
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
                        if (D3.f == 0) {
                            // goto LABEL_289;
                        }
                        D3.f[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(86079, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 86079, v172);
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
                        if (((int)(NativeSupport.raw(86080, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 86080, v197);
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
                        if (D3.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = D3.f[0].getName();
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
                        if (D3.f[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = D3.f[0].getName();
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
                            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.g[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.g[0][0];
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
                                if (((int)(NativeSupport.raw(86082, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 86082, v223);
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
                                if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.g[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.g[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.g[0].toString();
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
                        if (D3.class == 0) {
                            // goto LABEL_4;
                        }
                        if (D3.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = D3.b(&0x12D5CCB368674);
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
            if (D3.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.f == 0) {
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
        if (Class.f == 0) {
            // goto LABEL_289;
        }
        Class.f[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef37dceb30  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if (((int)v138) <= 210) {
            if ((((int)v138) != 65) && (((int)v138) != 122)) {
                // goto LABEL_18;
            }
            // goto LABEL_11;
        }
        if ((((int)v138) == 241) || (((int)v138) == 211)) {
            // label LABEL_11:
            if (D3.class == 0) {
                // goto LABEL_22;
            }
            if (D3.class == 0) {
                // goto LABEL_22;
            }
            v15 = env;
            if (D3.c == 0) {
                // goto LABEL_48;
            }
            v138 = NativeSupport.raw(a1, D3.class, D3.c, arg4);
            if (NativeSupport.hasException()) {
                // label LABEL_22:
                v24 = NativeSupport.exceptionOccurred();
                // goto LABEL_23;
            }
            v19 = env;
            if (D3.f == 0) {
                // goto LABEL_200;
            }
            v138 = NativeSupport.raw(a1, D3.class, D3.f);
            if (NativeSupport.hasException()) {
                // goto LABEL_17;
            }
            v49 = env;
            if (D3.a == 0) {
                v20 = NativeSupport.raw(a1);
                // goto LABEL_201;
            }
            v139 = NativeSupport.raw(a1, D3.class, D3.a, arg4);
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
                        case 65:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 211:
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_17;
                            }
                            break;
                        case 122:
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
        if (D3.class == 0) {
            // goto LABEL_22;
        }
        if (D3.class == 0) {
            // goto LABEL_22;
        }
        v15 = env;
        v138 = NativeSupport.raw(a1, D3.class, D3.d, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_22;
        }
        v45 = env;
        if (D3.f == 0) {
            // goto LABEL_222;
        }
        v138 = NativeSupport.raw(a1, D3.class, D3.f);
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
        if (D3.a == 0) {
            // goto LABEL_109;
        }
        v139 = NativeSupport.raw(a1, D3.class, D3.a, arg4);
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
                                if (v138 == 104) {
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_51;
                                    }
                                } else {
                                    if (v138 == 205) {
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
        if (((int)(NativeSupport.raw(86084, v146))) != 0) {
        } else {
            __rdtsc();
            v90 = NativeSupport.newString(&3801120);
            v146 = v90.intern();
            v92 = NewGlobalRef(v146);
            v39 = sub_46EF4360ED20(a1, 86084, v92);
        }
        if (v138 == 0) {
            // goto LABEL_159;
        }
        v138 = v138.append(v39);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(86085, v145))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v108 = NativeSupport.newString(&0x6C0075006E0020);
                    v145 = v108.intern();
                    v110 = NewGlobalRef(v145);
                    v93 = sub_46EF4360ED20(a1, 86085, v110);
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
        if (((int)(NativeSupport.raw(86087, v144))) != 0) {
        } else {
            __rdtsc();
            v111 = NativeSupport.newString(&3801120);
            v144 = v111.intern();
            v113 = NewGlobalRef(v144);
            v95 = sub_46EF4360ED20(a1, 86087, v113);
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

    // native EA: 0x46ef37dd3e70  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = D3.a(arg0);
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

    // native EA: 0x46ef37dd44f0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (D3.class == 0) {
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
        if (D3.class == 0) {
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
        if (((int)(NativeSupport.raw(86076, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 86076, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(86077, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 86077, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(86078, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 86078, v79);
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
            super.<init>(v86, D3.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef37dd56a0  (()V)
    // lift confidence: low
    private static void _26685e4993853be07418b13850de1a6a() {
            long v22;
            long v29;
            long v30;
            long v35;
            long v39;
            int v44;
            long v47;
            long v49;
            long v50;
            long v52;
            int v54;
            int v57;
            long v64;
            long v69;
            long v71;
            long v72;
            long v74;
            long v81;
            long v82;
            long v84;
            long v88;
            long v90;
            long v92;
            long v94;
            long v96;
            long v98;
            long v100;
            long v102;
            long v104;
            int v105;
            int v112;
            int v118;
            int v120;
            int v122;
            long v124;
            int v125;
            long v127;
            int v128;
            long v130;
            int v131;
            long v133;
            int v134;
            int v136;
            int v140;
            long v141;
            int v142;
            long v143;
            int v144;
            long v145;
            int v146;
            long v147;
            int v148;
            long v149;
            int v150;
            long v151;
            int v152;
            long v153;
            int v154;
            long v155;
            int v156;
            long v164;
            int v169;
            long v170;
            long v172;
            long v176;
            long v177;
            long v179;
            long v182;
            long v184;
            long v186;
            long v188;
            long v190;
            long v192;
            long v194;
            long v196;
            int v199;
            long v208;
            long v214;
            long v216;
            long v223;
            long v232;
            long v239;
            long v241;
            long v247;
            long v249;
            long v253;
            long v257;
            long v261;
            long v269;
            long v270;
            long v271;
            long v272;
            long v286;
            long v287;
            long v288;
            long v290;
            long v291;
            long v292;
            long v293;
            long v294;
            long v295;
            long v296;
            int v326;
            Object[] v327 = new Object[2];
            Object[] v329 = new Object[2];
            Object[] v331 = new Object[4];
            Object[] v333 = new Object[4];
            Object[] v334 = new Object[15];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v269 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v269 == 0) {
            // goto LABEL_278;
        }
        v269 = v269.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.Vk == 0) {
            // goto LABEL_4;
        }
        v269 = odd.Vk(v269);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (D3.class == 0) {
            // goto LABEL_4;
        }
        if (D3.a == 0) {
            // goto LABEL_4;
        }
        D3.a = v269;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v269 = 7;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v269 = new Object[(int)v269];
        if (v269 == 0) {
            // goto LABEL_4;
        }
        if (D3.f == 0) {
            // goto LABEL_4;
        }
        D3.f = v269;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v269 = 7;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v269 = new String[(int)v269];
        if (v269 == 0) {
            // goto LABEL_4;
        }
        if (D3.g == 0) {
            // goto LABEL_4;
        }
        D3.g = v269;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (D3.a == 0) {
            // goto LABEL_4;
        }
        D3.a();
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
        v271.m256i_i32[0] = 13;
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v22 == 0) {
            // goto LABEL_278;
        }
        super.<init>(v271);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (D3.class == 0) {
            // goto LABEL_4;
        }
        if (D3.e == 0) {
            // goto LABEL_4;
        }
        D3.e = v22;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (D3.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v29 = D3.a ^ 0x5A298F336B56;
        if (((int)(NativeSupport.raw(86081, v296))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v47 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v296 = v47.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v49 = NewGlobalRef(v296);
            v30 = sub_46EF4360ED20(env, 86081, v49);
        }
        v269 = Cipher.getInstance(v30);
        v270 = (int)(((int)(v269 >>> 32)) >>> 32);
        v270 = 2;
        if (((int)(NativeSupport.raw(86083, v295))) != 0) {
        } else {
            __rdtsc();
            v50 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v295 = v50.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v52 = NewGlobalRef(v295);
            v35 = sub_46EF4360ED20(env, 86083, v52);
        }
        v271.m256i_i64[0] = v35;
        v271.m256i_i64[0] = SecretKeyFactory.getInstance(v271);
        v271.m256i_i32[2] = 8;
        v39 = new byte[8];
        v271.m256i_i64[1] = v39;
        if (v39 != 0) {
            v271.m256i_i64[2] = v39;
            v271.m256i_i32[6] = 0;
            v272 = (int)(SHIBYTE(D3.a));
            if ((v271.m256i_i32[6] >= v39.length) || (v271.m256i_i32[6] < 0)) {
                // label LABEL_222:
                // goto LABEL_279;
            }
            NativeSupport.setByteArrayRegion(v39, v271.m256i_u32[6], 1, v272);
            while (1) {
                v271.m256i_i64[2] = v271.m256i_i64[1];
                v271.m256i_i32[6] = 1;
                v272 = (int)((byte)(((long)(v29 << 8)) >> 56));
                if (v271.m256i_i64[1] == 0) {
                    break;
                }
                v57 = v271.m256i_i64[1].length;
                if ((v271.m256i_i32[6] >= v57) || (v271.m256i_i32[6] < 0)) {
                    // goto LABEL_222;
                }
                NativeSupport.setByteArrayRegion(v271.m256i_i64[1], v271.m256i_u32[6], 1, v272);
                if (0 >= 0xFF) {
                    v326 = *v271.m256i_i8;
                    *v271.m256i_i8 = v326;
                } else {
                    v54 = 0 + 1;
                }
                v271.m256i_i32[4] = ++v44;
                v271.m256i_i32[6] = 8;
                if (8 == 64) {
                    if (DESKeySpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v271.m256i_i64[2] = new DESKeySpec();
                    if (v271.m256i_i64[2] == 0) {
                        // goto LABEL_4;
                    }
                    *(v271.m256i_u64[2]) = *(v271.m256i_u64[1]);
                    v271.m256i_i64[1] = v271.m256i_i64[3];
                    v271.m256i_i64[2] = v271.m256i_i64[3];
                    v271.m256i_i64[3] = v271.m256i_i64[2];
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v271.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v271.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (SecretKeyFactory.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.generateSecret == 0) {
                        // goto LABEL_4;
                    }
                    if (v271.m256i_i64[0] == 0) {
                        break;
                    }
                    v271.m256i_i64[0] = v271.m256i_i64[0].generateSecret(v271.m256i_u64[1]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    v64 = new IvParameterSpec();
                    v271.m256i_i64[1] = v64;
                    if (v64 == 0) {
                        // goto LABEL_4;
                    }
                    v271.m256i_i64[2] = v64;
                    v271.m256i_i32[6] = 8;
                    v271.m256i_i64[3] = new byte[8];
                    if (v271.m256i_i64[3] == 0) {
                        // goto LABEL_4;
                    }
                    if (IvParameterSpec.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self. >= init>) {
                        // goto LABEL_4;
                    }
                    if (v271.m256i_i64[2] == 0) {
                        break;
                    }
                    super.<init>(v271.m256i_u64[3]);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Cipher.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.init == 0) {
                        // goto LABEL_4;
                    }
                    if (v269 == 0) {
                        break;
                    }
                    v269.init(v270);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v269 = 5;
                    v69 = new long[5];
                    if (v69 == 0) {
                        // goto LABEL_4;
                    }
                    v269 = 0;
                    if (((int)(NativeSupport.raw(86086, v294))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v72 = NativeSupport.newString(stack);
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v294 = v72.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v74 = NewGlobalRef(v294);
                        v71 = sub_46EF4360ED20(env, 86086, v74);
                    }
                    v269 = sub_46EF4360F510(env, v71);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v270 = 0;
                    v271.m256i_i32[0] = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    // label LABEL_96:
                    v286 = v54;
                    v288 = 8;
                    if (self.substring == 0) {
                        // goto LABEL_4;
                    }
                    if (v71 == 0) {
                        break;
                    }
                    v269 = v71.substring(v270);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)(NativeSupport.raw(86088, v293))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v82 = NativeSupport.newString(stack);
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v293 = v82.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v84 = NewGlobalRef(v293);
                        v81 = sub_46EF4360ED20(env, 86088, v84);
                    }
                    if (self.getBytes == 0) {
                        // goto LABEL_4;
                    }
                    if (v269 != 0) {
                        v269 = v269.getBytes(v81);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v270 = 0;
                        v271.m256i_i64[0] = v269;
                        v271.m256i_i32[2] = 0;
                        if (v269 != 0) {
                            if ((v271.m256i_i32[2] < v269.length) && (v271.m256i_i32[2] >= 0)) {
                                v88 = GetPrimitiveArrayCritical(v269, 0);
                                v271.m256i_i32[0] = *(v88 + v271.m256i_i32[2]);
                                ReleasePrimitiveArrayCritical(v269, v88, 2);
                                v271.m256i_i64[0] = ((long)v271.m256i_u32[0]) << 56;
                                v271.m256i_i64[1] = v269;
                                v271.m256i_i32[4] = 1;
                                if ((v271.m256i_i32[4] < v269.length) && (v271.m256i_i32[4] >= 0)) {
                                    v90 = GetPrimitiveArrayCritical(v269, 0);
                                    v271.m256i_i32[2] = *(v90 + v271.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v269, v90, 2);
                                    v271.m256i_i64[2] = 2;
                                    v271.m256i_i64[0] = ((long)v271.m256i_u8[8]) << 48;
                                    v271.m256i_i64[1] = v269;
                                    if ((v271.m256i_i32[4] < v269.length) && (v271.m256i_i32[4] >= 0)) {
                                        v92 = GetPrimitiveArrayCritical(v269, 0);
                                        v271.m256i_i32[2] = *(v92 + v271.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v269, v92, 2);
                                        v271.m256i_i64[2] = 3;
                                        v271.m256i_i64[0] = ((long)v271.m256i_u8[8]) << 40;
                                        v271.m256i_i64[1] = v269;
                                        if ((v271.m256i_i32[4] < v269.length) && (v271.m256i_i32[4] >= 0)) {
                                            v94 = GetPrimitiveArrayCritical(v269, 0);
                                            v271.m256i_i32[2] = *(v94 + v271.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v269, v94, 2);
                                            v271.m256i_i64[2] = 4;
                                            v271.m256i_i64[0] = ((long)v271.m256i_u8[8]) << 32;
                                            v271.m256i_i64[1] = v269;
                                            if ((v271.m256i_i32[4] < v269.length) && (v271.m256i_i32[4] >= 0)) {
                                                v96 = GetPrimitiveArrayCritical(v269, 0);
                                                v271.m256i_i32[2] = *(v96 + v271.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v269, v96, 2);
                                                v271.m256i_i64[2] = 5;
                                                v271.m256i_i64[0] = (int)(v271.m256i_i32[2] << 24);
                                                v271.m256i_i64[1] = v269;
                                                if ((v271.m256i_i32[4] < v269.length) && (v271.m256i_i32[4] >= 0)) {
                                                    v98 = GetPrimitiveArrayCritical(v269, 0);
                                                    v271.m256i_i32[2] = *(v98 + v271.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v269, v98, 2);
                                                    v271.m256i_i64[2] = 6;
                                                    v271.m256i_i64[0] = v271.m256i_u8[8] << 16;
                                                    v271.m256i_i64[1] = v269;
                                                    if ((v271.m256i_i32[4] < v269.length) && (v271.m256i_i32[4] >= 0)) {
                                                        v100 = GetPrimitiveArrayCritical(v269, 0);
                                                        v271.m256i_i32[2] = *(v100 + v271.m256i_i32[4]);
                                                        ReleasePrimitiveArrayCritical(v269, v100, 2);
                                                        v271.m256i_i64[2] = 7;
                                                        v271.m256i_i64[0] = (int)(v271.m256i_i16[4] << 8);
                                                        v271.m256i_i64[1] = v269;
                                                        if ((v271.m256i_i32[4] < v269.length) && (v271.m256i_i32[4] >= 0)) {
                                                            v102 = GetPrimitiveArrayCritical(v269, 0);
                                                            v271.m256i_i32[2] = *(v102 + v271.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v269, v102, 2);
                                                            v271.m256i_i64[0] = v271.m256i_u8[8];
                                                            v271.m256i_i64[1] = 0xFFFFFFFF;
                                                            *(v271.m256i_u64[1]) = *v271.m256i_i8;
                                                            v271.m256i_i64[0] = v271.m256i_i64[2];
                                                            v271.m256i_i32[2] = 8;
                                                            v104 = new byte[8];
                                                            v271.m256i_i64[1] = v104;
                                                            if (v104 == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            v105 = 0 + 1;
                                                            while (1) {
                                                                v287 = v288;
                                                                v288 = v269;
                                                                v271.m256i_i64[2] = v104;
                                                                v271.m256i_i32[6] = 0;
                                                                v272 = (int)(SHIBYTE(v271.m256i_u64[1]));
                                                                v118 = jni_558(env);
                                                                if (v271.m256i_i32[6] >= v118) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v104, v271.m256i_u32[6], 1, v272);
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v271.m256i_i32[6] = 1;
                                                                v272 = (int)(SBYTE6(v271.m256i_u64[1]));
                                                                v120 = v271.m256i_i64[1].length;
                                                                if (v271.m256i_i32[6] >= v120) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v271.m256i_i64[1], v271.m256i_u32[6], 1, v272);
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v271.m256i_i32[6] = 2;
                                                                v272 = (int)(SBYTE5(v271.m256i_u64[1]));
                                                                v122 = v271.m256i_i64[1].length;
                                                                if (v271.m256i_i32[6] >= v122) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v271.m256i_i64[1], v271.m256i_u32[6], 1, v272);
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v271.m256i_i32[6] = 3;
                                                                v124 = (int)(v271.m256i_u64[1] >>> 32);
                                                                v124 = SBYTE4(v271.m256i_u64[1]);
                                                                v125 = v271.m256i_i64[1].length;
                                                                if (v271.m256i_i32[6] >= v125) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v271.m256i_i64[1], v271.m256i_u32[6], 1, v124);
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v271.m256i_i32[6] = 4;
                                                                v127 = v271.m256i_u64[1] >> 24;
                                                                v127 = SBYTE3(v271.m256i_u64[1]);
                                                                v128 = v271.m256i_i64[1].length;
                                                                if (v271.m256i_i32[6] >= v128) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v271.m256i_i64[1], v271.m256i_u32[6], 1, v127);
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v271.m256i_i32[6] = 5;
                                                                v130 = v271.m256i_u64[1] >> 16;
                                                                v130 = SBYTE2(v271.m256i_u64[1]);
                                                                v131 = v271.m256i_i64[1].length;
                                                                if (v271.m256i_i32[6] >= v131) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v271.m256i_i64[1], v271.m256i_u32[6], 1, v130);
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v271.m256i_i32[6] = 6;
                                                                v133 = v271.m256i_u64[1] >> 8;
                                                                v133 = SBYTE1(v271.m256i_u64[1]);
                                                                v134 = v271.m256i_i64[1].length;
                                                                if (v271.m256i_i32[6] >= v134) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v271.m256i_i64[1], v271.m256i_u32[6], 1, v133);
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v271.m256i_i32[6] = 7;
                                                                v272 = (int)(((int)(v271.m256i_u64[1] >>> 32)) >>> 32);
                                                                v272 = (byte)v271.m256i_u64[1];
                                                                v136 = v271.m256i_i64[1].length;
                                                                if ((v271.m256i_i32[6] >= v136) || (v271.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                NativeSupport.setByteArrayRegion(v271.m256i_i64[1], v271.m256i_u32[6], 1, v272);
                                                                v271.m256i_i64[1] = v269;
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                if (Cipher.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.doFinal == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v271.m256i_i64[1] == 0) {
                                                                    // goto LABEL_278;
                                                                }
                                                                v271.m256i_i64[1] = v271.m256i_i64[1].doFinal(v271.m256i_u64[2]);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v271.m256i_i32[4] = 0;
                                                                if (v271.m256i_i64[1] == 0) {
                                                                    // goto LABEL_278;
                                                                }
                                                                v140 = v271.m256i_i64[1].length;
                                                                if (v271.m256i_i32[4] >= v140) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[4] < 0) {
                                                                    break;
                                                                }
                                                                v141 = GetPrimitiveArrayCritical(v271.m256i_i64[1], 0);
                                                                v271.m256i_i32[2] = *(v141 + v271.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v271.m256i_i64[1], v141, 2);
                                                                v271.m256i_i64[1] = ((long)v271.m256i_u32[2]) << 56;
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v271.m256i_i32[6] = 1;
                                                                v142 = v271.m256i_i64[1].length;
                                                                if (v271.m256i_i32[6] >= v142) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v143 = GetPrimitiveArrayCritical(v271.m256i_i64[1], 0);
                                                                v271.m256i_i32[4] = *(v143 + v271.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v271.m256i_i64[1], v143, 2);
                                                                v271.m256i_i64[3] = 2;
                                                                v271.m256i_i64[1] = ((long)v271.m256i_u8[16]) << 48;
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v144 = v271.m256i_i64[1].length;
                                                                if (v271.m256i_i32[6] >= v144) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v145 = GetPrimitiveArrayCritical(v271.m256i_i64[1], 0);
                                                                v271.m256i_i32[4] = *(v145 + v271.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v271.m256i_i64[1], v145, 2);
                                                                v271.m256i_i64[3] = 3;
                                                                v271.m256i_i64[1] = ((long)v271.m256i_u8[16]) << 40;
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v146 = v271.m256i_i64[1].length;
                                                                if (v271.m256i_i32[6] >= v146) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v147 = GetPrimitiveArrayCritical(v271.m256i_i64[1], 0);
                                                                v271.m256i_i32[4] = *(v147 + v271.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v271.m256i_i64[1], v147, 2);
                                                                v271.m256i_i64[3] = 4;
                                                                v271.m256i_i64[1] = ((long)v271.m256i_u8[16]) << 32;
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v148 = v271.m256i_i64[1].length;
                                                                if (v271.m256i_i32[6] >= v148) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v149 = GetPrimitiveArrayCritical(v271.m256i_i64[1], 0);
                                                                v271.m256i_i32[4] = *(v149 + v271.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v271.m256i_i64[1], v149, 2);
                                                                v271.m256i_i64[3] = 5;
                                                                v271.m256i_i64[1] = (int)(v271.m256i_i32[4] << 24);
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v150 = v271.m256i_i64[1].length;
                                                                if (v271.m256i_i32[6] >= v150) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v151 = GetPrimitiveArrayCritical(v271.m256i_i64[1], 0);
                                                                v271.m256i_i32[4] = *(v151 + v271.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v271.m256i_i64[1], v151, 2);
                                                                v271.m256i_i64[3] = 6;
                                                                v271.m256i_i64[1] = v271.m256i_u8[16] << 16;
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v152 = v271.m256i_i64[1].length;
                                                                if (v271.m256i_i32[6] >= v152) {
                                                                    break;
                                                                }
                                                                if (v271.m256i_i32[6] < 0) {
                                                                    break;
                                                                }
                                                                v153 = GetPrimitiveArrayCritical(v271.m256i_i64[1], 0);
                                                                v271.m256i_i32[4] = *(v153 + v271.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v271.m256i_i64[1], v153, 2);
                                                                v271.m256i_i64[3] = 7;
                                                                v271.m256i_i64[1] = (int)(v271.m256i_i16[8] << 8);
                                                                v271.m256i_i64[2] = v271.m256i_i64[1];
                                                                v154 = v271.m256i_i64[1].length;
                                                                if ((v271.m256i_i32[6] >= v154) || (v271.m256i_i32[6] < 0)) {
                                                                    break;
                                                                }
                                                                v155 = GetPrimitiveArrayCritical(v271.m256i_i64[1], 0);
                                                                v271.m256i_i32[4] = *(v155 + v271.m256i_i32[6]);
                                                                ReleasePrimitiveArrayCritical(v271.m256i_i64[1], v155, 2);
                                                                v271.m256i_i64[3] = 255;
                                                                v271.m256i_i64[1] = v271.m256i_u8[16];
                                                                *(v271.m256i_u64[1]) = *v271.m256i_i8;
                                                                v271.m256i_i64[0] = v271.m256i_i64[2];
                                                                if (v286 >= 0xFF) {
                                                                } else {
                                                                    v156 = v286 + 1;
                                                                }
                                                                v286 = v156;
                                                                if (v271.m256i_i32[2] != 0) {
                                                                    if (v69 == 0) {
                                                                        // goto LABEL_278;
                                                                    }
                                                                    if ((((int)v270) >= v69.length) || (((int)v270) < 0)) {
                                                                        // goto LABEL_222;
                                                                    }
                                                                    SetLongArrayRegion(v69, (int)v270, 1, v271.m256i_i64[0]);
                                                                    v269 = v287;
                                                                    v270 = v288;
                                                                    if (((int)v287) < ((int)v288)) {
                                                                        if (((int)v286) == 255) {
                                                                        } else {
                                                                            v54 = v286 + 1;
                                                                        }
                                                                        v270 = v287;
                                                                        v199 = v287 + 8;
                                                                        v271.m256i_i32[0] = v287 + 8;
                                                                        // goto LABEL_96;
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)(NativeSupport.raw(86089, v292))) != 0) {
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
                                                                        v292 = v170.intern();
                                                                        if (NativeSupport.hasException()) {
                                                                            // goto LABEL_4;
                                                                        }
                                                                        v172 = NewGlobalRef(v292);
                                                                        v164 = sub_46EF4360ED20(env, 86089, v172);
                                                                    }
                                                                    v269 = sub_46EF4360F510(env, v164);
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                } else {
                                                                    if (v269 == 0) {
                                                                        // goto LABEL_278;
                                                                    }
                                                                    if ((((int)v164) >= v269.length) || (((int)v164) < 0)) {
                                                                        // goto LABEL_222;
                                                                    }
                                                                    SetLongArrayRegion(v69, (int)v164, 1, v271.m256i_i64[0]);
                                                                    v269 = v287;
                                                                    v270 = v288;
                                                                    if (((int)v287) >= ((int)v288)) {
                                                                        D3.c = v69;
                                                                        v208 = new ConcurrentHashMap();
                                                                        if (v208 != 0) {
                                                                            if (v208 == 0) {
                                                                                // goto LABEL_278;
                                                                            }
                                                                            super.<init>();
                                                                            D3.d = v208;
                                                                            v269 = 8682;
                                                                            v271.m256i_i64[0] = 0x7EDD56436587F53C;
                                                                            v270 = D3.a ^ 0x7EDD0C6AEAB49E6A;
                                                                            if (((int)(NativeSupport.raw(86091, v290))) == 0) {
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
                                                                                // goto LABEL_4;
                                                                                if (Class.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v216 = new Class[3];
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v216[0] = MethodHandles.Lookup.class;
                                                                                if (String.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v216[1] = String.class;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v216[2] = MethodType.class;
                                                                                if (MethodType.methodType == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v223 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (MethodHandles.Lookup.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (self.findStatic == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v214.findStatic();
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
                                                                                v232 = new Class[2];
                                                                                v232[0] = Integer.TYPE;
                                                                                if (Long.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Long.TYPE == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v232[1] = Long.TYPE;
                                                                                if (MethodType.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v239 = MethodType.methodType();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (Object.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v241 = new Object[3];
                                                                                v241[0] = v214;
                                                                                v241[1] = "i";
                                                                                v241[2] = v239;
                                                                                if (InternalUtil.class == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v290 = InternalUtil.invokeMethodHandle();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                if (InternalUtil.spreadOf == 0) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v290 = InternalUtil.spreadOf();
                                                                                if (NativeSupport.hasException()) {
                                                                                    // goto LABEL_4;
                                                                                }
                                                                                v247 = NewGlobalRef(v290);
                                                                                v290 = sub_46EF4360ED20(env, 86091, v247);
                                                                            }
                                                                            v249 = new Object[2];
                                                                            v253 = Integer.valueOf();
                                                                            v249[0] = v253;
                                                                            v257 = Long.valueOf();
                                                                            v249[1] = v257;
                                                                            v261 = InternalUtil.invokeSpread();
                                                                            v269 = v261.intValue();
                                                                            D3.b = (int)v269;
                                                                        }
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (((int)v286) == 255) {
                                                                    } else {
                                                                        v169 = v286 + 1;
                                                                    }
                                                                }
                                                                v287 = v169;
                                                                v270 = v287;
                                                                v112 = v287 + 8;
                                                                v271.m256i_i32[0] = v287 + 8;
                                                                if (String.class == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (self.substring == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v71 == 0) {
                                                                    // goto LABEL_278;
                                                                }
                                                                v269 = v71.substring(v270);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(86090, v291))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v177 = NativeSupport.newString(stack);
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v291 = v177.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v179 = NewGlobalRef(v291);
                                                                    v176 = sub_46EF4360ED20(env, 86090, v179);
                                                                }
                                                                if (self.getBytes == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v269 == 0) {
                                                                    // goto LABEL_278;
                                                                }
                                                                v269 = v269.getBytes(v176);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v270 = v105;
                                                                v271.m256i_i64[0] = v269;
                                                                v271.m256i_i32[2] = 0;
                                                                if (v269 == 0) {
                                                                    // goto LABEL_278;
                                                                }
                                                                if (v271.m256i_i32[2] >= v269.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v271.m256i_i32[2] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v182 = GetPrimitiveArrayCritical(v269, 0);
                                                                v271.m256i_i32[0] = *(v182 + v271.m256i_i32[2]);
                                                                ReleasePrimitiveArrayCritical(v269, v182, 2);
                                                                v271.m256i_i64[0] = ((long)v271.m256i_u32[0]) << 56;
                                                                v271.m256i_i64[1] = v269;
                                                                v271.m256i_i32[4] = 1;
                                                                if (v271.m256i_i32[4] >= v269.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v271.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v184 = GetPrimitiveArrayCritical(v269, 0);
                                                                v271.m256i_i32[2] = *(v184 + v271.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v269, v184, 2);
                                                                v271.m256i_i64[2] = 2;
                                                                v271.m256i_i64[0] = ((long)v271.m256i_u8[8]) << 48;
                                                                v271.m256i_i64[1] = v269;
                                                                if (v271.m256i_i32[4] >= v269.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v271.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v186 = GetPrimitiveArrayCritical(v269, 0);
                                                                v271.m256i_i32[2] = *(v186 + v271.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v269, v186, 2);
                                                                v271.m256i_i64[2] = 3;
                                                                v271.m256i_i64[0] = ((long)v271.m256i_u8[8]) << 40;
                                                                v271.m256i_i64[1] = v269;
                                                                if (v271.m256i_i32[4] >= v269.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v271.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v188 = GetPrimitiveArrayCritical(v269, 0);
                                                                v271.m256i_i32[2] = *(v188 + v271.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v269, v188, 2);
                                                                v271.m256i_i64[2] = 4;
                                                                v271.m256i_i64[0] = ((long)v271.m256i_u8[8]) << 32;
                                                                v271.m256i_i64[1] = v269;
                                                                if (v271.m256i_i32[4] >= v269.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v271.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v190 = GetPrimitiveArrayCritical(v269, 0);
                                                                v271.m256i_i32[2] = *(v190 + v271.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v269, v190, 2);
                                                                v271.m256i_i64[2] = 5;
                                                                v271.m256i_i64[0] = (int)(v271.m256i_i32[2] << 24);
                                                                v271.m256i_i64[1] = v269;
                                                                if (v271.m256i_i32[4] >= v269.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v271.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v192 = GetPrimitiveArrayCritical(v269, 0);
                                                                v271.m256i_i32[2] = *(v192 + v271.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v269, v192, 2);
                                                                v271.m256i_i64[2] = 6;
                                                                v271.m256i_i64[0] = v271.m256i_u8[8] << 16;
                                                                v271.m256i_i64[1] = v269;
                                                                if (v271.m256i_i32[4] >= v269.length) {
                                                                    // goto LABEL_222;
                                                                }
                                                                if (v271.m256i_i32[4] < 0) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v194 = GetPrimitiveArrayCritical(v269, 0);
                                                                v271.m256i_i32[2] = *(v194 + v271.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v269, v194, 2);
                                                                v271.m256i_i64[2] = 7;
                                                                v271.m256i_i64[0] = (int)(v271.m256i_i16[4] << 8);
                                                                v271.m256i_i64[1] = v269;
                                                                if ((v271.m256i_i32[4] >= v269.length) || (v271.m256i_i32[4] < 0)) {
                                                                    // goto LABEL_222;
                                                                }
                                                                v196 = GetPrimitiveArrayCritical(v269, 0);
                                                                v271.m256i_i32[2] = *(v196 + v271.m256i_i32[4]);
                                                                ReleasePrimitiveArrayCritical(v269, v196, 2);
                                                                *v271.m256i_i8 = v271.m256i_u8[8] | ((int)v271.m256i_u64[0]);
                                                                *(v271.m256i_u64[1]) = *v271.m256i_i8;
                                                                v271.m256i_i64[0] = v271.m256i_i64[2];
                                                                v271.m256i_i32[2] = 8;
                                                                v271.m256i_i64[1] = new byte[8];
                                                                v105 = v105 + 1;
                                                                if (v271.m256i_i64[1] == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            // goto LABEL_222;
                        }
                    }
                    break;
                }
            }
            // label LABEL_278:
            // label LABEL_279:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
