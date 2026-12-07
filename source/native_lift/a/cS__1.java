package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/cS
public class cS extends Record {

    private CV qH; // La/CV;
    private int VH; // I
    private List e9; // Ljava/util/List;
    private String dp; // Ljava/lang/String;
    private double P1; // D
    private double PI; // D
    private static long a; // J
    private static Object[] b; // [Ljava/lang/Object;
    private static String[] c; // [Ljava/lang/String;

    public cS(CV arg0, int arg1, List arg2, String arg3, double arg4, double arg5) {
        // non-native constructor; body in original jar
    }

    public cS(CV arg0, int arg1, String arg2, double arg3, double arg4) {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef37c9a8b0  (()La/cS;)
    // lift confidence: high
    public static cS B() {
            long v5;

        v5 = 1;
            return v5 = cS.K(v5);
    }

    // native EA: 0x46ef37c9a960  ((Z)La/cS;)
    // lift confidence: low
    public static cS K(boolean arg0) {
            long v6;
            long v10;
            long v15;
            long v17;
            long v20;

        v6 = new cS();
        if (v6 != 0) {
            if (((int)(NativeSupport.raw(56458, v20))) != 0) {
            } else {
                v15 = NativeSupport.newString(0);
                v20 = v15.intern();
                v17 = NewGlobalRef(v20);
                v10 = sub_46EF4360ED20(env, 56458, v17);
            }
            if (v6 != 0) {
                super.<init>(&CV.T);
        }
        }
            return v10 = sub_46EF4360ED20(env, 56458, v17);
    }

    // native EA: 0x46ef37c9ac90  (()La/cS;)
    // lift confidence: high
    public static cS D() {
            long v5;

        v5 = 1;
            return v5 = cS.Q(v5);
    }

    // native EA: 0x46ef37c9ad40  ((Z)La/cS;)
    // lift confidence: low
    public static cS Q(boolean arg0) {
            long v6;
            long v10;
            long v15;
            long v17;
            long v20;

        v6 = new cS();
        if (v6 != 0) {
            if (((int)(NativeSupport.raw(56459, v20))) != 0) {
            } else {
                v15 = NativeSupport.newString(0);
                v20 = v15.intern();
                v17 = NewGlobalRef(v20);
                v10 = sub_46EF4360ED20(env, 56459, v17);
            }
            if (v6 != 0) {
                super.<init>(&CV.m);
        }
        }
            return v10 = sub_46EF4360ED20(env, 56459, v17);
    }

    // native EA: 0x46ef37c9b040  ((I)La/cS;)
    // lift confidence: low
    public static cS u(int arg0) {
            long v6;
            long v10;
            long v14;
            long v16;
            long v19;

        v6 = new cS();
        if (v6 != 0) {
            if (((int)(NativeSupport.raw(56460, v19))) != 0) {
            } else {
                v14 = NativeSupport.newString(0);
                v19 = v14.intern();
                v16 = NewGlobalRef(v19);
                v10 = sub_46EF4360ED20(env, 56460, v16);
            }
            if (v6 != 0) {
                super.<init>(&CV.j);
        }
        }
            return v10 = sub_46EF4360ED20(env, 56460, v16);
    }

    // native EA: 0x46ef37c9b320  ((I)La/cS;)
    // lift confidence: high
    public static cS t(int arg0) {
            long v13;

        v13 = arg0;
        v13 = Integer.valueOf(v13);
        v13 = List.of(v13);
            return v13 = cS.Q(v13);
    }

    // native EA: 0x46ef37c9b4f0  ((Ljava/util/List;)La/cS;)
    // lift confidence: low
    public static cS Q(List arg0) {
            long v8;
            long v10;
            long v12;
            byte v16;
            long v19;
            long v23;
            long v28;
            byte v30;
            int v33;
            long v38;
            long v40;
            long v42;

        if (arg0 != 0) {
            v8 = arg0.stream();
            if (v8 == 0) {
                // goto LABEL_43;
            }
            v10 = v8.distinct();
            if (v10 == 0) {
                // goto LABEL_43;
            }
            v12 = v10.toList();
        } else {
            v12 = List.of();
        }
        if (v12 == 0) {
            // goto LABEL_43;
        }
        v16 = v12.isEmpty();
        if (v16 != 0) {
            // goto LABEL_22;
        }
        v28 = v12.getFirst();
        v30 = v28 instanceof Integer;
        if (v30 == 0) {
            // label LABEL_44:
            return null;
        }
        if (v28 == 0) {
            // label LABEL_43:
            // goto LABEL_44;
        }
        v33 = v28.intValue();
        // label LABEL_22:
        v19 = new cS();
        if (v19 != 0) {
            if (((int)(NativeSupport.raw(56461, v42))) != 0) {
            } else {
                v38 = NativeSupport.newString(0);
                v42 = v38.intern();
                v40 = NewGlobalRef(v42);
                v23 = sub_46EF4360ED20(env, 56461, v40);
            }
            if (v19 != 0) {
                super.<init>(&CV.Q);
                return null;
            }
            // goto LABEL_43;
        }
    }

    // native EA: 0x46ef37c9bc60  ((D)La/cS;)
    // lift confidence: low
    public static cS p(double arg0) {
            long v6;
            long v10;
            long v14;
            long v16;
            long v19;

        v6 = new cS();
        if (v6 != 0) {
            if (((int)(NativeSupport.raw(56462, v19))) != 0) {
            } else {
                v14 = NativeSupport.newString(0);
                v19 = v14.intern();
                v16 = NewGlobalRef(v19);
                v10 = sub_46EF4360ED20(env, 56462, v16);
            }
            if (v6 != 0) {
                super.<init>(&CV.H);
        }
        }
            return v10 = sub_46EF4360ED20(env, 56462, v16);
    }

    // native EA: 0x46ef37c9bf60  ((DD)La/cS;)
    // lift confidence: low
    public static cS Q(double arg0, double arg1) {
            long v8;
            long v12;
            long v16;
            long v18;
            long v21;

        v8 = new cS();
        if (v8 != 0) {
            if (((int)(NativeSupport.raw(56463, v21))) != 0) {
            } else {
                v16 = NativeSupport.newString(0);
                v21 = v16.intern();
                v18 = NewGlobalRef(v21);
                v12 = sub_46EF4360ED20(env, 56463, v18);
            }
            if (v8 != 0) {
                super.<init>(&CV.C);
        }
        }
            return v12 = sub_46EF4360ED20(env, 56463, v18);
    }

    // native EA: 0x46ef37c9c270  ((I)La/cS;)
    // lift confidence: low
    public static cS f(int arg0) {
            long v6;
            long v10;
            long v14;
            long v16;
            long v19;

        v6 = new cS();
        if (v6 != 0) {
            if (((int)(NativeSupport.raw(56464, v19))) != 0) {
            } else {
                v14 = NativeSupport.newString(0);
                v19 = v14.intern();
                v16 = NewGlobalRef(v19);
                v10 = sub_46EF4360ED20(env, 56464, v16);
            }
            if (v6 != 0) {
                super.<init>(&CV.h);
        }
        }
            return v10 = sub_46EF4360ED20(env, 56464, v16);
    }

    // native EA: 0x46ef37c9c550  ((La/cS;)Z)
    // lift confidence: low
    public boolean v(cS arg0) {
        Object[] stack = new Object[256];
            long v15;
            long v28;
            long v34;
            long v35;

        if (self == 0) {
        }
        if (self.qH != arg0.qH) {
            return false;
        }
        if (self == 0) {
        }
        if (self.qH == 0) {
            // goto LABEL_52;
        }
        v35 = self.qH.ordinal();
        if (GV.a == 0) {
            // goto LABEL_52;
        }
        if ((((int)v35) >= GV.a.length) || (((int)v35) < 0)) {
            // goto LABEL_53;
        }
        v15 = GetPrimitiveArrayCritical(GV.a, 0);
        v34 = *(v15 + (4 * ((int)v35)));
        ReleasePrimitiveArrayCritical(GV.a, v15, 2);
        if (((int)(v34 - 1)) < 4) {
            return false;
        }
        if (((int)(v34 - 6)) < 2) {
            v34 = self.VH;
            v35 = arg0.VH;
            return false;
        }
        if (((int)v34) == 5) {
            if (self == 0) {
            }
            if (self.e9 != 0) {
                v34 = self.e9.equals(arg0.e9);
                return false;
            }
            // goto LABEL_52;
        }
        v28 = new MatchException();
        if (v28 == 0) {
            return false;
        }
        if (v28 == 0) {
            // label LABEL_52:
            // label LABEL_53:
            return false;
        }
        super.<init>(0, stack[1]);
        Throw(v28);
    }

    // native EA: 0x46ef37c9cd80  ((La/AY;)Z)
    // lift confidence: low
    public boolean T(AY arg0) {
        Object[] stack = new Object[256];
            long v13;
            long v21;
            long v25;
            long v26;

        if (self == 0) {
        }
        if (self.qH == 0) {
            // goto LABEL_44;
        }
        v26 = self.qH.ordinal();
        if (GV.a == 0) {
            // label LABEL_44:
            // label LABEL_45:
            return false;
        }
        if ((((int)v26) >= GV.a.length) || (((int)v26) < 0)) {
            // goto LABEL_45;
        }
        v13 = GetPrimitiveArrayCritical(GV.a, 0);
        v25 = *(v13 + (4 * ((int)v26)));
        ReleasePrimitiveArrayCritical(GV.a, v13, 2);
        switch ((int)v25) {
            case 1:
                // goto LABEL_41;
                break;
            case 2:
                // goto LABEL_41;
                break;
            case 3:
                // goto LABEL_41;
                break;
            case 4:
                // goto LABEL_41;
                break;
            case 5:
                // goto LABEL_41;
                break;
            case 6:
                // goto LABEL_41;
                break;
            case 7:
                // label LABEL_41:
                if (self == 0) {
                    // goto LABEL_44;
                }
                v25 = self.s(arg0);
                break;
            default:
                v21 = new MatchException();
                if (v21 != 0) {
                    if (v21 == 0) {
                        // goto LABEL_44;
                    }
                    super.<init>(0, stack[1]);
                    Throw(v21);
                }
                break;
        }
    }

    // native EA: 0x46ef37c9d440  ((La/AY;)Z)
    // lift confidence: low
    public boolean z(AY arg0) {
            long v9;
            long v17;
            long v21;
            long v26;
            long v27;
            long v31;
            byte v33;
            long v50;
            long v54;
            long v59;
            long v64;
            long v65;
            long v69;
            byte v71;
            long v82;
            long v87;
            long v88;
            long v92;
            long v99;
            long v104;
            long v105;
            long v109;
            long v115;
            long v120;
            long v125;
            long v126;
            long v130;
            long v140;
            long v145;
            long v146;
            long v150;
            long v154;
            long v158;
            long v163;
            long v164;
            long v168;
            long v177;
            long v182;
            long v183;
            long v187;
            long v199;
            long v201;
            long v208;
            long v215;
            long v216;
            long v224;
            long v225;
            long v231;
            long v233;
            long v235;
            long v237;
            long v244;
            long v251;
            long v252;
            long v260;
            long v261;
            long v267;
            long v269;
            long v271;
            long v278;
            long v286;
            long v295;
            long v297;
            long v303;
            long v308;
            long v314;
            long v322;
            long v325;
            long v334;
            long v336;
            long v342;
            long v346;
            long v348;
            long v351;
            long v356;
            long v362;
            long v369;
            long v372;
            long v374;
            long v380;
            long v382;
            long v384;
            long v390;
            long v395;
            long v398;
            long v406;
            long v408;
            long v414;
            long v418;
            long v424;
            long v435;
            long v439;
            long v441;
            long v442;
            long v444;
            long v446;
            long v448;
            long v456;
            long v461;
            long v464;
            long v467;
            long v473;
            long v477;
            long v479;
            long v486;
            long v492;
            long v501;
            long v503;
            long v509;
            long v512;
            long v514;
            long v521;
            long v529;
            long v542;
            long v544;
            long v550;
            long v560;
            long v571;
            long v572;
            long v573;
            int v574;
            long v576;

        v9 = cS.a ^ 0x719B2D0977A4;
        if (self == 0) {
        }
        if (self.qH == 0) {
            // goto LABEL_172;
        }
        v573 = self.qH.ordinal();
        if (GV.a == 0) {
            // label LABEL_172:
            // label LABEL_173:
            // label LABEL_174:
            return false;
        }
        if ((((int)v573) >= GV.a.length) || (((int)v573) < 0)) {
            // goto LABEL_173;
        }
        v17 = GetPrimitiveArrayCritical(GV.a, 0);
        v572 = *(v17 + (4 * ((int)v573)));
        ReleasePrimitiveArrayCritical(GV.a, v17, 2);
        switch ((int)v572) {
            case 1:
                if ((AQ.class != 0) && (arg0 != 0)) {
                    if ((arg0 instanceof AQ) != 0) {
                        if ((arg0 instanceof AQ) == 0) {
                            // goto LABEL_249;
                        }
                        v574 = v9;
                        if (((int)(NativeSupport.raw(56465, v571))) == 0) {
                            v235 = Object.lookup();
                            return false;
                            v237 = new Class[3];
                            v237[0] = MethodHandles.Lookup.class;
                            v237[1] = String.class;
                            v237[2] = MethodType.class;
                            v244 = MethodType.methodType();
                            return false;
                            v235.findStatic();
                            v251 = new Class[3];
                            v252 = env;
                            NativeSupport.raw(a1, v251, 0, Object.class);
                            v251[1] = Long.TYPE;
                            v251[2] = Long.TYPE;
                            v260 = MethodType.methodType();
                            v261 = new Object[3];
                            v261[0] = v235;
                            v261[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                            v261[2] = v260;
                            v571 = InternalUtil.invokeMethodHandle();
                            v571 = InternalUtil.spreadOf();
                            v267 = NewGlobalRef(v571);
                            v571 = sub_46EF4360ED20(a1, 56465, v267);
                        }
                        v21 = new Object[3];
                        v21[0] = arg0;
                        v26 = Long.valueOf();
                        v21[1] = v26;
                        v27 = Long.valueOf();
                        v21[2] = v27;
                        v31 = InternalUtil.invokeSpread();
                        v33 = v31 instanceof Boolean;
                        if (v33 == 0) {
                            // goto LABEL_250;
                        }
                        if (v31 == 0) {
                            // goto LABEL_172;
                        }
                        v572 = (int)(v31.booleanValue());
                        // goto LABEL_170;
                    }
                }
                break;
            case 2:
                if ((AO.class != 0) && (arg0 != 0)) {
                    if ((arg0 instanceof AO) != 0) {
                        if ((arg0 instanceof AO) == 0) {
                            // goto LABEL_249;
                        }
                        v574 = v9;
                        if (((int)(NativeSupport.raw(56466, v571))) == 0) {
                            v269 = Object.lookup();
                            return false;
                            v271 = new Class[3];
                            v271[0] = MethodHandles.Lookup.class;
                            v271[1] = String.class;
                            v271[2] = MethodType.class;
                            v278 = MethodType.methodType();
                            return false;
                            v269.findStatic();
                            v286 = new Class[3];
                            v286[0] = Object.class;
                            v286[1] = Long.TYPE;
                            v286[2] = Long.TYPE;
                            v295 = MethodType.methodType();
                            v297 = new Object[3];
                            v297[0] = v269;
                            v297[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                            v297[2] = v295;
                            v571 = InternalUtil.invokeMethodHandle();
                            v571 = InternalUtil.spreadOf();
                            v303 = NewGlobalRef(v571);
                            v571 = sub_46EF4360ED20(a1, 56466, v303);
                        }
                        v120 = new Object[3];
                        v120[0] = arg0;
                        v125 = Long.valueOf();
                        v120[1] = v125;
                        v126 = Long.valueOf();
                        v120[2] = v126;
                        v130 = InternalUtil.invokeSpread();
                        v572 = (int)(v130.booleanValue());
                        // label LABEL_170:
                        if (self == 0) {
                            // goto LABEL_172;
                        }
                        v573 = (int)(self.C());
                    }
                }
                break;
            case 3:
                if ((bN.class != 0) && (arg0 != 0)) {
                    if ((arg0 instanceof bN) != 0) {
                        if ((arg0 instanceof bN) == 0) {
                            // goto LABEL_251;
                        }
                        v574 = v9;
                        if (((int)(NativeSupport.raw(56470, v571))) == 0) {
                            v199 = Object.lookup();
                            return false;
                            v201 = new Class[3];
                            v201[0] = MethodHandles.Lookup.class;
                            v201[1] = String.class;
                            v201[2] = MethodType.class;
                            v208 = MethodType.methodType();
                            return false;
                            v199.findStatic();
                            v215 = new Class[3];
                            v216 = env;
                            NativeSupport.raw(a1, v215, 0, Object.class);
                            v215[1] = Long.TYPE;
                            v215[2] = Long.TYPE;
                            v224 = MethodType.methodType();
                            v225 = new Object[3];
                            v225[0] = v199;
                            v225[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                            v225[2] = v224;
                            v571 = InternalUtil.invokeMethodHandle();
                            v571 = InternalUtil.spreadOf();
                            v231 = NewGlobalRef(v571);
                            v571 = sub_46EF4360ED20(a1, 56470, v231);
                        }
                        v59 = new Object[3];
                        v59[0] = arg0;
                        v64 = Long.valueOf();
                        v59[1] = v64;
                        v65 = Long.valueOf();
                        v59[2] = v65;
                        v69 = InternalUtil.invokeSpread();
                        v71 = v69 instanceof Double;
                        if (v71 == 0) {
                            // goto LABEL_252;
                        }
                        if (v69 == 0) {
                            // goto LABEL_498;
                        }
                        v572 = v69.doubleValue();
                        // goto LABEL_102;
                    }
                }
                break;
            case 4:
                if ((bJ.class != 0) && (arg0 != 0)) {
                    if ((arg0 instanceof bJ) != 0) {
                        if ((arg0 instanceof bJ) == 0) {
                            // label LABEL_251:
                            // label LABEL_252:
                            // goto LABEL_253;
                        }
                        v574 = v9;
                        if (((int)(NativeSupport.raw(56471, v571))) == 0) {
                            v233 = Object.lookup();
                            return false;
                            v308 = new Class[3];
                            v308[0] = MethodHandles.Lookup.class;
                            v308[1] = String.class;
                            v308[2] = MethodType.class;
                            v314 = MethodType.methodType();
                            return false;
                            v233.findStatic();
                            v322 = new Class[3];
                            v325 = env;
                            NativeSupport.raw(a1, v322, 0, Object.class);
                            v322[1] = Long.TYPE;
                            v322[2] = Long.TYPE;
                            v334 = MethodType.methodType();
                            v336 = new Object[3];
                            v336[0] = v233;
                            v336[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                            v336[2] = v334;
                            v571 = InternalUtil.invokeMethodHandle();
                            v571 = InternalUtil.spreadOf();
                            v342 = NewGlobalRef(v571);
                            v571 = sub_46EF4360ED20(a1, 56471, v342);
                        }
                        v82 = new Object[3];
                        v82[0] = arg0;
                        v87 = Long.valueOf();
                        v82[1] = v87;
                        v88 = Long.valueOf();
                        v82[2] = v88;
                        v92 = InternalUtil.invokeSpread();
                        v572 = v92.doubleValue();
                        v572 = Double.compare(v572);
                        v574 = v9;
                        if (((int)(NativeSupport.raw(56472, v571))) == 0) {
                            v477 = Object.lookup();
                            return false;
                            v479 = new Class[3];
                            v479[0] = MethodHandles.Lookup.class;
                            v479[1] = String.class;
                            v479[2] = MethodType.class;
                            v486 = MethodType.methodType();
                            return false;
                            v477.findStatic();
                            v492 = new Class[3];
                            v492[0] = Object.class;
                            v492[1] = Long.TYPE;
                            v492[2] = Long.TYPE;
                            v501 = MethodType.methodType();
                            v503 = new Object[3];
                            v503[0] = v477;
                            v503[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                            v503[2] = v501;
                            v571 = InternalUtil.invokeMethodHandle();
                            v571 = InternalUtil.spreadOf();
                            v509 = NewGlobalRef(v571);
                            v571 = sub_46EF4360ED20(a1, 56472, v509);
                        }
                        v99 = new Object[3];
                        v99[0] = arg0;
                        v104 = Long.valueOf();
                        v99[1] = v104;
                        v105 = Long.valueOf();
                        v99[2] = v105;
                        v109 = InternalUtil.invokeSpread();
                        v572 = v109.doubleValue();
                        // label LABEL_102:
                        v572 = Double.compare(v572);
                    }
                }
                break;
            case 5:
                if ((bu.class != 0) && (arg0 != 0)) {
                    if ((arg0 instanceof bu) != 0) {
                        if ((arg0 instanceof bu) == 0) {
                            // goto LABEL_173;
                        }
                        if (self.e9 == 0) {
                            // goto LABEL_173;
                        }
                        v572 = (int)(self.e9.isEmpty());
                        if (self == 0) {
                        }
                        if (self.e9 == 0) {
                            // goto LABEL_445;
                        }
                        v572 = self.e9.stream();
                        if (((int)(NativeSupport.raw(56469, v571))) == 0) {
                            v418 = Object.lookup();
                            v424 = new Class[1];
                            v424[0] = Object.class;
                            v576 = MethodType.methodType();
                            v435 = new Class[2];
                            v435[0] = bu.class;
                            v439 = env;
                            NativeSupport.raw(a1, v435, 1);
                            v560 = (int)(((int)(v435 >>> 32)) >>> 32);
                            v441 = MethodType.methodType();
                            v560 = 6;
                            v442 = MethodHandleNatives.linkMethodHandleConstant();
                            v444 = new Class[1];
                            v444[0] = Integer.class;
                            v446 = MethodType.methodType();
                            return false;
                            v448 = new Class[6];
                            v448[0] = MethodHandles.Lookup.class;
                            v448[1] = String.class;
                            v448[2] = MethodType.class;
                            v448[3] = MethodType.class;
                            v448[4] = MethodHandle.class;
                            v448[5] = MethodType.class;
                            v456 = MethodType.methodType();
                            return false;
                            v418.findStatic();
                            return false;
                            v461 = new Class[1];
                            v461[0] = bu.class;
                            v464 = MethodType.methodType();
                            v467 = new Object[6];
                            v467[0] = v418;
                            v467[1] = "test";
                            v467[2] = v464;
                            v467[3] = v576;
                            v467[4] = v442;
                            v467[5] = v446;
                            v571 = InternalUtil.invokeMethodHandle();
                            v571 = InternalUtil.spreadOf();
                            v473 = NewGlobalRef(v571);
                            v571 = sub_46EF4360ED20(a1, 56469, v473);
                        }
                        v50 = new Object[1];
                        v50[0] = arg0;
                        v54 = InternalUtil.invokeSpread();
                        if (v572 != 0) {
                            // goto LABEL_75;
                        }
                        // label LABEL_498:
                        // label LABEL_253:
                        // goto LABEL_174;
                    }
                }
                break;
            case 6:
                if ((bZ.class != 0) && (arg0 != 0)) {
                    if ((arg0 instanceof bZ) != 0) {
                        if ((arg0 instanceof bZ) == 0) {
                            // label LABEL_249:
                            // label LABEL_250:
                            // goto LABEL_173;
                        }
                        v572 = self.VH;
                        if (self == 0) {
                        }
                        v572 = self.VH;
                        v574 = 0xFE006009C460B929;
                        *((v574) + 1) = v9;
                        if (((int)(NativeSupport.raw(56467, v571))) == 0) {
                            v346 = Object.lookup();
                            return false;
                            v348 = new Class[3];
                            v351 = env;
                            NativeSupport.raw(a1, v348, 0, MethodHandles.Lookup.class);
                            v348[1] = String.class;
                            v348[2] = MethodType.class;
                            v356 = MethodType.methodType();
                            v576 = v346.findStatic();
                            return false;
                            v362 = new Class[3];
                            v362[0] = Object.class;
                            v369 = GetStaticObjectField(Long.class);
                            v362[1] = v369;
                            v362[2] = Long.TYPE;
                            v372 = MethodType.methodType();
                            v374 = new Object[3];
                            v374[0] = v346;
                            v374[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                            v374[2] = v372;
                            v571 = InternalUtil.invokeMethodHandle();
                            v571 = InternalUtil.spreadOf();
                            v380 = NewGlobalRef(v571);
                            v571 = sub_46EF4360ED20(a1, 56467, v380);
                        }
                        v140 = new Object[3];
                        v140[0] = arg0;
                        v145 = Long.valueOf();
                        v140[1] = v145;
                        v146 = Long.valueOf();
                        v140[2] = v146;
                        v150 = InternalUtil.invokeSpread();
                        if (v150 != 0) {
                            v573 = v150.size();
                            if (self == 0) {
                            }
                            v573 = self.VH;
                            v574 = 0xFE0F1DCF837E31B2;
                            *((v574) + 1) = v9;
                            if (((int)(NativeSupport.raw(56468, v571))) == 0) {
                                v512 = Object.lookup();
                                return false;
                                v514 = new Class[3];
                                v514[0] = MethodHandles.Lookup.class;
                                v514[1] = String.class;
                                v514[2] = MethodType.class;
                                v521 = MethodType.methodType();
                                return false;
                                v512.findStatic();
                                v529 = new Class[4];
                                v529[0] = Object.class;
                                v529[1] = Integer.TYPE;
                                v529[2] = Long.TYPE;
                                v529[3] = Long.TYPE;
                                v542 = MethodType.methodType();
                                v544 = new Object[3];
                                v544[0] = v512;
                                v544[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                                v544[2] = v542;
                                v571 = InternalUtil.invokeMethodHandle();
                                v571 = InternalUtil.spreadOf();
                                v550 = NewGlobalRef(v571);
                                v571 = sub_46EF4360ED20(a1, 56468, v550);
                            }
                            v154 = new Object[4];
                            v154[0] = arg0;
                            v158 = Integer.valueOf();
                            v154[1] = v158;
                            v163 = Long.valueOf();
                            v154[2] = v163;
                            v164 = Long.valueOf();
                            v154[3] = v164;
                            v168 = InternalUtil.invokeSpread();
                            v572 = (int)(v168.booleanValue());
                        } else {
                            // label LABEL_445:
                            // goto LABEL_174;
                        }
                    }
                }
                break;
            case 7:
                if ((arg0 instanceof b0) == 0) {
                    return false;
                }
                if ((arg0 instanceof b0) != 0) {
                    if (self == 0) {
                    }
                    v572 = self.VH;
                    if (self == 0) {
                    }
                    v572 = self.VH;
                    v574 = v9;
                    if (((int)(NativeSupport.raw(56473, v571))) == 0) {
                        v382 = Object.lookup();
                        return false;
                        v384 = new Class[3];
                        v384[0] = MethodHandles.Lookup.class;
                        v384[1] = String.class;
                        v384[2] = MethodType.class;
                        v390 = MethodType.methodType();
                        return false;
                        v382.findStatic();
                        return false;
                        v395 = new Class[3];
                        v398 = env;
                        NativeSupport.raw(a1, v395, 0, Object.class);
                        v395[1] = Long.TYPE;
                        v395[2] = Long.TYPE;
                        v406 = MethodType.methodType();
                        v408 = new Object[3];
                        v408[0] = v382;
                        v408[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                        v408[2] = v406;
                        v571 = InternalUtil.invokeMethodHandle();
                        v571 = InternalUtil.spreadOf();
                        v414 = NewGlobalRef(v571);
                        v571 = sub_46EF4360ED20(a1, 56473, v414);
                    }
                    v177 = new Object[3];
                    v177[0] = arg0;
                    v182 = Long.valueOf();
                    v177[1] = v182;
                    v183 = Long.valueOf();
                    v177[2] = v183;
                    v187 = InternalUtil.invokeSpread();
                    if (self == 0) {
                    }
                    v573 = self.VH;
                    v573 = Integer.valueOf(v573);
                    if (v187 != 0) {
                        // label LABEL_75:
                        v572 = v187.contains(v573);
                        return false;
                    }
        }
                // goto LABEL_174;
                break;
            default:
                v115 = new MatchException();
                if (v115 != 0) {
                    if (v115 == 0) {
                        // goto LABEL_172;
                    }
                    super.<init>(&0);
                    Throw(v115);
                }
                break;
        }
    }

    // native EA: 0x46ef37ca41c0  (()La/C0E;)
    // lift confidence: low
    public C0E F() {
            long v6;
            long v9;
            long v13;
            long v22;
            long v25;
            long v31;
            long v38;
            long v40;
            long v42;
            long v44;
            long v47;
            long v54;
            long v56;
            long v57;
            long v59;
            long v62;
            long v64;
            long v66;
            long v68;
            long v70;
            long v73;
            long v74;
            long v75;
            long v76;
            long v77;
            long v78;
            Object[] v94 = new Object[2];

        v6 = new C0E();
        if (v6 == 0) {
            return null;
        }
        if (v6 == 0) {
            // goto LABEL_109;
        }
        super.<init>();
        if (((int)(NativeSupport.raw(56474, v78))) != 0) {
        } else {
            __rdtsc();
            v38 = NativeSupport.newString(&0x65007000790074);
            v78 = v38.intern();
            v40 = NewGlobalRef(v78);
            v9 = sub_46EF4360ED20(env, 56474, v40);
        }
        if (self.qH == 0) {
            // goto LABEL_109;
        }
        if (v6 == 0) {
            // goto LABEL_109;
        }
        v6.R(v9);
        if (((int)(NativeSupport.raw(56475, v77))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v42 = NativeSupport.newString(&0x67007200610074);
            v77 = v42.intern();
            v44 = NewGlobalRef(v77);
            v13 = sub_46EF4360ED20(env, 56475, v44);
        }
        if (v6 == 0) {
            // goto LABEL_109;
        }
        v6.n(v13);
        if (self == 0) {
        }
        if (self.e9 == 0) {
            // goto LABEL_109;
        }
        v70 = (int)(self.e9.isEmpty());
        if (((int)v70) == 0) {
            if (((int)(NativeSupport.raw(56476, v76))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                v57 = NativeSupport.newString(&0x67007200610074);
                v76 = v57.intern();
                v59 = NewGlobalRef(v76);
                v47 = sub_46EF4360ED20(env, 56476, v59);
            }
            if (self == 0) {
            }
            if (v6 == 0) {
                // goto LABEL_109;
            }
            v6.w(v47);
        }
        if (((int)(NativeSupport.raw(56477, v75))) != 0) {
        } else {
            __rdtsc();
            v54 = NativeSupport.newString(&6553705);
            v75 = v54.intern();
            v56 = NewGlobalRef(v75);
            v22 = sub_46EF4360ED20(env, 56477, v56);
        }
        if (v6 == 0) {
            // goto LABEL_109;
        }
        v6.R(v22);
        if (((int)(NativeSupport.raw(56478, v74))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v62 = NativeSupport.newString(&0x75006C00610076);
            v74 = v62.intern();
            v64 = NewGlobalRef(v74);
            v25 = sub_46EF4360ED20(env, 56478, v64);
        }
        if (v6 != 0) {
            v6.n(v25);
            if (((int)(NativeSupport.raw(56479, v73))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v66 = NativeSupport.newString(stack);
                v73 = v66.intern();
                v68 = NewGlobalRef(v73);
                v31 = sub_46EF4360ED20(env, 56479, v68);
            }
            if (v6 != 0) {
                v6.n(v31);
                return null;
            }
            // goto LABEL_109;
            return null;
        }
        // label LABEL_109:
    }

    // native EA: 0x46ef37ca5710  ((La/C0E;)La/cS;)
    // lift confidence: low
    public static cS W(C0E arg0) {
            long v5;
            long v12;
            long v14;
            long v18;
            long v20;
            long v21;
            long v23;
            long v24;
            long v26;
            long v29;
            long v37;
            long v40;
            long v41;
            long v43;
            long v44;
            long v46;
            long v56;
            long v58;
            long v63;
            long v65;
            long v70;
            long v72;
            long v73;
            long v75;
            long v76;
            long v78;
            long v82;
            long v84;
            long v85;
            long v87;
            long v88;
            long v90;
            long v91;
            long v93;
            long v97;
            long v99;
            long v100;
            long v102;
            long v107;
            int v119;
            long v121;
            long v124;
            long v127;
            long v135;
            long v139;
            long v142;
            long v148;
            long v151;
            long v153;
            long v155;
            long v156;
            long v158;
            long v161;
            long v171;
            long v172;
            long v173;
            long v174;
            long v175;
            long v176;
            long v177;
            long v178;
            long v179;
            long v180;
            long v181;
            long v182;
            long v183;
            long v184;
            long v185;
            long v186;
            long v187;
            long v188;
            Object[] v223 = new Object[2];
            Object[] v226 = new Object[2];

        if (((int)(NativeSupport.raw(56480, v186))) != 0) {
        } else {
            __rdtsc();
            v18 = NativeSupport.newString(&0x65007000790074);
            v186 = v18.intern();
            v20 = NewGlobalRef(v186);
            v5 = sub_46EF4360ED20(env, 56480, v20);
        }
        if (arg0 == 0) {
            // goto LABEL_131;
        }
        v161 = arg0.k(v5);
        if (v161 == 0) {
            // goto LABEL_131;
        }
        v161 = v161.s();
        v161 = CV.valueOf(v161);
        if (((int)(NativeSupport.raw(56481, v185))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v21 = NativeSupport.newString(&0x67007200610074);
            v185 = v21.intern();
            v23 = NewGlobalRef(v185);
            v12 = sub_46EF4360ED20(env, 56481, v23);
        }
        if (arg0 == 0) {
            // goto LABEL_131;
        }
        v161 = arg0.M(v12);
        if (((int)v161) != 0) {
            if (((int)(NativeSupport.raw(56482, v184))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                v41 = NativeSupport.newString(&0x67007200610074);
                v184 = v41.intern();
                v43 = NewGlobalRef(v184);
                v14 = sub_46EF4360ED20(env, 56482, v43);
            }
            if (arg0 == 0) {
                // goto LABEL_131;
            }
            v161 = arg0.k(v14);
            if (v161 == 0) {
                // goto LABEL_131;
            }
            v161 = v161.Q();
        }
        if (((int)(NativeSupport.raw(56484, v183))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v44 = NativeSupport.newString(&0x67007200610074);
            v183 = v44.intern();
            v46 = NewGlobalRef(v183);
            v24 = sub_46EF4360ED20(env, 56484, v46);
        }
        if (arg0 == 0) {
            // goto LABEL_131;
        }
        v161 = arg0.M(v24);
        if (((int)v161) == 0) {
            // goto LABEL_94;
        }
        if (((int)(NativeSupport.raw(56485, v182))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v56 = NativeSupport.newString(&0x67007200610074);
            v182 = v56.intern();
            v58 = NewGlobalRef(v182);
            v26 = sub_46EF4360ED20(env, 56485, v58);
        }
        if (arg0 == 0) {
            // goto LABEL_131;
        }
        v161 = arg0.k(v26);
        if (v161 == 0) {
            // goto LABEL_131;
        }
        v161 = (int)(v161.G());
        if (((int)v161) != 0) {
            if (((int)(NativeSupport.raw(56486, v181))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                v73 = NativeSupport.newString(&0x67007200610074);
                v181 = v73.intern();
                v75 = NewGlobalRef(v181);
                v29 = sub_46EF4360ED20(env, 56486, v75);
            }
            if (arg0 == 0) {
                // goto LABEL_131;
            }
            v161 = arg0.R(v29);
            if (v161 == 0) {
                // goto LABEL_131;
            }
            v161 = v161.T();
            if (v161 == 0) {
                // goto LABEL_131;
            }
            v161 = v161.stream();
            if (((int)(NativeSupport.raw(56488, v171))) == 0) {
                v173 = Object.lookup();
                v107 = new Class[1];
                v107[0] = Object.class;
                v188 = MethodType.methodType();
                v119 = ((long)(new Class[0])) >> 32;
                v156 = (int)(v119 >>> 32);
                v121 = MethodType.methodType();
                v156 = 5;
                v187 = MethodHandleNatives.linkMethodHandleConstant();
                v124 = new Class[1];
                v124[0] = CJQ.class;
                v172 = MethodType.methodType();
                v127 = new Class[6];
                v127[0] = MethodHandles.Lookup.class;
                v127[1] = String.class;
                v127[2] = MethodType.class;
                v127[3] = MethodType.class;
                v127[4] = MethodHandle.class;
                v127[5] = MethodType.class;
                v135 = MethodType.methodType();
                v173 = v173.findStatic();
                return null;
                v158 = new Class[0];
                v139 = MethodType.methodType();
                v142 = new Object[6];
                v142[0] = v173;
                v142[1] = "apply";
                v142[2] = v139;
                v142[3] = v188;
                v142[4] = v187;
                v142[5] = v172;
                v171 = InternalUtil.invokeMethodHandle();
                v171 = InternalUtil.spreadOf();
                v148 = NewGlobalRef(v171);
                v171 = sub_46EF4360ED20(env, 56488, v148);
            }
            new Object[0];
            v37 = InternalUtil.invokeSpread();
            if (v161 == 0) {
                // goto LABEL_131;
            }
            v161 = v161.map(v37);
            if (v161 == 0) {
                // goto LABEL_131;
            }
            v40 = v161.toList();
        } else {
            // label LABEL_94:
            if ((v161 == CV.Q) && (v161 = -1, (-1) >= 0)) {
                v161 = Integer.valueOf(v161);
                v40 = List.of(v161);
            } else {
                v40 = List.of();
            }
        }
        if (((int)(NativeSupport.raw(56490, v180))) != 0) {
        } else {
            __rdtsc();
            v70 = NativeSupport.newString(&6553705);
            v180 = v70.intern();
            v72 = NewGlobalRef(v180);
            v63 = sub_46EF4360ED20(env, 56490, v72);
        }
        if (arg0 == 0) {
            // goto LABEL_131;
        }
        v161 = arg0.M(v63);
        if (((int)v161) != 0) {
            if (((int)(NativeSupport.raw(56491, v179))) != 0) {
            } else {
                __rdtsc();
                v82 = NativeSupport.newString(&6553705);
                v179 = v82.intern();
                v84 = NewGlobalRef(v179);
                v65 = sub_46EF4360ED20(env, 56491, v84);
            }
            v161 = arg0.k(v65);
            if (v161 == 0) {
                // goto LABEL_250;
            }
            v161 = v161.s();
            // goto LABEL_144;
            // label LABEL_131:
            // goto LABEL_132;
        }
        if (((int)(NativeSupport.raw(56492, v178))) != 0) {
        } else {
            v85 = NativeSupport.newString(0);
            v178 = v85.intern();
            v87 = NewGlobalRef(v178);
            v178 = sub_46EF4360ED20(env, 56492, v87);
        }
        // label LABEL_144:
        if (((int)(NativeSupport.raw(56493, v177))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            v88 = NativeSupport.newString(&0x75006C00610076);
            v177 = v88.intern();
            v90 = NewGlobalRef(v177);
            v76 = sub_46EF4360ED20(env, 56493, v90);
        }
        if (arg0 == 0) {
            // goto LABEL_250;
        }
        v161 = arg0.M(v76);
        if (((int)v161) != 0) {
            if (((int)(NativeSupport.raw(56495, v176))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                v97 = NativeSupport.newString(&0x75006C00610076);
                v176 = v97.intern();
                v99 = NewGlobalRef(v176);
                v78 = sub_46EF4360ED20(env, 56495, v99);
            }
            if (arg0 == 0) {
                // goto LABEL_250;
            }
            v161 = arg0.k(v78);
            if (v161 == 0) {
                // goto LABEL_250;
            }
            v161 = v161.b();
        }
        if (((int)(NativeSupport.raw(56496, v175))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v100 = NativeSupport.newString(stack);
            v175 = v100.intern();
            v102 = NewGlobalRef(v175);
            v91 = sub_46EF4360ED20(env, 56496, v102);
        }
        if (arg0 == 0) {
            // goto LABEL_250;
        }
        v161 = arg0.M(v91);
        if (((int)v161) == 0) {
            // goto LABEL_245;
        }
        if (((int)(NativeSupport.raw(56498, v174))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v153 = NativeSupport.newString(stack);
            v174 = v153.intern();
            v155 = NewGlobalRef(v174);
            v93 = sub_46EF4360ED20(env, 56498, v155);
        }
        if (arg0 == 0) {
            // goto LABEL_250;
        }
        v161 = arg0.k(v93);
        if (v161 == 0) {
            // goto LABEL_250;
        }
        v161 = v161.b();
        // label LABEL_245:
        v151 = new cS();
        if (v151 != 0) {
            if (v151 != 0) {
                super.<init>(v161);
                return null;
            }
            // label LABEL_250:
            // label LABEL_132:
        }
    }

    // native EA: 0x46ef37ca8440  ((La/AY;)Z)
    // lift confidence: medium
    private boolean o(AY arg0) {
            long v9;
            long v17;
            long v22;
            long v23;
            long v27;
            long v33;
            long v35;
            long v42;
            long v47;
            long v57;
            long v59;
            long v65;
            long v68;

        v9 = cS.a ^ 0x1578A589CF5F;
        if ((arg0 instanceof AQ) == 0) {
            return false;
        }
        if ((arg0 instanceof AQ) == 0) {
            // goto LABEL_27;
        }
        if (((int)(NativeSupport.raw(56499, v68))) == 0) {
            v33 = Object.lookup();
            return false;
            v35 = new Class[3];
            v35[0] = MethodHandles.Lookup.class;
            v35[1] = String.class;
            v35[2] = MethodType.class;
            v42 = MethodType.methodType();
            return false;
            v33.findStatic();
            return false;
            v47 = new Class[4];
            v47[0] = Object.class;
            v47[1] = Object.class;
            v47[2] = Long.TYPE;
            v47[3] = Long.TYPE;
            v57 = MethodType.methodType();
            v59 = new Object[3];
            v59[0] = v33;
            v59[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
            v59[2] = v57;
            v68 = InternalUtil.invokeMethodHandle();
            v68 = InternalUtil.spreadOf();
            v65 = NewGlobalRef(v68);
            v68 = sub_46EF4360ED20(env, 56499, v65);
        }
        v17 = new Object[4];
        v17[0] = arg0;
        v17[1] = Boolean.valueOf((int)(self.C()));
        v22 = Long.valueOf();
        v17[2] = v22;
        v23 = Long.valueOf();
        v17[3] = v23;
        v27 = InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef37ca8f60  ((La/AY;)Z)
    // lift confidence: medium
    private boolean c(AY arg0) {
            byte v11;
            long v15;
            long v20;
            long v25;
            long v26;
            long v35;
            long v37;
            long v43;
            long v48;
            long v51;
            long v63;
            long v65;
            long v71;
            long v75;

        if ((arg0 instanceof AO) == 0) {
            return false;
        }
        v11 = arg0 instanceof AO;
        if (v11 == 0) {
            // goto LABEL_27;
        }
        self.C();
        if (((int)(NativeSupport.raw(56501, v75))) == 0) {
            v35 = Object.lookup();
            return false;
            v37 = new Class[3];
            v37[0] = MethodHandles.Lookup.class;
            v37[1] = String.class;
            v37[2] = MethodType.class;
            v43 = MethodType.methodType();
            return false;
            v35.findStatic();
            return false;
            v48 = new Class[4];
            v51 = env;
            NativeSupport.raw(a1, v48, 0, Object.class);
            v48[1] = Boolean.TYPE;
            v48[2] = Long.TYPE;
            v48[3] = Long.TYPE;
            v63 = MethodType.methodType();
            v65 = new Object[3];
            v65[0] = v35;
            v65[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
            v65[2] = v63;
            v75 = InternalUtil.invokeMethodHandle();
            v75 = InternalUtil.spreadOf();
            v71 = NewGlobalRef(v75);
            v75 = sub_46EF4360ED20(a1, 56501, v71);
        }
        v15 = new Object[4];
        v15[0] = arg0;
        v20 = Boolean.valueOf();
        v15[1] = v20;
        v25 = Long.valueOf();
        v15[2] = v25;
        v26 = Long.valueOf();
        v15[3] = v26;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef37ca9ad0  ((La/AY;)Z)
    // lift confidence: medium
    private boolean f(AY arg0) {
            long v17;
            long v22;
            long v23;
            long v27;
            int v29;
            long v33;
            long v38;
            long v43;
            long v44;
            long v55;
            long v57;
            long v60;
            long v65;
            long v71;
            long v74;
            long v82;
            long v84;
            long v90;
            long v93;
            long v95;
            long v101;
            long v109;
            long v120;
            long v123;
            long v125;
            long v131;
            long v137;

        if ((arg0 instanceof bZ) == 0) {
            return false;
        }
        if ((arg0 instanceof bZ) == 0) {
            // goto LABEL_48;
        }
        if (self == 0) {
        }
        if (self.VH < 0) {
            return false;
        }
        if (self == 0) {
        }
        if (((int)(NativeSupport.raw(56503, v137))) == 0) {
            v55 = Object.lookup();
            return false;
            v57 = new Class[3];
            v60 = env;
            NativeSupport.raw(a1, v57, 0, MethodHandles.Lookup.class);
            v57[1] = String.class;
            v57[2] = MethodType.class;
            v65 = MethodType.methodType();
            v55.findStatic();
            return false;
            v71 = new Class[3];
            v74 = env;
            NativeSupport.raw(a1, v71, 0, Object.class);
            v71[1] = Long.TYPE;
            v71[2] = Long.TYPE;
            v82 = MethodType.methodType();
            v84 = new Object[3];
            v84[0] = v55;
            v84[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
            v84[2] = v82;
            v137 = InternalUtil.invokeMethodHandle();
            v137 = InternalUtil.spreadOf();
            v90 = NewGlobalRef(v137);
            v137 = sub_46EF4360ED20(a1, 56503, v90);
        }
        v17 = new Object[3];
        v17[0] = arg0;
        v22 = Long.valueOf();
        v17[1] = v22;
        v23 = Long.valueOf();
        v17[2] = v23;
        v27 = InternalUtil.invokeSpread();
        if (v27 == 0) {
            // label LABEL_48:
            return false;
        }
        v29 = v27.size();
        if (((int)(NativeSupport.raw(56505, v137))) == 0) {
            v93 = Object.lookup();
            return false;
            v95 = new Class[3];
            v95[0] = MethodHandles.Lookup.class;
            v95[1] = String.class;
            v95[2] = MethodType.class;
            v101 = MethodType.methodType();
            return false;
            v93.findStatic();
            v109 = new Class[4];
            v109[0] = Object.class;
            v109[1] = Integer.TYPE;
            v120 = GetStaticObjectField(Long.class);
            v109[2] = v120;
            v109[3] = Long.TYPE;
            v123 = MethodType.methodType();
            v125 = new Object[3];
            v125[0] = v93;
            v125[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
            v125[2] = v123;
            v137 = InternalUtil.invokeMethodHandle();
            v137 = InternalUtil.spreadOf();
            v131 = NewGlobalRef(v137);
            v137 = sub_46EF4360ED20(a1, 56505, v131);
        }
        v33 = new Object[4];
        v33[0] = arg0;
        v38 = Integer.valueOf();
        v33[1] = v38;
        v43 = Long.valueOf();
        v33[2] = v43;
        v44 = Long.valueOf();
        v33[3] = v44;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef37cab170  ((La/AY;)Z)
    // lift confidence: low
    private boolean G(AY arg0) {
            long v14;
            long v19;
            byte v28;
            long v32;
            long v34;
            long v41;
            long v46;
            long v55;
            long v57;
            long v63;
            long v65;
            long v70;
            long v71;
            long v75;
            long v78;
            long v80;
            long v87;
            long v92;
            long v101;
            long v103;
            long v109;
            long v111;
            long v116;
            long v117;
            long v121;
            long v125;
            long v127;
            long v134;
            long v142;
            long v152;
            long v154;
            long v160;
            long v162;
            long v167;
            long v168;
            long v172;
            long v174;
            int v179;
            byte v199;
            long v202;
            long v204;
            long v211;
            long v215;
            long v224;
            long v226;
            long v232;
            long v234;
            long v239;
            long v240;
            long v244;
            long v248;
            long v250;
            long v257;
            long v261;
            long v270;
            long v272;
            long v278;
            long v280;
            long v285;
            long v286;
            long v290;
            int v291;
            byte v316;
            long v319;
            long v321;
            long v328;
            long v333;
            long v342;
            long v344;
            long v350;
            long v352;
            long v357;
            long v358;
            long v362;
            long v366;
            long v368;
            long v375;
            long v379;
            long v388;
            long v390;
            long v396;
            long v398;
            long v403;
            long v404;
            long v408;
            int v409;
            long v429;
            long v440;
            long v442;
            long v443;
            long v444;
            long v454;

        if (cS.class == 0) {
            // goto LABEL_4;
        }
        if (cS.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v454 = cS.a ^ 0x37774A4F4F44;
        if (bu.class == 0) {
            // goto LABEL_4;
        }
        if ((arg0 instanceof bu) != 0) {
            if ((arg0 instanceof bu) == 0) {
                // label LABEL_407:
                // label LABEL_408:
                // label LABEL_409:
                // goto LABEL_4;
            }
            v14 = new ArrayList();
            if (v14 != 0) {
                if (v14 != 0) {
                    super.<init>();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v19 = new ArrayList();
                    if (v19 == 0) {
                        // goto LABEL_4;
                    }
                    super.<init>();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (self == 0) {
                        if (NullPointerException.class == 0) {
                            // goto LABEL_4;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                    }
                    if (cS.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.e9 == 0) {
                        // goto LABEL_4;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (List.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.iterator == 0) {
                        // goto LABEL_4;
                    }
                    if (self.e9 != 0) {
                        v442 = self.e9.iterator();
                        while (1) {
                            if (self.hasNext == 0) {
                                // goto LABEL_4;
                            }
                            if (v442 == 0) {
                                // goto LABEL_420;
                            }
                            v442 = (int)(v442.hasNext());
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (((int)v442) == 0) {
                                if (v19 == 0) {
                                    // goto LABEL_420;
                                }
                                v442 = v19.iterator();
                                while (1) {
                                    if (self.hasNext == 0) {
                                        break;
                                    }
                                    if (v442 == 0) {
                                        // goto LABEL_420;
                                    }
                                    v442 = (int)(v442.hasNext());
                                    if (NativeSupport.hasException()) {
                                        break;
                                    }
                                    if (((int)v442) == 0) {
                                        if (v14 == 0) {
                                            // goto LABEL_420;
                                        }
                                        v442 = v14.iterator();
                                        while (1) {
                                            if (self.hasNext == 0) {
                                                break;
                                            }
                                            if (v442 == 0) {
                                                // goto LABEL_420;
                                            }
                                            v442 = (int)(v442.hasNext());
                                            if (NativeSupport.hasException()) {
                                                break;
                                            }
                                            if (((int)v442) == 0) {
                                                if (List.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.isEmpty == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (v14 == 0) {
                                                    // goto LABEL_420;
                                                }
                                                v442 = (int)(v14.isEmpty());
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (((int)v442) != 0) {
                                                    if (v19 == 0) {
                                                        // goto LABEL_420;
                                                    }
                                                    v442 = (int)(v19.isEmpty());
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v429 = v442 == 0;
        }
                                                v442 = true;
                                                if (0 == 0) {
                                                    return false;
                                                }
                                                // goto LABEL_423;
                                            }
                                            if (self.next == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (v442 == 0) {
                                                // goto LABEL_420;
                                            }
                                            v442 = v442.next();
                                            v316 = v442 instanceof Integer;
                                            if (v316 == 0) {
                                                // goto LABEL_411;
                                            }
                                            if (v442 == 0) {
                                                // goto LABEL_420;
                                            }
                                            v442 = v442.intValue();
                                            if (((int)(NativeSupport.raw(56516, v440))) == 0) {
                                                if (Object.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (lookup == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v319 = Object.lookup();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_4;
                                                if (Class.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v321 = new Class[3];
                                                if (MethodHandles.Lookup.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v321[0] = MethodHandles.Lookup.class;
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v321[1] = String.class;
                                                if (MethodType.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v321[2] = MethodType.class;
                                                if (MethodType.methodType == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v328 = MethodType.methodType();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_4;
                                                if (MethodHandles.Lookup.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.findStatic == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v319.findStatic();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_4;
                                                if (Class.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v333 = new Class[3];
                                                if (Object.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v333[0] = Object.class;
                                                if (Long.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Long.TYPE == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v333[1] = Long.TYPE;
                                                v333[2] = Long.TYPE;
                                                if (MethodType.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v342 = MethodType.methodType();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (Object.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v344 = new Object[3];
                                                v344[0] = v319;
                                                v344[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                                                v344[2] = v342;
                                                if (InternalUtil.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v440 = InternalUtil.invokeMethodHandle();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (InternalUtil.spreadOf == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v440 = InternalUtil.spreadOf();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v350 = NewGlobalRef(v440);
                                                v440 = sub_46EF4360ED20(env, 56516, v350);
                                            }
                                            v352 = new Object[3];
                                            v352[0] = arg0;
                                            v357 = Long.valueOf();
                                            v352[1] = v357;
                                            v358 = Long.valueOf();
                                            v352[2] = v358;
                                            v362 = InternalUtil.invokeSpread();
                                            v443 = v442;
                                            if (v362 == 0) {
                                                // goto LABEL_420;
                                            }
                                            v442 = v362.get(v443);
                                            if ((v442 instanceof rR) == 0) {
                                                // goto LABEL_407;
                                            }
                                            if (((int)(NativeSupport.raw(56517, v440))) == 0) {
                                                if (Object.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (lookup == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v366 = Object.lookup();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_4;
                                                if (Class.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v368 = new Class[3];
                                                if (MethodHandles.Lookup.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v368[0] = MethodHandles.Lookup.class;
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v368[1] = String.class;
                                                if (MethodType.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v368[2] = MethodType.class;
                                                if (MethodType.methodType == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v375 = MethodType.methodType();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_4;
                                                if (MethodHandles.Lookup.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.findStatic == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v366.findStatic();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_4;
                                                if (Class.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v379 = new Class[3];
                                                if (Object.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v379[0] = Object.class;
                                                if (Long.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (Long.TYPE == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v379[1] = Long.TYPE;
                                                v379[2] = Long.TYPE;
                                                if (MethodType.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v388 = MethodType.methodType();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (Object.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v390 = new Object[3];
                                                v390[0] = v366;
                                                v390[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                                                v390[2] = v388;
                                                if (InternalUtil.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (InternalUtil.invokeMethodHandle == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v440 = InternalUtil.invokeMethodHandle();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (InternalUtil.spreadOf == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v440 = InternalUtil.spreadOf();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v396 = NewGlobalRef(v440);
                                                v440 = sub_46EF4360ED20(env, 56517, v396);
                                            }
                                            v398 = new Object[3];
                                            v398[0] = v442;
                                            v403 = Long.valueOf();
                                            v398[1] = v403;
                                            v404 = Long.valueOf();
                                            v398[2] = v404;
                                            v408 = InternalUtil.invokeSpread();
                                            if (0 >= 0xFF) {
                                            } else {
                                                v409 = 0 + 1;
                                            }
                                            continue;
                                            // goto LABEL_4;
                                        }
                                        // goto LABEL_4;
                                    }
                                    if (self.next == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (v442 == 0) {
                                        // goto LABEL_420;
                                    }
                                    v442 = v442.next();
                                    v199 = v442 instanceof Integer;
                                    if (v199 == 0) {
                                        // goto LABEL_411;
                                    }
                                    if (v442 == 0) {
                                        // goto LABEL_420;
                                    }
                                    v442 = v442.intValue();
                                    if (((int)(NativeSupport.raw(56513, v440))) == 0) {
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (lookup == 0) {
                                            // goto LABEL_4;
                                        }
                                        v202 = Object.lookup();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        // goto LABEL_4;
                                        if (Class.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v204 = new Class[3];
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v204[0] = MethodHandles.Lookup.class;
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v204[1] = String.class;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v204[2] = MethodType.class;
                                        if (MethodType.methodType == 0) {
                                            // goto LABEL_4;
                                        }
                                        v211 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        // goto LABEL_4;
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.findStatic == 0) {
                                            // goto LABEL_4;
                                        }
                                        v202.findStatic();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        // goto LABEL_4;
                                        if (Class.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v215 = new Class[3];
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v215[0] = Object.class;
                                        if (Long.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (Long.TYPE == 0) {
                                            // goto LABEL_4;
                                        }
                                        v215[1] = Long.TYPE;
                                        v215[2] = Long.TYPE;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v224 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v226 = new Object[3];
                                        v226[0] = v202;
                                        v226[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                                        v226[2] = v224;
                                        if (InternalUtil.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (InternalUtil.invokeMethodHandle == 0) {
                                            // goto LABEL_4;
                                        }
                                        v440 = InternalUtil.invokeMethodHandle();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (InternalUtil.spreadOf == 0) {
                                            // goto LABEL_4;
                                        }
                                        v440 = InternalUtil.spreadOf();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v232 = NewGlobalRef(v440);
                                        v440 = sub_46EF4360ED20(env, 56513, v232);
                                    }
                                    v234 = new Object[3];
                                    v234[0] = arg0;
                                    v239 = Long.valueOf();
                                    v234[1] = v239;
                                    v240 = Long.valueOf();
                                    v234[2] = v240;
                                    v244 = InternalUtil.invokeSpread();
                                    v443 = v442;
                                    if (v244 == 0) {
                                        // goto LABEL_420;
                                    }
                                    v442 = v244.get(v443);
                                    if ((v442 instanceof rR) == 0) {
                                        // goto LABEL_407;
                                    }
                                    if (((int)(NativeSupport.raw(56514, v440))) == 0) {
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (lookup == 0) {
                                            // goto LABEL_4;
                                        }
                                        v248 = Object.lookup();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        // goto LABEL_4;
                                        if (Class.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v250 = new Class[3];
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v250[0] = MethodHandles.Lookup.class;
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v250[1] = String.class;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v250[2] = MethodType.class;
                                        if (MethodType.methodType == 0) {
                                            // goto LABEL_4;
                                        }
                                        v257 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        // goto LABEL_4;
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.findStatic == 0) {
                                            // goto LABEL_4;
                                        }
                                        v248.findStatic();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        // goto LABEL_4;
                                        if (Class.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v261 = new Class[3];
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v261[0] = Object.class;
                                        if (Long.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (Long.TYPE == 0) {
                                            // goto LABEL_4;
                                        }
                                        v261[1] = Long.TYPE;
                                        v261[2] = Long.TYPE;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v270 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v272 = new Object[3];
                                        v272[0] = v248;
                                        v272[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                                        v272[2] = v270;
                                        if (InternalUtil.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (InternalUtil.invokeMethodHandle == 0) {
                                            // goto LABEL_4;
                                        }
                                        v440 = InternalUtil.invokeMethodHandle();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (InternalUtil.spreadOf == 0) {
                                            // goto LABEL_4;
                                        }
                                        v440 = InternalUtil.spreadOf();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v278 = NewGlobalRef(v440);
                                        v440 = sub_46EF4360ED20(env, 56514, v278);
                                    }
                                    v280 = new Object[3];
                                    v280[0] = v442;
                                    v285 = Long.valueOf();
                                    v280[1] = v285;
                                    v286 = Long.valueOf();
                                    v280[2] = v286;
                                    v290 = InternalUtil.invokeSpread();
                                    if (0 >= 0xFF) {
                                    } else {
                                        v291 = 0 + 1;
                                    }
                                    continue;
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                            }
                            if (self.next == 0) {
                                // goto LABEL_4;
                            }
                            if (v442 == 0) {
                                // goto LABEL_420;
                            }
                            v442 = v442.next();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (Integer.class == 0) {
                                // goto LABEL_4;
                            }
                            v28 = v442 instanceof Integer;
                            if (v28 == 0) {
                                // label LABEL_411:
                                // goto LABEL_408;
                            }
                            if (Integer.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self.intValue == 0) {
                                // goto LABEL_4;
                            }
                            if (v442 == 0) {
                                // goto LABEL_420;
                            }
                            v442 = v442.intValue();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (((int)v442) < 0) {
                                if (0 >= 0xFF) {
                                    // label LABEL_177:
                                    // goto LABEL_178;
                                }
                            } else {
                                if (((int)(NativeSupport.raw(56508, v440))) == 0) {
                                    if (Object.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_4;
                                    }
                                    v32 = Object.lookup();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    // goto LABEL_4;
                                    if (Class.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v34 = new Class[3];
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v34[0] = MethodHandles.Lookup.class;
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v34[1] = String.class;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v34[2] = MethodType.class;
                                    if (MethodType.methodType == 0) {
                                        // goto LABEL_4;
                                    }
                                    v41 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    // goto LABEL_4;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.findStatic == 0) {
                                        // goto LABEL_4;
                                    }
                                    v32.findStatic();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    // goto LABEL_4;
                                    if (Class.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v46 = new Class[3];
                                    if (Object.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v46[0] = Object.class;
                                    if (Long.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (Long.TYPE == 0) {
                                        // goto LABEL_4;
                                    }
                                    v46[1] = Long.TYPE;
                                    v46[2] = Long.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v55 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v57 = new Object[3];
                                    v57[0] = v32;
                                    v57[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                                    v57[2] = v55;
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (InternalUtil.invokeMethodHandle == 0) {
                                        // goto LABEL_4;
                                    }
                                    v440 = InternalUtil.invokeMethodHandle();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (InternalUtil.spreadOf == 0) {
                                        // goto LABEL_4;
                                    }
                                    v440 = InternalUtil.spreadOf();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v63 = NewGlobalRef(v440);
                                    v440 = sub_46EF4360ED20(env, 56508, v63);
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                v65 = new Object[3];
                                v65[0] = arg0;
                                if (Long.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (Long.valueOf == 0) {
                                    // goto LABEL_4;
                                }
                                v70 = Long.valueOf();
                                v65[1] = v70;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v71 = Long.valueOf();
                                v65[2] = v71;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.invokeSpread == 0) {
                                    // goto LABEL_4;
                                }
                                v75 = InternalUtil.invokeSpread();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (List.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (self.size == 0) {
                                    // goto LABEL_4;
                                }
                                if (v75 == 0) {
                                    // goto LABEL_420;
                                }
                                v443 = v75.size();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (((int)v442) >= ((int)v443)) {
                                    if (0 >= 0xFF) {
                                        // goto LABEL_177;
                                    }
                                } else {
                                    if (((int)(NativeSupport.raw(56509, v440))) == 0) {
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (lookup == 0) {
                                            // goto LABEL_4;
                                        }
                                        v78 = Object.lookup();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        // goto LABEL_4;
                                        if (Class.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v80 = new Class[3];
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v80[0] = MethodHandles.Lookup.class;
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v80[1] = String.class;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v80[2] = MethodType.class;
                                        if (MethodType.methodType == 0) {
                                            // goto LABEL_4;
                                        }
                                        v87 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        // goto LABEL_4;
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.findStatic == 0) {
                                            // goto LABEL_4;
                                        }
                                        v78.findStatic();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        // goto LABEL_4;
                                        if (Class.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v92 = new Class[3];
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v92[0] = Object.class;
                                        if (Long.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (Long.TYPE == 0) {
                                            // goto LABEL_4;
                                        }
                                        v92[1] = Long.TYPE;
                                        v92[2] = Long.TYPE;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v101 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v103 = new Object[3];
                                        v103[0] = v78;
                                        v103[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                                        v103[2] = v101;
                                        if (InternalUtil.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (InternalUtil.invokeMethodHandle == 0) {
                                            // goto LABEL_4;
                                        }
                                        v440 = InternalUtil.invokeMethodHandle();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (InternalUtil.spreadOf == 0) {
                                            // goto LABEL_4;
                                        }
                                        v440 = InternalUtil.spreadOf();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v109 = NewGlobalRef(v440);
                                        v440 = sub_46EF4360ED20(env, 56509, v109);
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v111 = new Object[3];
                                    v111[0] = arg0;
                                    if (Long.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (Long.valueOf == 0) {
                                        // goto LABEL_4;
                                    }
                                    v116 = Long.valueOf();
                                    v111[1] = v116;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v117 = Long.valueOf();
                                    v111[2] = v117;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (InternalUtil.invokeSpread == 0) {
                                        // goto LABEL_4;
                                    }
                                    v121 = InternalUtil.invokeSpread();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v444 = v442;
                                    if (List.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.get == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (v121 == 0) {
                                        // goto LABEL_420;
                                    }
                                    v443 = v121.get(v444);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (rR.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if ((v443 instanceof rR) == 0) {
                                        // goto LABEL_407;
                                    }
                                    if (((int)(NativeSupport.raw(56511, v440))) == 0) {
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (lookup == 0) {
                                            // goto LABEL_4;
                                        }
                                        v125 = Object.lookup();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        // goto LABEL_4;
                                        if (Class.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v127 = new Class[3];
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v127[0] = MethodHandles.Lookup.class;
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v127[1] = String.class;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v127[2] = MethodType.class;
                                        if (MethodType.methodType == 0) {
                                            // goto LABEL_4;
                                        }
                                        v134 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        // goto LABEL_4;
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.findStatic == 0) {
                                            // goto LABEL_4;
                                        }
                                        v125.findStatic();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (Boolean.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (Boolean.TYPE == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (Class.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v142 = new Class[4];
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v142[0] = Object.class;
                                        v142[1] = Object.class;
                                        if (Long.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (Long.TYPE == 0) {
                                            // goto LABEL_4;
                                        }
                                        v142[2] = Long.TYPE;
                                        v142[3] = Long.TYPE;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v152 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v154 = new Object[3];
                                        v154[0] = v125;
                                        v154[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                                        v154[2] = v152;
                                        if (InternalUtil.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (InternalUtil.invokeMethodHandle == 0) {
                                            // goto LABEL_4;
                                        }
                                        v440 = InternalUtil.invokeMethodHandle();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (InternalUtil.spreadOf == 0) {
                                            // goto LABEL_4;
                                        }
                                        v440 = InternalUtil.spreadOf();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v160 = NewGlobalRef(v440);
                                        v440 = sub_46EF4360ED20(env, 56511, v160);
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v162 = new Object[4];
                                    v162[0] = arg0;
                                    v162[1] = v443;
                                    if (Long.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (Long.valueOf == 0) {
                                        // goto LABEL_4;
                                    }
                                    v167 = Long.valueOf();
                                    v162[2] = v167;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v168 = Long.valueOf();
                                    v162[3] = v168;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (InternalUtil.invokeSpread == 0) {
                                        // goto LABEL_4;
                                    }
                                    v172 = InternalUtil.invokeSpread();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (Boolean.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.booleanValue == 0) {
                                        // goto LABEL_4;
                                    }
                                    v442 = (int)(v172.booleanValue());
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v174 = ((int)v442) != 0 ? v19 : v14;
                                    v443 = v442;
                                    if (Integer.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (Integer.valueOf == 0) {
                                        // goto LABEL_4;
                                    }
                                    v443 = Integer.valueOf(v443);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (List.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.add == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (v174 == 0) {
                                        // goto LABEL_420;
                                    }
                                    v442 = v174.add(v443);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (0 >= 0xFF) {
                                        // goto LABEL_177;
                                    }
                                }
                            }
                            v179 = 0 + 1;
                            // label LABEL_178:
                            if (Iterator.class == 0) {
                                // goto LABEL_4;
                            }
                        }
                        // goto LABEL_4;
                    }
                }
                // label LABEL_420:
                // goto LABEL_409;
            }
            // label LABEL_4:
            if (0 != 0) {
                PopLocalFrame(0);
            }
            return false;
        }
        v442 = 0;
        if (0 != 0) {
            // label LABEL_423:
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef37cb0720  ((La/AY;)Z)
    // lift confidence: medium
    private boolean X(AY arg0) {
            long v13;
            long v18;
            long v23;
            long v24;
            long v31;
            long v33;
            long v40;
            long v45;
            long v48;
            long v60;
            long v62;
            long v68;
            long v72;

        if ((arg0 != 0) && (bN.class != 0)) {
            if ((arg0 instanceof bN) != 0) {
                if ((arg0 instanceof bN) != 0) {
                    if (((int)(NativeSupport.raw(56515, v72))) == 0) {
                        v31 = Object.lookup();
                        return false;
                        v33 = new Class[3];
                        v33[0] = MethodHandles.Lookup.class;
                        v33[1] = String.class;
                        v33[2] = MethodType.class;
                        v40 = MethodType.methodType();
                        return false;
                        v31.findStatic();
                        return false;
                        v45 = new Class[4];
                        v48 = env;
                        NativeSupport.raw(a1, v45, 0, Object.class);
                        v45[1] = Double.TYPE;
                        v45[2] = Long.TYPE;
                        v45[3] = Long.TYPE;
                        v60 = MethodType.methodType();
                        v62 = new Object[3];
                        v62[0] = v31;
                        v62[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                        v62[2] = v60;
                        v72 = InternalUtil.invokeMethodHandle();
                        v72 = InternalUtil.spreadOf();
                        v68 = NewGlobalRef(v72);
                        v72 = sub_46EF4360ED20(a1, 56515, v68);
                    }
                    v13 = new Object[4];
                    v13[0] = arg0;
                    v18 = Double.valueOf();
                    v13[1] = v18;
                    v23 = Long.valueOf();
                    v13[2] = v23;
                    v24 = Long.valueOf();
                    v13[3] = v24;
                    InternalUtil.invokeSpread();
        }
            }
        }
    }

    // native EA: 0x46ef37cb12e0  ((La/AY;)Z)
    // lift confidence: medium
    private boolean b(AY arg0) {
            long v14;
            long v20;
            long v21;
            long v26;
            long v27;
            long v35;
            long v37;
            long v44;
            long v49;
            long v52;
            long v66;
            long v68;
            long v74;
            long v78;

        if ((arg0 != 0) && (bJ.class != 0)) {
            if ((arg0 instanceof bJ) != 0) {
                if ((arg0 instanceof bJ) != 0) {
                    if (((int)(NativeSupport.raw(56518, v78))) == 0) {
                        v35 = Object.lookup();
                        return false;
                        v37 = new Class[3];
                        v37[0] = MethodHandles.Lookup.class;
                        v37[1] = String.class;
                        v37[2] = MethodType.class;
                        v44 = MethodType.methodType();
                        return false;
                        v35.findStatic();
                        return false;
                        v49 = new Class[5];
                        v52 = env;
                        NativeSupport.raw(a1, v49, 0, Object.class);
                        v49[1] = Double.TYPE;
                        v49[2] = Double.TYPE;
                        v49[3] = Long.TYPE;
                        v49[4] = Long.TYPE;
                        v66 = MethodType.methodType();
                        v68 = new Object[3];
                        v68[0] = v35;
                        v68[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
                        v68[2] = v66;
                        v78 = InternalUtil.invokeMethodHandle();
                        v78 = InternalUtil.spreadOf();
                        v74 = NewGlobalRef(v78);
                        v78 = sub_46EF4360ED20(a1, 56518, v74);
                    }
                    v14 = new Object[5];
                    v14[0] = arg0;
                    v20 = Double.valueOf();
                    v14[1] = v20;
                    v21 = Double.valueOf();
                    v14[2] = v21;
                    v26 = Long.valueOf();
                    v14[3] = v26;
                    v27 = Long.valueOf();
                    v14[4] = v27;
                    InternalUtil.invokeSpread();
        }
            }
        }
    }

    // native EA: 0x46ef37cb1fe0  ((La/AY;)Z)
    // lift confidence: low
    private boolean s(AY arg0) {
            long v9;
            long v17;
            long v22;
            long v23;
            long v27;
            boolean v34;
            long v40;
            long v45;
            long v46;
            long v50;
            long v58;
            long v60;
            long v66;
            long v71;
            long v74;
            long v82;
            long v84;
            long v90;
            long v97;
            long v99;
            long v106;
            long v111;
            long v121;
            long v123;
            long v129;
            long v135;
            long v137;
            long v144;
            long v149;
            long v159;
            long v161;
            long v172;
            long v173;
            long v174;

        v9 = cS.a ^ 0x1A30DACBD450;
        if ((arg0 instanceof b0) == 0) {
            return false;
        }
        if ((arg0 instanceof b0) == 0) {
            // goto LABEL_54;
        }
        if (self == 0) {
        }
        v173 = self.VH;
        if (self == 0) {
        }
        v173 = self.VH;
        if (((int)(NativeSupport.raw(56519, v172))) == 0) {
            v58 = Object.lookup();
            return false;
            v60 = new Class[3];
            v60[0] = MethodHandles.Lookup.class;
            v60[1] = String.class;
            v60[2] = MethodType.class;
            v66 = MethodType.methodType();
            return false;
            v58.findStatic();
            return false;
            v71 = new Class[3];
            v74 = env;
            NativeSupport.raw(a1, v71, 0, Object.class);
            v71[1] = Long.TYPE;
            v71[2] = Long.TYPE;
            v82 = MethodType.methodType();
            v84 = new Object[3];
            v84[0] = v58;
            v84[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
            v84[2] = v82;
            v172 = InternalUtil.invokeMethodHandle();
            v172 = InternalUtil.spreadOf();
            v90 = NewGlobalRef(v172);
            v172 = sub_46EF4360ED20(a1, 56519, v90);
        }
        v17 = new Object[3];
        v17[0] = arg0;
        v22 = Long.valueOf();
        v17[1] = v22;
        v23 = Long.valueOf();
        v17[2] = v23;
        v27 = InternalUtil.invokeSpread();
        if (self == 0) {
        }
        v174 = self.VH;
        v174 = Integer.valueOf(v174);
        if (v27 == 0) {
            // label LABEL_54:
            return false;
        }
        v173 = v27.contains(v174);
        v34 = ((int)v173) == 0;
        if (!v34) {
            if (self == 0) {
            }
            v174 = self.VH;
            v174 = Integer.valueOf(v174);
            if (((int)(NativeSupport.raw(56521, v172))) != 0) {
                // goto LABEL_44;
            }
            v135 = Object.lookup();
            return false;
            v137 = new Class[3];
            v137[0] = MethodHandles.Lookup.class;
            v137[1] = String.class;
            v137[2] = MethodType.class;
            v144 = MethodType.methodType();
            return false;
            v135.findStatic();
            return false;
            v149 = new Class[4];
            v149[0] = Object.class;
            v149[1] = Object.class;
            v149[2] = Long.TYPE;
            v149[3] = Long.TYPE;
            v159 = MethodType.methodType();
            v161 = new Object[3];
            v161[0] = v135;
            v161[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
            v161[2] = v159;
            v172 = InternalUtil.invokeMethodHandle();
            v172 = InternalUtil.spreadOf();
            v129 = NewGlobalRef(v172);
            // goto LABEL_165;
        }
        v174 = v174.VH;
        v174 = Integer.valueOf(v174);
        if (((int)(NativeSupport.raw(56522, v172))) != 0) {
            // label LABEL_44:
            v40 = new Object[4];
            v40[0] = arg0;
            v40[1] = v174;
            v45 = Long.valueOf();
            v40[2] = v45;
            v46 = Long.valueOf();
            v40[3] = v46;
            v50 = InternalUtil.invokeSpread();
            return false;
        }
        v97 = Object.lookup();
        return false;
        v99 = new Class[3];
        v99[0] = MethodHandles.Lookup.class;
        v99[1] = String.class;
        v99[2] = MethodType.class;
        v106 = MethodType.methodType();
        v97.findStatic();
        v111 = new Class[4];
        v111[0] = Object.class;
        v111[1] = Object.class;
        v111[2] = Long.TYPE;
        v111[3] = Long.TYPE;
        v121 = MethodType.methodType();
        v123 = new Object[3];
        v123[0] = v97;
        v123[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
        v123[2] = v121;
        v172 = InternalUtil.invokeMethodHandle();
        v172 = InternalUtil.spreadOf();
        v129 = NewGlobalRef(v172);
        // label LABEL_165:
        v172 = sub_46EF4360ED20(a1, 56522, v129);
        // goto LABEL_44;
    }

    // native EA: 0x46ef37cb3f70  (()Z)
    // lift confidence: high
    private boolean C() {
            return (self.P1 != 0);
    }

    // native EA: 0x46ef37cb4080  (()Ljava/lang/String;)
    // lift confidence: medium
    public String toString() {
            long v5;
            long v10;
            long v18;
            long v23;
            long v24;
            long v29;
            long v32;
            long v42;
            long v48;
            long v50;
            long v55;
            long v61;
            long v67;
            long v68;
            long v69;
            long v74;
            long v75;

        if (((int)(NativeSupport.raw(56520, v67))) == 0) {
            v10 = Object.lookup();
            return null;
            v18 = MethodHandleNatives.linkMethodHandleConstant();
            v23 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v24 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v75 = MethodHandleNatives.linkMethodHandleConstant();
            v29 = env;
            NativeSupport.raw(a1, Double.class);
            v74 = MethodHandleNatives.linkMethodHandleConstant();
            v69 = MethodHandleNatives.linkMethodHandleConstant();
            return null;
            v32 = new Class[6];
            v32[0] = MethodHandles.Lookup.class;
            v32[1] = String.class;
            v32[2] = TypeDescriptor.class;
            v32[3] = Class.class;
            v32[4] = String.class;
            v32[5] = MethodHandle[].class;
            v42 = MethodType.methodType();
            v68 = v10.findStatic();
            return null;
            v48 = new Class[1];
            v48[0] = cS.class;
            v50 = MethodType.methodType();
            v55 = new Object[11];
            v55[0] = v10;
            v55[1] = "toString";
            v55[2] = v50;
            v55[3] = cS.class;
            v55[4] = "qH;VH;e9;dp;P1;PI";
            v55[5] = v18;
            v55[6] = v23;
            v55[7] = v24;
            v55[8] = v75;
            v55[9] = v74;
            v55[10] = v69;
            v67 = InternalUtil.invokeMethodHandle();
            v67 = InternalUtil.spreadOf();
            v61 = NewGlobalRef(v67);
            v67 = sub_46EF4360ED20(a1, 56520, v61);
        }
        v5 = new Object[1];
        v5[0] = self;
        InternalUtil.invokeSpread();
    }

    // native EA: 0x46ef37cb4d40  (()I)
    // lift confidence: medium
    public int hashCode() {
            long v5;
            long v9;
            long v12;
            long v20;
            long v25;
            long v26;
            long v31;
            long v34;
            long v43;
            long v50;
            long v52;
            long v54;
            long v60;
            long v65;
            long v67;
            long v74;
            long v75;

        if (((int)(NativeSupport.raw(56523, v65))) == 0) {
            v12 = Object.lookup();
            return 0;
            v20 = MethodHandleNatives.linkMethodHandleConstant();
            v25 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v26 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v75 = MethodHandleNatives.linkMethodHandleConstant();
            v31 = env;
            NativeSupport.raw(a1, Double.class);
            v74 = MethodHandleNatives.linkMethodHandleConstant();
            v67 = MethodHandleNatives.linkMethodHandleConstant();
            return 0;
            v34 = new Class[6];
            v34[0] = MethodHandles.Lookup.class;
            v34[1] = String.class;
            v34[2] = TypeDescriptor.class;
            v34[3] = Class.class;
            v34[4] = String.class;
            v34[5] = MethodHandle[].class;
            v43 = MethodType.methodType();
            return 0;
            v12.findStatic();
            v50 = new Class[1];
            v50[0] = cS.class;
            v52 = MethodType.methodType();
            v54 = new Object[11];
            v54[0] = v12;
            v54[1] = "hashCode";
            v54[2] = v52;
            v54[3] = cS.class;
            v54[4] = "qH;VH;e9;dp;P1;PI";
            v54[5] = v20;
            v54[6] = v25;
            v54[7] = v26;
            v54[8] = v75;
            v54[9] = v74;
            v54[10] = v67;
            v65 = InternalUtil.invokeMethodHandle();
            v65 = InternalUtil.spreadOf();
            v60 = NewGlobalRef(v65);
            v65 = sub_46EF4360ED20(a1, 56523, v60);
        }
        v5 = new Object[1];
        v5[0] = self;
        v9 = InternalUtil.invokeSpread();
        v9.intValue();
    }

    // native EA: 0x46ef37cb5af0  ((Ljava/lang/Object;)Z)
    // lift confidence: medium
    public boolean equals(Object arg0) {
            long v7;
            long v11;
            long v14;
            long v22;
            long v27;
            long v28;
            long v35;
            long v45;
            long v53;
            long v56;
            long v58;
            long v60;
            long v66;
            long v74;
            long v80;
            long v81;
            long v82;

        if (((int)(NativeSupport.raw(56524, v74))) == 0) {
            v14 = Object.lookup();
            return false;
            v22 = MethodHandleNatives.linkMethodHandleConstant();
            v27 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v28 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v82 = MethodHandleNatives.linkMethodHandleConstant();
            v81 = MethodHandleNatives.linkMethodHandleConstant();
            v80 = MethodHandleNatives.linkMethodHandleConstant();
            return false;
            v35 = new Class[6];
            v35[0] = MethodHandles.Lookup.class;
            v35[1] = String.class;
            v35[2] = TypeDescriptor.class;
            v35[3] = Class.class;
            v35[4] = String.class;
            v35[5] = MethodHandle[].class;
            v45 = MethodType.methodType();
            return false;
            v14.findStatic();
            v53 = new Class[2];
            v53[0] = cS.class;
            v56 = env;
            NativeSupport.raw(a1, v53, 1);
            v58 = MethodType.methodType();
            v60 = new Object[11];
            v60[0] = v14;
            v60[1] = "equals";
            v60[2] = v58;
            v60[3] = cS.class;
            v60[4] = "qH;VH;e9;dp;P1;PI";
            v60[5] = v22;
            v60[6] = v27;
            v60[7] = v28;
            v60[8] = v82;
            v60[9] = v81;
            v60[10] = v80;
            v74 = InternalUtil.invokeMethodHandle();
            v74 = InternalUtil.spreadOf();
            v66 = NewGlobalRef(v74);
            v74 = sub_46EF4360ED20(a1, 56524, v66);
        }
        v7 = new Object[2];
        v7[0] = self;
        v7[1] = arg0;
        v11 = InternalUtil.invokeSpread();
        v11.booleanValue();
    }

    // native EA: 0x46ef37cb68c0  (()La/CV;)
    // lift confidence: high
    public CV qH() {
            return self.qH;
    }

    // native EA: 0x46ef37cb69c0  (()I)
    // lift confidence: high
    public int VH() {
            return self.VH;
    }

    // native EA: 0x46ef37cb6ac0  (()Ljava/util/List;)
    // lift confidence: high
    public List e9() {
            return self.e9;
    }

    // native EA: 0x46ef37cb6bc0  (()Ljava/lang/String;)
    // lift confidence: high
    public String dp() {
            return self.dp;
    }

    // native EA: 0x46ef37cb6cc0  (()D)
    // lift confidence: high
    public double P1() {
            return self.P1;
    }

    // native EA: 0x46ef37cb6dd0  (()D)
    // lift confidence: high
    public double PI() {
            return self.PI;
    }

    // native EA: 0x46ef37cb6ee0  ((La/bu;Ljava/lang/Integer;)Z)
    // lift confidence: low
    private static boolean lambda$matchesCurrentValue$0(bu arg0, Integer arg1) {
            long v10;
            long v14;
            long v19;
            long v20;
            long v24;
            long v27;
            long v32;
            long v33;
            long v37;
            long v42;
            long v47;
            long v48;
            long v52;
            long v59;
            long v61;
            long v64;
            long v70;
            long v73;
            long v80;
            long v83;
            long v85;
            long v91;
            long v93;
            long v95;
            long v101;
            long v106;
            long v109;
            long v117;
            long v119;
            long v123;
            long v125;
            long v127;
            long v134;
            long v142;
            long v152;
            long v154;
            long v160;
            long v166;
            long v167;
            long v168;
            long v169;
            long v170;

        v10 = cS.a ^ 0x32B2A9B29E2D;
        if (arg1 == 0) {
            // goto LABEL_59;
        }
        v168 = arg1.intValue();
        if (arg1 == 0) {
            // goto LABEL_59;
        }
        v168 = arg1.intValue();
        if (((int)(NativeSupport.raw(56525, v166))) == 0) {
            v59 = Object.lookup();
            return false;
            v61 = new Class[3];
            v64 = env;
            NativeSupport.raw(a1, v61, 0, MethodHandles.Lookup.class);
            v61[1] = String.class;
            v61[2] = MethodType.class;
            v70 = MethodType.methodType();
            v167 = v59.findStatic();
            return false;
            v73 = new Class[3];
            v73[0] = Object.class;
            v80 = GetStaticObjectField(Long.class);
            v73[1] = v80;
            v73[2] = Long.TYPE;
            v83 = MethodType.methodType();
            v85 = new Object[3];
            v85[0] = v59;
            v85[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
            v85[2] = v83;
            v166 = InternalUtil.invokeMethodHandle();
            v166 = InternalUtil.spreadOf();
            v91 = NewGlobalRef(v166);
            v166 = sub_46EF4360ED20(a1, 56525, v91);
        }
        v14 = new Object[3];
        v14[0] = arg0;
        v19 = Long.valueOf();
        v14[1] = v19;
        v20 = Long.valueOf();
        v14[2] = v20;
        v24 = InternalUtil.invokeSpread();
        if (v24 == 0) {
            // goto LABEL_59;
        }
        v169 = v24.size();
        if (((int)(NativeSupport.raw(56526, v166))) == 0) {
            v93 = Object.lookup();
            return false;
            v95 = new Class[3];
            v95[0] = MethodHandles.Lookup.class;
            v95[1] = String.class;
            v95[2] = MethodType.class;
            v101 = MethodType.methodType();
            return false;
            v93.findStatic();
            return false;
            v106 = new Class[3];
            v109 = env;
            NativeSupport.raw(a1, v106, 0, Object.class);
            v106[1] = Long.TYPE;
            v106[2] = Long.TYPE;
            v117 = MethodType.methodType();
            v119 = new Object[3];
            v119[0] = v93;
            v119[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
            v119[2] = v117;
            v166 = InternalUtil.invokeMethodHandle();
            v166 = InternalUtil.spreadOf();
            v123 = NewGlobalRef(v166);
            v166 = sub_46EF4360ED20(a1, 56526, v123);
        }
        v27 = new Object[3];
        v27[0] = arg0;
        v32 = Long.valueOf();
        v27[1] = v32;
        v33 = Long.valueOf();
        v27[2] = v33;
        v37 = InternalUtil.invokeSpread();
        if (arg1 == 0) {
            // goto LABEL_59;
        }
        v170 = arg1.intValue();
        if (v37 == 0) {
            // label LABEL_59:
            // goto LABEL_60;
        }
        v169 = v37.get(v170);
        if ((v169 instanceof rR) == 0) {
            // label LABEL_60:
            return false;
        }
        if (((int)(NativeSupport.raw(56527, v166))) == 0) {
            v125 = Object.lookup();
            return false;
            v127 = new Class[3];
            v127[0] = MethodHandles.Lookup.class;
            v127[1] = String.class;
            v127[2] = MethodType.class;
            v134 = MethodType.methodType();
            return false;
            v125.findStatic();
            v142 = new Class[4];
            v142[0] = Object.class;
            v142[1] = Object.class;
            v142[2] = Long.TYPE;
            v142[3] = Long.TYPE;
            v152 = MethodType.methodType();
            v154 = new Object[3];
            v154[0] = v125;
            v154[1] = "ig\u8ec3\u5300\uc300\u00b6\u5046\u713b\u3b39\u5275\u683b\u3b76\u6251\u4600P\u3971\u7500R\u7668\u5100b\u616c\u626d\u6164\u7224\u6665\u6572\u6873\u3024\u6c00\u6c00\u6d61\u6462\u2461\u6e6f\u7250\u666f\u6c69\u4365\u6168\u676e\u6465\u3024\uc300\u0092\u2b01\u4f00\uc300\u0089\u514d\u4d3bc\u514d\u4d00c\u626a\u5f3b\u3b59\u6f5f\u413by\u626a\u5f00Y\u6f5f\u4100y\u8ac3\u7900\uc300\u008c\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5368\u7265\u6576\u4972\u6f63\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u6c50\u7961\u7265\u614e\u656d\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5068\u616c\u6579\u4e72\u6d61\u24651\u616c\u626d\u6164\u6424\u776f\u6c6e\u616f\u5364\u696b\u246e0\u616c\u626d\u6164\u6624\u7465\u6863\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u7250\u666f\u6c69\u4965\u616d\u6567\u3024\u6c00\u6d61\u6462\u2461\u6566\u6374\u5768\u6265\u6973\u6574\u7250\u666f\u6c69\u5065\u6572\u6976\u7765\u3024\u6c00\u6d61\u6462\u2461\u6572\u7571\u7365\u5074\u616c\u6579\u4e72\u6d61\u24650\u616c\u626d\u6164\u7024\u6572\u6566\u6374\u5768\u6265\u6973\u6574\u7246\u6569\u646e\u24730j\u616c\u626d\u6164\u6624\u7465\u6863\u6557\u7362\u7469\u5065\u6f72\u6966\u656c\u7250\u7665\u6569\u24771\u93c3\u6100\u7070\u796c\u7341\u6f44\u6275\u656c\u5500\u3b5f\u4c68\u553b\u3b51\u374e\u5500_\u4c68\u5500Q\u374e\u7900\u3b6f\u4c57\u7900o\u4c57\uc300\u00ad\u616c\u626d\u6164\u6f24\u6570\u456e\u6964";
            v154[2] = v152;
            v166 = InternalUtil.invokeMethodHandle();
            v166 = InternalUtil.spreadOf();
            v160 = NewGlobalRef(v166);
            v166 = sub_46EF4360ED20(a1, 56527, v160);
        }
        v42 = new Object[4];
        v42[0] = arg0;
        v42[1] = v169;
        v47 = Long.valueOf();
        v42[2] = v47;
        v48 = Long.valueOf();
        v42[3] = v48;
        v52 = InternalUtil.invokeSpread();
        v168 = (int)(v52.booleanValue());
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef37cb8d30  ((JJ)I)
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
        if (cS.class == 0) {
            // goto LABEL_138;
        }
        if (cS.c == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (cS.c == 0) {
            // goto LABEL_135;
        }
        if (v6 >= cS.c.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (cS.c[0] != 0) {
            // goto LABEL_7;
        }
        if (cS.class == 0) {
            // goto LABEL_138;
        }
        if (cS.b == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (cS.b == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= cS.b.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((cS.b[0] != 0) && ((cS.b[0] instanceof String) != 0)) {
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
                    v62 = ((-40) + ((v5 >> 35) & 0x7F)) + ((((-40) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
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
                        v26 = cS.b[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (cS.b[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = cS.b[0].toCharArray();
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
                        if (cS.class == 0) {
                            break;
                        }
                        if (cS.c == 0) {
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
                        if (cS.c == 0) {
                            // goto LABEL_135;
                        }
                        cS.c[(int)v6] = v50;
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

    // native EA: 0x46ef37cb9d50  (()V)
    // lift confidence: low
    private static void a() {
            long v45;
            long v47;
            long v49;
            long v51;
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
            long v80;
            long v82;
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
            long v180;
            long v181;
            long v182;
            long v183;
            long v184;
            long v185;
            long v186;
            long v187;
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
            Object[] v261 = new Object[3];
            Object[] v263 = new Object[3];
            Object[] v265 = new Object[3];
            Object[] v267 = new Object[4];
            Object[] v269 = new Object[4];
            Object[] v271 = new Object[4];
            Object[] v273 = new Object[5];
            Object[] v276 = new Object[8];
            Object[] v279 = new Object[8];
            Object[] v282 = new Object[8];
            Object[] v305 = new Object[8];
            Object[] v318 = new Object[4];
            Object[] v319 = new Object[4];
            Object[] v320 = new Object[8];
            Object[] v322 = new Object[6];
            Object[] v323 = new Object[6];
            Object[] v324 = new Object[6];
            Object[] v325 = new Object[6];
            Object[] v326 = new Object[6];
            Object[] v327 = new Object[6];
            Object[] v328 = new Object[6];
            Object[] v329 = new Object[6];
            Object[] v330 = new Object[11];

        if (((int)(NativeSupport.raw(56528, v214))) != 0) {
            if (cS.b != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v49 = NativeSupport.newString(&0x6800460035000A);
            v214 = v49.intern();
            v51 = NewGlobalRef(v214);
            v214 = sub_46EF4360ED20(env, 56528, v51);
            if (cS.b != 0) {
                // label LABEL_7:
                cS.b[0] = v214;
                if (((int)(NativeSupport.raw(56529, v213))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v53 = NativeSupport.newString(stack);
                    v213 = v53.intern();
                    v55 = NewGlobalRef(v213);
                    v213 = sub_46EF4360ED20(env, 56529, v55);
                }
                cS.b[1] = v213;
                if (((int)(NativeSupport.raw(56530, v212))) != 0) {
                } else {
                    __rdtsc();
                    v56 = NativeSupport.newString(&0x430068004E006B);
                    v212 = v56.intern();
                    v58 = NewGlobalRef(v212);
                    v212 = sub_46EF4360ED20(env, 56530, v58);
                }
                cS.b[2] = v212;
                if (((int)(NativeSupport.raw(56531, v211))) != 0) {
                } else {
                    __rdtsc();
                    v59 = NativeSupport.newString(&0x1C0030001F006D);
                    v211 = v59.intern();
                    v61 = NewGlobalRef(v211);
                    v211 = sub_46EF4360ED20(env, 56531, v61);
                }
                cS.b[3] = v211;
                cS.b[4] = Double.TYPE;
                if (((int)(NativeSupport.raw(56532, v210))) != 0) {
                    if (cS.c != 0) {
                        // goto LABEL_26;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v62 = NativeSupport.newString(stack);
                    v210 = v62.intern();
                    v64 = NewGlobalRef(v210);
                    v210 = sub_46EF4360ED20(env, 56532, v64);
                    if (cS.c != 0) {
                        // label LABEL_26:
                        cS.c[4] = v210;
                        if (((int)(NativeSupport.raw(56533, v209))) != 0) {
                        } else {
                            __rdtsc();
                            v65 = NativeSupport.newString(&0x1800010033004B);
                            v209 = v65.intern();
                            v67 = NewGlobalRef(v209);
                            v209 = sub_46EF4360ED20(env, 56533, v67);
                        }
                        cS.b[5] = v209;
                        cS.b[6] = Integer.TYPE;
                        if (((int)(NativeSupport.raw(56534, v208))) != 0) {
                            if (cS.c != 0) {
                                // goto LABEL_39;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v68 = NativeSupport.newString(stack);
                            v208 = v68.intern();
                            v70 = NewGlobalRef(v208);
                            v208 = sub_46EF4360ED20(env, 56534, v70);
                            if (cS.c != 0) {
                                // label LABEL_39:
                                cS.c[6] = v208;
                                cS.b[7] = Void.TYPE;
                                if (((int)(NativeSupport.raw(56535, v207))) != 0) {
                                    if (cS.c != 0) {
                                        // label LABEL_49:
                                        cS.c[7] = v207;
                                        if (((int)(NativeSupport.raw(56536, v206))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v74 = NativeSupport.newString(stack);
                                            v206 = v74.intern();
                                            v76 = NewGlobalRef(v206);
                                            v206 = sub_46EF4360ED20(env, 56536, v76);
                                        }
                                        cS.b[8] = v206;
                                        if (((int)(NativeSupport.raw(56537, v205))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v77 = NativeSupport.newString(&0x2A0036004A0048);
                                            v205 = v77.intern();
                                            v79 = NewGlobalRef(v205);
                                            v205 = sub_46EF4360ED20(env, 56537, v79);
                                        }
                                        cS.b[9] = v205;
                                        if (((int)(NativeSupport.raw(56538, v204))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v80 = NativeSupport.newString(&0x4300160019002B);
                                            v204 = v80.intern();
                                            v82 = NewGlobalRef(v204);
                                            v204 = sub_46EF4360ED20(env, 56538, v82);
                                        }
                                        cS.b[10] = v204;
                                        cS.b[11] = Boolean.TYPE;
                                        if (((int)(NativeSupport.raw(56539, v203))) == 0) {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v45 = NativeSupport.newString(stack);
                                            v203 = v45.intern();
                                            v47 = NewGlobalRef(v203);
                                            v203 = sub_46EF4360ED20(env, 56539, v47);
                                        }
                                        if (cS.c != 0) {
                                            cS.c[11] = v203;
                                            if (((int)(NativeSupport.raw(56540, v202))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v83 = NativeSupport.newString(&0x680036001B0008);
                                                v202 = v83.intern();
                                                v85 = NewGlobalRef(v202);
                                                v202 = sub_46EF4360ED20(env, 56540, v85);
                                            }
                                            cS.b[12] = v202;
                                            if (((int)(NativeSupport.raw(56541, v201))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v87 = NativeSupport.newString(stack);
                                                v201 = v87.intern();
                                                v89 = NewGlobalRef(v201);
                                                v201 = sub_46EF4360ED20(env, 56541, v89);
                                            }
                                            cS.b[13] = v201;
                                            if (((int)(NativeSupport.raw(56542, v200))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v91 = NativeSupport.newString(&0x7B006900190054);
                                                v200 = v91.intern();
                                                v93 = NewGlobalRef(v200);
                                                v200 = sub_46EF4360ED20(env, 56542, v93);
                                            }
                                            cS.b[14] = v200;
                                            if (((int)(NativeSupport.raw(56543, v199))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v95 = NativeSupport.newString(&0x7004D00560003);
                                                v199 = v95.intern();
                                                v97 = NewGlobalRef(v199);
                                                v199 = sub_46EF4360ED20(env, 56543, v97);
                                            }
                                            cS.b[15] = v199;
                                            if (((int)(NativeSupport.raw(56544, v198))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v99 = NativeSupport.newString(stack);
                                                v198 = v99.intern();
                                                v101 = NewGlobalRef(v198);
                                                v198 = sub_46EF4360ED20(env, 56544, v101);
                                            }
                                            cS.b[16] = v198;
                                            if (((int)(NativeSupport.raw(56545, v197))) != 0) {
                                            } else {
                                                __rdtsc();
                                                v103 = NativeSupport.newString(&0x46005100210075);
                                                v197 = v103.intern();
                                                v105 = NewGlobalRef(v197);
                                                v197 = sub_46EF4360ED20(env, 56545, v105);
                                            }
                                            cS.b[17] = v197;
                                            if (((int)(NativeSupport.raw(56546, v196))) != 0) {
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
                                                v107 = NativeSupport.newString(&0x3003500480038);
                                                v196 = v107.intern();
                                                v109 = NewGlobalRef(v196);
                                                v196 = sub_46EF4360ED20(env, 56546, v109);
                                            }
                                            cS.b[18] = v196;
                                            if (((int)(NativeSupport.raw(56547, v195))) != 0) {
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
                                                v111 = NativeSupport.newString(stack);
                                                v195 = v111.intern();
                                                v113 = NewGlobalRef(v195);
                                                v195 = sub_46EF4360ED20(env, 56547, v113);
                                            }
                                            cS.b[19] = v195;
                                            if (((int)(NativeSupport.raw(56548, v194))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v115 = NativeSupport.newString(stack);
                                                v194 = v115.intern();
                                                v117 = NewGlobalRef(v194);
                                                v194 = sub_46EF4360ED20(env, 56548, v117);
                                            }
                                            cS.b[20] = v194;
                                            if (((int)(NativeSupport.raw(56550, v193))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v119 = NativeSupport.newString(stack);
                                                v193 = v119.intern();
                                                v121 = NewGlobalRef(v193);
                                                v193 = sub_46EF4360ED20(env, 56550, v121);
                                            }
                                            cS.b[21] = v193;
                                            if (((int)(NativeSupport.raw(56551, v192))) != 0) {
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
                                                v123 = NativeSupport.newString(stack);
                                                v192 = v123.intern();
                                                v125 = NewGlobalRef(v192);
                                                v192 = sub_46EF4360ED20(env, 56551, v125);
                                            }
                                            cS.b[22] = v192;
                                            if (((int)(NativeSupport.raw(56553, v191))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v127 = NativeSupport.newString(stack);
                                                v191 = v127.intern();
                                                v129 = NewGlobalRef(v191);
                                                v191 = sub_46EF4360ED20(env, 56553, v129);
                                            }
                                            cS.b[23] = v191;
                                            if (((int)(NativeSupport.raw(56554, v190))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v131 = NativeSupport.newString(stack);
                                                v190 = v131.intern();
                                                v133 = NewGlobalRef(v190);
                                                v190 = sub_46EF4360ED20(env, 56554, v133);
                                            }
                                            cS.b[24] = v190;
                                            if (((int)(NativeSupport.raw(56555, v189))) != 0) {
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
                                                v135 = NativeSupport.newString(&0x17002A004C0048);
                                                v189 = v135.intern();
                                                v137 = NewGlobalRef(v189);
                                                v189 = sub_46EF4360ED20(env, 56555, v137);
                                            }
                                            cS.b[25] = v189;
                                            if (((int)(NativeSupport.raw(56556, v188))) != 0) {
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
                                                v139 = NativeSupport.newString(&0x100057006C001F);
                                                v188 = v139.intern();
                                                v141 = NewGlobalRef(v188);
                                                v188 = sub_46EF4360ED20(env, 56556, v141);
                                            }
                                            cS.b[26] = v188;
                                            if (((int)(NativeSupport.raw(56557, v187))) != 0) {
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
                                                v143 = NativeSupport.newString(stack);
                                                v187 = v143.intern();
                                                v145 = NewGlobalRef(v187);
                                                v187 = sub_46EF4360ED20(env, 56557, v145);
                                            }
                                            cS.b[27] = v187;
                                            if (((int)(NativeSupport.raw(56558, v186))) != 0) {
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
                                                v147 = NativeSupport.newString(stack);
                                                v186 = v147.intern();
                                                v149 = NewGlobalRef(v186);
                                                v186 = sub_46EF4360ED20(env, 56558, v149);
                                            }
                                            cS.b[28] = v186;
                                            if (((int)(NativeSupport.raw(56559, v185))) != 0) {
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
                                                v151 = NativeSupport.newString(stack);
                                                v185 = v151.intern();
                                                v153 = NewGlobalRef(v185);
                                                v185 = sub_46EF4360ED20(env, 56559, v153);
                                            }
                                            cS.b[29] = v185;
                                            if (((int)(NativeSupport.raw(56560, v184))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v155 = NativeSupport.newString(stack);
                                                v184 = v155.intern();
                                                v157 = NewGlobalRef(v184);
                                                v184 = sub_46EF4360ED20(env, 56560, v157);
                                            }
                                            cS.b[30] = v184;
                                            if (((int)(NativeSupport.raw(56562, v183))) != 0) {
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
                                                v159 = NativeSupport.newString(stack);
                                                v183 = v159.intern();
                                                v161 = NewGlobalRef(v183);
                                                v183 = sub_46EF4360ED20(env, 56562, v161);
                                            }
                                            cS.b[31] = v183;
                                            if (((int)(NativeSupport.raw(56563, v182))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v163 = NativeSupport.newString(stack);
                                                v182 = v163.intern();
                                                v165 = NewGlobalRef(v182);
                                                v182 = sub_46EF4360ED20(env, 56563, v165);
                                            }
                                            cS.b[32] = v182;
                                            if (((int)(NativeSupport.raw(56565, v181))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v167 = NativeSupport.newString(stack);
                                                v181 = v167.intern();
                                                v169 = NewGlobalRef(v181);
                                                v181 = sub_46EF4360ED20(env, 56565, v169);
                                            }
                                            cS.b[33] = v181;
                                            if (((int)(NativeSupport.raw(56567, v180))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v171 = NativeSupport.newString(stack);
                                                v180 = v171.intern();
                                                v173 = NewGlobalRef(v180);
                                                v180 = sub_46EF4360ED20(env, 56567, v173);
                                            }
                                            cS.b[34] = v180;
                                            if (((int)(NativeSupport.raw(56568, v179))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v175 = NativeSupport.newString(stack);
                                                v179 = v175.intern();
                                                v177 = NewGlobalRef(v179);
                                                v179 = sub_46EF4360ED20(env, 56568, v177);
                                            }
                                            cS.b[35] = v179;
                                            return;
                                        }
                                        // label LABEL_128:
                                        return;
                                    }
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v71 = NativeSupport.newString(stack);
                                    v207 = v71.intern();
                                    v73 = NewGlobalRef(v207);
                                    v207 = sub_46EF4360ED20(env, 56535, v73);
                                    if (cS.c != 0) {
                                        // goto LABEL_49;
                                    }
                                }
                                // goto LABEL_128;
                            }
                        }
                        // goto LABEL_128;
                    }
                }
                // goto LABEL_128;
            }
        }
        // goto LABEL_128;
    }

    // native EA: 0x46ef37cbdc60  ((JJ)Ljava/lang/Class;)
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

        v53 = cS.a(arg0);
        v54 = v53;
        if (cS.b == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= cS.b.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((cS.b[0] == 0) || (v15 = cS.b[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((cS.b[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (cS.class == 0) {
            // goto LABEL_41;
        }
        if (cS.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (cS.c == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, cS.class, cS.c);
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
        if (cS.class == 0) {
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
        if (cS.class == 0) {
            // goto LABEL_41;
        }
        if (cS.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, cS.class, cS.b);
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

    // native EA: 0x46ef37cbe440  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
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

    // native EA: 0x46ef37cbe8c0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (cS.class == 0) {
            // goto LABEL_4;
        }
        if (cS.a == 0) {
            // goto LABEL_4;
        }
        v30 = cS.a(arg0);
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
                if (cS.class == 0) {
                    // goto LABEL_4;
                }
                if (cS.b == 0) {
                    // goto LABEL_4;
                }
                v30 = cS.b(v30);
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

    // native EA: 0x46ef37cbeca0  ((JJ)Ljava/lang/reflect/Field;)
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

        if (cS.class == 0) {
            // goto LABEL_4;
        }
        if (cS.a == 0) {
            // goto LABEL_4;
        }
        v150 = cS.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (cS.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (cS.b == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= cS.b.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (cS.b[0] != 0) {
            v16 = cS.b[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (cS.c == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (cS.c == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < cS.c.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (cS.c[0] != 0) {
                        v150 = cS.c[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (cS.c[0] != 0) {
                            v150 = cS.c[0].substring(v151);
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
                            if (cS.class == 0) {
                                // goto LABEL_4;
                            }
                            if (cS.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = cS.b(v150);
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
                            if (cS.c[0] != 0) {
                                v150 = cS.c[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (cS.c[0] != 0) {
                                    v150 = cS.c[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (cS.c[0] != 0) {
                                        v150 = cS.c[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = cS.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (cS.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = cS.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (cS.b == 0) {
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
                                                if (cS.b == 0) {
                                                    // goto LABEL_182;
                                                }
                                                cS.b[(int)v151] = v124;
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
                                                        if (cS.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (cS.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = cS.b(v150);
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
                                            if (cS.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = cS.c[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(56549, v165))) != 0) {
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
                                                v91 = sub_46EF4360ED20(a1, 56549, v94);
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
                                                if (((int)(NativeSupport.raw(56552, v164))) != 0) {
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
                                                    v131 = sub_46EF4360ED20(a1, 56552, v148);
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
                                            if (cS.c[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = cS.c[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = cS.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (cS.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (cS.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = cS.b(&0x7503012B86D6);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = cS.c[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (cS.class == 0) {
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
        v108 = cS.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
        if (cS.b[0] == 0) {
            // goto LABEL_182;
        }
        v150 = cS.b[0].getKey();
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

    // native EA: 0x46ef37cc0c80  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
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

    // native EA: 0x46ef37cc1400  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (cS.class == 0) {
            // goto LABEL_4;
        }
        if (cS.a == 0) {
            // goto LABEL_4;
        }
        v37 = cS.a(arg0);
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
                if (cS.class == 0) {
                    // goto LABEL_4;
                }
                if (cS.b == 0) {
                    // goto LABEL_4;
                }
                v37 = cS.b(v37);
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

    // native EA: 0x46ef37cc1860  ((JJ)Ljava/lang/reflect/Method;)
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

        if (cS.class == 0) {
            // goto LABEL_4;
        }
        if (cS.a == 0) {
            // goto LABEL_4;
        }
        v315 = cS.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (cS.b == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (cS.b == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= cS.b.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((cS.b[0] == 0) || (v16 = cS.b[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = cS.b[0] instanceof AbstractMap.SimpleImmutableEntry;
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
            if (cS.b[0] != 0) {
                v315 = cS.b[0].getKey();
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
        if (cS.class == 0) {
            // goto LABEL_4;
        }
        if (cS.b == 0) {
            // goto LABEL_4;
        }
        v315 = cS.b(v315);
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
                if (cS.class == 0) {
                    // goto LABEL_4;
                }
                if (cS.b == 0) {
                    // goto LABEL_4;
                }
                v315 = cS.b(v315);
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
        if (cS.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (cS.a == 0) {
                // goto LABEL_4;
            }
            v315 = cS.a(&AbstractMap.SimpleImmutableEntry.c[0]);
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
            if (((int)(NativeSupport.raw(56561, v303))) != 0) {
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
                v102 = sub_46EF4360ED20(a1, 56561, v105);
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
                v315 = cS.b(&0x7503012B86D6);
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
                            if (cS.class == 0) {
                                // goto LABEL_4;
                            }
                            if (cS.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = cS.b(v315);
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
                        if (cS.b == 0) {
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
                        if (cS.b == 0) {
                            // goto LABEL_289;
                        }
                        cS.b[(int)v316] = v188;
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
                    if (((int)(NativeSupport.raw(56564, v304))) != 0) {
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
                        v169 = sub_46EF4360ED20(a1, 56564, v172);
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
                        if (((int)(NativeSupport.raw(56566, v305))) != 0) {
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
                            v194 = sub_46EF4360ED20(a1, 56566, v197);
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
                        if (cS.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = cS.b[0].getName();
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
                        if (cS.b[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = cS.b[0].getName();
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
                                if (((int)(NativeSupport.raw(56569, v306))) != 0) {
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
                                    v220 = sub_46EF4360ED20(a1, 56569, v223);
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
                        if (cS.class == 0) {
                            // goto LABEL_4;
                        }
                        if (cS.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = cS.b(&0x7503012B86D6);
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
            if (cS.class == 0) {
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

    // native EA: 0x46ef37cc4d80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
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
        if ((((int)(v139 - 203)) > 9) || (, !(_bittest(&517, (int)(v139 + 53))))) {
            if (((int)v139) != 97) {
                if (cS.class == 0) {
                    // goto LABEL_19;
                }
                if (cS.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (cS.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, cS.class, cS.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (cS.b == 0) {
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
                v139 = NativeSupport.raw(a1, cS.class, cS.b);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (cS.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, cS.class, cS.a, arg4);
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
                                    if (v139 == 120) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 105) {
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
        if (cS.class == 0) {
            // goto LABEL_19;
        }
        if (cS.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, cS.class, cS.c, arg4);
        v20 = env;
        if (cS.b == 0) {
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
        v139 = NativeSupport.raw(a1, cS.class, cS.b);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (cS.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, cS.class, cS.a, arg4);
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
                            case 212:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 205:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 203:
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
        if (((int)(NativeSupport.raw(56570, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 56570, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(56571, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 56571, v111);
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
        if (((int)(NativeSupport.raw(56572, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 56572, v114);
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

    // native EA: 0x46ef37cc6b90  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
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
                            v42 = cS.a(arg0);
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

    // native EA: 0x46ef37cc7240  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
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
        if (cS.class == 0) {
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
        if (cS.class == 0) {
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
        if (((int)(NativeSupport.raw(56657, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 56657, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(56658, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 56658, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(56659, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 56659, v79);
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
            super.<init>(v86, cS.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef37cc83f0  (()V)
    // lift confidence: high
    private static void _fee0702914867feedb38757f470ad82f() {
            long v5;

        v5 = Object.lookup();
        if (v5 != 0) {
            cS.a = odd.ky(v5.lookupClass());
            cS.b = new Object[(int)36];
            cS.c = new String[(int)36];
            cS.a();
        }
    }

}
